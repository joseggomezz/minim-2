package es.examrush.android;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;

/**
 * Pantalla de carga al abrir la app. Después va al menú principal, que ya sabe si hay
 * sesión guardada en SharedPreferences: si la hay, el jugador entra sin volver a hacer login.
 */
public class SplashActivity extends AppCompatActivity {
    private static final long SPLASH_DURATION_MS = 600;

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout page = Ui.page(this);
        page.setGravity(Gravity.CENTER);
        page.addView(Ui.text(this, "Exam Rush"));
        page.addView(Ui.text(this, SessionStore.hasSavedPlayer(this)
                ? "Bienvenido de nuevo, " + SessionStore.playerName(this) + "…"
                : "Preparando tu partida…"));
        page.addView(new ProgressBar(this));
        setContentView(page);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            if (isFinishing() || isDestroyed()) return;
            startActivity(new Intent(this, MainActivity.class));
            finish();
        }, SPLASH_DURATION_MS);
    }
}
