package com.example;

import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        TokenizerService tokenizer = new TokenizerService();

        System.out.println("Enter text:");

        String text = scanner.nextLine();

        List<Integer> tokens = tokenizer.tokenize(text);

        System.out.println("Token IDs: " + tokens);
        System.out.println("Token Count: " + tokens.size());
    }
}
