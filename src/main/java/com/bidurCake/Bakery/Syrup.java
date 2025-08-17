package com.bidurCake.Bakery;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Syrup {
    @Autowired
    ChocolateSyrup chocolateSyrup;
    @Autowired
    StrawberrySyrup strawberrySyrup;


    String getSyrup(){
        return "we have "+chocolateSyrup.getSyrupType()+" and "+strawberrySyrup.getSyrupType();
    }
}
