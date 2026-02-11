package defpackage;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.ims.util.common.RcsIntents;
import j$.util.concurrent.ConcurrentHashMap;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhel extends dheg<Void> {
    private static final ConcurrentHashMap a = new ConcurrentHashMap();
    private final deyw b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhel(deyw deywVar) {
        this.b = deywVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final String g(ewfp ewfpVar) {
        int iOrdinal = ewfpVar.ordinal();
        return iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? "Unknown" : "Reset Provisioning Engine" : "Request re-configuration" : "Send keep-alive";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String a(ewfq ewfqVar) {
        ewfp ewfpVarB = ewfp.b(ewfqVar.b);
        if (ewfpVarB == null) {
            ewfpVarB = ewfp.UNRECOGNIZED;
        }
        return g(ewfpVarB);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(dhek dhekVar, ewfp ewfpVar) {
        int iA = ewfpVar.a();
        ConcurrentHashMap concurrentHashMap = a;
        Integer numValueOf = Integer.valueOf(iA);
        if (concurrentHashMap.containsKey(numValueOf)) {
            dhja.q("There is already an FCM tickle listener for message: %s!", g(ewfpVar));
        }
        dhja.c("Adding FCM tickle listener for action %s", g(ewfpVar));
        concurrentHashMap.put(numValueOf, dhekVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0046  */
    @Override // defpackage.dheg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void c(Context context, Intent intent) {
        char c;
        if (intent == null) {
            dhja.q("Empty message received", new Object[0]);
            return;
        }
        if (!dhff.e(context, intent)) {
            dhja.q("Caller not trusted, dropping self-service message: %s", intent);
            return;
        }
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        int iHashCode = action.hashCode();
        if (iHashCode != 757492430) {
            c = (iHashCode == 1940170602 && action.equals(RcsIntents.ACTION_TACHYON_ANONYMOUS_DEVICE_ID)) ? (char) 0 : (char) 65535;
        } else if (action.equals(RcsIntents.ACTION_RCS_SELF_SERVICE_MESSAGE)) {
            c = 1;
        }
        if (c == 0) {
            String stringExtra = intent.getStringExtra(RcsIntents.EXTRA_TACHYON_ANONYMOUS_DEVICE_ID);
            if (TextUtils.isEmpty(stringExtra)) {
                dhja.q("No ID found for a self-service message: %s", intent);
                return;
            } else {
                dhja.c("Self-service message received: %s [%s]", intent.getAction(), stringExtra);
                dhhb.i.e(stringExtra);
                return;
            }
        }
        if (c != 1) {
            return;
        }
        String stringExtra2 = intent.getStringExtra(RcsIntents.EXTRA_RCS_SELF_SERVICE_MESSAGE_ID);
        byte[] byteArrayExtra = intent.getByteArrayExtra(RcsIntents.EXTRA_RCS_SELF_SERVICE_MESSAGE);
        if (byteArrayExtra == null) {
            dhja.q("No extra found for a self-service message: %s", intent);
            return;
        }
        try {
            ewfq ewfqVar = (ewfq) evsn.parseFrom(ewfq.a, byteArrayExtra, evrr.a());
            if (!TextUtils.isEmpty(stringExtra2)) {
                ewfn ewfnVar = (ewfn) ewfqVar.toBuilder();
                ewfnVar.copyOnWrite();
                ewfq ewfqVar2 = (ewfq) ewfnVar.instance;
                stringExtra2.getClass();
                ewfqVar2.c = stringExtra2;
                ewfqVar = (ewfq) ewfnVar.build();
            }
            dhja.c("Self-service message (%s) received: %s [%s]", stringExtra2, intent.getAction(), a(ewfqVar));
            ewfp ewfpVarB = ewfp.b(ewfqVar.b);
            if (ewfpVarB == null) {
                ewfpVarB = ewfp.UNRECOGNIZED;
            }
            if (!ewfpVarB.equals(ewfp.SEND_KEEPALIVE)) {
                this.b.g(context, ewfqVar, null);
            }
            int i = ewfqVar.b;
            ewfp ewfpVarB2 = ewfp.b(i);
            if (ewfpVarB2 == null) {
                ewfpVarB2 = ewfp.UNRECOGNIZED;
            }
            if (ewfpVarB2 == ewfp.TYPE_UNSPECIFIED) {
                dhja.c("Unknown self-service message received", new Object[0]);
                return;
            }
            dhek dhekVar = (dhek) a.get(Integer.valueOf(i));
            if (dhekVar != null) {
                dhekVar.onTickle(ewfqVar);
            } else {
                dhja.q("Cannot find a listener for self-service message: %s!", ewfqVar);
            }
        } catch (evtj e) {
            String str = String.format("Could not parse extra for a self-service message: %s", intent);
            dhja.q("%s", str);
            cqaz.p(str, e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(ewfp ewfpVar) {
        int iA = ewfpVar.a();
        ConcurrentHashMap concurrentHashMap = a;
        Integer numValueOf = Integer.valueOf(iA);
        if (!concurrentHashMap.containsKey(numValueOf)) {
            dhja.q("There is no FCM tickle listener for action %s!", g(ewfpVar));
        } else {
            dhja.c("Removing FCM tickle listener for action %s", g(ewfpVar));
            concurrentHashMap.remove(numValueOf);
        }
    }
}
