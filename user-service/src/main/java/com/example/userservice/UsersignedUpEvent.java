package com.example.userservice;


//Kafka에 넣을 메시지 객체
public class UsersignedUpEvent {

    private Long userId;

    private String email;

    private String name;

    /*비밀번호는 이메일 서버에서 필요하지 않기 때문에 포함 X*/
    public UsersignedUpEvent(Long userId, String email, String name) {
        this.userId = userId;
        this.email = email;
        this.name = name;
    }

    public Long getUserId() {
        return userId;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }
}
