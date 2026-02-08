package com.database;

import com.database.exceptions.InvalidCommandException;
import com.database.exceptions.InvalidTTLException;

public class CommandParser {

    public Command parse(String input) throws InvalidCommandException, InvalidTTLException {
        if (input == null || input.trim().isEmpty()) {
            throw new InvalidCommandException("Empty command");
        }

        String[] tokens = input.trim().split("\\s+");
        String commandName = tokens[0].toUpperCase();

        try {
            CommandType type = CommandType.valueOf(commandName);

            switch (type) {
                case PUT:
                    return parsePut(tokens);
                case GET:
                    return parseGet(tokens);
                case DELETE:
                    return parseDelete(tokens);
                case STOP:
                case START:
                case EXIT:
                    return new Command(type, null, null, null);
                default:
                    throw new InvalidCommandException("Unknown command: " + commandName);
            }
        } catch (IllegalArgumentException e) {
            throw new InvalidCommandException("Invalid command: " + commandName);
        }
    }

    private Command parsePut(String[] tokens) throws InvalidCommandException, InvalidTTLException {
        if (tokens.length < 3) {
            throw new InvalidCommandException("PUT requires at least key and value");
        }

        Integer key = parseKey(tokens[1]);
        String value = tokens[2];
        Long ttl = null;

        if (tokens.length == 4) {
            ttl = parseTTL(tokens[3]);
        }

        return new Command(CommandType.PUT, key, value, ttl);
    }

    private Command parseGet(String[] tokens) throws InvalidCommandException {
        if (tokens.length < 2) {
            throw new InvalidCommandException("GET requires a key");
        }

        Integer key = parseKey(tokens[1]);
        return new Command(CommandType.GET, key, null, null);
    }

    private Command parseDelete(String[] tokens) throws InvalidCommandException {
        if (tokens.length < 2) {
            throw new InvalidCommandException("DELETE requires a key");
        }

        Integer key = parseKey(tokens[1]);
        return new Command(CommandType.DELETE, key, null, null);
    }

    private Integer parseKey(String keyStr) throws InvalidCommandException {
        try {
            return Integer.parseInt(keyStr);
        } catch (NumberFormatException e) {
            throw new InvalidCommandException("Key must be an integer: " + keyStr);
        }
    }

    private Long parseTTL(String ttlStr) throws InvalidTTLException {
        try {
            long ttl = Long.parseLong(ttlStr);
            if (ttl <= 0) {
                throw new InvalidTTLException("TTL must be positive: " + ttl);
            }
            return ttl;
        } catch (NumberFormatException e) {
            throw new InvalidTTLException("Invalid TTL format: " + ttlStr);
        }
    }
}