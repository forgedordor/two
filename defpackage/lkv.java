package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lkv extends fcyz implements fdap {
    int a;
    final /* synthetic */ fdap b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lkv(fdap fdapVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = fdapVar;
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
        fdap fdapVar = this.b;
        this.a = 1;
        Object objInvoke = fdapVar.invoke(this);
        return objInvoke == fcylVar ? fcylVar : objInvoke;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new lkv(this.b, (fcxy) obj).b(fctx.a);
    }
}
