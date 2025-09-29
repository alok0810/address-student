package com.infybuzz.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class B {

    private A a;
    public B(A a)
    {
     this.a=a;
    }

    public int sum()
    {
        return 100;
    }

}
