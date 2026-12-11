package com.cliniccare.service;

import com.cliniccare.dao.AuditDAO;
import com.cliniccare.dao.UserDAO;
import com.cliniccare.model.User;
import at.favre.lib.crypto.bcrypt.BCrypt;

import java.time.LocalDateTime;

public class AuthService {
    private final UserDAO userDAO = new UserDAO();
    private final AuditDAO auditDAO = new AuditDAO();

    public User login(String username, String rawPassword) {
        User user = userDAO.getUserByUsername(username);

        if (user == null || !user.isActive()) {
            throw new RuntimeException("اسم المستخدم غير صحيح أو الحساب غير نشط");
        }

        boolean passwordMatches = BCrypt.verifyer()
                .verify(rawPassword.toCharArray(), user.getPasswordHash())
                .verified;

        if (!passwordMatches) {
            auditDAO.log(user.getUserId(), "FAILED_LOGIN", "users", user.getUserId(),
                    "محاولة تسجيل دخول فاشلة", LocalDateTime.now());
            throw new RuntimeException("كلمة المرور غير صحيحة");
        }

        auditDAO.log(user.getUserId(), "LOGIN", "users", user.getUserId(),
                "تسجيل دخول ناجح", LocalDateTime.now());
        return user;
    }

    public boolean hasPermission(User user, String requiredRole) {
        return user.getRole().equals(requiredRole) || user.getRole().equals("Admin");
    }
}
