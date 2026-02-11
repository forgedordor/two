package defpackage;

import android.content.Intent;
import com.google.android.apps.messaging.shared.simstatetracker.AsyncTelephonySimStateReceiver;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmjg extends fcyz implements fdat {
    int a;
    final /* synthetic */ AsyncTelephonySimStateReceiver b;
    final /* synthetic */ Intent c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cmjg(AsyncTelephonySimStateReceiver asyncTelephonySimStateReceiver, Intent intent, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = asyncTelephonySimStateReceiver;
        this.c = intent;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cmjg) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0171  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        eoaz eoazVar;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            Intent intent = this.c;
            String action = intent.getAction();
            if (action != null) {
                switch (action.hashCode()) {
                    case -1138588223:
                        if (!action.equals("android.telephony.action.CARRIER_CONFIG_CHANGED")) {
                            ((ekrd) AsyncTelephonySimStateReceiver.a.h().h("com/google/android/apps/messaging/shared/simstatetracker/AsyncTelephonySimStateReceiver$doInBackgroundAsync$1", "invokeSuspend", 57, "AsyncTelephonySimStateReceiver.kt")).t("Not processing telephony intent: %s", intent.getAction());
                            break;
                        } else {
                            AsyncTelephonySimStateReceiver asyncTelephonySimStateReceiver = this.b;
                            this.a = 1;
                            String stringExtra = intent.getStringExtra("ss");
                            ekrg ekrgVar = AsyncTelephonySimStateReceiver.a;
                            ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/shared/simstatetracker/AsyncTelephonySimStateReceiver", "doWorkInternal", 77, "AsyncTelephonySimStateReceiver.kt")).D("Received intent action: %s with extra SIM_STATE: %s", intent.getAction(), stringExtra);
                            if (fdbq.f(intent.getAction(), "android.telephony.action.CARRIER_CONFIG_CHANGED") || fdbq.f(intent.getAction(), "android.telephony.action.DEFAULT_SUBSCRIPTION_CHANGED") || fdbq.f(intent.getAction(), "android.telephony.action.DEFAULT_SMS_SUBSCRIPTION_CHANGED")) {
                                cmkh cmkhVar = (cmkh) asyncTelephonySimStateReceiver.m().b();
                                String action2 = intent.getAction();
                                if (action2 == null) {
                                    eoazVar = eoaz.UPDATE_TRIGGER_UNKNOWN;
                                    cmkhVar.b(eoazVar);
                                    asyncTelephonySimStateReceiver.n(1);
                                } else {
                                    int iHashCode = action2.hashCode();
                                    if (iHashCode == -1138588223) {
                                        if (action2.equals("android.telephony.action.CARRIER_CONFIG_CHANGED")) {
                                            eoazVar = eoaz.UPDATE_TRIGGER_CARRIER_CONFIG_CHANGED;
                                        }
                                        cmkhVar.b(eoazVar);
                                        asyncTelephonySimStateReceiver.n(1);
                                    } else if (iHashCode != -271221703) {
                                        if (iHashCode == 1188453747 && action2.equals("android.telephony.action.DEFAULT_SUBSCRIPTION_CHANGED")) {
                                            eoazVar = eoaz.UPDATE_TRIGGER_DEFAULT_SUBSCRIPTION_CHANGED;
                                        }
                                        cmkhVar.b(eoazVar);
                                        asyncTelephonySimStateReceiver.n(1);
                                    } else {
                                        if (action2.equals("android.telephony.action.DEFAULT_SMS_SUBSCRIPTION_CHANGED")) {
                                            eoazVar = eoaz.UPDATE_TRIGGER_DEFAULT_SMS_SUBSCRIPTION_CHANGED;
                                        }
                                        cmkhVar.b(eoazVar);
                                        asyncTelephonySimStateReceiver.n(1);
                                    }
                                }
                            } else if (stringExtra == null) {
                                ((ekrd) ekrgVar.j().h("com/google/android/apps/messaging/shared/simstatetracker/AsyncTelephonySimStateReceiver", "doWorkInternal", 112, "AsyncTelephonySimStateReceiver.kt")).t("Unexpected SIM_STATE action: %s", stringExtra);
                            } else {
                                int iHashCode2 = stringExtra.hashCode();
                                if (iHashCode2 != -2044189691) {
                                    if (iHashCode2 != 1034051831) {
                                        if (iHashCode2 == 1924388665 && stringExtra.equals("ABSENT")) {
                                            ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/shared/simstatetracker/AsyncTelephonySimStateReceiver", "doWorkInternal", 94, "AsyncTelephonySimStateReceiver.kt")).t("Start sim removal verification due to %s.", stringExtra);
                                            ((cmkh) asyncTelephonySimStateReceiver.m().b()).a(eoaz.UPDATE_TRIGGER_SIM_STATE_ABSENT);
                                            asyncTelephonySimStateReceiver.n(2);
                                        }
                                    } else if (stringExtra.equals("NOT_READY")) {
                                        ((ekrd) ekrgVar.h().h("com/google/android/apps/messaging/shared/simstatetracker/AsyncTelephonySimStateReceiver", "doWorkInternal", 103, "AsyncTelephonySimStateReceiver.kt")).t("Start sim removal verification due to %s.", stringExtra);
                                        ((cmkh) asyncTelephonySimStateReceiver.m().b()).a(eoaz.UPDATE_TRIGGER_SIM_STATE_NOT_READY);
                                        asyncTelephonySimStateReceiver.n(2);
                                    }
                                } else if (stringExtra.equals("LOADED")) {
                                    ((cmkh) asyncTelephonySimStateReceiver.m().b()).b(eoaz.UPDATE_TRIGGER_SIM_STATE_LOADED);
                                    asyncTelephonySimStateReceiver.n(1);
                                }
                            }
                            if (fctx.a == fcylVar) {
                                return fcylVar;
                            }
                        }
                        break;
                    case -271221703:
                        if (action.equals("android.telephony.action.DEFAULT_SMS_SUBSCRIPTION_CHANGED")) {
                        }
                        break;
                    case -229777127:
                        if (!action.equals("android.intent.action.SIM_STATE_CHANGED")) {
                        }
                        break;
                    case 1188453747:
                        if (!action.equals("android.telephony.action.DEFAULT_SUBSCRIPTION_CHANGED")) {
                        }
                        break;
                }
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cmjg(this.b, this.c, fcxyVar);
    }
}
