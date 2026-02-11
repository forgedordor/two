package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dpqz extends fcyy implements fdat {
    Object a;
    float b;
    float c;
    long d;
    int e;
    int f;
    int g;
    final /* synthetic */ dprl h;
    final /* synthetic */ fdjx i;
    final /* synthetic */ dppy j;
    final /* synthetic */ dplv k;
    final /* synthetic */ hsf l;
    final /* synthetic */ hox m;
    private /* synthetic */ Object n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dpqz(dprl dprlVar, fdjx fdjxVar, dppy dppyVar, dplv dplvVar, hsf hsfVar, hox hoxVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.h = dprlVar;
        this.i = fdjxVar;
        this.j = dppyVar;
        this.k = dplvVar;
        this.l = hsfVar;
        this.m = hoxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dpqz) c((ire) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x0167, code lost:
    
        if (r9 != 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0169, code lost:
    
        r3 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Path cross not found for [B:29:0x00d9, B:36:0x00ec], limit reached: 84 */
    /* JADX WARN: Path cross not found for [B:33:0x00e1, B:36:0x00ec], limit reached: 84 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x016e A[EDGE_INSN: B:74:0x016e->B:57:0x016e BREAK  A[LOOP:0: B:51:0x0159->B:56:0x016b], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00af A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r13v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4, types: [int] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13, types: [int] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [int] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12, types: [int] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v8, types: [int] */
    /* JADX WARN: Type inference failed for: r9v12, types: [int] */
    /* JADX WARN: Type inference failed for: r9v4, types: [int] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x014e -> B:50:0x0150). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ire ireVar;
        float fD;
        float f;
        long jE;
        ?? r8;
        Object objR;
        boolean z;
        ire ireVar2;
        int size;
        ?? r3;
        ?? r32;
        float f2;
        Object obj2;
        boolean z2;
        boolean z3;
        float f3;
        long j;
        ?? r9;
        Object objR2;
        float f4;
        int i;
        irs irsVar;
        int size2;
        ?? r7;
        boolean z4;
        int size3;
        ?? r4;
        fcyl fcylVar = fcyl.a;
        int i2 = this.g;
        int i3 = 2;
        Object obj3 = null;
        float f5 = 1.0f;
        boolean z5 = true;
        boolean z6 = false;
        if (i2 == 0) {
            fctl.b(obj);
            ireVar = (ire) this.n;
            fD = ireVar.q().d();
            dprg.f(this.h, "Gesture started");
            this.n = ireVar;
            this.b = 1.0f;
            this.d = 0L;
            this.e = 0;
            this.c = fD;
            this.g = 1;
            if (dzm.g(ireVar, null, this, 2) == fcylVar) {
                return fcylVar;
            }
            f = 1.0f;
            jE = 0;
            r8 = 0;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    i = this.f;
                    f4 = this.c;
                    r9 = this.e;
                    j = this.d;
                    f3 = this.b;
                    ?? r13 = this.a;
                    ireVar2 = (ire) this.n;
                    fctl.b(obj);
                    f2 = 1.0f;
                    z2 = false;
                    obj2 = null;
                    objR2 = obj;
                    irsVar = r13;
                    ?? r33 = ((irs) objR2).a;
                    size2 = r33.size();
                    r7 = z2;
                    while (true) {
                        if (r7 >= size2) {
                            break;
                        }
                        if (((ise) r33.get(r7)).c()) {
                            break;
                        }
                        r7++;
                    }
                    z4 = z2;
                    if (z4) {
                        dprg.f(this.h, "Something else consumed gesture");
                    }
                    if (i == 0 && !z4) {
                        ?? r2 = irsVar.a;
                        size3 = r2.size();
                        for (r4 = z2; r4 < size3; r4++) {
                            if (((ise) r2.get(r4)).d) {
                                obj3 = obj2;
                                z6 = z2;
                                fD = f4;
                                r8 = r9;
                                jE = j;
                                f = f3;
                                ireVar = ireVar2;
                                f5 = f2;
                                i3 = 2;
                                z5 = true;
                            }
                        }
                    }
                    if (r9 != 0 && ((dpsb) this.j).d) {
                        this.k.g();
                    }
                    dprg.f(this.h, "Gesture ended");
                    return fctx.a;
                }
                fD = this.c;
                ?? r82 = this.e;
                jE = this.d;
                f = this.b;
                ireVar = (ire) this.n;
                fctl.b(obj);
                objR = obj;
                z = r82;
                ireVar2 = ireVar;
                irs irsVar2 = (irs) objR;
                ?? r12 = irsVar2.a;
                size = r12.size();
                r3 = z6;
                while (true) {
                    if (r3 >= size) {
                        r32 = z6;
                        break;
                    }
                    if (((ise) r12.get(r3)).c()) {
                        r32 = z5;
                        break;
                    }
                    r3++;
                }
                if (r32 != 0) {
                    float fC = dzt.c(irsVar2);
                    f2 = f5;
                    long jE2 = dzt.e(irsVar2);
                    boolean z7 = z;
                    if (!z) {
                        f *= fC;
                        jE = ihs.e(jE, jE2);
                        float fAbs = Math.abs(f2 - f) * dzt.b(irsVar2, z6);
                        float fA = ihs.a(jE);
                        if (fAbs <= fD) {
                            z7 = z;
                            if (fA > fD) {
                                if (f == f2) {
                                    z7 = z;
                                    if (dprg.a(this.l) != f2) {
                                    }
                                }
                            }
                        }
                        dprg.g(this.m, z5);
                        z7 = z5;
                    }
                    if (z7) {
                        dprl dprlVar = this.h;
                        dprg.f(dprlVar, "Beginning to handle gestures");
                        obj2 = null;
                        fdil.d(this.i, null, null, new dpqy(dprlVar, jE2, fC, null), 3);
                        int size4 = r12.size();
                        for (int i4 = 0; i4 < size4; i4++) {
                            ise iseVar = (ise) r12.get(i4);
                            if (irt.h(iseVar)) {
                                iseVar.b();
                            }
                        }
                    } else {
                        obj2 = null;
                    }
                    z2 = false;
                    z3 = z7;
                } else {
                    f2 = f5;
                    obj2 = obj3;
                    z2 = false;
                    dprg.g(this.m, false);
                    z3 = z;
                }
                f3 = f;
                j = jE;
                r9 = z3;
                iru iruVar = iru.c;
                this.n = ireVar2;
                this.a = irsVar2;
                this.b = f3;
                this.d = j;
                this.e = r9;
                this.c = fD;
                this.f = r32;
                this.g = 3;
                objR2 = ireVar2.r(iruVar, this);
                if (objR2 != fcylVar) {
                    return fcylVar;
                }
                f4 = fD;
                i = r32;
                irsVar = irsVar2;
                ?? r332 = ((irs) objR2).a;
                size2 = r332.size();
                r7 = z2;
                while (true) {
                    if (r7 >= size2) {
                    }
                    r7++;
                }
                z4 = z2;
                if (z4) {
                }
                if (i == 0) {
                    ?? r22 = irsVar.a;
                    size3 = r22.size();
                    while (r4 < size3) {
                    }
                }
                if (r9 != 0) {
                    this.k.g();
                }
                dprg.f(this.h, "Gesture ended");
                return fctx.a;
            }
            fD = this.c;
            int i5 = this.e;
            jE = this.d;
            f = this.b;
            ireVar = (ire) this.n;
            fctl.b(obj);
            r8 = i5;
        }
        this.n = ireVar;
        this.a = obj3;
        this.b = f;
        this.d = jE;
        this.e = r8;
        this.c = fD;
        this.g = i3;
        objR = ireVar.r(iru.b, this);
        z = r8;
        if (objR == fcylVar) {
            return fcylVar;
        }
        ireVar2 = ireVar;
        irs irsVar22 = (irs) objR;
        ?? r122 = irsVar22.a;
        size = r122.size();
        r3 = z6;
        while (true) {
            if (r3 >= size) {
            }
            r3++;
        }
        if (r32 != 0) {
        }
        f3 = f;
        j = jE;
        r9 = z3;
        iru iruVar2 = iru.c;
        this.n = ireVar2;
        this.a = irsVar22;
        this.b = f3;
        this.d = j;
        this.e = r9;
        this.c = fD;
        this.f = r32;
        this.g = 3;
        objR2 = ireVar2.r(iruVar2, this);
        if (objR2 != fcylVar) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dpqz dpqzVar = new dpqz(this.h, this.i, this.j, this.k, this.l, this.m, fcxyVar);
        dpqzVar.n = obj;
        return dpqzVar;
    }
}
