package defpackage;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ckam extends fcyz implements fdat {
    int a;
    final /* synthetic */ ckbk b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ckam(fcxy fcxyVar, ckbk ckbkVar) {
        super(2, fcxyVar);
        this.b = ckbkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ckam) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0046, code lost:
    
        if (r4 == r0) goto L19;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ckbk ckbkVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            ckbkVar = this.b;
            this.c = ckbkVar;
            this.a = 1;
            obj = ckbkVar.u(this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            fctl.b(obj);
            ckbz ckbzVarB = ckbz.b(((ckce) obj).e);
            return ckbzVarB == null ? ckbz.TOGGLE_STATE_UNSPECIFIED : ckbzVarB;
        }
        ckbkVar = (ckbk) this.c;
        fctl.b(obj);
        ckbz ckbzVarB2 = ckbz.b(((ckce) obj).e);
        if (ckbzVarB2 == null) {
            ckbzVarB2 = ckbz.TOGGLE_STATE_UNSPECIFIED;
        }
        ckbzVarB2.getClass();
        ckbkVar.C(ckbzVarB2);
        ckbk ckbkVar2 = this.b;
        this.c = null;
        this.a = 2;
        obj = ckbkVar2.u(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ckam ckamVar = new ckam(fcxyVar, this.b);
        ckamVar.c = obj;
        return ckamVar;
    }
}
