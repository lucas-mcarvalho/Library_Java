package com.lib.library.models;

public enum UserRole {

    Admin("admin"),
    USER("user");

    private String role;


     UserRole(String role){

         this.role = role;
    }

    public String getRole(){

         return role;
    }
}
