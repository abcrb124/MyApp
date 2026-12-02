
package com.example.imissu;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.graphics.RectF;
import android.view.View;
import android.view.MotionEvent;
import android.speech.tts.TextToSpeech;

import java.util.Locale;

public class MainActivity extends Activity {

    private TextToSpeech tts;
    private boolean ttsReady = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        tts = new TextToSpeech(this, status -> {
            if (status == TextToSpeech.SUCCESS) {
                int result = tts.setLanguage(Locale.US);

                ttsReady = result != TextToSpeech.LANG_MISSING_DATA
                        && result != TextToSpeech.LANG_NOT_SUPPORTED;

                tts.setPitch(0.85f);
                tts.setSpeechRate(0.80f);
            }
        });

        setContentView(new CartoonView());
    }

    private void speakMessage() {
        if (tts != null && ttsReady) {
            tts.speak(
                    "I Miss U",
                    TextToSpeech.QUEUE_FLUSH,
                    null,
                    "miss_message"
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

    class CartoonView extends View {

        Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
        RectF clickArea = new RectF();

        float scale, offsetX, offsetY;

        CartoonView() {
            super(MainActivity.this);
        }

        void fill(Canvas c, int color) {
            p.setColor(color);
            p.setStyle(Paint.Style.FILL);
        }

        void stroke(int color, float width) {
            p.setColor(color);
            p.setStyle(Paint.Style.STROKE);
            p.setStrokeWidth(width);
            p.setStrokeCap(Paint.Cap.ROUND);
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);

            scale = Math.min(getWidth() / 400f,
                    getHeight() / 800f);

            offsetX = (getWidth() - 400 * scale) / 2f;
            offsetY = (getHeight() - 800 * scale) / 2f;

            canvas.save();
            canvas.translate(offsetX, offsetY);
            canvas.scale(scale, scale);

            // Background
            canvas.drawColor(Color.rgb(249, 241, 237));

            // Ground shadow
            fill(canvas, Color.rgb(231, 216, 210));
            canvas.drawOval(80, 670, 320, 695, p);

            // CLICK text
            fill(canvas, Color.rgb(255, 255, 255));
            canvas.drawRoundRect(
                    125, 110, 275, 170,
                    25, 25, p
            );

            fill(canvas, Color.rgb(110, 83, 85));
            p.setTextSize(27);
            p.setTypeface(Typeface.create(
                    "sans-serif-medium", Typeface.BOLD));
            p.setTextAlign(Paint.Align.CENTER);
            canvas.drawText("CLICK", 200, 150, p);

            clickArea.set(120, 100, 280, 180);

            // Hair behind head
            fill(canvas, Color.rgb(55, 43, 40));
            canvas.drawOval(138, 190, 262, 340, p);

            // Ears
            fill(canvas, Color.rgb(242, 190, 153));
            canvas.drawCircle(143, 270, 15, p);
            canvas.drawCircle(257, 270, 15, p);

            // Face
            canvas.drawOval(148, 195, 252, 333, p);

            // Hair
            fill(canvas, Color.rgb(55, 43, 40));

            Path hair = new Path();
            hair.moveTo(145, 255);
            hair.cubicTo(135, 195, 170, 180, 200, 190);
            hair.cubicTo(240, 180, 265, 215, 255, 255);
            hair.cubicTo(235, 230, 220, 230, 210, 242);
            hair.cubicTo(190, 220, 170, 250, 145, 255);
            hair.close();

            canvas.drawPath(hair, p);

            // Eyes
            stroke(Color.rgb(75, 55, 50), 3);
            canvas.drawArc(
                    164, 264, 189, 280,
                    190, 155, false, p
            );

            canvas.drawArc(
                    211, 264, 236, 280,
                    190, 155, false, p
            );

            // Small dry smile
            stroke(Color.rgb(145, 83, 79), 2.5f);
            canvas.drawArc(
                    187, 291, 213, 307,
                    10, 160, false, p
            );

            // Neck
            fill(canvas, Color.rgb(242, 190, 153));
            canvas.drawRoundRect(
                    185, 325, 215, 365,
                    8, 8, p
            );

            // Shirt
            fill(canvas, Color.rgb(112, 139, 153));
            canvas.drawRoundRect(
                    132, 355, 268, 535,
                    25, 25, p
            );

            // Shirt collar
            fill(canvas, Color.rgb(249, 241, 237));

            Path collar = new Path();
            collar.moveTo(180, 355);
            collar.lineTo(200, 380);
            collar.lineTo(220, 355);
            collar.close();

            canvas.drawPath(collar, p);

            // Arms
            fill(canvas, Color.rgb(242, 190, 153));

            canvas.drawRoundRect(
                    110, 370, 137, 520,
                    13, 13, p
            );

            canvas.drawRoundRect(
                    263, 370, 290, 520,
                    13, 13, p
            );

            // Pants
            fill(canvas, Color.rgb(61, 72, 88));

            canvas.drawRoundRect(
                    145, 520, 255, 655,
                    10, 10, p
            );

            // Legs separation
            canvas.drawRect(195, 530, 205, 645, p);

            // Shoes
            fill(canvas, Color.rgb(65, 53, 52));

            canvas.drawRoundRect(
                    130, 642, 195, 670,
                    12, 12, p
            );

            canvas.drawRoundRect(
                    205, 642, 270, 670,
                    12, 12, p
            );

            canvas.restore();
        }

        @Override
        public boolean onTouchEvent(MotionEvent event) {

            if (event.getAction() == MotionEvent.ACTION_UP) {

                float x = (event.getX() - offsetX) / scale;
                float y = (event.getY() - offsetY) / scale;

                if (clickArea.contains(x, y)) {
                    speakMessage();
                }

                performClick();
                return true;
            }

            return true;
        }

        @Override
        public boolean performClick() {
            super.performClick();
            return true;
        }
    }
}
