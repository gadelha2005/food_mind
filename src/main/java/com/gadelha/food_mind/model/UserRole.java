package com.gadelha.food_mind.model;

public enum UserRole {
    ADMIN("admin"),
    USER("user");

    private String userRole;

    private UserRole(String userRole){
        this.userRole = userRole;
    }
}
