package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dhoq extends fcyz implements fdat {
    int a;
    final /* synthetic */ dhor b;
    final /* synthetic */ String c = "";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dhoq(dhor dhorVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dhorVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dhoq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            dhor dhorVar = this.b;
            String str = this.c;
            this.a = 1;
            obj = dhorVar.a(str, this);
            if (obj == fcylVar) {
                return fcylVar;
            }
        }
        dhov dhovVar = (dhov) obj;
        dhovVar.getClass();
        return new dhou(dhovVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dhoq(this.b, fcxyVar);
    }
}
