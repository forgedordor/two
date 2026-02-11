package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chkc extends fcyz implements fdat {
    int a;
    final /* synthetic */ chkj b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public chkc(fcxy fcxyVar, chkj chkjVar) {
        super(2, fcxyVar);
        this.b = chkjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((chkc) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            return obj;
        }
        chkj chkjVar = this.b;
        this.a = 1;
        Object objF = chkjVar.f(this);
        return objF == fcylVar ? fcylVar : objF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        chkc chkcVar = new chkc(fcxyVar, this.b);
        chkcVar.c = obj;
        return chkcVar;
    }
}
