package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cabl implements caar {
    public final cobl a;
    public final fcsu b;
    public final fcsu c;
    private final cogw d;
    private final byeq e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cabl(cogw cogwVar, byeq byeqVar, cobl coblVar, fcsu fcsuVar, fcsu fcsuVar2) {
        cogwVar.getClass();
        byeqVar.getClass();
        coblVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.d = cogwVar;
        this.e = byeqVar;
        this.a = coblVar;
        this.b = fcsuVar;
        this.c = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caas
    public final /* bridge */ /* synthetic */ int a(Object obj) {
        return ((cang) obj).d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(cabi cabiVar, cang cangVar, fcxy fcxyVar) throws Throwable {
        cabk cabkVar;
        if (fcxyVar instanceof cabk) {
            cabkVar = (cabk) fcxyVar;
            int i = cabkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cabkVar.c = i - Integer.MIN_VALUE;
            } else {
                cabkVar = new cabk(this, fcxyVar);
            }
        }
        Object obj = cabkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cabkVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            eiju eijuVarH = cabiVar.fu().h();
            cabkVar.d = cangVar;
            cabkVar.c = 1;
            if (fdxs.c(eijuVarH, cabkVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cangVar = cabkVar.d;
            fctl.b(obj);
        }
        cangVar.getClass();
        int i3 = cangVar.h;
        boolean z = cangVar.g;
        int i4 = cangVar.d;
        canf canfVar = (canf) cang.b.createBuilder();
        canfVar.getClass();
        calw.c(i4, canfVar);
        calw.i(cank.BACKUP_KEY, canfVar);
        calw.e(z, canfVar);
        calw.d(i3, canfVar);
        cogw cogwVar = this.d;
        evvp evvpVarC = evxc.c(cogwVar.f().toEpochMilli());
        evvpVarC.getClass();
        calw.h(evvpVarC, canfVar);
        evvp evvpVarC2 = evxc.c(cogwVar.f().toEpochMilli());
        evvpVarC2.getClass();
        calw.g(evvpVarC2, canfVar);
        calw.b(canfVar);
        calw.k(cank.ENCRYPTION_KEYS, canfVar);
        calw.b(canfVar);
        calw.k(cank.PARTICIPANTS, canfVar);
        calw.b(canfVar);
        calw.k(cank.CONVERSATIONS, canfVar);
        calw.b(canfVar);
        calw.k(cank.MESSAGES, canfVar);
        byeq byeqVar = this.e;
        final cang cangVarA = calw.a(canfVar);
        Object objC = byeqVar.a.c("CmsDisableMultiDeviceProcessor#enqueueRestoreWorkUsingPwq", new ejxr() { // from class: cabj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                cabl cablVar = this.a;
                cablVar.a.h();
                boolean zBooleanValue = ((Boolean) ((cczi) cpyl.M.get()).e()).booleanValue();
                cang cangVar2 = cangVarA;
                if (!zBooleanValue) {
                    return calx.a(cangVar2);
                }
                canf canfVar2 = (canf) cangVar2.toBuilder();
                canfVar2.getClass();
                calw.j(true, canfVar2);
                return calv.a(calw.a(canfVar2));
            }
        });
        objC.getClass();
        return cbcw.j(ekgb.r((cbcu) objC));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.caar
    public final /* bridge */ /* synthetic */ Object d(Object obj, cayy cayyVar, Object obj2, fcxy fcxyVar) {
        return b((cabi) obj, (cang) obj2, fcxyVar);
    }
}
