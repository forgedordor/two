package defpackage;

import android.util.Log;
import androidx.car.app.model.Alert;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hqq extends hnb {
    public static final fduf a = fdvf.a(hwo.a);
    private static final AtomicReference s = new AtomicReference(false);
    public long b;
    public final hma c;
    public final Object d;
    public fdlr e;
    public Throwable f;
    public cva g;
    public final hum h;
    public final List i;
    public final cuz j;
    public final hoz k;
    public final cuz l;
    public final cuz m;
    public Set n;
    public fdis o;
    public boolean p;
    public final fduf q;
    public final hqi r;
    private final List t;
    private List u;
    private final List v;
    private List w;
    private hqh x;
    private final fcyh y;
    private final fdlt z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hqq(fcyh fcyhVar) {
        hma hmaVar = new hma(new fdae() { // from class: hqc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                fdis fdisVarV;
                hqq hqqVar = this.a;
                synchronized (hqqVar.d) {
                    fdisVarV = hqqVar.v();
                    if (((hqj) hqqVar.q.c()).compareTo(hqj.b) <= 0) {
                        throw fdle.a("Recomposer shutdown; frame clock awaiter will never resume", hqqVar.f);
                    }
                }
                if (fdisVarV != null) {
                    fdisVarV.w(fctx.a);
                }
                return fctx.a;
            }
        });
        this.c = hmaVar;
        this.d = new Object();
        this.t = new ArrayList();
        byte[] bArr = null;
        this.g = new cva(bArr);
        this.h = new hum(new hnq[16]);
        this.v = new ArrayList();
        this.i = new ArrayList();
        this.j = new cuz(bArr);
        this.k = new hoz();
        long[] jArr = cvp.a;
        this.l = new cuz(bArr);
        this.m = new cuz(bArr);
        this.q = fdvf.a(hqj.c);
        new hxn();
        fdlt fdltVar = new fdlt((fdlr) fcyhVar.get(fdlr.c));
        fdltVar.hK(new fdap() { // from class: hqd
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                final Throwable th = (Throwable) obj;
                CancellationException cancellationExceptionA = fdle.a("Recomposer effect job completed", th);
                final hqq hqqVar = this.a;
                synchronized (hqqVar.d) {
                    fdlr fdlrVar = hqqVar.e;
                    if (fdlrVar != null) {
                        hqqVar.q.f(hqj.b);
                        fdlrVar.t(cancellationExceptionA);
                        hqqVar.o = null;
                        fdlrVar.hK(new fdap() { // from class: hqa
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj2) {
                                Throwable th2 = (Throwable) obj2;
                                hqq hqqVar2 = hqqVar;
                                Object obj3 = hqqVar2.d;
                                Throwable th3 = th;
                                synchronized (obj3) {
                                    if (th3 != null) {
                                        if (th2 != null) {
                                            if (true == (th2 instanceof CancellationException)) {
                                                th2 = null;
                                            }
                                            if (th2 != null) {
                                                fcsw.a(th3, th2);
                                            }
                                        }
                                    }
                                    th3 = null;
                                    hqqVar2.f = th3;
                                    hqqVar2.q.f(hqj.a);
                                }
                                return fctx.a;
                            }
                        });
                    } else {
                        hqqVar.f = cancellationExceptionA;
                        hqqVar.q.f(hqj.a);
                    }
                }
                return fctx.a;
            }
        });
        this.z = fdltVar;
        this.y = fcyhVar.plus(hmaVar).plus(fdltVar);
        this.r = new hqi();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void D(hza hzaVar) {
        try {
            if (hzaVar.c() instanceof hzh) {
                throw new IllegalStateException("Unsupported concurrent change during composition. A state object was modified by composition as well as being modified outside composition.");
            }
        } finally {
            hzaVar.d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void F(hqq hqqVar, how howVar, how howVar2) {
        List list = howVar2.g;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                how howVar3 = (how) list.get(i);
                hoz hozVar = hqqVar.k;
                hot hotVar = howVar3.a;
                hpa hpaVar = new hpa(howVar3, howVar);
                hui.b(hozVar.a, hotVar, hpaVar);
                hui.b(hozVar.b, hpaVar.b, hotVar);
                F(hqqVar, howVar, howVar3);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void G(List list, hqq hqqVar, hnq hnqVar) {
        list.clear();
        synchronized (hqqVar.d) {
            Iterator it = hqqVar.i.iterator();
            while (it.hasNext()) {
                how howVar = (how) it.next();
                if (fdbq.f(howVar.c, hnqVar)) {
                    list.add(howVar);
                    it.remove();
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void H(hnq hnqVar) {
        if (this.t.remove(hnqVar)) {
            this.u = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean I() {
        return this.h.b != 0 || z() || this.j.k();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: private */
    public final void J(Throwable th, hnq hnqVar) throws Throwable {
        if (!((Boolean) s.get()).booleanValue() || (th instanceof hmi)) {
            synchronized (this.d) {
                hqh hqhVar = this.x;
                if (hqhVar != null) {
                    throw hqhVar.a;
                }
                this.x = new hqh(th);
            }
            throw th;
        }
        synchronized (this.d) {
            Log.e("ComposeInternal", "Error was captured in composition while live edit was enabled.", th);
            this.v.clear();
            this.h.g();
            this.g = new cva((byte[]) null);
            this.i.clear();
            this.j.d();
            this.l.d();
            this.x = new hqh(th);
            if (hnqVar != null) {
                y(hnqVar);
            }
            v();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean A() {
        boolean z;
        synchronized (this.d) {
            z = true;
            if (!this.g.l() && this.h.b == 0) {
                if (!z()) {
                    z = false;
                }
            }
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final boolean B() {
        List listG;
        boolean zI;
        synchronized (this.d) {
            if (this.g.k()) {
                return I();
            }
            hup hupVar = new hup(this.g);
            byte[] bArr = null;
            this.g = new cva(bArr);
            synchronized (this.d) {
                listG = g();
            }
            try {
                int size = listG.size();
                for (int i = 0; i < size; i++) {
                    ((hnq) listG.get(i)).r(hupVar);
                    if (((hqj) this.q.c()).compareTo(hqj.b) <= 0) {
                        break;
                    }
                }
                synchronized (this.d) {
                    this.g = new cva(bArr);
                }
                synchronized (this.d) {
                    if (v() != null) {
                        throw new IllegalStateException("called outside of runRecomposeAndApplyChanges");
                    }
                    zI = I();
                }
                return zI;
            } catch (Throwable th) {
                synchronized (this.d) {
                    this.g.h(hupVar);
                    throw th;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnb
    public final long a() {
        return 1000L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnb
    public final hna b() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnb
    public final hov c(how howVar) {
        hov hovVar;
        synchronized (this.d) {
            hovVar = (hov) this.l.b(howVar);
        }
        return hovVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnb
    public final fcyh d() {
        return this.y;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, CHECK_CAST, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 4, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v5, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r3v6, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.hnb
    public final void e(hnq hnqVar, fdat fdatVar) throws Throwable {
        boolean zT = hnqVar.t();
        try {
            iwm iwmVar = null;
            Object[] objArr = 0;
            hza hzaVarG = hzf.g(new hqb(hnqVar), new hqe(hnqVar, 0 == true ? 1 : 0));
            try {
                hzg hzgVarW = hzaVarG.w();
                try {
                    synchronized (((hne) hnqVar).b) {
                        ((hne) hnqVar).n();
                        cuz cuzVarF = ((hne) hnqVar).f();
                        try {
                            hne.w();
                            hmw hmwVar = ((hne) hnqVar).k;
                            if (!hmwVar.d.d()) {
                                hmz.j("Expected applyChanges() to have been called");
                            }
                            try {
                                hmwVar.Z(cuzVarF, fdatVar);
                            } finally {
                                hmwVar.C = null;
                            }
                        } catch (Throwable th) {
                            ((hne) hnqVar).g = cuzVarF;
                            throw th;
                        }
                    }
                    if (!zT) {
                        hzf.c();
                    }
                    synchronized (this.d) {
                        if (((hqj) this.q.c()).compareTo(hqj.b) > 0 && !g().contains(hnqVar)) {
                            this.t.add(hnqVar);
                            this.u = null;
                        }
                    }
                    try {
                        synchronized (this.d) {
                            List list = this.i;
                            int size = list.size();
                            int i = 0;
                            while (true) {
                                if (i >= size) {
                                    break;
                                }
                                if (fdbq.f(((how) list.get(i)).c, hnqVar)) {
                                    ArrayList arrayList = new ArrayList();
                                    G(arrayList, this, hnqVar);
                                    while (!arrayList.isEmpty()) {
                                        u(arrayList, null);
                                        G(arrayList, this, hnqVar);
                                    }
                                } else {
                                    i++;
                                }
                            }
                        }
                        try {
                            hnqVar.i();
                            hnqVar.j();
                            if (zT) {
                                return;
                            }
                            hzf.c();
                        } catch (Throwable th2) {
                            J(th2, null);
                        }
                    } catch (Throwable th3) {
                        J(th3, hnqVar);
                    }
                } catch (Throwable th4) {
                    try {
                        Set set = ((hne) hnqVar).c;
                        if (!set.isEmpty()) {
                            hxl hxlVar = ((hne) hnqVar).j;
                            try {
                                hxlVar.g(set, ((hne) hnqVar).k.Q());
                                hxlVar.d();
                                hxlVar.c();
                            } catch (Throwable th5) {
                                hxlVar.c();
                                throw th5;
                            }
                        }
                        throw th4;
                    } finally {
                    }
                }
            } finally {
                D(hzaVarG);
            }
        } catch (Throwable th6) {
            J(th6, hnqVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnb
    public final void f(how howVar) {
        fdis fdisVarV;
        synchronized (this.d) {
            hui.b(this.j, howVar.a, howVar);
            if (howVar.g != null) {
                F(this, howVar, howVar);
            }
            fdisVarV = v();
        }
        if (fdisVarV != null) {
            fdisVarV.w(fctx.a);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List g() {
        List arrayList = this.u;
        if (arrayList == null) {
            List list = this.t;
            arrayList = list.isEmpty() ? fcvo.a : new ArrayList(list);
            this.u = arrayList;
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnb
    public final void i(hnq hnqVar) {
        fdis fdisVarV;
        synchronized (this.d) {
            hum humVar = this.h;
            if (humVar.l(hnqVar)) {
                fdisVarV = null;
            } else {
                humVar.n(hnqVar);
                fdisVarV = v();
            }
        }
        if (fdisVarV != null) {
            fdisVarV.w(fctx.a);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0181  */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v8, types: [java.lang.Comparable] */
    @Override // defpackage.hnb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(how howVar, final hov hovVar, hlw hlwVar) {
        cvh cvhVar;
        byte[] bArr;
        cuz cuzVar;
        int i;
        int i2;
        synchronized (this.d) {
            this.l.e(howVar, hovVar);
            Object objF = this.m.f(howVar);
            if (objF == null) {
                cvhVar = cvi.b;
            } else if (objF instanceof cuu) {
                cvhVar = (cvh) objF;
            } else {
                Object[] objArr = cvi.a;
                cuu cuuVar = new cuu(1);
                cuuVar.h(objF);
                cvhVar = cuuVar;
            }
            if (cvhVar.p()) {
                Object[] objArr2 = cvhVar.b;
                int i3 = cvhVar.c;
                int i4 = 0;
                while (true) {
                    bArr = null;
                    if (i4 >= i3) {
                        break;
                    }
                    how howVar2 = (how) objArr2[i4];
                    hra hraVar = hovVar.a;
                    if (hraVar.h(howVar2.e)) {
                        i4++;
                    } else {
                        cuu cuuVar2 = new cuu(bArr);
                        Object[] objArr3 = cvhVar.b;
                        int i5 = cvhVar.c;
                        for (int i6 = 0; i6 < i5; i6++) {
                            Object obj = objArr3[i6];
                            if (hraVar.h(((how) obj).e)) {
                                cuuVar2.h(obj);
                            }
                        }
                        cvhVar = cuuVar2;
                    }
                }
                fdap fdapVar = new fdap() { // from class: hou
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        return Integer.valueOf(hovVar.a.a(((how) obj2).e));
                    }
                };
                if (cvhVar.c > 1) {
                    Object objInvoke = fdapVar.invoke(cvhVar.l(0));
                    int i7 = cvhVar.c;
                    int i8 = 1;
                    ?? r6 = objInvoke;
                    while (true) {
                        if (i8 >= i7) {
                            break;
                        }
                        Object objInvoke2 = fdapVar.invoke(cvhVar.l(i8));
                        if (r6.compareTo(objInvoke2) > 0) {
                            cuu cuuVar3 = new cuu(cvhVar.c);
                            Object[] objArr4 = cvhVar.b;
                            int i9 = cvhVar.c;
                            for (int i10 = 0; i10 < i9; i10++) {
                                cuuVar3.h(objArr4[i10]);
                            }
                            cus cusVar = cuuVar3.a;
                            if (cusVar == null) {
                                cusVar = new cus(cuuVar3);
                                cuuVar3.a = cusVar;
                            }
                            if (cusVar.size() > 1) {
                                fcva.s(cusVar, new huh(fdapVar));
                            }
                            cvhVar = cuuVar3;
                        } else {
                            i8++;
                            r6 = objInvoke2;
                        }
                    }
                }
                if (cvhVar.o()) {
                    cuzVar = cvp.b;
                    cuzVar.getClass();
                } else {
                    long[] jArr = cvp.a;
                    cuz cuzVar2 = new cuz(bArr);
                    hre hreVarD = hovVar.a.d();
                    try {
                        Object[] objArr5 = cvhVar.b;
                        int i11 = cvhVar.c;
                        for (int i12 = 0; i12 < i11; i12++) {
                            how howVar3 = (how) objArr5[i12];
                            int iA = hreVarD.a(howVar3.e);
                            int iL = hreVarD.l(iA);
                            hov.a(hreVarD, iL);
                            hov.a(hreVarD, iL);
                            while (true) {
                                i = hreVarD.q;
                                if (i == iL || i == hreVarD.r) {
                                    break;
                                } else if (iL < i + hreVarD.j(i)) {
                                    hreVarD.M();
                                } else {
                                    hreVarD.m();
                                }
                            }
                            if (i != iL) {
                                hmz.j("Unexpected slot table structure");
                            }
                            hreVarD.M();
                            hreVarD.y(iA - hreVarD.q);
                            cuzVar2.e(howVar3, hmz.g(howVar3.c, howVar3, hreVarD, hlwVar));
                        }
                        hov.a(hreVarD, Alert.DURATION_SHOW_INDEFINITELY);
                        hreVarD.A(true);
                        cuzVar = cuzVar2;
                    } catch (Throwable th) {
                        hreVarD.A(false);
                        throw th;
                    }
                }
                Object[] objArr6 = cuzVar.b;
                Object[] objArr7 = cuzVar.c;
                long[] jArr2 = cuzVar.a;
                int length = jArr2.length - 2;
                if (length >= 0) {
                    int i13 = 0;
                    while (true) {
                        long j = jArr2[i13];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i14 = i13 - length;
                            int i15 = 0;
                            while (true) {
                                i2 = 8 - ((~i14) >>> 31);
                                if (i15 >= i2) {
                                    break;
                                }
                                if ((255 & j) < 128) {
                                    int i16 = (i13 << 3) + i15;
                                    Object obj2 = objArr6[i16];
                                    this.l.e((how) obj2, (hov) objArr7[i16]);
                                }
                                j >>= 8;
                                i15++;
                            }
                            if (i2 != 8) {
                                break;
                            } else if (i13 == length) {
                                break;
                            } else {
                                i13++;
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnb
    public final void m(hnq hnqVar) {
        synchronized (this.d) {
            Set linkedHashSet = this.n;
            if (linkedHashSet == null) {
                linkedHashSet = new LinkedHashSet();
                this.n = linkedHashSet;
            }
            linkedHashSet.add(hnqVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnb
    public final void p(hnq hnqVar) {
        synchronized (this.d) {
            H(hnqVar);
            this.h.m(hnqVar);
            this.v.remove(hnqVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnb
    public final boolean q() {
        return ((Boolean) s.get()).booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnb
    public final boolean r() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnb
    public final boolean s() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0186, code lost:
    
        r0 = r10.size();
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x018b, code lost:
    
        if (r2 >= r0) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0195, code lost:
    
        if (((defpackage.fcti) r10.get(r2)).b == null) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0197, code lost:
    
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x019a, code lost:
    
        r0 = new java.util.ArrayList(r10.size());
        r2 = r10.size();
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01a8, code lost:
    
        if (r3 >= r2) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01aa, code lost:
    
        r4 = (defpackage.fcti) r10.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01b2, code lost:
    
        if (r4.b != null) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01b4, code lost:
    
        r4 = (defpackage.how) r4.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01b9, code lost:
    
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01ba, code lost:
    
        if (r4 == null) goto L129;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01bc, code lost:
    
        r0.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01bf, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01c2, code lost:
    
        monitor-enter(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01c3, code lost:
    
        defpackage.fcva.y(r21.i, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01c8, code lost:
    
        monitor-exit(r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01c9, code lost:
    
        r0 = new java.util.ArrayList(r10.size());
        r2 = r10.size();
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01d7, code lost:
    
        if (r3 >= r2) goto L130;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01d9, code lost:
    
        r4 = r10.get(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01e2, code lost:
    
        if (((defpackage.fcti) r4).b == null) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01e4, code lost:
    
        r0.add(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01e7, code lost:
    
        r3 = r3 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01ea, code lost:
    
        r10 = r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final List u(List list, cva cvaVar) {
        ArrayList<fcti> arrayList;
        HashMap map;
        Iterator it;
        HashMap map2;
        Iterator it2;
        List list2;
        HashMap map3 = new HashMap(list.size());
        int size = list.size();
        for (int i = 0; i < size; i++) {
            Object obj = list.get(i);
            hnq hnqVar = ((how) obj).c;
            Object arrayList2 = map3.get(hnqVar);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                map3.put(hnqVar, arrayList2);
            }
            ((ArrayList) arrayList2).add(obj);
        }
        Iterator it3 = map3.entrySet().iterator();
        while (it3.hasNext()) {
            Map.Entry entry = (Map.Entry) it3.next();
            hnq hnqVar2 = (hnq) entry.getKey();
            List list3 = (List) entry.getValue();
            if (hnqVar2.t()) {
                hmz.j("Check failed");
            }
            hza hzaVarG = hzf.g(new hqb(hnqVar2), new hqe(hnqVar2, cvaVar));
            try {
                hzg hzgVarW = hzaVarG.w();
                try {
                    Object obj2 = this.d;
                    synchronized (obj2) {
                        arrayList = new ArrayList(list3.size());
                        int size2 = list3.size();
                        int i2 = 0;
                        while (i2 < size2) {
                            how howVar = (how) list3.get(i2);
                            Object objA = hui.a(this.j, howVar.a);
                            final how howVar2 = (how) objA;
                            if (howVar2 != null) {
                                hoz hozVar = this.k;
                                map2 = map3;
                                Object objF = hozVar.b.f(howVar2);
                                if (objF != null) {
                                    it2 = it3;
                                    if (objF instanceof cuu) {
                                        cvh cvhVar = (cvh) objF;
                                        Object[] objArr = cvhVar.b;
                                        int i3 = cvhVar.c;
                                        int i4 = 0;
                                        while (i4 < i3) {
                                            Object obj3 = objArr[i4];
                                            obj3.getClass();
                                            int i5 = i3;
                                            hot hotVar = (hot) obj3;
                                            hui.c(hozVar.a, hotVar, new fdap() { // from class: hoy
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // defpackage.fdap
                                                public final Object invoke(Object obj4) {
                                                    return Boolean.valueOf(fdbq.f(((hpa) obj4).b, howVar2));
                                                }
                                            });
                                            i4++;
                                            i3 = i5;
                                            list3 = list3;
                                        }
                                    } else {
                                        list2 = list3;
                                        hui.c(hozVar.a, (hot) objF, new fdap() { // from class: hoy
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdap
                                            public final Object invoke(Object obj4) {
                                                return Boolean.valueOf(fdbq.f(((hpa) obj4).b, howVar2));
                                            }
                                        });
                                        arrayList.add(new fcti(howVar, objA));
                                        i2++;
                                        it3 = it2;
                                        map3 = map2;
                                        list3 = list2;
                                    }
                                }
                                list2 = list3;
                                arrayList.add(new fcti(howVar, objA));
                                i2++;
                                it3 = it2;
                                map3 = map2;
                                list3 = list2;
                            } else {
                                map2 = map3;
                            }
                            it2 = it3;
                            list2 = list3;
                            arrayList.add(new fcti(howVar, objA));
                            i2++;
                            it3 = it2;
                            map3 = map2;
                            list3 = list2;
                        }
                        map = map3;
                        it = it3;
                        int size3 = arrayList.size();
                        int i6 = 0;
                        while (true) {
                            if (i6 >= size3) {
                                break;
                            }
                            fcti fctiVar = (fcti) arrayList.get(i6);
                            if (fctiVar.b == null) {
                                hoz hozVar2 = this.k;
                                hot hotVar2 = ((how) fctiVar.a).a;
                                cuz cuzVar = hozVar2.a;
                                if (cuzVar.g(hotVar2)) {
                                    ArrayList arrayList3 = new ArrayList(fcva.p(arrayList, 10));
                                    for (fcti fctiVar2 : arrayList) {
                                        if (fctiVar2.b == null) {
                                            Object obj4 = fctiVar2.a;
                                            hpa hpaVar = (hpa) hui.a(cuzVar, ((how) obj4).a);
                                            if (cuzVar.j()) {
                                                hozVar2.b.d();
                                            }
                                            if (hpaVar != null) {
                                                how howVar3 = hpaVar.a;
                                                hui.b(this.m, hpaVar.b, howVar3);
                                                fctiVar2 = new fcti(obj4, howVar3);
                                            }
                                        }
                                        arrayList3.add(fctiVar2);
                                    }
                                    arrayList = arrayList3;
                                }
                            }
                            i6++;
                        }
                    }
                    int size4 = arrayList.size();
                    int i7 = 0;
                    while (true) {
                        if (i7 >= size4) {
                            break;
                        }
                        if (((fcti) arrayList.get(i7)).b != null) {
                            break;
                        }
                        i7++;
                    }
                    hnqVar2.o(arrayList);
                    D(hzaVarG);
                    it3 = it;
                    map3 = map;
                } finally {
                    hzg.E(hzgVarW);
                }
            } catch (Throwable th) {
                D(hzaVarG);
                throw th;
            }
        }
        return fcva.ao(map3.keySet());
    }

    /* JADX DEBUG: Class process forced to load method for inline: fdir.a(fdis):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fdis v() {
        hqj hqjVar;
        fduf fdufVar = this.q;
        byte[] bArr = null;
        if (((hqj) fdufVar.c()).compareTo(hqj.b) <= 0) {
            this.t.clear();
            this.u = fcvo.a;
            this.g = new cva(bArr);
            this.h.g();
            this.v.clear();
            this.i.clear();
            this.w = null;
            fdis fdisVar = this.o;
            if (fdisVar != null) {
                fdisVar.h(null);
            }
            this.o = null;
            this.x = null;
            return null;
        }
        if (this.x != null) {
            hqjVar = hqj.c;
        } else if (this.e == null) {
            this.g = new cva(bArr);
            this.h.g();
            hqjVar = z() ? hqj.d : hqj.c;
        } else {
            hqjVar = (this.h.b == 0 && !this.g.l() && this.v.isEmpty() && this.i.isEmpty() && !z() && !this.j.k()) ? hqj.e : hqj.f;
        }
        fdufVar.f(hqjVar);
        if (hqjVar != hqj.f) {
            return null;
        }
        fdis fdisVar2 = this.o;
        this.o = null;
        return fdisVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void w() {
        synchronized (this.d) {
            fduf fdufVar = this.q;
            if (((hqj) fdufVar.c()).compareTo(hqj.e) >= 0) {
                fdufVar.f(hqj.b);
            }
        }
        this.z.t(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void x() {
        synchronized (this.d) {
            this.p = true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void y(hnq hnqVar) {
        List arrayList = this.w;
        if (arrayList == null) {
            arrayList = new ArrayList();
            this.w = arrayList;
        }
        if (!arrayList.contains(hnqVar)) {
            arrayList.add(hnqVar);
        }
        H(hnqVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean z() {
        return !this.p && (this.c.b.get() & 134217727) > 0;
    }

    @Override // defpackage.hnb
    public final void k(Set set) {
    }
}
