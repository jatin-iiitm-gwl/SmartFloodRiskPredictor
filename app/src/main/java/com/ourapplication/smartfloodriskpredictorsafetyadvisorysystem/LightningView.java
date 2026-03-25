package com.ourapplication.smartfloodriskpredictorsafetyadvisorysystem;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

import java.util.Random;

public class LightningView extends View {

    private Paint paint;
    private Random random;

    public LightningView(Context context) {
        super(context);
        paint = new Paint();
        paint.setColor(Color.WHITE);
        paint.setStrokeWidth(6f);
        random = new Random();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        int startX = getWidth() / 2;
        int startY = 0;

        for (int i = 0; i < 12; i++) {
            int endX = startX + random.nextInt(120) - 60;
            int endY = startY + 100;

            canvas.drawLine(startX, startY, endX, endY, paint);

            startX = endX;
            startY = endY;
        }

        postInvalidateDelayed(50);
    }
}