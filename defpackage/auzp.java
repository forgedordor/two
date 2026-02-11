package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class auzp implements fdpl {
    final /* synthetic */ fdpl[] a;
    final /* synthetic */ fdav b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public auzp(fdpl[] fdplVarArr, fdav fdavVar) {
        this.a = fdplVarArr;
        this.b = fdavVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpl
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) {
        fdpl[] fdplVarArr = this.a;
        Object objA = fdwo.a(fdpmVar, fdplVarArr, new auzn(fdplVarArr), new auzo(null, this.b), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }
}
