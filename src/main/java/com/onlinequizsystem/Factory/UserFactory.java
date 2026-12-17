
package com.onlinequizsystem.Factory;

public class UserFactory {

    public static User createUser(String role) {

        if (role == null) {
            throw new IllegalArgumentException(
                    "User role cannot be null."
            );
        }

        switch (role.trim().toLowerCase()) {

            case "admin":
                return new AdminUser();

            case "student":
                return new StudentUser();

            case "teacher":
                return new TeacherUser();

            default:
                throw new IllegalArgumentException(
                        "Invalid user role: " + role
                );
        }
    }
}
