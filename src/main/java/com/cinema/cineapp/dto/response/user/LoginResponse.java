package com.cinema.cineapp.dto.response.user;

public class LoginResponse {
    private Long userId;
    private String userType;
    private String response;
    private String name;
    private String surname;
    private String email;

    public Long getUserId() {
        return userId;
    }

    public String getUserType() {
        return userType;
    }

    public String getResponse() {
        return response;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getEmail() {
        return email;
    }



    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setUserType(String userType) {
        this.userType = userType;
    }

    public void setResponse(String response) {
        this.response = response;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
