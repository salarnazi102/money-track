package com.example.moneytrack;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

public class DonutChartView extends View {

    private float[] percentages = {45f, 25f, 20f, 10f};
    private int[] colors = {
            Color.parseColor("#10B981"), // Housing (green)
            Color.parseColor("#3B82F6"), // Food & drink (blue)
            Color.parseColor("#F59E0B"), // Groceries (amber)
            Color.parseColor("#A78BFA")  // Transport (purple)
    };

    private final Paint segmentPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF ovalRect = new RectF();

    public DonutChartView(Context context) {
        super(context);
        init();
    }

    public DonutChartView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public DonutChartView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        segmentPaint.setStyle(Paint.Style.STROKE);
        segmentPaint.setStrokeCap(Paint.Cap.BUTT);
    }

    public void setSlices(float[] percentages, int[] colors) {
        if (percentages != null && colors != null && percentages.length == colors.length) {
            this.percentages = percentages;
            this.colors = colors;
            invalidate();
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float strokeWidth = dpToPx(20);
        segmentPaint.setStrokeWidth(strokeWidth);

        float halfStroke = strokeWidth / 2f + dpToPx(2);
        ovalRect.set(halfStroke, halfStroke, getWidth() - halfStroke, getHeight() - halfStroke);

        float startAngle = -90f;
        float gapAngle = 2.5f;

        for (int i = 0; i < percentages.length; i++) {
            float sweep = (percentages[i] / 100f) * 360f;
            float drawSweep = Math.max(0f, sweep - gapAngle);
            segmentPaint.setColor(colors[i]);
            canvas.drawArc(ovalRect, startAngle, drawSweep, false, segmentPaint);
            startAngle += sweep;
        }
    }

    private float dpToPx(float dp) {
        return dp * getResources().getDisplayMetrics().density;
    }
}