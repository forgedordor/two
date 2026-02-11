package androidx.compose.foundation.lazy.layout;

import defpackage.cuz;
import defpackage.cva;
import defpackage.cvp;
import defpackage.cvs;
import defpackage.ens;
import defpackage.ent;
import defpackage.enu;
import defpackage.env;
import defpackage.enw;
import defpackage.enx;
import defpackage.eny;
import defpackage.enz;
import defpackage.eou;
import defpackage.eox;
import defpackage.eqr;
import defpackage.fcva;
import defpackage.fdbq;
import defpackage.fdjx;
import defpackage.icr;
import defpackage.ics;
import defpackage.iie;
import defpackage.ini;
import defpackage.jbp;
import defpackage.jbq;
import defpackage.jdy;
import defpackage.kil;
import defpackage.kjb;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class LazyLayoutItemAnimator {
    public final List a;
    public jbp b;
    public final ics c;
    private final cuz d;
    private int e;
    private final cva f;
    private final List g;
    private final List h;
    private final List i;
    private final List j;
    private eqr k;

    /* compiled from: PG */
    private static final class DisplayingDisappearingItemsElement extends jdy<ent> {
        private final LazyLayoutItemAnimator a;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public DisplayingDisappearingItemsElement(LazyLayoutItemAnimator lazyLayoutItemAnimator) {
            this.a = lazyLayoutItemAnimator;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.jdy
        public final /* bridge */ /* synthetic */ icr d() {
            return new ent(this.a);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.jdy
        public final /* bridge */ /* synthetic */ void e(icr icrVar) {
            ent entVar = (ent) icrVar;
            LazyLayoutItemAnimator lazyLayoutItemAnimator = entVar.a;
            LazyLayoutItemAnimator lazyLayoutItemAnimator2 = this.a;
            if (fdbq.f(lazyLayoutItemAnimator, lazyLayoutItemAnimator2) || !entVar.s.C) {
                return;
            }
            entVar.a.c();
            lazyLayoutItemAnimator2.b = entVar;
            entVar.a = lazyLayoutItemAnimator2;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof DisplayingDisappearingItemsElement) && fdbq.f(this.a, ((DisplayingDisappearingItemsElement) obj).a);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final int hashCode() {
            return this.a.hashCode();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public final String toString() {
            return "DisplayingDisappearingItemsElement(animator=" + this.a + ')';
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public LazyLayoutItemAnimator() {
        long[] jArr = cvp.a;
        this.d = new cuz((byte[]) null);
        int i = cvs.a;
        this.f = new cva((byte[]) null);
        this.g = new ArrayList();
        this.h = new ArrayList();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.a = new ArrayList();
        this.c = new DisplayingDisappearingItemsElement(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ void d(LazyLayoutItemAnimator lazyLayoutItemAnimator, eou eouVar, int i) {
        Object objF = lazyLayoutItemAnimator.d.f(eouVar.h());
        objF.getClass();
        j(eouVar, i, (enu) objF);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void f() {
        int i;
        cuz cuzVar = this.d;
        if (cuzVar.k()) {
            Object[] objArr = cuzVar.c;
            long[] jArr = cuzVar.a;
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
                                for (ens ensVar : ((enu) objArr[(i2 << 3) + i4]).a) {
                                    if (ensVar != null) {
                                        ensVar.d();
                                    }
                                }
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
            cuzVar.d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g(Object obj) {
        ens[] ensVarArr;
        enu enuVar = (enu) this.d.b(obj);
        if (enuVar == null || (ensVarArr = enuVar.a) == null) {
            return;
        }
        for (ens ensVar : ensVarArr) {
            if (ensVar != null) {
                ensVar.d();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean h(eou eouVar) {
        int iD = eouVar.d();
        for (int i = 0; i < iD; i++) {
            if (enz.a(eouVar.i(i)) != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final int i(eou eouVar) {
        long jG = eouVar.g(0);
        return eouVar.m() ? kjb.b(jG) : kjb.a(jG);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void j(eou eouVar, int i, enu enuVar) {
        int i2 = 0;
        long jG = eouVar.g(0);
        long jG2 = eouVar.m() ? kjb.g(jG, 0, i, 1) : kjb.g(jG, i, 0, 2);
        ens[] ensVarArr = enuVar.a;
        int length = ensVarArr.length;
        int i3 = 0;
        while (i2 < length) {
            ens ensVar = ensVarArr[i2];
            int i4 = i3 + 1;
            if (ensVar != null) {
                ensVar.b = kjb.d(jG2, kjb.c(eouVar.g(i3), jG));
            }
            i2++;
            i3 = i4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void k(eou eouVar) {
        Object objF = this.d.f(eouVar.h());
        objF.getClass();
        ens[] ensVarArr = ((enu) objF).a;
        int length = ensVarArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            ens ensVar = ensVarArr[i];
            int i3 = i2 + 1;
            if (ensVar != null) {
                ensVar.b = eouVar.g(i2);
            }
            i++;
            i2 = i3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final int l(int[] iArr, eou eouVar) {
        int iB = eouVar.b();
        int iE = eouVar.e() + iB;
        int iMax = 0;
        while (iB < iE) {
            int iC = iArr[iB] + eouVar.c();
            iArr[iB] = iC;
            iMax = Math.max(iMax, iC);
            iB++;
        }
        return iMax;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long a() {
        List list = this.a;
        int size = list.size();
        long jMax = 0;
        for (int i = 0; i < size; i++) {
            ens ensVar = (ens) list.get(i);
            ini iniVar = ensVar.d;
            if (iniVar != null) {
                jMax = (Math.max((int) (jMax & 4294967295L), kjb.b(ensVar.b) + ((int) (iniVar.n & 4294967295L))) & 4294967295L) | (Math.max((int) (jMax >> 32), kjb.a(ensVar.b) + ((int) (iniVar.n >> 32))) << 32);
            }
        }
        return jMax;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ens b(Object obj, int i) {
        ens[] ensVarArr;
        enu enuVar = (enu) this.d.f(obj);
        if (enuVar == null || (ensVarArr = enuVar.a) == null) {
            return null;
        }
        return ensVarArr[i];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        f();
        this.k = null;
        this.e = -1;
    }

    /* JADX DEBUG: Class process forced to load method for inline: enu.b(enu, eou, fdjx, iie, int, int):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0161  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(int i, int i2, int i3, List list, eqr eqrVar, eox eoxVar, boolean z, boolean z2, int i4, boolean z3, int i5, int i6, fdjx fdjxVar, iie iieVar) {
        boolean z4;
        boolean z5;
        cva cvaVar;
        int i7;
        int i8;
        int i9;
        Object[] objArr;
        long[] jArr;
        cva cvaVar2;
        Object[] objArr2;
        long[] jArr2;
        ens ensVar;
        long j;
        eou eouVar;
        ens[] ensVarArr;
        int i10;
        int i11;
        int i12;
        int i13;
        int iA;
        eqr eqrVar2;
        int i14;
        boolean z6;
        int i15;
        int i16;
        boolean z7;
        int i17;
        boolean z8;
        List list2 = list;
        int i18 = i4;
        eqr eqrVar3 = this.k;
        this.k = eqrVar;
        int size = list2.size();
        int i19 = 0;
        while (true) {
            if (i19 >= size) {
                if (this.d.j()) {
                    f();
                    return;
                }
            } else if (h((eou) list2.get(i19))) {
                break;
            } else {
                i19++;
            }
        }
        long j2 = i;
        int i20 = this.e;
        eou eouVar2 = (eou) fcva.P(list2);
        this.e = eouVar2 != null ? eouVar2.a() : 0;
        long j3 = z ? j2 & 4294967295L : j2 << 32;
        boolean z9 = z2 || !z3;
        cuz cuzVar = this.d;
        Object[] objArr3 = cuzVar.b;
        long[] jArr3 = cuzVar.a;
        int length = jArr3.length - 2;
        if (length >= 0) {
            int i21 = 0;
            while (true) {
                long j4 = jArr3[i21];
                if ((((~j4) << 7) & j4 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i22 = 8 - ((~(i21 - length)) >>> 31);
                    int i23 = 0;
                    while (i23 < i22) {
                        if ((j4 & 255) < 128) {
                            i17 = i23;
                            z8 = z9;
                            this.f.g(objArr3[(i21 << 3) + i23]);
                        } else {
                            i17 = i23;
                            z8 = z9;
                        }
                        j4 >>= 8;
                        i23 = i17 + 1;
                        z9 = z8;
                    }
                    z4 = z9;
                    if (i22 != 8) {
                        break;
                    }
                } else {
                    z4 = z9;
                }
                if (i21 == length) {
                    break;
                }
                i21++;
                z9 = z4;
            }
        } else {
            z4 = z9;
        }
        int size2 = list2.size();
        int i24 = 0;
        while (i24 < size2) {
            eou eouVar3 = (eou) list2.get(i24);
            this.f.i(eouVar3.h());
            if (h(eouVar3)) {
                enu enuVar = (enu) cuzVar.f(eouVar3.h());
                if (eqrVar3 != null) {
                    iA = eqrVar3.a(eouVar3.h());
                    eqrVar2 = eqrVar3;
                } else {
                    iA = -1;
                    eqrVar2 = null;
                }
                if (iA != -1) {
                    i14 = iA;
                } else if (eqrVar2 != null) {
                    i14 = -1;
                    z6 = true;
                    if (enuVar != null) {
                        enu enuVar2 = new enu();
                        enu.b(enuVar2, eouVar3, fdjxVar, iieVar, i5, i6);
                        cuzVar.e(eouVar3.h(), enuVar2);
                        if (eouVar3.a() == i14 || i14 == -1) {
                            long jG = eouVar3.g(0);
                            j(eouVar3, eouVar3.m() ? kjb.b(jG) : kjb.a(jG), enuVar2);
                            if (z6) {
                                for (ens ensVar2 : enuVar2.a) {
                                    if (ensVar2 != null) {
                                        ensVar2.b();
                                    }
                                }
                            }
                        } else if (i14 < i20) {
                            this.g.add(eouVar3);
                        } else {
                            this.h.add(eouVar3);
                        }
                    } else if (z4) {
                        enu.b(enuVar, eouVar3, fdjxVar, iieVar, i5, i6);
                        ens[] ensVarArr2 = enuVar.a;
                        int length2 = ensVarArr2.length;
                        i11 = size2;
                        int i25 = 0;
                        while (i25 < length2) {
                            int i26 = i25;
                            ens ensVar3 = ensVarArr2[i26];
                            if (ensVar3 != null) {
                                i16 = i20;
                                z7 = z6;
                                long j5 = ensVar3.b;
                                i15 = i24;
                                if (!kjb.f(j5, 9223372034707292159L)) {
                                    ensVar3.b = kjb.d(j5, j3);
                                }
                            } else {
                                i15 = i24;
                                i16 = i20;
                                z7 = z6;
                            }
                            i25 = i26 + 1;
                            z6 = z7;
                            i20 = i16;
                            i24 = i15;
                        }
                        i12 = i24;
                        i13 = i20;
                        if (z6) {
                            for (ens ensVar4 : enuVar.a) {
                                if (ensVar4 != null) {
                                    if (ensVar4.f()) {
                                        this.a.remove(ensVar4);
                                        jbp jbpVar = this.b;
                                        if (jbpVar != null) {
                                            jbq.a(jbpVar);
                                        }
                                    }
                                    ensVar4.b();
                                }
                            }
                        }
                        k(eouVar3);
                    }
                    i11 = size2;
                    i12 = i24;
                    i13 = i20;
                } else {
                    i14 = -1;
                }
                z6 = false;
                if (enuVar != null) {
                }
                i11 = size2;
                i12 = i24;
                i13 = i20;
            } else {
                i11 = size2;
                i12 = i24;
                i13 = i20;
                g(eouVar3.h());
            }
            i24 = i12 + 1;
            list2 = list;
            size2 = i11;
            i20 = i13;
        }
        int[] iArr = new int[i18];
        if (z4) {
            if (eqrVar3 != null) {
                List list3 = this.g;
                if (!list3.isEmpty()) {
                    if (list3.size() > 1) {
                        fcva.s(list3, new enx(eqrVar3));
                    }
                    int size3 = list3.size();
                    for (int i27 = 0; i27 < size3; i27++) {
                        eou eouVar4 = (eou) list3.get(i27);
                        d(this, eouVar4, i5 - l(iArr, eouVar4));
                        k(eouVar4);
                    }
                    Arrays.fill(iArr, 0, iArr.length, 0);
                }
                List list4 = this.h;
                if (!list4.isEmpty()) {
                    if (list4.size() > 1) {
                        fcva.s(list4, new env(eqrVar3));
                    }
                    int size4 = list4.size();
                    for (int i28 = 0; i28 < size4; i28++) {
                        eou eouVar5 = (eou) list4.get(i28);
                        d(this, eouVar5, (i6 + l(iArr, eouVar5)) - eouVar5.c());
                        k(eouVar5);
                    }
                    Arrays.fill(iArr, 0, iArr.length, 0);
                }
            } else {
                eqrVar3 = null;
            }
            z5 = true;
        } else {
            z5 = false;
        }
        cva cvaVar3 = this.f;
        Object[] objArr4 = cvaVar3.b;
        long[] jArr4 = cvaVar3.a;
        int length3 = jArr4.length - 2;
        if (length3 >= 0) {
            int i29 = 0;
            while (true) {
                long j6 = jArr4[i29];
                int i30 = length3;
                ens ensVar5 = null;
                if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i31 = 8 - ((~(i29 - i30)) >>> 31);
                    int i32 = 0;
                    while (i32 < i31) {
                        if ((j6 & 255) < 128) {
                            ensVar = ensVar5;
                            Object obj = objArr4[(i29 << 3) + i32];
                            cvaVar2 = cvaVar3;
                            enu enuVar3 = (enu) cuzVar.f(obj);
                            if (enuVar3 == null) {
                                objArr2 = objArr4;
                                jArr2 = jArr4;
                            } else {
                                objArr2 = objArr4;
                                int iA2 = eqrVar.a(obj);
                                jArr2 = jArr4;
                                int iMin = Math.min(i18, enuVar3.e);
                                enuVar3.e = iMin;
                                int iMin2 = Math.min(i18 - iMin, enuVar3.d);
                                enuVar3.d = iMin2;
                                if (iA2 == -1) {
                                    ens[] ensVarArr3 = enuVar3.a;
                                    int length4 = ensVarArr3.length;
                                    int i33 = 0;
                                    boolean z10 = false;
                                    int i34 = 0;
                                    while (i33 < length4) {
                                        ens[] ensVarArr4 = ensVarArr3;
                                        ens ensVar6 = ensVarArr4[i33];
                                        int i35 = i34 + 1;
                                        if (ensVar6 != null) {
                                            if (ensVar6.f()) {
                                                i10 = length4;
                                            } else {
                                                i10 = length4;
                                                if (((Boolean) ensVar6.a.a()).booleanValue()) {
                                                    ensVar6.d();
                                                    enuVar3.a[i34] = ensVar;
                                                    this.a.remove(ensVar6);
                                                    jbp jbpVar2 = this.b;
                                                    if (jbpVar2 != null) {
                                                        jbq.a(jbpVar2);
                                                    }
                                                } else {
                                                    if (ensVar6.d != null) {
                                                        ensVar6.f();
                                                    }
                                                    if (ensVar6.f()) {
                                                        this.a.add(ensVar6);
                                                        jbp jbpVar3 = this.b;
                                                        if (jbpVar3 != null) {
                                                            jbq.a(jbpVar3);
                                                        }
                                                    } else {
                                                        ensVar6.d();
                                                        enuVar3.a[i34] = ensVar;
                                                    }
                                                }
                                            }
                                            z10 = true;
                                        } else {
                                            i10 = length4;
                                        }
                                        i33++;
                                        ensVarArr3 = ensVarArr4;
                                        i34 = i35;
                                        length4 = i10;
                                    }
                                    if (!z10) {
                                        g(obj);
                                    }
                                } else {
                                    kil kilVar = enuVar3.b;
                                    kilVar.getClass();
                                    j = j6;
                                    eou eouVarC = eoxVar.c(iA2, iMin2, enuVar3.e, kilVar.a);
                                    eouVarC.n();
                                    ens[] ensVarArr5 = enuVar3.a;
                                    int length5 = ensVarArr5.length;
                                    int i36 = 0;
                                    while (true) {
                                        if (i36 < length5) {
                                            ens ensVar7 = ensVarArr5[i36];
                                            eouVar = eouVarC;
                                            if (ensVar7 != null) {
                                                boolean zG = ensVar7.g();
                                                ensVarArr = ensVarArr5;
                                                if (zG) {
                                                    break;
                                                }
                                            } else {
                                                ensVarArr = ensVarArr5;
                                            }
                                            i36++;
                                            ensVarArr5 = ensVarArr;
                                            eouVarC = eouVar;
                                        } else {
                                            eouVar = eouVarC;
                                            if (eqrVar3 == null || iA2 != eqrVar3.a(obj)) {
                                                break;
                                            } else {
                                                g(obj);
                                            }
                                        }
                                    }
                                    enuVar3.a(eouVar, fdjxVar, iieVar, i5, i6, enuVar3.c);
                                    eou eouVar6 = eouVar;
                                    if (iA2 < this.e) {
                                        this.i.add(eouVar6);
                                    } else {
                                        this.j.add(eouVar6);
                                    }
                                    j6 = j >> 8;
                                    i32++;
                                    i18 = i4;
                                    objArr4 = objArr2;
                                    ensVar5 = ensVar;
                                    cvaVar3 = cvaVar2;
                                    jArr4 = jArr2;
                                }
                            }
                        } else {
                            cvaVar2 = cvaVar3;
                            objArr2 = objArr4;
                            jArr2 = jArr4;
                            ensVar = ensVar5;
                        }
                        j = j6;
                        j6 = j >> 8;
                        i32++;
                        i18 = i4;
                        objArr4 = objArr2;
                        ensVar5 = ensVar;
                        cvaVar3 = cvaVar2;
                        jArr4 = jArr2;
                    }
                    cvaVar = cvaVar3;
                    objArr = objArr4;
                    jArr = jArr4;
                    if (i31 != 8) {
                        break;
                    }
                } else {
                    cvaVar = cvaVar3;
                    objArr = objArr4;
                    jArr = jArr4;
                }
                length3 = i30;
                if (i29 == length3) {
                    break;
                }
                i29++;
                i18 = i4;
                objArr4 = objArr;
                cvaVar3 = cvaVar;
                jArr4 = jArr;
            }
        } else {
            cvaVar = cvaVar3;
        }
        List list5 = this.i;
        if (list5.isEmpty()) {
            i7 = i2;
            i8 = i3;
        } else {
            if (list5.size() > 1) {
                fcva.s(list5, new eny(eqrVar));
            }
            int size5 = list5.size();
            for (int i37 = 0; i37 < size5; i37++) {
                eou eouVar7 = (eou) list5.get(i37);
                Object objF = cuzVar.f(eouVar7.h());
                objF.getClass();
                enu enuVar4 = (enu) objF;
                eouVar7.l((z2 ? i((eou) fcva.N(list)) : enuVar4.f) - l(iArr, eouVar7), enuVar4.c, i2, i3);
                if (z5) {
                    k(eouVar7);
                }
            }
            i7 = i2;
            i8 = i3;
            Arrays.fill(iArr, 0, iArr.length, 0);
        }
        List list6 = this.j;
        if (!list6.isEmpty()) {
            if (list6.size() > 1) {
                fcva.s(list6, new enw(eqrVar));
            }
            int size6 = list6.size();
            for (int i38 = 0; i38 < size6; i38++) {
                eou eouVar8 = (eou) list6.get(i38);
                Object objF2 = cuzVar.f(eouVar8.h());
                objF2.getClass();
                enu enuVar5 = (enu) objF2;
                int iL = l(iArr, eouVar8);
                if (z2) {
                    eou eouVar9 = (eou) fcva.S(list);
                    i9 = i(eouVar9) + eouVar9.c();
                } else {
                    i9 = enuVar5.g;
                }
                eouVar8.l((i9 - eouVar8.c()) + iL, enuVar5.c, i7, i8);
                if (z5) {
                    k(eouVar8);
                }
            }
        }
        Collections.reverse(list5);
        list.addAll(0, list5);
        list.addAll(list6);
        this.g.clear();
        this.h.clear();
        list5.clear();
        list6.clear();
        cvaVar.a();
    }
}
