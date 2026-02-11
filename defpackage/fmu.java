package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class fmu extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    Object f;
    int g;
    final /* synthetic */ fmx h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fmu(fmx fmxVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.h = fmxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fmu) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f4 A[Catch: all -> 0x0201, TryCatch #0 {all -> 0x0201, blocks: (B:53:0x00fc, B:55:0x010a, B:57:0x0111, B:59:0x0117, B:60:0x0123, B:62:0x0130, B:64:0x0136, B:66:0x013e, B:68:0x0142, B:70:0x014a, B:72:0x0171, B:74:0x0178, B:76:0x017e, B:78:0x0184, B:80:0x0188, B:82:0x0191, B:84:0x01ae, B:86:0x01fa, B:85:0x01f4), top: B:99:0x00b1 }] */
    /* JADX WARN: Type inference failed for: r0v43, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v1, types: [jkd] */
    /* JADX WARN: Type inference failed for: r13v0, types: [fdae] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objB;
        Object obj2;
        fdae fdaeVar;
        fmx fmxVar;
        Object obj3;
        fdap fdapVar;
        fdae fdaeVar2;
        fdae fdaeVar3;
        fdae fdaeVar4;
        jkd jkdVar;
        ihu ihuVar;
        fmx fmxVar2;
        long j;
        float f;
        char c;
        float fIntBitsToFloat;
        float fIntBitsToFloat2;
        ivy ivyVarE;
        jyi jyiVar;
        ivy ivyVarE2;
        jyi jyiVar2;
        ivy ivyVarE3;
        ivy ivyVarE4;
        fcyl fcylVar = fcyl.a;
        faj fajVar = null;
        try {
            if (this.g != 0) {
                ?? r0 = this.f;
                obj2 = this.e;
                objB = this.d;
                ?? r6 = this.c;
                Object obj4 = this.b;
                ?? r8 = this.a;
                fctl.b(obj);
                fdaeVar = r0;
                fdapVar = r6;
                obj3 = obj4;
                fmxVar = r8;
            } else {
                fctl.b(obj);
                final fmx fmxVar3 = this.h;
                hzg hzgVarA = hzf.a();
                fdap fdapVarK = hzgVarA != null ? hzgVarA.k() : null;
                objB = hzf.b(hzgVarA);
                obj2 = fmxVar3.v() ? new fdae() { // from class: fmm
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        fmx fmxVar4 = fmxVar3;
                        fdjx fdjxVar = fmxVar4.h;
                        if (fdjxVar != null) {
                            fdil.d(fdjxVar, null, fdjz.d, new fmr(fmxVar4, null), 1);
                        }
                        fmxVar4.l();
                        return fctx.a;
                    }
                } : null;
                fdae fdaeVar5 = fmxVar3.w() ? new fdae() { // from class: fmn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        fmx fmxVar4 = fmxVar3;
                        fdjx fdjxVar = fmxVar4.h;
                        if (fdjxVar != null) {
                            fdil.d(fdjxVar, null, fdjz.d, new fms(fmxVar4, null), 1);
                        }
                        fmxVar4.l();
                        return fctx.a;
                    }
                } : null;
                this.a = fmxVar3;
                this.b = hzgVarA;
                this.c = fdapVarK;
                this.d = objB;
                this.e = obj2;
                this.f = fdaeVar5;
                this.g = 1;
                if (fmxVar3.g(this) == fcylVar) {
                    return fcylVar;
                }
                fdaeVar = fdaeVar5;
                fdapVar = fdapVarK;
                obj3 = hzgVarA;
                fmxVar = fmxVar3;
            }
            ?? r13 = obj2;
            try {
                if (fmxVar.x()) {
                    final fmx fmxVar4 = fmxVar;
                    fdaeVar2 = new fdae() { // from class: fmo
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            fmx fmxVar5 = fmxVar4;
                            fdjx fdjxVar = fmxVar5.h;
                            if (fdjxVar != null) {
                                fdil.d(fdjxVar, null, fdjz.d, new fmt(fmxVar5, null), 1);
                            }
                            fmxVar5.l();
                            return fctx.a;
                        }
                    };
                } else {
                    fdaeVar2 = null;
                }
                if (fmxVar.y()) {
                    final fmx fmxVar5 = fmxVar;
                    fdaeVar3 = new fdae() { // from class: fmp
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            fmxVar5.m();
                            return fctx.a;
                        }
                    };
                } else {
                    fdaeVar3 = null;
                }
                if (fmxVar.u()) {
                    final fmx fmxVar6 = fmxVar;
                    fdaeVar4 = new fdae() { // from class: fmq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            fmxVar6.h();
                            return fctx.a;
                        }
                    };
                } else {
                    fdaeVar4 = null;
                }
                jkd jkdVar2 = fmxVar.t;
                if (jkdVar2 != null) {
                    faj fajVar2 = fmxVar.d;
                    try {
                        if (fajVar2 == null) {
                            obj = obj3;
                            jkdVar = jkdVar2;
                            ihuVar = ihu.a;
                            jkdVar.b(ihuVar, r13, fdaeVar2, fdaeVar, fdaeVar3, fdaeVar4);
                        } else {
                            if (true != fajVar2.l) {
                                fajVar = fajVar2;
                            }
                            if (fajVar != null) {
                                int iA = fmxVar.b.a(jyo.e(fmxVar.f().c));
                                int iA2 = fmxVar.b.a(jyo.a(fmxVar.f().c));
                                faj fajVar3 = fmxVar.d;
                                long j2 = 0;
                                if (fajVar3 == null || (ivyVarE4 = fajVar3.e()) == null) {
                                    obj = obj3;
                                    fmxVar2 = fmxVar;
                                    j = 0;
                                } else {
                                    obj = obj3;
                                    fmxVar2 = fmxVar;
                                    j = ivyVarE4.j(fmxVar.a(true));
                                }
                                faj fajVar4 = fmxVar2.d;
                                if (fajVar4 != null && (ivyVarE3 = fajVar4.e()) != null) {
                                    j2 = ivyVarE3.j(fmxVar2.a(false));
                                }
                                faj fajVar5 = fmxVar2.d;
                                if (fajVar5 == null || (ivyVarE2 = fajVar5.e()) == null) {
                                    f = 0.0f;
                                    jkdVar = jkdVar2;
                                    c = ' ';
                                    fIntBitsToFloat = 0.0f;
                                } else {
                                    c = ' ';
                                    fda fdaVarD = fajVar.d();
                                    f = 0.0f;
                                    jkdVar = jkdVar2;
                                    fIntBitsToFloat = Float.intBitsToFloat((int) (ivyVarE2.j((Float.floatToRawIntBits((fdaVarD == null || (jyiVar2 = fdaVarD.a) == null) ? 0.0f : jyiVar2.n(iA).c) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32)) & 4294967295L));
                                }
                                faj fajVar6 = fmxVar2.d;
                                if (fajVar6 == null || (ivyVarE = fajVar6.e()) == null) {
                                    fIntBitsToFloat2 = f;
                                } else {
                                    fda fdaVarD2 = fajVar.d();
                                    fIntBitsToFloat2 = Float.intBitsToFloat((int) (ivyVarE.j((Float.floatToRawIntBits((fdaVarD2 == null || (jyiVar = fdaVarD2.a) == null) ? f : jyiVar.n(iA2).c) & 4294967295L) | (Float.floatToRawIntBits(f) << c)) & 4294967295L));
                                }
                                int i = (int) (j >> c);
                                int i2 = (int) (j2 >> c);
                                ihuVar = new ihu(Math.min(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)), Math.min(fIntBitsToFloat, fIntBitsToFloat2), Math.max(Float.intBitsToFloat(i), Float.intBitsToFloat(i2)), Math.max(Float.intBitsToFloat((int) (j & 4294967295L)), Float.intBitsToFloat((int) (j2 & 4294967295L))) + (fajVar.a.e.ed() * 25.0f));
                            }
                            jkdVar.b(ihuVar, r13, fdaeVar2, fdaeVar, fdaeVar3, fdaeVar4);
                        }
                    } catch (Throwable th) {
                        th = th;
                        Object obj5 = obj;
                        hzf.e((hzg) obj5, (hzg) objB, fdapVar);
                        throw th;
                    }
                } else {
                    obj = obj3;
                }
                hzf.e((hzg) obj, (hzg) objB, fdapVar);
                return fctx.a;
            } catch (Throwable th2) {
                th = th2;
                obj = obj3;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new fmu(this.h, fcxyVar);
    }
}
