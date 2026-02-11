package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class isk {
    public final iri a;
    private final jcr b;
    private final isg c = new isg();
    private final jbu d = new jbu();
    private boolean e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public isk(jcr jcrVar) {
        this.b = jcrVar;
        this.a = new iri(jcrVar.w());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(ish ishVar, itb itbVar, boolean z) {
        boolean z2;
        int i;
        int i2;
        int i3;
        boolean z3;
        int i4;
        int i5;
        long[] jArr;
        Object[] objArr;
        long[] jArr2;
        int i6;
        char c;
        Object[] objArr2;
        long[] jArr3;
        long j;
        boolean z4;
        Object obj;
        isg isgVar;
        long j2;
        long jI;
        boolean z5;
        List list;
        int i7;
        if (this.e) {
            return 0;
        }
        try {
            this.e = true;
            isg isgVar2 = this.c;
            List list2 = ishVar.a;
            ctz ctzVar = new ctz(list2.size());
            int size = list2.size();
            int i8 = 0;
            while (i8 < size) {
                isj isjVar = (isj) list2.get(i8);
                ctz ctzVar2 = isgVar2.a;
                long j3 = isjVar.a;
                isf isfVar = (isf) ctzVar2.d(j3);
                if (isfVar == null) {
                    isgVar = isgVar2;
                    j2 = isjVar.b;
                    jI = isjVar.d;
                    z5 = false;
                } else {
                    isgVar = isgVar2;
                    j2 = isfVar.a;
                    jI = itbVar.i(isfVar.b);
                    z5 = true;
                }
                long j4 = jI;
                long j5 = j2;
                long j6 = isjVar.b;
                long j7 = isjVar.d;
                boolean z6 = isjVar.e;
                ctzVar.h(j3, new ise(j3, j6, j7, z6, isjVar.f, j5, j4, z5, isjVar.g, isjVar.i, isjVar.j, isjVar.k));
                if (z6) {
                    list = list2;
                    i7 = size;
                    ctzVar2.h(j3, new isf(j6, isjVar.c));
                } else {
                    list = list2;
                    i7 = size;
                    ctzVar2.i(j3);
                }
                i8++;
                list2 = list;
                size = i7;
                isgVar2 = isgVar;
            }
            irn irnVar = new irn(ctzVar, ishVar);
            ctz ctzVar3 = irnVar.a;
            int iB = ctzVar3.b();
            for (int i9 = 0; i9 < iB; i9++) {
                ise iseVar = (ise) ctzVar3.e(i9);
                if (!iseVar.d && !iseVar.h) {
                }
                z2 = false;
                break;
            }
            z2 = true;
            int iB2 = ctzVar3.b();
            int i10 = 0;
            while (i10 < iB2) {
                ise iseVar2 = (ise) ctzVar3.e(i10);
                if (z2 || irt.d(iseVar2)) {
                    jcr jcrVar = this.b;
                    long j8 = iseVar2.c;
                    jbu jbuVar = this.d;
                    jcrVar.M(j8, jbuVar, iseVar2.i, true);
                    if (jbuVar.isEmpty()) {
                        z3 = z2;
                        i4 = iB2;
                        i5 = i10;
                    } else {
                        iri iriVar = this.a;
                        long j9 = iseVar2.a;
                        boolean zD = irt.d(iseVar2);
                        irr irrVar = iriVar.g;
                        cun cunVar = iriVar.h;
                        cunVar.e();
                        int iA = jbuVar.a();
                        z3 = z2;
                        irr irrVar2 = irrVar;
                        int i11 = 0;
                        boolean z7 = true;
                        while (i11 < iA) {
                            int i12 = iB2;
                            icr icrVar = jbuVar.get(i11);
                            int i13 = i10;
                            if (icrVar.C) {
                                icrVar.B = new irh(iriVar, icrVar);
                                if (z7) {
                                    hum humVar = irrVar2.d;
                                    z4 = zD;
                                    Object[] objArr3 = humVar.a;
                                    int i14 = humVar.b;
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 >= i14) {
                                            obj = null;
                                            break;
                                        }
                                        obj = objArr3[i15];
                                        int i16 = i14;
                                        if (fdbq.f(((irq) obj).a, icrVar)) {
                                            break;
                                        }
                                        i15++;
                                        i14 = i16;
                                    }
                                    irq irqVar = (irq) obj;
                                    if (irqVar != null) {
                                        irqVar.c = true;
                                        irqVar.b.b(j9);
                                        Object objA = cunVar.a(j9);
                                        if (objA == null) {
                                            objA = new cuu((byte[]) null);
                                            cunVar.f(j9, objA);
                                        }
                                        ((cuu) objA).h(irqVar);
                                        irrVar2 = irqVar;
                                        z7 = true;
                                    }
                                } else {
                                    z4 = zD;
                                }
                                irq irqVar2 = new irq(icrVar);
                                irqVar2.b.b(j9);
                                Object objA2 = cunVar.a(j9);
                                if (objA2 == null) {
                                    objA2 = new cuu((byte[]) null);
                                    cunVar.f(j9, objA2);
                                }
                                ((cuu) objA2).h(irqVar2);
                                irrVar2.d.n(irqVar2);
                                irrVar2 = irqVar2;
                                z7 = false;
                            } else {
                                z4 = zD;
                            }
                            i11++;
                            iB2 = i12;
                            i10 = i13;
                            zD = z4;
                        }
                        i4 = iB2;
                        i5 = i10;
                        if (zD) {
                            long[] jArr4 = cunVar.b;
                            Object[] objArr4 = cunVar.c;
                            long[] jArr5 = cunVar.a;
                            int length = jArr5.length - 2;
                            if (length >= 0) {
                                int i17 = 0;
                                while (true) {
                                    long j10 = jArr5[i17];
                                    if ((((~j10) << 7) & j10 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i18 = i17 - length;
                                        int i19 = 0;
                                        while (true) {
                                            jArr = jArr4;
                                            i6 = 8 - ((~i18) >>> 31);
                                            if (i19 >= i6) {
                                                break;
                                            }
                                            if ((j10 & 255) < 128) {
                                                int i20 = (i17 << 3) + i19;
                                                c = '\b';
                                                objArr2 = objArr4;
                                                long j11 = jArr[i20];
                                                cuu cuuVar = (cuu) objArr2[i20];
                                                jArr3 = jArr5;
                                                hum humVar2 = irrVar.d;
                                                j = j10;
                                                Object[] objArr5 = humVar2.a;
                                                int i21 = 0;
                                                for (int i22 = humVar2.b; i21 < i22; i22 = i22) {
                                                    ((irq) objArr5[i21]).b(j11, cuuVar);
                                                    i21++;
                                                }
                                            } else {
                                                c = '\b';
                                                objArr2 = objArr4;
                                                jArr3 = jArr5;
                                                j = j10;
                                            }
                                            j10 = j >> c;
                                            i19++;
                                            jArr4 = jArr;
                                            objArr4 = objArr2;
                                            jArr5 = jArr3;
                                        }
                                        objArr = objArr4;
                                        jArr2 = jArr5;
                                        if (i6 != 8) {
                                            break;
                                        }
                                    } else {
                                        jArr = jArr4;
                                        objArr = objArr4;
                                        jArr2 = jArr5;
                                    }
                                    if (i17 == length) {
                                        break;
                                    }
                                    i17++;
                                    jArr4 = jArr;
                                    objArr4 = objArr;
                                    jArr5 = jArr2;
                                }
                            }
                        }
                        jbuVar.clear();
                    }
                }
                i10 = i5 + 1;
                z2 = z3;
                iB2 = i4;
            }
            iri iriVar2 = this.a;
            irr irrVar3 = iriVar2.g;
            if (irrVar3.c(ctzVar3, iriVar2.a, irnVar, z)) {
                i = 1;
                iriVar2.b = true;
                hum humVar3 = irrVar3.d;
                Object[] objArr6 = humVar3.a;
                int i23 = humVar3.b;
                boolean z8 = false;
                for (int i24 = 0; i24 < i23; i24++) {
                    z8 = ((irq) objArr6[i24]).e(irnVar, z) || z8;
                }
                Object[] objArr7 = humVar3.a;
                int i25 = humVar3.b;
                boolean z9 = false;
                for (int i26 = 0; i26 < i25; i26++) {
                    z9 = ((irq) objArr7[i26]).d(irnVar) || z9;
                }
                irrVar3.f();
                i2 = (z9 || z8) ? 1 : 0;
                iriVar2.b = false;
                if (iriVar2.e) {
                    iriVar2.e = false;
                    cuu cuuVar2 = iriVar2.f;
                    int i27 = cuuVar2.c;
                    for (int i28 = 0; i28 < i27; i28++) {
                        iriVar2.c((icr) cuuVar2.l(i28));
                    }
                    cuuVar2.c();
                }
                if (iriVar2.c) {
                    iriVar2.c = false;
                    iriVar2.b();
                }
                if (iriVar2.d) {
                    iriVar2.d = false;
                    iriVar2.a();
                }
            } else {
                i2 = 0;
                i = 1;
            }
            if (irnVar.c) {
                i3 = 0;
            } else {
                int iB3 = ctzVar3.b();
                for (int i29 = 0; i29 < iB3; i29++) {
                    ise iseVar3 = (ise) ctzVar3.e(i29);
                    if (irt.i(iseVar3) && iseVar3.c()) {
                        i3 = i;
                        break;
                    }
                }
                i3 = 0;
            }
            return i2 | (i3 + i3);
        } finally {
            this.e = false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        if (this.e) {
            return;
        }
        this.c.a.g();
        this.a.b();
    }
}
