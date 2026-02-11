package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.MessageIdType;
import j$.time.Instant;
import j$.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csby {
    public final Context d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final fcsu j;
    public final fcsu k;
    public final fcsu l;
    public final fdjx m;
    private final fcsu r;
    private final fcsu s;
    private final fcsu t;
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/carrier/CarrierSpamReporter");
    private static final cczv n = cdag.m(cdag.b, "carrier_spam_reporter_send_bystander_destination", true);
    private static final cczv o = cdag.m(cdag.b, "carrier_spam_reporter_truncate_timestamps_to_nearest_hour", false);
    public static final ejxr b = cdag.x("spam_send_772x_report");
    private static final cczi p = cdag.g(cdag.b, "carrier_spam_reporter_normalized_destination_772x", "7726");
    private static final ejxr q = cdag.x("spam_use_carrier_config_for_772x");
    public static final cczi c = cdag.m(cdag.b, "carrier_spam_reporter_disable_v1_reporting", false);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csby(Context context, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fdjx fdjxVar) {
        context.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        fcsuVar11.getClass();
        fdjxVar.getClass();
        this.d = context;
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.r = fcsuVar3;
        this.g = fcsuVar4;
        this.h = fcsuVar5;
        this.i = fcsuVar6;
        this.j = fcsuVar7;
        this.k = fcsuVar8;
        this.l = fcsuVar9;
        this.s = fcsuVar10;
        this.t = fcsuVar11;
        this.m = fdjxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, String str2, MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        csbr csbrVar;
        if (fcxyVar instanceof csbr) {
            csbrVar = (csbr) fcxyVar;
            int i = csbrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csbrVar.c = i - Integer.MIN_VALUE;
            } else {
                csbrVar = new csbr(this, fcxyVar);
            }
        }
        Object objC = csbrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csbrVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (fdbq.f(messageCoreData.aB(), str)) {
                return str2;
            }
            String strAB = messageCoreData.aB();
            if (strAB == null || fdgn.H(strAB)) {
                return null;
            }
            csqi csqiVar = (csqi) this.r.b();
            cspo cspoVar = new cspo(strAB);
            csbrVar.c = 1;
            objC = csqiVar.c(cspoVar, csbrVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        csoc csocVar = (csoc) objC;
        if (csocVar == null) {
            return null;
        }
        String strF = csocVar.f();
        if (((Boolean) n.e()).booleanValue()) {
            return strF;
        }
        int i3 = elcz.a;
        return elcx.a.c(strF, fdfy.a).toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0193 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x00a2 -> B:23:0x00b1). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(List list, String str, String str2, String str3, fcxy fcxyVar) throws Throwable {
        csbs csbsVar;
        ArrayList arrayList;
        csbs csbsVar2;
        Iterator it;
        String str4;
        String str5;
        String str6;
        int i;
        csby csbyVar = this;
        if (fcxyVar instanceof csbs) {
            csbsVar = (csbs) fcxyVar;
            int i2 = csbsVar.f;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                csbsVar.f = i2 - Integer.MIN_VALUE;
            } else {
                csbsVar = new csbs(csbyVar, fcxyVar);
            }
        }
        Object obj = csbsVar.d;
        fcyl fcylVar = fcyl.a;
        int i3 = csbsVar.f;
        int i4 = 1;
        if (i3 == 0) {
            fctl.b(obj);
            arrayList = new ArrayList();
            csbsVar2 = csbsVar;
            it = list.iterator();
            str4 = str;
            str5 = str2;
            str6 = str3;
            if (!it.hasNext()) {
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str7 = csbsVar.j;
            Object obj2 = csbsVar.c;
            Object obj3 = csbsVar.b;
            Object obj4 = csbsVar.a;
            String str8 = csbsVar.i;
            String str9 = csbsVar.h;
            String str10 = csbsVar.g;
            fctl.b(obj);
            String str11 = str8;
            ArrayList arrayList2 = obj4;
            Iterator it2 = obj3;
            csbs csbsVar3 = csbsVar;
            str5 = str9;
            MessageCoreData messageCoreData = obj2;
            String str12 = (String) obj;
            if (str12 != null) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/util/spam/carrier/CarrierSpamReporter", "getSpamReports", 424, "CarrierSpamReporter.kt")).t("Failed to get destination for participantId %s", messageCoreData.aB());
            } else {
                String string = UUID.randomUUID().toString();
                string.getClass();
                String strG = a.g(cpge.b(csbyVar.d), "Google/Messages/");
                int iD = messageCoreData.d();
                String str13 = iD == 0 ? "sms" : iD == i4 ? "mms" : iD != 3 ? null : "rcs";
                if (str13 != null) {
                    String strAA = ((Boolean) crtr.P.e()).booleanValue() ? messageCoreData.aA() : messageCoreData.as();
                    if (strAA == null || strAA.length() == 0) {
                        if (le.w(messageCoreData.am())) {
                            strAA = "";
                        } else {
                            strAA = "Content-Type: " + messageCoreData.am() + ";";
                        }
                    }
                    i = 1;
                    String strK = new esyd().k(new csbn(string, strG, str12, str11, true != fdbq.f(str12, str5) ? "legit" : "spam", new csbo(str13, str7, strAA)));
                    strK.getClass();
                    MessageIdType messageIdTypeC = messageCoreData.C();
                    messageIdTypeC.getClass();
                    arrayList2.add(new csbp(strK, messageIdTypeC, messageCoreData.d()));
                }
                i4 = i;
                csbsVar2 = csbsVar3;
                it = it2;
                arrayList = arrayList2;
                str4 = str10;
                str6 = str11;
                csbyVar = this;
                if (!it.hasNext()) {
                    return arrayList;
                }
                MessageCoreData messageCoreData2 = (MessageCoreData) it.next();
                Instant instantOfEpochMilli = Instant.ofEpochMilli(messageCoreData2.o());
                if (((Boolean) o.e()).booleanValue()) {
                    instantOfEpochMilli = instantOfEpochMilli.truncatedTo(ChronoUnit.HOURS);
                }
                String string2 = instantOfEpochMilli.toString();
                string2.getClass();
                csbsVar2.g = str4;
                csbsVar2.h = str5;
                csbsVar2.i = str6;
                csbsVar2.a = arrayList;
                csbsVar2.b = it;
                csbsVar2.c = messageCoreData2;
                csbsVar2.j = string2;
                csbsVar2.f = i4;
                Object objA = csbyVar.a(str4, str5, messageCoreData2, csbsVar2);
                if (objA == fcylVar) {
                    return fcylVar;
                }
                str10 = str4;
                obj = objA;
                Iterator it3 = it;
                csbsVar3 = csbsVar2;
                messageCoreData = messageCoreData2;
                arrayList2 = arrayList;
                it2 = it3;
                str11 = str6;
                str7 = string2;
                String str122 = (String) obj;
                if (str122 != null) {
                }
            }
            i = i4;
            i4 = i;
            csbsVar2 = csbsVar3;
            it = it2;
            arrayList = arrayList2;
            str4 = str10;
            str6 = str11;
            csbyVar = this;
            if (!it.hasNext()) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, fcxy fcxyVar) throws Throwable {
        csbt csbtVar;
        if (fcxyVar instanceof csbt) {
            csbtVar = (csbt) fcxyVar;
            int i = csbtVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csbtVar.c = i - Integer.MIN_VALUE;
            } else {
                csbtVar = new csbt(this, fcxyVar);
            }
        }
        Object objC = csbtVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csbtVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            csqi csqiVar = (csqi) this.r.b();
            cspo cspoVar = new cspo(str);
            csbtVar.c = 1;
            objC = csqiVar.c(cspoVar, csbtVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        csoc csocVar = (csoc) objC;
        if (csocVar != null) {
            return csocVar.f();
        }
        ekrw ekrwVarJ = a.j();
        ekrwVarJ.X(eksq.a, "BugleSpam");
        ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/util/spam/carrier/CarrierSpamReporter", "getSpammerDestination", 367, "CarrierSpamReporter.kt")).q("CarrierSpamReporter: failed to report spammer, couldn't find existing participant");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r14v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v26, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0169  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01a3 A[LOOP:0: B:62:0x019d->B:64:0x01a3, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(String str, List list, fcxy fcxyVar) throws Throwable {
        csbw csbwVar;
        axcy axcyVarE;
        csbq csbqVar;
        int i;
        String str2;
        Object objC;
        String str3;
        List list2;
        String str4;
        String str5;
        int i2;
        List list3;
        List list4;
        Iterator it;
        if (fcxyVar instanceof csbw) {
            csbwVar = (csbw) fcxyVar;
            int i3 = csbwVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                csbwVar.e = i3 - Integer.MIN_VALUE;
            } else {
                csbwVar = new csbw(this, fcxyVar);
            }
        }
        csbw csbwVar2 = csbwVar;
        Object objB = csbwVar2.c;
        Object obj = fcyl.a;
        int i4 = csbwVar2.e;
        if (i4 == 0) {
            fctl.b(objB);
            if (str.length() <= 0) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            if (list.isEmpty()) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            SelfIdentityId selfIdentityIdV = ((MessageCoreData) fcva.S(list)).v();
            if (selfIdentityIdV == null || (axcyVarE = ((bbdl) this.k.b()).e(selfIdentityIdV)) == null) {
                csbqVar = null;
            } else {
                int iE = axcyVarE.e();
                alqm alqmVar = (alqm) fdct.b(axcyVarE.b());
                csbqVar = new csbq(iE, alqmVar != null ? alqmVar.l() : null);
            }
            if (csbqVar != null) {
                boolean zBooleanValue = ((Boolean) ((cczi) q.get()).e()).booleanValue();
                i = csbqVar.a;
                String strI = zBooleanValue ? ((cmum) this.t.b()).a(i).i() : (String) p.e();
                if (strI == null || fdgn.H(strI)) {
                    ekrw ekrwVarH = a.h();
                    ekrwVarH.X(eksq.a, "BugleSpam");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/util/spam/carrier/CarrierSpamReporter", "getCarrierSpamReportingDestination", 352, "CarrierSpamReporter.kt")).q("CarrierSpamReporter: no valid spam reporting destination.");
                    strI = null;
                }
                if (strI != null && !fdgn.H(strI)) {
                    str2 = csbqVar.b;
                    csbwVar2.f = str;
                    csbwVar2.a = list;
                    csbwVar2.g = str2;
                    csbwVar2.h = strI;
                    csbwVar2.b = i;
                    csbwVar2.e = 1;
                    objC = c(str, csbwVar2);
                    if (objC != obj) {
                        String str6 = strI;
                        str3 = str;
                        list2 = list;
                        str4 = str6;
                    }
                    return obj;
                }
            }
            return fctx.a;
        }
        if (i4 != 1) {
            if (i4 != 2) {
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = csbwVar2.a;
                str5 = csbwVar2.f;
                fctl.b(objB);
                list4 = obj2;
                ekrw ekrwVarH2 = a.h();
                ekrwVarH2.X(eksq.a, "BugleSpam");
                ekrd ekrdVar = (ekrd) ekrwVarH2;
                ekrz ekrzVar = new ekrz("message_ids", List.class, false, false);
                ArrayList arrayList = new ArrayList(fcva.p(list4, 10));
                it = list4.iterator();
                while (it.hasNext()) {
                    arrayList.add(((csbp) it.next()).b);
                }
                ekrdVar.X(ekrzVar, arrayList);
                ekrdVar.X(cqnc.H, str5);
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/util/spam/carrier/CarrierSpamReporter", "reportSpam", 334, "CarrierSpamReporter.kt")).q("CarrierSpamReporter: forwarding reported spam message(s) to carrier");
                return fctx.a;
            }
            i2 = csbwVar2.b;
            str5 = csbwVar2.f;
            fctl.b(objB);
            list3 = (List) objB;
            if (!list3.isEmpty()) {
                ekrw ekrwVarH3 = a.h();
                ekrwVarH3.X(eksq.a, "BugleSpam");
                ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/util/spam/carrier/CarrierSpamReporter", "reportSpam", 320, "CarrierSpamReporter.kt")).q("CarrierSpamReporter: found no messages to report");
                return fctx.a;
            }
            csbwVar2.f = str5;
            csbwVar2.a = list3;
            csbwVar2.e = 3;
            if (e(str5, i2, list3, csbwVar2) != obj) {
                list4 = list3;
                ekrw ekrwVarH22 = a.h();
                ekrwVarH22.X(eksq.a, "BugleSpam");
                ekrd ekrdVar2 = (ekrd) ekrwVarH22;
                ekrz ekrzVar2 = new ekrz("message_ids", List.class, false, false);
                ArrayList arrayList2 = new ArrayList(fcva.p(list4, 10));
                it = list4.iterator();
                while (it.hasNext()) {
                }
                ekrdVar2.X(ekrzVar2, arrayList2);
                ekrdVar2.X(cqnc.H, str5);
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/util/spam/carrier/CarrierSpamReporter", "reportSpam", 334, "CarrierSpamReporter.kt")).q("CarrierSpamReporter: forwarding reported spam message(s) to carrier");
                return fctx.a;
            }
            return obj;
        }
        int i5 = csbwVar2.b;
        String str7 = csbwVar2.h;
        String str8 = csbwVar2.g;
        Object obj3 = csbwVar2.a;
        String str9 = csbwVar2.f;
        fctl.b(objB);
        i = i5;
        list2 = obj3;
        str4 = str7;
        str2 = str8;
        objC = objB;
        str3 = str9;
        String str10 = (String) objC;
        if (str10 != null) {
            csbwVar2.f = str4;
            csbwVar2.a = null;
            csbwVar2.g = null;
            csbwVar2.h = null;
            csbwVar2.b = i;
            csbwVar2.e = 2;
            objB = b(list2, str3, str10, str2, csbwVar2);
            if (objB != obj) {
                str5 = str4;
                i2 = i;
                list3 = (List) objB;
                if (!list3.isEmpty()) {
                }
            }
            return obj;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(String str, int i, List list, fcxy fcxyVar) throws Throwable {
        csbx csbxVar;
        String str2;
        int i2;
        Iterator it;
        if (fcxyVar instanceof csbx) {
            csbxVar = (csbx) fcxyVar;
            int i3 = csbxVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                csbxVar.e = i3 - Integer.MIN_VALUE;
            } else {
                csbxVar = new csbx(this, fcxyVar);
            }
        }
        csbx csbxVar2 = csbxVar;
        Object obj = csbxVar2.c;
        fcyl fcylVar = fcyl.a;
        int i4 = csbxVar2.e;
        if (i4 == 0) {
            fctl.b(obj);
            str2 = str;
            i2 = i;
            it = list.iterator();
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i5 = csbxVar2.b;
            Object obj2 = csbxVar2.a;
            String str3 = csbxVar2.f;
            fctl.b(obj);
            i2 = i5;
            str2 = str3;
            it = obj2;
        }
        while (it.hasNext()) {
            csbp csbpVar = (csbp) it.next();
            csbxVar2.f = str2;
            csbxVar2.a = it;
            csbxVar2.b = i2;
            csbxVar2.e = 1;
            Object objA = ((csbk) this.s.b()).a(csbpVar.a, str2, csbpVar.c, i2, csbxVar2);
            if (objA != fcylVar) {
                objA = fctx.a;
            }
            if (objA == fcylVar) {
                return fcylVar;
            }
        }
        return fctx.a;
    }
}
