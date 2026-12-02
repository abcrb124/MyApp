
package com.example.imissu;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.view.View;
import android.speech.tts.TextToSpeech;
import java.util.Locale;

public class MainActivity extends Activity {

    private TextToSpeech tts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                tts.setLanguage(Locale.US);
                tts.setPitch(0.85f);
                tts.setSpeechRate(0.82f);
            }
        });

        View screen = new CartoonView();

        screen.setOnClickListener(v -> {
            if (tts != null) {
                tts.speak(
                    "I Miss U",
                    TextToSpeech.QUEUE_FLUSH,
                    null,
                    "miss_message"
                );
            }
        });

        setContentView(screen);
    }

    class CartoonView extends View {

        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);

        CartoonView() {
            super(MainActivity.this);
        }

        void paint(Canvas c, int color) {
            p.setColor(color);
            p.setStyle(Paint.Style.FILL);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);

            float w = getWidth();
            float h = getHeight();

            canvas.drawColor(Color.rgb(248, 241, 238));

            float cx = w / 2f;
            float cy = h / 2f;

            // CLICK TEXT
            paint(canvas, Color.rgb(115, 91, 94));
            p.setTypeface(Typeface.create(
                "sans-serif-medium", Typeface.BOLD));
            p.setTextSize(32);
            p.setTextAlign(Paint.Align.CENTER);
            canvas.drawText("CLICK", cx, cy - 225, p);

            // Head
            paint(canvas, Color.rgb(245, 194, 155));
            canvas.drawCircle(cx, cy - 105, 65, p);

            // Hair
            paint(canvas, Color.rgb(55, 43, 40));
            canvas.drawArc(
                cx - 66, cy - 178,
                cx + 66, cy - 65,
                180, 180, true, p
            );

            canvas.drawCircle(cx - 35, cy - 163, 25, p);
            canvas.drawCircle(cx, cy - 174, 27, p);
            canvas.drawCircle(cx + 33, cy - 162, 25, p);

            // Eyes
            paint(canvas, Color.rgb(55, 45, 43));
            canvas.drawCircle(cx - 23, cy - 108, 4, p);
            canvas.drawCircle(cx + 23, cy - 108, 4, p);

            // Small dry smile
            p.setColor(Color.rgb(125, 75, 70));
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(2.5f);
            canvas.drawArc(
                cx - 13, cy - 91,
                cx + 13, cy - 78,
                10, 160, false, p
            );
            p.setStyle(Paint.Style.FILL);

            // Neck
            paint(canvas, Color.rgb(245, 194, 155));
            canvas.drawRect(
                cx - 15, cy - 47,
                cx + 15, cy - 20, p
            );

            // Body / Shirt
            paint(canvas, Color.rgb(113, 137, 153));
            canvas.drawRoundRect(
                cx - 58, cy - 25,
                cx + 58, cy + 112,
                22, 22, p
            );

            // Arms
            paint(canvas, Color.rgb(245, 194, 155));
            canvas.drawRoundRect(
                cx - 78, cy - 15,
                cx - 55, cy + 105,
                12, 12, p
            );
            canvas.drawRoundRect(
                cx + 55, cy - 15,
                cx + 78, cy + 105,
                12, 12, p
            );

            // Pants
            paint(canvas, Color.rgb(55, 66, 82));
            canvas.drawRect(
                cx - 52, cy + 100,
                cx + 52, cy + 175, p
            );

            // Legs
            canvas.drawRect(
                cx - 48, cy + 165,
                cx - 12, cy + 255, p
            );
            canvas.drawRect(
                cx + 12, cy + 165,
                cx + 48, cy + 255, p
            );

            // Shoes
            paint(canvas, Color.rgb(65, 53, 52));
            canvas.drawRoundRect(
                cx - 58, cy + 240,
                cx - 5, cy + 260,
                12, 12, p
            );
            canvas.drawRoundRect(
                cx + 5, cy + 240,
                cx + 58, cy + 260,
                12, 12, p
            );
        }
    }

    @Override
    protected void onDestroy() {
        if (tts != null) {
            tts.stop();
            tts.shutdown();
        }
        super.onDestroy();
    }
}
