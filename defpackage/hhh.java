package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class hhh extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ fduf c;
    final /* synthetic */ hcj d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hhh(fduf fdufVar, hcj hcjVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = fdufVar;
        this.d = hcjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((hhh) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (defpackage.fdpy.b(r1, r4, r5) == r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0069, code lost:
    
        if (defpackage.fdpy.b(r3, r4, r5) == r0) goto L27;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        try {
        } catch (Throwable th) {
            hcj hcjVar = this.d;
            if (hcjVar.c()) {
                fduf fdufVar = this.c;
                hhg hhgVar = new hhg(hcjVar, null);
                this.a = th;
                this.b = 3;
            }
            obj2 = th;
        }
        if (i == 0) {
            fctl.b(obj);
            this.c.h(true);
            hcj hcjVar2 = this.d;
            dod dodVar = dod.c;
            this.b = 1;
            if (hcjVar2.a(dodVar, this) != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                fctl.b(obj);
                return fctx.a;
            }
            obj2 = this.a;
            fctl.b(obj);
            throw ((Throwable) obj2);
        }
        fctl.b(obj);
        hcj hcjVar3 = this.d;
        if (hcjVar3.c()) {
            fduf fdufVar2 = this.c;
            hhg hhgVar2 = new hhg(hcjVar3, null);
            this.b = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new hhh(this.c, this.d, fcxyVar);
    }
}
