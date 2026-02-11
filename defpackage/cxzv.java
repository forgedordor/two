package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cxzv extends fcyz implements fdat {
    int a;
    final /* synthetic */ cxze b;
    final /* synthetic */ String c;
    private /* synthetic */ Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxzv(fcxy fcxyVar, cxze cxzeVar, String str) {
        super(2, fcxyVar);
        this.b = cxzeVar;
        this.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cxzv) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0053 A[Catch: Exception -> 0x00a0, TryCatch #0 {Exception -> 0x00a0, blocks: (B:6:0x000f, B:17:0x0046, B:19:0x0053, B:20:0x0055, B:22:0x005d, B:23:0x005f, B:25:0x0067, B:26:0x0069, B:9:0x0017, B:14:0x0032, B:12:0x0022), top: B:32:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005d A[Catch: Exception -> 0x00a0, TryCatch #0 {Exception -> 0x00a0, blocks: (B:6:0x000f, B:17:0x0046, B:19:0x0053, B:20:0x0055, B:22:0x005d, B:23:0x005f, B:25:0x0067, B:26:0x0069, B:9:0x0017, B:14:0x0032, B:12:0x0022), top: B:32:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0067 A[Catch: Exception -> 0x00a0, TryCatch #0 {Exception -> 0x00a0, blocks: (B:6:0x000f, B:17:0x0046, B:19:0x0053, B:20:0x0055, B:22:0x005d, B:23:0x005f, B:25:0x0067, B:26:0x0069, B:9:0x0017, B:14:0x0032, B:12:0x0022), top: B:32:0x0007 }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        cxzf cxzfVar;
        evvp evvpVar;
        evvp evvpVar2;
        evvp evvpVar3;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            if (i == 0) {
                fctl.b(obj);
                cxzfVar = cxze.a;
                fdkf fdkfVar = this.b.e;
                this.d = cxzfVar;
                this.a = 1;
                obj = fdkfVar.c(this);
                if (obj != fcylVar) {
                }
                return fcylVar;
            }
            if (i != 1) {
                fctl.b(obj);
                obj.getClass();
                eqjv eqjvVar = (eqjv) obj;
                String str = eqjvVar.c;
                String str2 = eqjvVar.d;
                evvpVar = eqjvVar.j;
                if (evvpVar == null) {
                    evvpVar = evvp.a;
                }
                String strH = evxc.h(evvpVar);
                evvpVar2 = eqjvVar.k;
                if (evvpVar2 == null) {
                    evvpVar2 = evvp.a;
                }
                String strH2 = evxc.h(evvpVar2);
                evvpVar3 = eqjvVar.l;
                if (evvpVar3 == null) {
                    evvpVar3 = evvp.a;
                }
                return "conversationId:\t" + str + "\ncorrelationId:\t" + str2 + "\ncreateTime:\t" + strH + "\nupdateTime:\t" + strH2 + "\ndeleteTime:\t" + evxc.h(evvpVar3) + "\n\n";
            }
            cxzfVar = (cxzf) this.d;
            fctl.b(obj);
            eiju eijuVarN = ((cpmc) obj).n(this.c);
            this.d = cxzfVar;
            this.a = 2;
            obj = fdxs.c(eijuVarN, this);
            if (obj == fcylVar) {
                return fcylVar;
            }
            obj.getClass();
            eqjv eqjvVar2 = (eqjv) obj;
            String str3 = eqjvVar2.c;
            String str22 = eqjvVar2.d;
            evvpVar = eqjvVar2.j;
            if (evvpVar == null) {
            }
            String strH3 = evxc.h(evvpVar);
            evvpVar2 = eqjvVar2.k;
            if (evvpVar2 == null) {
            }
            String strH22 = evxc.h(evvpVar2);
            evvpVar3 = eqjvVar2.l;
            if (evvpVar3 == null) {
            }
            return "conversationId:\t" + str3 + "\ncorrelationId:\t" + str22 + "\ncreateTime:\t" + strH3 + "\nupdateTime:\t" + strH22 + "\ndeleteTime:\t" + evxc.h(evvpVar3) + "\n\n";
        } catch (Exception e) {
            e.toString();
            return "Failed. ".concat(e.toString());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cxzv cxzvVar = new cxzv(fcxyVar, this.b, this.c);
        cxzvVar.d = obj;
        return cxzvVar;
    }
}
