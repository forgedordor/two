package defpackage;

import android.content.Context;
import android.os.ParcelUuid;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class crpe extends crnh {
    private static final cqce a = cqce.g("Bugle", "TelephonySubscriptionInfoAsOfQ");
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/util/phone/TelephonySubscriptionInfoAsOfQ");
    private final int c;
    private final TelephonyManager d;
    private final SubscriptionManager e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Illegal instructions before constructor call */
    public crpe(crpd crpdVar, crot crotVar, Context context, int i) {
        crpb crpbVar = (crpb) crpdVar.a.b();
        crpbVar.getClass();
        crot crotVar2 = (crot) crpdVar.b.b();
        crotVar2.getClass();
        super(new crpc(crpbVar, crotVar2, i));
        this.d = crotVar.a(i);
        SubscriptionManager subscriptionManager = (SubscriptionManager) context.getSystemService(SubscriptionManager.class);
        this.e = subscriptionManager == null ? (SubscriptionManager) context.getSystemService(SubscriptionManager.class) : subscriptionManager;
        this.c = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crnh, defpackage.crou
    public final int d() {
        return this.d.getSimState();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crnh, defpackage.crou
    public final String k() {
        try {
            int i = this.c;
            int slotIndex = SubscriptionManager.getSlotIndex(i);
            if (slotIndex == -1) {
                ekrd ekrdVarK = a.k();
                ekrdVarK.V(1, TimeUnit.MINUTES);
                ((ekrd) ((ekrd) ekrdVarK.g(eiip.c())).h("com/google/android/apps/messaging/shared/util/phone/TelephonySubscriptionInfoAsOfQ", "getDeviceId", 100, "TelephonySubscriptionInfoAsOfQ.java")).r("TelephonySubscriptionInfoAsOfQ: Invalid slot index, returning empty id for subId: %d", i);
                return "";
            }
            String strB = ejwk.b(this.d.getDeviceId(slotIndex));
            if (strB.isEmpty()) {
                ekrd ekrdVarK2 = a.k();
                ekrdVarK2.V(1, TimeUnit.MINUTES);
                ekrdVarK2.X(cqnc.w, Integer.valueOf(i));
                ((ekrd) ((ekrd) ekrdVarK2.g(eiip.c())).h("com/google/android/apps/messaging/shared/util/phone/TelephonySubscriptionInfoAsOfQ", "getDeviceId", 113, "TelephonySubscriptionInfoAsOfQ.java")).q("TelephonySubscriptionInfoAsOfQ: deviceId is empty. Does TelephonyManager have necessary permissions?");
            }
            return strB;
        } catch (SecurityException e) {
            ekrd ekrdVarK3 = a.k();
            ekrdVarK3.V(1, TimeUnit.MINUTES);
            ekrdVarK3.X(cqnc.w, Integer.valueOf(this.c));
            ((ekrd) ((ekrd) ekrdVarK3.g(e)).h("com/google/android/apps/messaging/shared/util/phone/TelephonySubscriptionInfoAsOfQ", "getDeviceId", 123, "TelephonySubscriptionInfoAsOfQ.java")).q("TelephonySubscriptionInfoAsOfQ: failed to get deviceId, is Messages the default SMS app?");
            return "";
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x007e  */
    @Override // defpackage.crnh, defpackage.crou
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String l() {
        SubscriptionInfo activeSubscriptionInfo;
        ParcelUuid groupUuid;
        try {
            SubscriptionManager subscriptionManager = this.e;
            int i = this.c;
            activeSubscriptionInfo = subscriptionManager.getActiveSubscriptionInfo(i);
            if (activeSubscriptionInfo == null) {
                ((ekrd) ((ekrd) b.h()).h("com/google/android/apps/messaging/shared/util/phone/TelephonySubscriptionInfoAsOfQ", "getActiveSubscriptionInfo", 263, "TelephonySubscriptionInfoAsOfQ.java")).r("getActiveSubscriptionInfo(): empty sub info for %s.", i);
            }
        } catch (SecurityException e) {
            ekrd ekrdVarK = a.k();
            ekrdVarK.V(1, TimeUnit.MINUTES);
            ((ekrd) ((ekrd) ekrdVarK.g(eiip.b(e))).h("com/google/android/apps/messaging/shared/util/phone/TelephonySubscriptionInfoAsOfQ", "getActiveSubscriptionInfo", 268, "TelephonySubscriptionInfoAsOfQ.java")).r("TelephonySubscriptionInfoAsOfQ: getActiveSubscriptionInfo: no access %s.", this.c);
            activeSubscriptionInfo = null;
            if (activeSubscriptionInfo == null) {
                return groupUuid.toString();
            }
            return null;
        } catch (RuntimeException e2) {
            ekrd ekrdVarK2 = a.k();
            ekrdVarK2.V(10, TimeUnit.SECONDS);
            int i2 = this.c;
            ekrdVarK2.X(cqnc.w, Integer.valueOf(i2));
            ((ekrd) ((ekrd) ekrdVarK2.g(e2)).h("com/google/android/apps/messaging/shared/util/phone/TelephonySubscriptionInfoAsOfQ", "getActiveSubscriptionInfo", 275, "TelephonySubscriptionInfoAsOfQ.java")).r("TelephonySubscriptionInfoAsOfQ: getActiveSubscriptionInfo: system exception for %s.", i2);
            activeSubscriptionInfo = null;
            if (activeSubscriptionInfo == null) {
            }
            return null;
        }
        if (activeSubscriptionInfo == null || (groupUuid = activeSubscriptionInfo.getGroupUuid()) == null) {
            return null;
        }
        return groupUuid.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crnh, defpackage.crou
    public final String m() {
        return this.d.getNetworkCountryIso();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crnh, defpackage.crou
    public final String n() {
        return this.d.getNetworkOperatorName();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crnh, defpackage.crou
    public final String u(Context context) {
        try {
            String strB = ejwk.b(this.d.getSubscriberId());
            if (strB.isEmpty()) {
                ekrd ekrdVarK = a.k();
                ekrdVarK.V(1, TimeUnit.MINUTES);
                ekrdVarK.X(cqnc.w, Integer.valueOf(this.c));
                ((ekrd) ((ekrd) ekrdVarK.g(eiip.c())).h("com/google/android/apps/messaging/shared/util/phone/TelephonySubscriptionInfoAsOfQ", "getSubscriberId", 145, "TelephonySubscriptionInfoAsOfQ.java")).q("TelephonySubscriptionInfoAsOfQ: subscriberId is empty. Does TelephonyManager have necessary permissions?");
            }
            return strB;
        } catch (SecurityException e) {
            ekrd ekrdVarK2 = a.k();
            ekrdVarK2.V(1, TimeUnit.MINUTES);
            ekrdVarK2.X(cqnc.w, Integer.valueOf(this.c));
            ((ekrd) ((ekrd) ekrdVarK2.g(e)).h("com/google/android/apps/messaging/shared/util/phone/TelephonySubscriptionInfoAsOfQ", "getSubscriberId", 155, "TelephonySubscriptionInfoAsOfQ.java")).q("TelephonySubscriptionInfoAsOfQ: failed to get subscriberId, is Messages the default SMS app?");
            return "";
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crnh, defpackage.crou
    public final boolean v() {
        return this.d.hasIccCard();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.crnh, defpackage.crou
    public final boolean w() {
        return this.d.isDataEnabled();
    }
}
