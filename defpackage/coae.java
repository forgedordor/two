package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class coae extends fcyz implements fdat {
    int a;
    final /* synthetic */ coaf b;
    final /* synthetic */ fdap c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public coae(fcxy fcxyVar, coaf coafVar, fdap fdapVar) {
        super(2, fcxyVar);
        this.b = coafVar;
        this.c = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((coae) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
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
        coaf coafVar = this.b;
        fdap fdapVar = this.c;
        cmfo cmfoVarA = coafVar.a();
        final coad coadVar = new coad(fdapVar);
        eiju eijuVarJ = cmfoVarA.j(new ejvr() { // from class: coax
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final /* synthetic */ Object apply(Object obj2) {
                return coadVar.invoke(obj2);
            }
        });
        this.a = 1;
        Object objC = fdxs.c(eijuVarJ, this);
        return objC == fcylVar ? fcylVar : objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        coae coaeVar = new coae(fcxyVar, this.b, this.c);
        coaeVar.d = obj;
        return coaeVar;
    }
}
