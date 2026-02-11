package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cxzs extends fcyz implements fdat {
    int a;
    final /* synthetic */ cxze b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cxzs(fcxy fcxyVar, cxze cxzeVar) {
        super(2, fcxyVar);
        this.b = cxzeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cxzs) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052 A[Catch: Exception -> 0x00d3, TryCatch #0 {Exception -> 0x00d3, blocks: (B:6:0x000f, B:17:0x0045, B:19:0x0052, B:20:0x0054, B:22:0x005c, B:23:0x005e, B:25:0x0066, B:26:0x0068, B:28:0x0072, B:29:0x0074, B:31:0x0078, B:32:0x007a, B:9:0x0017, B:14:0x0032, B:12:0x0022), top: B:38:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c A[Catch: Exception -> 0x00d3, TryCatch #0 {Exception -> 0x00d3, blocks: (B:6:0x000f, B:17:0x0045, B:19:0x0052, B:20:0x0054, B:22:0x005c, B:23:0x005e, B:25:0x0066, B:26:0x0068, B:28:0x0072, B:29:0x0074, B:31:0x0078, B:32:0x007a, B:9:0x0017, B:14:0x0032, B:12:0x0022), top: B:38:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0066 A[Catch: Exception -> 0x00d3, TryCatch #0 {Exception -> 0x00d3, blocks: (B:6:0x000f, B:17:0x0045, B:19:0x0052, B:20:0x0054, B:22:0x005c, B:23:0x005e, B:25:0x0066, B:26:0x0068, B:28:0x0072, B:29:0x0074, B:31:0x0078, B:32:0x007a, B:9:0x0017, B:14:0x0032, B:12:0x0022), top: B:38:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0072 A[Catch: Exception -> 0x00d3, TryCatch #0 {Exception -> 0x00d3, blocks: (B:6:0x000f, B:17:0x0045, B:19:0x0052, B:20:0x0054, B:22:0x005c, B:23:0x005e, B:25:0x0066, B:26:0x0068, B:28:0x0072, B:29:0x0074, B:31:0x0078, B:32:0x007a, B:9:0x0017, B:14:0x0032, B:12:0x0022), top: B:38:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0078 A[Catch: Exception -> 0x00d3, TryCatch #0 {Exception -> 0x00d3, blocks: (B:6:0x000f, B:17:0x0045, B:19:0x0052, B:20:0x0054, B:22:0x005c, B:23:0x005e, B:25:0x0066, B:26:0x0068, B:28:0x0072, B:29:0x0074, B:31:0x0078, B:32:0x007a, B:9:0x0017, B:14:0x0032, B:12:0x0022), top: B:38:0x0007 }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        cxzf cxzfVar;
        evvp evvpVar;
        evvp evvpVar2;
        evvp evvpVar3;
        ewue ewueVar;
        ewtq ewtqVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            if (i == 0) {
                fctl.b(obj);
                cxzfVar = cxze.a;
                fdkf fdkfVar = this.b.e;
                this.c = cxzfVar;
                this.a = 1;
                obj = fdkfVar.c(this);
                if (obj != fcylVar) {
                }
                return fcylVar;
            }
            if (i != 1) {
                fctl.b(obj);
                obj.getClass();
                eqko eqkoVar = (eqko) obj;
                String str = eqkoVar.b;
                String str2 = eqkoVar.c;
                evvpVar = eqkoVar.d;
                if (evvpVar == null) {
                    evvpVar = evvp.a;
                }
                String strH = evxc.h(evvpVar);
                evvpVar2 = eqkoVar.e;
                if (evvpVar2 == null) {
                    evvpVar2 = evvp.a;
                }
                String strH2 = evxc.h(evvpVar2);
                evvpVar3 = eqkoVar.f;
                if (evvpVar3 == null) {
                    evvpVar3 = evvp.a;
                }
                String strH3 = evxc.h(evvpVar3);
                long j = eqkoVar.g;
                ewueVar = eqkoVar.h;
                if (ewueVar == null) {
                    ewueVar = ewue.a;
                }
                ewtqVar = ewueVar.b;
                if (ewtqVar == null) {
                    ewtqVar = ewtq.a;
                }
                return "fileId:\t" + str + "\nname:\t" + str2 + "\ncreateTime:\t" + strH + "\nupdateTime:\t" + strH2 + "\ndeleteTime:\t" + strH3 + "\nsizeBytes:\t" + j + "\nblob_id:\t" + ewtqVar.b + "\nobjectId:\t" + eqkoVar.i + "\nconversationId:\t" + eqkoVar.j + "\n\n";
            }
            cxzfVar = (cxzf) this.c;
            fctl.b(obj);
            eiju eijuVarJ = ((cpmc) obj).j();
            this.c = cxzfVar;
            this.a = 2;
            obj = fdxs.c(eijuVarJ, this);
            if (obj == fcylVar) {
                return fcylVar;
            }
            obj.getClass();
            eqko eqkoVar2 = (eqko) obj;
            String str3 = eqkoVar2.b;
            String str22 = eqkoVar2.c;
            evvpVar = eqkoVar2.d;
            if (evvpVar == null) {
            }
            String strH4 = evxc.h(evvpVar);
            evvpVar2 = eqkoVar2.e;
            if (evvpVar2 == null) {
            }
            String strH22 = evxc.h(evvpVar2);
            evvpVar3 = eqkoVar2.f;
            if (evvpVar3 == null) {
            }
            String strH32 = evxc.h(evvpVar3);
            long j2 = eqkoVar2.g;
            ewueVar = eqkoVar2.h;
            if (ewueVar == null) {
            }
            ewtqVar = ewueVar.b;
            if (ewtqVar == null) {
            }
            return "fileId:\t" + str3 + "\nname:\t" + str22 + "\ncreateTime:\t" + strH4 + "\nupdateTime:\t" + strH22 + "\ndeleteTime:\t" + strH32 + "\nsizeBytes:\t" + j2 + "\nblob_id:\t" + ewtqVar.b + "\nobjectId:\t" + eqkoVar2.i + "\nconversationId:\t" + eqkoVar2.j + "\n\n";
        } catch (Exception e) {
            e.toString();
            return "Failed. ".concat(e.toString());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cxzs cxzsVar = new cxzs(fcxyVar, this.b);
        cxzsVar.c = obj;
        return cxzsVar;
    }
}
