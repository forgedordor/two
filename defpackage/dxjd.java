package defpackage;

import android.content.Intent;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dxjd implements dxhl {
    private static final eksp a = eksp.c("GnpSdk");
    private final dxfi b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxjd(dxfi dxfiVar) {
        this.b = dxfiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxhl
    public final void a(Intent intent, dxfy dxfyVar, long j) {
        dxfyVar.getClass();
        fdim.a(fcyi.a, new dxjb(this, intent, dxfyVar, j, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dxhl
    public final boolean b(Intent intent) {
        return fdbq.f("android.intent.action.TIMEZONE_CHANGED", intent.getAction());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        dxjc dxjcVar;
        if (fcxyVar instanceof dxjc) {
            dxjcVar = (dxjc) fcxyVar;
            int i = dxjcVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dxjcVar.c = i - Integer.MIN_VALUE;
            } else {
                dxjcVar = new dxjc(this, fcxyVar);
            }
        }
        Object obj = dxjcVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dxjcVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                a.o().q("Syncing registration statuses due to Timezone change.");
                dxfi dxfiVar = this.b;
                evjz evjzVar = evjz.TIMEZONE_CHANGED;
                dxjcVar.c = 1;
                if (dxfiVar.a(evjzVar, dxjcVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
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
