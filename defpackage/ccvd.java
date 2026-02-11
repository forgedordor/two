package defpackage;

import java.util.List;
import java.util.NoSuchElementException;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccvd {
    private static final ccep a = new ccep("group_id");
    private static final evqs b = evqs.A("epoch_authenticator");
    private final cbun c;
    private final ccpm d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccvd(ccob ccobVar, cbun cbunVar, ccpm ccpmVar, ahmf ahmfVar) {
        ccobVar.getClass();
        cbunVar.getClass();
        ccpmVar.getClass();
        ahmfVar.getClass();
        this.c = cbunVar;
        this.d = ccpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object d(String str) {
        ccpr ccprVar = (ccpr) ccps.a.createBuilder();
        ccprVar.getClass();
        ccpt.b(str, ccprVar);
        return cbun.a(this.c, this.d.a(ccpt.a(ccprVar)), true, 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(cbum cbumVar, fcxy fcxyVar) throws Throwable {
        ccva ccvaVar;
        if (fcxyVar instanceof ccva) {
            ccvaVar = (ccva) fcxyVar;
            int i = ccvaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccvaVar.c = i - Integer.MIN_VALUE;
            } else {
                ccvaVar = new ccva(this, fcxyVar);
            }
        }
        Object objD = ccvaVar.a;
        Object obj = fcyl.a;
        int i2 = ccvaVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            ccep ccepVar = a;
            enba enbaVar = enba.MAINTENANCE_SYNCLET;
            ccvaVar.c = 1;
            objD = cbumVar.d(ccepVar, enbaVar, ccvaVar);
            if (objD == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
        }
        ((Boolean) objD).booleanValue();
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Type inference failed for r1v31. Raw type applied. Possible types: java.util.Iterator<E>, java.util.Iterator */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01c9, code lost:
    
        if (a(r3, r9) != r2) goto L57;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d A[PHI: r1 r3 r4
      0x005d: PHI (r1v14 java.lang.Object) = (r1v13 java.lang.Object), (r1v1 java.lang.Object) binds: [B:29:0x00b7, B:16:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x005d: PHI (r3v8 java.lang.Object) = (r3v6 java.lang.Object), (r3v11 java.lang.Object) binds: [B:29:0x00b7, B:16:0x0056] A[DONT_GENERATE, DONT_INLINE]
      0x005d: PHI (r4v5 cbum) = (r4v19 cbum), (r4v20 cbum) binds: [B:29:0x00b7, B:16:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0090 A[PHI: r1 r3
      0x0090: PHI (r1v7 java.lang.Object) = (r1v6 java.lang.Object), (r1v1 java.lang.Object) binds: [B:24:0x008e, B:19:0x006b] A[DONT_GENERATE, DONT_INLINE]
      0x0090: PHI (r3v3 java.lang.Object) = (r3v2 java.lang.Object), (r3v5 java.lang.Object) binds: [B:24:0x008e, B:19:0x006b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r18v0, types: [ccvd] */
    /* JADX WARN: Type inference failed for: r3v17, types: [cbum] */
    /* JADX WARN: Type inference failed for: r3v21, types: [cbum] */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v16, types: [cbum] */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v21 */
    /* JADX WARN: Type inference failed for: r4v3, types: [cbum, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        ccvb ccvbVar;
        Object obj;
        Object objI;
        Object obj2;
        ?? r4;
        cbum cbumVar;
        Object objB;
        Object obj3;
        eprb eprbVar;
        Object obj4;
        evtg evtgVar;
        ?? r42;
        Object obj5;
        epte epteVar;
        ?? r3;
        if (fcxyVar instanceof ccvb) {
            ccvbVar = (ccvb) fcxyVar;
            int i = ccvbVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccvbVar.e = i - Integer.MIN_VALUE;
            } else {
                ccvbVar = new ccvb(this, fcxyVar);
            }
        }
        ccvb ccvbVar2 = ccvbVar;
        Object objD = ccvbVar2.c;
        fcyl fcylVar = fcyl.a;
        switch (ccvbVar2.e) {
            case 0:
                fctl.b(objD);
                ccvbVar2.e = 1;
                objD = d("0000000000");
                if (objD != fcylVar) {
                    obj = (cbum) objD;
                    ccvbVar2.a = obj;
                    ccvbVar2.e = 2;
                    objD = d("0000000001");
                    if (objD != fcylVar) {
                        cbum cbumVar2 = (cbum) objD;
                        ccvbVar2.a = obj;
                        ccvbVar2.b = cbumVar2;
                        ccvbVar2.e = 3;
                        objI = cbumVar2.i(2, enba.UNKNOWN_OPERATION, ccvbVar2);
                        if (objI != fcylVar) {
                            Object obj6 = obj;
                            obj2 = cbumVar2;
                            objD = objI;
                            r4 = obj6;
                            List list = ((ccfx) objD).a;
                            ccep ccepVar = a;
                            enba enbaVar = enba.MAINTENANCE_SYNCLET;
                            ccvbVar2.a = r4;
                            ccvbVar2.b = obj2;
                            ccvbVar2.e = 4;
                            objD = r4.c(ccepVar, list, enbaVar, ccvbVar2);
                            cbumVar = r4;
                            if (objD != fcylVar) {
                                cbum cbumVar3 = cbumVar;
                                Object obj7 = obj2;
                                eprb eprbVar2 = (eprb) objD;
                                cbwc cbwcVar = (cbwc) cbwd.a.createBuilder();
                                cbwcVar.getClass();
                                cbwf.e("commit_message_id", cbwcVar);
                                cbwd cbwdVarA = cbwf.a(cbwcVar);
                                evqs evqsVar = eprbVar2.b;
                                evqsVar.getClass();
                                cchc cchcVar = new cchc(evqsVar);
                                evqs evqsVar2 = b;
                                aubn aubnVar = (aubn) aubq.a.createBuilder();
                                aubnVar.getClass();
                                aubr.b("0000000000", aubnVar);
                                aubq aubqVarA = aubr.a(aubnVar);
                                enba enbaVar2 = enba.MAINTENANCE_SYNCLET;
                                ccvbVar2.a = cbumVar3;
                                ccvbVar2.b = obj7;
                                ccvbVar2.f = eprbVar2;
                                ccvbVar2.e = 5;
                                objB = cbuk.b(cbumVar3, cbwdVarA, cchcVar, evqsVar2, aubqVarA, enbaVar2, ccvbVar2, 64);
                                if (objB != fcylVar) {
                                    obj3 = cbumVar3;
                                    eprbVar = eprbVar2;
                                    objD = objB;
                                    obj4 = obj7;
                                    evtgVar = ((epuq) objD).b;
                                    evtgVar.getClass();
                                    if (((epun) fcva.N(evtgVar)).c == 5) {
                                        throw new IllegalStateException("Check failed.");
                                    }
                                    evqs evqsVar3 = eprbVar.c;
                                    evqsVar3.getClass();
                                    cbwc cbwcVar2 = (cbwc) cbwd.a.createBuilder();
                                    cbwcVar2.getClass();
                                    cbwf.e("welcome_message_id", cbwcVar2);
                                    cbwd cbwdVarA2 = cbwf.a(cbwcVar2);
                                    cchc cchcVar2 = new cchc(evqsVar3);
                                    evqs evqsVar4 = b;
                                    aubn aubnVar2 = (aubn) aubq.a.createBuilder();
                                    aubnVar2.getClass();
                                    aubr.b("0000000000", aubnVar2);
                                    aubq aubqVarA2 = aubr.a(aubnVar2);
                                    enba enbaVar3 = enba.MAINTENANCE_SYNCLET;
                                    ccvbVar2.a = obj3;
                                    ccvbVar2.b = obj4;
                                    ccvbVar2.f = null;
                                    ccvbVar2.e = 6;
                                    Object obj8 = obj3;
                                    ?? r32 = obj4;
                                    Object objB2 = cbuk.b(r32, cbwdVarA2, cchcVar2, evqsVar4, aubqVarA2, enbaVar3, ccvbVar2, 64);
                                    if (objB2 != fcylVar) {
                                        r42 = obj8;
                                        objD = objB2;
                                        obj5 = r32;
                                        evtg<epun> evtgVar2 = ((epuq) objD).b;
                                        evtgVar2.getClass();
                                        for (epun epunVar : evtgVar2) {
                                            if (epunVar.c == 3) {
                                                evqs evqsVar5 = (epunVar == null || (epteVar = (epte) epunVar.d) == null) ? null : epteVar.b;
                                                byte[] bytes = a.a.getBytes(fdfy.a);
                                                bytes.getClass();
                                                if (!fdbq.f(evqsVar5, evqs.x(bytes))) {
                                                    throw new IllegalStateException("Check failed.");
                                                }
                                                ccvbVar2.a = obj5;
                                                ccvbVar2.b = null;
                                                ccvbVar2.e = 7;
                                                r3 = obj5;
                                                if (a(r42, ccvbVar2) != fcylVar) {
                                                    ccvbVar2.a = null;
                                                    ccvbVar2.e = 8;
                                                    break;
                                                }
                                            }
                                        }
                                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                    }
                                }
                            }
                        }
                    }
                }
                return fcylVar;
            case 1:
                fctl.b(objD);
                obj = (cbum) objD;
                ccvbVar2.a = obj;
                ccvbVar2.e = 2;
                objD = d("0000000001");
                if (objD != fcylVar) {
                }
                return fcylVar;
            case 2:
                obj = ccvbVar2.a;
                fctl.b(objD);
                cbum cbumVar22 = (cbum) objD;
                ccvbVar2.a = obj;
                ccvbVar2.b = cbumVar22;
                ccvbVar2.e = 3;
                objI = cbumVar22.i(2, enba.UNKNOWN_OPERATION, ccvbVar2);
                if (objI != fcylVar) {
                }
                return fcylVar;
            case 3:
                obj2 = ccvbVar2.b;
                Object obj9 = ccvbVar2.a;
                fctl.b(objD);
                r4 = obj9;
                List list2 = ((ccfx) objD).a;
                ccep ccepVar2 = a;
                enba enbaVar4 = enba.MAINTENANCE_SYNCLET;
                ccvbVar2.a = r4;
                ccvbVar2.b = obj2;
                ccvbVar2.e = 4;
                objD = r4.c(ccepVar2, list2, enbaVar4, ccvbVar2);
                cbumVar = r4;
                if (objD != fcylVar) {
                }
                return fcylVar;
            case 4:
                obj2 = ccvbVar2.b;
                ?? r43 = ccvbVar2.a;
                fctl.b(objD);
                cbumVar = r43;
                cbum cbumVar32 = cbumVar;
                Object obj72 = obj2;
                eprb eprbVar22 = (eprb) objD;
                cbwc cbwcVar3 = (cbwc) cbwd.a.createBuilder();
                cbwcVar3.getClass();
                cbwf.e("commit_message_id", cbwcVar3);
                cbwd cbwdVarA3 = cbwf.a(cbwcVar3);
                evqs evqsVar6 = eprbVar22.b;
                evqsVar6.getClass();
                cchc cchcVar3 = new cchc(evqsVar6);
                evqs evqsVar22 = b;
                aubn aubnVar3 = (aubn) aubq.a.createBuilder();
                aubnVar3.getClass();
                aubr.b("0000000000", aubnVar3);
                aubq aubqVarA3 = aubr.a(aubnVar3);
                enba enbaVar22 = enba.MAINTENANCE_SYNCLET;
                ccvbVar2.a = cbumVar32;
                ccvbVar2.b = obj72;
                ccvbVar2.f = eprbVar22;
                ccvbVar2.e = 5;
                objB = cbuk.b(cbumVar32, cbwdVarA3, cchcVar3, evqsVar22, aubqVarA3, enbaVar22, ccvbVar2, 64);
                if (objB != fcylVar) {
                }
                return fcylVar;
            case 5:
                eprbVar = ccvbVar2.f;
                obj4 = ccvbVar2.b;
                obj3 = ccvbVar2.a;
                fctl.b(objD);
                evtgVar = ((epuq) objD).b;
                evtgVar.getClass();
                if (((epun) fcva.N(evtgVar)).c == 5) {
                }
                break;
            case 6:
                Object obj10 = ccvbVar2.b;
                Object obj11 = ccvbVar2.a;
                fctl.b(objD);
                obj5 = obj10;
                r42 = obj11;
                evtg<epun> evtgVar22 = ((epuq) objD).b;
                evtgVar22.getClass();
                while (r1.hasNext()) {
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            case 7:
                Object obj12 = ccvbVar2.a;
                fctl.b(objD);
                r3 = obj12;
                ccvbVar2.a = null;
                ccvbVar2.e = 8;
                break;
            case 8:
                fctl.b(objD);
                return fctx.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v4, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x008a, code lost:
    
        if (a(r2, r0) == r1) goto L35;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        ccvc ccvcVar;
        cbum cbumVar;
        List list;
        if (fcxyVar instanceof ccvc) {
            ccvcVar = (ccvc) fcxyVar;
            int i = ccvcVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccvcVar.d = i - Integer.MIN_VALUE;
            } else {
                ccvcVar = new ccvc(this, fcxyVar);
            }
        }
        Object objD = ccvcVar.b;
        Object obj = fcyl.a;
        int i2 = ccvcVar.d;
        if (i2 == 0) {
            fctl.b(objD);
            ccvcVar.d = 1;
            objD = d("0000000000");
            if (objD != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            fctl.b(objD);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objD);
                return fctx.a;
            }
            Object obj2 = ccvcVar.a;
            fctl.b(objD);
            cbumVar = obj2;
            list = ((ccfx) objD).a;
            if (list.size() == 10) {
                throw new ccuy(list.size());
            }
            String[] strArr = ccha.a;
            ccgx ccgxVar = new ccgx(ccha.a);
            ccgxVar.A("runGenerateKeyPackagesTest");
            int iH = ccgxVar.b().h();
            if (iH < 10) {
                throw new ccuz(iH);
            }
            ccvcVar.a = null;
            ccvcVar.d = 3;
        }
        cbum cbumVar2 = (cbum) objD;
        enba enbaVar = enba.MAINTENANCE_SYNCLET;
        ccvcVar.a = cbumVar2;
        ccvcVar.d = 2;
        objD = cbumVar2.i(11, enbaVar, ccvcVar);
        cbumVar = cbumVar2;
        if (objD != obj) {
            list = ((ccfx) objD).a;
            if (list.size() == 10) {
            }
        }
        return obj;
    }
}
