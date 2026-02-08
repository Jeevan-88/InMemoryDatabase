package com.database;

import com.database.exceptions.InvalidCommandException;
import com.database.exceptions.InvalidTTLException;
import com.database.exceptions.KeyNotFoundException;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Database<String> db = new Database<>();
        CommandParser parser = new CommandParser();
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== In-Memory Database ===");
        System.out.println("Commands: PUT, GET, DELETE, STOP, START, EXIT");
        System.out.println();

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine();

            try {
                Command command = parser.parse(input);

                switch (command.getType()) {
                    case PUT:
                        db.put(command.getKey(), command.getValue(), command.getTtl());
                        break;

                    case GET:
                        String value = db.get(command.getKey());
                        System.out.println("📦 Value: " + value);
                        break;

                    case DELETE:
                        db.delete(command.getKey());
                        break;

                    case STOP:
                        db.stop();
                        break;

                    case START:
                        db.start();
                        break;

                    case EXIT:
                        System.out.println("👋 Exiting...");
                        scanner.close();
                        return;
                }

            } catch (InvalidCommandException | InvalidTTLException e) {
                System.err.println("❌ Error: " + e.getMessage());
            } catch (KeyNotFoundException e) {
                System.err.println("🔍 " + e.getMessage());
            }
        }
    }
}