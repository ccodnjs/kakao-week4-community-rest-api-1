package com.example.community.dto.request;

public class UserUpdateRequest {
    private String nickname;
    private String profileImage;

    public String getNickname(){
        return nickname;
    }
    public String getProfileImage() {
        return profileImage;
    }
}
