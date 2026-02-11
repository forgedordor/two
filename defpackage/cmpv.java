package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.util.function.Function$CC;
import java.util.concurrent.Callable;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
@fcsv
/* loaded from: classes8.dex */
public final class cmpv {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/sms/RcsMessageReceiptSenderWrapper");
    public final fdjx a;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final cigh i;
    private final fcsu j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmpv(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, cigh cighVar, fdjx fdjxVar, fcsu fcsuVar7) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fdjxVar.getClass();
        fcsuVar7.getClass();
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = fcsuVar3;
        this.f = fcsuVar4;
        this.g = fcsuVar5;
        this.h = fcsuVar6;
        this.i = cighVar;
        this.a = fdjxVar;
        this.j = fcsuVar7;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void d(MessageCoreData messageCoreData, int i) {
        enxt enxtVar = (enxt) enxu.a.createBuilder();
        enxv enxvVar = (enxv) enxw.a.createBuilder();
        enxvVar.copyOnWrite();
        enxw enxwVar = (enxw) enxvVar.instance;
        enxwVar.e = 1;
        enxwVar.b |= 4;
        enxi enxiVar = enxi.CHAT_API_INVALID_REMOTE_PARTICIPANT;
        enxvVar.copyOnWrite();
        enxw enxwVar2 = (enxw) enxvVar.instance;
        enxwVar2.f = enxiVar.D;
        enxwVar2.b |= 8;
        enxtVar.copyOnWrite();
        enxu enxuVar = (enxu) enxtVar.instance;
        enxw enxwVar3 = (enxw) enxvVar.build();
        enxwVar3.getClass();
        enxuVar.c = enxwVar3;
        enxuVar.b |= 1;
        evsn evsnVarBuild = enxtVar.build();
        evsnVarBuild.getClass();
        ((ajhd) this.e.b()).w(messageCoreData.F(), messageCoreData, i, (enxu) evsnVarBuild, ((asrf) this.f.b()).a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00d0, code lost:
    
        if (r1 == 3) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d7, code lost:
    
        if (r18.h() == 1) goto L35;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(MessageCoreData messageCoreData, fcxy fcxyVar) throws Throwable {
        cmpr cmprVar;
        if (fcxyVar instanceof cmpr) {
            cmprVar = (cmpr) fcxyVar;
            int i = cmprVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmprVar.c = i - Integer.MIN_VALUE;
            } else {
                cmprVar = new cmpr(this, fcxyVar);
            }
        }
        Object objB = cmprVar.a;
        Object obj = fcyl.a;
        int i2 = cmprVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            if (((bbca) this.h.b()).b(messageCoreData.aB()) == null) {
                ekrw ekrwVarJ = b.j();
                ekrwVarJ.X(eksq.a, "BugleDataModel");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(cqnc.f, messageCoreData.F());
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/sms/RcsMessageReceiptSenderWrapper", "sendDeliveryReportForUnpersistedMessage", 143, "RcsMessageReceiptSenderWrapper.kt")).q("Can't find sender.");
                return false;
            }
            basd basdVarF = messageCoreData.F();
            bojh bojhVarR = ((bakt) this.g.b()).r(messageCoreData.A());
            if (bojhVarR == null) {
                ekrw ekrwVarJ2 = b.j();
                ekrwVarJ2.X(eksq.a, "BugleDataModel");
                ekrd ekrdVar2 = (ekrd) ekrwVarJ2;
                ekrdVar2.X(cqnc.f, basdVarF);
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/sms/RcsMessageReceiptSenderWrapper", "sendDeliveryReportForUnpersistedMessage", 157, "RcsMessageReceiptSenderWrapper.kt")).q("Can't find conversation.");
                return false;
            }
            if (bvdi.e(bojhVarR.k())) {
                ekrw ekrwVarJ3 = b.j();
                ekrwVarJ3.X(eksq.a, "BugleDataModel");
                ekrd ekrdVar3 = (ekrd) ekrwVarJ3;
                ekrdVar3.X(cqnc.f, basdVarF);
                ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/sms/RcsMessageReceiptSenderWrapper", "sendDeliveryReportForUnpersistedMessage", 165, "RcsMessageReceiptSenderWrapper.kt")).q("Unexpected conversation type");
                return false;
            }
            bvdx bvdxVarL = messageCoreData.L();
            if (bvdxVarL != null) {
                int iOrdinal = bvdxVarL.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        if (iOrdinal != 2) {
                        }
                        int i3 = messageCoreData.k() == 116 ? 3 : 1;
                        ((ajhd) this.e.b()).u(messageCoreData.F(), messageCoreData, i3, ((asrf) this.f.b()).a(), elny.DUPLICATE_MESSAGE);
                        int iK = bojhVarR.k();
                        cmprVar.c = 1;
                        objB = b(messageCoreData, iK, i3, cmprVar);
                        if (objB == obj) {
                            return obj;
                        }
                    }
                    return false;
                }
            }
            throw new fctg();
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(objB);
        return Boolean.valueOf(((cmpw) objB) == cmpw.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v19, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r11v22, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:39:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r13v11, types: [alqm, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(MessageCoreData messageCoreData, int i, int i2, fcxy fcxyVar) throws Throwable {
        cmpt cmptVar;
        boolean zD;
        asrg asrgVar;
        MessageCoreData messageCoreData2;
        int i3;
        chwo chwoVar;
        if (fcxyVar instanceof cmpt) {
            cmptVar = (cmpt) fcxyVar;
            int i4 = cmptVar.f;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                cmptVar.f = i4 - Integer.MIN_VALUE;
            } else {
                cmptVar = new cmpt(this, fcxyVar);
            }
        }
        Object objC = cmptVar.d;
        Object obj = fcyl.a;
        int i5 = cmptVar.f;
        if (i5 == 0) {
            fctl.b(objC);
            zD = bvdi.d(i);
            cmptVar.a = messageCoreData;
            cmptVar.b = i2;
            cmptVar.c = zD;
            cmptVar.f = 1;
            objC = c(messageCoreData, zD, i2, cmptVar);
            if (objC != obj) {
            }
            return obj;
        }
        if (i5 != 1) {
            if (i5 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i6 = cmptVar.b;
            Object obj2 = cmptVar.a;
            fctl.b(objC);
            i3 = i6;
            messageCoreData2 = obj2;
            objC.getClass();
            chwoVar = (chwo) objC;
            if (!chwoVar.a) {
                return cmpw.a;
            }
            ajhd ajhdVar = (ajhd) this.e.b();
            basd basdVarF = messageCoreData2.F();
            enxu enxuVar = chwoVar.b;
            if (enxuVar == null) {
                enxuVar = enxu.a;
                enxuVar.getClass();
            }
            ajhdVar.w(basdVarF, messageCoreData2, i3, enxuVar, chwoVar.c);
            return cmpw.b;
        }
        boolean z = cmptVar.c;
        i2 = cmptVar.b;
        Object obj3 = cmptVar.a;
        fctl.b(objC);
        zD = z;
        messageCoreData = obj3;
        cmpw cmpwVar = (cmpw) objC;
        if (cmpwVar != cmpw.a) {
            return cmpwVar;
        }
        ekrw ekrwVarE = b.e();
        ekrwVarE.X(eksq.a, "BugleDataModel");
        ekrd ekrdVar = (ekrd) ekrwVarE;
        ekrdVar.X(cqnc.f, messageCoreData.F());
        ekrdVar.X(cqnc.s, messageCoreData.A());
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/sms/RcsMessageReceiptSenderWrapper", "getDestinationForImdn", 270, "RcsMessageReceiptSenderWrapper.kt")).q("Attempt to use senderSendDestination to send report");
        String strI = messageCoreData.ah().get().i(true);
        if (strI == null) {
            strI = "";
        }
        aubq aubqVarA = ((asqx) this.j.b()).a(strI, false);
        aubqVarA.getClass();
        if (zD) {
            asrh asrhVar = (asrh) this.c.b();
            asrgVar = asrh.e(asrhVar.a.b(messageCoreData.A()), aubqVarA);
        } else {
            asrgVar = new asrg(aubqVarA);
        }
        if (i2 != 1 && i2 != 3) {
            throw new IllegalArgumentException(a.g(i2, "Unexpected report type: "));
        }
        eiju eijuVarA = ((cmpq) this.d.b()).a(messageCoreData, asrgVar, i2);
        eijuVarA.getClass();
        cmptVar.a = messageCoreData;
        cmptVar.b = i2;
        cmptVar.f = 2;
        objC = fdxs.c(eijuVarA, cmptVar);
        if (objC != obj) {
            messageCoreData2 = messageCoreData;
            i3 = i2;
            objC.getClass();
            chwoVar = (chwo) objC;
            if (!chwoVar.a) {
            }
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r9v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(MessageCoreData messageCoreData, boolean z, int i, fcxy fcxyVar) throws Throwable {
        cmpu cmpuVar;
        MessageCoreData messageCoreData2;
        if (fcxyVar instanceof cmpu) {
            cmpuVar = (cmpu) fcxyVar;
            int i2 = cmpuVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cmpuVar.e = i2 - Integer.MIN_VALUE;
            } else {
                cmpuVar = new cmpu(this, fcxyVar);
            }
        }
        Object objC = cmpuVar.c;
        fcyl fcylVar = fcyl.a;
        int i3 = cmpuVar.e;
        if (i3 == 0) {
            fctl.b(objC);
            if (messageCoreData.ah().isEmpty()) {
                ekrw ekrwVarJ = b.j();
                ekrwVarJ.X(eksq.a, "BugleDataModel");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.X(cqnc.f, messageCoreData.F());
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/sms/RcsMessageReceiptSenderWrapper", "verifyDestinationAndConversationValid", 214, "RcsMessageReceiptSenderWrapper.kt")).q("Invalid messaging identity");
                d(messageCoreData, i);
                return cmpw.b;
            }
            if (z) {
                cigh cighVar = this.i;
                final ConversationIdType conversationIdTypeA = messageCoreData.A();
                eiju eijuVarG = eijx.g(new Callable() { // from class: cigg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        eksp ekspVar = cigh.a;
                        ecem.b();
                        final ConversationIdType conversationIdType = conversationIdTypeA;
                        Boolean bool = (Boolean) botm.i(conversationIdType, new Function() { // from class: cige
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj) {
                                bojh bojhVar = (bojh) obj;
                                eksp ekspVar2 = cigh.a;
                                if (!ejwk.c(bojhVar.ae()) && !ejwk.c(bojhVar.ad())) {
                                    return true;
                                }
                                ConversationIdType conversationIdType2 = conversationIdType;
                                eksl ekslVar = (eksl) cigh.a.j();
                                ekslVar.X(cqnc.r, conversationIdType2.toString());
                                ekslVar.X(cqnc.N, bojhVar.ae());
                                ekslVar.X(cqnc.O, cqcv.b(bojhVar.ad()));
                                ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/rcs/groups/database/RcsGroupDatabaseOperations", "rcsGroupIsReadyToBeUsedSync", 62, "RcsGroupDatabaseOperations.java")).q("RCS group does not have valid global identifiers.");
                                return false;
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }, new Supplier() { // from class: cigf
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                eksl ekslVar = (eksl) cigh.a.j();
                                ekslVar.X(cqnc.r, conversationIdType.toString());
                                ((eksl) ekslVar.h("com/google/android/apps/messaging/shared/rcs/groups/database/RcsGroupDatabaseOperations", "rcsGroupIsReadyToBeUsedSync", 72, "RcsGroupDatabaseOperations.java")).q("No conversation data found while checking whether RCS group has valid global identifiers.");
                                return false;
                            }
                        });
                        bool.booleanValue();
                        return bool;
                    }
                }, cighVar.b);
                eijuVarG.getClass();
                cmpuVar.a = messageCoreData;
                cmpuVar.b = i;
                cmpuVar.e = 1;
                objC = fdxs.c(eijuVarG, cmpuVar);
                messageCoreData2 = messageCoreData;
                if (objC == fcylVar) {
                    return fcylVar;
                }
            }
            return cmpw.a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i = cmpuVar.b;
        Object obj = cmpuVar.a;
        fctl.b(objC);
        messageCoreData2 = obj;
        if (!((Boolean) objC).booleanValue()) {
            ekrw ekrwVarJ2 = b.j();
            ekrwVarJ2.X(eksq.a, "BugleDataModel");
            ekrd ekrdVar2 = (ekrd) ekrwVarJ2;
            ekrdVar2.X(cqnc.f, messageCoreData2.F());
            ekrdVar2.X(cqnc.b, messageCoreData2.C());
            ekrdVar2.X(cqnc.s, messageCoreData2.A());
            ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/sms/RcsMessageReceiptSenderWrapper", "verifyDestinationAndConversationValid", 228, "RcsMessageReceiptSenderWrapper.kt")).q("Not sending report. RCS group does not have valid global identifiers and we are using ChatAPI.");
            d(messageCoreData2, i);
            return cmpw.c;
        }
        return cmpw.a;
    }
}
