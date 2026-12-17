package es.examrush.android;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import static es.examrush.android.ApiModels.*;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout page = Ui.page(this); page.addView(Ui.text(this, "Login"));
        var back = Ui.button(this, "Volver"); page.addView(back); back.setOnClickListener(v -> finish());
        var email = Ui.input(this, "Email"); var password = Ui.input(this, "Contraseña"); password.setInputType(129);
        page.addView(email); page.addView(password); var submit = Ui.button(this, "Entrar"); page.addView(submit);
        submit.setOnClickListener(v -> ApiProgress.enqueue(this, ApiClient.api().login(new Login(email.getText().toString().trim(), password.getText().toString())), new Callback<>() {
            @Override public void onResponse(Call<Jugador> call, Response<Jugador> response) {
                if (!response.isSuccessful() || response.body() == null) { Toast.makeText(LoginActivity.this, Ui.errorMessage(response), Toast.LENGTH_LONG).show(); return; }
                Jugador player = response.body();
                SessionStore.save(LoginActivity.this, player);
                // Vuelve al menú, que ahora enseña las opciones de jugador con sesión
                MainActivity.open(LoginActivity.this);
            }
            @Override public void onFailure(Call<Jugador> call, Throwable error) { Toast.makeText(LoginActivity.this, "No se pudo conectar con la API.", Toast.LENGTH_LONG).show(); }
        }));
        setContentView(page);
    }
}
