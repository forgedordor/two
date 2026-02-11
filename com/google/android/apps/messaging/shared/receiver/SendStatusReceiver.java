package com.google.android.apps.messaging.shared.receiver;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.SmsMessage;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.datamodel.action.ProcessDeliveryReportAction;
import com.google.android.apps.messaging.shared.datamodel.action.ProcessDownloadedMmsAction;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequest;
import defpackage.ajfo;
import defpackage.ajhd;
import defpackage.alrj;
import defpackage.axun;
import defpackage.axut;
import defpackage.aypy;
import defpackage.bary;
import defpackage.cczi;
import defpackage.ckzy;
import defpackage.cmqj;
import defpackage.cmvy;
import defpackage.cogw;
import defpackage.cqbd;
import defpackage.cqca;
import defpackage.cqce;
import defpackage.cqjy;
import defpackage.cqmz;
import defpackage.dqsn;
import defpackage.eieh;
import defpackage.eieu;
import defpackage.eigp;
import defpackage.eiiy;
import defpackage.ejwk;
import defpackage.fcsu;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class SendStatusReceiver extends ckzy {
    private static final cqce i = cqce.g("Bugle", "SendStatusReceiver");
    public fcsu a;
    public fcsu b;
    public fcsu c;
    public fcsu d;
    public fcsu e;
    public fcsu f;
    public fcsu g;
    public fcsu h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    protected final int a() {
        return 18;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    public final eieh b() {
        return ((eigp) this.e.b()).c("SendStatusReceiver Receive broadcast", "com/google/android/apps/messaging/shared/receiver/SendStatusReceiver", "beginRootTrace", 90);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    public final String d() {
        return "Bugle.Broadcast.SendStatus.Latency";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.clca
    public final String f() {
        return "Bugle.Broadcast.ForegroundService.SendStatus.Latency";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00f5 A[Catch: all -> 0x0272, TryCatch #0 {all -> 0x0272, blocks: (B:8:0x006b, B:11:0x009d, B:14:0x00ab, B:16:0x00b4, B:25:0x011e, B:18:0x00d2, B:20:0x00f5, B:21:0x0109, B:26:0x013e, B:28:0x014a, B:29:0x0170, B:31:0x0178, B:32:0x0195, B:34:0x019d, B:51:0x01e5, B:52:0x01ee, B:54:0x01f8, B:55:0x01fe, B:57:0x021d, B:59:0x0267, B:37:0x01af, B:39:0x01b5, B:43:0x01c1, B:49:0x01df, B:40:0x01ba), top: B:72:0x0044, inners: #3 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x011a  */
    @Override // defpackage.clca
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(Context context, Intent intent) throws Throwable {
        eieu eieuVar;
        int i2;
        int i3;
        eieu eieuVarK = eiiy.k("SendStatusReceiver.processBroadcast");
        try {
            String action = intent.getAction();
            int i4 = 0;
            int intExtra = intent.getIntExtra("resultCode", 0);
            long longExtra = intent.getLongExtra("messageId", 0L);
            cqce cqceVar = i;
            cqbd cqbdVarC = cqceVar.c();
            cqbdVarC.I("processBroadcast.");
            cqbdVarC.A(GroupManagementRequest.ACTION_TAG, action);
            cqbdVarC.y("resultCode", intExtra);
            cqbdVarC.w(longExtra);
            cqbdVarC.r();
            try {
                if ("com.google.android.apps.messaging.shared.receiver.SendStatusReceiver.MESSAGE_SENT".equals(action)) {
                    ((ajfo) this.f.b()).e(ajfo.c);
                    Uri uri = (Uri) intent.getParcelableExtra(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI);
                    int intExtra2 = intent.getIntExtra("errorCode", -1);
                    int intExtra3 = intent.getIntExtra("partCnt", 1);
                    int intExtra4 = intent.getIntExtra("partId", -1);
                    eieuVar = eieuVarK;
                    int intExtra5 = intent.getIntExtra("subId", -1);
                    String stringExtra = intent.getStringExtra("destination");
                    String stringExtra2 = intent.getStringExtra("format");
                    Boolean bool = (Boolean) intent.getSerializableExtra("ims");
                    ((alrj) this.h.b()).u(ejwk.b(stringExtra), intExtra5);
                    if (intExtra != -1) {
                        cqbd cqbdVarB = cqceVar.b();
                        cqbdVarB.I("failure in sending message part.");
                        cqbdVarB.y("partId", intExtra4);
                        cqbdVarB.y("partCount", intExtra3);
                        cqbdVarB.y("resultCode", intExtra);
                        cqbdVarB.y("errorCode", intExtra2);
                        cqbdVarB.A("messageUri", uri);
                        cqbdVarB.w(longExtra);
                        cqbdVarB.r();
                        if (intExtra2 == -1) {
                            cqbd cqbdVarA = cqceVar.a();
                            cqbdVarA.I("intent extras:\n");
                            cqbdVarA.I(cqca.a(intent));
                            cqbdVarA.r();
                            intExtra2 = -1;
                        }
                        if (((cqjy) this.g.b()).n) {
                            i2 = intExtra;
                            i3 = intExtra2;
                        } else {
                            i3 = -1;
                            i2 = 1;
                        }
                        ((aypy) this.c.b()).g(bary.b(intent.getStringExtra("message_id")), uri, i2, i3, intExtra5, intExtra3, stringExtra2, bool).q(this);
                    } else if (((cqjy) this.g.b()).n) {
                        intExtra = -1;
                        cqbd cqbdVarB2 = cqceVar.b();
                        cqbdVarB2.I("failure in sending message part.");
                        cqbdVarB2.y("partId", intExtra4);
                        cqbdVarB2.y("partCount", intExtra3);
                        cqbdVarB2.y("resultCode", intExtra);
                        cqbdVarB2.y("errorCode", intExtra2);
                        cqbdVarB2.A("messageUri", uri);
                        cqbdVarB2.w(longExtra);
                        cqbdVarB2.r();
                        if (intExtra2 == -1) {
                        }
                        if (((cqjy) this.g.b()).n) {
                        }
                        ((aypy) this.c.b()).g(bary.b(intent.getStringExtra("message_id")), uri, i2, i3, intExtra5, intExtra3, stringExtra2, bool).q(this);
                    } else {
                        if (cqca.q("Bugle", 2)) {
                            cqbd cqbdVarD = cqceVar.d();
                            cqbdVarD.I("received sent result.");
                            cqbdVarD.y("partId", intExtra4);
                            cqbdVarD.y("partCount", intExtra3);
                            cqbdVarD.y("resultCode", -1);
                            cqbdVarD.A("messageUri", uri);
                            cqbdVarD.r();
                        }
                        i3 = intExtra2;
                        i2 = -1;
                        ((aypy) this.c.b()).g(bary.b(intent.getStringExtra("message_id")), uri, i2, i3, intExtra5, intExtra3, stringExtra2, bool).q(this);
                    }
                } else {
                    eieuVar = eieuVarK;
                    if ("com.google.android.apps.messaging.shared.receiver.SendStatusReceiver.MMS_SENT".equals(action)) {
                        ((ajfo) this.f.b()).e(ajfo.d);
                        ((aypy) this.c.b()).b(intExtra, intent.getData(), intent.getExtras()).q(this);
                    } else if ("com.google.android.apps.messaging.shared.receiver.SendStatusReceiver.MMS_DOWNLOADED".equals(action)) {
                        axut axutVar = (axut) this.b.b();
                        Bundle extras = intent.getExtras();
                        extras.getClass();
                        new ProcessDownloadedMmsAction(axutVar.a, axutVar.b, intExtra, extras).q(this);
                    } else if ("com.google.android.apps.messaging.shared.receiver.SendStatusReceiver.MESSAGE_DELIVERED".equals(action)) {
                        byte[] byteArrayExtra = intent.getByteArrayExtra("pdu");
                        Integer numValueOf = null;
                        if (byteArrayExtra != null) {
                            String stringExtra3 = intent.getStringExtra("format");
                            SmsMessage smsMessageCreateFromPdu = stringExtra3 != null ? SmsMessage.createFromPdu(byteArrayExtra, stringExtra3) : SmsMessage.createFromPdu(byteArrayExtra);
                            if (smsMessageCreateFromPdu != null) {
                                int status = smsMessageCreateFromPdu.getStatus();
                                if (!((Boolean) ((cczi) cmvy.b.get()).e()).booleanValue() || status != 131072) {
                                    i4 = status;
                                }
                                numValueOf = Integer.valueOf(i4);
                            }
                        }
                        if (numValueOf == null) {
                            cqceVar.n("empty report message");
                        } else {
                            Uri uri2 = (Uri) intent.getParcelableExtra(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI);
                            try {
                                if (uri2 == null) {
                                    cqceVar.n("smsMessageUri is null");
                                } else {
                                    cqbd cqbdVarA2 = cqceVar.a();
                                    cqbdVarA2.I("processing SMS delivery report.");
                                    cqbdVarA2.A("smsMessageUri", uri2);
                                    cqbdVarA2.A("status", numValueOf);
                                    cqbdVarA2.w(longExtra);
                                    cqbdVarA2.r();
                                    if (cqmz.t(uri2)) {
                                        axun axunVar = (axun) this.a.b();
                                        int iIntValue = numValueOf.intValue();
                                        cogw cogwVar = (cogw) axunVar.b.b();
                                        cogwVar.getClass();
                                        cmqj cmqjVar = (cmqj) axunVar.c.b();
                                        cmqjVar.getClass();
                                        ajhd ajhdVar = (ajhd) axunVar.d.b();
                                        ajhdVar.getClass();
                                        dqsn dqsnVar = (dqsn) axunVar.e.b();
                                        dqsnVar.getClass();
                                        new ProcessDeliveryReportAction(axunVar.a, cogwVar, cmqjVar, ajhdVar, dqsnVar, uri2, iIntValue).q(this);
                                    }
                                }
                            } catch (NullPointerException unused) {
                                i.n("NPE inside SmsMessage");
                            }
                        }
                    }
                }
                eieuVar.close();
            } catch (Throwable th) {
                th = th;
                Throwable th2 = th;
                try {
                    eieuVar.close();
                    throw th2;
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                    throw th2;
                }
            }
        } catch (Throwable th4) {
            th = th4;
            eieuVar = eieuVarK;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.clca
    public final boolean h(Context context, Intent intent) {
        intent.putExtra("resultCode", getResultCode());
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.clca
    public final boolean i(Intent intent) {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    @Override // defpackage.clca
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final String k(Context context, Intent intent) {
        char c;
        String action = intent.getAction();
        if (action == null) {
            return null;
        }
        switch (action.hashCode()) {
            case -1366403072:
                if (!action.equals("com.google.android.apps.messaging.shared.receiver.SendStatusReceiver.MESSAGE_SENT")) {
                    c = 65535;
                    break;
                } else {
                    c = 0;
                    break;
                }
            case -1070391116:
                if (action.equals("com.google.android.apps.messaging.shared.receiver.SendStatusReceiver.MMS_SENT")) {
                    c = 1;
                    break;
                }
                break;
            case -246885565:
                if (action.equals("com.google.android.apps.messaging.shared.receiver.SendStatusReceiver.MMS_DOWNLOADED")) {
                    c = 3;
                    break;
                }
                break;
            case 1022419196:
                if (action.equals("com.google.android.apps.messaging.shared.receiver.SendStatusReceiver.MESSAGE_DELIVERED")) {
                    c = 2;
                    break;
                }
                break;
        }
        if (c == 0 || c == 1) {
            return context.getString(R.string.outgoing_message_foreground_notification_text);
        }
        if (c == 2) {
            return context.getString(R.string.delivered_message_foreground_notification_text);
        }
        if (c != 3) {
            return null;
        }
        return context.getString(R.string.downloaded_mms_foreground_notification_text);
    }
}
