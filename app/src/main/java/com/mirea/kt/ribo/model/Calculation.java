package com.mirea.kt.ribo.model;

public class Calculation {
    private String name;
    private Class<?> activityClass;

    public Calculation(String name, Class<?> activityClass) {
        this.name = name;
        this.activityClass = activityClass;
    }

    public String getName() {
        return name;
    }

    public Class<?> getActivityClass() {
        return activityClass;
    }
}