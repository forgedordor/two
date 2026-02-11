package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dzx {
    public static final ded a = new ded(0.0f);
    public final diw b;
    public long c = Long.MIN_VALUE;
    public ded d = a;
    public float e;
    private boolean f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzx(ddz ddzVar) {
        this.b = ddzVar.a(diu.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00b9, code lost:
    
        if (defpackage.hos.c(r14, r0) != r1) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0070 A[Catch: all -> 0x009d, PHI: r12 r13 r14
      0x0070: PHI (r12v4 float) = (r12v2 float), (r12v5 float) binds: [B:27:0x006a, B:34:0x0099] A[DONT_GENERATE, DONT_INLINE]
      0x0070: PHI (r13v6 fdap) = (r13v2 fdap), (r13v7 fdap) binds: [B:27:0x006a, B:34:0x0099] A[DONT_GENERATE, DONT_INLINE]
      0x0070: PHI (r14v16 fdae) = (r14v8 fdae), (r14v17 fdae) binds: [B:27:0x006a, B:34:0x0099] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x009d, blocks: (B:13:0x002e, B:42:0x00bb, B:18:0x0043, B:33:0x0094, B:28:0x0070, B:30:0x007d, B:38:0x009f, B:40:0x00a9), top: B:49:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d A[Catch: all -> 0x009d, TryCatch #0 {all -> 0x009d, blocks: (B:13:0x002e, B:42:0x00bb, B:18:0x0043, B:33:0x0094, B:28:0x0070, B:30:0x007d, B:38:0x009f, B:40:0x00a9), top: B:49:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x009b A[PHI: r13 r14
      0x009b: PHI (r13v3 fdap) = (r13v6 fdap), (r13v7 fdap) binds: [B:29:0x007b, B:34:0x0099] A[DONT_GENERATE, DONT_INLINE]
      0x009b: PHI (r14v11 fdae) = (r14v16 fdae), (r14v17 fdae) binds: [B:29:0x007b, B:34:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0091 -> B:33:0x0094). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdap fdapVar, fdae fdaeVar, fcxy fcxyVar) throws Throwable {
        dzw dzwVar;
        final fdap fdapVar2;
        final float f;
        fdae fdaeVar2;
        fdae fdaeVar3;
        if (fcxyVar instanceof dzw) {
            dzwVar = (dzw) fcxyVar;
            int i = dzwVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dzwVar.e = i - Integer.MIN_VALUE;
            } else {
                dzwVar = new dzw(this, fcxyVar);
            }
        }
        Object obj = dzwVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = dzwVar.e;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                if (this.f) {
                    ebs.d("animateToZero called while previous animation is running");
                }
                icv icvVar = (icv) dzwVar.u().get(icv.b);
                float fA = icvVar != null ? icvVar.a() : 1.0f;
                this.f = true;
                fdapVar2 = fdapVar;
                f = fA;
                fdaeVar2 = fdaeVar;
                if (Math.abs(this.e) < 0.01f) {
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fdaeVar3 = (fdae) dzwVar.a;
                fctl.b(obj);
                fdaeVar3.invoke();
                this.c = Long.MIN_VALUE;
                this.d = a;
                this.f = false;
                return fctx.a;
            }
            f = dzwVar.b;
            dsp dspVar = dzwVar.f;
            fdap fdapVar3 = (fdap) dzwVar.a;
            fctl.b(obj);
            fdaeVar2 = dspVar;
            fdapVar2 = fdapVar3;
            fdaeVar2.invoke();
            if (f == 0.0f) {
                if (Math.abs(this.e) < 0.01f) {
                    fdap fdapVar4 = new fdap() { // from class: dzu
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj2) {
                            long jLongValue = ((Long) obj2).longValue();
                            dzx dzxVar = this.a;
                            long j = dzxVar.c;
                            if (j == Long.MIN_VALUE) {
                                dzxVar.c = jLongValue;
                                j = jLongValue;
                            }
                            float f2 = f;
                            float f3 = dzxVar.e;
                            ded dedVar = new ded(f3);
                            long jA = f2 == 0.0f ? dzxVar.b.a(new ded(f3), dzx.a, dzxVar.d) : fdcu.d((jLongValue - j) / f2);
                            fdap fdapVar5 = fdapVar2;
                            diw diwVar = dzxVar.b;
                            ded dedVar2 = dzx.a;
                            float f4 = ((ded) diwVar.c(jA, dedVar, dedVar2, dzxVar.d)).a;
                            dzxVar.d = (ded) diwVar.d(jA, dedVar, dedVar2, dzxVar.d);
                            dzxVar.c = jLongValue;
                            float f5 = dzxVar.e - f4;
                            dzxVar.e = f4;
                            fdapVar5.invoke(Float.valueOf(f5));
                            return fctx.a;
                        }
                    };
                    dzwVar.a = fdapVar2;
                    dzwVar.f = (dsp) fdaeVar2;
                    dzwVar.b = f;
                    dzwVar.e = 1;
                    if (hos.c(fdapVar4, dzwVar) == fcylVar) {
                    }
                    fdaeVar2.invoke();
                    if (f == 0.0f) {
                    }
                }
                return fcylVar;
            }
            fdaeVar3 = fdaeVar2;
            if (Math.abs(this.e) != 0.0f) {
                fdap fdapVar5 = new fdap() { // from class: dzv
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj2) {
                        ((Long) obj2).longValue();
                        dzx dzxVar = this.a;
                        float f2 = dzxVar.e;
                        dzxVar.e = 0.0f;
                        fdapVar2.invoke(Float.valueOf(f2));
                        return fctx.a;
                    }
                };
                dzwVar.a = fdaeVar3;
                dzwVar.f = null;
                dzwVar.e = 2;
            }
            this.c = Long.MIN_VALUE;
            this.d = a;
            this.f = false;
            return fctx.a;
        } catch (Throwable th) {
            this.c = Long.MIN_VALUE;
            this.d = a;
            this.f = false;
            throw th;
        }
    }
}
