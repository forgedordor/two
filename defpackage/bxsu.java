package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bxsu extends fcyz implements fdat {
    /* synthetic */ Object a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bxsu(fcxy fcxyVar) {
        super(2, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bxsu) c((bxsm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        bxsj bxsjVar = (bxsj) ((bxsm) this.a).toBuilder();
        bxsjVar.getClass();
        bxsn.c(1, bxsjVar);
        bxsn.b(1, bxsjVar);
        return bxsn.a(bxsjVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        bxsu bxsuVar = new bxsu(fcxyVar);
        bxsuVar.a = obj;
        return bxsuVar;
    }
}
