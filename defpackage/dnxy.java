package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnxy extends fcyz implements fdat {
    int a;
    final /* synthetic */ dnyn b;
    final /* synthetic */ dnvg c;
    final /* synthetic */ dnhn d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnxy(dnyn dnynVar, dnvg dnvgVar, dnhn dnhnVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dnynVar;
        this.c = dnvgVar;
        this.d = dnhnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dnxy) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
    
        if (defpackage.dneq.e(r1, r2, r3, null, r7, 12) == r0) goto L18;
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
            if (i == 1) {
            }
            return fctx.a;
        }
        dnhq dnhqVar = ((dnhl) this.b.bG().invoke()).b;
        dnvg dnvgVar = this.c;
        dnhn dnhnVar = this.d;
        this.a = 1;
        obj = dnhqVar.b(dnvgVar, dnhnVar, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        if (((Boolean) obj).booleanValue()) {
            dneq dneqVar = this.b.am;
            if (dneqVar == null) {
                fdbq.c("usageProcessor");
                dneqVar = null;
            }
            dneq dneqVar2 = dneqVar;
            dnwt dnwtVar = new dnwt(this.c.a);
            dnce dnceVar = dpil.aK;
            this.a = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dnxy(this.b, this.c, this.d, fcxyVar);
    }
}
