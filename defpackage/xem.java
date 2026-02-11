package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class xem implements fdpm {
    final /* synthetic */ xfi a;
    final /* synthetic */ asgk b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xem(xfi xfiVar, asgk asgkVar) {
        this.a = xfiVar;
        this.b = asgkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpm
    public final /* bridge */ /* synthetic */ Object fO(Object obj, fcxy fcxyVar) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        fcyi fcyiVar = fcyi.a;
        fdjz fdjzVar = fdjz.a;
        fcyh fcyhVarA = eicg.a(fcyiVar);
        xfi xfiVar = this.a;
        xfiVar.s = fdin.b(xfiVar.d, fcyhVarA, fdjzVar, new xel(null, zBooleanValue, xfiVar, this.b));
        return fctx.a;
    }
}
