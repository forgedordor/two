package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccsu implements ccso {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsMessageReceiptSignerImpl");
    private final ccpm b;
    private final cbun c;
    private final ccer d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccsu(ccpm ccpmVar, cbun cbunVar, ccer ccerVar, atzy atzyVar) {
        ccpmVar.getClass();
        cbunVar.getClass();
        ccerVar.getClass();
        atzyVar.getClass();
        this.b = ccpmVar;
        this.c = cbunVar;
        this.d = ccerVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.ccso
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(basd basdVar, aubq aubqVar, String str, auhk auhkVar, fcxy fcxyVar) throws Throwable {
        ccsq ccsqVar;
        if (fcxyVar instanceof ccsq) {
            ccsqVar = (ccsq) fcxyVar;
            int i = ccsqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccsqVar.c = i - Integer.MIN_VALUE;
            } else {
                ccsqVar = new ccsq(this, fcxyVar);
            }
        }
        ccsq ccsqVar2 = ccsqVar;
        Object objE = ccsqVar2.a;
        Object obj = fcyl.a;
        int i2 = ccsqVar2.c;
        if (i2 == 0) {
            fctl.b(objE);
            ccsqVar2.c = 1;
            objE = e(basdVar, aubqVar, str, auhkVar, ccsqVar2);
            if (objE == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objE);
        }
        ccsp ccspVar = (ccsp) objE;
        evqs evqsVar = ccspVar.a;
        civc civcVarA = civc.a();
        civa civaVar = civa.MLS_NAMESPACE;
        civcVarA.e(civaVar, "MLS-Derived-Content-Signature", cccu.a(evqsVar));
        civcVarA.e(civaVar, "Era-ID", String.valueOf(ccspVar.b));
        eyga eygaVarC = civcVarA.c();
        eygaVarC.getClass();
        return eygaVarC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ccso
    public final Object b(basd basdVar, aubq aubqVar, ConversationIdType conversationIdType, asrg asrgVar, auhk auhkVar, fcxy fcxyVar) {
        try {
            return a(basdVar, aubqVar, this.d.a(conversationIdType, asrgVar).a, auhkVar, fcxyVar);
        } catch (IllegalArgumentException e) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleE2eeMls");
            ekrd ekrdVar = (ekrd) ((ekrd) ekrwVarJ).g(e);
            ekrdVar.X(cqnc.f, basdVar);
            ekrdVar.X(cqnc.i, auhkVar.name());
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsMessageReceiptSignerImpl", "createCustomCpimHeaders", 78, "MlsRcsMessageReceiptSignerImpl.kt")).q("Failed to generate the MLS signature due to missing MLS group Id");
            throw new ccsn(basdVar, auhkVar, "missing MLS group ID", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v6, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r12v10, resolved type: E */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00c2, code lost:
    
        if (r14 != r1) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(basd basdVar, aubq aubqVar, String str, auhk auhkVar, fcxy fcxyVar) throws Throwable {
        ccsr ccsrVar;
        if (fcxyVar instanceof ccsr) {
            ccsrVar = (ccsr) fcxyVar;
            int i = ccsrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccsrVar.c = i - Integer.MIN_VALUE;
            } else {
                ccsrVar = new ccsr(this, fcxyVar);
            }
        }
        Object objC = ccsrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccsrVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ccpm ccpmVar = this.b;
            ccsrVar.d = basdVar;
            ccsrVar.e = str;
            ccsrVar.f = auhkVar;
            ccsrVar.c = 1;
            objC = ccpmVar.c(aubqVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            epuq epuqVar = (epuq) objC;
            epun epunVar = (epun) epuqVar.b.get(0);
            epuc epucVar = epunVar.c == 4 ? (epuc) epunVar.d : epuc.a;
            evqs evqsVar = (epucVar.c == 8 ? (epru) epucVar.d : epru.a).b;
            evqsVar.getClass();
            return new ccsp(evqsVar, ((epun) epuqVar.b.get(0)).h);
        }
        auhkVar = ccsrVar.f;
        str = ccsrVar.e;
        basdVar = ccsrVar.d;
        fctl.b(objC);
        cbum cbumVarA = cbun.a(this.c, (ccpl) objC, false, 6);
        ccep ccepVar = new ccep(str);
        eprv eprvVar = (eprv) eprw.a.createBuilder();
        eprvVar.getClass();
        eprx.d(eprvVar);
        int iOrdinal = auhkVar.ordinal();
        int i3 = 3;
        if (iOrdinal != 1) {
            if (iOrdinal != 3) {
                Objects.toString(auhkVar);
                throw new IllegalArgumentException("Unsupported receipt type: ".concat(String.valueOf(auhkVar)));
            }
            i3 = 4;
        }
        eprx.c(i3, eprvVar);
        eprx.b(evqs.A(basdVar.f()), eprvVar);
        evqs evqsVar2 = evqs.b;
        evqsVar2.getClass();
        eprvVar.copyOnWrite();
        eprw eprwVar = (eprw) eprvVar.instance;
        eprwVar.b |= 8;
        eprwVar.h = evqsVar2;
        eprw eprwVarA = eprx.a(eprvVar);
        enba enbaVar = enba.RECEIVING_MESSAGE;
        ccsrVar.d = null;
        ccsrVar.e = null;
        ccsrVar.f = null;
        ccsrVar.c = 2;
        objC = cbumVarA.f(ccepVar, eprwVarA, enbaVar, ccsrVar);
    }

    /* JADX DEBUG: Class process forced to load method for inline: epsc.a(epsa):epsb */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v6, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r9v10, resolved type: E */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0093, code lost:
    
        if (r11 != r1) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(basd basdVar, aubq aubqVar, String str, auhk auhkVar, fcxy fcxyVar) throws Throwable {
        ccss ccssVar;
        if (fcxyVar instanceof ccss) {
            ccssVar = (ccss) fcxyVar;
            int i = ccssVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccssVar.c = i - Integer.MIN_VALUE;
            } else {
                ccssVar = new ccss(this, fcxyVar);
            }
        }
        Object objC = ccssVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccssVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ccpm ccpmVar = this.b;
            ccssVar.d = basdVar;
            ccssVar.e = str;
            ccssVar.f = auhkVar;
            ccssVar.c = 1;
            objC = ccpmVar.c(aubqVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            epuq epuqVar = (epuq) objC;
            epun epunVar = (epun) epuqVar.b.get(0);
            epuc epucVar = epunVar.c == 4 ? (epuc) epunVar.d : epuc.a;
            evqs evqsVar = (epucVar.c == 9 ? (eprz) epucVar.d : eprz.a).b;
            evqsVar.getClass();
            return new ccsp(evqsVar, ((epun) epuqVar.b.get(0)).h);
        }
        auhkVar = ccssVar.f;
        str = ccssVar.e;
        basdVar = ccssVar.d;
        fctl.b(objC);
        cbum cbumVarA = cbun.a(this.c, (ccpl) objC, false, 6);
        ccep ccepVar = new ccep(str);
        epsa epsaVar = (epsa) epsb.a.createBuilder();
        epsaVar.getClass();
        epsc.d(epsaVar);
        if (auhkVar.ordinal() != 2) {
            Objects.toString(auhkVar);
            throw new IllegalArgumentException("Unsupported receipt type: ".concat(String.valueOf(auhkVar)));
        }
        epsc.c(epsaVar);
        epsc.b(evqs.A(basdVar.f()), epsaVar);
        epsb epsbVarA = epsc.a(epsaVar);
        enba enbaVar = enba.RECEIVING_MESSAGE;
        ccssVar.d = null;
        ccssVar.e = null;
        ccssVar.f = null;
        ccssVar.c = 2;
        objC = cbumVarA.g(ccepVar, epsbVarA, enbaVar, ccssVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:44:0x0097 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:46:0x0099 */
    /* JADX DEBUG: Multi-variable search result rejected for r14v0, resolved type: aubq */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: auhk */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: auhk */
    /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: auhk */
    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: auhk */
    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: auhk */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x007d, code lost:
    
        if (r0 == r7) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0091, code lost:
    
        if (r0 == r7) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0093, code lost:
    
        return r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(basd basdVar, aubq aubqVar, String str, auhk auhkVar, fcxy fcxyVar) throws Throwable {
        ccst ccstVar;
        auhk auhkVar2 = auhkVar;
        if (fcxyVar instanceof ccst) {
            ccstVar = (ccst) fcxyVar;
            int i = ccstVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccstVar.c = i - Integer.MIN_VALUE;
            } else {
                ccstVar = new ccst(this, fcxyVar);
            }
        }
        ccst ccstVar2 = ccstVar;
        Object objC = ccstVar2.a;
        Object obj = fcyl.a;
        int i2 = ccstVar2.c;
        try {
            if (i2 != 0) {
                try {
                    if (i2 == 1) {
                        auhk auhkVar3 = ccstVar2.e;
                        basd basdVar2 = ccstVar2.d;
                        fctl.b(objC);
                        return (ccsp) objC;
                    }
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    auhk auhkVar4 = ccstVar2.e;
                    basd basdVar3 = ccstVar2.d;
                    fctl.b(objC);
                    return (ccsp) objC;
                } catch (eqbs e) {
                    e = e;
                    auhkVar2 = basdVar;
                    basdVar = aubqVar;
                    ekrw ekrwVarJ = a.j();
                    ekrwVarJ.X(eksq.a, "BugleE2eeMls");
                    ekrd ekrdVar = (ekrd) ((ekrd) ekrwVarJ).g(e);
                    ekrdVar.X(cqnc.f, basdVar);
                    ekrdVar.X(cqnc.i, auhkVar2.name());
                    ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsMessageReceiptSignerImpl", "generateSignature", 144, "MlsRcsMessageReceiptSignerImpl.kt")).q("Failed to generate the MLS signature due to unexpected Zinnia error");
                    throw new ccsn(basdVar, auhkVar2, "unexpected Zinnia error", e);
                } catch (IllegalArgumentException e2) {
                    e = e2;
                    auhkVar2 = basdVar;
                    basdVar = aubqVar;
                    ekrw ekrwVarJ2 = a.j();
                    ekrwVarJ2.X(eksq.a, "BugleE2eeMls");
                    ekrd ekrdVar2 = (ekrd) ((ekrd) ekrwVarJ2).g(e);
                    ekrdVar2.X(cqnc.f, basdVar);
                    ekrdVar2.X(cqnc.i, auhkVar2.name());
                    ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsMessageReceiptSignerImpl", "generateSignature", 131, "MlsRcsMessageReceiptSignerImpl.kt")).q("Failed to generate the MLS signature due to unsupported receipt type");
                    throw new ccsn(basdVar, auhkVar2, "unsupported receipt type", e);
                }
            }
            fctl.b(objC);
            try {
                int iOrdinal = auhkVar2.ordinal();
                if (iOrdinal == 0) {
                    throw new IllegalArgumentException(a.l(auhkVar2, "Unsupported receipt type: "));
                }
                if (iOrdinal != 1) {
                    if (iOrdinal == 2) {
                        ccstVar2.d = basdVar;
                        ccstVar2.e = auhkVar2;
                        ccstVar2.c = 2;
                        objC = d(basdVar, aubqVar, str, auhkVar2, ccstVar2);
                    } else if (iOrdinal != 3) {
                        throw new fctg();
                    }
                }
                ccstVar2.d = basdVar;
                ccstVar2.e = auhkVar2;
                ccstVar2.c = 1;
                objC = c(basdVar, aubqVar, str, auhkVar2, ccstVar2);
            } catch (eqbs e3) {
                e = e3;
                ekrw ekrwVarJ3 = a.j();
                ekrwVarJ3.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar3 = (ekrd) ((ekrd) ekrwVarJ3).g(e);
                ekrdVar3.X(cqnc.f, basdVar);
                ekrdVar3.X(cqnc.i, auhkVar2.name());
                ((ekrd) ekrdVar3.h("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsMessageReceiptSignerImpl", "generateSignature", 144, "MlsRcsMessageReceiptSignerImpl.kt")).q("Failed to generate the MLS signature due to unexpected Zinnia error");
                throw new ccsn(basdVar, auhkVar2, "unexpected Zinnia error", e);
            } catch (IllegalArgumentException e4) {
                e = e4;
                ekrw ekrwVarJ22 = a.j();
                ekrwVarJ22.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar22 = (ekrd) ((ekrd) ekrwVarJ22).g(e);
                ekrdVar22.X(cqnc.f, basdVar);
                ekrdVar22.X(cqnc.i, auhkVar2.name());
                ((ekrd) ekrdVar22.h("com/google/android/apps/messaging/shared/e2ee/mls/outgoing/MlsRcsMessageReceiptSignerImpl", "generateSignature", 131, "MlsRcsMessageReceiptSignerImpl.kt")).q("Failed to generate the MLS signature due to unsupported receipt type");
                throw new ccsn(basdVar, auhkVar2, "unsupported receipt type", e);
            }
        } catch (eqbs e5) {
            e = e5;
        } catch (IllegalArgumentException e6) {
            e = e6;
        }
    }
}
