package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.compose.ui.platform.AndroidComposeView;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class joy extends View implements jfe {
    public static Method a;
    public static Field b;
    public static boolean c;
    public static boolean d;
    private static final fdat g = jow.a;
    private static final ViewOutlineProvider h = new jov();
    public final jnt e;
    public boolean f;
    private final AndroidComposeView i;
    private final jmq j;
    private fdat k;
    private fdae l;
    private boolean m;
    private Rect n;
    private ikb o;
    private boolean p;
    private final ijc q;
    private final jnn r;
    private long s;
    private boolean t;
    private int u;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public joy(AndroidComposeView androidComposeView, jmq jmqVar, fdat fdatVar, fdae fdaeVar) {
        super(androidComposeView.getContext());
        this.i = androidComposeView;
        this.j = jmqVar;
        this.k = fdatVar;
        this.l = fdaeVar;
        this.e = new jnt();
        this.q = new ijc();
        this.r = new jnn(g);
        this.s = ikz.a;
        this.t = true;
        setWillNotDraw(false);
        jmqVar.addView(this);
        View.generateViewId();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ikd n() {
        if (!getClipToOutline()) {
            return null;
        }
        jnt jntVar = this.e;
        if (jntVar.d()) {
            return null;
        }
        return jntVar.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void o() {
        Rect rect;
        if (this.m) {
            Rect rect2 = this.n;
            if (rect2 == null) {
                this.n = new Rect(0, 0, getWidth(), getHeight());
            } else {
                rect2.set(0, 0, getWidth(), getHeight());
            }
            rect = this.n;
        } else {
            rect = null;
        }
        setClipBounds(rect);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void p(boolean z) {
        if (z != this.f) {
            this.f = z;
            this.i.I(this, z);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void q() {
        setOutlineProvider(this.e.a() != null ? h : null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfe
    public final long a(long j, boolean z) {
        return z ? this.r.b(this, j) : this.r.a(this, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfe
    public final void b() {
        p(false);
        AndroidComposeView androidComposeView = this.i;
        androidComposeView.L();
        this.k = null;
        this.l = null;
        androidComposeView.R(this);
        this.j.removeViewInLayout(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfe
    public final void c(ijb ijbVar, ini iniVar) {
        boolean z = getElevation() > 0.0f;
        this.p = z;
        if (z) {
            ijbVar.i();
        }
        this.j.a(ijbVar, this, getDrawingTime());
        if (this.p) {
            ijbVar.c();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfe
    public final void d(float[] fArr) {
        float[] fArrG = this.r.g(this);
        if (fArrG != null) {
            iju.e(fArr, fArrG);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final void dispatchDraw(Canvas canvas) {
        boolean z;
        iic iicVar = this.q.a;
        Canvas canvas2 = iicVar.a;
        iicVar.a = canvas;
        if (n() == null && canvas.isHardwareAccelerated()) {
            z = false;
        } else {
            iicVar.l();
            this.e.c(iicVar);
            z = true;
        }
        fdat fdatVar = this.k;
        if (fdatVar != null) {
            fdatVar.a(iicVar, null);
        }
        if (z) {
            iicVar.j();
        }
        iicVar.a = canvas2;
        p(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfe
    public final void e(ihp ihpVar, boolean z) {
        if (z) {
            this.r.e(this, ihpVar);
        } else {
            this.r.d(this, ihpVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfe
    public final void f(long j) {
        int iA = kjb.a(j);
        if (iA != getLeft()) {
            offsetLeftAndRight(iA - getLeft());
            this.r.c();
        }
        int iB = kjb.b(j);
        if (iB != getTop()) {
            offsetTopAndBottom(iB - getTop());
            this.r.c();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfe
    public final void g(long j) {
        int i = (int) (4294967295L & j);
        int i2 = (int) (j >> 32);
        if (i2 == getWidth() && i == getHeight()) {
            return;
        }
        setPivotX(ikz.a(this.s) * i2);
        setPivotY(ikz.b(this.s) * i);
        q();
        layout(getLeft(), getTop(), getLeft() + i2, getTop() + i);
        o();
        this.r.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfe
    public final void h(fdat fdatVar, fdae fdaeVar) {
        this.j.addView(this);
        this.r.f();
        this.m = false;
        this.p = false;
        this.s = ikz.a;
        this.k = fdatVar;
        this.l = fdaeVar;
        p(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return this.t;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfe
    public final void i(float[] fArr) {
        iju.e(fArr, this.r.h(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View, defpackage.jfe
    public final void invalidate() {
        if (this.f) {
            return;
        }
        p(true);
        super.invalidate();
        this.i.invalidate();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfe
    public final void j() {
        if (!this.f || d) {
            return;
        }
        jox.a(this);
        p(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x017e  */
    @Override // defpackage.jfe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(ikl iklVar) {
        int i;
        fdae fdaeVar;
        int i2 = iklVar.a | this.u;
        if ((i2 & 4096) != 0) {
            long j = iklVar.n;
            this.s = j;
            setPivotX(ikz.a(j) * getWidth());
            setPivotY(ikz.b(this.s) * getHeight());
        }
        if ((i2 & 1) != 0) {
            setScaleX(iklVar.b);
        }
        if ((i2 & 2) != 0) {
            setScaleY(iklVar.c);
        }
        if ((i2 & 4) != 0) {
            setAlpha(iklVar.d);
        }
        if ((i2 & 8) != 0) {
            setTranslationX(iklVar.e);
        }
        if ((i2 & 16) != 0) {
            setTranslationY(iklVar.f);
        }
        if ((i2 & 32) != 0) {
            setElevation(iklVar.g);
        }
        if ((i2 & 1024) != 0) {
            setRotation(iklVar.l);
        }
        if ((i2 & 256) != 0) {
            setRotationX(iklVar.j);
        }
        if ((i2 & 512) != 0) {
            setRotationY(iklVar.k);
        }
        if ((i2 & 2048) != 0) {
            setCameraDistance(iklVar.m * getResources().getDisplayMetrics().densityDpi);
        }
        boolean z = false;
        boolean z2 = n() != null;
        boolean z3 = iklVar.p;
        boolean z4 = z3 && iklVar.o != ikj.a;
        if ((i2 & 24576) != 0) {
            this.m = z3 && iklVar.o == ikj.a;
            o();
            setClipToOutline(z4);
        }
        jnt jntVar = this.e;
        boolean zF = jntVar.f(iklVar.x, iklVar.d, z4, iklVar.g, iklVar.r);
        if (jntVar.a) {
            q();
        }
        ikd ikdVarN = n();
        if (z2 != (ikdVarN != null) || (ikdVarN != null && zF)) {
            invalidate();
        }
        if (!this.p && getElevation() > 0.0f && (fdaeVar = this.l) != null) {
            fdaeVar.invoke();
        }
        if ((i2 & 7963) != 0) {
            this.r.c();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            if ((i2 & 64) != 0) {
                setOutlineAmbientShadowColor(ijg.b(iklVar.h));
            }
            if ((i2 & 128) != 0) {
                setOutlineSpotShadowColor(ijg.b(iklVar.i));
            }
        }
        Paint paint = null;
        if (Build.VERSION.SDK_INT >= 31 && (131072 & i2) != 0) {
            ikk ikkVar = iklVar.u;
            setRenderEffect(ikkVar != null ? ikkVar.b() : null);
        }
        boolean z5 = ((262144 & i2) == 0 && (524288 & i2) == 0) ? false : true;
        if ((i2 & 32768) != 0) {
            i = !z5 ? 1 : iklVar.q;
            if (!ijk.b(i, 1)) {
                if (z5) {
                    ikb iiiVar = this.o;
                    if (iiiVar == null) {
                        iiiVar = new iii();
                        this.o = iiiVar;
                    }
                    ijf ijfVar = iklVar.v;
                    iiiVar.l(null);
                    iiiVar.j(iklVar.w);
                    paint = ((iii) iiiVar).a;
                }
                setLayerType(2, paint);
            } else if (ijk.b(i, 2)) {
                setLayerType(0, null);
                this.t = z;
            } else {
                setLayerType(0, null);
            }
            z = true;
            this.t = z;
        } else if (z5) {
            z5 = true;
            if (!z5) {
            }
            if (!ijk.b(i, 1)) {
            }
            z = true;
            this.t = z;
        }
        this.u = iklVar.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfe
    public final boolean l(long j) {
        float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & j));
        if (this.m) {
            return fIntBitsToFloat >= 0.0f && fIntBitsToFloat < ((float) getWidth()) && fIntBitsToFloat2 >= 0.0f && fIntBitsToFloat2 < ((float) getHeight());
        }
        if (getClipToOutline()) {
            return this.e.e(j);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfe
    public final float[] m() {
        return this.r.h(this);
    }

    @Override // android.view.View
    public final void forceLayout() {
    }

    @Override // android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
    }
}
