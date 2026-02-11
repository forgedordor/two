package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cogc extends fcyz implements fdap {
    int a;
    final /* synthetic */ cogh b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cogc(cogh coghVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = coghVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            cogh coghVar = this.b;
            this.a = 1;
            if (coghVar.m(this) == fcylVar) {
                return fcylVar;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new cogc(this.b, (fcxy) obj).b(fctx.a);
    }
}
