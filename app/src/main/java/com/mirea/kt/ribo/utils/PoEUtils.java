package com.mirea.kt.ribo.utils;

public class PoEUtils {

    public static String calculatePoe(
            double inputVoltage,
            double cableLength,
            int deviceCount,
            String cableType
    ) {
        final double devicePower = 15.4;

        double resistancePer100m;

        switch (cableType) {
            case "Cat5e":
                resistancePer100m = 0.188;
                break;
            case "Cat6":
                resistancePer100m = 0.13;
                break;
            case "Cat6a":
                resistancePer100m = 0.10;
                break;
            default:
                return "Неизвестный тип кабеля.";
        }

        double totalResistance = (cableLength * 2) * (resistancePer100m / 100.0);

        double totalPower = devicePower * deviceCount;

        double current = totalPower / inputVoltage;

        double powerLoss = Math.pow(current, 2) * totalResistance;

        double voltageAtDevice = inputVoltage - (current * totalResistance);

        return String.format(
                "Ток: %.2f A\nПотери в кабеле: %.2f Вт\nНапряжение на устройстве: %.2f В",
                current, powerLoss, voltageAtDevice
        );
    }
}