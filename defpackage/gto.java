package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class gto extends fcyz implements fdau {
    final /* synthetic */ gtx a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gto(gtx gtxVar, fcxy fcxyVar) {
        super(3, fcxyVar);
        this.a = gtxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdau
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3) {
        ((Number) obj2).floatValue();
        return new gto(this.a, (fcxy) obj3).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        this.a.f.invoke();
        return fctx.a;
    }
}
