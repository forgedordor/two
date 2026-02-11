package defpackage;

import j$.time.Instant;
import j$.util.function.Consumer$CC;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccbk implements ccaq {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaMlsRcsMessageProcessor");
    public final fcyh b;
    private final dqsn c;
    private final cbun d;
    private final Map e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccbk(fcyh fcyhVar, dqsn dqsnVar, cbun cbunVar, Map map) {
        fcyhVar.getClass();
        dqsnVar.getClass();
        cbunVar.getClass();
        this.b = fcyhVar;
        this.c = dqsnVar;
        this.d = cbunVar;
        this.e = map;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ccbo k(epun epunVar) {
        ccbo ccboVar;
        int i = epunVar.c;
        if (i == 2) {
            ccboVar = (ccbo) this.e.get(((eprr) epunVar.d).getClass());
        } else if (i == 3) {
            ccboVar = (ccbo) this.e.get(((epte) epunVar.d).getClass());
        } else if (i == 4) {
            ccboVar = (ccbo) this.e.get(((epuc) epunVar.d).getClass());
        } else if (i == 5) {
            ccboVar = (ccbo) this.e.get(((eput) epunVar.d).getClass());
        } else if (i == 6) {
            ccboVar = (ccbo) this.e.get(((epuf) epunVar.d).getClass());
        } else if (i == 7) {
            ccboVar = (ccbo) this.e.get(((epsn) epunVar.d).getClass());
        } else {
            if (i != 8) {
                throw new IllegalStateException("Invalid process message result");
            }
            ccboVar = (ccbo) this.e.get(((epty) epunVar.d).getClass());
        }
        if (ccboVar != null) {
            return ccboVar;
        }
        throw new IllegalStateException("Cannot find zinnia result processor.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void l(cbwd cbwdVar, String str, ccbo ccboVar) {
        if (ccboVar.b()) {
            return;
        }
        final aubq aubqVar = (cbwdVar.c == 2 ? (aufh) cbwdVar.d : aufh.b).h;
        if (aubqVar == null) {
            aubqVar = aubq.a;
        }
        aubqVar.getClass();
        final basd basdVarA = basd.a((cbwdVar.c == 2 ? (aufh) cbwdVar.d : aufh.b).j);
        String[] strArr = ccmf.a;
        ccly cclyVar = new ccly();
        cclyVar.f("deleteZinniaProcessedResult");
        cclyVar.b = new ccmd((ccme) new Function() { // from class: ccbl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                ccme ccmeVar = (ccme) obj;
                ccmeVar.c(aubqVar.d);
                ccmeVar.b(basdVarA);
                ccmeVar.d(ccnk.b);
                return ccmeVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }.apply(new ccme()));
        int iD = cclyVar.d();
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleE2eeMls");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaMlsRcsMessageProcessor", "removeCacheEntry", 410, "ZinniaMlsRcsMessageProcessor.kt")).B("Cached MLS result (%s) is removed: %d.", str, iD);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccaq
    public final Object a(ccpl ccplVar, cbwd cbwdVar, epun epunVar, fcxy fcxyVar) {
        char c;
        String str;
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "BugleE2eeMls");
        ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaMlsRcsMessageProcessor", "postProcess", 84, "ZinniaMlsRcsMessageProcessor.kt");
        String str2 = cbwdVar.e;
        int i = epunVar.c;
        if (i == 0) {
            c = 1;
        } else if (i == 10) {
            c = 11;
        } else if (i != 13) {
            switch (i) {
                case 2:
                    c = 3;
                    break;
                case 3:
                    c = 4;
                    break;
                case 4:
                    c = 5;
                    break;
                case 5:
                    c = 6;
                    break;
                case 6:
                    c = 7;
                    break;
                case 7:
                    c = '\b';
                    break;
                case 8:
                    c = '\t';
                    break;
                default:
                    c = 0;
                    break;
            }
        } else {
            c = 14;
        }
        if (c == 1) {
            str = "INNER_NOT_SET";
        } else if (c == 11) {
            str = "SIGNED_MESSAGE";
        } else if (c != 14) {
            switch (c) {
                case 3:
                    str = "DECRYPTED_MESSAGE";
                    break;
                case 4:
                    str = "JOINED_GROUP";
                    break;
                case 5:
                    str = "MESSAGE_TO_SEND";
                    break;
                case 6:
                    str = "RECEIVED_COMMIT";
                    break;
                case 7:
                    str = "PENDING_MESSAGE";
                    break;
                case '\b':
                    str = "FAILED_MESSAGE";
                    break;
                case '\t':
                    str = "NO_OP";
                    break;
                default:
                    str = "null";
                    break;
            }
        } else {
            str = "GROUP_SUBJECT_ICON_KEYS";
        }
        if (c == 0) {
            throw null;
        }
        ekrdVar.D("Postprocessing MLS message for contextId: %s, result contains type: %s", str2, str);
        return f(cbun.a(this.d, ccplVar, false, 6), cbwdVar, epunVar, k(epunVar), fcxyVar);
    }

    /* JADX DEBUG: Class process forced to load method for inline: cbuk.b(cbum, cbwd, cchc, evqs, aubq, enba, fcxy, int):java.lang.Object */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v13, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r13v5, resolved type: E */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00b7, code lost:
    
        if (r14 != r0) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(cbwd cbwdVar, cbum cbumVar, evqs evqsVar, fcxy fcxyVar) throws Throwable {
        ccba ccbaVar;
        cbum cbumVar2;
        cbwd cbwdVar2;
        if (fcxyVar instanceof ccba) {
            ccbaVar = (ccba) fcxyVar;
            int i = ccbaVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccbaVar.d = i - Integer.MIN_VALUE;
            } else {
                ccbaVar = new ccba(this, fcxyVar);
            }
        }
        ccba ccbaVar2 = ccbaVar;
        Object objB = ccbaVar2.b;
        Object obj = fcyl.a;
        int i2 = ccbaVar2.d;
        if (i2 == 0) {
            fctl.b(objB);
            byte[] bArrI = evqsVar.I();
            bArrI.getClass();
            epwj epwjVarB = cbumVar.b(bArrI);
            eyga eygaVar = (cbwdVar.c == 2 ? (aufh) cbwdVar.d : aufh.b).l;
            if (eygaVar == null) {
                eygaVar = eyga.a;
            }
            eygaVar.getClass();
            evqs evqsVarB = cccz.b(eygaVar);
            if (epwjVarB.b.size() != 1) {
                throw new IllegalArgumentException("Only one proposal is currently supported. Count: " + epwjVarB.b.size() + ".");
            }
            evqs evqsVar2 = (evqs) epwjVarB.b.get(0);
            evqsVar2.getClass();
            cchc cchcVar = new cchc(evqsVar2);
            aubq aubqVar = (cbwdVar.c == 2 ? (aufh) cbwdVar.d : aufh.b).d;
            if (aubqVar == null) {
                aubqVar = aubq.a;
            }
            aubq aubqVar2 = aubqVar;
            aubqVar2.getClass();
            ccbaVar2.e = cbwdVar;
            ccbaVar2.a = cbumVar;
            ccbaVar2.d = 1;
            objB = cbuk.b(cbumVar, cbwdVar, cchcVar, evqsVarB, aubqVar2, null, ccbaVar2, 96);
            if (objB != obj) {
                cbumVar2 = cbumVar;
                cbwdVar2 = cbwdVar;
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cbwdVar2 = ccbaVar2.e;
            fctl.b(objB);
            Map map = (Map) objB;
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleE2eeMls");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaMlsRcsMessageProcessor", "handleProposalList", 282, "ZinniaMlsRcsMessageProcessor.kt")).t("The items triggered by proposal list handling: %s", map.keySet());
            ccan ccanVar = (ccan) map.get(cbwdVar2.e);
            return ccanVar == null ? new ccag(cbwdVar2, ccam.c) : ccanVar;
        }
        Object obj2 = ccbaVar2.a;
        cbwdVar2 = ccbaVar2.e;
        fctl.b(objB);
        cbumVar2 = obj2;
        List list = ((epuq) objB).b;
        list.getClass();
        ccbaVar2.e = cbwdVar2;
        ccbaVar2.a = null;
        ccbaVar2.d = 2;
        objB = c(cbumVar2, list, ccbaVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v2, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0099 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x008b -> B:21:0x008f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(cbum cbumVar, List list, fcxy fcxyVar) throws Throwable {
        ccbb ccbbVar;
        LinkedHashMap linkedHashMap;
        Iterator it;
        cbum cbumVar2;
        ccbb ccbbVar2;
        if (fcxyVar instanceof ccbb) {
            ccbbVar = (ccbb) fcxyVar;
            int i = ccbbVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccbbVar.g = i - Integer.MIN_VALUE;
            } else {
                ccbbVar = new ccbb(this, fcxyVar);
            }
        }
        Object obj = ccbbVar.e;
        Object obj2 = fcyl.a;
        int i2 = ccbbVar.g;
        if (i2 == 0) {
            fctl.b(obj);
            linkedHashMap = new LinkedHashMap();
            it = list.iterator();
            cbumVar2 = cbumVar;
            ccbbVar2 = ccbbVar;
            if (it.hasNext()) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = ccbbVar.d;
            String str = ccbbVar.i;
            cbwd cbwdVar = ccbbVar.h;
            Object obj4 = ccbbVar.c;
            Object obj5 = ccbbVar.b;
            Object obj6 = ccbbVar.a;
            fctl.b(obj);
            ccbbVar2 = ccbbVar;
            Object objF = obj;
            linkedHashMap = obj5;
            cbumVar2 = obj6;
            Iterator it2 = obj4;
            ccbo ccboVar = obj3;
            linkedHashMap.put(str, (ccan) objF);
            l(cbwdVar, str, ccboVar);
            it = it2;
            if (it.hasNext()) {
                epun epunVar = (epun) it.next();
                cbwd cbwdVar2 = (cbwd) evsn.parseFrom(cbwd.a, epunVar.e, evrr.a());
                cbwdVar2.getClass();
                String str2 = cbwdVar2.e;
                str2.getClass();
                ccbo ccboVarK = k(epunVar);
                ccbbVar2.a = cbumVar2;
                ccbbVar2.b = linkedHashMap;
                ccbbVar2.c = it;
                ccbbVar2.h = cbwdVar2;
                ccbbVar2.i = str2;
                ccbbVar2.d = ccboVarK;
                ccbbVar2.g = 1;
                objF = f(cbumVar2, cbwdVar2, epunVar, ccboVarK, ccbbVar2);
                if (objF == obj2) {
                    return obj2;
                }
                it2 = it;
                cbwdVar = cbwdVar2;
                str = str2;
                ccboVar = ccboVarK;
                linkedHashMap.put(str, (ccan) objF);
                l(cbwdVar, str, ccboVar);
                it = it2;
                if (it.hasNext()) {
                    return linkedHashMap;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v15, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v11, resolved type: E */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e2, code lost:
    
        if (r4 == r9) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0197 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0198  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(cbwd cbwdVar, cbum cbumVar, eyyc eyycVar, fcxy fcxyVar) throws Throwable {
        ccbc ccbcVar;
        Object obj;
        cbum cbumVar2;
        epuq epuqVar;
        cbum cbumVar3;
        cbwd cbwdVar2;
        cbwd cbwdVar3 = cbwdVar;
        cbum cbumVar4 = cbumVar;
        if (fcxyVar instanceof ccbc) {
            ccbcVar = (ccbc) fcxyVar;
            int i = ccbcVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccbcVar.d = i - Integer.MIN_VALUE;
            } else {
                ccbcVar = new ccbc(this, fcxyVar);
            }
        }
        ccbc ccbcVar2 = ccbcVar;
        Object objB = ccbcVar2.b;
        Object obj2 = fcyl.a;
        int i2 = ccbcVar2.d;
        if (i2 == 0) {
            fctl.b(objB);
            eyxy eyxyVar = eyycVar.b == 2 ? (eyxy) eyycVar.c : eyxy.a;
            eyxyVar.getClass();
            eyga eygaVar = (cbwdVar3.c == 2 ? (aufh) cbwdVar3.d : aufh.b).l;
            if (eygaVar == null) {
                eygaVar = eyga.a;
            }
            eygaVar.getClass();
            evqs evqsVarB = cccz.b(eygaVar);
            evqs evqsVar = eyxyVar.c;
            evqs evqsVar2 = evqs.b;
            obj = null;
            if (!fdbq.f(evqsVar, evqsVar2) && !eyxyVar.b.H()) {
                throw new IllegalArgumentException("Received a welcome and a commit together.");
            }
            if (!fdbq.f(eyxyVar.c, evqsVar2)) {
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "BugleE2eeMls");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaMlsRcsMessageProcessor", "handleServerCommitBundle", 209, "ZinniaMlsRcsMessageProcessor.kt")).q("Received a welcome message in the bundle.");
                evqs evqsVar3 = eyxyVar.c;
                evqsVar3.getClass();
                cchc cchcVar = new cchc(evqsVar3);
                aubq aubqVar = (cbwdVar3.c == 2 ? (aufh) cbwdVar3.d : aufh.b).d;
                if (aubqVar == null) {
                    aubqVar = aubq.a;
                }
                aubqVar.getClass();
                ccbcVar2.e = cbwdVar3;
                ccbcVar2.a = cbumVar4;
                ccbcVar2.d = 1;
                objB = cbuk.b(cbumVar4, cbwdVar3, cchcVar, evqsVarB, aubqVar, null, ccbcVar2, 96);
                cbumVar3 = cbumVar4;
            } else {
                if (!fdbq.f(eyxyVar.b, evqsVar2)) {
                    ekrw ekrwVarE2 = a.e();
                    ekrwVarE2.X(eksq.a, "BugleE2eeMls");
                    ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaMlsRcsMessageProcessor", "handleServerCommitBundle", 222, "ZinniaMlsRcsMessageProcessor.kt")).q("Received commits in the bundle.");
                    byte[] bArrI = eyxyVar.b.I();
                    bArrI.getClass();
                    epvv epvvVarA = cbumVar4.a(bArrI);
                    if (epvvVarA.b.size() != 1) {
                        throw new IllegalArgumentException("Only one commit can be handled for now " + epvvVarA.b.size());
                    }
                    evqs evqsVar4 = (evqs) epvvVarA.b.get(0);
                    evqsVar4.getClass();
                    cchc cchcVar2 = new cchc(evqsVar4);
                    aubq aubqVar2 = (cbwdVar3.c == 2 ? (aufh) cbwdVar3.d : aufh.b).d;
                    if (aubqVar2 == null) {
                        aubqVar2 = aubq.a;
                    }
                    aubqVar2.getClass();
                    ccbcVar2.e = cbwdVar3;
                    ccbcVar2.a = cbumVar4;
                    ccbcVar2.d = 2;
                    objB = cbuk.b(cbumVar4, cbwdVar3, cchcVar2, evqsVarB, aubqVar2, null, ccbcVar2, 96);
                    if (objB != obj2) {
                        cbumVar3 = cbumVar;
                    }
                    return obj2;
                }
                ekrw ekrwVarE3 = a.e();
                ekrwVarE3.X(eksq.a, "BugleE2eeMls");
                ((ekrd) ekrwVarE3.h("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaMlsRcsMessageProcessor", "handleServerCommitBundle", 240, "ZinniaMlsRcsMessageProcessor.kt")).t("No op mls-rcs message. %s", cbwdVar3.e);
                cbumVar2 = cbumVar;
                epuqVar = null;
            }
            if (epuqVar != null) {
                return obj;
            }
            List list = epuqVar.b;
            list.getClass();
            ccbcVar2.e = cbwdVar3;
            ccbcVar2.a = obj;
            ccbcVar2.d = 3;
            objB = c(cbumVar2, list, ccbcVar2);
            if (objB != obj2) {
                cbwdVar2 = cbwdVar3;
                Map map = (Map) objB;
                ekrw ekrwVarE4 = a.e();
                ekrwVarE4.X(eksq.a, "BugleE2eeMls");
                ((ekrd) ekrwVarE4.h("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaMlsRcsMessageProcessor", "handleServerCommitBundle", 248, "ZinniaMlsRcsMessageProcessor.kt")).t("The items triggered by commit list handling: %s", map.keySet());
                ccan ccanVar = (ccan) map.get(cbwdVar2.e);
                if (ccanVar != null) {
                }
            }
            return obj2;
        }
        if (i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cbwdVar2 = ccbcVar2.e;
            fctl.b(objB);
            Map map2 = (Map) objB;
            ekrw ekrwVarE42 = a.e();
            ekrwVarE42.X(eksq.a, "BugleE2eeMls");
            ((ekrd) ekrwVarE42.h("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaMlsRcsMessageProcessor", "handleServerCommitBundle", 248, "ZinniaMlsRcsMessageProcessor.kt")).t("The items triggered by commit list handling: %s", map2.keySet());
            ccan ccanVar2 = (ccan) map2.get(cbwdVar2.e);
            return ccanVar2 != null ? new ccag(cbwdVar2, ccam.c) : ccanVar2;
        }
        Object obj3 = ccbcVar2.a;
        cbwdVar3 = ccbcVar2.e;
        fctl.b(objB);
        obj = null;
        cbumVar3 = obj3;
        epuqVar = (epuq) objB;
        cbumVar2 = cbumVar3;
        if (epuqVar != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(ccpl ccplVar, cbwd cbwdVar, epuq epuqVar, fcxy fcxyVar) throws Throwable {
        ccbd ccbdVar;
        if (fcxyVar instanceof ccbd) {
            ccbdVar = (ccbd) fcxyVar;
            int i = ccbdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccbdVar.c = i - Integer.MIN_VALUE;
            } else {
                ccbdVar = new ccbd(this, fcxyVar);
            }
        }
        Object objC = ccbdVar.a;
        Object obj = fcyl.a;
        int i2 = ccbdVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            cbum cbumVarA = cbun.a(this.d, ccplVar, false, 6);
            List list = epuqVar.b;
            list.getClass();
            ccbdVar.d = cbwdVar;
            ccbdVar.c = 1;
            objC = c(cbumVarA, list, ccbdVar);
            if (objC == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cbwdVar = ccbdVar.d;
            fctl.b(objC);
        }
        ccan ccanVar = (ccan) ((Map) objC).get(cbwdVar.e);
        return ccanVar == null ? new ccag(cbwdVar, ccam.a) : ccanVar;
    }

    /* JADX DEBUG: Class process forced to load method for inline: eptj.a(epth):epti */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00cd, code lost:
    
        if (r2 != r3) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00de, code lost:
    
        if (r2 != r3) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00f2, code lost:
    
        if (r2 == r3) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x015c, code lost:
    
        if (r2 == r3) goto L50;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(cbum cbumVar, cbwd cbwdVar, epun epunVar, ccbo ccboVar, fcxy fcxyVar) throws Throwable {
        ccbe ccbeVar;
        cbum cbumVar2;
        ccan ccanVar;
        epuq epuqVar;
        cbwd cbwdVar2 = cbwdVar;
        if (fcxyVar instanceof ccbe) {
            ccbeVar = (ccbe) fcxyVar;
            int i = ccbeVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccbeVar.d = i - Integer.MIN_VALUE;
            } else {
                ccbeVar = new ccbe(this, fcxyVar);
            }
        }
        ccbe ccbeVar2 = ccbeVar;
        Object objL = ccbeVar2.b;
        Object obj = fcyl.a;
        switch (ccbeVar2.d) {
            case 0:
                fctl.b(objL);
                ccbeVar2.a = cbumVar;
                ccbeVar2.e = cbwdVar2;
                ccbeVar2.d = 1;
                Object objA = ccboVar.a(cbwdVar2, epunVar, ccbeVar2);
                if (objA != obj) {
                    cbumVar2 = cbumVar;
                    objL = objA;
                    ccanVar = (ccan) objL;
                    if (!(ccanVar instanceof ccal)) {
                        ccal ccalVar = (ccal) ccanVar;
                        eyxu eyxuVar = ccalVar.b;
                        cbwc cbwcVar = (cbwc) cbwdVar2.toBuilder();
                        cbwcVar.getClass();
                        cbwf.e(ccalVar.a, cbwcVar);
                        boolean z = ccalVar.c;
                        cbwd cbwdVarA = cbwf.a(cbwcVar);
                        if (!z) {
                            ccbeVar2.a = cbumVar2;
                            ccbeVar2.e = cbwdVar2;
                            ccbeVar2.d = 3;
                            objL = cbumVar2.o(cbwdVarA, eyxuVar, ccbeVar2);
                            break;
                        } else {
                            List list = ccalVar.d;
                            list.getClass();
                            eyxw eyxwVar = eyxuVar.c;
                            if (eyxwVar == null) {
                                eyxwVar = eyxw.a;
                            }
                            evqs evqsVar = eyxwVar.b;
                            evqsVar.getClass();
                            ccbeVar2.a = cbumVar2;
                            ccbeVar2.e = cbwdVar2;
                            ccbeVar2.d = 2;
                            objL = cbumVar2.m(cbwdVarA, list, evqsVar, enba.UNKNOWN_OPERATION, ccbeVar2);
                            break;
                        }
                    } else {
                        if (!(ccanVar instanceof ccaj)) {
                            return ccanVar;
                        }
                        ccep ccepVar = ((ccaj) ccanVar).a;
                        epth epthVar = (epth) epti.a.createBuilder();
                        epthVar.getClass();
                        epti eptiVarA = eptj.a(epthVar);
                        enba enbaVar = enba.SENDING_MESSAGE;
                        ccbeVar2.a = cbumVar2;
                        ccbeVar2.e = cbwdVar2;
                        ccbeVar2.d = 5;
                        objL = cbumVar2.l(ccepVar, eptiVarA, enbaVar, ccbeVar2);
                        if (objL != obj) {
                            List list2 = ((epuq) objL).b;
                            list2.getClass();
                            ccbeVar2.a = cbwdVar2;
                            ccbeVar2.e = null;
                            ccbeVar2.d = 6;
                            objL = c(cbumVar2, list2, ccbeVar2);
                            break;
                        }
                    }
                }
                return obj;
            case 1:
                cbwdVar2 = ccbeVar2.e;
                cbumVar2 = (cbum) ccbeVar2.a;
                fctl.b(objL);
                ccanVar = (ccan) objL;
                if (!(ccanVar instanceof ccal)) {
                }
                return obj;
            case 2:
                cbwdVar2 = ccbeVar2.e;
                cbumVar2 = (cbum) ccbeVar2.a;
                fctl.b(objL);
                epuqVar = (epuq) objL;
                List list3 = epuqVar.b;
                list3.getClass();
                ccbeVar2.a = cbwdVar2;
                ccbeVar2.e = null;
                ccbeVar2.d = 4;
                objL = c(cbumVar2, list3, ccbeVar2);
                break;
            case 3:
                cbwdVar2 = ccbeVar2.e;
                cbumVar2 = (cbum) ccbeVar2.a;
                fctl.b(objL);
                epuqVar = (epuq) objL;
                List list32 = epuqVar.b;
                list32.getClass();
                ccbeVar2.a = cbwdVar2;
                ccbeVar2.e = null;
                ccbeVar2.d = 4;
                objL = c(cbumVar2, list32, ccbeVar2);
                break;
            case 4:
                cbwdVar2 = (cbwd) ccbeVar2.a;
                fctl.b(objL);
                Map map = (Map) objL;
                ekrw ekrwVarE = a.e();
                ekrwVarE.X(eksq.a, "BugleE2eeMls");
                ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaMlsRcsMessageProcessor", "postProcessInternal", 436, "ZinniaMlsRcsMessageProcessor.kt")).t("The items triggered by groupInfo results: %s", map.keySet());
                ccan ccanVar2 = (ccan) map.get(cbwdVar2.e);
                return ccanVar2 == null ? new ccag(cbwdVar2, ccam.b) : ccanVar2;
            case 5:
                cbwdVar2 = ccbeVar2.e;
                cbumVar2 = (cbum) ccbeVar2.a;
                fctl.b(objL);
                List list22 = ((epuq) objL).b;
                list22.getClass();
                ccbeVar2.a = cbwdVar2;
                ccbeVar2.e = null;
                ccbeVar2.d = 6;
                objL = c(cbumVar2, list22, ccbeVar2);
                break;
            case 6:
                cbwdVar2 = (cbwd) ccbeVar2.a;
                fctl.b(objL);
                Map map2 = (Map) objL;
                ekrw ekrwVarE2 = a.e();
                ekrwVarE2.X(eksq.a, "BugleE2eeMls");
                ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaMlsRcsMessageProcessor", "postProcessInternal", 455, "ZinniaMlsRcsMessageProcessor.kt")).t("The items triggered by refresh: %s", map2.keySet());
                ccan ccanVar3 = (ccan) map2.get(cbwdVar2.e);
                return ccanVar3 == null ? new ccag(cbwdVar2, ccam.b) : ccanVar3;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(cbum cbumVar, cbwd cbwdVar, byte[] bArr, fcxy fcxyVar) throws Throwable {
        ccbg ccbgVar;
        cbwd cbwdVar2;
        ccbo ccboVar;
        if (fcxyVar instanceof ccbg) {
            ccbgVar = (ccbg) fcxyVar;
            int i = ccbgVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccbgVar.d = i - Integer.MIN_VALUE;
            } else {
                ccbgVar = new ccbg(this, fcxyVar);
            }
        }
        ccbg ccbgVar2 = ccbgVar;
        Object objF = ccbgVar2.b;
        Object obj = fcyl.a;
        int i2 = ccbgVar2.d;
        if (i2 == 0) {
            fctl.b(objF);
            epun epunVar = (epun) evsn.parseFrom(epun.a, bArr, evrr.a());
            epunVar.getClass();
            ccbo ccboVarK = k(epunVar);
            ccbgVar2.e = cbwdVar;
            ccbgVar2.a = ccboVarK;
            ccbgVar2.d = 1;
            objF = f(cbumVar, cbwdVar, epunVar, ccboVarK, ccbgVar2);
            if (objF == obj) {
                return obj;
            }
            cbwdVar2 = cbwdVar;
            ccboVar = ccboVarK;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = ccbgVar2.a;
            cbwdVar2 = ccbgVar2.e;
            fctl.b(objF);
            ccboVar = obj2;
        }
        ccan ccanVar = (ccan) objF;
        String str = cbwdVar2.e;
        str.getClass();
        l(cbwdVar2, str, ccboVar);
        return ccanVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(aubt aubtVar, cbum cbumVar, cbwd cbwdVar, fcxy fcxyVar) throws Throwable {
        ccbh ccbhVar;
        final aubt aubtVar2;
        final int i;
        Object obj;
        if (fcxyVar instanceof ccbh) {
            ccbhVar = (ccbh) fcxyVar;
            int i2 = ccbhVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ccbhVar.e = i2 - Integer.MIN_VALUE;
            } else {
                ccbhVar = new ccbh(this, fcxyVar);
            }
        }
        Object obj2 = ccbhVar.c;
        Object obj3 = fcyl.a;
        int i3 = ccbhVar.e;
        if (i3 == 0) {
            fctl.b(obj2);
            aubq aubqVar = (cbwdVar.c == 2 ? (aufh) cbwdVar.d : aufh.b).d;
            if (aubqVar == null) {
                aubqVar = aubq.a;
            }
            String str = aubqVar.d;
            str.getClass();
            if (str.length() <= 0) {
                throw new IllegalArgumentException("mlsContext must contain a sender msisdn");
            }
            eyga eygaVar = (cbwdVar.c == 2 ? (aufh) cbwdVar.d : aufh.b).l;
            if (eygaVar == null) {
                eygaVar = eyga.a;
            }
            eygaVar.getClass();
            Integer numC = cccz.c(eygaVar);
            int iIntValue = numC != null ? numC.intValue() : 1;
            eyga eygaVar2 = (cbwdVar.c == 2 ? (aufh) cbwdVar.d : aufh.b).l;
            if (eygaVar2 == null) {
                eygaVar2 = eyga.a;
            }
            eygaVar2.getClass();
            evqs evqsVarB = cccz.b(eygaVar2);
            ccbhVar.f = aubtVar;
            ccbhVar.g = cbwdVar;
            ccbhVar.a = evqsVarB;
            ccbhVar.b = iIntValue;
            ccbhVar.e = 1;
            Object objJ = cbumVar.j(ccbhVar);
            if (objJ == obj3) {
                return obj3;
            }
            aubtVar2 = aubtVar;
            i = iIntValue;
            obj2 = objJ;
            obj = evqsVarB;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i4 = ccbhVar.b;
            obj = ccbhVar.a;
            cbwdVar = ccbhVar.g;
            aubt aubtVar3 = ccbhVar.f;
            fctl.b(obj2);
            i = i4;
            aubtVar2 = aubtVar3;
        }
        final cbwd cbwdVar2 = cbwdVar;
        final cbvk cbvkVar = (cbvk) obj2;
        final evqs evqsVar = (evqs) obj;
        Object objC = this.c.c("ZinniaProcessMessage", new ejxr() { // from class: ccaz
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                evqs evqsVar2 = aubtVar2.d;
                evqsVar2.getClass();
                cchc cchcVar = new cchc(evqsVar2);
                cbwd cbwdVar3 = cbwdVar2;
                aubq aubqVar2 = (cbwdVar3.c == 2 ? (aufh) cbwdVar3.d : aufh.b).d;
                if (aubqVar2 == null) {
                    aubqVar2 = aubq.a;
                }
                aubq aubqVar3 = aubqVar2;
                aubqVar3.getClass();
                enba enbaVar = enba.RECEIVING_MESSAGE;
                eyga eygaVar3 = (cbwdVar3.c == 2 ? (aufh) cbwdVar3.d : aufh.b).l;
                if (eygaVar3 == null) {
                    eygaVar3 = eyga.a;
                }
                evqs evqsVar3 = evqsVar;
                int i5 = i;
                cbvk cbvkVar2 = cbvkVar;
                eygaVar3.getClass();
                epuq epuqVarN = cbvkVar2.n(cbwdVar3, cchcVar, i5, evqsVar3, aubqVar3, enbaVar, cccz.a(eygaVar3));
                ArrayList arrayList = new ArrayList();
                for (epun epunVar : epuqVarN.b) {
                    cbwd cbwdVar4 = (cbwd) evsn.parseFrom(cbwd.a, epunVar.e, evrr.a());
                    cbwdVar4.getClass();
                    int i6 = epunVar.c;
                    if (i6 != 6 && i6 != 7) {
                        aufh aufhVar = cbwdVar4.c == 2 ? (aufh) cbwdVar4.d : aufh.b;
                        aubq aubqVar4 = aufhVar.h;
                        if (aubqVar4 == null) {
                            aubqVar4 = aubq.a;
                        }
                        aubqVar4.getClass();
                        basd basdVarA = basd.a(aufhVar.j);
                        aubq aubqVar5 = aufhVar.d;
                        if (aubqVar5 == null) {
                            aubqVar5 = aubq.a;
                        }
                        aubqVar5.getClass();
                        evvp evvpVar = aufhVar.n;
                        if (evvpVar == null) {
                            evvpVar = evvp.a;
                        }
                        Instant instantOfEpochMilli = Instant.ofEpochMilli(evxc.a(evvpVar));
                        instantOfEpochMilli.getClass();
                        byte[] byteArray = epunVar.toByteArray();
                        ekrw ekrwVarH = ccbn.a.h();
                        ekrwVarH.X(eksq.a, "BugleE2eeMls");
                        ekrd ekrdVar = (ekrd) ekrwVarH;
                        ekrdVar.X(cqnc.e, basdVarA.b);
                        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaProcessedResultsStore", "store", 32, "ZinniaProcessedResultsStore.kt")).q("Store the Zinnia process result.");
                        String[] strArr = ccmf.a;
                        ccla cclaVar = new ccla();
                        cclaVar.e(aubqVar4.d);
                        cclaVar.c(basdVarA);
                        cclaVar.d(aubqVar5.d);
                        cclaVar.b(byteArray);
                        cclaVar.g(ccnk.b);
                        cclaVar.f(instantOfEpochMilli);
                        cckv cckvVarA = cclaVar.a(new Supplier() { // from class: cckx
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Supplier
                            public final Object get() {
                                return new cckw();
                            }
                        });
                        final dqsy dqsyVarA = ccmf.a();
                        dqru.b(ccmf.a(), "mls_processed_results", cckvVarA, new Function() { // from class: cckt
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            /* renamed from: andThen */
                            public final /* synthetic */ Function mo536andThen(Function function) {
                                return Function$CC.$default$andThen(this, function);
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Function
                            public final Object apply(Object obj4) {
                                return Long.valueOf(dqsyVarA.P("mls_processed_results", (dqst) obj4));
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Function compose(Function function) {
                                return Function$CC.$default$compose(this, function);
                            }
                        }, new Consumer() { // from class: ccku
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.function.Consumer
                            /* renamed from: accept */
                            public final void z(Object obj4) {
                            }

                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                return Consumer$CC.$default$andThen(this, consumer);
                            }
                        });
                    }
                    epunVar.getClass();
                    arrayList.add(epunVar);
                }
                return arrayList;
            }
        });
        objC.getClass();
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v6, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0168, code lost:
    
        if (r2 != r4) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(ccpl ccplVar, cbwd cbwdVar, aubt aubtVar, fcxy fcxyVar) throws Throwable {
        ccbi ccbiVar;
        byte[] bArr;
        cbum cbumVarA;
        cbwd cbwdVar2 = cbwdVar;
        if (fcxyVar instanceof ccbi) {
            ccbiVar = (ccbi) fcxyVar;
            int i = ccbiVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccbiVar.d = i - Integer.MIN_VALUE;
            } else {
                ccbiVar = new ccbi(this, fcxyVar);
            }
        }
        Object objH = ccbiVar.b;
        Object obj = fcyl.a;
        int i2 = ccbiVar.d;
        if (i2 == 0) {
            fctl.b(objH);
            final aubq aubqVar = (cbwdVar2.c == 2 ? (aufh) cbwdVar2.d : aufh.b).h;
            if (aubqVar == null) {
                aubqVar = aubq.a;
            }
            aubqVar.getClass();
            int i3 = cbwdVar2.c;
            final basd basdVarA = basd.a((i3 == 2 ? (aufh) cbwdVar2.d : aufh.b).j);
            final aubq aubqVar2 = (i3 == 2 ? (aufh) cbwdVar2.d : aufh.b).d;
            if (aubqVar2 == null) {
                aubqVar2 = aubq.a;
            }
            aubqVar2.getClass();
            String[] strArr = ccmf.a;
            ccmc ccmcVar = new ccmc(ccmf.a);
            ccmcVar.A("getZinniaProcessedResult");
            cclo ccloVar = ccmf.c.d;
            cclo[] ccloVarArr = {ccloVar};
            int iA = ccmf.b().a();
            Integer.valueOf(iA).getClass();
            if (((Integer) ccmf.b.getOrDefault(ccloVarArr[0].toString(), -1)).intValue() > iA) {
                dqru.x("columnReference.toString()", iA);
            }
            ccmcVar.m(ccloVarArr);
            ccmcVar.k(new ccmd((ccme) new Function() { // from class: ccbm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    ccme ccmeVar = (ccme) obj2;
                    ccmeVar.ap(new dqpj("mls_processed_results.remote_user_id", 1, String.valueOf(aubqVar2.d)));
                    ccmeVar.c(aubqVar.d);
                    ccmeVar.b(basdVarA);
                    ccmeVar.d(ccnk.b);
                    return ccmeVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            }.apply(new ccme())));
            cclp cclpVar = (cclp) ccmcVar.b().q(ccloVar);
            try {
                ekgb ekgbVarC = cclpVar.c();
                cclpVar.close();
                if (ekgbVarC.isEmpty()) {
                    bArr = null;
                } else {
                    ekrw ekrwVarH = ccbn.a.h();
                    ekrwVarH.X(eksq.a, "BugleE2eeMls");
                    ekrd ekrdVar = (ekrd) ekrwVarH;
                    ekrdVar.X(cqnc.e, basdVarA.b);
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaProcessedResultsStore", "get", 64, "ZinniaProcessedResultsStore.kt")).q("Found Zinnia processed result.");
                    ekgbVarC.getClass();
                    bArr = (byte[]) fcva.N(ekgbVarC);
                }
                cbumVarA = cbun.a(this.d, ccplVar, false, 6);
                if (bArr != null) {
                    ccbiVar.d = 1;
                    Object objG = g(cbumVarA, cbwdVar2, bArr, ccbiVar);
                    if (objG != obj) {
                        return objG;
                    }
                } else {
                    ccbiVar.e = cbwdVar2;
                    ccbiVar.a = cbumVarA;
                    ccbiVar.d = 2;
                    objH = h(aubtVar, cbumVarA, cbwdVar2, ccbiVar);
                    if (objH != obj) {
                    }
                }
                return obj;
            } finally {
            }
        } else {
            if (i2 == 1) {
                fctl.b(objH);
                return objH;
            }
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cbwdVar2 = ccbiVar.e;
                fctl.b(objH);
                ccan ccanVar = (ccan) ((Map) objH).get(cbwdVar2.e);
                return ccanVar == null ? new ccag(cbwdVar2, ccam.a) : ccanVar;
            }
            Object obj2 = ccbiVar.a;
            cbwd cbwdVar3 = ccbiVar.e;
            fctl.b(objH);
            cbumVarA = obj2;
            cbwdVar2 = cbwdVar3;
        }
        ccbiVar.e = cbwdVar2;
        ccbiVar.a = null;
        ccbiVar.d = 3;
        objH = c(cbumVarA, (List) objH, ccbiVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        if (r10 != r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0078, code lost:
    
        if (r10 != r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(ccpl ccplVar, cbwd cbwdVar, aubt aubtVar, fcxy fcxyVar) throws Throwable {
        ccbj ccbjVar;
        ccan ccanVar;
        if (fcxyVar instanceof ccbj) {
            ccbjVar = (ccbj) fcxyVar;
            int i = ccbjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccbjVar.c = i - Integer.MIN_VALUE;
            } else {
                ccbjVar = new ccbj(this, fcxyVar);
            }
        }
        Object objB = ccbjVar.a;
        Object obj = fcyl.a;
        int i2 = ccbjVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            eyyc eyycVar = (eyyc) evsn.parseFrom(eyyc.a, aubtVar.d, evrr.a());
            eyycVar.getClass();
            cbum cbumVarA = cbun.a(this.d, ccplVar, false, 6);
            int i3 = eyycVar.b;
            if (i3 == 2) {
                ccbjVar.d = cbwdVar;
                ccbjVar.c = 1;
                objB = d(cbwdVar, cbumVarA, eyycVar, ccbjVar);
            } else if (i3 == 1) {
                evqs evqsVar = (evqs) eyycVar.c;
                evqsVar.getClass();
                ccbjVar.d = cbwdVar;
                ccbjVar.c = 2;
                objB = b(cbwdVar, cbumVarA, evqsVar, ccbjVar);
            } else {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleE2eeMls");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/mls/core/ZinniaMlsRcsMessageProcessor", "processMlsRcsServerMessage", 182, "ZinniaMlsRcsMessageProcessor.kt")).t("Empty mls-rcs message. %s", cbwdVar.e);
                ccanVar = null;
            }
            return obj;
        }
        if (i2 == 1) {
            cbwdVar = ccbjVar.d;
            fctl.b(objB);
            ccanVar = (ccan) objB;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cbwdVar = ccbjVar.d;
            fctl.b(objB);
            ccanVar = (ccan) objB;
        }
        return ccanVar == null ? new ccag(cbwdVar, ccam.a) : ccanVar;
    }
}
