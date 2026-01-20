package com.cinema.cineapp.dto.response.user;

public class UserResponse {
    private Boolean isEnable;
    private Long userId;
    private String name;
    private String email;
    private String phone;

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setIsEnable(Boolean isEnable){ this.isEnable = isEnable;}

    public void setPhone(String phone){this.phone = phone;}

    public Long getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public Boolean getIsEnable() {return isEnable;}

    public String getPhone(){return phone;}
}
