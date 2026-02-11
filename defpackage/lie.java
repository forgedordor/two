package defpackage;

import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class lie implements View.OnTouchListener {
    private static final int f = ViewConfiguration.getTapTimeout();
    final lic a;
    final View b;
    boolean c;
    boolean d;
    boolean e;
    private final Interpolator g;
    private Runnable h;
    private final float[] i;
    private final float[] j;
    private final int k;
    private final float[] l;
    private final float[] m;
    private final float[] n;
    private boolean o;
    private boolean p;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lie(View view) {
        lic licVar = new lic();
        this.a = licVar;
        this.g = new AccelerateInterpolator();
        float[] fArr = {0.0f, 0.0f};
        this.i = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.j = fArr2;
        float[] fArr3 = {0.0f, 0.0f};
        this.l = fArr3;
        float[] fArr4 = {0.0f, 0.0f};
        this.m = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.n = fArr5;
        this.b = view;
        DisplayMetrics displayMetrics = Resources.getSystem().getDisplayMetrics();
        float f2 = displayMetrics.density * 1575.0f;
        float f3 = displayMetrics.density * 315.0f;
        float f4 = ((int) (f2 + 0.5f)) / 1000.0f;
        fArr5[0] = f4;
        fArr5[1] = f4;
        float f5 = ((int) (f3 + 0.5f)) / 1000.0f;
        fArr4[0] = f5;
        fArr4[1] = f5;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.k = f;
        licVar.a = 500;
        licVar.b = 500;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static float a(float f2, float f3, float f4) {
        return f2 > f4 ? f4 : f2 < f3 ? f3 : f2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final float f(int i, float f2, float f3, float f4) {
        float fA;
        float interpolation;
        float fA2 = a(this.i[i] * f3, 0.0f, this.j[i]);
        float fG = g(f3 - f2, fA2) - g(f2, fA2);
        if (fG < 0.0f) {
            interpolation = -this.g.getInterpolation(-fG);
        } else {
            if (fG <= 0.0f) {
                fA = 0.0f;
                if (fA != 0.0f) {
                    return 0.0f;
                }
                float f5 = this.l[i];
                float f6 = this.m[i];
                float f7 = this.n[i];
                float f8 = f5 * f4;
                return fA > 0.0f ? a(fA * f8, f6, f7) : -a((-fA) * f8, f6, f7);
            }
            interpolation = this.g.getInterpolation(fG);
        }
        fA = a(interpolation, -1.0f, 1.0f);
        if (fA != 0.0f) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final float g(float f2, float f3) {
        if (f3 != 0.0f && f2 < f3) {
            if (f2 >= 0.0f) {
                return 1.0f - (f2 / f3);
            }
            if (this.e) {
                return 1.0f;
            }
        }
        return 0.0f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h() {
        int i = 0;
        if (this.c) {
            this.e = false;
            return;
        }
        lic licVar = this.a;
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        int i2 = (int) (jCurrentAnimationTimeMillis - licVar.e);
        int i3 = licVar.b;
        if (i2 > i3) {
            i = i3;
        } else if (i2 >= 0) {
            i = i2;
        }
        licVar.i = i;
        licVar.h = licVar.a(jCurrentAnimationTimeMillis);
        licVar.g = jCurrentAnimationTimeMillis;
    }

    public abstract boolean b(int i);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean c() {
        lic licVar = this.a;
        float f2 = licVar.d;
        float fAbs = f2 / Math.abs(f2);
        Math.abs(licVar.c);
        int i = (int) fAbs;
        return i != 0 && b(i);
    }

    public abstract void d(int i);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(boolean z) {
        if (this.p && !z) {
            h();
        }
        this.p = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0017  */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i;
        if (this.p) {
            int actionMasked = motionEvent.getActionMasked();
            if (actionMasked == 0) {
                this.d = true;
                this.o = false;
            } else if (actionMasked == 1) {
                h();
            } else if (actionMasked != 2) {
                if (actionMasked == 3) {
                }
            }
            float x = motionEvent.getX();
            float width = view.getWidth();
            View view2 = this.b;
            float f2 = f(0, x, width, view2.getWidth());
            float f3 = f(1, motionEvent.getY(), view.getHeight(), view2.getHeight());
            lic licVar = this.a;
            licVar.c = f2;
            licVar.d = f3;
            if (!this.e && c()) {
                if (this.h == null) {
                    this.h = new lid(this);
                }
                this.e = true;
                this.c = true;
                if (this.o || (i = this.k) <= 0) {
                    this.h.run();
                } else {
                    Runnable runnable = this.h;
                    int[] iArr = ley.a;
                    view2.postOnAnimationDelayed(runnable, i);
                }
                this.o = true;
            }
        }
        return false;
    }
}
