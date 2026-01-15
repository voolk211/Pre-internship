package org.example.test.MiniSpringTest;

import org.example.MiniSpring.Component;
import org.example.MiniSpring.Scope;

@Component
@Scope("prototype")
public class PrototypeService {
    private static int instanceCount = 0;
    public final int id = ++instanceCount;
    public int getId() {
        return id;
    }
}