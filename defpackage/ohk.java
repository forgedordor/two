package defpackage;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ohk {
    public StaticLayout A;
    public int B;
    public int C;
    public int D;
    public Rect E;
    private final float F;
    private final float G;
    private final float H;
    private final Paint I;
    private final Paint J;
    public final float a;
    public final float b;
    public final TextPaint c;
    public CharSequence d;
    public Layout.Alignment e;
    public Bitmap f;
    public float g;
    public int h;
    public int i;
    public float j;
    public int k;
    public float l;
    public float m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public float s;
    public float t;
    public float u;
    public int v;
    public int w;
    public int x;
    public int y;
    public StaticLayout z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ohk(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(null, new int[]{R.attr.lineSpacingExtra, R.attr.lineSpacingMultiplier}, 0, 0);
        this.b = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.a = typedArrayObtainStyledAttributes.getFloat(1, 1.0f);
        typedArrayObtainStyledAttributes.recycle();
        float f = context.getResources().getDisplayMetrics().densityDpi;
        float fRound = Math.round((f + f) / 160.0f);
        this.F = fRound;
        this.G = fRound;
        this.H = fRound;
        TextPaint textPaint = new TextPaint();
        this.c = textPaint;
        textPaint.setAntiAlias(true);
        textPaint.setSubpixelText(true);
        Paint paint = new Paint();
        this.I = paint;
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        Paint paint2 = new Paint();
        this.J = paint2;
        paint2.setAntiAlias(true);
        paint2.setFilterBitmap(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0073, code lost:
    
        if (r10 == 4) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, boolean z) {
        Canvas canvas2;
        if (!z) {
            mee.f(this.E);
            mee.f(this.f);
            canvas.drawBitmap(this.f, (Rect) null, this.E, this.J);
            return;
        }
        StaticLayout staticLayout = this.z;
        StaticLayout staticLayout2 = this.A;
        if (staticLayout == null || staticLayout2 == null) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(this.B, this.C);
        if (Color.alpha(this.p) > 0) {
            Paint paint = this.I;
            paint.setColor(this.p);
            canvas2 = canvas;
            canvas2.drawRect(-this.D, 0.0f, staticLayout.getWidth() + this.D, staticLayout.getHeight(), paint);
        } else {
            canvas2 = canvas;
        }
        int i = this.r;
        boolean z2 = true;
        if (i == 1) {
            TextPaint textPaint = this.c;
            textPaint.setStrokeJoin(Paint.Join.ROUND);
            textPaint.setStrokeWidth(this.F);
            textPaint.setColor(this.q);
            textPaint.setStyle(Paint.Style.FILL_AND_STROKE);
            staticLayout2.draw(canvas2);
        } else if (i == 2) {
            TextPaint textPaint2 = this.c;
            float f = this.G;
            float f2 = this.H;
            textPaint2.setShadowLayer(f, f2, f2, this.q);
        } else {
            if (i == 3) {
                if (i != 3) {
                }
                int i2 = !z2 ? -1 : this.q;
                int i3 = z2 ? this.q : -1;
                float f3 = this.G;
                TextPaint textPaint3 = this.c;
                textPaint3.setColor(this.n);
                textPaint3.setStyle(Paint.Style.FILL);
                float f4 = f3 / 2.0f;
                float f5 = -f4;
                textPaint3.setShadowLayer(f3, f5, f5, i2);
                staticLayout2.draw(canvas2);
                textPaint3.setShadowLayer(f3, f4, f4, i3);
            }
            z2 = false;
            if (!z2) {
            }
            if (z2) {
            }
            float f32 = this.G;
            TextPaint textPaint32 = this.c;
            textPaint32.setColor(this.n);
            textPaint32.setStyle(Paint.Style.FILL);
            float f42 = f32 / 2.0f;
            float f52 = -f42;
            textPaint32.setShadowLayer(f32, f52, f52, i2);
            staticLayout2.draw(canvas2);
            textPaint32.setShadowLayer(f32, f42, f42, i3);
        }
        TextPaint textPaint4 = this.c;
        textPaint4.setColor(this.n);
        textPaint4.setStyle(Paint.Style.FILL);
        staticLayout.draw(canvas2);
        textPaint4.setShadowLayer(0.0f, 0.0f, 0.0f, 0);
        canvas2.restoreToCount(iSave);
    }
}
