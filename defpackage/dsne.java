package defpackage;

import android.content.SharedPreferences;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dsne extends fcyz implements fdat {
    int a;
    final /* synthetic */ dsnf b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dsne(dsnf dsnfVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dsnfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dsne) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            if (i == 0) {
                fctl.b(obj);
                eksp ekspVar = dsnf.a;
                ekspVar.o().q("Executing OneoffSyncJob");
                dsnf dsnfVar = this.b;
                if (!((Boolean) dsnfVar.b.b()).booleanValue()) {
                    ekspVar.o().q("GrowthKit is disabled, aborting OneoffSyncJob");
                    return new dxfx(fctx.a);
                }
                Object objB = dsnfVar.e.b();
                objB.getClass();
                this.a = 1;
                obj = fdxs.c((ListenableFuture) objB, this);
                if (obj == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        fctl.b(obj);
                        return obj;
                    }
                    fctl.b(obj);
                    dsnf.a.o().q("OneoffSyncJob triggering a sync for all accounts");
                    dsnf dsnfVar2 = this.b;
                    evje evjeVar = evje.GROWTHKIT_SYNC_ON_STARTUP;
                    this.a = 3;
                    Object objA = dsnfVar2.d.a(evjeVar, this);
                    return objA != fcylVar ? fcylVar : objA;
                }
                fctl.b(obj);
            }
            long j = ((SharedPreferences) obj).getLong("LAST_SYNC_TIME", 0L);
            dsnf dsnfVar3 = this.b;
            long epochMilli = dsnfVar3.f.f().toEpochMilli();
            long jA = fbdp.a.get().a();
            if (j != 0 && epochMilli - j < jA) {
                dsnf.a.o().I("Skipping sync on startup. now=%d, last sync=%d, sync at most=%d", new Long(epochMilli), new Long(j), new Long(jA));
                return new dxfx(fctx.a);
            }
            fcyh fcyhVar = dsnfVar3.g;
            dsnd dsndVar = new dsnd(dsnfVar3, null);
            this.a = 2;
            if (fdin.a(fcyhVar, dsndVar, this) == fcylVar) {
                return fcylVar;
            }
            dsnf.a.o().q("OneoffSyncJob triggering a sync for all accounts");
            dsnf dsnfVar22 = this.b;
            evje evjeVar2 = evje.GROWTHKIT_SYNC_ON_STARTUP;
            this.a = 3;
            Object objA2 = dsnfVar22.d.a(evjeVar2, this);
            if (objA2 != fcylVar) {
            }
        } catch (Exception e) {
            ((eksl) ((eksl) dsnf.a.i()).g(e)).q("Failed to install security provider, GrowthKit sync can't run.");
            return new dxfq(e, 3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dsne(this.b, fcxyVar);
    }
}
