package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvmh implements ehwh {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/ditto/settings/DisableGaiaDevicePairingOnNonPrimarySynclet");
    public static final String b;
    public final fcsu c;
    public final fcsu d;
    private final efwo e;
    private final fdjx f;
    private final fcsu g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        int i = fdcj.a;
        b = new fdbi(bvmh.class).c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvmh(efwo efwoVar, fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3) {
        efwoVar.getClass();
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar3.getClass();
        this.e = efwoVar;
        this.f = fdjxVar;
        this.g = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehwh
    public final ListenableFuture a() {
        return auvw.c(this.f, fcyi.a, fdjz.a, new bvmg(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) {
        bvmf bvmfVar;
        String str;
        Object obj;
        String str2;
        int iOrdinal;
        if (fcxyVar instanceof bvmf) {
            bvmfVar = (bvmf) fcxyVar;
            int i = bvmfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvmfVar.c = i - Integer.MIN_VALUE;
            } else {
                bvmfVar = new bvmf(this, fcxyVar);
            }
        }
        Object objC = bvmfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bvmfVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (!((Boolean) cdip.a.e()).booleanValue()) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/DisableGaiaDevicePairingOnNonPrimarySynclet", "getAccountNameIfShouldOptOutGaiaPairing", 107, "DisableGaiaDevicePairingOnNonPrimarySynclet.kt")).t("%s: GaiaPairing flag off. Skip disabling Gaia pairing for non primary device.", b);
                return null;
            }
            ListenableFuture listenableFutureC = ((egbf) this.g.b()).c(this.e);
            bvmfVar.c = 1;
            objC = fdxs.c(listenableFutureC, bvmfVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = bvmfVar.d;
                fctl.b(objC);
                obj = null;
                iOrdinal = ((bvpr) objC).ordinal();
                if (iOrdinal != 1) {
                    ekrw ekrwVarH2 = a.h();
                    ekrwVarH2.X(eksq.a, "BugleGDitto");
                    ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/DisableGaiaDevicePairingOnNonPrimarySynclet", "getAccountNameIfShouldOptOutGaiaPairing", 157, "DisableGaiaDevicePairingOnNonPrimarySynclet.kt")).t("%s: The current device is still the primary device for Gaia device pairing", b);
                    return obj;
                }
                if (iOrdinal != 2) {
                    ekrw ekrwVarH3 = a.h();
                    ekrwVarH3.X(eksq.a, "BugleGDitto");
                    ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/DisableGaiaDevicePairingOnNonPrimarySynclet", "getAccountNameIfShouldOptOutGaiaPairing", 166, "DisableGaiaDevicePairingOnNonPrimarySynclet.kt")).t("%s: Unknown error when determining if current device is the primary device for Gaia device pairing", b);
                    return obj;
                }
                ekrw ekrwVarH4 = a.h();
                ekrwVarH4.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/DisableGaiaDevicePairingOnNonPrimarySynclet", "getAccountNameIfShouldOptOutGaiaPairing", 148, "DisableGaiaDevicePairingOnNonPrimarySynclet.kt")).t("%s: A new device with the same Gaia account has become the primary device for Gaia device pairing feature", b);
                return str2;
            }
            str = bvmfVar.d;
            fctl.b(objC);
            if (((Boolean) objC).booleanValue()) {
                ekrw ekrwVarH5 = a.h();
                ekrwVarH5.X(eksq.a, "BugleGDitto");
                ((ekrd) ekrwVarH5.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/DisableGaiaDevicePairingOnNonPrimarySynclet", "getAccountNameIfShouldOptOutGaiaPairing", 129, "DisableGaiaDevicePairingOnNonPrimarySynclet.kt")).t("%s: Gaia device pairing already off for current Gaia account. Skip disabling Gaia pairing for non-primary device.", b);
                return null;
            }
            ekrg ekrgVar = a;
            ekrw ekrwVarH6 = ekrgVar.h();
            ekrz ekrzVar = eksq.a;
            ekrwVarH6.X(ekrzVar, "BugleGDitto");
            ekrd ekrdVar = (ekrd) ekrwVarH6.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/DisableGaiaDevicePairingOnNonPrimarySynclet", "getAccountNameIfShouldOptOutGaiaPairing", 136, "DisableGaiaDevicePairingOnNonPrimarySynclet.kt");
            String str3 = b;
            obj = null;
            ekrdVar.t("%s: Gaia device pairing is on for the current Gaia account", str3);
            ekrw ekrwVarH7 = ekrgVar.h();
            ekrwVarH7.X(ekrzVar, "BugleGDitto");
            ((ekrd) ekrwVarH7.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/DisableGaiaDevicePairingOnNonPrimarySynclet", "getAccountNameIfShouldOptOutGaiaPairing", 140, "DisableGaiaDevicePairingOnNonPrimarySynclet.kt")).t("%s: Checking if a new device has enabled Gaia device pairing for the same Gaia account", str3);
            bvmv bvmvVar = (bvmv) this.c.b();
            bvmfVar.d = str;
            bvmfVar.c = 3;
            objC = bvmvVar.e(bvmfVar);
            if (objC != fcylVar) {
                str2 = str;
                iOrdinal = ((bvpr) objC).ordinal();
                if (iOrdinal != 1) {
                }
            }
            return fcylVar;
        }
        fctl.b(objC);
        egbe egbeVar = (egbe) objC;
        if (fdbq.f(egbeVar.b().k, "pseudonymous")) {
            ekrw ekrwVarH8 = a.h();
            ekrwVarH8.X(eksq.a, "BugleGDitto");
            ((ekrd) ekrwVarH8.h("com/google/android/apps/messaging/shared/datamodel/ditto/settings/DisableGaiaDevicePairingOnNonPrimarySynclet", "getAccountNameIfShouldOptOutGaiaPairing", 118, "DisableGaiaDevicePairingOnNonPrimarySynclet.kt")).t("%s: Found pseudonymous account. Skip disabling Gaia pairing for non-primary device.", b);
            return null;
        }
        String str4 = egbeVar.b().g;
        str4.getClass();
        bvmv bvmvVar2 = (bvmv) this.c.b();
        bvmfVar.d = str4;
        bvmfVar.c = 2;
        Object objF = bvmvVar2.f(str4, bvmfVar);
        if (objF != fcylVar) {
            str = str4;
            objC = objF;
            if (((Boolean) objC).booleanValue()) {
            }
        }
        return fcylVar;
    }
}
