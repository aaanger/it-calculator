package com.mirea.kt.ribo.utils;

public class SubnetUtils {

    public static String calculateSubnet(String ip, String mask) {
        if (!isValidIPAddress(ip) || !isValidIPAddress(mask)) {
            return "Ошибка: Некорректный IP-адрес или маска подсети";
        }

        String networkAddress = getNetworkAddress(ip, mask);
        String broadcastAddress = getBroadcastAddress(ip, mask);

        return "Результат:\n" +
                "IP: " + ip + "\n" +
                "Маска: " + mask + "\n" +
                "Сеть: " + networkAddress + "\n" +
                "Broadcast: " + broadcastAddress;
    }

    private static boolean isValidIPAddress(String ip) {
        return ip.matches("^(25[0-5]|2[0-4][0-9]|1?[0-9][0-9]?)\\."
                + "(25[0-5]|2[0-4][0-9]|1?[0-9][0-9]?)\\."
                + "(25[0-5]|2[0-4][0-9]|1?[0-9][0-9]?)\\."
                + "(25[0-5]|2[0-4][0-9]|1?[0-9][0-9]?)$");
    }

    private static String getNetworkAddress(String ip, String mask) {
        String[] ipParts = ip.split("\\.");
        String[] maskParts = mask.split("\\.");
        StringBuilder network = new StringBuilder();

        for (int i = 0; i < 4; i++) {
            network.append(Integer.parseInt(ipParts[i]) & Integer.parseInt(maskParts[i]));
            if (i < 3) network.append(".");
        }
        return network.toString();
    }

    private static String getBroadcastAddress(String ip, String mask) {
        String[] ipParts = ip.split("\\.");
        String[] maskParts = mask.split("\\.");
        StringBuilder broadcast = new StringBuilder();

        for (int i = 0; i < 4; i++) {
            broadcast.append(Integer.parseInt(ipParts[i]) | (~Integer.parseInt(maskParts[i]) & 0xFF));
            if (i < 3) broadcast.append(".");
        }
        return broadcast.toString();
    }
}