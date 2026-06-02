package com.example;

import com.example.chain.*;
import com.example.model.LoginPasswordRequest;

import java.util.Scanner;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        // Logins pré-cadastrados
        Set<String> registeredLogins = Set.of("usuario1", "admin", "joao_silva");

        // Construção da cadeia de responsabilidades
        LoginRegisteredHandler loginHandler = new LoginRegisteredHandler(registeredLogins);
        PasswordUppercaseHandler uppercaseHandler = new PasswordUppercaseHandler();
        PasswordLowercaseHandler lowercaseHandler = new PasswordLowercaseHandler();
        PasswordSpecialCharHandler specialCharHandler = new PasswordSpecialCharHandler();
        PasswordNumberHandler numberHandler = new PasswordNumberHandler();
        PasswordNoThreeConsecutiveNumbersHandler noThreeConsecutiveHandler = new PasswordNoThreeConsecutiveNumbersHandler();
        PasswordMinLengthHandler minLengthHandler = new PasswordMinLengthHandler();
        PasswordMaxLengthHandler maxLengthHandler = new PasswordMaxLengthHandler();

        // Montagem da corrente
        loginHandler.setNextHandler(uppercaseHandler);
        uppercaseHandler.setNextHandler(lowercaseHandler);
        lowercaseHandler.setNextHandler(specialCharHandler);
        specialCharHandler.setNextHandler(numberHandler);
        numberHandler.setNextHandler(noThreeConsecutiveHandler);
        noThreeConsecutiveHandler.setNextHandler(minLengthHandler);
        minLengthHandler.setNextHandler(maxLengthHandler);

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o login: ");
        String login = scanner.nextLine();

        System.out.print("Digite a senha: ");
        String password = scanner.nextLine();

        LoginPasswordRequest request = new LoginPasswordRequest(login, password);
        StringBuilder errorMessage = new StringBuilder();

        if (loginHandler.handle(request, errorMessage)) {
            System.out.println("✅ Login e senha válidos! Acesso permitido.");
        } else {
            System.out.println("❌ Acesso negado: " + errorMessage.toString());
        }

        scanner.close();
    }
}