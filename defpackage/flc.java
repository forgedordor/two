package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class flc extends fcyy implements fdat {
    int a;
    final /* synthetic */ flg b;
    final /* synthetic */ fdae c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public flc(flg flgVar, fdae fdaeVar, fcxy fcxyVar) {
        super(fcxyVar);
        this.b = flgVar;
        this.c = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((flc) c((ire) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0039, code lost:
    
        if (r5 == r0) goto L19;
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
            ireVar = (ire) this.d;
            this.d = ireVar;
            this.a = 1;
            fdau fdauVar = dzm.a;
            obj = dzm.h(ireVar, iru.b, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            if (!((Boolean) obj).booleanValue() && !this.b.A()) {
                this.c.invoke();
            }
            return fctx.a;
        }
        ireVar = (ire) this.d;
        fctl.b(obj);
        iru iruVar = iru.a;
        this.d = null;
        this.a = 2;
        obj = duh.b(ireVar, (ise) obj, iruVar, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        flc flcVar = new flc(this.b, this.c, fcxyVar);
        flcVar.d = obj;
        return flcVar;
    }
}
