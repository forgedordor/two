package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class dfl extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ hox c;
    final /* synthetic */ dfm d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dfl(hox hoxVar, dfm dfmVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = hoxVar;
        this.d = dfmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dfl) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Path cross not found for [B:12:0x0050, B:8:0x002e], limit reached: 15 */
    /* JADX WARN: Path cross not found for [B:8:0x002e, B:12:0x0050], limit reached: 15 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0046 A[PHI: r1 r3
      0x0046: PHI (r1v2 java.lang.Object) = (r1v10 java.lang.Object), (r1v11 java.lang.Object) binds: [B:9:0x0044, B:6:0x0013] A[DONT_GENERATE, DONT_INLINE]
      0x0046: PHI (r3v2 fdjx) = (r3v3 fdjx), (r3v5 fdjx) binds: [B:9:0x0044, B:6:0x0013] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0050  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x004e -> B:8:0x002e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x006a -> B:8:0x002e). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        final fdjx fdjxVar;
        Object obj2;
        float f;
        Object obj3;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            fdjxVar = (fdjx) this.e;
            fdcf fdcfVar = new fdcf();
            fdcfVar.a = 1.0f;
            obj3 = fdcfVar;
        } else if (i != 1) {
            Object obj4 = this.a;
            fdjxVar = (fdjx) this.e;
            fctl.b(obj);
            obj3 = obj4;
        } else {
            Object obj5 = this.a;
            fdjxVar = (fdjx) this.e;
            fctl.b(obj);
            obj2 = obj5;
            f = ((fdcf) obj2).a;
            obj3 = obj2;
            if (f == 0.0f) {
                fdpl fdplVarA = hsb.a(new fdae() { // from class: dfj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        return Float.valueOf(dgv.a(fdjxVar.hE()));
                    }
                });
                dfk dfkVar = new dfk(null);
                this.e = fdjxVar;
                this.a = obj2;
                this.b = 2;
                obj3 = obj2;
                if (fdtc.b(fdplVarA, dfkVar, this) != fcylVar) {
                }
                return fcylVar;
            }
        }
        final dfm dfmVar = this.d;
        final fdcf fdcfVar2 = (fdcf) obj3;
        final hox hoxVar = this.c;
        fdap fdapVar = new fdap() { // from class: dfi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj6) {
                long jLongValue = ((Long) obj6).longValue();
                hsf hsfVar = (hsf) hoxVar.a();
                long jLongValue2 = hsfVar != null ? ((Number) hsfVar.a()).longValue() : jLongValue;
                fdjx fdjxVar2 = fdjxVar;
                fdcf fdcfVar3 = fdcfVar2;
                dfm dfmVar2 = dfmVar;
                if (dfmVar2.b == Long.MIN_VALUE || fdcfVar3.a != dgv.a(fdjxVar2.hE())) {
                    dfmVar2.b = jLongValue;
                    hum humVar = dfmVar2.a;
                    Object[] objArr = humVar.a;
                    int i2 = humVar.b;
                    for (int i3 = 0; i3 < i2; i3++) {
                        ((dfh) objArr[i3]).f = true;
                    }
                    fdcfVar3.a = dgv.a(fdjxVar2.hE());
                }
                float f2 = fdcfVar3.a;
                if (f2 == 0.0f) {
                    hum humVar2 = dfmVar2.a;
                    Object[] objArr2 = humVar2.a;
                    int i4 = humVar2.b;
                    for (int i5 = 0; i5 < i4; i5++) {
                        dfh dfhVar = (dfh) objArr2[i5];
                        dfhVar.b(dfhVar.d.a);
                        dfhVar.f = true;
                    }
                } else {
                    float f3 = (jLongValue2 - dfmVar2.b) / f2;
                    hum humVar3 = dfmVar2.a;
                    Object[] objArr3 = humVar3.a;
                    int i6 = humVar3.b;
                    boolean z = true;
                    for (int i7 = 0; i7 < i6; i7++) {
                        dfh dfhVar2 = (dfh) objArr3[i7];
                        boolean zA = dfhVar2.e;
                        if (!zA) {
                            long j = (long) f3;
                            dfhVar2.h.b(false);
                            if (dfhVar2.f) {
                                dfhVar2.f = false;
                                dfhVar2.g = j;
                            }
                            long j2 = j - dfhVar2.g;
                            dfhVar2.b(dfhVar2.d.c(j2));
                            zA = ddv.a(dfhVar2.d, j2);
                            dfhVar2.e = zA;
                        }
                        z &= zA;
                    }
                    dfmVar2.c.b(Boolean.valueOf(!z));
                }
                return fctx.a;
            }
        };
        this.e = fdjxVar;
        this.a = obj3;
        this.b = 1;
        obj2 = obj3;
        if (dfe.a(fdapVar, this) != fcylVar) {
            f = ((fdcf) obj2).a;
            obj3 = obj2;
            if (f == 0.0f) {
            }
            final dfm dfmVar2 = this.d;
            final fdcf fdcfVar22 = (fdcf) obj3;
            final hox hoxVar2 = this.c;
            fdap fdapVar2 = new fdap() { // from class: dfi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj6) {
                    long jLongValue = ((Long) obj6).longValue();
                    hsf hsfVar = (hsf) hoxVar2.a();
                    long jLongValue2 = hsfVar != null ? ((Number) hsfVar.a()).longValue() : jLongValue;
                    fdjx fdjxVar2 = fdjxVar;
                    fdcf fdcfVar3 = fdcfVar22;
                    dfm dfmVar22 = dfmVar2;
                    if (dfmVar22.b == Long.MIN_VALUE || fdcfVar3.a != dgv.a(fdjxVar2.hE())) {
                        dfmVar22.b = jLongValue;
                        hum humVar = dfmVar22.a;
                        Object[] objArr = humVar.a;
                        int i2 = humVar.b;
                        for (int i3 = 0; i3 < i2; i3++) {
                            ((dfh) objArr[i3]).f = true;
                        }
                        fdcfVar3.a = dgv.a(fdjxVar2.hE());
                    }
                    float f2 = fdcfVar3.a;
                    if (f2 == 0.0f) {
                        hum humVar2 = dfmVar22.a;
                        Object[] objArr2 = humVar2.a;
                        int i4 = humVar2.b;
                        for (int i5 = 0; i5 < i4; i5++) {
                            dfh dfhVar = (dfh) objArr2[i5];
                            dfhVar.b(dfhVar.d.a);
                            dfhVar.f = true;
                        }
                    } else {
                        float f3 = (jLongValue2 - dfmVar22.b) / f2;
                        hum humVar3 = dfmVar22.a;
                        Object[] objArr3 = humVar3.a;
                        int i6 = humVar3.b;
                        boolean z = true;
                        for (int i7 = 0; i7 < i6; i7++) {
                            dfh dfhVar2 = (dfh) objArr3[i7];
                            boolean zA = dfhVar2.e;
                            if (!zA) {
                                long j = (long) f3;
                                dfhVar2.h.b(false);
                                if (dfhVar2.f) {
                                    dfhVar2.f = false;
                                    dfhVar2.g = j;
                                }
                                long j2 = j - dfhVar2.g;
                                dfhVar2.b(dfhVar2.d.c(j2));
                                zA = ddv.a(dfhVar2.d, j2);
                                dfhVar2.e = zA;
                            }
                            z &= zA;
                        }
                        dfmVar22.c.b(Boolean.valueOf(!z));
                    }
                    return fctx.a;
                }
            };
            this.e = fdjxVar;
            this.a = obj3;
            this.b = 1;
            obj2 = obj3;
            if (dfe.a(fdapVar2, this) != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dfl dflVar = new dfl(this.c, this.d, fcxyVar);
        dflVar.e = obj;
        return dflVar;
    }
}
