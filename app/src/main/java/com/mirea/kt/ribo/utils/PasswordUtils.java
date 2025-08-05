package com.mirea.kt.ribo.utils;

import android.content.ClipboardManager;
import android.content.Context;
import android.widget.Toast;

import java.security.SecureRandom;

public class PasswordUtils {
    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$%^&*()-_+=";

    public static String generatePassword(int length) {
        SecureRandom random = new SecureRandom();
        StringBuilder password = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            password.append(CHARACTERS.charAt(random.nextInt(CHARACTERS.length())));
        }
        return password.toString();
    }

    public static void copyToClipboard(Context context, String text) {
        if (text.isEmpty()) {
            Toast.makeText(context, "Нет пароля для копирования", Toast.LENGTH_SHORT).show();
            return;
        }

        ClipboardManager clipboard = (ClipboardManager) context.getSystemService(Context.CLIPBOARD_SERVICE);
        clipboard.setText(text);

        Toast.makeText(context, "Пароль скопирован", Toast.LENGTH_SHORT).show();
    }
}