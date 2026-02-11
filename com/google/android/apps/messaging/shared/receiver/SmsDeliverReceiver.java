package com.google.android.apps.messaging.shared.receiver;

import android.content.Context;
import android.content.Intent;
import android.provider.Telephony;
import android.telephony.SmsMessage;
import com.google.android.apps.messaging.R;
import defpackage.a;
import defpackage.ains;
import defpackage.apsz;
import defpackage.arrc;
import defpackage.arrd;
import defpackage.bayc;
import defpackage.baye;
import defpackage.claa;
import defpackage.cley;
import defpackage.cmoq;
import defpackage.cqbd;
import defpackage.cqce;
import defpackage.cqdr;
import defpackage.cqjo;
import defpackage.cqjy;
import defpackage.cqti;
import defpackage.crny;
import defpackage.eieh;
import defpackage.eieu;
import defpackage.eigp;
import defpackage.eiiy;
import defpackage.ekrd;
import defpackage.ekrw;
import defpackage.eksq;
import defpackage.fcsu;
import defpackage.fczl;
import defpackage.fhaz;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class SmsDeliverReceiver extends claa {
    private static final cqce m = cqce.g("Bugle", "SmsDeliverReceiver");
    public fcsu a;
    public fcsu b;
    public fcsu c;
    public fcsu d;
    public fcsu e;
    public fcsu f;
    public fcsu g;
    public fcsu h;
    public fcsu i;
    public fcsu j;
    public fcsu k;
    public fcsu l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    protected final int a() {
        return 8;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    public final eieh b() {
        return ((eigp) this.e.b()).c("SmsDeliverReceiver Receive broadcast", "com/google/android/apps/messaging/shared/receiver/SmsDeliverReceiver", "beginRootTrace", 69);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    public final String d() {
        return "Bugle.Broadcast.SmsDeliver.Latency";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.clca
    protected final String f() {
        return "Bugle.Broadcast.ForegroundService.SmsDeliver.Latency";
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01cd A[Catch: all -> 0x01d8, TRY_LEAVE, TryCatch #5 {all -> 0x01d8, blocks: (B:3:0x000a, B:5:0x0012, B:8:0x0016, B:9:0x0023, B:16:0x0044, B:19:0x0049, B:22:0x0069, B:39:0x00c9, B:41:0x00de, B:43:0x00f5, B:45:0x0138, B:47:0x0144, B:48:0x0157, B:55:0x018e, B:64:0x019b, B:65:0x019e, B:67:0x01a0, B:42:0x00ef, B:24:0x0077, B:38:0x00c5, B:73:0x01c9, B:74:0x01cc, B:75:0x01cd, B:12:0x002b, B:13:0x003a, B:25:0x0098, B:26:0x00a4, B:28:0x00aa, B:30:0x00b7, B:36:0x00c1, B:37:0x00c4, B:34:0x00bf, B:29:0x00b4, B:71:0x01c7), top: B:95:0x000a, inners: #2, #4, #7, #8 }] */
    @Override // defpackage.clca
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(Context context, Intent intent) {
        SmsMessage[] smsMessageArr;
        int length;
        eieu eieuVarK = eiiy.k("SmsDeliverReceiver.doInBackground");
        try {
            SmsMessage[] messagesFromIntent = Telephony.Sms.Intents.getMessagesFromIntent(intent);
            if (messagesFromIntent != null && (length = messagesFromIntent.length) > 0) {
                ((ains) this.c.b()).e("Bugle.Sms.Parts.Per.Received.Intent.Count", length);
                try {
                    messagesFromIntent[0].isReplace();
                    smsMessageArr = messagesFromIntent;
                } catch (NullPointerException e) {
                    cqbd cqbdVarB = m.b();
                    cqbdVarB.I("getMessagesFromIntent: NPE inside SmsMessage");
                    cqbdVarB.s(e);
                }
                if (smsMessageArr != null || smsMessageArr.length <= 0) {
                    m.n("processReceivedSms: null or zero message");
                } else {
                    cqce cqceVar = m;
                    cqceVar.p("Received sms");
                    cqceVar.l("SMS receiving START");
                    fhaz fhazVar = fhaz.a;
                    if (((arrc) this.i.b()).a() || ((arrd) this.j.b()).a()) {
                        long longExtra = intent.getLongExtra("messageId", 0L);
                        fhaz fhazVarA = cqdr.a();
                        bayc baycVar = (bayc) this.l.b();
                        fhazVarA.getClass();
                        eieu eieuVarH = eiiy.h("OnSmsMessageReceivedCompositeListener.onMessageReceived");
                        try {
                            for (baye bayeVar : (Set) baycVar.a.b()) {
                                eieu eieuVarC = bayeVar.c();
                                try {
                                    bayeVar.l(longExtra, fhazVarA);
                                    fczl.a(eieuVarC, null);
                                } catch (Throwable th) {
                                    try {
                                        throw th;
                                    } catch (Throwable th2) {
                                        fczl.a(eieuVarC, th);
                                        throw th2;
                                    }
                                }
                            }
                            fczl.a(eieuVarH, null);
                            fhazVar = fhazVarA;
                        } finally {
                        }
                    }
                    int intExtra = intent.getIntExtra("errorCode", 0);
                    int iA = ((crny) this.b.b()).h(((apsz) this.h.b()).a() ? ((cqti) this.g.b()).c(intent).orElse(-1) : intent.getIntExtra("subscription", -1)).a();
                    long longExtra2 = intent.getLongExtra("messageId", 0L);
                    cqbd cqbdVarC = cqceVar.c();
                    cqbdVarC.w(longExtra2);
                    cqbdVarC.r();
                    ((cley) this.a.b()).a(this, context, iA, intExtra, smsMessageArr, longExtra2, fhazVar);
                    cmoq cmoqVar = (cmoq) this.d.b();
                    if (cmoqVar.c.q() && cmoqVar.e(R.string.dump_sms_pref_key, R.bool.dump_sms_pref_default)) {
                        cqjy cqjyVar = (cqjy) this.f.b();
                        long timestampMillis = smsMessageArr[0].getTimestampMillis();
                        context.getClass();
                        try {
                            File fileA = cqjyVar.a(a.u(timestampMillis, "smsdump-"), true, context);
                            try {
                                DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(fileA));
                                try {
                                    dataOutputStream.writeInt(0);
                                    dataOutputStream.writeInt(smsMessageArr.length);
                                    for (SmsMessage smsMessage : smsMessageArr) {
                                        byte[] pdu = smsMessage.getPdu();
                                        int length2 = pdu.length;
                                        dataOutputStream.writeInt(length2);
                                        dataOutputStream.write(pdu, 0, length2);
                                    }
                                    dataOutputStream.flush();
                                    fczl.a(dataOutputStream, null);
                                } finally {
                                }
                            } finally {
                                cqjo.a(fileA);
                            }
                        } catch (IOException e2) {
                            ekrw ekrwVarI = cqjy.a.i();
                            ekrwVarI.X(eksq.a, "Bugle");
                            ((ekrd) ((ekrd) ekrwVarI).g(e2).h("com/google/android/apps/messaging/shared/util/debug/DebugFileUtils", "dumpSms", 240, "DebugFileUtils.kt")).q("dumpSms:");
                        }
                    }
                }
                eieuVarK.close();
            }
            m.n("Received SMS intent could not be parsed");
            smsMessageArr = null;
            if (smsMessageArr != null) {
                m.n("processReceivedSms: null or zero message");
            }
            eieuVarK.close();
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.clca
    public final boolean i(Intent intent) {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.clca
    protected final String k(Context context, Intent intent) {
        return context.getString(R.string.incoming_message_foreground_notification_text);
    }
}
