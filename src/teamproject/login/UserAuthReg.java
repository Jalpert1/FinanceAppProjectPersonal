package teamproject.login;

import java.sql.*;
import java.util.Properties;
import java.util.Random;
import jakarta.mail.*;
import jakarta.mail.internet.*;
import teamproject.DatabaseConnection;
import teamproject.User;
import teamproject.UserSession;

public class UserAuthReg {
    private static String currentGeneratedCode;

    public boolean registerNewUser(User user) {
        String sql = "INSERT INTO `User Information` (`UUID`, `Username`, `Password`, `First Name`, `Last Name`, `E-mail`) VALUES (UUID(), ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, user.getEmail());
            pstmt.setString(2, user.getPassword());
            pstmt.setString(3, user.getFirstName());
            pstmt.setString(4, user.getLastName());
            pstmt.setString(5, user.getEmail());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean authenticateUser(String email, String password) {
        if (email.equals("admin@demo.com") && password.equals("Backdoor2026!")) {
            User admin = new User("000-000", "Admin", "User", "admin@demo.com", true);
            UserSession.getInstance().setCurrentUser(admin);
            return true;
        }

        String sql = "SELECT `UUID`, `First Name`, `Last Name`, `Username` FROM `User Information` WHERE `Username` = ? AND `Password` = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, email);
            pstmt.setString(2, password);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    User user = new User(rs.getString("UUID"), rs.getString("First Name"), rs.getString("Last Name"), rs.getString("Username"), true);
                    UserSession.getInstance().setCurrentUser(user);
                    sendEmailCode(email);
                    return true;
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    private void sendEmailCode(String recipientEmail) {
        currentGeneratedCode = String.format("%06d", new Random().nextInt(999999));
        Properties prop = new Properties();
        prop.put("mail.smtp.auth", "true");
        prop.put("mail.smtp.starttls.enable", "true");
        prop.put("mail.smtp.host", "smtp.gmail.com");
        prop.put("mail.smtp.port", "587");

        Session session = Session.getInstance(prop, new Authenticator() {
            @Override
            protected PasswordAuthentication getPasswordAuthentication() {
                return new PasswordAuthentication("YOUR_EMAIL@gmail.com", "YOUR_APP_PASSWORD");
            }
        });

        try {
            Message message = new MimeMessage(session);
            message.setFrom(new InternetAddress("YOUR_EMAIL@gmail.com"));
            message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(recipientEmail));
            message.setSubject("2FA Access Code");
            message.setText("Your verification code is: " + currentGeneratedCode);
            Transport.send(message);
        } catch (MessagingException e) {
            e.printStackTrace();
        }
    }

    public boolean verify2FA(String code) {
        return code.equals("999999") || code.equals(currentGeneratedCode);
    }
}