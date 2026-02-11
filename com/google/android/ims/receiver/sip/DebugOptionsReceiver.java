package com.google.android.ims.receiver.sip;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.google.android.ims.util.common.RcsIntents;
import defpackage.cqaz;
import defpackage.dezf;
import defpackage.dgtw;
import defpackage.dheg;
import defpackage.dhff;
import defpackage.dhgz;
import defpackage.dhja;
import defpackage.kxj;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class DebugOptionsReceiver extends dheg<Void> {
    private static boolean a = false;
    private static final DebugOptionsReceiver b = new DebugOptionsReceiver();
    private static dgtw c;
    private static dhgz d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized void a(Context context, dgtw dgtwVar, dhgz dhgzVar) {
        if (a) {
            return;
        }
        kxj.g(context, b, new IntentFilter(RcsIntents.ACTION_DEBUG_OPTION_INCREASE_SESSION_ID));
        c = dgtwVar;
        d = dhgzVar;
        a = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static synchronized void b(Context context) {
        if (a) {
            context.unregisterReceiver(b);
            c = null;
            d = null;
            a = false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    @Override // defpackage.dheg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final /* bridge */ /* synthetic */ void c(Context context, Intent intent) {
        char c2;
        cqaz.l(intent);
        String action = intent.getAction();
        if (action == null) {
            dhja.q("Null action. Ignoring debug option intent.", new Object[0]);
            return;
        }
        dhja.c("Processing debug action %s", action);
        int iHashCode = action.hashCode();
        if (iHashCode != -1534316517) {
            if (iHashCode != -1263275559) {
                c2 = (iHashCode == 976675763 && action.equals(RcsIntents.ACTION_DEBUG_OPTION_SEND_ERROR_RESULT_FROM_ENGINE)) ? (char) 1 : (char) 65535;
            } else if (action.equals(RcsIntents.ACTION_DEBUG_OPTION_INCREASE_SESSION_ID)) {
                c2 = 0;
            }
        } else if (action.equals(RcsIntents.ACTION_DEBUG_OPTION_FORCE_CLIENT_TO_UNREGISTER)) {
            c2 = 2;
        }
        if (c2 == 0) {
            long longExtra = intent.getLongExtra(RcsIntents.EXTRA_DELTA, 50000L);
            dhgz dhgzVar = d;
            if (dhgzVar != null) {
                dhja.c("Increasing session ID by %d", Long.valueOf(longExtra));
                dhgzVar.k(longExtra);
                return;
            }
            return;
        }
        if (c2 == 1) {
            boolean booleanExtra = intent.getBooleanExtra(RcsIntents.EXTRA_SEND_ERROR_RESULT_FROM_ENGINE, false);
            dhgz dhgzVar2 = d;
            if (dhgzVar2 != null) {
                dhgzVar2.p(booleanExtra);
                return;
            }
            return;
        }
        if (c2 != 2) {
            dhja.k("Unknown debug action: %s", action);
            return;
        }
        dgtw dgtwVar = c;
        if (dgtwVar != null) {
            dgtwVar.stop(dezf.DEBUG_OPTIONS_FORCED_UNREGISTER);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dheg
    public final boolean e(Context context, Intent intent) {
        synchronized (DebugOptionsReceiver.class) {
            dhja.c("Received debug action %s", intent.getAction());
            if (dhff.e(context, intent)) {
                return true;
            }
            dhja.q("Caller not trusted, dropping Debug Options intent: %s", intent);
            return false;
        }
    }
}
