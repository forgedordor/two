package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zdr implements fdpl {
    final /* synthetic */ fdpl[] a;
    final /* synthetic */ dkur b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zdr(fdpl[] fdplVarArr, dkur dkurVar) {
        this.a = fdplVarArr;
        this.b = dkurVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpl
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) {
        fdpl[] fdplVarArr = this.a;
        Object objA = fdwo.a(fdpmVar, fdplVarArr, new zdp(fdplVarArr), new zdq(null, this.b), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }
}
