package es.examrush.android;

import android.content.Context;
import es.examrush.android.ApiModels.Jugador;

/** Keeps the authenticated player ID so returning players can continue without logging in again. */
final class SessionStore {
    private static final String PREFERENCES = "examrush";
    private static final String PLAYER_ID = "jugadorId";
    private static final String PLAYER_NAME = "nombre";
    private static final String PLAYER_EMAIL = "email";

    private SessionStore() {}

    static void save(Context context, Jugador player) {
        context.getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE).edit()
                .putLong(PLAYER_ID, player.id)
                .putString(PLAYER_NAME, player.nombre)
                .putString(PLAYER_EMAIL, player.email)
                .apply();
    }

    static long playerId(Context context) {
        return context.getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE)
                .getLong(PLAYER_ID, -1L);
    }

    static String playerName(Context context) {
        return context.getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE)
                .getString(PLAYER_NAME, "jugador");
    }

    static boolean hasSavedPlayer(Context context) {
        return playerId(context) > 0;
    }

    /** Cerrar sesión: se borra todo lo guardado, y la próxima vez la app pedirá login. */
    static void clear(Context context) {
        context.getSharedPreferences(PREFERENCES, Context.MODE_PRIVATE).edit().clear().apply();
    }
}
