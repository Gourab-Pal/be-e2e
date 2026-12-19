
package com.gourab.bee2e.utils;

import com.gourab.bee2e.models.response.AuthLoginResponse;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public final class TokenManager {

    private static final Map<String, AuthLoginResponse> SESSIONS = new ConcurrentHashMap<>();

    private TokenManager() {} // Prevent object creation

    public static void saveSession(String username, AuthLoginResponse session) {

        if (username == null || username.isBlank()) {
            throw new IllegalArgumentException("Username cannot be empty");
        }

        if (session == null || session.getAccessToken() == null || session.getAccessToken().isBlank()) {
            throw new IllegalArgumentException("Invalid authentication session");
        }

        SESSIONS.put(username, session);
    }

    public static String getAccessToken(String username) {

        AuthLoginResponse session = SESSIONS.get(username);

        if (session == null) {
            throw new IllegalStateException("No authentication session found for: " + username);
        }
        return session.getAccessToken();
    }

    public static String getRefreshToken(String username) {

        AuthLoginResponse session = SESSIONS.get(username);

        if (session == null) {
            throw new IllegalStateException("No authentication session found for: " + username);
        }
        return session.getRefreshToken();
    }

    public static void removeSession(String username) {
        SESSIONS.remove(username);
    }

    public static void clearAllSessions() {
        SESSIONS.clear();
    }
}
