package com.demo.app.managers;

import android.content.Context;
import android.content.SharedPreferences;
public class SessionManager {
    private static final String PREF_NAME = "app_session";

    private static final String KEY_USER_ID = "user_id";
    private static final String KEY_ROLE = "role";
    private static final String KEY_IS_LOGIN = "is_login";

    private SharedPreferences sharedPreferences;

    public SessionManager(Context context){

        sharedPreferences =
                context.getSharedPreferences(
                        PREF_NAME,
                        Context.MODE_PRIVATE
                );
    }

    public void saveLogin(int userId, String role){

        SharedPreferences.Editor editor =
                sharedPreferences.edit();

        editor.putBoolean(KEY_IS_LOGIN, true);
        editor.putInt(KEY_USER_ID, userId);
        editor.putString(KEY_ROLE, role);

        editor.apply();
    }

    public boolean isLoggedIn(){

        return sharedPreferences.getBoolean(
                KEY_IS_LOGIN,
                false
        );
    }

    public int getUserId(){

        return sharedPreferences.getInt(
                KEY_USER_ID,
                -1
        );
    }

    public String getRole(){

        return sharedPreferences.getString(
                KEY_ROLE,
                null
        );
    }

    public void logout(){

        SharedPreferences.Editor editor =
                sharedPreferences.edit();

        editor.clear();
        editor.apply();
    }
}
