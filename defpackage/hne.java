package defpackage;

import android.os.Trace;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hne implements hnq, hqx, hpz {
    public final AtomicReference a = new AtomicReference(null);
    public final Object b = new Object();
    public final Set c;
    public final hra d;
    public final cuz e;
    public final cuz f;
    public cuz g;
    public hne h;
    public int i;
    public final hxl j;
    public final hmw k;
    public boolean l;
    private final hnb m;
    private final hlw n;
    private final cva o;
    private final cva p;
    private final hsm q;
    private final hsm r;
    private final cuz s;
    private boolean t;
    private fdat u;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ hne(hnb hnbVar, hlw hlwVar) {
        this.m = hnbVar;
        this.n = hlwVar;
        cvd cvdVar = new cvd(new cva((byte[]) null));
        this.c = cvdVar;
        hra hraVar = new hra();
        if (hnbVar.q()) {
            hraVar.e();
        }
        if (hnbVar.s()) {
            hraVar.f();
        }
        this.d = hraVar;
        long[] jArr = cvp.a;
        this.e = new cuz((byte[]) null);
        this.o = new cva((byte[]) null);
        this.p = new cva((byte[]) null);
        this.f = new cuz((byte[]) null);
        hsm hsmVar = new hsm();
        this.q = hsmVar;
        hsm hsmVar2 = new hsm();
        this.r = hsmVar2;
        this.s = new cuz((byte[]) null);
        this.g = new cuz((byte[]) null);
        this.j = new hxl();
        hmw hmwVar = new hmw(hlwVar, hnbVar, hraVar, cvdVar, hsmVar, hsmVar2, this);
        hnbVar.l(hmwVar);
        this.k = hmwVar;
        this.u = hmf.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void A() {
        AtomicReference atomicReference = this.a;
        Object andSet = atomicReference.getAndSet(null);
        if (fdbq.f(andSet, hnf.a)) {
            return;
        }
        if (andSet instanceof Set) {
            h((Set) andSet, false);
            return;
        }
        if (!(andSet instanceof Object[])) {
            if (andSet == null) {
                hmz.h("calling recordModificationsOf and applyChanges concurrently is not supported");
                throw new fcta();
            }
            Objects.toString(atomicReference);
            hmz.h("corrupt pendingModifications drain: ".concat(atomicReference.toString()));
            throw new fcta();
        }
        for (Set set : (Set[]) andSet) {
            h(set, false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void B(Object obj) {
        int i;
        Object objF = this.e.f(obj);
        if (objF == null) {
            return;
        }
        if (!(objF instanceof cva)) {
            hpx hpxVar = (hpx) objF;
            if (hpxVar.o(obj) == 4) {
                huq.a(this.s, obj, hpxVar);
                return;
            }
            return;
        }
        cva cvaVar = (cva) objF;
        Object[] objArr = cvaVar.b;
        long[] jArr = cvaVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = i2 - length;
                int i4 = 0;
                while (true) {
                    i = 8 - ((~i3) >>> 31);
                    if (i4 >= i) {
                        break;
                    }
                    if ((255 & j) < 128) {
                        hpx hpxVar2 = (hpx) objArr[(i2 << 3) + i4];
                        if (hpxVar2.o(obj) == 4) {
                            huq.a(this.s, obj, hpxVar2);
                        }
                    }
                    j >>= 8;
                    i4++;
                }
                if (i != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean C(hpx hpxVar, Object obj) {
        return t() && this.k.aj(hpxVar, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bb A[Catch: all -> 0x00d7, EDGE_INSN: B:70:0x00bb->B:54:0x00bb BREAK  A[LOOP:0: B:37:0x0077->B:51:0x00b4], EDGE_INSN: B:71:0x00bb->B:54:0x00bb BREAK  A[LOOP:0: B:37:0x0077->B:51:0x00b4], TRY_LEAVE, TryCatch #0 {, blocks: (B:4:0x000b, B:6:0x0010, B:8:0x0018, B:9:0x001d, B:11:0x0021, B:12:0x0026, B:14:0x002c, B:19:0x003c, B:24:0x0045, B:26:0x004a, B:27:0x0053, B:29:0x0057, B:30:0x005f, B:32:0x0067, B:34:0x006b, B:37:0x0077, B:39:0x0087, B:40:0x008a, B:42:0x0093, B:44:0x009d, B:48:0x00ab, B:51:0x00b4, B:52:0x00b7, B:54:0x00bb), top: B:68:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int D(hpx hpxVar, hlv hlvVar, Object obj) {
        char c;
        synchronized (this.b) {
            hne hneVar = this.h;
            if (hneVar != null) {
                hra hraVar = this.d;
                int i = this.i;
                if (hraVar.f) {
                    hmz.j("Writer is active");
                }
                if (i >= hraVar.b) {
                    hmz.j("Invalid group index");
                }
                if (hraVar.h(hlvVar)) {
                    int iA = hrc.a(hraVar.a, i) + i;
                    int i2 = hlvVar.a;
                    if (i > i2 || i2 >= iA) {
                        hneVar = null;
                    }
                }
            }
            if (hneVar == null) {
                if (C(hpxVar, obj)) {
                    return 4;
                }
                w();
                if (obj != null && (obj instanceof hnu)) {
                    Object objF = this.g.f(hpxVar);
                    if (objF == null) {
                        huq.a(this.g, hpxVar, obj);
                    } else if (objF instanceof cva) {
                        cva cvaVar = (cva) objF;
                        Object[] objArr = cvaVar.b;
                        long[] jArr = cvaVar.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i3 = 0;
                            loop0: while (true) {
                                long j = jArr[i3];
                                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                                    if (i3 == length) {
                                        break;
                                    }
                                    i3++;
                                } else {
                                    int i4 = i3 - length;
                                    int i5 = 0;
                                    while (true) {
                                        int i6 = 8 - ((~i4) >>> 31);
                                        if (i5 >= i6) {
                                            if (i6 != 8) {
                                                break;
                                            }
                                        } else {
                                            if ((j & 255) < 128) {
                                                c = '\b';
                                                if (objArr[(i3 << 3) + i5] == hqy.a) {
                                                    break loop0;
                                                }
                                            } else {
                                                c = '\b';
                                            }
                                            j >>= c;
                                            i5++;
                                        }
                                    }
                                }
                            }
                            huq.a(this.g, hpxVar, obj);
                        }
                    } else if (objF != hqy.a) {
                    }
                } else {
                    this.g.e(hpxVar, hqy.a);
                }
            }
            if (hneVar != null) {
                return hneVar.D(hpxVar, hlvVar, obj);
            }
            this.m.i(this);
            return t() ? 3 : 2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void w() {
        fdbq.f(null, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void x(Object obj, boolean z) {
        int i;
        Object objF = this.e.f(obj);
        if (objF == null) {
            return;
        }
        if (!(objF instanceof cva)) {
            hpx hpxVar = (hpx) objF;
            if (huq.c(this.s, obj, hpxVar) || hpxVar.o(obj) == 1) {
                return;
            }
            if (!hpxVar.m() || z) {
                this.o.g(hpxVar);
                return;
            } else {
                this.p.g(hpxVar);
                return;
            }
        }
        cva cvaVar = (cva) objF;
        Object[] objArr = cvaVar.b;
        long[] jArr = cvaVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = i2 - length;
                int i4 = 0;
                while (true) {
                    i = 8 - ((~i3) >>> 31);
                    if (i4 >= i) {
                        break;
                    }
                    if ((255 & j) < 128) {
                        hpx hpxVar2 = (hpx) objArr[(i2 << 3) + i4];
                        if (!huq.c(this.s, obj, hpxVar2) && hpxVar2.o(obj) != 1) {
                            if (!hpxVar2.m() || z) {
                                this.o.g(hpxVar2);
                            } else {
                                this.p.g(hpxVar2);
                            }
                        }
                    }
                    j >>= 8;
                    i4++;
                }
                if (i != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[CONST, GOTO]}, finally: {[CONST] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Incorrect finally slice size: {[CONST, GOTO] complete}, expected: {[CONST] complete} */
    /* JADX WARN: Finally extract failed */
    private final void y(hsm hsmVar) throws Throwable {
        long[] jArr;
        int i;
        long[] jArr2;
        long j;
        char c;
        long j2;
        char c2;
        long[] jArr3;
        hmw hmwVar = this.k;
        hxl hxlVar = this.j;
        hxlVar.g(this.c, hmwVar.Q());
        try {
            try {
                if (!hsmVar.d()) {
                    Trace.beginSection("Compose:applyChanges");
                    try {
                        hlw hlwVar = this.n;
                        hxl hxlVar2 = this.j;
                        hre hreVarD = this.d.d();
                        int i2 = 0;
                        try {
                            hsmVar.b(hlwVar, hreVarD, hxlVar2, this.k.Q());
                            hreVarD.A(true);
                            hlwVar.f();
                            Trace.endSection();
                            hxl hxlVar3 = this.j;
                            hxlVar3.e();
                            hum humVar = hxlVar3.c;
                            if (humVar.b != 0) {
                                Trace.beginSection("Compose:sideeffects");
                                try {
                                    Object[] objArr = humVar.a;
                                    int i3 = humVar.b;
                                    for (int i4 = 0; i4 < i3; i4++) {
                                        ((fdae) objArr[i4]).invoke();
                                    }
                                    humVar.g();
                                    Trace.endSection();
                                } finally {
                                }
                            }
                            if (this.t) {
                                Trace.beginSection("Compose:unobserve");
                                try {
                                    this.t = false;
                                    cuz cuzVar = this.e;
                                    long[] jArr4 = cuzVar.a;
                                    int length = jArr4.length - 2;
                                    if (length >= 0) {
                                        int i5 = 0;
                                        while (true) {
                                            long j3 = jArr4[i5];
                                            char c3 = 7;
                                            long j4 = -9187201950435737472L;
                                            if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                int i6 = i5 - length;
                                                int i7 = i2;
                                                while (true) {
                                                    i = 8 - ((~i6) >>> 31);
                                                    if (i7 >= i) {
                                                        break;
                                                    }
                                                    if ((j3 & 255) < 128) {
                                                        int i8 = (i5 << 3) + i7;
                                                        c = c3;
                                                        Object obj = cuzVar.b[i8];
                                                        Object obj2 = cuzVar.c[i8];
                                                        j2 = j4;
                                                        if (obj2 instanceof cva) {
                                                            obj2.getClass();
                                                            cva cvaVar = (cva) obj2;
                                                            Object[] objArr2 = cvaVar.b;
                                                            long[] jArr5 = cvaVar.a;
                                                            int length2 = jArr5.length - 2;
                                                            if (length2 >= 0) {
                                                                int i9 = 8;
                                                                while (true) {
                                                                    int i10 = length2;
                                                                    long j5 = jArr5[i2];
                                                                    j = j3;
                                                                    if ((((~j5) << c) & j5 & j2) != j2) {
                                                                        int i11 = 8 - ((~(i2 - i10)) >>> 31);
                                                                        int i12 = 0;
                                                                        while (i12 < i11) {
                                                                            if ((j5 & 255) < 128) {
                                                                                jArr3 = jArr4;
                                                                                int i13 = (i2 << 3) + i12;
                                                                                if (!((hpx) objArr2[i13]).l()) {
                                                                                    cvaVar.f(i13);
                                                                                }
                                                                            } else {
                                                                                jArr3 = jArr4;
                                                                            }
                                                                            j5 >>= i9;
                                                                            i12++;
                                                                            jArr4 = jArr3;
                                                                        }
                                                                        jArr2 = jArr4;
                                                                        if (i11 != i9) {
                                                                            break;
                                                                        }
                                                                    } else {
                                                                        jArr2 = jArr4;
                                                                    }
                                                                    length2 = i10;
                                                                    if (i2 == length2) {
                                                                        break;
                                                                    }
                                                                    i2++;
                                                                    j3 = j;
                                                                    jArr4 = jArr2;
                                                                    i9 = 8;
                                                                }
                                                            } else {
                                                                jArr2 = jArr4;
                                                                j = j3;
                                                            }
                                                            if (cvaVar.k()) {
                                                                cuzVar.c(i8);
                                                            }
                                                            c2 = '\b';
                                                        } else {
                                                            jArr2 = jArr4;
                                                            j = j3;
                                                            obj2.getClass();
                                                            if (!((hpx) obj2).l()) {
                                                                cuzVar.c(i8);
                                                            }
                                                            c2 = '\b';
                                                        }
                                                    } else {
                                                        jArr2 = jArr4;
                                                        j = j3;
                                                        c = c3;
                                                        j2 = j4;
                                                        c2 = '\b';
                                                    }
                                                    j3 = j >> c2;
                                                    i7++;
                                                    c3 = c;
                                                    j4 = j2;
                                                    jArr4 = jArr2;
                                                    i2 = 0;
                                                }
                                                jArr = jArr4;
                                                if (i != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr = jArr4;
                                            }
                                            if (i5 == length) {
                                                break;
                                            }
                                            i5++;
                                            jArr4 = jArr;
                                            i2 = 0;
                                        }
                                    }
                                    z();
                                    Trace.endSection();
                                } finally {
                                }
                            }
                            if (this.r.d()) {
                                this.j.d();
                            }
                        } catch (Throwable th) {
                            hreVarD.A(false);
                            throw th;
                        }
                    } finally {
                    }
                } else if (this.r.d()) {
                    hxlVar.d();
                }
                this.j.c();
            } catch (Throwable th2) {
                th = th2;
                this.j.c();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            if (this.r.d()) {
                this.j.d();
            }
            this.j.c();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e4 A[PHI: r21 r24 r28 r29
      0x00e4: PHI (r21v8 long) = (r21v7 long), (r21v10 long) binds: [B:38:0x00e2, B:35:0x00cc] A[DONT_GENERATE, DONT_INLINE]
      0x00e4: PHI (r24v4 int) = (r24v3 int), (r24v7 int) binds: [B:38:0x00e2, B:35:0x00cc] A[DONT_GENERATE, DONT_INLINE]
      0x00e4: PHI (r28v6 long[]) = (r28v5 long[]), (r28v9 long[]) binds: [B:38:0x00e2, B:35:0x00cc] A[DONT_GENERATE, DONT_INLINE]
      0x00e4: PHI (r29v3 int) = (r29v2 int), (r29v6 int) binds: [B:38:0x00e2, B:35:0x00cc] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void z() {
        long j;
        char c;
        long j2;
        long j3;
        long[] jArr;
        int i;
        long[] jArr2;
        int i2;
        long j4;
        char c2;
        long j5;
        int i3;
        int i4;
        long[] jArr3;
        int i5;
        int i6;
        cuz cuzVar = this.f;
        long[] jArr4 = cuzVar.a;
        int length = jArr4.length - 2;
        long j6 = 255;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i7 = 8;
        if (length >= 0) {
            int i8 = 0;
            while (true) {
                long j8 = jArr4[i8];
                j3 = 128;
                if ((((~j8) << c3) & j8 & j7) != j7) {
                    int i9 = 8 - ((~(i8 - length)) >>> 31);
                    int i10 = 0;
                    while (i10 < i9) {
                        if ((j8 & j6) < 128) {
                            j4 = j6;
                            int i11 = (i8 << 3) + i10;
                            Object obj = cuzVar.b[i11];
                            Object obj2 = cuzVar.c[i11];
                            c2 = c3;
                            if (obj2 instanceof cva) {
                                obj2.getClass();
                                cva cvaVar = (cva) obj2;
                                Object[] objArr = cvaVar.b;
                                j5 = j7;
                                long[] jArr5 = cvaVar.a;
                                int length2 = jArr5.length - 2;
                                if (length2 >= 0) {
                                    int i12 = i7;
                                    i3 = i8;
                                    int i13 = 0;
                                    while (true) {
                                        long j9 = jArr5[i13];
                                        Object[] objArr2 = objArr;
                                        long[] jArr6 = jArr5;
                                        if ((((~j9) << c2) & j9 & j5) != j5) {
                                            int i14 = 8 - ((~(i13 - length2)) >>> 31);
                                            int i15 = 0;
                                            while (i15 < i14) {
                                                if ((j9 & j4) < 128) {
                                                    jArr3 = jArr4;
                                                    int i16 = (i13 << 3) + i15;
                                                    i5 = i10;
                                                    i6 = i15;
                                                    if (!this.e.h((hnu) objArr2[i16])) {
                                                        cvaVar.f(i16);
                                                    }
                                                } else {
                                                    jArr3 = jArr4;
                                                    i5 = i10;
                                                    i6 = i15;
                                                }
                                                j9 >>= i12;
                                                i15 = i6 + 1;
                                                jArr4 = jArr3;
                                                i10 = i5;
                                            }
                                            jArr2 = jArr4;
                                            i2 = i10;
                                            if (i14 != i12) {
                                                break;
                                            }
                                        } else {
                                            jArr2 = jArr4;
                                            i2 = i10;
                                        }
                                        if (i13 == length2) {
                                            break;
                                        }
                                        i13++;
                                        objArr = objArr2;
                                        jArr5 = jArr6;
                                        jArr4 = jArr2;
                                        i10 = i2;
                                        i12 = 8;
                                    }
                                } else {
                                    jArr2 = jArr4;
                                    i2 = i10;
                                    i3 = i8;
                                }
                                if (cvaVar.k()) {
                                    cuzVar.c(i11);
                                }
                                i4 = 8;
                            } else {
                                jArr2 = jArr4;
                                i2 = i10;
                                j5 = j7;
                                i3 = i8;
                                obj2.getClass();
                                if (!this.e.h((hnu) obj2)) {
                                }
                                i4 = 8;
                            }
                        } else {
                            jArr2 = jArr4;
                            i2 = i10;
                            j4 = j6;
                            c2 = c3;
                            j5 = j7;
                            i3 = i8;
                            i4 = i7;
                        }
                        j8 >>= i4;
                        i10 = i2 + 1;
                        i7 = i4;
                        c3 = c2;
                        j6 = j4;
                        j7 = j5;
                        i8 = i3;
                        jArr4 = jArr2;
                    }
                    jArr = jArr4;
                    j = j6;
                    c = c3;
                    j2 = j7;
                    int i17 = i8;
                    if (i9 != i7) {
                        break;
                    } else {
                        i = i17;
                    }
                } else {
                    jArr = jArr4;
                    j = j6;
                    c = c3;
                    j2 = j7;
                    i = i8;
                }
                if (i == length) {
                    break;
                }
                i8 = i + 1;
                c3 = c;
                j6 = j;
                j7 = j2;
                jArr4 = jArr;
                i7 = 8;
            }
        } else {
            j = 255;
            c = 7;
            j2 = -9187201950435737472L;
            j3 = 128;
        }
        cva cvaVar2 = this.p;
        if (!cvaVar2.l()) {
            return;
        }
        Object[] objArr3 = cvaVar2.b;
        long[] jArr7 = cvaVar2.a;
        int length3 = jArr7.length - 2;
        if (length3 < 0) {
            return;
        }
        int i18 = 0;
        while (true) {
            long j10 = jArr7[i18];
            if ((((~j10) << c) & j10 & j2) != j2) {
                int i19 = 8 - ((~(i18 - length3)) >>> 31);
                for (int i20 = 0; i20 < i19; i20++) {
                    if ((j10 & j) < j3) {
                        int i21 = (i18 << 3) + i20;
                        if (!((hpx) objArr3[i21]).m()) {
                            cvaVar2.f(i21);
                        }
                    }
                    j10 >>= 8;
                }
                if (i19 != 8) {
                    return;
                }
            }
            if (i18 == length3) {
                return;
            } else {
                i18++;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ac  */
    @Override // defpackage.hnq, defpackage.hpz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        hpx hpxVarP;
        int i;
        char c;
        hmw hmwVar = this.k;
        if (hmwVar.p <= 0 && (hpxVarP = hmwVar.P()) != null) {
            hpxVarP.n();
            if ((hpxVarP.a & 32) == 0) {
                cuq cuqVar = hpxVarP.f;
                if (cuqVar == null) {
                    cuqVar = new cuq((byte[]) null);
                    hpxVarP.f = cuqVar;
                }
                if (cuqVar.d(obj, hpxVarP.e) == hpxVarP.e) {
                    return;
                }
            }
            if (obj instanceof iax) {
                ((iax) obj).j(1);
            }
            huq.a(this.e, obj, hpxVarP);
            if (obj instanceof hnu) {
                hnu hnuVar = (hnu) obj;
                hns hnsVarF = hnuVar.f();
                cuz cuzVar = this.f;
                huq.b(cuzVar, obj);
                cve cveVar = hnsVarF.d;
                Object[] objArr = cveVar.b;
                long[] jArr = cveVar.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j = jArr[i2];
                        int i3 = i2;
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i4 = i3 - length;
                            int i5 = 0;
                            while (true) {
                                i = 8 - ((~i4) >>> 31);
                                if (i5 >= i) {
                                    break;
                                }
                                if ((j & 255) < 128) {
                                    iaw iawVar = (iaw) objArr[(i3 << 3) + i5];
                                    c = '\b';
                                    if (iawVar instanceof iax) {
                                        ((iax) iawVar).j(1);
                                    }
                                    huq.a(cuzVar, iawVar, obj);
                                } else {
                                    c = '\b';
                                }
                                j >>= c;
                                i5++;
                            }
                            if (i != 8) {
                                break;
                            } else if (i3 == length) {
                                break;
                            } else {
                                i2 = i3 + 1;
                            }
                        }
                    }
                }
                Object obj2 = hnsVarF.e;
                cuz cuzVar2 = hpxVarP.g;
                if (cuzVar2 == null) {
                    cuzVar2 = new cuz((byte[]) null);
                    hpxVarP.g = cuzVar2;
                }
                cuzVar2.e(hnuVar, obj2);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hpz
    public final void b() {
        this.t = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hpz
    public final int c(hpx hpxVar, Object obj) {
        hne hneVar;
        if ((hpxVar.a & 2) != 0) {
            hpxVar.c(true);
        }
        hlv hlvVar = hpxVar.c;
        if (hlvVar != null && hlvVar.a()) {
            if (!this.d.h(hlvVar)) {
                synchronized (this.b) {
                    hneVar = this.h;
                }
                return (hneVar == null || !hneVar.C(hpxVar, obj)) ? 1 : 4;
            }
            if (hpxVar.d != null) {
                return D(hpxVar, hlvVar, obj);
            }
        }
        return 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hna
    public final void d() {
        synchronized (this.b) {
            hmw hmwVar = this.k;
            if (hmwVar.r) {
                hpq.b("Composition is disposed while composing. If dispose is triggered by a call in @Composable function, consider wrapping it with SideEffect block.");
            }
            if (!this.l) {
                this.l = true;
                this.u = hmf.b;
                hsm hsmVar = hmwVar.w;
                if (hsmVar != null) {
                    y(hsmVar);
                }
                hra hraVar = this.d;
                boolean z = hraVar.b > 0;
                if (z || !this.c.isEmpty()) {
                    hxl hxlVar = this.j;
                    try {
                        hxlVar.g(this.c, hmwVar.Q());
                        if (z) {
                            hre hreVarD = hraVar.d();
                            try {
                                hmz.l(hreVarD, hxlVar);
                                hreVarD.A(true);
                                hlw hlwVar = this.n;
                                hlwVar.c();
                                hlwVar.f();
                                hxlVar.e();
                            } catch (Throwable th) {
                                hreVarD.A(false);
                                throw th;
                            }
                        }
                        hxlVar.d();
                    } finally {
                        hxlVar.c();
                    }
                }
                hmw hmwVar2 = this.k;
                Trace.beginSection("Compose:Composer.dispose");
                try {
                    hmwVar2.b.o(hmwVar2);
                    hmwVar2.Y();
                    hmwVar2.a.c();
                    Trace.endSection();
                } catch (Throwable th2) {
                    Trace.endSection();
                    throw th2;
                }
            }
        }
        this.m.p(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hna
    public final boolean e() {
        return this.l;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final cuz f() {
        cuz cuzVar = this.g;
        long[] jArr = cvp.a;
        this.g = new cuz((byte[]) null);
        return cuzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnq
    public final void g() {
        this.a.set(null);
        this.q.a();
        this.r.a();
        Set set = this.c;
        if (set.isEmpty()) {
            return;
        }
        hxl hxlVar = this.j;
        try {
            hxlVar.g(set, this.k.Q());
            hxlVar.d();
        } finally {
            hxlVar.c();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0251 A[PHI: r24 r33
      0x0251: PHI (r24v14 long[]) = (r24v13 long[]), (r24v13 long[]), (r24v15 long[]) binds: [B:115:0x0249, B:117:0x024f, B:112:0x0239] A[DONT_GENERATE, DONT_INLINE]
      0x0251: PHI (r33v11 long) = (r33v10 long), (r33v10 long), (r33v12 long) binds: [B:115:0x0249, B:117:0x024f, B:112:0x0239] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0176 A[EDGE_INSN: B:71:0x0176->B:225:0x0113 BREAK  A[LOOP:13: B:61:0x0144->B:72:0x0178]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(Set set, boolean z) {
        char c;
        long j;
        long j2;
        long j3;
        int i;
        long[] jArr;
        int i2;
        long[] jArr2;
        int i3;
        int i4;
        long j4;
        boolean zJ;
        long[] jArr3;
        long[] jArr4;
        long[] jArr5;
        long j5;
        int i5;
        int i6;
        long j6;
        long j7;
        char c2;
        long j8;
        int i7;
        int i8;
        int i9;
        Object obj = null;
        char c3 = 7;
        long j9 = -9187201950435737472L;
        int i10 = 8;
        if (set instanceof hup) {
            cvr cvrVar = ((hup) set).a;
            Object[] objArr = cvrVar.b;
            long[] jArr6 = cvrVar.a;
            int length = jArr6.length - 2;
            if (length >= 0) {
                int i11 = 0;
                j2 = 128;
                while (true) {
                    long j10 = jArr6[i11];
                    j3 = 255;
                    if ((((~j10) << c3) & j10 & j9) != j9) {
                        int i12 = 8 - ((~(i11 - length)) >>> 31);
                        int i13 = 0;
                        while (i13 < i12) {
                            if ((j10 & 255) < 128) {
                                c2 = c3;
                                Object obj2 = objArr[(i11 << 3) + i13];
                                j8 = j9;
                                if (obj2 instanceof hpx) {
                                    ((hpx) obj2).o(obj);
                                    j7 = j10;
                                    i8 = i10;
                                    i7 = length;
                                } else {
                                    x(obj2, z);
                                    Object objF = this.f.f(obj2);
                                    if (objF != null) {
                                        if (objF instanceof cva) {
                                            cva cvaVar = (cva) objF;
                                            Object[] objArr2 = cvaVar.b;
                                            long[] jArr7 = cvaVar.a;
                                            int length2 = jArr7.length - 2;
                                            if (length2 >= 0) {
                                                j7 = j10;
                                                int i14 = 0;
                                                while (true) {
                                                    long j11 = jArr7[i14];
                                                    int i15 = i10;
                                                    i7 = length;
                                                    if ((((~j11) << c2) & j11 & j8) != j8) {
                                                        int i16 = 8 - ((~(i14 - length2)) >>> 31);
                                                        int i17 = 0;
                                                        while (i17 < i16) {
                                                            if ((j11 & 255) < 128) {
                                                                i9 = i15;
                                                                x((hnu) objArr2[(i14 << 3) + i17], z);
                                                            } else {
                                                                i9 = i15;
                                                            }
                                                            j11 >>= i9;
                                                            i17++;
                                                            i15 = i9;
                                                        }
                                                        if (i16 != i15) {
                                                            break;
                                                        }
                                                        if (i14 == length2) {
                                                            break;
                                                        }
                                                        i14++;
                                                        length = i7;
                                                        i10 = 8;
                                                    }
                                                }
                                            }
                                        } else {
                                            j7 = j10;
                                            i7 = length;
                                            x((hnu) objF, z);
                                        }
                                        i8 = 8;
                                    }
                                    j7 = j10;
                                }
                                i13++;
                                length = i7;
                                i10 = i8;
                                c3 = c2;
                                j9 = j8;
                                j10 = j7 >> i8;
                                obj = null;
                            } else {
                                j7 = j10;
                                c2 = c3;
                                j8 = j9;
                            }
                            i7 = length;
                            i8 = i10;
                            i13++;
                            length = i7;
                            i10 = i8;
                            c3 = c2;
                            j9 = j8;
                            j10 = j7 >> i8;
                            obj = null;
                        }
                        c = c3;
                        j = j9;
                        int i18 = length;
                        if (i12 != i10) {
                            break;
                        } else {
                            length = i18;
                        }
                    } else {
                        c = c3;
                        j = j9;
                    }
                    if (i11 == length) {
                        break;
                    }
                    i11++;
                    c3 = c;
                    j9 = j;
                    obj = null;
                    i10 = 8;
                }
            } else {
                c = 7;
                j = -9187201950435737472L;
                j2 = 128;
                j3 = 255;
            }
        } else {
            c = 7;
            j = -9187201950435737472L;
            j2 = 128;
            j3 = 255;
            for (Object obj3 : set) {
                if (obj3 instanceof hpx) {
                    ((hpx) obj3).o(null);
                } else {
                    x(obj3, z);
                    Object objF2 = this.f.f(obj3);
                    if (objF2 != null) {
                        if (objF2 instanceof cva) {
                            cva cvaVar2 = (cva) objF2;
                            Object[] objArr3 = cvaVar2.b;
                            long[] jArr8 = cvaVar2.a;
                            int length3 = jArr8.length - 2;
                            if (length3 >= 0) {
                                while (true) {
                                    long j12 = jArr8[i];
                                    if ((((~j12) << 7) & j12 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i19 = 8 - ((~(i - length3)) >>> 31);
                                        for (int i20 = 0; i20 < i19; i20++) {
                                            if ((j12 & 255) < 128) {
                                                x((hnu) objArr3[(i << 3) + i20], z);
                                            }
                                            j12 >>= 8;
                                        }
                                        if (i19 == 8) {
                                            i = i != length3 ? i + 1 : 0;
                                        }
                                    }
                                }
                            }
                        } else {
                            x((hnu) objF2, z);
                        }
                    }
                }
            }
        }
        cva cvaVar3 = this.p;
        cva cvaVar4 = this.o;
        if (z && cvaVar3.l()) {
            cuz cuzVar = this.e;
            long[] jArr9 = cuzVar.a;
            int length4 = jArr9.length - 2;
            if (length4 >= 0) {
                int i21 = 0;
                while (true) {
                    long j13 = jArr9[i21];
                    if ((((~j13) << c) & j13 & j) != j) {
                        int i22 = 8 - ((~(i21 - length4)) >>> 31);
                        int i23 = 0;
                        while (i23 < i22) {
                            if ((j13 & j3) < j2) {
                                int i24 = (i21 << 3) + i23;
                                Object obj4 = cuzVar.b[i24];
                                Object obj5 = cuzVar.c[i24];
                                if (obj5 instanceof cva) {
                                    obj5.getClass();
                                    cva cvaVar5 = (cva) obj5;
                                    Object[] objArr4 = cvaVar5.b;
                                    long[] jArr10 = cvaVar5.a;
                                    int length5 = jArr10.length - 2;
                                    jArr5 = jArr9;
                                    j5 = j13;
                                    if (length5 >= 0) {
                                        int i25 = 0;
                                        while (true) {
                                            long j14 = jArr10[i25];
                                            Object[] objArr5 = objArr4;
                                            long[] jArr11 = jArr10;
                                            if ((((~j14) << c) & j14 & j) != j) {
                                                int i26 = 8 - ((~(i25 - length5)) >>> 31);
                                                i5 = length5;
                                                int i27 = 0;
                                                while (i27 < i26) {
                                                    if ((j14 & j3) < j2) {
                                                        i6 = i27;
                                                        int i28 = (i25 << 3) + i6;
                                                        j6 = j14;
                                                        hpx hpxVar = (hpx) objArr5[i28];
                                                        if (cvaVar3.j(hpxVar) || cvaVar4.j(hpxVar)) {
                                                            cvaVar5.f(i28);
                                                        }
                                                    } else {
                                                        i6 = i27;
                                                        j6 = j14;
                                                    }
                                                    j14 = j6 >> 8;
                                                    i27 = i6 + 1;
                                                }
                                                if (i26 != 8) {
                                                    break;
                                                }
                                            } else {
                                                i5 = length5;
                                            }
                                            if (i25 == i5) {
                                                break;
                                            }
                                            i25++;
                                            length5 = i5;
                                            objArr4 = objArr5;
                                            jArr10 = jArr11;
                                        }
                                    }
                                    if (cvaVar5.k()) {
                                        cuzVar.c(i24);
                                    }
                                } else {
                                    jArr5 = jArr9;
                                    j5 = j13;
                                    obj5.getClass();
                                    hpx hpxVar2 = (hpx) obj5;
                                    if (cvaVar3.j(hpxVar2) || cvaVar4.j(hpxVar2)) {
                                    }
                                }
                            } else {
                                jArr5 = jArr9;
                                j5 = j13;
                            }
                            j13 = j5 >> 8;
                            i23++;
                            jArr9 = jArr5;
                        }
                        jArr4 = jArr9;
                        if (i22 != 8) {
                            break;
                        }
                    } else {
                        jArr4 = jArr9;
                    }
                    if (i21 == length4) {
                        break;
                    }
                    i21++;
                    jArr9 = jArr4;
                }
            }
            cvaVar3.a();
            z();
            return;
        }
        if (cvaVar4.l()) {
            cuz cuzVar2 = this.e;
            long[] jArr12 = cuzVar2.a;
            int length6 = jArr12.length - 2;
            if (length6 >= 0) {
                int i29 = 0;
                while (true) {
                    long j15 = jArr12[i29];
                    if ((((~j15) << c) & j15 & j) != j) {
                        int i30 = 8 - ((~(i29 - length6)) >>> 31);
                        int i31 = 0;
                        while (i31 < i30) {
                            if ((j15 & j3) < j2) {
                                int i32 = (i29 << 3) + i31;
                                Object obj6 = cuzVar2.b[i32];
                                Object obj7 = cuzVar2.c[i32];
                                if (obj7 instanceof cva) {
                                    obj7.getClass();
                                    cva cvaVar6 = (cva) obj7;
                                    Object[] objArr6 = cvaVar6.b;
                                    long[] jArr13 = cvaVar6.a;
                                    int length7 = jArr13.length - 2;
                                    if (length7 >= 0) {
                                        j4 = j15;
                                        int i33 = 0;
                                        while (true) {
                                            long j16 = jArr13[i33];
                                            i3 = length6;
                                            i4 = i29;
                                            if ((((~j16) << c) & j16 & j) != j) {
                                                int i34 = 8 - ((~(i33 - length7)) >>> 31);
                                                int i35 = 0;
                                                while (i35 < i34) {
                                                    if ((j16 & j3) < j2) {
                                                        int i36 = (i33 << 3) + i35;
                                                        jArr3 = jArr12;
                                                        if (cvaVar4.j((hpx) objArr6[i36])) {
                                                            cvaVar6.f(i36);
                                                        }
                                                    } else {
                                                        jArr3 = jArr12;
                                                    }
                                                    j16 >>= 8;
                                                    i35++;
                                                    jArr12 = jArr3;
                                                }
                                                jArr2 = jArr12;
                                                if (i34 != 8) {
                                                    break;
                                                }
                                            } else {
                                                jArr2 = jArr12;
                                            }
                                            if (i33 == length7) {
                                                break;
                                            }
                                            i33++;
                                            length6 = i3;
                                            i29 = i4;
                                            jArr12 = jArr2;
                                        }
                                    } else {
                                        jArr2 = jArr12;
                                        i3 = length6;
                                        i4 = i29;
                                        j4 = j15;
                                    }
                                    zJ = cvaVar6.k();
                                } else {
                                    jArr2 = jArr12;
                                    i3 = length6;
                                    i4 = i29;
                                    j4 = j15;
                                    obj7.getClass();
                                    zJ = cvaVar4.j((hpx) obj7);
                                }
                                if (zJ) {
                                    cuzVar2.c(i32);
                                }
                            } else {
                                jArr2 = jArr12;
                                i3 = length6;
                                i4 = i29;
                                j4 = j15;
                            }
                            j15 = j4 >> 8;
                            i31++;
                            length6 = i3;
                            i29 = i4;
                            jArr12 = jArr2;
                        }
                        jArr = jArr12;
                        int i37 = length6;
                        int i38 = i29;
                        if (i30 != 8) {
                            break;
                        }
                        length6 = i37;
                        i2 = i38;
                    } else {
                        jArr = jArr12;
                        i2 = i29;
                    }
                    if (i2 == length6) {
                        break;
                    }
                    i29 = i2 + 1;
                    jArr12 = jArr;
                }
            }
            z();
            cvaVar4.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 4, expect 1 */
    @Override // defpackage.hnq
    public final void i() {
        synchronized (this.b) {
            try {
                y(this.q);
                A();
            } catch (Throwable th) {
                try {
                    Set set = this.c;
                    if (!set.isEmpty()) {
                        hxl hxlVar = this.j;
                        try {
                            hxlVar.g(set, this.k.Q());
                            hxlVar.d();
                            hxlVar.c();
                        } catch (Throwable th2) {
                            hxlVar.c();
                            throw th2;
                        }
                    }
                    throw th;
                } catch (Throwable th3) {
                    g();
                    throw th3;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 4, expect 1 */
    @Override // defpackage.hnq
    public final void j() {
        synchronized (this.b) {
            try {
                hsm hsmVar = this.r;
                if (hsmVar.e()) {
                    y(hsmVar);
                }
            } catch (Throwable th) {
                try {
                    Set set = this.c;
                    if (!set.isEmpty()) {
                        hxl hxlVar = this.j;
                        try {
                            hxlVar.g(set, this.k.Q());
                            hxlVar.d();
                            hxlVar.c();
                        } catch (Throwable th2) {
                            hxlVar.c();
                            throw th2;
                        }
                    }
                    throw th;
                } catch (Throwable th3) {
                    g();
                    throw th3;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 4, expect 1 */
    @Override // defpackage.hnq
    public final void k() {
        hxl hxlVar;
        synchronized (this.b) {
            try {
                hmw hmwVar = this.k;
                hmwVar.k = null;
                Set set = this.c;
                if (!set.isEmpty()) {
                    hxlVar = this.j;
                    try {
                        hxlVar.g(set, hmwVar.Q());
                        hxlVar.d();
                        hxlVar.c();
                    } finally {
                    }
                }
            } catch (Throwable th) {
                try {
                    Set set2 = this.c;
                    if (!set2.isEmpty()) {
                        hxlVar = this.j;
                        try {
                            hxlVar.g(set2, this.k.Q());
                            hxlVar.d();
                            hxlVar.c();
                        } finally {
                        }
                    }
                    throw th;
                } catch (Throwable th2) {
                    g();
                    throw th2;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(fdat fdatVar) {
        if (this.l) {
            hpq.b("The composition is disposed");
        }
        this.u = fdatVar;
        this.m.e(this, fdatVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hqx
    public final void m() {
        synchronized (this.b) {
            hra hraVar = this.d;
            boolean z = hraVar.b > 0;
            if (z || !this.c.isEmpty()) {
                Trace.beginSection("Compose:deactivate");
                try {
                    hxl hxlVar = this.j;
                    try {
                        hxlVar.g(this.c, this.k.Q());
                        if (z) {
                            hre hreVarD = hraVar.d();
                            try {
                                hmz.k(hreVarD, hxlVar);
                                hreVarD.A(true);
                                this.n.f();
                                hxlVar.e();
                            } catch (Throwable th) {
                                hreVarD.A(false);
                                throw th;
                            }
                        }
                        hxlVar.d();
                    } finally {
                        hxlVar.c();
                    }
                } finally {
                    Trace.endSection();
                }
            }
            this.e.d();
            this.f.d();
            this.g.d();
            this.q.a();
            this.r.a();
            this.k.Y();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n() {
        AtomicReference atomicReference = this.a;
        Object obj = hnf.a;
        Object andSet = atomicReference.getAndSet(obj);
        if (andSet != null) {
            if (fdbq.f(andSet, obj)) {
                hmz.h("pending composition has not been applied");
                throw new fcta();
            }
            if (andSet instanceof Set) {
                h((Set) andSet, true);
                return;
            }
            if (!(andSet instanceof Object[])) {
                Objects.toString(atomicReference);
                hmz.h("corrupt pendingModifications drain: ".concat(atomicReference.toString()));
                throw new fcta();
            }
            for (Set set : (Set[]) andSet) {
                h(set, true);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010f A[Catch: all -> 0x0213, TryCatch #7 {all -> 0x0213, blocks: (B:10:0x002f, B:12:0x0041, B:14:0x006f, B:16:0x0077, B:17:0x007a, B:19:0x0098, B:68:0x01c2, B:21:0x00a2, B:22:0x00a5, B:23:0x00a6, B:25:0x00ae, B:28:0x00b5, B:30:0x00bb, B:31:0x00c0, B:33:0x00c4, B:34:0x00c9, B:36:0x00d6, B:41:0x00f4, B:42:0x00f6, B:44:0x0106, B:46:0x010f, B:48:0x0117, B:50:0x0128, B:52:0x0130, B:54:0x0143, B:67:0x01bf, B:94:0x01f6, B:95:0x01f9, B:97:0x01fb, B:98:0x01fe, B:37:0x00e4, B:26:0x00b1, B:99:0x01ff, B:18:0x007e, B:43:0x00ff), top: B:136:0x002f, outer: #10, inners: #0, #11 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0141  */
    @Override // defpackage.hnq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void o(List list) {
        int i;
        hnb hnbVar;
        hlv hlvVar;
        ArrayList arrayList;
        final hqz hqzVarC;
        int i2;
        hqz hqzVarC2;
        hqz hqzVar;
        hqz hqzVar2;
        int[] iArr;
        cuh cuhVar;
        boolean z;
        boolean z2;
        List list2 = list;
        int size = list2.size();
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i4 < size) {
                if (!fdbq.f(((how) ((fcti) list2.get(i4)).a).c, this)) {
                    hmz.j("Check failed");
                    break;
                }
                i4++;
            }
        }
        try {
            final hmw hmwVar = this.k;
            try {
                hsn hsnVar = hmwVar.x;
                hsm hsmVar = hmwVar.e;
                hsm hsmVar2 = hsnVar.a;
                try {
                    hsnVar.a = hsmVar;
                    hsnVar.a.a.c(htn.a);
                    int size2 = list2.size();
                    int i5 = 0;
                    while (i5 < size2) {
                        fcti fctiVar = (fcti) list2.get(i5);
                        final how howVar = (how) fctiVar.a;
                        how howVar2 = (how) fctiVar.b;
                        hlv hlvVar2 = howVar.e;
                        hra hraVar = howVar.d;
                        int iA = hraVar.a(hlvVar2);
                        hxg hxgVar = new hxg((char[]) null);
                        hsnVar.g();
                        huf hufVar = hsnVar.a.a;
                        hufVar.c(hsv.a);
                        hue.b(hufVar, i3, hxgVar, 1, hlvVar2);
                        if (howVar2 == null) {
                            if (fdbq.f(hraVar, hmwVar.t)) {
                                hmwVar.X();
                            }
                            hqzVarC = hraVar.c();
                            try {
                                hqzVarC.t(iA);
                                hsnVar.e = iA;
                                final hsm hsmVar3 = new hsm();
                                hmwVar.ao(null, null, null, fcvo.a, new fdae() { // from class: hmp
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        hmw hmwVar2 = hmwVar;
                                        hsn hsnVar2 = hmwVar2.x;
                                        hsm hsmVar4 = hsmVar3;
                                        hqz hqzVar3 = hqzVarC;
                                        how howVar3 = howVar;
                                        hsm hsmVar5 = hsnVar2.a;
                                        try {
                                            hsnVar2.a = hsmVar4;
                                            hqz hqzVar4 = hmwVar2.s;
                                            int[] iArr2 = hmwVar2.g;
                                            cuh cuhVar2 = hmwVar2.k;
                                            hmwVar2.g = null;
                                            hmwVar2.k = null;
                                            try {
                                                hmwVar2.s = hqzVar3;
                                                boolean z3 = hsnVar2.d;
                                                try {
                                                    hsnVar2.d = false;
                                                    hmwVar2.an(howVar3.a, howVar3.h, howVar3.b);
                                                    hsnVar2.a = hsmVar5;
                                                    return fctx.a;
                                                } finally {
                                                    hsnVar2.d = z3;
                                                }
                                            } finally {
                                                hmwVar2.s = hqzVar4;
                                                hmwVar2.g = iArr2;
                                                hmwVar2.k = cuhVar2;
                                            }
                                        } catch (Throwable th) {
                                            hsnVar2.a = hsmVar5;
                                            throw th;
                                        }
                                    }
                                });
                                hsnVar.c(hsmVar3, hxgVar);
                                hqzVarC.r();
                                i = size2;
                                i2 = i5;
                            } finally {
                            }
                        } else {
                            hnb hnbVar2 = hmwVar.b;
                            hov hovVarC = hnbVar2.c(howVar2);
                            hra hraVar2 = hovVarC != null ? hovVarC.a : howVar2.d;
                            try {
                                try {
                                    try {
                                        try {
                                            try {
                                                try {
                                                    try {
                                                        try {
                                                            try {
                                                                try {
                                                                    if (hovVarC != null) {
                                                                        hra hraVar3 = hovVarC.a;
                                                                        if (hraVar3.f) {
                                                                            hmz.j("use active SlotWriter to create an anchor location instead");
                                                                        }
                                                                        if (hraVar3.b <= 0) {
                                                                            hpq.a("Parameter index is out of range");
                                                                        }
                                                                        ArrayList arrayList2 = hraVar3.h;
                                                                        i = size2;
                                                                        int iD = hrc.d(arrayList2, 0, hraVar3.b);
                                                                        if (iD < 0) {
                                                                            hnbVar = hnbVar2;
                                                                            hlvVar = new hlv(0);
                                                                            arrayList2.add(-(iD + 1), hlvVar);
                                                                        } else {
                                                                            hnbVar = hnbVar2;
                                                                            hlvVar = (hlv) arrayList2.get(iD);
                                                                        }
                                                                        if (hlvVar == null) {
                                                                        }
                                                                        arrayList = new ArrayList();
                                                                        hqzVarC = hraVar2.c();
                                                                        hmz.i(hqzVarC, arrayList, hraVar2.a(hlvVar));
                                                                        hqzVarC.r();
                                                                        if (arrayList.isEmpty()) {
                                                                            hsm hsmVar4 = hsnVar.a;
                                                                            if (arrayList.isEmpty()) {
                                                                                i2 = i5;
                                                                            } else {
                                                                                huf hufVar2 = hsmVar4.a;
                                                                                hufVar2.c(hss.a);
                                                                                i2 = i5;
                                                                                hue.b(hufVar2, 1, arrayList, 0, hxgVar);
                                                                            }
                                                                            hra hraVar4 = hmwVar.c;
                                                                            if (fdbq.f(hraVar, hraVar4)) {
                                                                                int iA2 = hraVar4.a(hlvVar2);
                                                                                hmwVar.ah(iA2, hmwVar.O(iA2) + arrayList.size());
                                                                            }
                                                                        } else {
                                                                            i2 = i5;
                                                                        }
                                                                        huf hufVar3 = hsnVar.a.a;
                                                                        hufVar3.c(hst.a);
                                                                        int i6 = hufVar3.f - hufVar3.a[hufVar3.b - 1].c;
                                                                        Object[] objArr = hufVar3.e;
                                                                        objArr[i6] = hovVarC;
                                                                        objArr[i6 + 1] = hnbVar;
                                                                        objArr[i6 + 3] = howVar;
                                                                        objArr[i6 + 2] = howVar2;
                                                                        hqzVarC2 = hraVar2.c();
                                                                        hqzVar2 = hmwVar.s;
                                                                        iArr = hmwVar.g;
                                                                        cuhVar = hmwVar.k;
                                                                        hmwVar.g = null;
                                                                        hmwVar.k = null;
                                                                        hmwVar.s = hqzVarC2;
                                                                        int iA3 = hraVar2.a(hlvVar);
                                                                        hqzVarC2.t(iA3);
                                                                        hsnVar.e = iA3;
                                                                        hsm hsmVar5 = new hsm();
                                                                        hsmVar2 = hsnVar.a;
                                                                        hsnVar.a = hsmVar5;
                                                                        z = hsnVar.d;
                                                                        hsnVar.d = false;
                                                                        hnq hnqVar = howVar2.c;
                                                                        hnq hnqVar2 = howVar.c;
                                                                        Integer numValueOf = Integer.valueOf(hqzVarC2.f);
                                                                        hqzVar = hqzVarC2;
                                                                        z2 = z;
                                                                        hmwVar.ao(hnqVar, hnqVar2, numValueOf, howVar2.f, new fdae() { // from class: hmq
                                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                                            @Override // defpackage.fdae
                                                                            public final Object invoke() {
                                                                                hmw hmwVar2 = hmwVar;
                                                                                how howVar3 = howVar;
                                                                                hmwVar2.an(howVar3.a, howVar3.h, howVar3.b);
                                                                                return fctx.a;
                                                                            }
                                                                        });
                                                                        hsnVar.d = z2;
                                                                        hsnVar.a = hsmVar2;
                                                                        hsnVar.c(hsmVar5, hxgVar);
                                                                        hmwVar.s = hqzVar2;
                                                                        hmwVar.g = iArr;
                                                                        hmwVar.k = cuhVar;
                                                                        hqzVar.r();
                                                                    } else {
                                                                        i = size2;
                                                                        hnbVar = hnbVar2;
                                                                    }
                                                                    hmwVar.s = hqzVar2;
                                                                    hmwVar.g = iArr;
                                                                    hmwVar.k = cuhVar;
                                                                    hqzVar.r();
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    hqzVar.r();
                                                                    throw th;
                                                                }
                                                                hsnVar.a = hsmVar2;
                                                                hsnVar.c(hsmVar5, hxgVar);
                                                            } catch (Throwable th2) {
                                                                th = th2;
                                                                hmwVar.s = hqzVar2;
                                                                hmwVar.g = iArr;
                                                                hmwVar.k = cuhVar;
                                                                throw th;
                                                            }
                                                            hsnVar.d = z2;
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            throw th;
                                                        }
                                                        hmwVar.ao(hnqVar, hnqVar2, numValueOf, howVar2.f, new fdae() { // from class: hmq
                                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                            @Override // defpackage.fdae
                                                            public final Object invoke() {
                                                                hmw hmwVar2 = hmwVar;
                                                                how howVar3 = howVar;
                                                                hmwVar2.an(howVar3.a, howVar3.h, howVar3.b);
                                                                return fctx.a;
                                                            }
                                                        });
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        hsnVar.d = z2;
                                                        throw th;
                                                    }
                                                    Integer numValueOf2 = Integer.valueOf(hqzVarC2.f);
                                                    hqzVar = hqzVarC2;
                                                    z2 = z;
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    hqzVar = hqzVarC2;
                                                    z2 = z;
                                                }
                                                hsnVar.d = false;
                                                hnq hnqVar3 = howVar2.c;
                                                hnq hnqVar22 = howVar.c;
                                            } catch (Throwable th6) {
                                                th = th6;
                                                hqzVar = hqzVarC2;
                                                z2 = z;
                                            }
                                            hsnVar.a = hsmVar5;
                                            z = hsnVar.d;
                                        } catch (Throwable th7) {
                                            th = th7;
                                            hqzVar = hqzVarC2;
                                        }
                                        hmwVar.s = hqzVarC2;
                                        int iA32 = hraVar2.a(hlvVar);
                                        hqzVarC2.t(iA32);
                                        hsnVar.e = iA32;
                                        hsm hsmVar52 = new hsm();
                                        hsmVar2 = hsnVar.a;
                                    } catch (Throwable th8) {
                                        th = th8;
                                        hqzVar = hqzVarC2;
                                    }
                                    hqzVar2 = hmwVar.s;
                                    iArr = hmwVar.g;
                                    cuhVar = hmwVar.k;
                                    hmwVar.g = null;
                                    hmwVar.k = null;
                                } catch (Throwable th9) {
                                    th = th9;
                                    hqzVar = hqzVarC2;
                                }
                                hmz.i(hqzVarC, arrayList, hraVar2.a(hlvVar));
                                hqzVarC.r();
                                if (arrayList.isEmpty()) {
                                }
                                huf hufVar32 = hsnVar.a.a;
                                hufVar32.c(hst.a);
                                int i62 = hufVar32.f - hufVar32.a[hufVar32.b - 1].c;
                                Object[] objArr2 = hufVar32.e;
                                objArr2[i62] = hovVarC;
                                objArr2[i62 + 1] = hnbVar;
                                objArr2[i62 + 3] = howVar;
                                objArr2[i62 + 2] = howVar2;
                                hqzVarC2 = hraVar2.c();
                            } finally {
                            }
                            hlvVar = howVar2.e;
                            arrayList = new ArrayList();
                            hqzVarC = hraVar2.c();
                        }
                        hsnVar.m();
                        i5 = i2 + 1;
                        list2 = list;
                        size2 = i;
                        i3 = 0;
                    }
                    hsn hsnVar2 = hmwVar.x;
                    hsnVar2.a.a.c(hsz.a);
                    hsnVar2.e = 0;
                    hmwVar.W();
                } finally {
                    hsnVar.a = hsmVar2;
                }
            } catch (Throwable th10) {
                hmwVar.V();
                throw th10;
            }
        } catch (Throwable th11) {
            try {
                Set set = this.c;
                if (!set.isEmpty()) {
                    hxl hxlVar = this.j;
                    try {
                        hxlVar.g(set, this.k.Q());
                        hxlVar.d();
                        hxlVar.c();
                    } catch (Throwable th12) {
                        hxlVar.c();
                        throw th12;
                    }
                }
                throw th11;
            } catch (Throwable th13) {
                g();
                throw th13;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnq
    public final void p() {
        synchronized (this.b) {
            for (Object obj : this.d.c) {
                hpx hpxVar = obj instanceof hpx ? (hpx) obj : null;
                if (hpxVar != null) {
                    hpxVar.a();
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnq
    public final void q(fdae fdaeVar) {
        hmw hmwVar = this.k;
        if (hmwVar.r) {
            hmz.j("Preparing a composition while composing is not supported");
        }
        hmwVar.r = true;
        try {
            fdaeVar.invoke();
        } finally {
            hmwVar.r = false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.util.Set[]] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object[]] */
    @Override // defpackage.hnq
    public final void r(Set set) {
        Set setH;
        while (true) {
            AtomicReference atomicReference = this.a;
            Object obj = atomicReference.get();
            if (obj == null || fdbq.f(obj, hnf.a)) {
                setH = set;
            } else if (obj instanceof Set) {
                setH = new Set[]{obj, set};
            } else {
                if (!(obj instanceof Object[])) {
                    AtomicReference atomicReference2 = this.a;
                    Objects.toString(atomicReference2);
                    throw new IllegalStateException("corrupt pendingModifications: ".concat(atomicReference2.toString()));
                }
                setH = fcur.h((Set[]) obj, set);
            }
            while (!atomicReference.compareAndSet(obj, setH)) {
                if (atomicReference.get() != obj) {
                    break;
                }
            }
            if (obj == null) {
                synchronized (this.b) {
                    A();
                }
                return;
            }
            return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    @Override // defpackage.hnq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(Object obj) {
        int i;
        synchronized (this.b) {
            B(obj);
            Object objF = this.f.f(obj);
            if (objF != null) {
                if (objF instanceof cva) {
                    cva cvaVar = (cva) objF;
                    Object[] objArr = cvaVar.b;
                    long[] jArr = cvaVar.a;
                    int length = jArr.length - 2;
                    if (length >= 0) {
                        int i2 = 0;
                        while (true) {
                            long j = jArr[i2];
                            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i3 = i2 - length;
                                int i4 = 0;
                                while (true) {
                                    i = 8 - ((~i3) >>> 31);
                                    if (i4 >= i) {
                                        break;
                                    }
                                    if ((255 & j) < 128) {
                                        B((hnu) objArr[(i2 << 3) + i4]);
                                    }
                                    j >>= 8;
                                    i4++;
                                }
                                if (i != 8) {
                                    break;
                                } else if (i2 == length) {
                                    break;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                } else {
                    B((hnu) objF);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnq
    public final boolean t() {
        return this.k.r;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0053, code lost:
    
        return true;
     */
    @Override // defpackage.hnq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u(Set set) {
        if (set instanceof hup) {
            cvr cvrVar = ((hup) set).a;
            Object[] objArr = cvrVar.b;
            long[] jArr = cvrVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i = 0;
                loop0: while (true) {
                    long j = jArr[i];
                    if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i == length) {
                            break;
                        }
                        i++;
                    } else {
                        int i2 = i - length;
                        int i3 = 0;
                        while (true) {
                            int i4 = 8 - ((~i2) >>> 31);
                            if (i3 >= i4) {
                                if (i4 != 8) {
                                    break;
                                }
                            } else {
                                if ((255 & j) < 128) {
                                    Object obj = objArr[(i << 3) + i3];
                                    if (this.e.h(obj) || this.f.h(obj)) {
                                        break loop0;
                                    }
                                }
                                j >>= 8;
                                i3++;
                            }
                        }
                    }
                }
            }
        } else {
            for (Object obj2 : set) {
                if (this.e.h(obj2) || this.f.h(obj2)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 3, expect 1 */
    @Override // defpackage.hnq
    public final boolean v() {
        boolean zE;
        synchronized (this.b) {
            n();
            try {
                cuz cuzVarF = f();
                try {
                    w();
                    hmw hmwVar = this.k;
                    if (!hmwVar.d.d()) {
                        hmz.j("Expected applyChanges() to have been called");
                    }
                    if (cuzVarF.e > 0 || !hmwVar.j.isEmpty()) {
                        try {
                            hmwVar.Z(cuzVarF, null);
                            hmwVar.C = null;
                            zE = hmwVar.d.e();
                        } finally {
                            hmwVar.C = null;
                        }
                    } else {
                        zE = false;
                    }
                    if (!zE) {
                        A();
                    }
                } catch (Throwable th) {
                    this.g = cuzVarF;
                    throw th;
                }
            } catch (Throwable th2) {
                try {
                    Set set = this.c;
                    if (!set.isEmpty()) {
                        hxl hxlVar = this.j;
                        try {
                            hxlVar.g(set, this.k.Q());
                            hxlVar.d();
                            hxlVar.c();
                        } catch (Throwable th3) {
                            hxlVar.c();
                            throw th3;
                        }
                    }
                    throw th2;
                } catch (Throwable th4) {
                    g();
                    throw th4;
                }
            }
        }
        return zE;
    }
}
