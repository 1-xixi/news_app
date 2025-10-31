package com.example.myapplication4;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

import androidx.annotation.NonNull;

public class MyView extends View {
    private Paint paint;

    public MyView(Context context) {
        super(context);
        init();
    }
    
    public MyView(Context context, android.util.AttributeSet attrs) {
        super(context, attrs);
        init();
    }
    
    public MyView(Context context, android.util.AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }
    
    private void init() {
        paint = new Paint();
        paint.setColor(Color.RED);
        paint.setStrokeWidth(8f);  // 设置线宽
    }
    @Override
    protected void onDraw(@NonNull Canvas canvas) {
        super.onDraw(canvas);
        // 画一条线
        canvas.drawLine(0, 0, getWidth(), getHeight(), paint);

        // 画个圆
        canvas.drawCircle(getWidth()/2f, getHeight()/2f, 100, paint);

        // 画文字
        paint.setTextSize(60f);
        canvas.drawText("Hello Lili", 100, 200, paint);
    }
}
