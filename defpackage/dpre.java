package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dpre extends fcyz implements fdat {
    int a;
    final /* synthetic */ dprl b;
    final /* synthetic */ ihs c;
    final /* synthetic */ hsf d;
    final /* synthetic */ hox e;
    final /* synthetic */ hox f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dpre(dprl dprlVar, ihs ihsVar, hsf hsfVar, hox hoxVar, hox hoxVar2, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dprlVar;
        this.c = ihsVar;
        this.d = hsfVar;
        this.e = hoxVar;
        this.f = hoxVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dpre) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0035, code lost:
    
        if (r12 == r0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x006f, code lost:
    
        if (r12.a(r2, r3, 2.0f, r11) == r0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0071, code lost:
    
        return r0;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            if (dprg.b(this.d) > 1.0f) {
                this.e.b(true);
                dprl dprlVar = this.b;
                this.a = 1;
                Object objA = dprlVar.a(Float.intBitsToFloat(0), Float.intBitsToFloat(0), 1.0f, this);
                if (objA != fcylVar) {
                    objA = fctx.a;
                }
            } else {
                dprl dprlVar2 = this.b;
                long jD = dprg.d(this.f) >> 32;
                long j = this.c.a;
                float fIntBitsToFloat = (((int) jD) / 2.0f) - Float.intBitsToFloat((int) (j >> 32));
                float fD = (((int) (dprg.d(r1) & 4294967295L)) / 2.0f) - Float.intBitsToFloat((int) (j & 4294967295L));
                this.a = 2;
            }
        }
        dprg.f(this.b, "Finished handling double tap");
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dpre(this.b, this.c, this.d, this.e, this.f, fcxyVar);
    }
}
