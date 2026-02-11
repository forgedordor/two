package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class dyu extends fcyy implements fdat {
    Object a;
    int b;
    final /* synthetic */ fdjx c;
    final /* synthetic */ fdau d;
    final /* synthetic */ fdap e;
    final /* synthetic */ dwr f;
    private /* synthetic */ Object g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dyu(fdjx fdjxVar, fdau fdauVar, fdap fdapVar, dwr dwrVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.c = fdjxVar;
        this.d = fdauVar;
        this.e = fdapVar;
        this.f = dwrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dyu) c((ire) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007a  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ire ireVar;
        fdlr fdlrVar;
        fdlr fdlrVar2;
        ise iseVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            ire ireVar2 = (ire) this.g;
            fdjx fdjxVar = this.c;
            fdau fdauVar = dzm.a;
            fdlr fdlrVarD = fdil.d(fdjxVar, null, fdjz.d, new dyt(this.f, null), 1);
            this.g = ireVar2;
            this.a = fdlrVarD;
            this.b = 1;
            Object objG = dzm.g(ireVar2, null, this, 3);
            if (objG != fcylVar) {
                ireVar = ireVar2;
                obj = objG;
                fdlrVar = fdlrVarD;
            }
            return fcylVar;
        }
        if (i != 1) {
            fdlrVar2 = (fdlr) this.g;
            fctl.b(obj);
            iseVar = (ise) obj;
            if (iseVar != null) {
                fdil.d(this.c, null, fdjz.d, new dzi(fdlrVar2, new dyr(this.f, null), null), 1);
            } else {
                iseVar.b();
                fdil.d(this.c, null, fdjz.d, new dzi(fdlrVar2, new dys(this.f, null), null), 1);
                this.e.invoke(new ihs(iseVar.c));
            }
            return fctx.a;
        }
        Object obj2 = this.a;
        ireVar = (ire) this.g;
        fctl.b(obj);
        fdlrVar = obj2;
        ise iseVar2 = (ise) obj;
        iseVar2.b();
        fdau fdauVar2 = this.d;
        if (fdauVar2 != dzm.a) {
            fdil.d(this.c, null, fdjz.d, new dzi(fdlrVar, new dyq(fdauVar2, this.f, iseVar2, null), null), 1);
        }
        this.g = fdlrVar;
        this.a = null;
        this.b = 2;
        obj = dzm.f(ireVar, iru.b, this);
        if (obj != fcylVar) {
            fdlrVar2 = fdlrVar;
            iseVar = (ise) obj;
            if (iseVar != null) {
            }
            return fctx.a;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dyu dyuVar = new dyu(this.c, this.d, this.e, this.f, fcxyVar);
        dyuVar.g = obj;
        return dyuVar;
    }
}
