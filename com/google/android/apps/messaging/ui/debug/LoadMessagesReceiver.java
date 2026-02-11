package com.google.android.apps.messaging.ui.debug;

import android.content.Context;
import android.content.Intent;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import defpackage.aofa;
import defpackage.auvw;
import defpackage.auxw;
import defpackage.bvdz;
import defpackage.ceah;
import defpackage.cmqf;
import defpackage.cmqj;
import defpackage.cogw;
import defpackage.cqbh;
import defpackage.cqca;
import defpackage.cxsp;
import defpackage.cxtg;
import defpackage.cxtr;
import defpackage.cxts;
import defpackage.cxtt;
import defpackage.cxtu;
import defpackage.cxtv;
import defpackage.cxtw;
import defpackage.cxtx;
import defpackage.cxty;
import defpackage.cxtz;
import defpackage.cxua;
import defpackage.eicg;
import defpackage.eieh;
import defpackage.eigp;
import defpackage.eiju;
import defpackage.eijx;
import defpackage.ekgb;
import defpackage.ekrd;
import defpackage.ekrg;
import defpackage.ekrw;
import defpackage.eksq;
import defpackage.enqq;
import defpackage.eygg;
import defpackage.fcsu;
import defpackage.fctl;
import defpackage.fctx;
import defpackage.fcxy;
import defpackage.fcyh;
import defpackage.fcyi;
import defpackage.fcyl;
import defpackage.fdap;
import defpackage.fdau;
import defpackage.fdbq;
import defpackage.fdci;
import defpackage.fdin;
import defpackage.fdjx;
import defpackage.fdjz;
import defpackage.fdpn;
import defpackage.fdpr;
import defpackage.fdqt;
import defpackage.fdtm;
import defpackage.fdui;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class LoadMessagesReceiver extends cxtg {
    public static final fdap a = new fdap() { // from class: cxtm
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) {
            Intent intent = (Intent) obj;
            intent.getClass();
            return Integer.valueOf(intent.getIntExtra("num_messages", 1000));
        }
    };
    public static final fdap b = new fdap() { // from class: cxtn
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdap
        public final Object invoke(Object obj) {
            Intent intent = (Intent) obj;
            intent.getClass();
            return Integer.valueOf(intent.getIntExtra("messages_offset", 0));
        }
    };
    public static final fdau c = new fdau() { // from class: cxto
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.fdau
        public final Object a(Object obj, Object obj2, Object obj3) {
            Intent intent = (Intent) obj;
            Context context = (Context) obj2;
            String str = (String) obj3;
            intent.getClass();
            context.getClass();
            str.getClass();
            String stringExtra = intent.getStringExtra("file_name");
            return stringExtra != null ? new File(stringExtra) : new File(context.getDataDir(), str);
        }
    };
    public static final ekrg d = ekrg.c("com/google/android/apps/messaging/ui/debug/LoadMessagesReceiver");
    public fcsu e;
    public fcsu f;
    public fcsu g;
    public fcsu h;
    public fcsu i;
    public eygg j;
    public eygg k;
    public fcsu l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    protected final int a() {
        return 18;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    public final eieh b() {
        fcsu fcsuVar = this.e;
        if (fcsuVar == null) {
            fdbq.c("traceCreation");
            fcsuVar = null;
        }
        return ((eigp) fcsuVar.b()).a("LoadMessagesReceiver Receive broadcast");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    public final eiju c(Context context, Intent intent) {
        context.getClass();
        intent.getClass();
        if (fdbq.f(intent.getAction(), "com.google.android.apps.messaging.load_messages")) {
            boolean booleanExtra = intent.getBooleanExtra("load_data_from_file", true);
            Object objA = c.a(intent, context, "messages.csv");
            int iIntValue = ((Number) a.invoke(intent)).intValue();
            int iIntValue2 = ((Number) b.invoke(intent)).intValue();
            boolean booleanExtra2 = intent.getBooleanExtra("sync_bugle_db_after_load", true);
            ekrw ekrwVarH = d.h();
            ekrwVarH.X(eksq.a, "BugleDiagnostics");
            File file = (File) objA;
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/ui/debug/LoadMessagesReceiver", "processBroadcast", 110, "LoadMessagesReceiver.kt")).K("Loading messages from csv file. loadDataFromFile=%s, filename=%s, numMessages=%s, offset=%s, syncBugleDbAfterLoad=%s", Boolean.valueOf(booleanExtra), file.getAbsolutePath(), Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Boolean.valueOf(booleanExtra2));
            fcsu fcsuVar = this.g;
            if (fcsuVar == null) {
                fdbq.c("backgroundScope");
                fcsuVar = null;
            }
            Object objB = fcsuVar.b();
            objB.getClass();
            q("LoadMessages", auvw.c((fdjx) objB, fcyi.a, fdjz.a, new cxua(booleanExtra, this, file, iIntValue, iIntValue2, booleanExtra2, context, null)));
        }
        eiju eijuVarE = eijx.e(null);
        eijuVarE.getClass();
        return eijuVarE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cldb
    public final String d() {
        return "";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eygg f() {
        eygg eyggVar = this.j;
        if (eyggVar != null) {
            return eyggVar;
        }
        fdbq.c("mmsSmsThreadIdResolver");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eygg g() {
        eygg eyggVar = this.k;
        if (eyggVar != null) {
            return eyggVar;
        }
        fdbq.c("syncManager");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00bc, code lost:
    
        if (defpackage.fdpy.a(r1, r6) == r7) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(File file, int i, int i2, boolean z, fcxy fcxyVar) throws Throwable {
        cxtt cxttVar;
        boolean z2;
        if (fcxyVar instanceof cxtt) {
            cxttVar = (cxtt) fcxyVar;
            int i3 = cxttVar.d;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cxttVar.d = i3 - Integer.MIN_VALUE;
            } else {
                cxttVar = new cxtt(this, fcxyVar);
            }
        }
        cxtt cxttVar2 = cxttVar;
        Object objA = cxttVar2.b;
        fcyl fcylVar = fcyl.a;
        int i4 = cxttVar2.d;
        if (i4 == 0) {
            fctl.b(objA);
            ((cmqf) g().b()).q(false);
            Object objB = k().b();
            objB.getClass();
            fcyh fcyhVarA = eicg.a((fcyh) objB);
            cxts cxtsVar = new cxts(null, file, i2, i);
            cxttVar2.a = z;
            cxttVar2.d = 1;
            objA = fdin.a(fcyhVarA, cxtsVar, cxttVar2);
            if (objA != fcylVar) {
                z2 = z;
            }
            return fcylVar;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            return fctx.a;
        }
        z2 = cxttVar2.a;
        fctl.b(objA);
        fdqt fdqtVar = new fdqt(new fdtm(fdpn.a(new fdui(new auxw(new fdui(new cxtr(new fdpr((List) objA), null, this)), null)), 2, 2), new cxtu(this, null)), new cxtv(this, ((cogw) l().b()).a(), z2, null));
        cxttVar2.d = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v4, resolved type: ceah */
    /* JADX DEBUG: Multi-variable search result rejected for r12v5, resolved type: ceah */
    /* JADX DEBUG: Multi-variable search result rejected for r12v8, resolved type: ceah */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(int i, Context context, boolean z, fcxy fcxyVar) throws Throwable {
        cxtx cxtxVar;
        fdci fdciVar;
        Object obj;
        int i2;
        boolean z2;
        ceah ceahVarA;
        if (fcxyVar instanceof cxtx) {
            cxtxVar = (cxtx) fcxyVar;
            int i3 = cxtxVar.f;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cxtxVar.f = i3 - Integer.MIN_VALUE;
            } else {
                cxtxVar = new cxtx(this, fcxyVar);
            }
        }
        Object objA = cxtxVar.d;
        fcyl fcylVar = fcyl.a;
        int i4 = cxtxVar.f;
        fcsu fcsuVar = null;
        if (i4 == 0) {
            fctl.b(objA);
            ((cmqf) g().b()).q(false);
            fdciVar = new fdci();
            fdciVar.a = "6504475459";
            Object objB = k().b();
            objB.getClass();
            fcyh fcyhVarA = eicg.a((fcyh) objB);
            cxtw cxtwVar = new cxtw(null, this, fdciVar);
            cxtxVar.b = context;
            cxtxVar.g = fdciVar;
            cxtxVar.a = i;
            cxtxVar.c = z;
            cxtxVar.f = 1;
            objA = fdin.a(fcyhVarA, cxtwVar, cxtxVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            obj = context;
            i2 = i;
            z2 = z;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z2 = cxtxVar.c;
            i2 = cxtxVar.a;
            fdciVar = cxtxVar.g;
            obj = cxtxVar.b;
            fctl.b(objA);
        }
        long jLongValue = ((Number) objA).longValue();
        if (i2 > 0) {
            int i5 = 1;
            while (true) {
                fcsu fcsuVar2 = this.l;
                if (fcsuVar2 == null) {
                    fdbq.c("fakeMessageGenerator");
                    fcsuVar2 = fcsuVar;
                }
                cxsp cxspVar = (cxsp) fcsuVar2.b();
                String str = (String) fdciVar.a;
                MessageCoreData messageCoreDataH = cxspVar.b.h(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI, "123", aofa.b("1234"), new ConversationIdType(99L), false, 100, null, "transactionId", 129, null, true, true, 123L, 0, 0L, 0L, 0L, null, bvdz.VERIFICATION_NA, 0L);
                messageCoreDataH.aM(cxspVar.c.i("first message"));
                Context context2 = (Context) obj;
                messageCoreDataH.aM(cxspVar.c(cxsp.b(context2, R.drawable.boew_promo_illustration), "image", "image/jpg"));
                messageCoreDataH.aM(cxspVar.c(cxsp.b(context2, R.raw.audio_end), "video", "video/mp4"));
                messageCoreDataH.aM(cxspVar.c(cxsp.b(context2, R.raw.message_sent), "audio", "audio/mp4"));
                try {
                    ceahVarA = cxspVar.d.a((Context) obj, messageCoreDataH, -1);
                } catch (cqbh e) {
                    cqca.h("Bugle", e, "PduUtils.makePduBody");
                    ceahVarA = fcsuVar;
                }
                cmqj cmqjVar = (cmqj) cxspVar.e.b();
                List arrayList = new ArrayList(ekgb.r(str));
                ceahVarA.getClass();
                int i6 = i5;
                cmqjVar.W(context2, arrayList, messageCoreDataH, ceahVarA, jLongValue, -1, str, -1L);
                if (i6 == i2) {
                    break;
                }
                i5 = i6 + 1;
                fcsuVar = null;
            }
        }
        if (z2) {
            ((cmqf) g().b()).q(true);
            ((cmqf) g().b()).k(enqq.FAKE_MESSAGE_GENERATOR);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(String str, String str2, fcxy fcxyVar) throws Throwable {
        cxtz cxtzVar;
        String str3;
        String str4;
        if (fcxyVar instanceof cxtz) {
            cxtzVar = (cxtz) fcxyVar;
            int i = cxtzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cxtzVar.c = i - Integer.MIN_VALUE;
            } else {
                cxtzVar = new cxtz(this, fcxyVar);
            }
        }
        Object objA = cxtzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cxtzVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            Object objB = k().b();
            objB.getClass();
            fcyh fcyhVarA = eicg.a((fcyh) objB);
            cxty cxtyVar = new cxty(null, this, str);
            cxtzVar.d = str;
            cxtzVar.e = str2;
            cxtzVar.c = 1;
            objA = fdin.a(fcyhVarA, cxtyVar, cxtzVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            str3 = str;
            str4 = str2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str5 = cxtzVar.e;
            String str6 = cxtzVar.d;
            fctl.b(objA);
            str4 = str5;
            str3 = str6;
        }
        return cxsp.a(str3, str4, ((cogw) l().b()).f().toEpochMilli(), ((Number) objA).longValue(), -1L, false, true, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fcsu k() {
        fcsu fcsuVar = this.h;
        if (fcsuVar != null) {
            return fcsuVar;
        }
        fdbq.c("backgroundContext");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fcsu l() {
        fcsu fcsuVar = this.f;
        if (fcsuVar != null) {
            return fcsuVar;
        }
        fdbq.c("clock");
        return null;
    }
}
