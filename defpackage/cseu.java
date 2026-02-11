package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cseu {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/enforcement/SpamVerdictEnforcement");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    private final fcsu e;
    private final fcsu f;
    private final fcsu g;
    private final fcsu h;
    private final fcsu i;
    private final fcsu j;
    private final fcsu k;
    private final fcsu l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cseu(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        fcsuVar11.getClass();
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
        this.b = fcsuVar4;
        this.h = fcsuVar5;
        this.i = fcsuVar6;
        this.c = fcsuVar7;
        this.d = fcsuVar8;
        this.j = fcsuVar9;
        this.k = fcsuVar10;
        this.l = fcsuVar11;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x023b, code lost:
    
        if (r4 != r6) goto L103;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ec, code lost:
    
        if (r4 == r6) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0120, code lost:
    
        if (r4 == r6) goto L146;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x020c, code lost:
    
        if (r4 != r6) goto L93;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02e4 A[PHI: r1 r2 r3
      0x02e4: PHI (r1v25 csev) = (r1v4 csev), (r1v4 csev), (r1v11 csev), (r1v19 csev), (r1v23 csev), (r1v30 csev) binds: [B:68:0x019c, B:70:0x01a0, B:107:0x0252, B:106:0x0247, B:130:0x02e1, B:129:0x02cd] A[DONT_GENERATE, DONT_INLINE]
      0x02e4: PHI (r2v45 eykc) = (r2v3 eykc), (r2v3 eykc), (r2v8 eykc), (r2v27 eykc), (r2v33 eykc), (r2v48 eykc) binds: [B:68:0x019c, B:70:0x01a0, B:107:0x0252, B:106:0x0247, B:130:0x02e1, B:129:0x02cd] A[DONT_GENERATE, DONT_INLINE]
      0x02e4: PHI (r3v25 boolean) = (r3v4 boolean), (r3v4 boolean), (r3v9 boolean), (r3v18 boolean), (r3v23 boolean), (r3v40 boolean) binds: [B:68:0x019c, B:70:0x01a0, B:107:0x0252, B:106:0x0247, B:130:0x02e1, B:129:0x02cd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0369  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(csev csevVar, eykc eykcVar, boolean z, boolean z2, fcxy fcxyVar) throws Throwable {
        cseq cseqVar;
        cspo cspoVar;
        csev csevVar2;
        boolean z3;
        csev csevVar3;
        boolean z4;
        eykc eykcVar2;
        csny csnyVar;
        csoc csocVar;
        csob csobVarC;
        bvdk bvdkVarS;
        bvdk bvdkVar;
        boolean z5;
        eykc eykcVar3;
        csoc csocVar2;
        bakt baktVar;
        ConversationIdType conversationIdType;
        bvdk bvdkVar2;
        eykc eykcVar4;
        csch cschVar;
        csny csnyVar2;
        Object objC;
        csev csevVar4;
        csny csnyVar3;
        csrt csrtVar;
        csev csevVar5 = csevVar;
        eykc eykcVar5 = eykcVar;
        boolean z6 = z2;
        if (fcxyVar instanceof cseq) {
            cseqVar = (cseq) fcxyVar;
            int i = cseqVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                cseqVar.f = i - Integer.MIN_VALUE;
            } else {
                cseqVar = new cseq(this, fcxyVar);
            }
        }
        Object objC2 = cseqVar.d;
        fcyl fcylVar = fcyl.a;
        switch (cseqVar.f) {
            case 0:
                fctl.b(objC2);
                if (eykcVar5 == eykc.DO_NOTHING || !z) {
                    if (eykcVar5 == eykc.MOVE_TO_SPAM_FOLDER) {
                        if (csds.a().booleanValue()) {
                            csny csnyVar4 = csevVar5.a.a;
                            if (csnyVar4 != null && csnyVar4.j(bvdk.SPAM_FOLDER, elka.CONVERSATION_FROM_SPAM_DETECTION)) {
                                ((acgu) this.i.b()).a(11);
                            }
                        } else if (((cpgf) this.h.b()).b(csevVar5.g, bvdk.SPAM_FOLDER, elka.CONVERSATION_FROM_SPAM_DETECTION, false)) {
                            ((acgu) this.i.b()).a(11);
                        }
                    }
                    if (eykcVar5 != eykc.ALLOW || (cspoVar = csevVar5.o) == null) {
                        if (csds.a().booleanValue()) {
                            if (!z6 && fcwm.d(eykc.SHOW_WARNING, eykc.MOVE_TO_SPAM_FOLDER, eykc.ALLOW).contains(eykcVar5)) {
                                fdkf fdkfVar = csevVar5.a.c;
                                cseqVar.g = csevVar5;
                                cseqVar.h = eykcVar5;
                                cseqVar.a = null;
                                cseqVar.b = null;
                                cseqVar.f = 8;
                                objC2 = fdkfVar.c(cseqVar);
                                if (objC2 != fcylVar) {
                                    eykcVar4 = eykcVar5;
                                    if (objC2 != null && (csnyVar2 = (cschVar = csevVar5.a).a) != null) {
                                        csrt csrtVar2 = (csrt) this.j.b();
                                        fdkf fdkfVar2 = cschVar.c;
                                        cseqVar.g = csevVar5;
                                        cseqVar.h = eykcVar4;
                                        cseqVar.a = csrtVar2;
                                        cseqVar.b = csnyVar2;
                                        cseqVar.f = 9;
                                        objC = fdkfVar2.c(cseqVar);
                                        if (objC != fcylVar) {
                                            csevVar4 = csevVar5;
                                            csnyVar3 = csnyVar2;
                                            csrtVar = csrtVar2;
                                            objC2 = objC;
                                            eykc eykcVar6 = eykcVar4;
                                            objC2.getClass();
                                            cspj cspjVar = csevVar4.a.r;
                                            csnyVar3.getClass();
                                            eykcVar6.getClass();
                                            auvw.k(csrtVar.f, null, null, new csrq(csrtVar, (csoc) objC2, csnyVar3, eykcVar6, cspjVar, null), 3);
                                        }
                                    }
                                }
                            }
                        } else if (!z6 && fcwm.d(eykc.SHOW_WARNING, eykc.MOVE_TO_SPAM_FOLDER, eykc.ALLOW).contains(eykcVar5) && csevVar5.o != null) {
                            csrt csrtVar3 = (csrt) this.j.b();
                            String str = csevVar5.k;
                            str.getClass();
                            ConversationIdType conversationIdType2 = csevVar5.g;
                            cspj cspjVar2 = csevVar5.a.r;
                            conversationIdType2.getClass();
                            eykcVar5.getClass();
                            if (str.length() <= 0) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            auvw.k(csrtVar3.f, null, null, new csrp(csrtVar3, str, conversationIdType2, eykcVar5, cspjVar2, null), 3);
                        }
                    } else if (csds.a().booleanValue()) {
                        fdkf fdkfVar3 = csevVar5.a.c;
                        cseqVar.g = csevVar5;
                        cseqVar.h = eykcVar5;
                        cseqVar.c = z6;
                        cseqVar.f = 3;
                        objC2 = fdkfVar3.c(cseqVar);
                        if (objC2 != fcylVar) {
                            csevVar3 = csevVar5;
                            z4 = z6;
                            eykcVar2 = eykcVar5;
                            csnyVar = csevVar3.a.a;
                            csocVar = (csoc) objC2;
                            if (csocVar != null && (csobVarC = csocVar.c()) != null && !csobVarC.a) {
                                if (csnyVar == null) {
                                    cspf cspfVar = (cspf) csnyVar;
                                    bvdkVarS = ((bakt) cspfVar.d.b()).s(cspfVar.g);
                                } else {
                                    bvdkVarS = null;
                                }
                                if (bvdkVarS == bvdk.SPAM_FOLDER) {
                                    bvdkVar = bvdk.UNARCHIVED;
                                    if (!csocVar.h()) {
                                        csjd csjdVar = (csjd) this.k.b();
                                        cseqVar.g = csevVar3;
                                        cseqVar.h = eykcVar2;
                                        cseqVar.a = csnyVar;
                                        cseqVar.b = bvdkVar;
                                        cseqVar.c = z4;
                                        cseqVar.f = 5;
                                        objC2 = csjdVar.b(csevVar3.a, cseqVar);
                                        break;
                                    } else {
                                        fdkf fdkfVarF = csnyVar.f();
                                        if (fdkfVarF != null) {
                                            cseqVar.g = csevVar3;
                                            cseqVar.h = eykcVar2;
                                            cseqVar.a = csnyVar;
                                            cseqVar.b = bvdkVar;
                                            cseqVar.c = z4;
                                            cseqVar.f = 4;
                                            objC2 = fdkfVarF.c(cseqVar);
                                            break;
                                        }
                                        if (z5) {
                                            bvdkVar = bvdk.BLOCKED_FOLDER;
                                            boolean z7 = z4;
                                            csevVar5 = csevVar3;
                                            csnyVar.j(bvdkVar, elka.CONVERSATION_FROM_SPAM_DETECTION);
                                            z6 = z7;
                                            eykcVar5 = eykcVar2;
                                            if (csds.a().booleanValue()) {
                                            }
                                        }
                                        csjd csjdVar2 = (csjd) this.k.b();
                                        cseqVar.g = csevVar3;
                                        cseqVar.h = eykcVar2;
                                        cseqVar.a = csnyVar;
                                        cseqVar.b = bvdkVar;
                                        cseqVar.c = z4;
                                        cseqVar.f = 5;
                                        objC2 = csjdVar2.b(csevVar3.a, cseqVar);
                                    }
                                }
                            }
                            z6 = z4;
                            eykcVar5 = eykcVar2;
                            csevVar5 = csevVar3;
                            if (csds.a().booleanValue()) {
                            }
                        }
                    } else {
                        csqi csqiVar = (csqi) this.f.b();
                        cseqVar.g = csevVar5;
                        cseqVar.h = eykcVar5;
                        cseqVar.c = z6;
                        cseqVar.f = 6;
                        objC2 = csqiVar.c(cspoVar, cseqVar);
                        if (objC2 != fcylVar) {
                            csevVar2 = csevVar5;
                            z3 = z6;
                            eykcVar3 = eykcVar5;
                            csocVar2 = (csoc) objC2;
                            if (csocVar2 != null && !csocVar2.k()) {
                                fcsu fcsuVar = this.g;
                                baktVar = (bakt) fcsuVar.b();
                                conversationIdType = csevVar2.g;
                                if (baktVar.s(conversationIdType) == bvdk.SPAM_FOLDER) {
                                    bvdk bvdkVar3 = bvdk.UNARCHIVED;
                                    if (csocVar2.h() && ((bakt) fcsuVar.b()).d(conversationIdType) == 1) {
                                        bvdkVar2 = bvdk.BLOCKED_FOLDER;
                                        boolean z8 = z3;
                                        csevVar5 = csevVar2;
                                        ((cpgf) this.h.b()).b(csevVar5.g, bvdkVar2, elka.CONVERSATION_FROM_SPAM_DETECTION, false);
                                        eykcVar5 = eykcVar3;
                                        z6 = z8;
                                        if (csds.a().booleanValue()) {
                                        }
                                    } else {
                                        csjd csjdVar3 = (csjd) this.k.b();
                                        csch cschVar2 = csevVar2.a;
                                        cseqVar.g = csevVar2;
                                        cseqVar.h = eykcVar3;
                                        cseqVar.a = bvdkVar3;
                                        cseqVar.c = z3;
                                        cseqVar.f = 7;
                                        objC2 = csjdVar3.b(cschVar2, cseqVar);
                                        if (objC2 != fcylVar) {
                                            bvdkVar2 = bvdkVar3;
                                            if (((Boolean) objC2).booleanValue()) {
                                                bvdkVar2 = bvdk.CROSS_COUNTRY_FOLDER;
                                            }
                                            boolean z82 = z3;
                                            csevVar5 = csevVar2;
                                            ((cpgf) this.h.b()).b(csevVar5.g, bvdkVar2, elka.CONVERSATION_FROM_SPAM_DETECTION, false);
                                            eykcVar5 = eykcVar3;
                                            z6 = z82;
                                            if (csds.a().booleanValue()) {
                                            }
                                        }
                                    }
                                }
                            }
                            eykcVar5 = eykcVar3;
                            z6 = z3;
                            csevVar5 = csevVar2;
                            if (csds.a().booleanValue()) {
                            }
                        }
                    }
                    return fcylVar;
                }
                if (eykcVar5 == eykc.ALLOW) {
                    if (csds.a().booleanValue()) {
                        fdkf fdkfVar4 = csevVar5.a.c;
                        cseqVar.g = csevVar5;
                        cseqVar.h = eykcVar5;
                        cseqVar.c = z6;
                        cseqVar.f = 1;
                        objC2 = fdkfVar4.c(cseqVar);
                        break;
                    } else {
                        ((csea) this.b.b()).k(csevVar5.o);
                        if (eykcVar5 == eykc.MOVE_TO_SPAM_FOLDER) {
                        }
                        if (eykcVar5 != eykc.ALLOW) {
                            if (csds.a().booleanValue()) {
                            }
                        }
                    }
                } else if (csds.a().booleanValue()) {
                    fdkf fdkfVar5 = csevVar5.a.c;
                    cseqVar.g = csevVar5;
                    cseqVar.h = eykcVar5;
                    cseqVar.c = z6;
                    cseqVar.f = 2;
                    objC2 = fdkfVar5.c(cseqVar);
                    break;
                } else {
                    ((csea) this.b.b()).j(csevVar5.o, csevVar5.b, csevVar5.l == eoff.SPAM);
                    if (eykcVar5 == eykc.MOVE_TO_SPAM_FOLDER) {
                    }
                    if (eykcVar5 != eykc.ALLOW) {
                    }
                }
                return fctx.a;
            case 1:
                boolean z9 = cseqVar.c;
                eykcVar5 = cseqVar.h;
                csev csevVar6 = cseqVar.g;
                fctl.b(objC2);
                z6 = z9;
                csevVar5 = csevVar6;
                csoc csocVar3 = (csoc) objC2;
                if (csocVar3 != null) {
                    csocVar3.m();
                }
                if (eykcVar5 == eykc.MOVE_TO_SPAM_FOLDER) {
                }
                if (eykcVar5 != eykc.ALLOW) {
                }
                return fctx.a;
            case 2:
                boolean z10 = cseqVar.c;
                eykcVar5 = cseqVar.h;
                csev csevVar7 = cseqVar.g;
                fctl.b(objC2);
                z6 = z10;
                csevVar5 = csevVar7;
                csoc csocVar4 = (csoc) objC2;
                if (csocVar4 != null) {
                    csocVar4.n(csevVar5.b, csevVar5.l == eoff.SPAM);
                }
                if (eykcVar5 == eykc.MOVE_TO_SPAM_FOLDER) {
                }
                if (eykcVar5 != eykc.ALLOW) {
                }
                return fctx.a;
            case 3:
                z4 = cseqVar.c;
                eykcVar5 = cseqVar.h;
                csev csevVar8 = cseqVar.g;
                fctl.b(objC2);
                csevVar3 = csevVar8;
                eykcVar2 = eykcVar5;
                csnyVar = csevVar3.a.a;
                csocVar = (csoc) objC2;
                if (csocVar != null) {
                    if (csnyVar == null) {
                    }
                    if (bvdkVarS == bvdk.SPAM_FOLDER) {
                    }
                    break;
                }
                z6 = z4;
                eykcVar5 = eykcVar2;
                csevVar5 = csevVar3;
                if (csds.a().booleanValue()) {
                }
                return fctx.a;
            case 4:
                z4 = cseqVar.c;
                bvdkVar = (bvdk) cseqVar.b;
                csnyVar = (csny) cseqVar.a;
                eykcVar2 = cseqVar.h;
                csevVar3 = cseqVar.g;
                fctl.b(objC2);
                List list = (List) objC2;
                z5 = list != null && list.size() == 1;
                if (z5) {
                }
                csjd csjdVar22 = (csjd) this.k.b();
                cseqVar.g = csevVar3;
                cseqVar.h = eykcVar2;
                cseqVar.a = csnyVar;
                cseqVar.b = bvdkVar;
                cseqVar.c = z4;
                cseqVar.f = 5;
                objC2 = csjdVar22.b(csevVar3.a, cseqVar);
                break;
            case 5:
                z4 = cseqVar.c;
                bvdkVar = (bvdk) cseqVar.b;
                csnyVar = (csny) cseqVar.a;
                eykcVar2 = cseqVar.h;
                csevVar3 = cseqVar.g;
                fctl.b(objC2);
                if (((Boolean) objC2).booleanValue()) {
                    bvdkVar = bvdk.CROSS_COUNTRY_FOLDER;
                }
                boolean z72 = z4;
                csevVar5 = csevVar3;
                csnyVar.j(bvdkVar, elka.CONVERSATION_FROM_SPAM_DETECTION);
                z6 = z72;
                eykcVar5 = eykcVar2;
                if (csds.a().booleanValue()) {
                }
                return fctx.a;
            case 6:
                z3 = cseqVar.c;
                eykcVar5 = cseqVar.h;
                csev csevVar9 = cseqVar.g;
                fctl.b(objC2);
                csevVar2 = csevVar9;
                eykcVar3 = eykcVar5;
                csocVar2 = (csoc) objC2;
                if (csocVar2 != null) {
                    fcsu fcsuVar2 = this.g;
                    baktVar = (bakt) fcsuVar2.b();
                    conversationIdType = csevVar2.g;
                    if (baktVar.s(conversationIdType) == bvdk.SPAM_FOLDER) {
                    }
                    break;
                }
                eykcVar5 = eykcVar3;
                z6 = z3;
                csevVar5 = csevVar2;
                if (csds.a().booleanValue()) {
                }
                return fctx.a;
            case 7:
                z3 = cseqVar.c;
                bvdkVar2 = (bvdk) cseqVar.a;
                eykcVar3 = cseqVar.h;
                csevVar2 = cseqVar.g;
                fctl.b(objC2);
                if (((Boolean) objC2).booleanValue()) {
                }
                boolean z822 = z3;
                csevVar5 = csevVar2;
                ((cpgf) this.h.b()).b(csevVar5.g, bvdkVar2, elka.CONVERSATION_FROM_SPAM_DETECTION, false);
                eykcVar5 = eykcVar3;
                z6 = z822;
                if (csds.a().booleanValue()) {
                }
                return fctx.a;
            case 8:
                eykc eykcVar7 = cseqVar.h;
                csev csevVar10 = cseqVar.g;
                fctl.b(objC2);
                eykcVar4 = eykcVar7;
                csevVar5 = csevVar10;
                if (objC2 != null) {
                    csrt csrtVar22 = (csrt) this.j.b();
                    fdkf fdkfVar22 = cschVar.c;
                    cseqVar.g = csevVar5;
                    cseqVar.h = eykcVar4;
                    cseqVar.a = csrtVar22;
                    cseqVar.b = csnyVar2;
                    cseqVar.f = 9;
                    objC = fdkfVar22.c(cseqVar);
                    if (objC != fcylVar) {
                    }
                    return fcylVar;
                }
                return fctx.a;
            case 9:
                csny csnyVar5 = (csny) cseqVar.b;
                csrt csrtVar4 = (csrt) cseqVar.a;
                eykcVar4 = cseqVar.h;
                csevVar4 = cseqVar.g;
                fctl.b(objC2);
                csnyVar3 = csnyVar5;
                csrtVar = csrtVar4;
                eykc eykcVar62 = eykcVar4;
                objC2.getClass();
                cspj cspjVar3 = csevVar4.a.r;
                csnyVar3.getClass();
                eykcVar62.getClass();
                auvw.k(csrtVar.f, null, null, new csrq(csrtVar, (csoc) objC2, csnyVar3, eykcVar62, cspjVar3, null), 3);
                return fctx.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(csev csevVar, fcxy fcxyVar) throws Throwable {
        cser cserVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof cser) {
            cserVar = (cser) fcxyVar;
            int i = cserVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cserVar.c = i - Integer.MIN_VALUE;
            } else {
                cserVar = new cser(this, fcxyVar);
            }
        }
        Object obj = cserVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cserVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = cserVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        eieu eieuVarH = eiiy.h("SpamVerdictEnforcement.enforceVerdict");
        try {
            Object objB = this.l.b();
            objB.getClass();
            fcyh fcyhVarA = eicg.a((fcyh) objB);
            cses csesVar = new cses(null, csevVar, this);
            cserVar.d = eieuVarH;
            cserVar.c = 1;
            Object objA = fdin.a(fcyhVarA, csesVar, cserVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            obj = objA;
            eieuVar = eieuVarH;
            fczl.a(eieuVar, null);
            return obj;
        } catch (Throwable th4) {
            th = th4;
            eieuVar = eieuVarH;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(csev csevVar, fcxy fcxyVar) {
        cset csetVar;
        List listA;
        csev csevVar2;
        crvg crvgVar;
        List list;
        if (fcxyVar instanceof cset) {
            csetVar = (cset) fcxyVar;
            int i = csetVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                csetVar.d = i - Integer.MIN_VALUE;
            } else {
                csetVar = new cset(this, fcxyVar);
            }
        }
        Object obj = csetVar.b;
        Object obj2 = fcyl.a;
        int i2 = csetVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            if (csds.a().booleanValue()) {
                cspl csplVar = (cspl) csevVar.a.r.a;
                listA = ((csqg) csplVar.a.b()).b(csplVar.c, csplVar.e);
            } else {
                listA = csdy.a((csea) this.b.b(), csevVar.f, null, 2);
            }
            List list2 = listA;
            crvg crvgVar2 = (crvg) this.e.b();
            csetVar.e = csevVar;
            csetVar.a = list2;
            csetVar.f = crvgVar2;
            csetVar.d = 1;
            Object objB = crvgVar2.e.b();
            objB.getClass();
            Object objA = fdin.a(eicg.a((fcyh) objB), new crvf(null, crvgVar2), csetVar);
            if (objA != obj2) {
                objA = fctx.a;
            }
            if (objA != obj2) {
                csevVar2 = csevVar;
                crvgVar = crvgVar2;
                list = list2;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        crvgVar = csetVar.f;
        Object obj3 = csetVar.a;
        csevVar2 = csetVar.e;
        fctl.b(obj);
        list = obj3;
        crus crusVar = (crus) crvgVar.h.get();
        crus crusVar2 = crusVar;
        if (crusVar == null) {
            crusVar2 = (crus) crvg.b.a();
        }
        csetVar.e = null;
        csetVar.a = null;
        csetVar.f = null;
        csetVar.d = 2;
        Object objC = crusVar2.c(csevVar2, list, csetVar);
        return objC == obj2 ? obj2 : objC;
    }
}
