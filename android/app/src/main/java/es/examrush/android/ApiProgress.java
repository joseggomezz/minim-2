package es.examrush.android;

import android.app.Activity;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

final class ApiProgress {
    private ApiProgress() {}

    static <T> void enqueue(Activity activity, Call<T> call, Callback<T> callback) {
        AlertDialog dialog = createDialog(activity);
        if (!activity.isFinishing() && !activity.isDestroyed()) dialog.show();

        call.enqueue(new Callback<>() {
            private void hide() {
                if (dialog.isShowing()) dialog.dismiss();
            }

            @Override public void onResponse(Call<T> completedCall, Response<T> response) {
                hide();
                callback.onResponse(completedCall, response);
            }

            @Override public void onFailure(Call<T> failedCall, Throwable error) {
                hide();
                callback.onFailure(failedCall, error);
            }
        });
    }

    private static AlertDialog createDialog(Activity activity) {
        LinearLayout content = new LinearLayout(activity);
        content.setOrientation(LinearLayout.HORIZONTAL);
        content.setGravity(android.view.Gravity.CENTER_VERTICAL);
        content.setPadding(48, 36, 48, 36);

        ProgressBar spinner = new ProgressBar(activity);
        content.addView(spinner, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT,
                ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView message = new TextView(activity);
        message.setText("Conectando con Exam Rush…");
        message.setTextSize(16);
        LinearLayout.LayoutParams messageParams = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1);
        messageParams.leftMargin = 32;
        content.addView(message, messageParams);

        return new AlertDialog.Builder(activity)
                .setView(content)
                .setCancelable(false)
                .create();
    }
}
