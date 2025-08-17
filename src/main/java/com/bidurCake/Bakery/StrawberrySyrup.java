package com.bidurCake.Bakery;

import org.springframework.stereotype.Component;

@Component
public class StrawberrySyrup implements  SyrupType{
    @Override
    public String getSyrupType() {
        return "Strawberry Syrup";
    }
}
