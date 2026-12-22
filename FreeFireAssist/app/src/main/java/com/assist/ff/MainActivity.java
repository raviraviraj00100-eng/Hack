package com.assist.ff;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.Toast;

public class MainActivity extends Activity {
    private static final int REQ_OVERLAY = 1001;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(40, 80, 40, 40);

        Button btnOverlay = new Button(this);
        btnOverlay.setText("Grant Overlay Permission");
        btnOverlay.setOnClickListener(v -> requestOverlay());

        Button btnAccess = new Button(this);
        btnAccess.setText("Enable Accessibility");
        btnAccess.setOnClickListener(v -> {
            Intent i = new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS);
            startActivity(i);
        });

        Button btnStart = new Button(this);
        btnStart.setText("Start Assist");
        btnStart.setOnClickListener(v -> {
            if (!Settings.canDrawOverlays(this)) {
                Toast.makeText(this, "Overlay permission required", Toast.LENGTH_SHORT).show();
                return;
            }
            startService(new Intent(this, OverlayService.class));
            Toast.makeText(this, "Assist started", Toast.LENGTH_SHORT).show();
        });

        Button btnStop = new Button(this);
        btnStop.setText("Stop");
        btnStop.setOnClickListener(v -> {
            stopService(new Intent(this, OverlayService.class));
            Toast.makeText(this, "Stopped", Toast.LENGTH_SHORT).show();
        });

        root.addView(btnOverlay);
        root.addView(btnAccess);
        root.addView(btnStart);
        root.addView(btnStop);
        setContentView(root);
    }

    private void requestOverlay() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            if (!Settings.canDrawOverlays(this)) {
                Intent i = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                        Uri.parse("package:" + getPackageName()));
                startActivityForResult(i, REQ_OVERLAY);
            }
        }
    }
}