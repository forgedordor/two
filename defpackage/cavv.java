package defpackage;

import android.net.Uri;
import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cavv {
    public final fcsu a;
    public final fcsu b;
    public final fcsu c;
    private final fcsu d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cavv(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        this.a = fcsuVar;
        this.b = fcsuVar2;
        this.c = fcsuVar3;
        this.d = fcsuVar5;
        this.e = fcsuVar6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r14v13 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v5, types: [com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r17v1, types: [chvp] */
    /* JADX WARN: Type inference failed for: r18v0, types: [com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData] */
    /* JADX WARN: Type inference failed for: r1v49, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v15, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(MessageCoreData messageCoreData, Uri uri, String str, fcxy fcxyVar) throws Throwable {
        cavu cavuVar;
        MessageCoreData messageCoreData2;
        Object obj;
        String str2;
        Object dggrVar;
        Object obj2;
        String str3;
        Object obj3;
        Object obj4;
        String str4;
        Object obj5;
        dggr dggrVar2;
        final ?? r14;
        long jLongValue;
        Object objAd;
        dggr dggrVar3;
        alqm alqmVar;
        String str5;
        MessageCoreData messageCoreData3;
        cbcw cbcwVarI;
        if (fcxyVar instanceof cavu) {
            cavuVar = (cavu) fcxyVar;
            int i = cavuVar.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                cavuVar.i = i - Integer.MIN_VALUE;
            } else {
                cavuVar = new cavu(this, fcxyVar);
            }
        }
        Object obj6 = cavuVar.g;
        fcyl fcylVar = fcyl.a;
        int i2 = cavuVar.i;
        if (i2 == 0) {
            fctl.b(obj6);
            messageCoreData2 = messageCoreData;
            cavuVar.a = messageCoreData2;
            obj = uri;
            cavuVar.b = obj;
            str2 = str;
            cavuVar.j = str2;
            cavuVar.i = 1;
            chtu chtuVar = (chtu) this.e.b();
            aubq aubqVarW = messageCoreData2.w();
            aubqVarW.getClass();
            dggrVar = new dggr(chtuVar.a(aubqVarW));
            if (dggrVar != fcylVar) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                Object obj7 = cavuVar.d;
                Object obj8 = cavuVar.c;
                dggr dggrVar4 = cavuVar.k;
                str4 = cavuVar.j;
                Object obj9 = cavuVar.b;
                Object obj10 = cavuVar.a;
                fctl.b(obj6);
                obj2 = obj8;
                dggrVar2 = dggrVar4;
                obj5 = obj9;
                obj3 = obj7;
                obj4 = obj6;
                str3 = "com/google/android/apps/messaging/shared/datamodel/workhandlers/RcsToTelephonySyncHandler$RcsToTelephonySyncHandlerInternal";
                r14 = obj10;
                String str6 = str4;
                jLongValue = ((Number) obj4).longValue();
                alqm alqmVar2 = (alqm) r14.ah().orElseThrow();
                cavuVar.a = r14;
                cavuVar.b = obj5;
                cavuVar.j = str6;
                cavuVar.k = dggrVar2;
                cavuVar.c = obj2;
                cavuVar.d = obj3;
                cavuVar.e = alqmVar2;
                cavuVar.f = jLongValue;
                cavuVar.i = 3;
                botb botbVarE = botm.e();
                botbVarE.A("getConversationDataFromDatabase");
                dggr dggrVar5 = dggrVar2;
                botbVarE.c(botm.c.ab);
                botbVarE.i(new Function() { // from class: cavt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj11) {
                        botl botlVar = (botl) obj11;
                        botlVar.r(r14.A());
                        return botlVar;
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                objAd = ((bojh) botbVarE.b().m()).ad();
                if (objAd != fcylVar) {
                    dggrVar3 = dggrVar5;
                    alqmVar = alqmVar2;
                    str5 = str6;
                    messageCoreData3 = r14;
                    if (obj2.d(obj3, jLongValue, alqmVar, (String) objAd, dggrVar3.a) != null) {
                    }
                }
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj6);
                return obj6;
            }
            jLongValue = cavuVar.f;
            ?? r4 = cavuVar.e;
            obj3 = cavuVar.d;
            obj2 = cavuVar.c;
            dggr dggrVar6 = cavuVar.k;
            str5 = cavuVar.j;
            obj5 = cavuVar.b;
            ?? r1 = cavuVar.a;
            fctl.b(obj6);
            alqmVar = r4;
            dggrVar3 = dggrVar6;
            messageCoreData3 = r1;
            objAd = obj6;
            str3 = "com/google/android/apps/messaging/shared/datamodel/workhandlers/RcsToTelephonySyncHandler$RcsToTelephonySyncHandlerInternal";
            if (obj2.d(obj3, jLongValue, alqmVar, (String) objAd, dggrVar3.a) != null) {
                ekrw ekrwVarJ = cavw.a.j();
                ekrwVarJ.X(eksq.a, "BugleFileTransfer");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(cqnc.b, messageCoreData3.C());
                ekrdVar.X(cqnc.f, messageCoreData3.F());
                ((ekrd) ekrdVar.h(str3, "updateIncomingRcsFileTransferInTelephony", 187, "RcsToTelephonySyncHandler.kt")).q("Failed to update incoming RCS file transfer message in Telephony DB");
                return cbcw.m();
            }
            String str7 = str3;
            ekrg ekrgVar = cavw.a;
            ekrw ekrwVarH = ekrgVar.h();
            ekrz ekrzVar = eksq.a;
            ekrwVarH.X(ekrzVar, "BugleFileTransfer");
            ekrd ekrdVar2 = (ekrd) ekrwVarH;
            ekrz ekrzVar2 = cqnc.b;
            ekrdVar2.X(ekrzVar2, messageCoreData3.C());
            ekrz ekrzVar3 = cqnc.f;
            ekrdVar2.X(ekrzVar3, messageCoreData3.F());
            ((ekrd) ekrdVar2.h(str7, "updateIncomingRcsFileTransferInTelephony", 194, "RcsToTelephonySyncHandler.kt")).q("Updated incoming RCS file transfer message in Telephony DB");
            cavuVar.a = null;
            cavuVar.b = null;
            cavuVar.j = null;
            cavuVar.k = null;
            cavuVar.c = null;
            cavuVar.d = null;
            cavuVar.e = null;
            cavuVar.i = 4;
            if (((chvp) this.a.b()).c(messageCoreData3, (Uri) obj5, str5) == null) {
                ekrw ekrwVarJ2 = ekrgVar.j();
                ekrwVarJ2.X(ekrzVar, "BugleFileTransfer");
                ekrd ekrdVar3 = (ekrd) ekrwVarJ2;
                ekrdVar3.X(ekrzVar2, messageCoreData3.C());
                ekrdVar3.X(ekrzVar3, messageCoreData3.F());
                ((ekrd) ekrdVar3.h(str7, "storeAttachmentInTelephony", 213, "RcsToTelephonySyncHandler.kt")).q("Failed to store attachment in Telephony DB");
                cbcwVarI = cbcw.m();
            } else {
                ekrw ekrwVarH2 = ekrgVar.h();
                ekrwVarH2.X(ekrzVar, "BugleFileTransfer");
                ekrd ekrdVar4 = (ekrd) ekrwVarH2;
                ekrdVar4.X(ekrzVar2, messageCoreData3.C());
                ekrdVar4.X(ekrzVar3, messageCoreData3.F());
                ((ekrd) ekrdVar4.h(str7, "storeAttachmentInTelephony", 220, "RcsToTelephonySyncHandler.kt")).q("Stored attachment in Telephony DB");
                cbcwVarI = cbcw.i();
            }
            return cbcwVarI == fcylVar ? fcylVar : cbcwVarI;
        }
        String str8 = cavuVar.j;
        obj = cavuVar.b;
        ?? r5 = cavuVar.a;
        fctl.b(obj6);
        str2 = str8;
        messageCoreData2 = r5;
        dggrVar = obj6;
        dggr dggrVar7 = (dggr) dggrVar;
        if (dggrVar7 == null) {
            ekrw ekrwVarJ3 = cavw.a.j();
            ekrwVarJ3.X(eksq.a, "BugleFileTransfer");
            ekrd ekrdVar5 = (ekrd) ekrwVarJ3;
            ekrdVar5.X(cqnc.b, messageCoreData2.C());
            ekrdVar5.X(cqnc.f, messageCoreData2.F());
            ((ekrd) ekrdVar5.h("com/google/android/apps/messaging/shared/datamodel/workhandlers/RcsToTelephonySyncHandler$RcsToTelephonySyncHandlerInternal", "updateIncomingRcsFileTransferInTelephony", 167, "RcsToTelephonySyncHandler.kt")).q("Failed to get subId for message");
            return cbcw.l(new IllegalStateException("Failed to get subId for message"));
        }
        obj2 = (chvp) this.a.b();
        cavuVar.a = messageCoreData2;
        cavuVar.b = obj;
        cavuVar.j = str2;
        cavuVar.k = dggrVar7;
        cavuVar.c = obj2;
        cavuVar.d = messageCoreData2;
        cavuVar.i = 2;
        str3 = "com/google/android/apps/messaging/shared/datamodel/workhandlers/RcsToTelephonySyncHandler$RcsToTelephonySyncHandlerInternal";
        Long l = new Long(((avmr) this.d.b()).a(messageCoreData2.A()).a());
        if (l != fcylVar) {
            obj3 = messageCoreData2;
            obj4 = l;
            str4 = str2;
            obj5 = obj;
            dggrVar2 = dggrVar7;
            r14 = obj3;
            String str62 = str4;
            jLongValue = ((Number) obj4).longValue();
            alqm alqmVar22 = (alqm) r14.ah().orElseThrow();
            cavuVar.a = r14;
            cavuVar.b = obj5;
            cavuVar.j = str62;
            cavuVar.k = dggrVar2;
            cavuVar.c = obj2;
            cavuVar.d = obj3;
            cavuVar.e = alqmVar22;
            cavuVar.f = jLongValue;
            cavuVar.i = 3;
            botb botbVarE2 = botm.e();
            botbVarE2.A("getConversationDataFromDatabase");
            dggr dggrVar52 = dggrVar2;
            botbVarE2.c(botm.c.ab);
            botbVarE2.i(new Function() { // from class: cavt
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj11) {
                    botl botlVar = (botl) obj11;
                    botlVar.r(r14.A());
                    return botlVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            objAd = ((bojh) botbVarE2.b().m()).ad();
            if (objAd != fcylVar) {
            }
        }
    }
}
