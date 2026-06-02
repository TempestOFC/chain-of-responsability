package com.example.chain;

import com.example.model.LoginPasswordRequest;

public abstract class AbstractHandler implements Handler {
    protected Handler nextHandler;

    public void setNextHandler(Handler nextHandler) {
        this.nextHandler = nextHandler;
    }

    @Override
    public boolean handle(LoginPasswordRequest request, StringBuilder errorMessage) {
        if (nextHandler != null) {
            return nextHandler.handle(request, errorMessage);
        }
        return true;
    }
}