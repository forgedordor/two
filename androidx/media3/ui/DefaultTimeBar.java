package androidx.media3.ui;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.media3.ui.DefaultTimeBar;
import defpackage.mee;
import defpackage.mgb;
import defpackage.ohj;
import defpackage.ohp;
import defpackage.ohq;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.Locale;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: PG */
/* loaded from: classes.dex */
public class DefaultTimeBar extends View implements ohq {
    private final CopyOnWriteArraySet A;
    private final Point B;
    private final float C;
    private int D;
    private long E;
    private int F;
    private Rect G;
    private boolean H;
    private long I;
    private long J;
    private long K;
    private long L;
    private int M;
    private long[] N;
    private boolean[] O;
    public final Rect a;
    public ValueAnimator b;
    public float c;
    public boolean d;
    private final Rect e;
    private final Rect f;
    private final Rect g;
    private final Paint h;
    private final Paint i;
    private final Paint j;
    private final Paint k;
    private final Paint l;
    private final Paint m;
    private final Drawable n;
    private final int o;
    private final int p;
    private final int q;
    private final int r;
    private final int s;
    private final int t;
    private final int u;
    private final int v;
    private final int w;
    private final StringBuilder x;
    private final Formatter y;
    private final Runnable z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public DefaultTimeBar(Context context) {
        this(context, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int i(float f, int i) {
        return (int) ((i * f) + 0.5f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long j() {
        long j = this.E;
        if (j != -9223372036854775807L) {
            return j;
        }
        long j2 = this.J;
        if (j2 == -9223372036854775807L) {
            return 0L;
        }
        return j2 / this.D;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long k() {
        if (this.e.width() <= 0 || this.J == -9223372036854775807L) {
            return 0L;
        }
        return (this.g.width() * this.J) / r0.width();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String l() {
        return mgb.L(this.x, this.y, this.K);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void m(float f) {
        Rect rect = this.e;
        this.g.right = mgb.d((int) f, rect.left, rect.right);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void n(long j) {
        this.I = j;
        this.H = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator it = this.A.iterator();
        while (it.hasNext()) {
            ((ohp) it.next()).F(j);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void o() {
        Rect rect = this.f;
        Rect rect2 = this.e;
        rect.set(rect2);
        Rect rect3 = this.g;
        rect3.set(rect2);
        long j = this.H ? this.I : this.K;
        if (this.J > 0) {
            rect.right = Math.min(rect2.left + ((int) ((rect2.width() * this.L) / this.J)), rect2.right);
            rect3.right = Math.min(rect2.left + ((int) ((rect2.width() * j) / this.J)), rect2.right);
        } else {
            rect.right = rect2.left;
            rect3.right = rect2.left;
        }
        invalidate(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void p() {
        Drawable drawable = this.n;
        if (drawable != null && drawable.isStateful() && drawable.setState(getDrawableState())) {
            invalidate();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void q(long j) {
        if (this.I == j) {
            return;
        }
        this.I = j;
        Iterator it = this.A.iterator();
        while (it.hasNext()) {
            ((ohp) it.next()).E(j);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean r(long j) {
        long j2 = this.J;
        if (j2 <= 0) {
            return false;
        }
        long j3 = this.H ? this.I : this.K;
        long jS = mgb.s(j3 + j, 0L, j2);
        if (jS == j3) {
            return false;
        }
        if (this.H) {
            q(jS);
        } else {
            n(jS);
        }
        o();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean s(Drawable drawable, int i) {
        return drawable.setLayoutDirection(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ohq
    public final long a() {
        int iWidth = (int) (this.e.width() / this.C);
        if (iWidth == 0) {
            return Long.MAX_VALUE;
        }
        long j = this.J;
        if (j == 0 || j == -9223372036854775807L) {
            return Long.MAX_VALUE;
        }
        return j / iWidth;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ohq
    public final void b(ohp ohpVar) {
        mee.f(ohpVar);
        this.A.add(ohpVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(boolean z) {
        if (this.b.isStarted()) {
            this.b.cancel();
        }
        this.d = z;
        this.c = 0.0f;
        invalidate(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ohq
    public final void d(long[] jArr, boolean[] zArr, int i) {
        boolean z = true;
        if (i != 0 && (jArr == null || zArr == null)) {
            z = false;
        }
        mee.a(z);
        this.M = i;
        this.N = jArr;
        this.O = zArr;
        o();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final void drawableStateChanged() {
        super.drawableStateChanged();
        p();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ohq
    public final void e(long j) {
        if (this.L == j) {
            return;
        }
        this.L = j;
        o();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ohq
    public final void f(long j) {
        if (this.J == j) {
            return;
        }
        this.J = j;
        if (this.H && j == -9223372036854775807L) {
            h(true);
        }
        o();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ohq
    public final void g(long j) {
        if (this.K == j) {
            return;
        }
        this.K = j;
        setContentDescription(l());
        o();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(boolean z) {
        removeCallbacks(this.z);
        this.H = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator it = this.A.iterator();
        while (it.hasNext()) {
            ((ohp) it.next()).G(this.I, z);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.n;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        canvas.save();
        Rect rect = this.e;
        int iHeight = rect.height();
        int iCenterY = rect.centerY() - (iHeight / 2);
        int i = iCenterY + iHeight;
        long j = 0;
        if (this.J <= 0) {
            canvas2 = canvas;
            canvas2.drawRect(rect.left, iCenterY, rect.right, i, this.j);
        } else {
            Rect rect2 = this.f;
            int i2 = rect2.left;
            int i3 = rect2.right;
            int iMax = Math.max(rect.left, i3);
            Rect rect3 = this.g;
            int iMax2 = Math.max(iMax, rect3.right);
            if (iMax2 < rect.right) {
                canvas.drawRect(iMax2, iCenterY, rect.right, i, this.j);
            }
            int iMax3 = Math.max(i2, rect3.right);
            if (i3 > iMax3) {
                canvas.drawRect(iMax3, iCenterY, i3, i, this.i);
            }
            if (rect3.width() > 0) {
                canvas.drawRect(rect3.left, iCenterY, rect3.right, i, this.h);
            }
            if (this.M != 0) {
                long[] jArr = this.N;
                mee.f(jArr);
                boolean[] zArr = this.O;
                mee.f(zArr);
                int i4 = this.r;
                int i5 = i4 / 2;
                int i6 = 0;
                while (i6 < this.M) {
                    float f = i;
                    float f2 = iCenterY;
                    long j2 = j;
                    int i7 = i6;
                    canvas.drawRect(rect.left + Math.min(rect.width() - i4, Math.max(0, ((int) ((rect.width() * mgb.s(jArr[i6], 0L, this.J)) / this.J)) - i5)), f2, r2 + i4, f, zArr[i7] ? this.l : this.k);
                    i6 = i7 + 1;
                    j = j2;
                }
            }
            canvas2 = canvas;
        }
        if (this.J > j) {
            Rect rect4 = this.g;
            int iD = mgb.d(rect4.right, rect4.left, rect.right);
            Drawable drawable = this.n;
            int iCenterY2 = rect4.centerY();
            if (drawable == null) {
                canvas2.drawCircle(iD, iCenterY2, (int) ((((this.H || isFocused()) ? this.u : isEnabled() ? this.s : this.t) * this.c) / 2.0f), this.m);
            } else {
                int intrinsicWidth = ((int) (drawable.getIntrinsicWidth() * this.c)) / 2;
                int intrinsicHeight = ((int) (drawable.getIntrinsicHeight() * this.c)) / 2;
                drawable.setBounds(iD - intrinsicWidth, iCenterY2 - intrinsicHeight, iD + intrinsicWidth, iCenterY2 + intrinsicHeight);
                drawable.draw(canvas2);
            }
        }
        canvas2.restore();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (!this.H || z) {
            return;
        }
        h(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(l());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(l());
        if (this.J <= 0) {
            return;
        }
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
        accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (isEnabled()) {
            long j = j();
            if (i != 66) {
                switch (i) {
                    case 21:
                        j = -j;
                        if (r(j)) {
                            Runnable runnable = this.z;
                            removeCallbacks(runnable);
                            postDelayed(runnable, 1000L);
                            break;
                        }
                        break;
                    case 22:
                        if (r(j)) {
                        }
                        break;
                    case 23:
                        if (this.H) {
                            h(false);
                            break;
                        }
                        break;
                }
                return true;
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int iMax;
        Rect rect;
        int paddingLeft = getPaddingLeft();
        int i6 = i3 - i;
        int paddingRight = i6 - getPaddingRight();
        int i7 = this.d ? 0 : this.v;
        int i8 = i4 - i2;
        if (this.q == 1) {
            int paddingBottom = i8 - getPaddingBottom();
            int i9 = this.p;
            int paddingBottom2 = i8 - getPaddingBottom();
            int i10 = this.o;
            iMax = (paddingBottom2 - i10) - Math.max(i7 - (i10 / 2), 0);
            i5 = paddingBottom - i9;
        } else {
            i5 = (i8 - this.p) / 2;
            iMax = (i8 - this.o) / 2;
        }
        Rect rect2 = this.a;
        rect2.set(paddingLeft, i5, paddingRight, this.p + i5);
        this.e.set(rect2.left + i7, iMax, rect2.right - i7, this.o + iMax);
        if (Build.VERSION.SDK_INT >= 29 && ((rect = this.G) == null || rect.width() != i6 || this.G.height() != i8)) {
            Rect rect3 = new Rect(0, 0, i6, i8);
            this.G = rect3;
            setSystemGestureExclusionRects(Collections.singletonList(rect3));
        }
        o();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 0) {
            size = this.p;
        } else if (mode != 1073741824) {
            size = Math.min(this.p, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        p();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i) {
        Drawable drawable = this.n;
        if (drawable == null || !s(drawable, i)) {
            return;
        }
        invalidate();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005a  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (isEnabled() && this.J > 0) {
            Point point = this.B;
            point.set((int) motionEvent.getX(), (int) motionEvent.getY());
            int i = point.x;
            int i2 = point.y;
            int action = motionEvent.getAction();
            if (action == 0) {
                float f = i;
                if (this.a.contains((int) f, i2)) {
                    m(f);
                    n(k());
                    o();
                    invalidate();
                    return true;
                }
            } else if (action == 1) {
                if (this.H) {
                    h(motionEvent.getAction() == 3);
                    return true;
                }
            } else if (action != 2) {
                if (action == 3) {
                }
            } else if (this.H) {
                if (i2 < this.w) {
                    int i3 = this.F;
                    m(i3 + ((i - i3) / 3));
                } else {
                    this.F = i;
                    m(i);
                }
                q(k());
                o();
                invalidate();
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (this.J <= 0) {
            return false;
        }
        if (i == 8192) {
            if (r(-j())) {
                h(false);
            }
        } else {
            if (i != 4096) {
                return false;
            }
            if (r(j())) {
                h(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View, defpackage.ohq
    public final void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!this.H || z) {
            return;
        }
        h(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public DefaultTimeBar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, attributeSet);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i, AttributeSet attributeSet2) {
        this(context, attributeSet, i, attributeSet2, 0);
    }

    public DefaultTimeBar(Context context, AttributeSet attributeSet, int i, AttributeSet attributeSet2, int i2) {
        super(context, attributeSet, i);
        this.a = new Rect();
        this.e = new Rect();
        this.f = new Rect();
        this.g = new Rect();
        Paint paint = new Paint();
        this.h = paint;
        Paint paint2 = new Paint();
        this.i = paint2;
        Paint paint3 = new Paint();
        this.j = paint3;
        Paint paint4 = new Paint();
        this.k = paint4;
        Paint paint5 = new Paint();
        this.l = paint5;
        Paint paint6 = new Paint();
        this.m = paint6;
        paint6.setAntiAlias(true);
        this.A = new CopyOnWriteArraySet();
        this.B = new Point();
        float f = context.getResources().getDisplayMetrics().density;
        this.C = f;
        this.w = i(f, -50);
        int i3 = i(f, 4);
        int i4 = i(f, 26);
        int i5 = i(f, 4);
        int i6 = i(f, 12);
        int i7 = i(f, 0);
        int i8 = i(f, 16);
        if (attributeSet2 != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet2, ohj.b, i, i2);
            try {
                Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(10);
                this.n = drawable;
                if (drawable != null) {
                    s(drawable, getLayoutDirection());
                    i4 = Math.max(drawable.getMinimumHeight(), i4);
                }
                this.o = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, i3);
                this.p = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, i4);
                this.q = typedArrayObtainStyledAttributes.getInt(2, 0);
                this.r = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, i5);
                this.s = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, i6);
                this.t = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, i7);
                this.u = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, i8);
                int i9 = typedArrayObtainStyledAttributes.getInt(6, -1);
                int i10 = typedArrayObtainStyledAttributes.getInt(7, -1);
                int i11 = typedArrayObtainStyledAttributes.getInt(4, -855638017);
                int i12 = typedArrayObtainStyledAttributes.getInt(13, 872415231);
                int i13 = typedArrayObtainStyledAttributes.getInt(0, -1291845888);
                int i14 = typedArrayObtainStyledAttributes.getInt(5, 872414976);
                paint.setColor(i9);
                paint6.setColor(i10);
                paint2.setColor(i11);
                paint3.setColor(i12);
                paint4.setColor(i13);
                paint5.setColor(i14);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        } else {
            this.o = i3;
            this.p = i4;
            this.q = 0;
            this.r = i5;
            this.s = i6;
            this.t = i7;
            this.u = i8;
            paint.setColor(-1);
            paint6.setColor(-1);
            paint2.setColor(-855638017);
            paint3.setColor(872415231);
            paint4.setColor(-1291845888);
            paint5.setColor(872414976);
            this.n = null;
        }
        StringBuilder sb = new StringBuilder();
        this.x = sb;
        this.y = new Formatter(sb, Locale.getDefault());
        this.z = new Runnable() { // from class: ofg
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.h(false);
            }
        };
        Drawable drawable2 = this.n;
        if (drawable2 != null) {
            this.v = (drawable2.getMinimumWidth() + 1) / 2;
        } else {
            this.v = (Math.max(this.t, Math.max(this.s, this.u)) + 1) / 2;
        }
        this.c = 1.0f;
        ValueAnimator valueAnimator = new ValueAnimator();
        this.b = valueAnimator;
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: ofh
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                float fFloatValue = ((Float) valueAnimator2.getAnimatedValue()).floatValue();
                DefaultTimeBar defaultTimeBar = this.a;
                defaultTimeBar.c = fFloatValue;
                defaultTimeBar.invalidate(defaultTimeBar.a);
            }
        });
        this.J = -9223372036854775807L;
        this.E = -9223372036854775807L;
        this.D = 20;
        setFocusable(true);
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }
}
