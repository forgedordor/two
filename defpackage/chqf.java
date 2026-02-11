package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class chqf extends fcyz implements fdap {
    int a;
    final /* synthetic */ chqg b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public chqf(chqg chqgVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = chqgVar;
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
        chqg chqgVar = this.b;
        this.a = 1;
        Object objA = chqgVar.a(this);
        return objA == fcylVar ? fcylVar : objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new chqf(this.b, (fcxy) obj).b(fctx.a);
    }
}
