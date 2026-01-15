package org.example.test.MiniSpringTest;

import org.example.MiniSpring.Component;

@Component
public class UserService {
    public String getUserName() {
        return "Test User";
    }
}