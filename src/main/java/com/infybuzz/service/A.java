package com.infybuzz.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;

@Service
public class A {

    private B b;
    public A(@Lazy B b)
    {
        this.b=b;
    }
    public int result()
    {
        return b.sum();
    }
}
