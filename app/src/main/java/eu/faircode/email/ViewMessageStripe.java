package eu.faircode.email;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

public class ViewMessageStripe extends ViewStripe {
    private boolean roundTop = true;
    private boolean roundBottom = true;

    public ViewMessageStripe(@NonNull Context context) {
        super(context);
    }

    public ViewMessageStripe(@NonNull Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);
    }

    public ViewMessageStripe(@NonNull Context context, @Nullable AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
    }

    public void setGroupCorners(boolean top, boolean bottom) {
        if (roundTop != top || roundBottom != bottom) {
            roundTop = top;
            roundBottom = bottom;
            invalidate();
        }
    }

    @Override
    public void draw(Canvas canvas) {
        float radius = Helper.dp2pixels(getContext(), 16);
        Path clip = new Path();
        clip.addRoundRect(new RectF(0, 0, Math.max(getWidth(), radius * 2), getHeight()),
                new float[]{roundTop ? radius : 0, roundTop ? radius : 0,
                        0, 0, 0, 0,
                        roundBottom ? radius : 0, roundBottom ? radius : 0},
                Path.Direction.CW);
        canvas.save();
        canvas.clipPath(clip);
        super.draw(canvas);
        canvas.restore();
    }
}
