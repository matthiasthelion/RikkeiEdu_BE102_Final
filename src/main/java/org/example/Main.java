package org.example;

import org.example.models.Admin;
import org.example.utils.AdminAuthUtil;
import org.example.presentation.MainMenu;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        System.out.println("RikkeiShop xin chào!");
        AdminAuthUtil.admin_noPassword();
        try {
            Scanner sc = new Scanner(System.in);
            System.out.print("Nhập username của admin: ");
            String adminUsername = sc.nextLine();
            System.out.print("Nhập mật khẩu admin: ");
            String adminPassword = sc.nextLine();
            Admin admin = AdminAuthUtil.Authenticate(adminUsername, adminPassword);
            System.out.println("Xin chào, " + admin.getName() + "!");
        } catch (Exception e) {
            System.err.println("[Auth] Lỗi đăng nhập: " + e.getMessage());
        }
        MainMenu.init();

    }
}