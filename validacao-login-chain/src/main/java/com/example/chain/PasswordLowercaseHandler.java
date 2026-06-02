package com.example.chain;

import com.example.model.LoginPasswordRequest;

public class PasswordLowercaseHandler extends AbstractHandler {
    @Override
    public boolean handle(LoginPasswordRequest request, StringBuilder errorMessage) {
        String password = request.getPassword();
        boolean hasLowercase = password.chars().anyMatch(Character::isLowerCase);
        if (!hasLowercase) {
            errorMessage.append("Erro: A senha deve conter pelo menos um caractere minúsculo.");
            return false;
        }
        return super.handle(request, errorMessage);
    }
}