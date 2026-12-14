package com.example.accessibilitydemo;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        int p = (int)(24 * getResources().getDisplayMetrics().density);
        layout.setPadding(p, p * 2, p, p);
        TextView title = new TextView(this);
        title.setText("Chrome Accessibility Demo"); title.setTextSize(24);
        layout.addView(title);
        TextView info = new TextView(this);
        info.setText("This demo fills Hello World only when you focus an editable, non-password Chrome field with the exact demo accessibility label DemoUsername123. Enable it, open your test webpage in Chrome, and tap the demo field. Disable the service after testing. No data is transmitted.");
        info.setTextSize(16); info.setPadding(0,p,0,p); layout.addView(info);
        Button settings = new Button(this); settings.setText("Open accessibility settings");
        settings.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)));
        layout.addView(settings);
        setContentView(layout);
    }
}
