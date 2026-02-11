package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccbu implements ccbo {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/FailedMessageProcessor");
    private final ccpm b;
    private final fcsu c;
    private final ccud d;
    private final cbzs e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccbu(ccpm ccpmVar, fcsu fcsuVar, cbzs cbzsVar, ccud ccudVar) {
        ccpmVar.getClass();
        fcsuVar.getClass();
        this.b = ccpmVar;
        this.c = fcsuVar;
        this.e = cbzsVar;
        this.d = ccudVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:89:0x0168 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r16v0, types: [ccbu] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v9, types: [eieu, java.io.Closeable] */
    @Override // defpackage.ccbo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(cbwd cbwdVar, epun epunVar, fcxy fcxyVar) throws Throwable {
        ccbt ccbtVar;
        ?? H;
        eieu eieuVar;
        eieu eieuVar2;
        eieu eieuVar3;
        Throwable th;
        int iC;
        if (fcxyVar instanceof ccbt) {
            ccbtVar = (ccbt) fcxyVar;
            int i = ccbtVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccbtVar.c = i - Integer.MIN_VALUE;
            } else {
                ccbtVar = new ccbt(this, fcxyVar);
            }
        }
        Object objC = ccbtVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccbtVar.c;
        if (i2 != 0) {
            try {
                if (i2 == 1) {
                    eieuVar = ccbtVar.d;
                    fctl.b(objC);
                    fczl.a(eieuVar, null);
                    return objC;
                }
                if (i2 == 2) {
                    eieuVar2 = ccbtVar.d;
                    fctl.b(objC);
                    fczl.a(eieuVar2, null);
                    return objC;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eieuVar3 = ccbtVar.d;
                fctl.b(objC);
                fczl.a(eieuVar3, null);
                return objC;
            } catch (Throwable th2) {
                th = th2;
                H = epunVar;
                th = th;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(H, th);
                    throw th3;
                }
            }
        }
        fctl.b(objC);
        if (epunVar.c != 7) {
            throw new IllegalArgumentException("Result must contain a failed message.");
        }
        int i3 = cbwdVar.c;
        if (i3 != 2 && i3 != 6) {
            throw new IllegalArgumentException("Context must contain an transport context.");
        }
        ekrg ekrgVar = a;
        ekrw ekrwVarE = ekrgVar.e();
        ekrz ekrzVar = eksq.a;
        ekrwVarE.X(ekrzVar, "BugleE2eeMls");
        ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/FailedMessageProcessor", "process", 46, "FailedMessageProcessor.kt")).D("Handling a failed message. id: %s; failed message: %s", cbwdVar.e, epunVar.c == 7 ? (epsn) epunVar.d : epsn.a);
        if (!eicg.b(ccbtVar.u())) {
            throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
        }
        H = eiiy.h("FailedMessageProcessor.process");
        try {
            eptu eptuVarB = eptu.b((epunVar.c == 7 ? (epsn) epunVar.d : epsn.a).d);
            if (eptuVarB == null) {
                eptuVarB = eptu.UNRECOGNIZED;
            }
            int iOrdinal = eptuVarB.ordinal();
            if (iOrdinal == 1) {
                ccbtVar.d = H;
                ccbtVar.c = 1;
                objC = c(cbwdVar, false, ccbtVar);
                if (objC != fcylVar) {
                    eieuVar = H;
                    fczl.a(eieuVar, null);
                    return objC;
                }
            } else if (iOrdinal == 3) {
                ccbtVar.d = H;
                ccbtVar.c = 2;
                objC = c(cbwdVar, true, ccbtVar);
                if (objC != fcylVar) {
                    eieuVar2 = H;
                    fczl.a(eieuVar2, null);
                    return objC;
                }
            } else {
                if (iOrdinal != 6) {
                    ekrw ekrwVarJ = ekrgVar.j();
                    ekrwVarJ.X(ekrzVar, "BugleE2eeMls");
                    ekrd ekrdVar = (ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/e2ee/mls/core/processors/FailedMessageProcessor", "process", 68, "FailedMessageProcessor.kt");
                    String str = cbwdVar.e;
                    eptu eptuVarB2 = eptu.b((epunVar.c == 7 ? (epsn) epunVar.d : epsn.a).d);
                    if (eptuVarB2 == null) {
                        eptuVarB2 = eptu.UNRECOGNIZED;
                    }
                    Integer num = new Integer(eptuVarB2.a());
                    epsn epsnVar = epunVar.c == 7 ? (epsn) epunVar.d : epsn.a;
                    if (epsnVar.b == 5) {
                        iC = epvd.c(((Integer) epsnVar.c).intValue());
                        if (iC == 0) {
                            iC = 1;
                        }
                    } else {
                        iC = 2;
                    }
                    ekrdVar.I("Unhandled failed message: %s, mlsHealthStatusRequest=%d, zinniaFailureReason=%d", str, num, new Integer(epvd.b(iC)));
                    ccag ccagVar = new ccag(cbwdVar, ccam.c);
                    fczl.a(H, null);
                    return ccagVar;
                }
                ccbtVar.d = H;
                ccbtVar.c = 3;
                objC = d(cbwdVar, epunVar, ccbtVar);
                if (objC != fcylVar) {
                    eieuVar3 = H;
                    fczl.a(eieuVar3, null);
                    return objC;
                }
            }
            return fcylVar;
        } catch (Throwable th4) {
            th = th4;
            th = th;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccbo
    public final /* synthetic */ boolean b() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v6, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r8v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x00ef -> B:32:0x00f6). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(cbwd cbwdVar, boolean z, fcxy fcxyVar) throws Throwable {
        ccbr ccbrVar;
        eyxu eyxuVar;
        boolean z2;
        String str;
        ccpl ccplVar;
        ArrayList arrayList;
        Iterator it;
        List listQ;
        String str2;
        eyxu eyxuVar2;
        if (fcxyVar instanceof ccbr) {
            ccbrVar = (ccbr) fcxyVar;
            int i = ccbrVar.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccbrVar.i = i - Integer.MIN_VALUE;
            } else {
                ccbrVar = new ccbr(this, fcxyVar);
            }
        }
        Object objA = ccbrVar.g;
        fcyl fcylVar = fcyl.a;
        int i2 = ccbrVar.i;
        if (i2 == 0) {
            fctl.b(objA);
            cfre cfreVarA = cbwe.a(cbwdVar);
            ezol ezolVarB = cbwe.b(cbwdVar);
            cbzs cbzsVar = this.e;
            ccbrVar.a = cbwdVar;
            ccbrVar.f = z;
            ccbrVar.i = 1;
            objA = cbzsVar.a(cfreVarA, ezolVarB, ccbrVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                z2 = ccbrVar.f;
                str = ccbrVar.j;
                eyxuVar = (eyxu) ccbrVar.a;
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
                str2 = ccbrVar.j;
                eyxuVar2 = (eyxu) ccbrVar.a;
                fctl.b(objA);
                listQ = fcva.q(((Map) objA).values());
                eyxuVar = eyxuVar2;
                str = str2;
                return new ccal(str, eyxuVar, listQ != null, listQ);
            }
            z2 = ccbrVar.f;
            String str3 = ccbrVar.k;
            Object obj = ccbrVar.e;
            Object obj2 = ccbrVar.d;
            Object obj3 = ccbrVar.c;
            Object obj4 = ccbrVar.b;
            String str4 = ccbrVar.j;
            eyxu eyxuVar3 = (eyxu) ccbrVar.a;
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
                ccbrVar.a = eyxuVar;
                ccbrVar.j = str;
                ccbrVar.b = ccplVar;
                ccbrVar.c = arrayList;
                ccbrVar.d = it;
                ccbrVar.e = next;
                ccbrVar.k = str5;
                ccbrVar.f = z2;
                ccbrVar.i = 3;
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
                            ccud ccudVar = this.d;
                            ccbrVar.a = eyxuVar;
                            ccbrVar.j = str;
                            ccbrVar.b = null;
                            ccbrVar.c = null;
                            ccbrVar.d = null;
                            ccbrVar.e = null;
                            ccbrVar.k = null;
                            ccbrVar.i = 4;
                            objA = ccudVar.a(ccplVar, arrayList, ccbrVar);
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
        z = ccbrVar.f;
        cbwdVar = (cbwd) ccbrVar.a;
        fctl.b(objA);
        eyxuVar = (eyxu) objA;
        String str6 = "groupInfo_for_failed_" + eyxuVar.e + "_" + eyxuVar.f;
        ccpm ccpmVar = this.b;
        ccbrVar.a = eyxuVar;
        ccbrVar.j = str6;
        ccbrVar.f = z;
        ccbrVar.i = 2;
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

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00df, code lost:
    
        if (defpackage.cbyy.a(r1, r2, r10, r4, r5, r6) == r0) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(cbwd cbwdVar, epun epunVar, fcxy fcxyVar) throws Throwable {
        ccbs ccbsVar;
        int iB;
        String str;
        if (fcxyVar instanceof ccbs) {
            ccbsVar = (ccbs) fcxyVar;
            int i = ccbsVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccbsVar.c = i - Integer.MIN_VALUE;
            } else {
                ccbsVar = new ccbs(this, fcxyVar);
            }
        }
        ccbs ccbsVar2 = ccbsVar;
        Object objF = ccbsVar2.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccbsVar2.c;
        int i3 = 1;
        if (i2 == 0) {
            fctl.b(objF);
            epsn epsnVar = epunVar.c == 7 ? (epsn) epunVar.d : epsn.a;
            if (epsnVar.b == 2 && (iB = eptw.b(((Integer) epsnVar.c).intValue())) != 0 && iB == 12) {
                ccpm ccpmVar = this.b;
                ccbsVar2.d = cbwdVar;
                ccbsVar2.e = epunVar;
                ccbsVar2.c = 1;
                objF = ccpmVar.f(cbwdVar);
                if (objF != fcylVar) {
                }
                return fcylVar;
            }
            epsn epsnVar2 = epunVar.c == 7 ? (epsn) epunVar.d : epsn.a;
            if (epsnVar2.b == 2) {
                int iB2 = eptw.b(((Integer) epsnVar2.c).intValue());
                if (iB2 != 0) {
                    i3 = iB2;
                }
            } else {
                i3 = 2;
            }
            Objects.toString(eptw.c(i3));
            throw new IllegalStateException("Unexpected server failure reason: ".concat(eptw.c(i3)));
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cbwdVar = ccbsVar2.d;
            fctl.b(objF);
            return new ccag(cbwdVar, ccam.c);
        }
        epunVar = ccbsVar2.e;
        cbwdVar = ccbsVar2.d;
        fctl.b(objF);
        ccpl ccplVar = (ccpl) objF;
        cbyz cbyzVar = (cbyz) this.c.b();
        ccep ccepVar = new ccep(epunVar.f.E());
        cbwdVar.getClass();
        int i4 = cbwdVar.c;
        if (i4 == 2) {
            str = ((aufh) cbwdVar.d).k;
            str.getClass();
        } else {
            if (i4 != 6) {
                throw new IllegalStateException("No transport context in the MLS context.");
            }
            ezol ezolVar = ((cbug) cbwdVar.d).d;
            if (ezolVar == null) {
                ezolVar = ezol.a;
            }
            felm felmVarB = felm.b(ezolVar.b);
            if (felmVarB == null) {
                felmVarB = felm.UNRECOGNIZED;
            }
            if (felmVarB == felm.GROUP_ID) {
                ezol ezolVar2 = (cbwdVar.c == 6 ? (cbug) cbwdVar.d : cbug.a).d;
                if (ezolVar2 == null) {
                    ezolVar2 = ezol.a;
                }
                str = ezolVar2.c;
                str.getClass();
            } else {
                str = "";
            }
        }
        String str2 = str;
        akim akimVar = akim.e;
        ccbsVar2.d = cbwdVar;
        ccbsVar2.e = null;
        ccbsVar2.c = 2;
    }
}
