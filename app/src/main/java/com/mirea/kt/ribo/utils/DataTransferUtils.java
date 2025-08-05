package com.mirea.kt.ribo.utils;

public class DataTransferUtils {
    public static String calculateTransferTime(String dataSizeStr, String speedStr) {
        try {
            double dataSize = Double.parseDouble(dataSizeStr);
            double speed = Double.parseDouble(speedStr);

            if (speed == 0) return "Скорость не может быть 0";

            double timeInSeconds = dataSize / (speed / 8);
            return "Время передачи: " + timeInSeconds + " сек";
        } catch (NumberFormatException e) {
            return "Ошибка ввода";
        }
    }
}