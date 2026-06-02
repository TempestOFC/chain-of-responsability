package com.example.chain;

import com.example.model.LoginPasswordRequest;
import java.util.regex.Pattern;

public class PasswordNoThreeConsecutiveNumbersHandler extends AbstractHandler {
    private static final Pattern THREE_CONSECUTIVE_DIGITS = Pattern.compile(".*\\d{3}.*");

    @Override
    public boolean handle(LoginPasswordRequest request, StringBuilder errorMessage) {
        String password = request.getPassword();
        if (THREE_CONSECUTIVE_DIGITS.matcher(password).matches()) {
            errorMessage.append("Erro: A senha não pode conter três números consecutivos.");
            return false;
        }
        return super.handle(request, errorMessage);
    }
}