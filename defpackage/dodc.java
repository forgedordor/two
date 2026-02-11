package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dodc extends fcyz implements fdat {
    int a;
    final /* synthetic */ dode b;
    final /* synthetic */ String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dodc(dode dodeVar, String str, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dodeVar;
        this.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dodc) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x002c, code lost:
    
        if (defpackage.fdmu.a(r2, r4) == r0) goto L12;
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
        fdlr fdlrVar = this.b.i;
        if (fdlrVar != null) {
            this.a = 1;
            if (fdlrVar.o(this) != fcylVar) {
            }
            return fcylVar;
        }
        dodb dodbVar = new dodb(this.b, this.c, null);
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dodc(this.b, this.c, fcxyVar);
    }
}
