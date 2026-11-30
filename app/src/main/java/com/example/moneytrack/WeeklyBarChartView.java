package com.example.moneytrack;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;

import androidx.annotation.Nullable;

public class WeeklyBarChartView extends View {

    private final String[] dayLabels = {"M", "T", "W", "T", "F", "S", "S"};
    private float[] values = {0.32f, 0.58f, 0.28f, 0.88f, 0.52f, 0.38f, 0.56f};
    private int highlightIndex = 3; // Thursday highlighted in emerald

    private final Paint barPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint gridPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final RectF barRect = new RectF();

    public WeeklyBarChartView(Context context) {
        super(context);
        init();
    }

    public WeeklyBarChartView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
        init();
    }

    public WeeklyBarChartView(Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init();
    }

    private void init() {
        gridPaint.setColor(Color.parseColor("#E5E7EB"));
        gridPaint.setStrokeWidth(dpToPx(1));

        textPaint.setColor(Color.parseColor("#64748B"));
        textPaint.setTextSize(spToPx(11));
        textPaint.setTextAlign(Paint.Align.CENTER);
    }

    public void setWeeklyData(float[] normalizedValues, int highlightIdx) {
        if (normalizedValues != null && normalizedValues.length == 7) {
            this.values = normalizedValues;
            this.highlightIndex = highlightIdx;
            invalidate();
        }
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float labelAreaHeight = dpToPx(22);
        float topPadding = dpToPx(6);
        float chartBottom = getHeight() - labelAreaHeight;
        float chartTop = topPadding;
        float chartHeight = Math.max(1f, chartBottom - chartTop);

        // Subtle horizontal grid lines
        float midY = chartTop + chartHeight * 0.5f;
        canvas.drawLine(0, chartTop, getWidth(), chartTop, gridPaint);
        canvas.drawLine(0, midY, getWidth(), midY, gridPaint);
        canvas.drawLine(0, chartBottom, getWidth(), chartBottom, gridPaint);

        int count = dayLabels.length;
        float slotWidth = getWidth() / (float) count;
        float barWidth = Math.min(dpToPx(28), slotWidth * 0.52f);
        float radius = dpToPx(7);

        for (int i = 0; i < count; i++) {
            float centerX = slotWidth * i + slotWidth / 2f;
            float clamped = Math.max(0.08f, Math.min(1f, values[i]));
            float barHeight = clamped * chartHeight;
            float left = centerX - barWidth / 2f;
            float right = centerX + barWidth / 2f;
            float top = chartBottom - barHeight;

            barPaint.setColor(i == highlightIndex
                    ? Color.parseColor("#10B981")
                    : Color.parseColor("#A7F3D0"));

            barRect.set(left, top, right, chartBottom);
            canvas.drawRoundRect(barRect, radius, radius, barPaint);

            canvas.drawText(dayLabels[i], centerX, getHeight() - dpToPx(4), textPaint);
        }
    }

    private float dpToPx(float dp) {
        return dp * getResources().getDisplayMetrics().density;
    }

    private float spToPx(float sp) {
        return sp * getResources().getDisplayMetrics().scaledDensity;
    }
}