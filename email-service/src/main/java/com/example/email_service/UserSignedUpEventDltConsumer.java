package com.example.email_service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class UserSignedUpEventDltConsumer {

    @KafkaListener(
            topics="user.signed-up.dlt",  // 토픽에서 실패한 메시지를 수신하는 컨슈머
            groupId = "email-service"
    )
    public void consume(String message){
        //실제 로직은 생략
        System.out.println("로그 시스템에 전송 : "+message);
        System.out.println("Slack 알림 발송");
    }
}
