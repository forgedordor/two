package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cbcg extends fcyz implements fdat {
    int a;
    final /* synthetic */ cbdg b;
    final /* synthetic */ cbci c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cbcg(cbdg cbdgVar, cbci cbciVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cbdgVar;
        this.c = cbciVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cbcg) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0049, code lost:
    
        if (r5 == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0068, code lost:
    
        if (r5 != r0) goto L21;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        qay qayVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i != 0) {
            fctl.b(obj);
            if (i != 1) {
                qayVar = i != 2 ? (qay) obj : (qay) obj;
            }
            qayVar.getClass();
            return qayVar;
        }
        fctl.b(obj);
        cbci cbciVar = this.c;
        String strR = this.b.r();
        strR.getClass();
        this.a = 1;
        obj = cbciVar.c.d(strR, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        int iOrdinal = ((cbbk) obj).ordinal();
        if (iOrdinal == 0) {
            eiju eijuVarA = this.c.a.a(this.b);
            eijuVarA.getClass();
            this.a = 2;
            obj = fdxs.c(eijuVarA, this);
        } else {
            if (iOrdinal != 1) {
                throw new fctg();
            }
            eiju eijuVarA2 = ((cbhl) this.c.b.b()).a(this.b);
            this.a = 3;
            obj = fdxs.c(eijuVarA2, this);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cbcg(this.b, this.c, fcxyVar);
    }
}
