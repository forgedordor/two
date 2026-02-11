package defpackage;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.ims.util.common.RcsIntents;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agzz extends cldb {
    private static final cqce b = cqce.g("Bugle", "PopupListener");
    boolean a = false;
    private final eigp c;
    private final agzy d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agzz(eigp eigpVar, agzy agzyVar) {
        this.c = eigpVar;
        this.d = agzyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    protected final int a() {
        return 18;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    public final eieh b() {
        return this.c.c("PopupListener Receive broadcast", "com/google/android/apps/messaging/popup/PopupListener", "beginRootTrace", 42);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0062  */
    @Override // defpackage.cldb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eiju c(Context context, Intent intent) {
        char c;
        cqbd cqbdVarC = b.c();
        cqbdVarC.I("Received request");
        cqbdVarC.I(intent.getAction());
        cqbdVarC.r();
        String action = intent.getAction();
        switch (action.hashCode()) {
            case -1567985380:
                if (!action.equals(RcsIntents.ACTION_NOTIFY_RECEIVED_CARRIER_TOS_REQUEST)) {
                    c = 65535;
                    break;
                } else {
                    c = 1;
                    break;
                }
            case -482560605:
                if (action.equals(RcsIntents.ACTION_NOTIFY_RECEIVED_GOOGLE_TOS_REQUEST)) {
                    c = 0;
                    break;
                }
                break;
            case -61934465:
                if (action.equals(RcsIntents.ACTION_NOTIFY_RECEIVED_LEGAL_FYI_REQUEST)) {
                    c = 2;
                    break;
                }
                break;
            case 250542075:
                if (action.equals(RcsIntents.ACTION_NOTIFY_RECEIVED_RCS_SUCCESS_REQUEST)) {
                    c = 4;
                    break;
                }
                break;
            case 406935855:
                if (action.equals(RcsIntents.ACTION_NOTIFY_RECEIVED_RCS_PROMO_REQUEST)) {
                    c = 3;
                    break;
                }
                break;
            case 615574789:
                if (action.equals(RcsIntents.ACTION_NOTIFY_RECEIVED_PROVISIONING_WELCOME_MESSAGE)) {
                    c = 5;
                    break;
                }
                break;
        }
        if (c == 0) {
            this.d.e(2);
        } else if (c == 1) {
            this.d.e(7);
        } else if (c == 2) {
            this.d.e(15);
        } else if (c == 3) {
            this.d.e(3);
        } else if (c == 4) {
            this.d.e(4);
        } else {
            if (c != 5) {
                throw new AssertionError("unexpected intent: ".concat(String.valueOf(String.valueOf(intent))));
            }
            this.d.e(5);
        }
        return eijx.e(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    public final String d() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void e(Context context) {
        if (this.a) {
            return;
        }
        IntentFilter intentFilter = new IntentFilter(RcsIntents.ACTION_NOTIFY_RECEIVED_PROVISIONING_WELCOME_MESSAGE);
        intentFilter.addAction(RcsIntents.ACTION_NOTIFY_RECEIVED_RCS_PROMO_REQUEST);
        intentFilter.addAction(RcsIntents.ACTION_NOTIFY_RECEIVED_RCS_SUCCESS_REQUEST);
        intentFilter.addAction(RcsIntents.ACTION_NOTIFY_RECEIVED_GOOGLE_TOS_REQUEST);
        intentFilter.addAction(RcsIntents.ACTION_NOTIFY_RECEIVED_LEGAL_FYI_REQUEST);
        intentFilter.addAction(RcsIntents.ACTION_NOTIFY_RECEIVED_CARRIER_TOS_REQUEST);
        intentFilter.countActions();
        kxj.g(context, this, intentFilter);
        this.a = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void f(Context context) {
        if (this.a) {
            context.unregisterReceiver(this);
            this.a = false;
        }
    }
}
