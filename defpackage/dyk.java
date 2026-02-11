package defpackage;

import android.view.ViewTreeObserver;
import androidx.compose.ui.platform.AndroidComposeView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dyk implements dwx {
    public dyb a;
    public dop b;
    public dvj c;
    public dwm d;
    public boolean e;
    public iqt f;
    public final fdae g;
    public boolean h;
    public int i = 1;
    public dwy j = dxk.b;
    public final dyh k = new dyh(this);
    public final fdap l = new fdap() { // from class: dyd
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) {
            long j = ((ihs) obj).a;
            dyk dykVar = this.a;
            return new ihs(dykVar.d(dykVar.j, j, dykVar.i));
        }
    };
    private final dwl m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dyk(dyb dybVar, dop dopVar, dvj dvjVar, dwm dwmVar, boolean z, iqt iqtVar, dwl dwlVar, fdae fdaeVar) {
        this.a = dybVar;
        this.b = dopVar;
        this.c = dvjVar;
        this.d = dwmVar;
        this.e = z;
        this.f = iqtVar;
        this.m = dwlVar;
        this.g = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dwx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j, fcxy fcxyVar) throws Throwable {
        dye dyeVar;
        dyk dykVar;
        Throwable th;
        fdch fdchVar;
        if (fcxyVar instanceof dye) {
            dyeVar = (dye) fcxyVar;
            int i = dyeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dyeVar.c = i - Integer.MIN_VALUE;
            } else {
                dyeVar = new dye(this, fcxyVar);
            }
        }
        Object obj = dyeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dyeVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdchVar = dyeVar.d;
            try {
                fctl.b(obj);
                dykVar = this;
                dykVar.h = false;
                return new kjo(fdchVar.a);
            } catch (Throwable th2) {
                th = th2;
                dykVar = this;
                dykVar.h = false;
                throw th;
            }
        }
        fctl.b(obj);
        fdch fdchVar2 = new fdch();
        fdchVar2.a = j;
        this.h = true;
        try {
            dod dodVar = dod.a;
            dykVar = this;
            try {
                dyg dygVar = new dyg(dykVar, fdchVar2, j, null);
                dyeVar.d = fdchVar2;
                dyeVar.c = 1;
                if (i(dodVar, dygVar, dyeVar) == fcylVar) {
                    return fcylVar;
                }
                fdchVar = fdchVar2;
                dykVar.h = false;
                return new kjo(fdchVar.a);
            } catch (Throwable th3) {
                th = th3;
                th = th;
                dykVar.h = false;
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            dykVar = this;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float b(float f) {
        return this.e ? -f : f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float c(long j) {
        return Float.intBitsToFloat((int) (this.d == dwm.b ? j >> 32 : j & 4294967295L));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Type inference failed for: r11v2, types: [dwl, jbf] */
    public final long d(dwy dwyVar, long j, int i) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        long jB = this.f.b(j, i);
        long jD = ihs.d(j, jB);
        long jE = e(g(dwyVar.a(c(e(f(jD))))));
        ?? r11 = this.m;
        if (((icr) r11).C) {
            ViewTreeObserver viewTreeObserver = ((AndroidComposeView) jbg.f(r11)).getViewTreeObserver();
            try {
                if (AndroidComposeView.f == null) {
                    Method declaredMethod = viewTreeObserver.getClass().getDeclaredMethod("dispatchOnScrollChanged", null);
                    declaredMethod.setAccessible(true);
                    AndroidComposeView.f = declaredMethod;
                }
                Method method = AndroidComposeView.f;
                if (method != null) {
                    method.invoke(viewTreeObserver, null);
                }
            } catch (Exception unused) {
            }
        }
        return ihs.e(ihs.e(jB, jE), this.f.a(jE, ihs.d(jD, jE), i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long e(long j) {
        return this.e ? ihs.f(j, -1.0f) : j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long f(long j) {
        return ihs.j(j, 0.0f, this.d == dwm.b ? 1 : 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long g(float f) {
        long jFloatToRawIntBits;
        long j;
        if (f == 0.0f) {
            return 0L;
        }
        if (this.d == dwm.b) {
            long jFloatToRawIntBits2 = Float.floatToRawIntBits(f);
            jFloatToRawIntBits = Float.floatToRawIntBits(0.0f);
            j = jFloatToRawIntBits2 << 32;
        } else {
            long jFloatToRawIntBits3 = Float.floatToRawIntBits(0.0f);
            jFloatToRawIntBits = Float.floatToRawIntBits(f);
            j = jFloatToRawIntBits3 << 32;
        }
        return j | (4294967295L & jFloatToRawIntBits);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object h(long j, boolean z, fcxy fcxyVar) {
        if (!z) {
            long jG = kjo.g(j, 0.0f, 0.0f, this.d == dwm.b ? 1 : 2);
            dyi dyiVar = new dyi(this, null);
            dop dopVar = this.b;
            if (dopVar == null || !j()) {
                Object objA = dyiVar.a(new kjo(jG), fcxyVar);
                if (objA == fcyl.a) {
                    return objA;
                }
            } else {
                Object objD = dopVar.d(jG, dyiVar, fcxyVar);
                if (objD == fcyl.a) {
                    return objD;
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object i(dod dodVar, fdat fdatVar, fcxy fcxyVar) {
        Object objE = this.a.e(dodVar, new dyj(this, fdatVar, null), fcxyVar);
        return objE == fcyl.a ? objE : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean j() {
        return this.a.h() || this.a.g();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean k() {
        return this.d == dwm.a;
    }
}
