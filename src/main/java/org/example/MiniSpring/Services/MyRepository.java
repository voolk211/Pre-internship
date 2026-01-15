package org.example.MiniSpring.Services;

import org.example.MiniSpring.Autowired;
import org.example.MiniSpring.Component;
import org.example.MiniSpring.InitializingBean;

@Component
public class MyRepository implements InitializingBean {
    @Autowired
    MyService myService;

    public MyService getMyService() {
        return myService;
    }

    @Override
    public void afterPropertiesSet() {
    }
}
