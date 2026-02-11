package defpackage;

import android.os.SystemClock;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rgt implements Runnable, Comparable, rgm, rvq {
    private rfg A;
    private volatile boolean B;
    private boolean C;
    private int D;
    public rbc d;
    public res e;
    public rbh f;
    public rho g;
    public int h;
    public int i;
    public rha j;
    public rex k;
    public rgp l;
    public int m;
    public res n;
    public volatile rgn o;
    public volatile boolean p;
    public int q;
    public final rhf r;
    private final lcd u;
    private long v;
    private Thread w;
    private res x;
    private Object y;
    private reb z;
    public final rgo a = new rgo();
    private final List s = new ArrayList();
    private final rvu t = new rvt();
    public final rgq b = new rgq();
    public final rgr c = new rgr();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rgt(rhf rhfVar, lcd lcdVar) {
        this.r = rhfVar;
        this.u = lcdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int g() {
        return this.f.ordinal();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final rgn h() {
        int i = this.D;
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        }
        if (i2 == 1) {
            return new rhz(this.a, this);
        }
        if (i2 == 2) {
            rgo rgoVar = this.a;
            return new rgj(rgoVar.e(), rgoVar, this);
        }
        if (i2 == 3) {
            return new rie(this.a, this);
        }
        if (i2 == 5) {
            return null;
        }
        throw new IllegalStateException("Unrecognized stage: ".concat(rgs.a(i)));
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[IF]}, finally: {[IF, INVOKE] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0255 A[Catch: all -> 0x0262, TRY_ENTER, TryCatch #0 {all -> 0x0262, blocks: (B:59:0x0170, B:64:0x018b, B:67:0x0197, B:69:0x019b, B:71:0x01c6, B:75:0x01e3, B:104:0x0255, B:105:0x0261, B:70:0x01bd, B:72:0x01d3, B:73:0x01e0, B:62:0x0185, B:89:0x0216, B:83:0x01f7, B:84:0x0206), top: B:188:0x0170 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x03c0  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x00c2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:217:0x022f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0231 A[EDGE_INSN: B:220:0x0231->B:96:0x0231 BREAK  A[LOOP:1: B:29:0x00c0->B:92:0x021c], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x021c A[LOOP:1: B:29:0x00c0->B:92:0x021c, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0235 A[Catch: all -> 0x026f, TRY_ENTER, TRY_LEAVE, TryCatch #8 {all -> 0x026f, blocks: (B:98:0x0235, B:110:0x0269, B:111:0x026e), top: B:202:0x00a5 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void i() throws Throwable {
        boolean z;
        rhx rhxVarD;
        rhy rhyVar;
        rfg rfgVar;
        Object obj;
        reb rebVar;
        rex rexVar;
        rfi rfiVarA;
        int i;
        int i2;
        List list;
        int size;
        int i3;
        rfg rfgVar2;
        int i4;
        int i5;
        int i6;
        List list2;
        rex rexVar2;
        Class<?> cls;
        rhy rhyVarB;
        rfb rfbVar;
        int iB;
        rfa rfaVarA;
        boolean z2;
        rhy rhyVar2;
        if (Log.isLoggable("DecodeJob", 2)) {
            j("Retrieved data", this.v, "data: " + String.valueOf(this.y) + ", cache key: " + String.valueOf(this.n) + ", fetcher: " + String.valueOf(this.A));
        }
        try {
            rfgVar = this.A;
            obj = this.y;
            rebVar = this.z;
        } catch (rhs e) {
            e = e;
            z = true;
        }
        try {
            if (obj == null) {
                rfgVar.e();
                rhyVar = null;
                rhxVarD = null;
                z = true;
            } else {
                try {
                    int i7 = rvd.a;
                    long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                    rgo rgoVar = this.a;
                    rhv rhvVarB = rgoVar.b(obj.getClass());
                    rex rexVar3 = this.k;
                    boolean z3 = rebVar == reb.RESOURCE_DISK_CACHE || rgoVar.q;
                    rew rewVar = ron.d;
                    Boolean bool = (Boolean) rexVar3.b(rewVar);
                    try {
                        try {
                            try {
                                try {
                                    if (bool != null) {
                                        if (bool.booleanValue() && !z3) {
                                            z3 = false;
                                        }
                                        rexVar = rexVar3;
                                        rfiVarA = this.d.a().a(obj);
                                        i = this.h;
                                        i2 = this.i;
                                        List list3 = (List) rhvVarB.a.a();
                                        rvi.f(list3);
                                        list = rhvVarB.b;
                                        size = list.size();
                                        i3 = 0;
                                        z = true;
                                        rhy rhyVarA = null;
                                        while (true) {
                                            if (i3 < size) {
                                                rfgVar2 = rfgVar;
                                                break;
                                            }
                                            try {
                                                rgu rguVar = (rgu) list.get(i3);
                                                try {
                                                    List list4 = (List) rguVar.b.a();
                                                    rvi.f(list4);
                                                    List list5 = list;
                                                    i5 = i;
                                                    i6 = i2;
                                                    try {
                                                        rhy rhyVarA2 = rguVar.a(rfiVarA, i5, i6, rexVar, list4);
                                                        rexVar2 = rexVar;
                                                        try {
                                                            rguVar.b.b(list4);
                                                            Class<?> cls2 = rhyVarA2.c().getClass();
                                                            if (rebVar != reb.RESOURCE_DISK_CACHE) {
                                                                rfb rfbVarA = this.a.a(cls2);
                                                                cls = cls2;
                                                                i4 = i3;
                                                                try {
                                                                    list2 = list5;
                                                                } catch (rhs e2) {
                                                                    e = e2;
                                                                    list2 = list5;
                                                                    rfgVar2 = rfgVar;
                                                                    list3.add(e);
                                                                    if (rhyVarA == null) {
                                                                    }
                                                                }
                                                                try {
                                                                    rhyVarB = rfbVarA.b(this.d, rhyVarA2, this.h, this.i);
                                                                    rfbVar = rfbVarA;
                                                                } catch (rhs e3) {
                                                                    e = e3;
                                                                    rfgVar2 = rfgVar;
                                                                    list3.add(e);
                                                                    if (rhyVarA == null) {
                                                                    }
                                                                }
                                                            } else {
                                                                cls = cls2;
                                                                i4 = i3;
                                                                list2 = list5;
                                                                rhyVarB = rhyVarA2;
                                                                rfbVar = null;
                                                            }
                                                            if (!rhyVarA2.equals(rhyVarB)) {
                                                                rhyVarA2.e();
                                                            }
                                                            rgo rgoVar2 = this.a;
                                                            if (rgoVar2.c.a().d.a(rhyVarB.b()) != null) {
                                                                rfaVarA = rgoVar2.c.a().d.a(rhyVarB.b());
                                                                if (rfaVarA == null) {
                                                                    throw new rbl(rhyVarB.b());
                                                                }
                                                                iB = rfaVarA.b();
                                                            } else {
                                                                iB = 3;
                                                                rfaVarA = null;
                                                            }
                                                            res resVar = this.n;
                                                            List listF = rgoVar2.f();
                                                            rhy rhyVar3 = rhyVarB;
                                                            int size2 = listF.size();
                                                            rfgVar2 = rfgVar;
                                                            int i8 = 0;
                                                            while (true) {
                                                                if (i8 >= size2) {
                                                                    z2 = false;
                                                                    break;
                                                                }
                                                                try {
                                                                    try {
                                                                        List list6 = listF;
                                                                        if (((rlp) listF.get(i8)).a.equals(resVar)) {
                                                                            z2 = true;
                                                                            break;
                                                                        } else {
                                                                            i8++;
                                                                            listF = list6;
                                                                        }
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        rhvVarB.a.b(list3);
                                                                        throw th;
                                                                    }
                                                                } catch (rhs e4) {
                                                                    e = e4;
                                                                    list3.add(e);
                                                                    if (rhyVarA == null) {
                                                                    }
                                                                }
                                                            }
                                                            if (!this.j.d(!z2, rebVar, iB)) {
                                                                rhyVar2 = rhyVar3;
                                                            } else {
                                                                if (rfaVarA == null) {
                                                                    throw new rbl(rhyVar3.c().getClass());
                                                                }
                                                                res riaVar = iB + (-1) != 0 ? new ria(rgoVar2.c(), this.n, this.e, this.h, this.i, rfbVar, cls, this.k) : new rgk(this.n, this.e);
                                                                rhx rhxVarD2 = rhx.d(rhyVar3);
                                                                rgq rgqVar = this.b;
                                                                rgqVar.a = riaVar;
                                                                rgqVar.b = rfaVarA;
                                                                rgqVar.c = rhxVarD2;
                                                                rhyVar2 = rhxVarD2;
                                                            }
                                                            rhyVarA = rguVar.a.a(rhyVar2, rexVar2);
                                                        } catch (rhs e5) {
                                                            e = e5;
                                                            i4 = i3;
                                                        }
                                                    } catch (Throwable th2) {
                                                        rguVar.b.b(list4);
                                                        throw th2;
                                                    }
                                                } catch (rhs e6) {
                                                    e = e6;
                                                    i4 = i3;
                                                    rfgVar2 = rfgVar;
                                                    i5 = i;
                                                    i6 = i2;
                                                    list2 = list;
                                                    rexVar2 = rexVar;
                                                }
                                                if (rhyVarA == null) {
                                                    break;
                                                }
                                                i3 = i4 + 1;
                                                rexVar = rexVar2;
                                                i = i5;
                                                i2 = i6;
                                                list = list2;
                                                rfgVar = rfgVar2;
                                            } catch (Throwable th3) {
                                                th = th3;
                                            }
                                        }
                                        rhyVar = rhyVarA;
                                        if (rhyVar != null) {
                                            throw new rhs(rhvVarB.c, new ArrayList(list3));
                                        }
                                        rhvVarB.a.b(list3);
                                        rfiVarA.b();
                                        if (Log.isLoggable("DecodeJob", 2)) {
                                            j(a.J(rhyVar, "Decoded result "), jElapsedRealtimeNanos, null);
                                        }
                                        rfgVar2.e();
                                        rhxVarD = null;
                                    }
                                    list = rhvVarB.b;
                                    size = list.size();
                                    i3 = 0;
                                    z = true;
                                    rhy rhyVarA3 = null;
                                    while (true) {
                                        if (i3 < size) {
                                        }
                                        i3 = i4 + 1;
                                        rexVar = rexVar2;
                                        i = i5;
                                        i2 = i6;
                                        list = list2;
                                        rfgVar = rfgVar2;
                                    }
                                    rhyVar = rhyVarA3;
                                    if (rhyVar != null) {
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                                i = this.h;
                                i2 = this.i;
                                List list32 = (List) rhvVarB.a.a();
                                rvi.f(list32);
                            } catch (Throwable th5) {
                                th = th5;
                                rfiVarA.b();
                                throw th;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                            rfiVarA.b();
                            throw th;
                        }
                        rfiVarA = this.d.a().a(obj);
                    } catch (Throwable th7) {
                        th = th7;
                        rfgVar.e();
                        throw th;
                    }
                    rexVar3 = new rex();
                    rexVar3.c(this.k);
                    rexVar3.d(rewVar, Boolean.valueOf(z3));
                    rexVar = rexVar3;
                } catch (Throwable th8) {
                    th = th8;
                }
            }
        } catch (rhs e7) {
            e = e7;
            rhxVarD = null;
            e.b(this.x, this.z, null);
            this.s.add(e);
            rhyVar = null;
            if (rhyVar != null) {
            }
        }
        if (rhyVar != null) {
            l();
            return;
        }
        reb rebVar2 = this.z;
        if (rhyVar instanceof rht) {
            ((rht) rhyVar).d();
        }
        rgq rgqVar2 = this.b;
        if (rgqVar2.a()) {
            rhxVarD = rhx.d(rhyVar);
            rhyVar = rhxVarD;
        }
        m();
        rgp rgpVar = this.l;
        synchronized (rgpVar) {
            ((rhm) rgpVar).g = rhyVar;
            ((rhm) rgpVar).h = rebVar2;
        }
        synchronized (rgpVar) {
            ((rhm) rgpVar).b.a();
            if (((rhm) rgpVar).m) {
                ((rhm) rgpVar).g.e();
                ((rhm) rgpVar).f();
            } else {
                rhl rhlVar = ((rhm) rgpVar).a;
                if (rhlVar.d()) {
                    throw new IllegalStateException("Received a resource without any callbacks to notify");
                }
                if (((rhm) rgpVar).i) {
                    throw new IllegalStateException("Already have resource");
                }
                ((rhm) rgpVar).l = new rhq(((rhm) rgpVar).g, ((rhm) rgpVar).f, ((rhm) rgpVar).e, ((rhm) rgpVar).c);
                boolean z4 = z;
                ((rhm) rgpVar).i = z4;
                rhl rhlVarB = rhlVar.b();
                ((rhm) rgpVar).e(rhlVarB.a() + (z4 ? 1 : 0));
                ((rhm) rgpVar).d.c((rhm) rgpVar, ((rhm) rgpVar).e, ((rhm) rgpVar).l);
                Iterator<rhk> it = rhlVarB.iterator();
                while (it.hasNext()) {
                    rhk next = it.next();
                    next.b.execute(new rhj((rhm) rgpVar, next.a));
                }
                ((rhm) rgpVar).d();
            }
        }
        this.D = 5;
        try {
            if (rgqVar2.a()) {
                try {
                    this.r.a().c(rgqVar2.a, new rgl(rgqVar2.b, rgqVar2.c, this.k));
                    rgqVar2.c.f();
                } catch (Throwable th9) {
                    rgqVar2.c.f();
                    throw th9;
                }
            }
            if (this.c.b()) {
                b();
            }
        } finally {
            if (rhxVarD != null) {
                rhxVarD.f();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void j(String str, long j, String str2) {
        double dA = rvd.a(j);
        String strValueOf = String.valueOf(this.g);
        String strConcat = str2 != null ? ", ".concat(str2) : "";
        Log.v("DecodeJob", str + " in " + dA + ", load key: " + strValueOf + strConcat + ", thread: " + Thread.currentThread().getName());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void k() {
        m();
        rhs rhsVar = new rhs("Failed to load resource", new ArrayList(this.s));
        rgp rgpVar = this.l;
        synchronized (rgpVar) {
            ((rhm) rgpVar).j = rhsVar;
        }
        synchronized (rgpVar) {
            ((rhm) rgpVar).b.a();
            if (((rhm) rgpVar).m) {
                ((rhm) rgpVar).f();
            } else {
                rhl rhlVar = ((rhm) rgpVar).a;
                if (rhlVar.d()) {
                    throw new IllegalStateException("Received an exception without any callbacks to notify");
                }
                if (((rhm) rgpVar).k) {
                    throw new IllegalStateException("Already failed once");
                }
                ((rhm) rgpVar).k = true;
                res resVar = ((rhm) rgpVar).e;
                rhl rhlVarB = rhlVar.b();
                ((rhm) rgpVar).e(rhlVarB.a() + 1);
                rhm rhmVar = (rhm) rgpVar;
                rhmVar.d.c(rhmVar, resVar, null);
                Iterator<rhk> it = rhlVarB.iterator();
                while (it.hasNext()) {
                    rhk next = it.next();
                    next.b.execute(new rhi(rhmVar, next.a));
                }
                rhmVar.d();
            }
        }
        if (this.c.c()) {
            b();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void l() {
        this.w = Thread.currentThread();
        int i = rvd.a;
        this.v = SystemClock.elapsedRealtimeNanos();
        boolean zB = false;
        while (!this.p && this.o != null && !(zB = this.o.b())) {
            this.D = e(this.D);
            this.o = h();
            if (this.D == 4) {
                f(2);
                return;
            }
        }
        if ((this.D == 6 || this.p) && !zB) {
            k();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void m() {
        this.t.a();
        if (this.B) {
            List list = this.s;
            throw new IllegalStateException("Already notified", list.isEmpty() ? null : (Throwable) list.get(list.size() - 1));
        }
        this.B = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        this.c.a();
        rgq rgqVar = this.b;
        rgqVar.a = null;
        rgqVar.b = null;
        rgqVar.c = null;
        rgo rgoVar = this.a;
        rgoVar.c = null;
        rgoVar.d = null;
        rgoVar.m = null;
        rgoVar.g = null;
        rgoVar.j = null;
        rgoVar.h = null;
        rgoVar.n = null;
        rgoVar.i = null;
        rgoVar.o = null;
        rgoVar.a.clear();
        rgoVar.k = false;
        rgoVar.b.clear();
        rgoVar.l = false;
        this.B = false;
        this.d = null;
        this.e = null;
        this.k = null;
        this.f = null;
        this.g = null;
        this.l = null;
        this.D = 0;
        this.o = null;
        this.w = null;
        this.n = null;
        this.y = null;
        this.z = null;
        this.A = null;
        this.v = 0L;
        this.p = false;
        this.s.clear();
        this.u.b(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rgm
    public final void c(res resVar, Exception exc, rfg rfgVar, reb rebVar) {
        rfgVar.e();
        rhs rhsVar = new rhs("Fetching data failed", Collections.singletonList(exc));
        rhsVar.b(resVar, rebVar, rfgVar.a());
        this.s.add(rhsVar);
        if (Thread.currentThread() != this.w) {
            f(2);
        } else {
            l();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Comparable
    public final /* bridge */ /* synthetic */ int compareTo(Object obj) {
        rgt rgtVar = (rgt) obj;
        int iG = g() - rgtVar.g();
        return iG == 0 ? this.m - rgtVar.m : iG;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rgm
    public final void d(res resVar, Object obj, rfg rfgVar, reb rebVar, res resVar2) throws Throwable {
        this.n = resVar;
        this.y = obj;
        this.A = rfgVar;
        this.z = rebVar;
        this.x = resVar2;
        this.C = resVar != this.a.e().get(0);
        if (Thread.currentThread() == this.w) {
            i();
        } else {
            f(3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int e(int i) {
        if (i == 0) {
            throw null;
        }
        int i2 = i - 1;
        if (i2 == 0) {
            if (this.j.b()) {
                return 2;
            }
            return e(2);
        }
        if (i2 == 1) {
            if (this.j.a()) {
                return 3;
            }
            return e(3);
        }
        if (i2 == 2) {
            return 4;
        }
        if (i2 == 3 || i2 == 5) {
            return 6;
        }
        throw new IllegalArgumentException("Unrecognized stage: ".concat(rgs.a(i)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.rvq
    public final rvu eY() {
        return this.t;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(int i) {
        this.q = i;
        ((rhm) this.l).b().execute(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // java.lang.Runnable
    public final void run() {
        rfg rfgVar = this.A;
        try {
            try {
                if (this.p) {
                    k();
                } else {
                    int i = this.q;
                    int i2 = i - 1;
                    if (i == 0) {
                        throw null;
                    }
                    if (i2 == 0) {
                        this.D = e(1);
                        this.o = h();
                        l();
                    } else if (i2 == 1) {
                        l();
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("Unrecognized run reason: ".concat(i != 1 ? i != 2 ? "DECODE_DATA" : "SWITCH_TO_SOURCE_SERVICE" : "INITIALIZE"));
                        }
                        i();
                    }
                }
            } finally {
                if (rfgVar != null) {
                    rfgVar.e();
                }
            }
        } catch (rgi e) {
            throw e;
        } catch (Throwable th) {
            if (Log.isLoggable("DecodeJob", 3)) {
                Log.d("DecodeJob", "DecodeJob threw unexpectedly, isCancelled: " + this.p + ", stage: " + rgs.a(this.D), th);
            }
            if (this.D != 5) {
                this.s.add(th);
                k();
            }
            if (!this.p) {
                throw th;
            }
            throw th;
        }
    }
}
