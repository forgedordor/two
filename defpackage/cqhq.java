package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cqhq extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ cqhu d;
    final /* synthetic */ cqhr e;
    final /* synthetic */ cayy f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cqhq(cqhu cqhuVar, cqhr cqhrVar, cayy cayyVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = cqhuVar;
        this.e = cqhrVar;
        this.f = cayyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cqhq) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:36:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:7:0x0017 */
    /* JADX DEBUG: Multi-variable search result rejected for r14v24, resolved type: ekrd */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: axcm */
    /* JADX DEBUG: Multi-variable search result rejected for r1v2, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: axcm */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0106  */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        axcm axcmVarA;
        Object obj2;
        Object obj3 = fcyl.a;
        if (this.c != 0) {
            obj2 = this.b;
            axcmVarA = this.a;
            try {
                fctl.b(obj);
                axcmVarA = axcmVarA;
            } catch (Throwable th) {
                th = th;
                if (cems.d(th)) {
                }
            }
        } else {
            fctl.b(obj);
            axcmVarA = axcm.a(this.d.b);
            cqhr cqhrVar = this.e;
            boolean zS = ((cqey) cqhrVar.c.a()).s();
            felf felfVar = zS ? felf.SATELLITE : felf.MOBILE;
            ekrg ekrgVar = cqhr.a;
            ekrw ekrwVarH = ekrgVar.h();
            ekrz ekrzVar = eksq.a;
            ekrwVarH.X(ekrzVar, "BugleSatellite");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/connectivity/SatelliteNetworkStateUpdaterHandler$processPendingWorkItemAsync$1", "invokeSuspend", 64, "SatelliteNetworkStateUpdaterHandler.kt")).G("IsDeviceOverSatellite: %s, StateType: %s", zS, felfVar.name());
            if (felfVar == felf.SATELLITE && ((asaf) cqhrVar.d.b()).a()) {
                ekrw ekrwVarH2 = ekrgVar.h();
                ekrwVarH2.X(ekrzVar, "BugleSatellite");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/util/connectivity/SatelliteNetworkStateUpdaterHandler$processPendingWorkItemAsync$1", "invokeSuspend", 67, "SatelliteNetworkStateUpdaterHandler.kt")).q("Not registering with Tachyon: disabled by flag");
                return cbcw.i();
            }
            try {
                cqhp cqhpVar = cqhrVar.b;
                this.a = axcmVarA;
                this.b = felfVar;
                this.c = 1;
                if (cqhpVar.a(axcmVarA, felfVar, this) == obj3) {
                    return obj3;
                }
                obj2 = felfVar;
                axcmVarA = axcmVarA;
            } catch (Throwable th2) {
                th = th2;
                obj2 = felfVar;
                if (cems.d(th)) {
                    ekrw ekrwVarI = cqhr.a.i();
                    ekrwVarI.X(eksq.a, "BugleSatellite");
                    ((ekrd) ((ekrd) ekrwVarI).g(th).h("com/google/android/apps/messaging/shared/util/connectivity/SatelliteNetworkStateUpdaterHandler$processPendingWorkItemAsync$1", "invokeSuspend", 98, "SatelliteNetworkStateUpdaterHandler.kt")).D("NetworkState Update failed for MyIdentityToken %s %s", axcmVarA, ((felf) obj2).name());
                    return cbcw.k();
                }
                ekrw ekrwVarJ = cqhr.a.j();
                ekrwVarJ.X(eksq.a, "BugleSatellite");
                ((ekrd) ((ekrd) ekrwVarJ).g(th).h("com/google/android/apps/messaging/shared/util/connectivity/SatelliteNetworkStateUpdaterHandler$processPendingWorkItemAsync$1", "invokeSuspend", 87, "SatelliteNetworkStateUpdaterHandler.kt")).I("NetworkState Update failing for MyIdentityToken %s %s. Retrying. Retry Count: %d", axcmVarA, ((felf) obj2).name(), new Integer(((caxm) this.f.a()).c));
                return cbcw.m();
            }
        }
        ekrw ekrwVarH3 = cqhr.a.h();
        ekrwVarH3.X(eksq.a, "BugleSatellite");
        ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/util/connectivity/SatelliteNetworkStateUpdaterHandler$processPendingWorkItemAsync$1", "invokeSuspend", 75, "SatelliteNetworkStateUpdaterHandler.kt")).I("NetworkState Update succeeded for MyIdentityToken %s %s. Retry Count: %d", axcmVarA, ((felf) obj2).name(), new Integer(((caxm) this.f.a()).c));
        return cbcw.i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cqhq(this.d, this.e, this.f, fcxyVar);
    }
}
