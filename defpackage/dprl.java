package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dprl {
    public final boolean a;
    public final ddp b;
    public final ddp c;
    public final hsf d;
    public final hsf e;
    public final hox f;
    public final hox g;
    public final hox h;
    public final hsf i;
    private final dplv j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dprl(dplv dplvVar, boolean z) {
        this.j = dplvVar;
        this.a = z;
        ddp ddpVarA = ddq.a(1.0f);
        this.b = ddpVarA;
        ddp ddpVar = new ddp(new ihs(0L), diu.f, null, 12);
        this.c = ddpVar;
        this.d = ddpVarA.a;
        this.e = ddpVar.a;
        kjg kjgVar = new kjg(0L);
        hsi hsiVar = hsi.a;
        this.f = new hpl(kjgVar, hsiVar);
        hpl hplVar = new hpl(false, hsiVar);
        this.g = hplVar;
        this.h = new hpl(false, hsiVar);
        this.i = hplVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final long d(float f, float f2, float f3) {
        hox hoxVar = this.f;
        long j = ((kjg) hoxVar.a()).a >> 32;
        long j2 = ((kjg) hoxVar.a()).a & 4294967295L;
        dplv dplvVar = this.j;
        int iB = kil.b(dplvVar.a());
        int iA = kil.a(dplvVar.a());
        float fE = e(((int) j) * f3, iB);
        float fE2 = fddu.e(f, -fE, fE);
        float fE3 = e(((int) j2) * f3, iA);
        float fE4 = fddu.e(f2, -fE3, fE3);
        return (Float.floatToRawIntBits(fE4) & 4294967295L) | (Float.floatToRawIntBits(fE2) << 32);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final float e(float f, float f2) {
        return fddu.c((f - f2) / 2.0f, 0.0f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(float f, float f2, float f3, fcxy fcxyVar) {
        Object objA = fdjy.a(new dprj(this, d(f, f2, f3), f3, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00c0, code lost:
    
        if (r12.e(r13, r0) == r1) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(long j, float f, fcxy fcxyVar) throws Throwable {
        dprk dprkVar;
        if (fcxyVar instanceof dprk) {
            dprkVar = (dprk) fcxyVar;
            int i = dprkVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dprkVar.d = i - Integer.MIN_VALUE;
            } else {
                dprkVar = new dprk(this, fcxyVar);
            }
        }
        Object obj = dprkVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dprkVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            ddp ddpVar = this.b;
            Float f2 = new Float(fddu.e(((Number) ddpVar.d()).floatValue() * f, 1.0f, 4.0f));
            dprkVar.a = j;
            dprkVar.d = 1;
            if (ddpVar.e(f2, dprkVar) != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        j = dprkVar.a;
        fctl.b(obj);
        ddp ddpVar2 = this.c;
        ddp ddpVar3 = this.b;
        ihs ihsVar = new ihs(((Number) ddpVar3.d()).floatValue() == 1.0f ? 0L : d(Float.intBitsToFloat((int) (((ihs) ddpVar2.d()).a >> 32)) + Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (((ihs) ddpVar2.d()).a & 4294967295L)) + Float.intBitsToFloat((int) (j & 4294967295L)), ((Number) ddpVar3.d()).floatValue()));
        dprkVar.d = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c() {
        return (((Number) this.d.a()).floatValue() == 1.0f && ihs.h(((ihs) this.e.a()).a, 0L)) || ((Boolean) this.h.a()).booleanValue();
    }
}
