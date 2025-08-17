package com.bidurCake.Bakery;

import org.springframework.stereotype.Component;

@Component
public class ChocolateFrosting implements FrostingType{
    @Override
    public String getFrostingType() {
        return "Chocolate Frosting";
    }
}
