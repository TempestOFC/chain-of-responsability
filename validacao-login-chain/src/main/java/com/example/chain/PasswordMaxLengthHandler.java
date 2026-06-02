package com.example.chain;

import com.example.model.LoginPasswordRequest;

public class PasswordMaxLengthHandler extends AbstractHandler {
    @Override
    public boolean handle(LoginPasswordRequest request, StringBuilder errorMessage) {
        String password = request.getPassword();
        if (password.length() > 16) {
            errorMessage.append("Erro: A senha não pode ter mais de 16 caracteres.");
            return false;
        }
        return super.handle(request, errorMessage);
    }
}