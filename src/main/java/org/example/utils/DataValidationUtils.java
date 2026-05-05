package org.example.utils;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class DataValidationUtils {
    public static boolean isEmailValid(String email){
        return email.contains("@");
    }
    public static boolean isPhoneValid(String phone){
        boolean validLength = (phone.length() == 10);
        boolean validFormat = phone.matches("^[0-9]+$");
        List<String> validPrefixes = List.of("032", "033", "034", "035", "036", "037", "038", "039", "052", "055", "056", "058", "059", "070", "076", "077", "078", "079", "081", "082", "083", "084", "085", "086", "087", "088", "089", "090", "091", "093", "094", "096", "097", "098", "099");
        boolean validPrefix = validPrefixes.contains(phone.substring(0, 3));
        return validLength && validFormat && validPrefix;
    }

    public static int parseInt(String str){
        try{
            return Integer.parseInt(str);
        }catch (NumberFormatException e){
            return -1;
        }
    }

    public static double parsePrice(String str){
        try{
            double priceDouble = Double.parseDouble(str);
            if(priceDouble < 0){
                return -1;
            }
            return Double.parseDouble(str);
        }catch (NumberFormatException e){
            return -1;
        }
    }

    public static LocalDateTime parseDatefromTimestamp(Timestamp str){
        return str.toLocalDateTime();
    }


    public static String getInvoiceID() {
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime firstDayOfYear = now.withDayOfYear(1).with(LocalTime.MIN);

        long seconds = ChronoUnit.SECONDS.between(firstDayOfYear, now);

        // Changed %08ld to %08d
        return String.format("1K%02dTRS/%08d", (now.getYear() % 100), seconds);
    }
}
