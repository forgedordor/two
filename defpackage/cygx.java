package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cygx extends fcyz implements fdap {
    int a;
    final /* synthetic */ cyha b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cygx(cyha cyhaVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = cyhaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            cyha cyhaVar = this.b;
            fcyh fcyhVarA = eicg.a(cyhaVar.c);
            cygw cygwVar = new cygw(null, cyhaVar);
            this.a = 1;
            if (fdin.a(fcyhVarA, cygwVar, this) == fcylVar) {
                return fcylVar;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new cygx(this.b, (fcxy) obj).b(fctx.a);
    }
}
