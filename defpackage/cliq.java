package defpackage;

import androidx.work.WorkerParameters;
import com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequest;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cliq extends fcyz implements fdat {
    int a;
    final /* synthetic */ WorkerParameters b;
    final /* synthetic */ clir c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cliq(WorkerParameters workerParameters, clir clirVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = workerParameters;
        this.c = clirVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cliq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0054  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        String strD;
        char c;
        int i;
        Object qaoVar;
        fcyl fcylVar = fcyl.a;
        int i2 = this.a;
        fctl.b(obj);
        if (i2 != 0) {
            return obj;
        }
        WorkerParameters workerParameters = this.b;
        pzs pzsVar = workerParameters != null ? workerParameters.b : null;
        if (pzsVar == null || (strD = pzsVar.d(GroupManagementRequest.ACTION_TAG)) == null) {
            return new qam();
        }
        int iHashCode = strD.hashCode();
        if (iHashCode != -1612493788) {
            if (iHashCode != 50967229) {
                c = (iHashCode == 1301026273 && strD.equals("NEW_SATELLITE_CONNECTION")) ? (char) 0 : (char) 65535;
            } else if (strD.equals("LOST_SATELLITE_CONNECTION")) {
                c = 1;
            }
        } else if (strD.equals("REGISTER_SATELLITE_PENDING_INTENT")) {
            c = 2;
        }
        if (c == 0) {
            i = 1;
        } else if (c == 1) {
            i = 2;
        } else {
            if (c != 2) {
                throw new IllegalArgumentException();
            }
            i = 3;
        }
        int i3 = i - 1;
        if (i3 == 0) {
            clir clirVar = this.c;
            this.a = 2;
            if (((cqey) clirVar.c.a()).s()) {
                ekrw ekrwVarH = clir.a.h();
                ekrwVarH.X(eksq.a, "BugleSatellite");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/satelliteapi/dunestar/NotifySatelliteConnectionChangeWorker", "checkDefaultNetworkIsSatellite", 105, "NotifySatelliteConnectionChangeWorker.kt")).q("Default network is satellite");
                qaoVar = fdin.a(eicg.a(clirVar.f), new clin(null, clirVar), this);
            } else {
                ekrw ekrwVarH2 = clir.a.h();
                ekrwVarH2.X(eksq.a, "BugleSatellite");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/satelliteapi/dunestar/NotifySatelliteConnectionChangeWorker", "checkDefaultNetworkIsSatellite", 110, "NotifySatelliteConnectionChangeWorker.kt")).q("Satellite connection is not default network");
                auvh.h(clirVar.d.c(clim.a(3, null, clirVar.e, 2)));
                qaoVar = new qao();
            }
            if (qaoVar != fcylVar) {
                return qaoVar;
            }
        } else {
            if (i3 != 1) {
                this.c.b.b();
                return new qao();
            }
            clir clirVar2 = this.c;
            String strD2 = pzsVar.d("MyIdentityToken");
            this.a = 1;
            Object objE = clirVar2.e(strD2, this);
            if (objE != fcylVar) {
                return objE;
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cliq(this.b, this.c, fcxyVar);
    }
}
