package com.vinaykalagi93.FirstSpring;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class PaymentService {
  public void pay(){
    System.out.println("Paying");
  }

  @PostConstruct
  public void preinit(){
    System.out.println("Before Using Bean");
  }
  @PreDestroy
  public void preDestroy(){
    System.out.println("After closing the Application");
  }
}
