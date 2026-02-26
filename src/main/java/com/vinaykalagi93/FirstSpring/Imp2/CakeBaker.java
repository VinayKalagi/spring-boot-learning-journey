package com.vinaykalagi93.FirstSpring.Imp2;

import com.vinaykalagi93.FirstSpring.Frosting;
import com.vinaykalagi93.FirstSpring.Syrup;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class CakeBaker {

    @Autowired
    private Chocolate choco;
    @Autowired
    private Strawberry straw;

    public void bakeCake(){
        System.out.println("Cake is being baked !!!");
        choco.frost();
        choco.syrup();

        straw.frost();
        straw.syrup();
    }


}
