package com.cloudykitty.theme;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Color.parseColor("#D9C8FF"));
        root.setGravity(Gravity.CENTER);
        root.setPadding(40, 40, 40, 40);

        // القطة
        TextView cat = new TextView(this);
        cat.setText("😺☁️🌙");
        cat.setTextSize(72);
        cat.setGravity(Gravity.CENTER);
        root.addView(cat);

        // النص
        TextView txt = new TextView(this);
        txt.setText("Cloudy Kitty");
        txt.setTextColor(Color.parseColor("#5E4B8B"));
        txt.setTextSize(28);
        txt.setGravity(Gravity.CENTER);
        txt.setPadding(0, 20, 0, 40);
        root.addView(txt);

        // أزرار صوفية
        String[] icons = {"✈️", "📡", "📶", "🔵"};
        for (String icon : icons) {
            TextView btn = new TextView(this);
            btn.setText(icon);
            btn.setTextSize(32);
            btn.setGravity(Gravity.CENTER);
            btn.setPadding(30, 30, 30, 30);

            GradientDrawable circle = new GradientDrawable();
            circle.setShape(GradientDrawable.OVAL);
            circle.setColor(Color.parseColor("#FAF7FF"));
            circle.setStroke(6, Color.parseColor("#B79CFF"));
            btn.setBackground(circle);

            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(180, 180);
            lp.setMargins(0, 10, 0, 10);
            root.addView(btn, lp);
        }

        setContentView(root);
    }
}
