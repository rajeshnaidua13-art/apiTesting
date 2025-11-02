package com.example.api.models.user;

public class UpdateUserRequest {
    private String name;
    private String job;

    public UpdateUserRequest() {}

    public UpdateUserRequest(String name, String job) {
        this.name = name;
        this.job = job;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getJob() { return job; }
    public void setJob(String job) { this.job = job; }
}


