package com.vinaykalagi93.FirstSpring.Imp2;

import com.vinaykalagi93.FirstSpring.Frosting;
import com.vinaykalagi93.FirstSpring.Syrup;
import org.springframework.stereotype.Component;

@Component
public class Chocolate implements Frosting, Syrup {
    @Override
    public void frost(){
        System.out.println("Chocolate is frosting");
    }
    @Override
    public void syrup(){
        System.out.println("Chocolate is syruping");
    }
}
