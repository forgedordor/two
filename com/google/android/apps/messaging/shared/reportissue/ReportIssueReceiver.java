package com.google.android.apps.messaging.shared.reportissue;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import defpackage.ajgb;
import defpackage.cgbn;
import defpackage.clgi;
import defpackage.clgq;
import defpackage.clgx;
import defpackage.cqbd;
import defpackage.cqce;
import defpackage.craf;
import defpackage.eieh;
import defpackage.eigp;
import defpackage.eiju;
import defpackage.eijx;
import defpackage.eika;
import defpackage.ekgi;
import defpackage.ekgp;
import defpackage.emgm;
import defpackage.emgo;
import defpackage.eoqg;
import defpackage.fcsu;
import java.io.Serializable;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ReportIssueReceiver extends clgi {
    public static final cqce a = cqce.g("Bugle", "ReportIssueReceiver");
    public fcsu b;
    public fcsu c;
    public fcsu d;
    public fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    protected final int a() {
        return 18;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    public final eieh b() {
        return ((eigp) this.d.b()).c("ReportIssueReceiver Receive broadcast", "com/google/android/apps/messaging/shared/reportissue/ReportIssueReceiver", "beginRootTrace", 51);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0117  */
    @Override // defpackage.cldb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final eiju c(Context context, Intent intent) {
        char c;
        Throwable th;
        ekgp ekgpVarC;
        emgm emgmVarB;
        String action = intent.getAction();
        action.getClass();
        int iHashCode = action.hashCode();
        if (iHashCode != -520019562) {
            if (iHashCode != -101202989) {
                c = (iHashCode == 546235615 && action.equals("com.google.android.apps.messaging.shared.reportissue.LAUNCH_FEEDBACK_FROM_NOTIFICATION")) ? (char) 0 : (char) 65535;
            } else if (action.equals("com.google.android.apps.messaging.shared.reportissue.DISMISS_NOTIFICATION")) {
                c = 2;
            }
        } else if (action.equals("com.google.android.apps.messaging.shared.reportissue.LAUNCH_FEEDBACK_FROM_NOTIFICATION_ACTION")) {
            c = 1;
        }
        if (c == 0) {
            ((cgbn) this.b.b()).l();
        } else {
            if (c != 1) {
                if (c != 2) {
                    cqbd cqbdVarE = a.e();
                    cqbdVarE.I("Unexpected Intent action sent to ReportIssueReceiver:");
                    cqbdVarE.I(action);
                    cqbdVarE.r();
                } else {
                    ((ajgb) this.e.b()).a(((clgq) this.c.b()).f(intent, "report_issue_event_type", 5));
                }
                return eijx.e(null);
            }
            if (!craf.e) {
                context.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
            }
        }
        Serializable serializableExtra = intent.getSerializableExtra("throwable");
        if (serializableExtra instanceof Throwable) {
            th = (Throwable) serializableExtra;
        } else {
            if (serializableExtra != null) {
                cqbd cqbdVarE2 = a.e();
                cqbdVarE2.I("Unable to deserialize");
                cqbdVarE2.A("throwable", serializableExtra);
                cqbdVarE2.r();
            }
            th = null;
        }
        Bundle bundleExtra = intent.getBundleExtra("psd_map");
        if (bundleExtra == null || bundleExtra.size() == 0) {
            ekgpVarC = null;
            emgo emgoVarF = ((clgq) this.c.b()).f(intent, "report_issue_event_type", 3);
            if (th != null) {
                cqbd cqbdVarC = a.c();
                cqbdVarC.I("Messages automatically detected an error. User tapped notification, launching feedback:");
                cqbdVarC.s(th);
            }
            clgq clgqVar = (clgq) this.c.b();
            emgmVarB = emgm.b(emgoVarF.d);
            if (emgmVarB == null) {
                emgmVarB = emgm.UNKNOWN_ISSUE_TYPE;
            }
            eiju eijuVarE = clgqVar.e(emgmVarB, th, ekgpVarC);
            eijuVarE.getClass();
            eika.l(eijuVarE, new clgx(this, emgoVarF), eoqg.a);
        } else {
            ekgi ekgiVar = new ekgi();
            for (String str : bundleExtra.keySet()) {
                String string = bundleExtra.getString(str);
                if (string != null) {
                    ekgiVar.i(str, string);
                }
            }
            ekgpVarC = ekgiVar.c();
            if (ekgpVarC.isEmpty()) {
            }
            emgo emgoVarF2 = ((clgq) this.c.b()).f(intent, "report_issue_event_type", 3);
            if (th != null) {
            }
            clgq clgqVar2 = (clgq) this.c.b();
            emgmVarB = emgm.b(emgoVarF2.d);
            if (emgmVarB == null) {
            }
            eiju eijuVarE2 = clgqVar2.e(emgmVarB, th, ekgpVarC);
            eijuVarE2.getClass();
            eika.l(eijuVarE2, new clgx(this, emgoVarF2), eoqg.a);
        }
        return eijx.e(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    public final String d() {
        return "Bugle.Broadcast.ReportIssue.Latency";
    }
}
