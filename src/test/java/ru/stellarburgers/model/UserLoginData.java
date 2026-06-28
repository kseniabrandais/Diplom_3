package ru.stellarburgers.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class UserLoginData {
    private String email;
    private String password;

    public static UserLoginData getUserData(User user) {
        return new UserLoginData(user.getEmail(), user.getPassword());
    }
}
