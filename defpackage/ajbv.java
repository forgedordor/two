package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ajbv extends fcyz implements fdat {
    int a;
    final /* synthetic */ ajcb b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ajbv(fcxy fcxyVar, ajcb ajcbVar) {
        super(2, fcxyVar);
        this.b = ajcbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ajbv) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
    
        if (r4 == r0) goto L17;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return new Integer(((ajbr) obj).c);
        }
        fdpl fdplVarB = this.b.a.b();
        this.a = 1;
        obj = fdtc.a(fdplVarB, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        if ((((ajbr) obj).b & 1) == 0) {
            return null;
        }
        fdpl fdplVarB2 = this.b.a.b();
        this.a = 2;
        obj = fdtc.a(fdplVarB2, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ajbv ajbvVar = new ajbv(fcxyVar, this.b);
        ajbvVar.c = obj;
        return ajbvVar;
    }
}
