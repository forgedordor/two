package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xpd implements clhw {
    final /* synthetic */ xph a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xpd(xph xphVar) {
        this.a = xphVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.clhw
    public final void a() {
        ekrw ekrwVarH = xph.a.h();
        ekrwVarH.X(eksq.a, "BugleSatellite");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/bottomcontent/stickytoolstone/satellite/SatelliteStickyToolstoneAdapterImpl$handleClick$1$1", "onFailure", 141, "SatelliteStickyToolstoneAdapterImpl.kt")).q("requestSatelliteConnection returned failure.");
        this.a.g.set(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.clhw
    public final void b() {
        ekrw ekrwVarH = xph.a.h();
        ekrwVarH.X(eksq.a, "BugleSatellite");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/bottomcontent/stickytoolstone/satellite/SatelliteStickyToolstoneAdapterImpl$handleClick$1$1", "onSuccess", 136, "SatelliteStickyToolstoneAdapterImpl.kt")).q("requestSatelliteConnection returned success.");
        this.a.g.set(false);
    }
}
