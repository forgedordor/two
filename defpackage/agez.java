package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class agez extends fcyz implements fdat {
    final /* synthetic */ agfa a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public agez(agfa agfaVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.a = agfaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((agez) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        agfa agfaVar = this.a;
        ((achu) agfaVar.b.b()).g(daiy.a(agfaVar.a));
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new agez(this.a, fcxyVar);
    }
}
