package com.xomia.myApp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Dev {

    @Autowired // Field injection
    private Laptop laptop;

//    public Dev(Laptop laptop){ // constructor injection
//        this.laptop = laptop;
//    }

//    @Autowired
//    public void setLaptop(Laptop laptop) {
//        this.laptop = laptop;
//    }

    public void build(){

        System.out.println("working on awesome project");
        laptop.compile();
    }
}
