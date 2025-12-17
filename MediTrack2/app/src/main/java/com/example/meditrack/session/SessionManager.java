package com.example.meditrack.session;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {

    private SharedPreferences sp;
    private SharedPreferences.Editor editor;

    private static final String PREF_NAME = "USER_SESSION";

    public SessionManager(Context context) {
        sp = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = sp.edit();
    }

    // ================= USER SESSION =================

    public void saveUser(String name, String email, String phone) {
        editor.putString("name", name);
        editor.putString("email", email);
        editor.putString("phone", phone);
        editor.apply();
    }

    public String getName() {
        return sp.getString("name", "");
    }

    public String getEmail() {
        return sp.getString("email", "");
    }

    public String getPhone() {
        return sp.getString("phone", "");
    }

    // ================= DARK MODE =================

    public void setDarkMode(boolean enabled) {
        editor.putBoolean("dark", enabled);
        editor.apply();
    }

    public boolean isDarkMode() {
        return sp.getBoolean("dark", false);
    }

    // ================= LOGOUT =================

    public void logout() {
        editor.clear();
        editor.apply();
    }
}
