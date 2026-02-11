package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class gap extends fcyz implements fdat {
    int a;
    final /* synthetic */ ddp b;
    final /* synthetic */ float c;
    final /* synthetic */ boolean d;
    final /* synthetic */ gaq e;
    final /* synthetic */ ebj f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gap(ddp ddpVar, float f, boolean z, gaq gaqVar, ebj ebjVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ddpVar;
        this.c = f;
        this.d = z;
        this.e = gaqVar;
        this.f = ebjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((gap) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x002c, code lost:
    
        if (r7.e(r1, r6) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x006f, code lost:
    
        if (defpackage.hik.a(r7, r3, r1, r2, r6) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0071, code lost:
    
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
            ddp ddpVar = this.b;
            float f = ((kir) ddpVar.c()).a;
            float f2 = this.c;
            if (!kir.b(f, f2)) {
                if (this.d) {
                    float f3 = ((kir) ddpVar.c()).a;
                    gaq gaqVar = this.e;
                    ebj ebmVar = kir.b(f3, gaqVar.b) ? new ebm(0L) : kir.b(f3, gaqVar.d) ? new ebh() : kir.b(f3, gaqVar.c) ? new ebc() : null;
                    ebj ebjVar = this.f;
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
        return new gap(this.b, this.c, this.d, this.e, this.f, fcxyVar);
    }
}
