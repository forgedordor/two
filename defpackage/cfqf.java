package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.MessageId;
import com.google.android.rcs.client.messaging.data.AutoValue_MessageReceipt;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfqf implements cfpx {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/net/handler/reflectedmessage/ReflectedReadReceiptDelegate");
    private final fcsu b;
    private final fctc c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfqf(fcsu fcsuVar) {
        fcsuVar.getClass();
        this.b = fcsuVar;
        this.c = fctd.a(new fdae() { // from class: cfqc
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return new efnk(new dflp() { // from class: cfqb
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.dflp
                    public final boolean a() {
                        return true;
                    }
                });
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void c(String str, int i) {
        ((cfra) this.b.b()).p(str, emfy.BASIC_MESSAGE, emfv.READ_RECEIPT, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v20, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Override // defpackage.cfpx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(cfpw cfpwVar, cfpm cfpmVar, fcxy fcxyVar) throws Throwable {
        cfqe cfqeVar;
        String str;
        String str2;
        cfpw cfpwVar2;
        alza alzaVar;
        cfpw cfpwVar3;
        eiju eijuVarW;
        cfpw cfpwVar4 = cfpwVar;
        if (fcxyVar instanceof cfqe) {
            cfqeVar = (cfqe) fcxyVar;
            int i = cfqeVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfqeVar.d = i - Integer.MIN_VALUE;
            } else {
                cfqeVar = new cfqe(this, fcxyVar);
            }
        }
        cfqe cfqeVar2 = cfqeVar;
        Object obj = cfqeVar2.b;
        Object obj2 = fcyl.a;
        int i2 = cfqeVar2.d;
        if (i2 == 0) {
            fctl.b(obj);
            if (!((Boolean) cbpz.f.e()).booleanValue()) {
                c(cfpwVar4.a, 2);
                throw new cfpt("Reflect read receipt feature is not enabled.");
            }
            ekrg ekrgVar = a;
            ekrw ekrwVarH = ekrgVar.h();
            ekrwVarH.X(eksq.a, "BugleDittoRcs");
            ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/net/handler/reflectedmessage/ReflectedReadReceiptDelegate", "handleReflectedMessage", 42, "ReflectedReadReceiptDelegate.kt");
            String str3 = cfpwVar4.a;
            ekrdVar.t("Handing read receipt. rcsMessageId= %s.", str3);
            evqs evqsVar = cfpwVar4.e;
            try {
                String str4 = ((AutoValue_MessageReceipt) ((efnk) this.c.a()).a(cfra.l("message", "imdn+xml", evqsVar))).b;
                if (str4.length() == 0) {
                    c(cfpwVar4.a, 16);
                    throw new cfpt("Read receipt referenceRcsId cannot be empty.");
                }
                ekrw ekrwVarH2 = ekrgVar.h();
                ekrwVarH2.X(eksq.a, "BugleDittoRcs");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/net/handler/reflectedmessage/ReflectedReadReceiptDelegate", "handleReflectedMessage", 57, "ReflectedReadReceiptDelegate.kt")).t("Read receipt referenceRcsId= %s.", str4);
                cfra cfraVar = (cfra) this.b.b();
                ezol ezolVar = cfpwVar4.c;
                String str5 = cfpwVar4.a;
                emfv emfvVar = emfv.READ_RECEIPT;
                cfqeVar2.e = cfpwVar4;
                cfqeVar2.f = str4;
                cfqeVar2.d = 1;
                str = "ReflectedReadReceiptDelegate.kt";
                Object objM = cfra.m(cfraVar, ezolVar, str5, null, emfvVar, cfqeVar2, 4);
                if (objM != obj2) {
                    str2 = str4;
                    obj = objM;
                }
                return obj2;
            } catch (efoc e) {
                c(str3, 17);
                throw new cfpt("Deserialize messageReceipt failed", e);
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cfpwVar3 = cfqeVar2.e;
                try {
                    fctl.b(obj);
                    ((cfra) this.b.b()).k(cfpwVar3.a, emfy.BASIC_MESSAGE, emfv.READ_RECEIPT);
                    return fctx.a;
                } catch (Exception e2) {
                    e = e2;
                    c(cfpwVar3.a, 8);
                    throw new cfpt("Import message read failed.", e);
                }
            }
            Object obj3 = cfqeVar2.a;
            str2 = cfqeVar2.f;
            cfpwVar2 = cfqeVar2.e;
            fctl.b(obj);
            str = "ReflectedReadReceiptDelegate.kt";
            alzaVar = obj3;
            MessageId messageId = (MessageId) obj;
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleDittoRcs");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/net/handler/reflectedmessage/ReflectedReadReceiptDelegate", "handleReflectedMessage", 71, str)).D("found message: messageId=%s by referenceRcsId= %s", messageId, str2);
            try {
                eijuVarW = alzaVar.W(messageId);
                eijuVarW.getClass();
                cfqeVar2.e = cfpwVar2;
                cfqeVar2.f = null;
                cfqeVar2.a = null;
                cfqeVar2.d = 3;
                if (fdxs.c(eijuVarW, cfqeVar2) != obj2) {
                    cfpwVar3 = cfpwVar2;
                    ((cfra) this.b.b()).k(cfpwVar3.a, emfy.BASIC_MESSAGE, emfv.READ_RECEIPT);
                    return fctx.a;
                }
                return obj2;
            } catch (Exception e3) {
                e = e3;
                cfpwVar3 = cfpwVar2;
                c(cfpwVar3.a, 8);
                throw new cfpt("Import message read failed.", e);
            }
        }
        String str6 = cfqeVar2.f;
        cfpw cfpwVar5 = cfqeVar2.e;
        fctl.b(obj);
        str2 = str6;
        cfpwVar4 = cfpwVar5;
        str = "ReflectedReadReceiptDelegate.kt";
        alza alzaVar2 = (alza) obj;
        cfqeVar2.e = cfpwVar4;
        cfqeVar2.f = str2;
        cfqeVar2.a = alzaVar2;
        cfqeVar2.d = 2;
        Object objB = b(alzaVar2, str2, cfpwVar4.a, cfqeVar2);
        if (objB != obj2) {
            cfpwVar2 = cfpwVar4;
            alzaVar = alzaVar2;
            obj = objB;
            MessageId messageId2 = (MessageId) obj;
            ekrw ekrwVarE2 = a.e();
            ekrwVarE2.X(eksq.a, "BugleDittoRcs");
            ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/net/handler/reflectedmessage/ReflectedReadReceiptDelegate", "handleReflectedMessage", 71, str)).D("found message: messageId=%s by referenceRcsId= %s", messageId2, str2);
            eijuVarW = alzaVar.W(messageId2);
            eijuVarW.getClass();
            cfqeVar2.e = cfpwVar2;
            cfqeVar2.f = null;
            cfqeVar2.a = null;
            cfqeVar2.d = 3;
            if (fdxs.c(eijuVarW, cfqeVar2) != obj2) {
            }
        }
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r10v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0084 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00ce -> B:21:0x0059). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(alza alzaVar, String str, String str2, fcxy fcxyVar) throws Throwable {
        cfqd cfqdVar;
        int i;
        alza alzaVar2;
        String str3;
        String str4;
        alza alzaVar3;
        MessageId messageId;
        if (fcxyVar instanceof cfqd) {
            cfqdVar = (cfqd) fcxyVar;
            int i2 = cfqdVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cfqdVar.e = i2 - Integer.MIN_VALUE;
            } else {
                cfqdVar = new cfqd(this, fcxyVar);
            }
        }
        Object objC = cfqdVar.c;
        fcyl fcylVar = fcyl.a;
        int i3 = cfqdVar.e;
        int i4 = 1;
        if (i3 == 0) {
            fctl.b(objC);
            i = 0;
            alzaVar2 = alzaVar;
            str3 = str;
            str4 = str2;
        } else {
            if (i3 == 1) {
                i = cfqdVar.b;
                str4 = cfqdVar.g;
                str3 = cfqdVar.f;
                Object obj = cfqdVar.a;
                try {
                    fctl.b(objC);
                    alzaVar3 = obj;
                    messageId = (MessageId) objC;
                    if (messageId == null) {
                        return messageId;
                    }
                    i += i4;
                    long jPow = (long) Math.pow(i, 2.0d);
                    cczi ccziVar = cbpz.a;
                    long jLongValue = ((Number) cbpz.b.e()).longValue() * jPow;
                    ekrw ekrwVarH = a.h();
                    ekrwVarH.X(eksq.a, "BugleDittoRcs");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/net/handler/reflectedmessage/ReflectedReadReceiptDelegate", "getMessageId", 115, "ReflectedReadReceiptDelegate.kt")).s("reference messageId is null, retry in %d ms", jLongValue);
                    cfqdVar.a = alzaVar3;
                    cfqdVar.f = str3;
                    cfqdVar.g = str4;
                    cfqdVar.b = i;
                    cfqdVar.e = 2;
                    if (fdkj.c(jLongValue, cfqdVar) != fcylVar) {
                        i4 = 1;
                        alzaVar2 = alzaVar3;
                    }
                    return fcylVar;
                } catch (Exception e) {
                    c(str4, 14);
                    throw new cfpt("Find read receipt reference messageId failed.", e);
                }
            }
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = cfqdVar.b;
            str4 = cfqdVar.g;
            str3 = cfqdVar.f;
            Object obj2 = cfqdVar.a;
            fctl.b(objC);
            alzaVar2 = obj2;
        }
        cczi ccziVar2 = cbpz.a;
        if (i >= ((Number) cbpz.a.e()).intValue()) {
            c(str4, 14);
            throw new cfpt(a.a(str3, "Read receipt reference message: ", " does not exist in DB."));
        }
        eiju eijuVarV = alzaVar2.V(str3);
        eijuVarV.getClass();
        cfqdVar.a = alzaVar2;
        cfqdVar.f = str3;
        cfqdVar.g = str4;
        cfqdVar.b = i;
        cfqdVar.e = i4;
        objC = fdxs.c(eijuVarV, cfqdVar);
        alzaVar3 = alzaVar2;
        if (objC != fcylVar) {
            messageId = (MessageId) objC;
            if (messageId == null) {
            }
        }
        return fcylVar;
    }
}
