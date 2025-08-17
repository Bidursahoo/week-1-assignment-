package com.bidurCake.Bakery;

import org.springframework.stereotype.Component;

@Component
public class ChocolateSyrup implements SyrupType{
    @Override
    public String getSyrupType() {
        return "Chocolate Syrup";
    }
}
