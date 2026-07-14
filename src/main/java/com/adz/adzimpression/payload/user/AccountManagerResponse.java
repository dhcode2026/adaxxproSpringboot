package com.adz.adzimpression.payload.user;


public class AccountManagerResponse {

    private Long userId;
    private String email;

    public AccountManagerResponse(Long userId, String email) {
        this.userId = userId;
        this.email = email;
    }

    public  Long getUserId() {
        return userId;
    }

    public String getEmail() {
        return email;
    }

}

