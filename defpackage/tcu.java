package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tcu implements fdpl {
    final /* synthetic */ fdpl[] a;
    final /* synthetic */ tcx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tcu(fdpl[] fdplVarArr, tcx tcxVar) {
        this.a = fdplVarArr;
        this.b = tcxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpl
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) {
        fdpl[] fdplVarArr = this.a;
        Object objA = fdwo.a(fdpmVar, fdplVarArr, new tcs(fdplVarArr), new tct(null, this.b), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }
}
