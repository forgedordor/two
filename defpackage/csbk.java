package defpackage;

import android.content.Context;
import android.telephony.SmsManager;
import java.util.ArrayList;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csbk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/carrier/CarrierMessageSender");
    private static final cczi b = cdag.h(cdag.b, "carrier_spam_report_send_via_rcs_enabled", false);
    private final Context c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csbk(Context context, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7) {
        context.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        this.c = context;
        this.d = fcsuVar;
        this.e = fcsuVar2;
        this.f = fcsuVar3;
        this.g = fcsuVar4;
        this.h = fcsuVar5;
        this.i = fcsuVar6;
        this.j = fcsuVar7;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bb A[Catch: all -> 0x00fb, TryCatch #2 {all -> 0x00fb, blocks: (B:37:0x00b7, B:39:0x00bb, B:41:0x00da, B:43:0x00df, B:45:0x00e5, B:40:0x00cd), top: B:55:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00cd A[Catch: all -> 0x00fb, TryCatch #2 {all -> 0x00fb, blocks: (B:37:0x00b7, B:39:0x00bb, B:41:0x00da, B:43:0x00df, B:45:0x00e5, B:40:0x00cd), top: B:55:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00df A[Catch: all -> 0x00fb, TryCatch #2 {all -> 0x00fb, blocks: (B:37:0x00b7, B:39:0x00bb, B:41:0x00da, B:43:0x00df, B:45:0x00e5, B:40:0x00cd), top: B:55:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, String str2, int i, int i2, fcxy fcxyVar) throws Throwable {
        csbi csbiVar;
        int i3;
        Throwable th;
        SmsManager smsManagerCreateForSubscriptionId;
        String str3 = str;
        String str4 = str2;
        int i4 = i2;
        if (fcxyVar instanceof csbi) {
            csbiVar = (csbi) fcxyVar;
            int i5 = csbiVar.e;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                csbiVar.e = i5 - Integer.MIN_VALUE;
            } else {
                csbiVar = new csbi(this, fcxyVar);
            }
        }
        Object objB = csbiVar.c;
        Object obj = fcyl.a;
        int i6 = csbiVar.e;
        if (i6 == 0) {
            fctl.b(objB);
            i3 = 3;
            if (i != 3) {
                i3 = i;
            } else if (((Boolean) b.e()).booleanValue() && ((dggw) this.j.b()).w(i4)) {
                try {
                    csbiVar.f = str3;
                    csbiVar.g = str4;
                    csbiVar.a = 3;
                    csbiVar.b = i4;
                    csbiVar.e = 1;
                    objB = b(str3, str4, i4, csbiVar);
                    if (objB == obj) {
                        return obj;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleSpam");
                    ((ekrd) ((ekrd) ekrwVarJ).g(th).h("com/google/android/apps/messaging/shared/util/spam/carrier/CarrierMessageSender", "sendMessage", 75, "CarrierMessageSender.kt")).q("CarrierMessageSender: failed to send report via RCS, retrying with SMS");
                    String str5 = str4;
                    if (craf.e) {
                    }
                    SmsManager smsManager = smsManagerCreateForSubscriptionId;
                    if (!craf.d) {
                    }
                    ArrayList<String> arrayListDivideMessage = smsManager.divideMessage(str3);
                    arrayListDivideMessage.getClass();
                    smsManager.getClass();
                    str5.getClass();
                    smsManager.sendMultipartTextMessage(str5, smscAddress, arrayListDivideMessage, null, null);
                    return fctx.a;
                }
            }
            String str52 = str4;
            if (craf.e) {
                Object systemService = this.c.getSystemService((Class<Object>) SmsManager.class);
                systemService.getClass();
                smsManagerCreateForSubscriptionId = (SmsManager) systemService;
            } else {
                smsManagerCreateForSubscriptionId = ((SmsManager) this.c.getSystemService(SmsManager.class)).createForSubscriptionId(i4);
                smsManagerCreateForSubscriptionId.getClass();
            }
            SmsManager smsManager2 = smsManagerCreateForSubscriptionId;
            String smscAddress = !craf.d ? smsManager2.getSmscAddress() : null;
            ArrayList<String> arrayListDivideMessage2 = smsManager2.divideMessage(str3);
            arrayListDivideMessage2.getClass();
            smsManager2.getClass();
            str52.getClass();
            smsManager2.sendMultipartTextMessage(str52, smscAddress, arrayListDivideMessage2, null, null);
            return fctx.a;
        }
        if (i6 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i7 = csbiVar.b;
        int i8 = csbiVar.a;
        String str6 = csbiVar.g;
        String str7 = csbiVar.f;
        try {
            fctl.b(objB);
            i3 = i8;
            str4 = str6;
            i4 = i7;
            str3 = str7;
        } catch (Throwable th3) {
            th = th3;
            i3 = i8;
            str4 = str6;
            i4 = i7;
            str3 = str7;
            ekrw ekrwVarJ2 = a.j();
            ekrwVarJ2.X(eksq.a, "BugleSpam");
            ((ekrd) ((ekrd) ekrwVarJ2).g(th).h("com/google/android/apps/messaging/shared/util/spam/carrier/CarrierMessageSender", "sendMessage", 75, "CarrierMessageSender.kt")).q("CarrierMessageSender: failed to send report via RCS, retrying with SMS");
            String str522 = str4;
            try {
                if (craf.e) {
                }
                SmsManager smsManager22 = smsManagerCreateForSubscriptionId;
                if (!craf.d) {
                }
                ArrayList<String> arrayListDivideMessage22 = smsManager22.divideMessage(str3);
                arrayListDivideMessage22.getClass();
                smsManager22.getClass();
                str522.getClass();
                smsManager22.sendMultipartTextMessage(str522, smscAddress, arrayListDivideMessage22, null, null);
            } catch (Throwable th4) {
                ekrw ekrwVarJ3 = a.j();
                ekrwVarJ3.X(eksq.a, "BugleSpam");
                ((ekrd) ((ekrd) ekrwVarJ3).g(th4).h("com/google/android/apps/messaging/shared/util/spam/carrier/CarrierMessageSender", "sendMessage", 85, "CarrierMessageSender.kt")).r("CarrierMessageSender: failed to send report via SMS, message had protocol: %d", i3);
            }
            return fctx.a;
        }
        if (((Boolean) objB).booleanValue()) {
            return fctx.a;
        }
        String str5222 = str4;
        if (craf.e) {
        }
        SmsManager smsManager222 = smsManagerCreateForSubscriptionId;
        if (!craf.d) {
        }
        ArrayList<String> arrayListDivideMessage222 = smsManager222.divideMessage(str3);
        arrayListDivideMessage222.getClass();
        smsManager222.getClass();
        str5222.getClass();
        smsManager222.sendMultipartTextMessage(str5222, smscAddress, arrayListDivideMessage222, null, null);
        return fctx.a;
    }

    /* JADX DEBUG: Class process forced to load method for inline: aubu.a(aubs):aubt */
    /* JADX DEBUG: Class process forced to load method for inline: auhr.a(auhp):auhq */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, String str2, int i, fcxy fcxyVar) throws Throwable {
        csbj csbjVar;
        if (fcxyVar instanceof csbj) {
            csbjVar = (csbj) fcxyVar;
            int i2 = csbjVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                csbjVar.c = i2 - Integer.MIN_VALUE;
            } else {
                csbjVar = new csbj(this, fcxyVar);
            }
        }
        Object objC = csbjVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = csbjVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            basd basdVarA = ((auau) this.d.b()).a();
            aubs aubsVar = (aubs) aubt.a.createBuilder();
            aubsVar.getClass();
            Object objFM = new atal().fH().fM(efne.e);
            objFM.getClass();
            aubu.c((aubx) objFM, aubsVar);
            aubu.b(evqs.A(str), aubsVar);
            fcsu fcsuVar = this.h;
            aubt aubtVarA = aubu.a(aubsVar);
            asrg asrgVarB = ((asrh) fcsuVar.b()).b(str2);
            auhh auhhVarA = auhg.a((auhe) auhf.a.createBuilder());
            auhhVarA.b(basdVarA.f());
            auhp auhpVar = (auhp) auhq.a.createBuilder();
            auhpVar.getClass();
            auhhVarA.d(auhr.a(auhpVar));
            atau atauVar = (atau) this.f.b();
            Object objFM2 = atauVar.fM(cqdr.a());
            objFM2.getClass();
            auhhVarA.e((auib) objFM2);
            auhf auhfVarA = auhhVarA.a();
            aufs aufsVar = (aufs) aufx.a.createBuilder();
            aufsVar.getClass();
            aufy.c(aufw.CONTROL, aufsVar);
            aufy.b(aufu.NORMAL, aufsVar);
            aufsVar.copyOnWrite();
            aufx aufxVar = (aufx) aufsVar.instance;
            aufxVar.b |= 8;
            aufxVar.f = false;
            fcsu fcsuVar2 = this.i;
            aufx aufxVarA = aufy.a(aufsVar);
            aubq aubqVarA = ((chtk) fcsuVar2.b()).a(i);
            if (aubqVarA == null) {
                return false;
            }
            eiju eijuVarE = ((cmnp) this.e.b()).e(basdVarA, aubtVarA, eyga.a, asrgVarB, auhfVarA, aufxVarA, aubqVarA);
            csbjVar.c = 1;
            objC = fdxs.c(eijuVarE, csbjVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        Set setD = fcwm.d(aubk.PENDING, aubk.OK);
        aubl aublVar = ((augz) objC).c;
        if (aublVar == null) {
            aublVar = aubl.a;
        }
        aubk aubkVarB = aubk.b(aublVar.c);
        if (aubkVarB == null) {
            aubkVarB = aubk.UNKNOWN_STATUS;
        }
        return Boolean.valueOf(setD.contains(aubkVarB));
    }
}
