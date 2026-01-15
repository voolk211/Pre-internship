package org.example.test.MiniSpringTest;

import org.example.MiniSpring.Autowired;
import org.example.MiniSpring.Component;

@Component
public class SingletonWithPrototype {
    @Autowired
    private PrototypeService prototypeService;

    public PrototypeService getPrototype() {
        return prototypeService;
    }
}
