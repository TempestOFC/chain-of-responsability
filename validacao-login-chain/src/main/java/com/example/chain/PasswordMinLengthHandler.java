package com.example.chain;

import com.example.model.LoginPasswordRequest;

public class PasswordMinLengthHandler extends AbstractHandler {
    @Override
    public boolean handle(LoginPasswordRequest request, StringBuilder errorMessage) {
        String password = request.getPassword();
        if (password.length() < 8) {
            errorMessage.append("Erro: A senha deve ter pelo menos 8 caracteres.");
            return false;
        }
        return super.handle(request, errorMessage);
    }
}