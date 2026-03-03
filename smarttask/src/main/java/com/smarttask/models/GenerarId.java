package com.smarttask.models;

import java.util.concurrent.atomic.LongAdder;

public class GenerarId {
    private static final LongAdder contador = new LongAdder();

    public static long generarID() {
        contador.increment();
        return contador.longValue();
    }

    
}
