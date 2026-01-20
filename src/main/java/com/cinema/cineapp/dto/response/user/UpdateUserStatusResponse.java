package com.cinema.cineapp.dto.response.user;

public class UpdateUserStatusResponse {
    private Long userId;
    private String isEnable;

    public Long getUserId() {
        return userId;
    }

    public String getIsEnable() {
        return isEnable;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setIsEnable(String isEnable) {
        this.isEnable = isEnable;
    }
}
