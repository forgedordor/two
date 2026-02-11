package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class grx extends fcyz implements fdat {
    int a;
    final /* synthetic */ ddp b;
    final /* synthetic */ float c;
    final /* synthetic */ boolean d;
    final /* synthetic */ ebj e;
    final /* synthetic */ hox f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public grx(ddp ddpVar, float f, boolean z, ebj ebjVar, hox hoxVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ddpVar;
        this.c = f;
        this.d = z;
        this.e = ebjVar;
        this.f = hoxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((grx) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x002c, code lost:
    
        if (r6.e(r1, r5) == r0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0040, code lost:
    
        if (defpackage.hik.a(r6, r3, r1, r2, r5) == r0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0042, code lost:
    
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
        if (i != 0) {
            this.f.b(this.e);
        } else {
            ddp ddpVar = this.b;
            float f = ((kir) ddpVar.c()).a;
            float f2 = this.c;
            if (!kir.b(f, f2)) {
                if (this.d) {
                    ebj ebjVar = (ebj) this.f.a();
                    ebj ebjVar2 = this.e;
                    this.a = 2;
                } else {
                    kir kirVar = new kir(f2);
                    this.a = 1;
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new grx(this.b, this.c, this.d, this.e, this.f, fcxyVar);
    }
}
