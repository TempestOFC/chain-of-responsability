package com.example.chain;

import com.example.model.LoginPasswordRequest;

public class PasswordUppercaseHandler extends AbstractHandler {
    @Override
    public boolean handle(LoginPasswordRequest request, StringBuilder errorMessage) {
        String password = request.getPassword();
        boolean hasUppercase = password.chars().anyMatch(Character::isUpperCase);
        if (!hasUppercase) {
            errorMessage.append("Erro: A senha deve conter pelo menos um caractere maiúsculo.");
            return false;
        }
        return super.handle(request, errorMessage);
    }
}