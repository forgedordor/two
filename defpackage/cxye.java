package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cxye extends fcyz implements fdap {
    final /* synthetic */ cxyh a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxye(cxyh cxyhVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.a = cxyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        return new cxyd(new cyaj(this.a.b.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new cxye(this.a, (fcxy) obj).b(fctx.a);
    }
}
