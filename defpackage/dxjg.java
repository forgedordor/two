package defpackage;

import android.content.Intent;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxjg implements dxhl {
    private static final eksp a = eksp.c("GnpSdk");
    private final dxfi b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxjg(dxfi dxfiVar) {
        this.b = dxfiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxhl
    public final void a(Intent intent, dxfy dxfyVar, long j) {
        dxfyVar.getClass();
        fdim.a(fcyi.a, new dxje(this, intent, dxfyVar, j, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxhl
    public final boolean b(Intent intent) {
        return fdbq.f("android.intent.action.MY_PACKAGE_REPLACED", intent.getAction());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        dxjf dxjfVar;
        if (fcxyVar instanceof dxjf) {
            dxjfVar = (dxjf) fcxyVar;
            int i = dxjfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxjfVar.c = i - Integer.MIN_VALUE;
            } else {
                dxjfVar = new dxjf(this, fcxyVar);
            }
        }
        Object obj = dxjfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dxjfVar.c;
        try {
            if (i2 == 0 || i2 == 1) {
                fctl.b(obj);
                a.o().q("Syncing registration status due to application update.");
                dxfi dxfiVar = this.b;
                evjz evjzVar = evjz.APP_UPDATED;
                dxjfVar.c = 2;
                if (dxfiVar.a(evjzVar, dxjfVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
            }
        } catch (Exception e) {
            ((eksl) ((eksl) a.i()).g(e)).q("Failed scheduling registration");
        }
        return fctx.a;
    }
}
