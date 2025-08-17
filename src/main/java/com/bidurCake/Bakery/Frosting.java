package com.bidurCake.Bakery;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Frosting {
    @Autowired
    ChocolateFrosting   chocolateFrosting;
    @Autowired
    StrawberryFrosting strawberryFrosting;
    String getFrosting(){
        return  "we have "+ chocolateFrosting.getFrostingType() +" and "+ strawberryFrosting.getFrostingType();
    }

}
