package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bvoe extends fcyz implements fdat {
    int a;
    /* synthetic */ Object b;
    final /* synthetic */ bvmw c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvoe(bvmw bvmwVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = bvmwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bvoe) c((String) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0033, code lost:
    
        if (r7 != r0) goto L9;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ekqg it;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            eiju eijuVarI = ((bvkr) this.c.d.b()).i((String) this.b);
            eijuVarI.getClass();
            this.a = 1;
            obj = fdxs.c(eijuVarI, this);
        } else {
            if (i != 1) {
                it = (ekqg) this.b;
                fctl.b(obj);
                while (it.hasNext()) {
                    bowp bowpVar = (bowp) it.next();
                    bvmw bvmwVar = this.c;
                    bvkr bvkrVar = (bvkr) bvmwVar.d.b();
                    eiju eijuVarB = bvmwVar.e.b(bvkrVar.g(bowpVar.q(), bowpVar.r(), bvkrVar.m(bowpVar)));
                    this.b = it;
                    this.a = 2;
                    if (fdxs.c(eijuVarB, this) == fcylVar) {
                        return fcylVar;
                    }
                }
                ekrw ekrwVarH = this.c.l.h();
                ekrwVarH.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl$unpairGaiaClients$2", "invokeSuspend", 283, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Gaia Desktops have been unpaired");
                return fctx.a;
            }
            fctl.b(obj);
        }
        it = ((ekgb) obj).iterator();
        it.getClass();
        while (it.hasNext()) {
        }
        ekrw ekrwVarH2 = this.c.l.h();
        ekrwVarH2.X(eksq.a, "BugleGDitto");
        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/GaiaDevicePairingManagerDelegateImpl$unpairGaiaClients$2", "invokeSuspend", 283, "GaiaDevicePairingManagerDelegateImpl.kt")).q("Gaia Desktops have been unpaired");
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        bvoe bvoeVar = new bvoe(this.c, fcxyVar);
        bvoeVar.b = obj;
        return bvoeVar;
    }
}
