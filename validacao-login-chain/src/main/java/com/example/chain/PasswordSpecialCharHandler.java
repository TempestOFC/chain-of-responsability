package com.example.chain;

import com.example.model.LoginPasswordRequest;

public class PasswordSpecialCharHandler extends AbstractHandler {
    private static final String SPECIAL_CHARS = "@#$%&*";

    @Override
    public boolean handle(LoginPasswordRequest request, StringBuilder errorMessage) {
        String password = request.getPassword();
        boolean hasSpecial = password.chars()
                .anyMatch(ch -> SPECIAL_CHARS.indexOf(ch) >= 0);
        if (!hasSpecial) {
            errorMessage.append("Erro: A senha deve conter pelo menos um caractere especial (@, #, $, %, &, *).");
            return false;
        }
        return super.handle(request, errorMessage);
    }
}