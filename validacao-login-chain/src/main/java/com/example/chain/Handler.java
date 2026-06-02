package com.example.chain;

import com.example.model.LoginPasswordRequest;

public interface Handler {
    boolean handle(LoginPasswordRequest request, StringBuilder errorMessage);
}