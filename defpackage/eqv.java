package defpackage;

import android.os.Trace;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class eqv implements epi, eqy, epg {
    public boolean a;
    final /* synthetic */ eqw b;
    private final int c;
    private final eqx d;
    private final erc e;
    private final fdap f;
    private kil g;
    private izh h;
    private boolean i;
    private boolean j;
    private Object k;
    private boolean l;
    private equ m;
    private boolean n;
    private long o;
    private long p;
    private long q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eqv(eqw eqwVar, int i, long j, eqx eqxVar, erc ercVar, fdap fdapVar) {
        this(eqwVar, i, eqxVar, ercVar, fdapVar);
        this.g = new kil(j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f() {
        izh izhVar = this.h;
        if (izhVar != null) {
            izhVar.b();
        }
        this.h = null;
        this.m = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g() {
        int i = fdhq.a;
        long jB = fdhq.b();
        long jC = fdhr.c(jB, this.q);
        long jI = fdhi.i(jC);
        if (!fdhi.r(jC)) {
            jI = jI > 9223372036854L ? Long.MAX_VALUE : jI < -9223372036854L ? Long.MIN_VALUE : fdhk.d(jI);
        }
        this.p = jI;
        long j = this.o - jI;
        this.o = j;
        this.q = jB;
        kjv.a("compose:lazy:prefetch:available_time_nanos", j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean h() {
        return this.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0197 A[Catch: all -> 0x01d2, TryCatch #0 {all -> 0x01d2, blocks: (B:73:0x014b, B:75:0x0153, B:77:0x015b, B:80:0x0164, B:82:0x0170, B:84:0x0186, B:83:0x0173, B:85:0x0188, B:86:0x018f, B:88:0x0197, B:90:0x01a1, B:92:0x01a5, B:95:0x01ac, B:96:0x01af, B:98:0x01b9, B:103:0x01c5), top: B:170:0x014b }] */
    /* JADX WARN: Type inference failed for: r5v1, types: [eoi, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final boolean i(emp empVar) {
        long j;
        List list;
        List list2;
        int i = this.c;
        kjv.a("compose:lazy:prefetch:execute:item", i);
        eqw eqwVar = this.b;
        eoe eoeVar = eqwVar.a;
        ?? Invoke = eoeVar.b.invoke();
        if (!this.a) {
            int iB = Invoke.b();
            if (i >= 0 && i < iB) {
                Object objD = Invoke.d(i);
                Object obj = this.k;
                if (obj != null && !fdbq.f(objD, obj)) {
                    f();
                    return false;
                }
                Object objC = Invoke.c(i);
                eqx eqxVar = this.d;
                emr emrVar = eqxVar.c;
                if (eqxVar.b != objC || emrVar == null) {
                    cuz cuzVar = eqxVar.a;
                    Object objF = cuzVar.f(objC);
                    if (objF == null) {
                        objF = new emr();
                        cuzVar.e(objC, objF);
                    }
                    emrVar = (emr) objF;
                    eqxVar.b = objC;
                    eqxVar.c = emrVar;
                }
                long jA = empVar.a();
                this.o = jA;
                int i2 = fdhq.a;
                this.q = fdhq.b();
                this.p = 0L;
                kjv.a("compose:lazy:prefetch:available_time_nanos", jA);
                if (h()) {
                    j = 0;
                } else {
                    j = 0;
                    if (j(this.o, emrVar.a)) {
                        Trace.beginSection("compose:lazy:prefetch:compose");
                        try {
                            if (this.h != null) {
                                ebs.c("Request was already composed!");
                            }
                            fdat fdatVarB = eoeVar.b(i, objD, objC);
                            this.k = objD;
                            this.h = eqwVar.b.a().a(objD, fdatVarB);
                            this.j = true;
                            Trace.endSection();
                            g();
                            emrVar.a = emr.a(this.p, emrVar.a);
                        } finally {
                        }
                    }
                    if (!h()) {
                        return true;
                    }
                }
                if (!this.l) {
                    if (this.o <= j) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:resolve-nested");
                    try {
                        izh izhVar = this.h;
                        if (izhVar == null) {
                            ebs.a("Should precompose before resolving nested prefetch states");
                            throw new fcta();
                        }
                        final fdci fdciVar = new fdci();
                        izhVar.d(new fdap() { // from class: eqt
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj2) {
                                jgg jggVar = (jgg) obj2;
                                jggVar.getClass();
                                epj epjVar = ((erg) jggVar).a;
                                fdci fdciVar2 = fdciVar;
                                List listI = (List) fdciVar2.a;
                                if (listI != null) {
                                    listI.add(epjVar);
                                } else {
                                    listI = fcva.i(epjVar);
                                }
                                fdciVar2.a = listI;
                                return jgf.b;
                            }
                        });
                        List list3 = (List) fdciVar.a;
                        this.m = list3 != null ? new equ(this, list3) : null;
                        this.l = true;
                    } finally {
                    }
                }
                equ equVar = this.m;
                if (equVar != null) {
                    int i3 = emrVar.c;
                    boolean z = this.n;
                    int i4 = equVar.c;
                    List list4 = equVar.a;
                    if (i4 < list4.size()) {
                        if (equVar.f.a) {
                            ebs.d("Should not execute nested prefetch on canceled request");
                        }
                        Trace.beginSection("compose:lazy:prefetch:update_nested_prefetch_count");
                        try {
                            int size = list4.size();
                            for (int i5 = 0; i5 < size; i5++) {
                                ((epj) list4.get(i5)).d = i3;
                            }
                            Trace.endSection();
                            Trace.beginSection("compose:lazy:prefetch:nested");
                            while (equVar.c < list4.size()) {
                                try {
                                    List[] listArr = equVar.b;
                                    if (listArr[equVar.c] != null) {
                                        list = listArr[equVar.c];
                                        list.getClass();
                                        while (equVar.d < list.size()) {
                                            eqy eqyVar = (eqy) list.get(equVar.d);
                                            if (z) {
                                                eqv eqvVar = eqyVar instanceof eqv ? (eqv) eqyVar : null;
                                                if (eqvVar != null) {
                                                    eqvVar.b();
                                                }
                                            }
                                            equVar.e = true;
                                            if (!eqyVar.e(empVar)) {
                                                equVar.d++;
                                            }
                                        }
                                        equVar.d = 0;
                                        equVar.c++;
                                    } else if (empVar.a() > j) {
                                        int i6 = equVar.c;
                                        epj epjVar = (epj) list4.get(i6);
                                        fdap fdapVar = epjVar.a;
                                        if (fdapVar == null) {
                                            list2 = fcvo.a;
                                        } else {
                                            eph ephVar = new eph(epjVar, epjVar.d);
                                            fdapVar.invoke(ephVar);
                                            List list5 = ephVar.b;
                                            epjVar.f = list5.size();
                                            list2 = list5;
                                        }
                                        listArr[i6] = list2;
                                        list = listArr[equVar.c];
                                        list.getClass();
                                        while (equVar.d < list.size()) {
                                        }
                                        equVar.d = 0;
                                        equVar.c++;
                                    }
                                    return true;
                                } finally {
                                }
                            }
                        } finally {
                        }
                    }
                }
                equ equVar2 = this.m;
                if (equVar2 != null && equVar2.e) {
                    g();
                    kjv.a("compose:lazy:prefetch:execute:item", this.c);
                    equ equVar3 = this.m;
                    if (equVar3 != null) {
                        equVar3.e = false;
                    }
                }
                kil kilVar = this.g;
                if (!this.i && kilVar != null) {
                    if (!j(this.o, emrVar.b)) {
                        return true;
                    }
                    Trace.beginSection("compose:lazy:prefetch:measure");
                    try {
                        long j2 = kilVar.a;
                        if (this.a) {
                            ebs.c("Callers should check whether the request is still valid before calling performMeasure()");
                        }
                        if (this.i) {
                            ebs.c("Request was already measured!");
                        }
                        this.i = true;
                        izh izhVar2 = this.h;
                        if (izhVar2 == null) {
                            ebs.a("performComposition() must be called before performMeasure()");
                            throw new fcta();
                        }
                        int iA = izhVar2.a();
                        for (int i7 = 0; i7 < iA; i7++) {
                            izhVar2.c(i7, j2);
                        }
                        Trace.endSection();
                        g();
                        emrVar.b = emr.a(this.p, emrVar.b);
                        fdap fdapVar2 = this.f;
                        if (fdapVar2 != null) {
                            fdapVar2.invoke(this);
                        }
                    } finally {
                    }
                }
                equ equVar4 = this.m;
                if (this.i && this.l && equVar4 != null) {
                    List list6 = equVar4.a;
                    int size2 = list6.size();
                    int iMin = Integer.MAX_VALUE;
                    for (int i8 = 0; i8 < size2; i8++) {
                        iMin = Math.min(iMin, ((epj) list6.get(i8)).e);
                    }
                    if (iMin == Integer.MAX_VALUE) {
                        iMin = 0;
                    }
                    int i9 = emrVar.c;
                    emrVar.c = i9 == -1 ? iMin : ((i9 * 3) + iMin) / 4;
                    int size3 = list6.size();
                    int iMin2 = Integer.MAX_VALUE;
                    for (int i10 = 0; i10 < size3; i10++) {
                        iMin2 = Math.min(iMin2, ((epj) list6.get(i10)).f);
                    }
                    if (iMin2 == Integer.MAX_VALUE) {
                        iMin2 = 0;
                    }
                    if (iMin2 < iMin) {
                        emrVar.b = j;
                    }
                }
                return false;
            }
        }
        f();
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean j(long j, long j2) {
        erc ercVar;
        if (this.n || ((ercVar = this.e) != null && ercVar.d())) {
            j2 = 0;
        }
        return j > j2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.epi
    public final void a() {
        if (this.a) {
            return;
        }
        this.a = true;
        f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.epi
    public final void b() {
        this.n = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.epg
    public final int c() {
        izh izhVar = this.h;
        if (izhVar != null) {
            return izhVar.a();
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.epg
    public final void d(int i) {
        izh izhVar = this.h;
        if (izhVar != null) {
            izhVar.e(i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eqy
    public final boolean e(emp empVar) {
        boolean zI;
        if (!this.b.d) {
            return false;
        }
        if (this.n) {
            Trace.beginSection("compose:lazy:prefetch:execute:urgent");
            try {
                zI = i(empVar);
            } finally {
                Trace.endSection();
            }
        } else {
            zI = i(empVar);
        }
        kjv.a("compose:lazy:prefetch:execute:item", -1L);
        return zI;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "HandleAndRequestImpl { index = " + this.c + ", constraints = " + this.g + ", isComposed = " + h() + ", isMeasured = " + this.i + ", isCanceled = " + this.a + " }";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public eqv(eqw eqwVar, int i, eqx eqxVar, erc ercVar, fdap fdapVar) {
        this.b = eqwVar;
        this.c = i;
        this.d = eqxVar;
        this.e = ercVar;
        this.f = fdapVar;
        int i2 = fdhq.a;
        this.q = fdhq.b();
    }
}
