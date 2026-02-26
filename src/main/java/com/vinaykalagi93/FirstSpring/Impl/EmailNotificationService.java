package com.vinaykalagi93.FirstSpring.Impl;

import com.vinaykalagi93.FirstSpring.NotificationService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Qualifier("emailNotif")
//@ConditionalOnProperty(name = "notification.type", havingValue = "email")
public class EmailNotificationService implements NotificationService {
  @Override
  public void send(String message){
    System.out.println("Email sending...."+message);
  }
}
