package ir.digixo.service;

import ir.digixo.entity.Notification;
import ir.digixo.notification.NotificationRequest;
import ir.digixo.repository.NotificationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class NotificationService {


    private NotificationRepository notificationRepository;


   /* public NotificationService() {
    }*/

    public NotificationService(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }


    public void send(NotificationRequest notificationRequest) {
        System.out.println("Sending notification: " + notificationRequest);
        notificationRepository
                .save(new Notification("product",notificationRequest.getMessage(), LocalDateTime.now()));
    }
}
