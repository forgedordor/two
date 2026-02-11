package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccci implements ccbo {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/PendingMessageProcessor");
    private final ccpm b;
    private final ccud c;
    private final cbzs d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccci(ccpm ccpmVar, cbzs cbzsVar, ccud ccudVar) {
        ccpmVar.getClass();
        this.b = ccpmVar;
        this.d = cbzsVar;
        this.c = ccudVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccbo
    public final Object a(cbwd cbwdVar, epun epunVar, fcxy fcxyVar) {
        if (epunVar.c != 6) {
            throw new IllegalArgumentException("Result must contain a pending message.");
        }
        ekrg ekrgVar = a;
        ekrw ekrwVarH = ekrgVar.h();
        ekrz ekrzVar = eksq.a;
        ekrwVarH.X(ekrzVar, "BugleE2eeMls");
        ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/PendingMessageProcessor", "process", 37, "PendingMessageProcessor.kt");
        String str = cbwdVar.e;
        epui epuiVarB = epui.b((epunVar.c == 6 ? (epuf) epunVar.d : epuf.a).c);
        if (epuiVarB == null) {
            epuiVarB = epui.UNRECOGNIZED;
        }
        eptu eptuVarB = eptu.b((epunVar.c == 6 ? (epuf) epunVar.d : epuf.a).b);
        if (eptuVarB == null) {
            eptuVarB = eptu.UNRECOGNIZED;
        }
        ekrdVar.I("Result is a pending message: %s, with pending reason: %s, health status: %s", str, epuiVarB, eptuVarB);
        epuf epufVar = epunVar.c == 6 ? (epuf) epunVar.d : epuf.a;
        epufVar.getClass();
        epui epuiVarB2 = epui.b(epufVar.c);
        if (epuiVarB2 == null) {
            epuiVarB2 = epui.UNRECOGNIZED;
        }
        if (epuiVarB2 != epui.PENDING_REASON_KEY_REFRESH_REQUIRED) {
            eptu eptuVarB2 = eptu.b(epufVar.b);
            if (eptuVarB2 == null) {
                eptuVarB2 = eptu.UNRECOGNIZED;
            }
            int iOrdinal = eptuVarB2.ordinal();
            return iOrdinal != 1 ? iOrdinal != 3 ? new ccag(cbwdVar, ccam.a) : c(cbwdVar, true, fcxyVar) : c(cbwdVar, false, fcxyVar);
        }
        ekrw ekrwVarH2 = ekrgVar.h();
        ekrwVarH2.X(ekrzVar, "BugleE2eeMls");
        ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/PendingMessageProcessor", "process", 48, "PendingMessageProcessor.kt")).t("Handling key refresh required for %s", cbwdVar.e);
        eptu eptuVarB3 = eptu.b((epunVar.c == 6 ? (epuf) epunVar.d : epuf.a).b);
        if (eptuVarB3 == null) {
            eptuVarB3 = eptu.UNRECOGNIZED;
        }
        if (eptuVarB3 == eptu.MLS_HEALTH_STATUS_HEALTHY) {
            return new ccaj(cbwdVar, new ccep(epunVar.f.E()));
        }
        throw new IllegalArgumentException("Key refresh required should only be set for healthy MLS state.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccbo
    public final /* synthetic */ boolean b() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0111 -> B:31:0x0118). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(cbwd cbwdVar, boolean z, fcxy fcxyVar) throws Throwable {
        ccch ccchVar;
        eyxu eyxuVar;
        boolean z2;
        String str;
        ccpl ccplVar;
        ArrayList arrayList;
        Iterator it;
        List listQ;
        String str2;
        eyxu eyxuVar2;
        if (fcxyVar instanceof ccch) {
            ccchVar = (ccch) fcxyVar;
            int i = ccchVar.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccchVar.i = i - Integer.MIN_VALUE;
            } else {
                ccchVar = new ccch(this, fcxyVar);
            }
        }
        Object objA = ccchVar.g;
        fcyl fcylVar = fcyl.a;
        int i2 = ccchVar.i;
        if (i2 == 0) {
            fctl.b(objA);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleE2eeMls");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/PendingMessageProcessor", "getGroupInfo", 98, "PendingMessageProcessor.kt")).t("Getting group info for %s to self heal.", cbwdVar.e);
            cfre cfreVarA = cbwe.a(cbwdVar);
            ezol ezolVarB = cbwe.b(cbwdVar);
            cbzs cbzsVar = this.d;
            ccchVar.a = cbwdVar;
            ccchVar.f = z;
            ccchVar.i = 1;
            objA = cbzsVar.a(cfreVarA, ezolVarB, ccchVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                z2 = ccchVar.f;
                str = ccchVar.j;
                eyxuVar = (eyxu) ccchVar.a;
                fctl.b(objA);
                evtg evtgVar = eyxuVar.d;
                evtgVar.getClass();
                ArrayList arrayList2 = new ArrayList();
                ccplVar = (ccpl) objA;
                it = evtgVar.iterator();
                arrayList = arrayList2;
                if (!it.hasNext()) {
                }
                return fcylVar;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = ccchVar.j;
                eyxuVar2 = (eyxu) ccchVar.a;
                fctl.b(objA);
                listQ = fcva.q(((Map) objA).values());
                eyxuVar = eyxuVar2;
                str = str2;
                return new ccal(str, eyxuVar, listQ != null, listQ);
            }
            z2 = ccchVar.f;
            String str3 = ccchVar.k;
            Object obj = ccchVar.e;
            Object obj2 = ccchVar.d;
            Object obj3 = ccchVar.c;
            Object obj4 = ccchVar.b;
            String str4 = ccchVar.j;
            eyxu eyxuVar3 = (eyxu) ccchVar.a;
            fctl.b(objA);
            Iterator it2 = obj2;
            ArrayList arrayList3 = obj3;
            ccpl ccplVar2 = obj4;
            if (!fdbq.f(str3, objA)) {
                arrayList3.add(obj);
            }
            str = str4;
            eyxuVar = eyxuVar3;
            it = it2;
            arrayList = arrayList3;
            ccplVar = ccplVar2;
            if (!it.hasNext()) {
                Object next = it.next();
                String str5 = ((ezol) next).c;
                ccchVar.a = eyxuVar;
                ccchVar.j = str;
                ccchVar.b = ccplVar;
                ccchVar.c = arrayList;
                ccchVar.d = it;
                ccchVar.e = next;
                ccchVar.k = str5;
                ccchVar.f = z2;
                ccchVar.i = 3;
                Object objC = ccplVar.c();
                if (objC != fcylVar) {
                    str4 = str;
                    str3 = str5;
                    eyxu eyxuVar4 = eyxuVar;
                    obj = next;
                    objA = objC;
                    eyxuVar3 = eyxuVar4;
                    it2 = it;
                    arrayList3 = arrayList;
                    ccplVar2 = ccplVar;
                    if (!fdbq.f(str3, objA)) {
                    }
                    str = str4;
                    eyxuVar = eyxuVar3;
                    it = it2;
                    arrayList = arrayList3;
                    ccplVar = ccplVar2;
                    if (!it.hasNext()) {
                        listQ = null;
                        if (z2) {
                            ccud ccudVar = this.c;
                            ccchVar.a = eyxuVar;
                            ccchVar.j = str;
                            ccchVar.b = null;
                            ccchVar.c = null;
                            ccchVar.d = null;
                            ccchVar.e = null;
                            ccchVar.k = null;
                            ccchVar.i = 4;
                            objA = ccudVar.a(ccplVar, arrayList, ccchVar);
                            if (objA != fcylVar) {
                                str2 = str;
                                eyxuVar2 = eyxuVar;
                                listQ = fcva.q(((Map) objA).values());
                                eyxuVar = eyxuVar2;
                                str = str2;
                            }
                        }
                        return new ccal(str, eyxuVar, listQ != null, listQ);
                    }
                }
            }
            return fcylVar;
        }
        z = ccchVar.f;
        cbwdVar = (cbwd) ccchVar.a;
        fctl.b(objA);
        eyxuVar = (eyxu) objA;
        String str6 = "groupInfo_for_pending_" + eyxuVar.e + "_" + eyxuVar.f;
        ccpm ccpmVar = this.b;
        ccchVar.a = eyxuVar;
        ccchVar.j = str6;
        ccchVar.f = z;
        ccchVar.i = 2;
        Object objF = ccpmVar.f(cbwdVar);
        if (objF != fcylVar) {
            objA = objF;
            z2 = z;
            str = str6;
            evtg evtgVar2 = eyxuVar.d;
            evtgVar2.getClass();
            ArrayList arrayList22 = new ArrayList();
            ccplVar = (ccpl) objA;
            it = evtgVar2.iterator();
            arrayList = arrayList22;
            if (!it.hasNext()) {
            }
        }
        return fcylVar;
    }
}
