package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class fee extends fcyy implements fdat {
    int a;
    final /* synthetic */ fdap b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fee(fdap fdapVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.b = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((fee) c((ire) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0042, code lost:
    
        if (r6 == r0) goto L17;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ire ireVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            ireVar = (ire) this.c;
            this.c = ireVar;
            this.a = 1;
            obj = fef.a(ireVar, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            ise iseVar = (ise) obj;
            if (iseVar != null) {
                iseVar.b();
            }
            return fctx.a;
        }
        ireVar = (ire) this.c;
        fctl.b(obj);
        ise iseVar2 = (ise) obj;
        iseVar2.b();
        this.b.invoke(new ihs(iseVar2.c));
        this.c = null;
        this.a = 2;
        obj = dzm.f(ireVar, iru.b, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        fee feeVar = new fee(this.b, fcxyVar);
        feeVar.c = obj;
        return feeVar;
    }
}
