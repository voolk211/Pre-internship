package org.example.test.MiniSpringTest;

import org.example.MiniSpring.Autowired;
import org.example.MiniSpring.Component;
import org.example.MiniSpring.InitializingBean;

@Component
public class UserController implements InitializingBean {
    @Autowired
    private UserService userService;

    private String initMessage;

    public String getInitMessage() {
        return initMessage;
    }

    @Override
    public void afterPropertiesSet() {
        initMessage = "Initialized with user: " + userService.getUserName();
    }

    public UserService getUserService() {
        return userService;
    }
}