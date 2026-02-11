package defpackage;

import android.telephony.satellite.wrapper.CarrierRoamingNtnModeListenerWrapper2;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class clia implements CarrierRoamingNtnModeListenerWrapper2 {
    final /* synthetic */ clic a;
    final /* synthetic */ clhv b;
    final /* synthetic */ int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public clia(clic clicVar, clhv clhvVar, int i) {
        this.a = clicVar;
        this.b = clhvVar;
        this.c = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final void onCarrierRoamingNtnEligibleStateChanged(boolean z) throws IOException {
        eieh eiehVarA = this.a.b.a("CarrierRoamingNtnModeListenerWrapper onCarrierRoamingNtnEligibleStateChanged");
        try {
            this.b.a(z, this.c);
            fczl.a(eiehVarA, null);
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    public final void onCarrierRoamingNtnModeChanged(boolean z) throws IOException {
        eieh eiehVarA = this.a.b.a("CarrierRoamingNtnModeListenerWrapper onCarrierRoamingNtnModeChangedEvent");
        try {
            this.b.b(z, this.c);
            fczl.a(eiehVarA, null);
        } finally {
        }
    }
}
