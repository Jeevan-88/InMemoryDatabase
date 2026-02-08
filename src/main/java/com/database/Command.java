package com.database;

public class Command {
    private CommandType type;
    private Integer key;
    private String value;
    private Long ttl;

    public Command(CommandType type, Integer key, String value, Long ttl) {
        this.type = type;
        this.key = key;
        this.value = value;
        this.ttl = ttl;
    }

    public CommandType getType() {
        return type;
    }

    public Integer getKey() {
        return key;
    }

    public String getValue() {
        return value;
    }

    public Long getTtl() {
        return ttl;
    }

    @Override
    public String toString() {
        return "Command{" +
                "type=" + type +
                ", key=" + key +
                ", value='" + value + '\'' +
                ", ttl=" + ttl +
                '}';
    }
}