package es.examrush.android;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import static es.examrush.android.ApiModels.*;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class RegisterActivity extends AppCompatActivity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout page = Ui.page(this); page.addView(Ui.text(this, "Registro de jugador"));
        var back = Ui.button(this, "Volver"); page.addView(back); back.setOnClickListener(v -> finish());
        var name = Ui.input(this, "Nombre"); var email = Ui.input(this, "Email"); var password = Ui.input(this, "Contraseña (mínimo 6 caracteres)");
        var password2 = Ui.input(this, "Repite la contraseña");
        password.setInputType(129); password2.setInputType(129);
        page.addView(name); page.addView(email); page.addView(password); page.addView(password2);
        var submit = Ui.button(this, "Crear cuenta"); page.addView(submit);
        submit.setOnClickListener(v -> {
            String n = name.getText().toString().trim(), e = email.getText().toString().trim(), p = password.getText().toString(), p2 = password2.getText().toString();
            if (n.isEmpty() || e.isEmpty() || p.length() < 6) { Toast.makeText(this, "Completa los campos correctamente.", Toast.LENGTH_SHORT).show(); return; }
            if (!p.equals(p2)) { Toast.makeText(this, "Las contraseñas no coinciden.", Toast.LENGTH_SHORT).show(); return; }
            ApiProgress.enqueue(this, ApiClient.api().register(new Registro(n,e,p,p2)), new Callback<>() {
                @Override public void onResponse(Call<Jugador> call, Response<Jugador> response) {
                    if (response.isSuccessful()) { Toast.makeText(RegisterActivity.this, "Cuenta creada.", Toast.LENGTH_SHORT).show(); startActivity(new Intent(RegisterActivity.this, LoginActivity.class)); finish(); }
                    else Toast.makeText(RegisterActivity.this, Ui.errorMessage(response), Toast.LENGTH_LONG).show();
                }
                @Override public void onFailure(Call<Jugador> call, Throwable error) { Toast.makeText(RegisterActivity.this, "No se pudo conectar con la API.", Toast.LENGTH_LONG).show(); }
            });
        });
        setContentView(page);
    }
}
