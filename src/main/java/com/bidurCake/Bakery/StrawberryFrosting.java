package com.bidurCake.Bakery;

import org.springframework.stereotype.Component;

@Component
public class StrawberryFrosting implements FrostingType{
    @Override
    public String getFrostingType() {
        return "Strawberry Frosting";
    }
}
