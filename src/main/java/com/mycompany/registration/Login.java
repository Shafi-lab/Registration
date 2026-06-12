package com.mycompany.registration;

public class Login {

    public static boolean checkUserName(String username) {
        return username != null && username.length() >= 3;
    }

    public static boolean checkPasswordComplexity(String password) {
        return password != null
                && password.length() >= 8
                && password.matches(".*[A-Z].*")
                && password.matches(".*\\d.*");
    }

    public static boolean checkCellPhoneNumber(String phone) {
        return phone != null && phone.startsWith("+27");
    }

    public static String registerUser(String username, String password, String phone) {

        if (!checkUserName(username)) {
            return "Username is not correctly formatted";
        }

        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted";
        }

        if (!checkCellPhoneNumber(phone)) {
            return "Cell phone number incorrectly formatted";
        }

        return "User is successfully registered";
    }

    public static String returnLoginStatus(String username, String password) {

        if ("admin".equals(username) && "Password1".equals(password)) {
            return "A successful login";
        }

        return "Login failed";
    }
}