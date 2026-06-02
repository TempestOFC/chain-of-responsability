package com.example.chain;

import com.example.model.LoginPasswordRequest;
import java.util.Set;

public class LoginRegisteredHandler extends AbstractHandler {
    private final Set<String> registeredLogins;

    public LoginRegisteredHandler(Set<String> registeredLogins) {
        this.registeredLogins = registeredLogins;
    }

    @Override
    public boolean handle(LoginPasswordRequest request, StringBuilder errorMessage) {
        if (!registeredLogins.contains(request.getLogin())) {
            errorMessage.append("Erro: Login não cadastrado.");
            return false;
        }
        return super.handle(request, errorMessage);
    }
}