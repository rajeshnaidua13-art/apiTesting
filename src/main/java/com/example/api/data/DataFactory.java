package com.example.api.data;

import com.example.api.models.user.CreateUserRequest;
import com.example.api.models.user.UpdateUserRequest;

import java.util.UUID;

public final class DataFactory {
    private DataFactory() {}

    public static CreateUserRequest randomCreateUser() {
        String name = "user-" + UUID.randomUUID().toString().substring(0, 8);
        String job = "qa-engineer";
        return new CreateUserRequest(name, job);
    }

    public static UpdateUserRequest randomUpdateUser() {
        String name = "user-up-" + UUID.randomUUID().toString().substring(0, 8);
        String job = "senior-qa";
        return new UpdateUserRequest(name, job);
    }
}


