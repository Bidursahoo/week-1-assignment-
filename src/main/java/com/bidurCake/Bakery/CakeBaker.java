package com.bidurCake.Bakery;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CakeBaker {
    @Autowired
    Frosting frosting;
    @Autowired
    Syrup syrup;
    void bakeCake(){

        System.out.println("cake is baking....");
    }
    void getFrosting(){
        System.out.println(frosting.getFrosting());
    }
    void getSyrup(){
        System.out.println(syrup.getSyrup());
    }
}
