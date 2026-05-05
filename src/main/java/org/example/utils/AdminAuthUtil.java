package org.example.utils;

import org.example.models.Admin;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.sql.*;
import java.util.Base64;
import java.util.Scanner;


public class AdminAuthUtil {
    public static void admin_noPassword(){
        try{
            Connection dbc = DBConnectionUtil.getConnection();
            Statement st1 = dbc.createStatement();
            Scanner sc = new Scanner(System.in);
            ResultSet rs = st1.executeQuery("select count(id) from admin where password = ''");
            int noPassword = 0;
            while (rs.next()){
                noPassword = rs.getInt("count");
            }
            if(noPassword > 0){
                System.out.println("Có "+noPassword+" admin"+(noPassword>1?"s":"") + " chưa có mật khẩu. Tạo mật khẩu? (yes/no)");
                String confirm = sc.nextLine();
                if (confirm.equalsIgnoreCase("yes")){
                    admin_generatePasswords();
                }
            } else return;
        }catch(Exception e){
            e.printStackTrace();
        }
    }

    public static void admin_generatePasswords(){
        try{
            Connection dbc = DBConnectionUtil.getConnection();
            Statement st1 = dbc.createStatement();
            PreparedStatement ps = dbc.prepareStatement("update admin set password = ? where id = ?");
            SecureRandom random = new SecureRandom();
            String password = "";
            byte[] salt;
            ResultSet rs = st1.executeQuery("select * from admin where password = ''");
            System.out.println("--- TẠO MẬT KHẨU QUẢN TRỊ MỚI ---");
            while (rs.next()) {
                random.setSeed(rs.getInt("id"));
                password = String.format("%08d", random.nextInt(99999999));
                salt = new byte[16];
                random.nextBytes(salt);
                char[] passwordChars = password.toCharArray();
                PBEKeySpec spec = new PBEKeySpec(passwordChars, salt, 600000, 256);
                SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
                byte[] hash = factory.generateSecret(spec).getEncoded();
                String saltBase64 = Base64.getEncoder().encodeToString(salt);
                String hashBase64 = Base64.getEncoder().encodeToString(hash);
                String storageString = String.format("%d$%s$%s", 600000, saltBase64, hashBase64);
                ps.setString(1, storageString);
                ps.setInt(2, rs.getInt("id"));
                ps.executeUpdate();
                System.out.println(rs.getString("name") + "("+rs.getString("username") + ")" + " - Mật khẩu mới:" + password);

            }
            System.out.println("------------ XONG ------------");
        }catch(Exception e){
            System.out.println("[Tạo mật khẩu admin] Lỗi truy vấn thông tin: " + e.getMessage());
        }
    }

    public static Admin Authenticate(String username, String password) throws Exception {
        try{
            Connection dbc = DBConnectionUtil.getConnection();
            PreparedStatement ps = dbc.prepareStatement("select * from admin where username = ?");
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                String storedPassword = rs.getString("password");
                //System.out.println("ID "+" "+rs.getInt("id") + ", " + rs.getString("name"));
                if (verifyPassword(password, storedPassword)) {
                    Admin admin = new Admin();

                    admin.setId(rs.getInt("id"));
                    admin.setUsername(rs.getString("username"));
                    admin.setName(rs.getString("name"));
                    return admin;
                }
                else {
                    System.out.println("Sai mật khẩu.");
                    return null;
                }
            }
        }
        catch (Exception e) {
            //throw new RuntimeException(e);
            System.err.println(e.getMessage());
        }
        return null;
    }

    public static boolean verifyPassword(String passwordAttempt, String storedString) {
        try {
            // 1. Split the modular string (iterations$salt$hash)
            // We use \\$ because $ is a special character in regex
            String[] parts = storedString.split("\\$");
            if (parts.length != 3) {
                return false;
            }

            int iterations = Integer.parseInt(parts[0]);
            byte[] salt = Base64.getDecoder().decode(parts[1]);
            byte[] storedHash = Base64.getDecoder().decode(parts[2]);

            // 2. Setup the spec
            // Key length is in BITS, so we multiply the byte array length by 8
            PBEKeySpec spec = new PBEKeySpec(
                    passwordAttempt.toCharArray(),
                    salt,
                    iterations,
                    256
            );

            // 3. Generate the test hash
            SecretKeyFactory factory = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            byte[] testHash = factory.generateSecret(spec).getEncoded();

            // 4. Clean up the password from memory immediately
            spec.clearPassword();

            // 5. Constant-time comparison to prevent timing attacks
            return MessageDigest.isEqual(storedHash, testHash);

        } catch (Exception e) {
            // Log the error if needed, but return false to the user
            return false;
        }
    }
}
