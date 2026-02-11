package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ankw implements ankx {
    public final cogw a;
    private final fcsu b;
    private final fcsu c;
    private final fdjx d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ankw(cogw cogwVar, fcsu fcsuVar, fcsu fcsuVar2, fdjx fdjxVar) {
        cogwVar.getClass();
        fcsuVar2.getClass();
        fdjxVar.getClass();
        this.a = cogwVar;
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ankx
    public final eiju a(ajts ajtsVar, aoer aoerVar) {
        ajtsVar.getClass();
        return auvw.c(this.d, fcyi.a, fdjz.a, new anku(aoerVar, ajtsVar, this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v10, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ajts ajtsVar, aoer aoerVar, boolean z, fcxy fcxyVar) {
        ankv ankvVar;
        ajts ajtsVar2;
        if (fcxyVar instanceof ankv) {
            ankvVar = (ankv) fcxyVar;
            int i = ankvVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ankvVar.d = i - Integer.MIN_VALUE;
            } else {
                ankvVar = new ankv(this, fcxyVar);
            }
        }
        Object objC = ankvVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ankvVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            if (ajtsVar.c() == ajlj.GROUP) {
                return elnu.GROUP_CONVERSATION;
            }
            if (ajtsVar.I() == elwp.SEND_MODE_XMS) {
                return elnu.CONVERSATION_SET_TO_XMS_ONLY;
            }
            if (!z) {
                return elnu.SENDER_NOT_AVAILABLE_RCS_AVAILABILITIES_ISSUES;
            }
            String strL = ajtsVar.L();
            alqm alqmVarU = strL != null ? ((alrj) this.c.b()).u(strL, aoerVar.b()) : null;
            if (alqmVarU != null) {
                eiju eijuVarE = ((awhr) this.b.b()).e(alqmVarU);
                eijuVarE.getClass();
                ankvVar.a = ajtsVar;
                ankvVar.d = 1;
                objC = fdxs.c(eijuVarE, ankvVar);
                ajtsVar2 = ajtsVar;
                if (objC == fcylVar) {
                    return fcylVar;
                }
            }
            return elnu.RECEIVER_NOT_AVAILABLE;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj = ankvVar.a;
        fctl.b(objC);
        ajtsVar2 = obj;
        objC.getClass();
        if (((assi) objC).g()) {
            return ajtsVar2.I() == elwp.SEND_MODE_XMS_LATCH ? elnu.CONVERSATION_LATCHED_TO_XMS : elnu.OTHER_REASON;
        }
        return elnu.RECEIVER_NOT_AVAILABLE;
    }
}
