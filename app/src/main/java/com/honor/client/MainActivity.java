
package com.honor.client;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends Activity {

    private static final String MINECRAFT =
            "com.mojang.minecraftpe";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setGravity(Gravity.CENTER);
        layout.setPadding(32, 32, 32, 32);
        layout.setBackgroundColor(Color.rgb(15, 15, 18));

        TextView title = new TextView(this);
        title.setText("HONOR CLIENT");
        title.setTextColor(Color.WHITE);
        title.setTextSize(30);
        title.setGravity(Gravity.CENTER);

        TextView version = new TextView(this);
        version.setText("BETA 27.0.20");
        version.setTextColor(Color.LTGRAY);
        version.setTextSize(16);
        version.setGravity(Gravity.CENTER);

        Button play = new Button(this);
        play.setText("PLAY MINECRAFT");

        play.setOnClickListener(v -> {
            Intent intent =
                    getPackageManager().getLaunchIntentForPackage(
                            MINECRAFT
                    );

            if (intent != null) {
                startActivity(intent);
            } else {
                Toast.makeText(
                        this,
                        "Minecraft не найден",
                        Toast.LENGTH_LONG
                ).show();
            }
        });

        layout.addView(title);
        layout.addView(version);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        -1, -2
                );

        params.setMargins(0, 40, 0, 0);
        layout.addView(play, params);

        setContentView(layout);
    }
}
