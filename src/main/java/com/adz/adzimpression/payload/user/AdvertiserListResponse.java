package com.adz.adzimpression.payload.user;

public class AdvertiserListResponse {

    private String firstName;
    private String lastName;
    private String email;
    private String companyName;
    private Long userId;
    private String phoneNumber;

    public AdvertiserListResponse(String firstName, String lastName, String email, String companyName, Long userId, String phoneNumber) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.companyName = companyName;
        this.userId = userId;
        this.phoneNumber = phoneNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getCompanyName() {
        return companyName;
    }

    public Long getUserId() {
        return userId;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
}
