package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.util.Log;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rtl implements rte, rtz, rtk {
    private static final boolean a = Log.isLoggable("GlideRequest", 2);
    private int A;
    private boolean B;
    private RuntimeException C;
    private int D;
    private final String b;
    private final rvu c;
    private final Object d;
    private final rti e;
    private final rtg f;
    private final Context g;
    private final rbc h;
    private final Object i;
    private final Class j;
    private final rta k;
    private final int l;
    private final int m;
    private final rbh n;
    private final rua o;
    private final List p;
    private final rul q;
    private final Executor r;
    private rhy s;
    private rhg t;
    private long u;
    private volatile rhh v;
    private Drawable w;
    private Drawable x;
    private Drawable y;
    private int z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rtl(Context context, rbc rbcVar, Object obj, Object obj2, Class cls, rta rtaVar, int i, int i2, rbh rbhVar, rua ruaVar, rti rtiVar, List list, rtg rtgVar, rhh rhhVar, rul rulVar, Executor executor) {
        this.b = a ? String.valueOf(super.hashCode()) : null;
        this.c = new rvt();
        this.d = obj;
        this.g = context;
        this.h = rbcVar;
        this.i = obj2;
        this.j = cls;
        this.k = rtaVar;
        this.l = i;
        this.m = i2;
        this.n = rbhVar;
        this.o = ruaVar;
        this.e = rtiVar;
        this.p = list;
        this.f = rtgVar;
        this.v = rhhVar;
        this.q = rulVar;
        this.r = executor;
        this.D = 1;
        if (this.C == null && rbcVar.g.a(rba.class)) {
            this.C = new RuntimeException("Glide request origin trace");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int h(int i, float f) {
        if (i == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        return Math.round(f * i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Drawable i() {
        Drawable drawable = this.y;
        if (drawable != null) {
            return drawable;
        }
        rta rtaVar = this.k;
        Drawable drawable2 = rtaVar.o;
        this.y = drawable2;
        if (drawable2 != null) {
            return drawable2;
        }
        int i = rtaVar.p;
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Drawable o() {
        int i;
        if (this.x == null) {
            rta rtaVar = this.k;
            Drawable drawable = rtaVar.g;
            this.x = drawable;
            if (drawable == null && (i = rtaVar.h) > 0) {
                this.x = p(i);
            }
        }
        return this.x;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Drawable p(int i) {
        Resources.Theme theme = this.k.t;
        if (theme == null) {
            theme = this.g.getTheme();
        }
        Context context = this.g;
        return rqg.a(context, context, i, theme);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void q() {
        if (this.B) {
            throw new IllegalStateException("You can't start or clear loads in RequestListener or Target callbacks. If you're trying to start a fallback request when a load fails, use RequestBuilder#error(RequestBuilder). Otherwise consider posting your into() or clear() calls to the main thread using a Handler instead.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void r(String str) {
        Log.v("GlideRequest", str + " this: " + this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void s(rhs rhsVar, int i) {
        boolean zA;
        int i2;
        this.c.a();
        synchronized (this.d) {
            if (this.h.h <= i) {
                Log.w("Glide", "Load failed for [" + String.valueOf(this.i) + "] with dimensions [" + this.z + "x" + this.A + "]", rhsVar);
                List listA = rhsVar.a();
                int size = listA.size();
                int i3 = 0;
                while (i3 < size) {
                    int i4 = i3 + 1;
                    Log.i("Glide", a.z(size, i4, "Root cause (", " of ", ")"), (Throwable) listA.get(i3));
                    i3 = i4;
                }
            }
            this.t = null;
            this.D = 5;
            rtg rtgVar = this.f;
            if (rtgVar != null) {
                rtgVar.d(this);
            }
            boolean z = true;
            this.B = true;
            try {
                List list = this.p;
                if (list != null) {
                    Iterator it = list.iterator();
                    zA = false;
                    while (it.hasNext()) {
                        zA |= ((rti) it.next()).a(rhsVar, this.i, this.o, u());
                    }
                } else {
                    zA = false;
                }
                rti rtiVar = this.e;
                if (rtiVar == null || !rtiVar.a(rhsVar, this.i, this.o, u())) {
                    z = false;
                }
                if (!(zA | z) && t()) {
                    Drawable drawableI = this.i == null ? i() : null;
                    if (drawableI == null) {
                        if (this.w == null) {
                            rta rtaVar = this.k;
                            Drawable drawable = rtaVar.e;
                            this.w = drawable;
                            if (drawable == null && (i2 = rtaVar.f) > 0) {
                                this.w = p(i2);
                            }
                        }
                        drawableI = this.w;
                    }
                    if (drawableI == null) {
                        drawableI = o();
                    }
                    this.o.a(drawableI);
                }
            } finally {
                this.B = false;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean t() {
        rtg rtgVar = this.f;
        return rtgVar == null || rtgVar.h(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean u() {
        rtg rtgVar = this.f;
        return rtgVar == null || !rtgVar.a().j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rtk
    public final Object a() {
        this.c.a();
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rte
    public final void b() {
        synchronized (this.d) {
            q();
            this.c.a();
            int i = rvd.a;
            this.u = SystemClock.elapsedRealtimeNanos();
            if (this.i == null) {
                int i2 = this.l;
                int i3 = this.m;
                if (rvk.p(i2, i3)) {
                    this.z = i2;
                    this.A = i3;
                }
                s(new rhs("Received null model"), i() == null ? 5 : 3);
                return;
            }
            int i4 = this.D;
            if (i4 == 2) {
                throw new IllegalArgumentException("Cannot restart a running request");
            }
            if (i4 == 4) {
                e(this.s, reb.MEMORY_CACHE);
                return;
            }
            List<rti> list = this.p;
            if (list != null) {
                for (rti rtiVar : list) {
                    if (rtiVar instanceof rtc) {
                        throw null;
                    }
                }
            }
            this.D = 3;
            int i5 = this.l;
            int i6 = this.m;
            if (rvk.p(i5, i6)) {
                g(i5, i6);
            } else {
                this.o.d(this);
            }
            int i7 = this.D;
            if ((i7 == 2 || i7 == 3) && t()) {
                this.o.f(o());
            }
            if (a) {
                r("finished run method in " + rvd.a(this.u));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rte
    public final void c() {
        synchronized (this.d) {
            q();
            rvu rvuVar = this.c;
            rvuVar.a();
            if (this.D == 6) {
                return;
            }
            q();
            rvuVar.a();
            this.o.g(this);
            rhg rhgVar = this.t;
            rhy rhyVar = null;
            if (rhgVar != null) {
                synchronized (rhgVar.c) {
                    rhgVar.a.g(rhgVar.b);
                }
                this.t = null;
            }
            rhy rhyVar2 = this.s;
            if (rhyVar2 != null) {
                this.s = null;
                rhyVar = rhyVar2;
            }
            rtg rtgVar = this.f;
            if (rtgVar == null || rtgVar.g(this)) {
                this.o.e(o());
            }
            this.D = 6;
            if (rhyVar != null) {
                ((rhq) rhyVar).f();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rtk
    public final void d(rhs rhsVar) {
        s(rhsVar, 5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rtk
    public final void e(rhy rhyVar, reb rebVar) throws Throwable {
        boolean zB;
        rhy rhyVar2 = rhyVar;
        this.c.a();
        rhy rhyVar3 = null;
        try {
            try {
                synchronized (this.d) {
                    try {
                        this.t = null;
                        if (rhyVar2 == null) {
                            d(new rhs("Expected to receive a Resource<R> with an object of " + this.j.toString() + " inside, but instead got null."));
                            return;
                        }
                        Object objC = rhyVar2.c();
                        if (objC == null || !this.j.isAssignableFrom(objC.getClass())) {
                            this.s = null;
                            d(new rhs("Expected to receive an object of " + this.j.toString() + " but instead got " + String.valueOf(objC != null ? objC.getClass() : "") + "{" + String.valueOf(objC) + "} inside Resource{" + rhyVar2.toString() + "}." + (objC != null ? "" : " To indicate failure return a null Resource object, rather than a Resource object containing null data.")));
                        } else {
                            rtg rtgVar = this.f;
                            if (rtgVar == null || rtgVar.i(this)) {
                                boolean zU = u();
                                this.D = 4;
                                this.s = rhyVar2;
                                if (this.h.h <= 3) {
                                    Log.d("Glide", "Finished loading " + objC.getClass().getSimpleName() + " from " + String.valueOf(rebVar) + " for " + String.valueOf(this.i) + " with size [" + this.z + "x" + this.A + "] in " + rvd.a(this.u) + " ms");
                                }
                                if (rtgVar != null) {
                                    rtgVar.e(this);
                                }
                                boolean z = true;
                                this.B = true;
                                try {
                                    List<rti> list = this.p;
                                    if (list != null) {
                                        zB = false;
                                        for (rti rtiVar : list) {
                                            zB |= rtiVar.b(objC, this.i, this.o, rebVar, zU);
                                            if (rtiVar instanceof rtc) {
                                                zB |= ((rtc) rtiVar).c();
                                            }
                                        }
                                    } else {
                                        zB = false;
                                    }
                                    rti rtiVar2 = this.e;
                                    if (rtiVar2 == null || !rtiVar2.b(objC, this.i, this.o, rebVar, zU)) {
                                        z = false;
                                    }
                                    if (!(z | zB)) {
                                        this.o.b(objC, this.q.a(rebVar));
                                    }
                                    return;
                                } finally {
                                    this.B = false;
                                }
                            }
                            this.s = null;
                            this.D = 4;
                        }
                        ((rhq) rhyVar2).f();
                    } catch (Throwable th) {
                        th = th;
                        rhyVar2 = null;
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            th = th2;
                            rhyVar3 = rhyVar2;
                            if (rhyVar3 != null) {
                                ((rhq) rhyVar3).f();
                            }
                            throw th;
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rte
    public final void f() {
        synchronized (this.d) {
            if (n()) {
                c();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0112 A[Catch: all -> 0x01e8, TryCatch #2 {all -> 0x01e8, blocks: (B:46:0x0112, B:48:0x011e, B:50:0x0123, B:51:0x0128, B:60:0x01b6, B:52:0x012f, B:56:0x01a2, B:58:0x01aa, B:59:0x01b1, B:74:0x01e9, B:64:0x01bc, B:26:0x00be, B:28:0x00c6, B:31:0x00cd, B:33:0x00db, B:41:0x0101, B:44:0x010b, B:36:0x00eb, B:38:0x00f1, B:39:0x00f7), top: B:85:0x00be }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01bc A[Catch: all -> 0x01e8, DONT_GENERATE, TRY_LEAVE, TryCatch #2 {all -> 0x01e8, blocks: (B:46:0x0112, B:48:0x011e, B:50:0x0123, B:51:0x0128, B:60:0x01b6, B:52:0x012f, B:56:0x01a2, B:58:0x01aa, B:59:0x01b1, B:74:0x01e9, B:64:0x01bc, B:26:0x00be, B:28:0x00c6, B:31:0x00cd, B:33:0x00db, B:41:0x0101, B:44:0x010b, B:36:0x00eb, B:38:0x00f1, B:39:0x00f7), top: B:85:0x00be }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ca A[Catch: all -> 0x01f0, TryCatch #0 {all -> 0x01f0, blocks: (B:20:0x00a1, B:21:0x00b1, B:66:0x01c3, B:68:0x01ca, B:70:0x01cf, B:71:0x01e6, B:75:0x01ea, B:65:0x01bd, B:78:0x01ee), top: B:82:0x0010 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01cf A[Catch: all -> 0x01f0, TryCatch #0 {all -> 0x01f0, blocks: (B:20:0x00a1, B:21:0x00b1, B:66:0x01c3, B:68:0x01ca, B:70:0x01cf, B:71:0x01e6, B:75:0x01ea, B:65:0x01bd, B:78:0x01ee), top: B:82:0x0010 }] */
    @Override // defpackage.rtz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(int i, int i2) throws Throwable {
        long jElapsedRealtimeNanos;
        Class cls;
        Class cls2;
        rhq rhqVar;
        int i3;
        rhg rhgVar;
        rtl rtlVar = this;
        rtlVar.c.a();
        synchronized (rtlVar.d) {
            try {
                try {
                    boolean z = a;
                    if (z) {
                        rtlVar.r("Got onSizeReady in " + rvd.a(rtlVar.u));
                    }
                    if (rtlVar.D != 3) {
                        return;
                    }
                    rtlVar.D = 2;
                    rta rtaVar = rtlVar.k;
                    float f = rtaVar.b;
                    rtlVar.z = h(i, f);
                    rtlVar.A = h(i2, f);
                    if (z) {
                        rtlVar.r("finished setup for calling load in " + rvd.a(rtlVar.u));
                    }
                    rhh rhhVar = rtlVar.v;
                    rbc rbcVar = rtlVar.h;
                    Object obj = rtlVar.i;
                    res resVar = rtaVar.l;
                    int i4 = rtlVar.z;
                    int i5 = rtlVar.A;
                    Class cls3 = rtaVar.s;
                    Class cls4 = rtlVar.j;
                    rbh rbhVar = rtlVar.n;
                    rha rhaVar = rtaVar.c;
                    Map map = rtaVar.r;
                    boolean z2 = rtaVar.m;
                    boolean z3 = rtaVar.v;
                    rex rexVar = rtaVar.q;
                    boolean z4 = rtaVar.i;
                    boolean z5 = rtaVar.w;
                    Executor executor = rtlVar.r;
                    boolean z6 = rhh.a;
                    if (z6) {
                        int i6 = rvd.a;
                        jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    } else {
                        jElapsedRealtimeNanos = 0;
                    }
                    long j = jElapsedRealtimeNanos;
                    rho rhoVar = new rho(obj, resVar, i4, i5, map, cls3, cls4, rexVar);
                    synchronized (rhhVar) {
                        if (z4) {
                            try {
                                rgh rghVar = rhhVar.h;
                                rhq rhqVarA = rghVar.a(rhoVar);
                                if (rhqVarA != null) {
                                    rhqVarA.d();
                                }
                                if (rhqVarA != null) {
                                    if (z6) {
                                        rhh.a("Loaded resource from active resources", j, rhoVar);
                                    }
                                    i3 = i5;
                                    cls2 = cls3;
                                    rhqVar = rhqVarA;
                                    cls = cls4;
                                } else {
                                    cls = cls4;
                                    rhy rhyVarB = rhhVar.c.b(rhoVar);
                                    if (rhyVarB == null) {
                                        i3 = i5;
                                        cls2 = cls3;
                                        rhqVar = null;
                                    } else {
                                        cls2 = cls3;
                                        if (rhyVarB instanceof rhq) {
                                            i3 = i5;
                                            rhqVar = (rhq) rhyVarB;
                                        } else {
                                            i3 = i5;
                                            rhqVar = new rhq(rhyVarB, true, rhoVar, rhhVar);
                                        }
                                    }
                                    if (rhqVar != null) {
                                        rhqVar.d();
                                        rghVar.b(rhoVar, rhqVar);
                                    }
                                    if (rhqVar != null) {
                                        if (z6) {
                                            rhh.a("Loaded resource from cache", j, rhoVar);
                                        }
                                    }
                                }
                                if (rhqVar != null) {
                                    Map map2 = rhhVar.b.a;
                                    rhm rhmVar = (rhm) map2.get(rhoVar);
                                    if (rhmVar != null) {
                                        rhmVar.c(rtlVar, executor);
                                        if (z6) {
                                            rhh.a("Added to existing load", j, rhoVar);
                                        }
                                        rhgVar = new rhg(rhhVar, rtlVar, rhmVar);
                                    } else {
                                        rhm rhmVar2 = (rhm) rhhVar.d.f.a();
                                        rvi.f(rhmVar2);
                                        rhmVar2.i(rhoVar, z4, z5);
                                        rhc rhcVar = rhhVar.g;
                                        rgt rgtVar = (rgt) rhcVar.a.a();
                                        rvi.f(rgtVar);
                                        int i7 = rhcVar.b;
                                        rhcVar.b = i7 + 1;
                                        rgo rgoVar = rgtVar.a;
                                        rhf rhfVar = rgtVar.r;
                                        rgoVar.c = rbcVar;
                                        rgoVar.d = obj;
                                        rgoVar.m = resVar;
                                        rgoVar.e = i4;
                                        int i8 = i3;
                                        rgoVar.f = i8;
                                        rgoVar.o = rhaVar;
                                        rgoVar.g = cls2;
                                        rgoVar.r = rhfVar;
                                        rgoVar.j = cls;
                                        rgoVar.n = rbhVar;
                                        rgoVar.h = rexVar;
                                        try {
                                            rgoVar.i = map;
                                            rgoVar.p = z2;
                                            rgoVar.q = z3;
                                            rgtVar.d = rbcVar;
                                            rgtVar.e = resVar;
                                            rgtVar.f = rbhVar;
                                            rgtVar.g = rhoVar;
                                            rgtVar.h = i4;
                                            rgtVar.i = i8;
                                            rgtVar.j = rhaVar;
                                            rgtVar.k = rexVar;
                                            rgtVar.l = rhmVar2;
                                            rgtVar.m = i7;
                                            rgtVar.q = 1;
                                            map2.put(rhoVar, rhmVar2);
                                            rtlVar = this;
                                            rhmVar2.c(rtlVar, executor);
                                            rhmVar2.h(rgtVar);
                                            if (z6) {
                                                rhh.a("Started new load", j, rhoVar);
                                            }
                                            rhgVar = new rhg(rhhVar, rtlVar, rhmVar2);
                                        } catch (Throwable th) {
                                            th = th;
                                            throw th;
                                        }
                                    }
                                } else {
                                    rtlVar.e(rhqVar, reb.MEMORY_CACHE);
                                    rhgVar = null;
                                }
                                rtlVar.t = rhgVar;
                                if (rtlVar.D != 2) {
                                    rtlVar.t = null;
                                }
                                if (z) {
                                    rtlVar.r("finished onSizeReady in " + rvd.a(rtlVar.u));
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                        i3 = i5;
                        cls2 = cls3;
                        cls = cls4;
                        rhqVar = null;
                        if (rhqVar != null) {
                        }
                        rtlVar.t = rhgVar;
                        if (rtlVar.D != 2) {
                        }
                        if (z) {
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                throw th;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rte
    public final boolean j() {
        boolean z;
        synchronized (this.d) {
            z = this.D == 4;
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rte
    public final boolean k() {
        boolean z;
        synchronized (this.d) {
            z = this.D == 6;
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rte
    public final boolean l() {
        boolean z;
        synchronized (this.d) {
            z = this.D == 4;
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
    @Override // defpackage.rte
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m(rte rteVar) {
        int i;
        int i2;
        Object obj;
        Class cls;
        rta rtaVar;
        rbh rbhVar;
        int size;
        int i3;
        int i4;
        Object obj2;
        Class cls2;
        rta rtaVar2;
        rbh rbhVar2;
        int size2;
        if (!(rteVar instanceof rtl)) {
            return false;
        }
        synchronized (this.d) {
            i = this.l;
            i2 = this.m;
            obj = this.i;
            cls = this.j;
            rtaVar = this.k;
            rbhVar = this.n;
            List list = this.p;
            size = list != null ? list.size() : 0;
        }
        rtl rtlVar = (rtl) rteVar;
        synchronized (rtlVar.d) {
            i3 = rtlVar.l;
            i4 = rtlVar.m;
            obj2 = rtlVar.i;
            cls2 = rtlVar.j;
            rtaVar2 = rtlVar.k;
            rbhVar2 = rtlVar.n;
            List list2 = rtlVar.p;
            size2 = list2 != null ? list2.size() : 0;
        }
        if (i == i3 && i2 == i4) {
            char[] cArr = rvk.a;
            if (obj != null) {
                if (obj instanceof rll ? ((rll) obj).a() : obj.equals(obj2)) {
                }
            } else if (obj2 == null) {
                if (cls.equals(cls2) && rtaVar.equals(rtaVar2) && rbhVar == rbhVar2 && size == size2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rte
    public final boolean n() {
        boolean z;
        synchronized (this.d) {
            int i = this.D;
            z = true;
            if (i != 2 && i != 3) {
                z = false;
            }
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        Object obj;
        Class cls;
        synchronized (this.d) {
            obj = this.i;
            cls = this.j;
        }
        return super.toString() + "[model=" + String.valueOf(obj) + ", transcodeClass=" + cls.toString() + "]";
    }
}
