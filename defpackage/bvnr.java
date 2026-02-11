package defpackage;

import defpackage.bvmw;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvnr extends fcyz implements fdat {
    /* synthetic */ Object a;
    final /* synthetic */ bvmw b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvnr(bvmw bvmwVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = bvmwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bvnr) c((efwo) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        return ehlh.a(this.b.j, bvmw.a.class, (efwo) this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        bvnr bvnrVar = new bvnr(this.b, fcxyVar);
        bvnrVar.a = obj;
        return bvnrVar;
    }
}
