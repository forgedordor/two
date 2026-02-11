package defpackage;

import android.net.Uri;
import androidx.car.app.hardware.info.EnergyProfile;
import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import j$.time.Instant;
import j$.time.temporal.ChronoUnit;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ayqw {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/datamodel/actionhelpers/MmsMergingTargetRcsGroupFinder");
    private final fcsu b;
    private final fcsu c;
    private final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final cogw i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ayqw(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, cogw cogwVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        cogwVar.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = fcsuVar4;
        this.f = fcsuVar5;
        this.g = fcsuVar6;
        this.h = fcsuVar7;
        this.i = cogwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void c(Uri uri, int i) {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "Bugle");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/actionhelpers/MmsMergingTargetRcsGroupFinder", "logsMergingFailureDueToNoMatchingRcsGroupFound", 88, "MmsMergingTargetRcsGroupFinder.kt")).B("Found no matching RCS group conversation, not merging MMS message (%s) on subId (%d).", uri, i);
        cipl ciplVar = (cipl) this.e.b();
        enco encoVar = (enco) encs.a.createBuilder();
        encoVar.getClass();
        enuv.b(3, encoVar);
        enuv.c(2, encoVar);
        ciplVar.a(enuv.a(encoVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void d(Uri uri, int i, ConversationIdType conversationIdType) {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "Bugle");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/actionhelpers/MmsMergingTargetRcsGroupFinder", "logsMergingSuccess", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "MmsMergingTargetRcsGroupFinder.kt")).I("Found single matching RCS group conversation (%s), merging MMS message (%s) on subId (%d) into it.", conversationIdType, uri, Integer.valueOf(i));
        ((cipl) this.e.b()).b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean e(bojh bojhVar) {
        return bojhVar.n() == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v22, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Uri uri, int i, fcxy fcxyVar) throws Throwable {
        ayqt ayqtVar;
        Object obj;
        alqm alqmVarF;
        Uri uri2 = uri;
        int i2 = i;
        if (fcxyVar instanceof ayqt) {
            ayqtVar = (ayqt) fcxyVar;
            int i3 = ayqtVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                ayqtVar.e = i3 - Integer.MIN_VALUE;
            } else {
                ayqtVar = new ayqt(this, fcxyVar);
            }
        }
        Object objC = ayqtVar.c;
        fcyl fcylVar = fcyl.a;
        int i4 = ayqtVar.e;
        if (i4 == 0) {
            fctl.b(objC);
            fcsu fcsuVar = this.g;
            ayqq ayqqVar = (ayqq) fcsuVar.b();
            new Integer(i2);
            uri2.getClass();
            ekhx ekhxVar = ((cmmn) ayqqVar.b.ai(uri2)).b;
            if (ekhxVar.size() == 1) {
                alqmVarF = ((alrj) ayqqVar.c.b()).n((String) fcva.M(ekhxVar));
                obj = null;
            } else {
                ekrw ekrwVarJ = ayqq.a.j();
                ekrwVarJ.X(eksq.a, "Bugle");
                obj = null;
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/datamodel/actionhelpers/DownloadedMmsRecipientsHelper", "getMessageSelfRecipient", 41, "DownloadedMmsRecipientsHelper.kt")).q("Received MMS without any or multiple self recipients, using unknown.");
                alqmVarF = ((alrj) ayqqVar.c.b()).f();
            }
            ayqq ayqqVar2 = (ayqq) fcsuVar.b();
            new Integer(i2);
            ekhx ekhxVarB = ayqqVar2.b(uri2);
            int size = ((ayqq) fcsuVar.b()).a(uri2).size();
            if (((ardy) this.b.b()).a() && size > 1) {
                fcsu fcsuVar2 = this.f;
                if (((dggw) fcsuVar2.b()).w(i2) || ((dggw) fcsuVar2.b()).x(i2)) {
                    eiju eijuVarI = ((avpc) this.d.b()).i(alqmVarF, ekhxVarB);
                    ayqtVar.a = uri2;
                    ayqtVar.b = i2;
                    ayqtVar.e = 1;
                    objC = fdxs.c(eijuVarI, ayqtVar);
                    if (objC == fcylVar) {
                        return fcylVar;
                    }
                } else {
                    ekrw ekrwVarH = a.h();
                    ekrwVarH.X(eksq.a, "Bugle");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/datamodel/actionhelpers/MmsMergingTargetRcsGroupFinder", "subIdHasRcsAvailable", 188, "MmsMergingTargetRcsGroupFinder.kt")).B("Not merging MMS message (%s) as subId (%d) is not RCS available.", uri2, i2);
                    cipl ciplVar = (cipl) this.e.b();
                    enco encoVar = (enco) encs.a.createBuilder();
                    encoVar.getClass();
                    enuv.b(4, encoVar);
                    encoVar.copyOnWrite();
                    encs encsVar = (encs) encoVar.instance;
                    encsVar.e = 1;
                    encsVar.b = 4 | encsVar.b;
                    ciplVar.a(enuv.a(encoVar));
                }
            }
            return obj;
        }
        if (i4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        int i5 = ayqtVar.b;
        Object obj2 = ayqtVar.a;
        fctl.b(objC);
        i2 = i5;
        uri2 = obj2;
        obj = null;
        ekgb ekgbVar = (ekgb) objC;
        if (!((ardz) this.c.b()).a()) {
            int size2 = ekgbVar.size();
            if (size2 == 0) {
                c(uri2, i2);
                return obj;
            }
            if (size2 == 1) {
                ekgbVar.getClass();
                bojh bojhVar = (bojh) fcva.N(ekgbVar);
                ConversationIdType conversationIdTypeC = bojhVar.C();
                conversationIdTypeC.getClass();
                d(uri2, i2, conversationIdTypeC);
                return bojhVar;
            }
            ekrw ekrwVarH2 = a.h();
            ekrwVarH2.X(eksq.a, "Bugle");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/datamodel/actionhelpers/MmsMergingTargetRcsGroupFinder", "logsMergingFailureDueToMultipleMatchingRcsGroupFound", 129, "MmsMergingTargetRcsGroupFinder.kt")).B("Found more than one matching RCS group conversation, not merging MMS message (%s) on subId (%d).", uri2, i2);
            cipl ciplVar2 = (cipl) this.e.b();
            enco encoVar2 = (enco) encs.a.createBuilder();
            encoVar2.getClass();
            enuv.b(3, encoVar2);
            enuv.c(3, encoVar2);
            ciplVar2.a(enuv.a(encoVar2));
            return obj;
        }
        ekgbVar.getClass();
        bojh bojhVar2 = (bojh) fcva.U(ekgbVar, new ayqv(new ayqu(this)));
        if (ekgbVar.size() > 1 && bojhVar2 != null && b(bojhVar2)) {
            ConversationIdType conversationIdTypeC2 = bojhVar2.C();
            conversationIdTypeC2.getClass();
            ekrw ekrwVarH3 = a.h();
            ekrwVarH3.X(eksq.a, "Bugle");
            ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/datamodel/actionhelpers/MmsMergingTargetRcsGroupFinder", "logsMergingSuccessToMostRecentActiveRcsGroup", 117, "MmsMergingTargetRcsGroupFinder.kt")).I("Found more than one matching RCS group conversation, merging MMS message (%s) on subId (%d) into most recently active group (%s).", uri2, Integer.valueOf(i2), conversationIdTypeC2);
            ((cipl) this.e.b()).b();
            return bojhVar2;
        }
        if (bojhVar2 == null) {
            c(uri2, i2);
            return obj;
        }
        if (b(bojhVar2)) {
            ConversationIdType conversationIdTypeC3 = bojhVar2.C();
            conversationIdTypeC3.getClass();
            d(uri2, i2, conversationIdTypeC3);
            return bojhVar2;
        }
        if (b(bojhVar2)) {
            throw new IllegalStateException("Check failed.");
        }
        if (e(bojhVar2)) {
            ekrw ekrwVarH4 = a.h();
            ekrwVarH4.X(eksq.a, "Bugle");
            ((ekrd) ekrwVarH4.h("com/google/android/apps/messaging/shared/datamodel/actionhelpers/MmsMergingTargetRcsGroupFinder", "logsMergingFailureDueToMatchingRcsGroupBeingStale", 160, "MmsMergingTargetRcsGroupFinder.kt")).B("Found single matching stale RCS group conversation, not merging MMS message (%s) on subId (%d).", uri2, i2);
            cipl ciplVar3 = (cipl) this.e.b();
            enco encoVar3 = (enco) encs.a.createBuilder();
            encoVar3.getClass();
            enuv.b(3, encoVar3);
            enuv.c(5, encoVar3);
            ciplVar3.a(enuv.a(encoVar3));
            return obj;
        }
        int iN = bojhVar2.n();
        ekrw ekrwVarH5 = a.h();
        ekrwVarH5.X(eksq.a, "Bugle");
        ((ekrd) ekrwVarH5.h("com/google/android/apps/messaging/shared/datamodel/actionhelpers/MmsMergingTargetRcsGroupFinder", "logsMergingFailureDueToMatchingRcsGroupBeingInInvalidJoinState", 146, "MmsMergingTargetRcsGroupFinder.kt")).I("Found single matching RCS group conversation in invalid state %s, not merging MMS message (%s) on subId (%d).", Integer.valueOf(iN), uri2, Integer.valueOf(i2));
        cipl ciplVar4 = (cipl) this.e.b();
        enco encoVar4 = (enco) encs.a.createBuilder();
        encoVar4.getClass();
        enuv.b(3, encoVar4);
        enuv.c(4, encoVar4);
        ciplVar4.a(enuv.a(encoVar4));
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b(bojh bojhVar) {
        if (!e(bojhVar)) {
            return false;
        }
        if (bojhVar.M() == cins.j) {
            return true;
        }
        Instant instantOfEpochMilli = Instant.ofEpochMilli(bojhVar.x());
        cogw cogwVar = this.i;
        fcsu fcsuVar = this.h;
        Instant instantF = cogwVar.f();
        Object objB = fcsuVar.b();
        objB.getClass();
        return instantOfEpochMilli.isAfter(instantF.x(((Number) objB).longValue(), ChronoUnit.DAYS));
    }
}
