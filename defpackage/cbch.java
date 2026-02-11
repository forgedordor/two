package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cbch extends fcyz implements fdat {
    int a;
    final /* synthetic */ cbdg b;
    final /* synthetic */ cbci c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cbch(cbdg cbdgVar, cbci cbciVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = cbdgVar;
        this.c = cbciVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cbch) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x004e, code lost:
    
        if (r5 == r0) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006d, code lost:
    
        if (r5 != r0) goto L25;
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
        cbdg cbdgVar = this.b;
        if (cbdgVar == null) {
            return qba.a;
        }
        cbci cbciVar = this.c;
        String strR = cbdgVar.r();
        strR.getClass();
        this.a = 1;
        obj = cbciVar.c.d(strR, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        int iOrdinal = ((cbbk) obj).ordinal();
        if (iOrdinal == 0) {
            eiju eijuVarB = this.c.a.b(this.b);
            eijuVarB.getClass();
            this.a = 2;
            obj = fdxs.c(eijuVarB, this);
        } else {
            if (iOrdinal != 1) {
                throw new fctg();
            }
            eiju eijuVarB2 = ((cbhl) this.c.b.b()).b(this.b);
            this.a = 3;
            obj = fdxs.c(eijuVarB2, this);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cbch(this.b, this.c, fcxyVar);
    }
}
