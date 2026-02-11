package defpackage;

import android.content.Intent;
import com.google.android.apps.messaging.shared.satelliteapi.dunestar.SatelliteConnectionChangeReceiver;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cliv extends fcyz implements fdat {
    final /* synthetic */ Intent a;
    final /* synthetic */ SatelliteConnectionChangeReceiver b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cliv(fcxy fcxyVar, Intent intent, SatelliteConnectionChangeReceiver satelliteConnectionChangeReceiver) {
        super(2, fcxyVar);
        this.a = intent;
        this.b = satelliteConnectionChangeReceiver;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cliv) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Class process forced to load method for inline: clim.a(int, java.lang.String, j$.time.Duration, int):egsn */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0059  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fctl.b(obj);
        Intent intent = this.a;
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != -1956656081) {
                if (iHashCode != 1354019195) {
                    if (iHashCode == 1447318436 && action.equals("com.google.android.apps.messaging.shared.satelliteapi.dunestar.ACTION_LOST_SATELLITE_NEW_WIFI_CONNECTION")) {
                        String stringExtra = intent.getStringExtra("MyIdentityToken");
                        if (stringExtra == null) {
                            ekrw ekrwVarJ = SatelliteConnectionChangeReceiver.a.j();
                            ekrwVarJ.X(eksq.a, "BugleSatellite");
                            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/satelliteapi/dunestar/SatelliteConnectionChangeReceiver$doInBackgroundAsync$$inlined$asyncPropagatingLegacy$default$1", "invokeSuspend", 68, "SatelliteConnectionChangeReceiver.kt")).q("Could not process lost satellite connection due to missing myIdentityToken");
                            return fctx.a;
                        }
                        auvh.h(((egsh) this.b.m().b()).c(clim.a(2, stringExtra, null, 4)));
                    }
                } else if (action.equals("com.google.android.apps.messaging.shared.satelliteapi.dunestar.ACTION_NEW_SATELLITE_CONNECTION")) {
                    auvh.h(((egsh) this.b.m().b()).c(clim.a(1, null, null, 6)));
                }
            } else if (action.equals("com.google.android.apps.messaging.shared.satelliteapi.dunestar.ACTION_LOST_SATELLITE_NEW_CELLULAR_CONNECTION")) {
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        cliv clivVar = new cliv(fcxyVar, this.a, this.b);
        clivVar.c = obj;
        return clivVar;
    }
}
