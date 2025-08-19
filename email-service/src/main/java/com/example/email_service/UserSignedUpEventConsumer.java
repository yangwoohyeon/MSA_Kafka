package com.example.email_service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.retry.annotation.Backoff;
import org.springframework.stereotype.Service;

@Service
public class UserSignedUpEventConsumer {

    private EmailLogRepository emailLogRepository;

    public UserSignedUpEventConsumer(EmailLogRepository emailLogRepository) {
        this.emailLogRepository = emailLogRepository;
    }

    @KafkaListener(
            topics = "user.signed-up", //이 토픽에서 메시지를 수신
            groupId = "email-service",
            concurrency="3"
    )
    @RetryableTopic( //재시도 정책 정의
            attempts = "5",
            backoff = @Backoff(delay=1000, multiplier = 2),
            dltTopicSuffix = ".dlt"
    )
    public void consume(String message) throws InterruptedException {
        UserSignedUpEvent userSignedUpEvent = UserSignedUpEvent.fromJson(message); //수신한 메시지를 객체로 변환

        //실제 이메일 발송 로직은 생략
        String receiverEmail = userSignedUpEvent.getEmail();
        String subject = userSignedUpEvent.getName()+ "님, 회원 가입을 축하드립니다!";;
        Thread.sleep(3000);
        System.out.println("이메일 발송 완료");

        EmailLog emailLog = new EmailLog(
                userSignedUpEvent.getUserId(),
                receiverEmail,
                subject
                );

        emailLogRepository.save(emailLog);
    }
}
