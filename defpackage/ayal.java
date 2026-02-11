package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ayal extends fcyz implements fdat {
    final /* synthetic */ aybe a;
    final /* synthetic */ int b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ayal(fcxy fcxyVar, aybe aybeVar, int i) {
        super(2, fcxyVar);
        this.a = aybeVar;
        this.b = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ayal) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        return this.a.j.f(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ayal ayalVar = new ayal(fcxyVar, this.a, this.b);
        ayalVar.c = obj;
        return ayalVar;
    }
}
