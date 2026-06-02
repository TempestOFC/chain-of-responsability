package com.example.chain;

import com.example.model.LoginPasswordRequest;

public class PasswordNumberHandler extends AbstractHandler {
    @Override
    public boolean handle(LoginPasswordRequest request, StringBuilder errorMessage) {
        String password = request.getPassword();
        boolean hasNumber = password.chars().anyMatch(Character::isDigit);
        if (!hasNumber) {
            errorMessage.append("Erro: A senha deve conter pelo menos um número.");
            return false;
        }
        return super.handle(request, errorMessage);
    }
}