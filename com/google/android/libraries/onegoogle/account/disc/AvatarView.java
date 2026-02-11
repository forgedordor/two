package com.google.android.libraries.onegoogle.account.disc;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.AppCompatImageView;
import android.util.AttributeSet;
import com.google.android.apps.messaging.R;
import defpackage.dxzw;
import defpackage.dyab;
import defpackage.dyvd;
import defpackage.ejwl;
import defpackage.ku;
import defpackage.lbz;
import defpackage.ley;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class AvatarView extends AppCompatImageView {
    public final Paint a;
    public final Paint b;
    public Drawable c;
    public int d;
    public Drawable e;
    public float f;
    public lbz g;
    public boolean h;
    public Runnable i;
    private final Paint j;
    private final Paint k;
    private final RectF l;
    private final Path m;
    private final Path n;
    private final int o;
    private final dxzw p;
    private float q;
    private Drawable r;
    private int s;
    private final RectF t;
    private boolean u;
    private boolean v;
    private int w;
    private int x;
    private boolean y;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AvatarView(Context context) {
        this(context, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(float f, Drawable drawable) {
        boolean z = true;
        if (f != 1.0f && drawable != null && !(drawable instanceof dyab)) {
            z = false;
        }
        ejwl.m(z, "Scaling is not allowed when there is a ring drawable and it's not scalable.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void k(Drawable drawable, Drawable drawable2, boolean z) {
        boolean z2 = true;
        if ((drawable != null || drawable2 != null) && !z) {
            z2 = false;
        }
        ejwl.m(z2, "setting ring/badge is only allowed with allowDecorations");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void l(Canvas canvas) {
        Path path = this.n;
        if (path.isEmpty() || !this.y) {
            return;
        }
        canvas.drawPath(path, this.j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void m() {
        if (getLayerType() != 2) {
            setLayerType(2, null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void n() {
        Path path = this.n;
        path.rewind();
        Rect rect = new Rect();
        if (Math.min(this.w, this.x) != Integer.MIN_VALUE && this.d != Integer.MIN_VALUE) {
            RectF rectF = this.l;
            if (!rectF.isEmpty() && this.q != 0.0f) {
                m();
                float fA = a(this.d) * this.q;
                ejwl.l((this.d == Integer.MIN_VALUE || rectF.isEmpty()) ? false : true);
                int[] iArr = ley.a;
                int layoutDirection = getLayoutDirection();
                float f = rectF.left;
                Paint paint = this.b;
                float strokeWidth = f - (paint.getStrokeWidth() / 2.0f);
                float strokeWidth2 = rectF.right + (paint.getStrokeWidth() / 2.0f);
                float fA2 = a(this.d);
                float f2 = this.o;
                float f3 = (fA2 / 2.0f) - f2;
                float f4 = layoutDirection == 1 ? strokeWidth + f3 : strokeWidth2 - f3;
                float f5 = fA / 2.0f;
                ejwl.l((this.d == Integer.MIN_VALUE || rectF.isEmpty()) ? false : true);
                float strokeWidth3 = (rectF.bottom + (paint.getStrokeWidth() / 2.0f)) - (a(this.d) / 2.0f);
                path.addCircle(f4, strokeWidth3, (f2 * this.q) + f5, Path.Direction.CW);
                new RectF(f4 - f5, strokeWidth3 - f5, f4 + f5, strokeWidth3 + f5).round(rect);
            }
        }
        Drawable drawable = this.r;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Path path2 = this.m;
        if (!path2.isEmpty()) {
            path2.rewind();
        }
        if (!path.isEmpty()) {
            RectF rectF2 = this.l;
            if (!rectF2.isEmpty() && this.y) {
                path2.addOval(rectF2, Path.Direction.CW);
                path2.op(path2, path, Path.Op.DIFFERENCE);
            }
        }
        invalidate();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void o(int i, int i2, int i3) {
        if (i == Integer.MIN_VALUE || i2 == Integer.MIN_VALUE || i3 == Integer.MIN_VALUE) {
            return;
        }
        int iMin = Math.min(i, i2);
        int i4 = (iMin - i3) / 2;
        setPadding(i4, i4, (i + i4) - iMin, (i2 + i4) - iMin);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void p(Drawable drawable, int i) {
        if (drawable == null || i == Integer.MIN_VALUE) {
            return;
        }
        int iC = this.p.c(this.d);
        m();
        Paint paint = this.k;
        Rect rectCopyBounds = drawable.copyBounds();
        int strokeWidth = (iC - i) - ((int) (paint.getStrokeWidth() / 2.0f));
        rectCopyBounds.inset(strokeWidth, strokeWidth);
        this.t.set(rectCopyBounds);
        invalidate();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final int a(int i) {
        Context context = getContext();
        return i > context.getResources().getDimensionPixelSize(R.dimen.og_apd_max_avatar_size_for_medium_badge) ? context.getResources().getDimensionPixelSize(R.dimen.og_apd_large_badge_size) : i > context.getResources().getDimensionPixelSize(R.dimen.og_apd_max_avatar_size_for_small_badge) ? context.getResources().getDimensionPixelSize(R.dimen.og_apd_medium_badge_size) : context.getResources().getDimensionPixelSize(R.dimen.og_apd_small_badge_size);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(int i) {
        if (i != Integer.MIN_VALUE) {
            this.g.accept(Integer.valueOf(this.p.c(i)));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        if (this.u) {
            return;
        }
        this.u = true;
        invalidate();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.support.v7.widget.AppCompatImageView, android.widget.ImageView, android.view.View
    protected final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.r;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidate();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(int i) {
        int i2 = this.d;
        this.d = i;
        if (i2 == Integer.MIN_VALUE) {
            this.i.run();
        }
        o(this.w, this.x, i);
        j();
        c(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(Drawable drawable) {
        Drawable drawable2 = this.r;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.r = drawable;
        k(this.e, drawable, this.u);
        Drawable drawable3 = this.r;
        if (drawable3 != null) {
            drawable3.setCallback(this);
        }
        n();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(boolean z) {
        this.v = z;
        invalidate();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(Drawable drawable) {
        b(this.f, drawable);
        k(drawable, this.r, this.u);
        Drawable drawable2 = this.e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(int i) {
        setTag(R.id.og_avatar_size_hint, Integer.valueOf(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.ImageView, android.view.View, android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        super.invalidateDrawable(drawable);
        if (drawable.equals(this.r) || drawable.equals(this.e)) {
            invalidate();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j() {
        int i;
        if (Math.min(this.w, this.x) == Integer.MIN_VALUE || (i = this.d) == Integer.MIN_VALUE) {
            this.l.setEmpty();
        } else {
            RectF rectF = this.l;
            float f = i;
            rectF.set(0.0f, 0.0f, f, f);
            float f2 = (int) ((r0 - this.d) / 2.0f);
            rectF.offset(f2, f2);
            rectF.inset(1.0f, 1.0f);
            dxzw dxzwVar = this.p;
            int iC = dxzwVar.c(this.d);
            this.k.setStrokeWidth(iC + iC);
            if (this.e != null) {
                RectF rectF2 = new RectF(rectF);
                int iB = dxzwVar.b(this.d);
                int i2 = iC + 1;
                float fRound = ((iB - Math.round(this.f * iB)) / 2) - (i2 + i2);
                rectF2.inset(fRound, fRound);
                Rect rect = new Rect();
                rectF2.roundOut(rect);
                this.e.setBounds(rect);
                p(this.e, this.s);
            }
        }
        n();
        invalidate();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001a  */
    @Override // android.widget.ImageView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onDraw(Canvas canvas) {
        Canvas canvas2;
        float fA;
        int i;
        Drawable drawable = this.e;
        if (drawable != null) {
            drawable.draw(canvas);
            RectF rectF = this.t;
            if (rectF.isEmpty()) {
                canvas2 = canvas;
            } else {
                canvas2 = canvas;
                canvas2.drawArc(rectF, 0.0f, 360.0f, false, this.k);
            }
        }
        if (!this.u || (i = this.d) == Integer.MIN_VALUE) {
            fA = this.f;
        } else {
            float f = this.f;
            dxzw dxzwVar = this.p;
            fA = dxzwVar.a(Math.round(f * dxzwVar.b(i))) / this.d;
        }
        float fMin = Math.min(this.w, this.x) / 2.0f;
        canvas2.scale(fA, fA, fMin, fMin);
        super.onDraw(canvas2);
        if (this.v) {
            Path path = this.m;
            if (path.isEmpty()) {
                RectF rectF2 = this.l;
                if (!rectF2.isEmpty()) {
                    canvas2.drawArc(rectF2, 0.0f, 360.0f, false, this.b);
                    l(canvas2);
                }
            } else {
                l(canvas2);
                canvas2.drawPath(path, this.b);
            }
            Drawable drawable2 = this.r;
            if (drawable2 != null) {
                float fHeight = drawable2.getBounds().height();
                Paint paint = this.b;
                float strokeWidth = (fHeight - paint.getStrokeWidth()) / 2.0f;
                canvas2.drawCircle(r14.centerX(), r14.centerY(), strokeWidth, this.a);
                this.r.draw(canvas2);
                if (this.y) {
                    canvas2.drawCircle(r14.centerX(), r14.centerY(), strokeWidth, paint);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.w = i;
        this.x = i2;
        o(i, i2, this.d);
        j();
        if (this.h) {
            return;
        }
        int iMin = Math.min(i, i2);
        if (this.u) {
            iMin = this.p.a(iMin);
        }
        if (((Integer) dyvd.a(this).e(0)).intValue() < iMin) {
            i(iMin);
        }
        e(iMin);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void setBadgeScale(float f) {
        this.q = f;
        n();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    void setCurrRingThickness(int i) {
        if (i == this.s) {
            return;
        }
        this.s = i;
        p(this.e, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public AvatarView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public AvatarView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Paint paint = new Paint();
        this.a = paint;
        Paint paint2 = new Paint();
        this.b = paint2;
        Paint paint3 = new Paint();
        this.j = paint3;
        Paint paint4 = new Paint();
        this.k = paint4;
        this.l = new RectF();
        this.m = new Path();
        this.n = new Path();
        this.o = getResources().getDimensionPixelSize(R.dimen.og_apd_badge_wrapper_padding);
        this.p = new dxzw(getResources());
        this.d = Integer.MIN_VALUE;
        this.s = Integer.MIN_VALUE;
        this.t = new RectF();
        this.f = 1.0f;
        this.g = new lbz() { // from class: dxyx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.lbz
            public final void accept(Object obj) {
            }
        };
        this.w = Integer.MIN_VALUE;
        this.x = Integer.MIN_VALUE;
        this.i = new Runnable() { // from class: dxyy
            @Override // java.lang.Runnable
            public final void run() {
            }
        };
        this.y = true;
        paint2.setAntiAlias(true);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_OVER));
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(getResources().getDimensionPixelSize(R.dimen.og_border_ring_thickness));
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.FILL);
        paint3.setAntiAlias(true);
        paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint3.setStyle(Paint.Style.FILL);
        paint4.setAntiAlias(true);
        paint4.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        paint4.setStyle(Paint.Style.STROKE);
        this.c = ku.a(context, R.drawable.disc_oval);
    }
}
