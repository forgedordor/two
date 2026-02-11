package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvum extends fcyz implements fdat {
    final /* synthetic */ bvuo a;
    final /* synthetic */ bvvt b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvum(bvuo bvuoVar, bvvt bvvtVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.a = bvuoVar;
        this.b = bvvtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bvum) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        return ((bvvu) this.a.a.b()).a(this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bvum(this.a, this.b, fcxyVar);
    }
}
