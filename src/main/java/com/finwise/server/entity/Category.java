package com.finwise.server.entity;

public enum Category {
    RENT(false), GROCERIES(false), TRANSPORT(false), BILLS(false), HEALTH(false),
    FOOD_DELIVERY(true), SHOPPING(true), ENTERTAINMENT(true), TRAVEL(true);

    private final boolean want;

    Category(boolean want) { this.want = want; }

    public boolean isWant() { return want; }
}