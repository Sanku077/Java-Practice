package com.bitsnbytes.product;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MyApp {

    @Autowired
    private MyComponent mycompo;

//    Best Practice
//    @Autowired
//    public MyApp(MyComponent mycomponent){
//        this.mycompo = mycomponent;
//    }

    public void run(){
        mycompo.getMessage();
    }

}
