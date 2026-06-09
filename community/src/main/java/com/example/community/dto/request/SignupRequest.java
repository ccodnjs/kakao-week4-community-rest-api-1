// Postman에서 보낸 회원가입 JSON 받는 클래스
package com.example.community.dto.request;

public class SignupRequest {

    private String email;
    private String password;
    private String nickname;
    private String profileImage;

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getNickname() {
        return nickname;
    }

    public String getProfileImage() {
        return profileImage;
    }
}