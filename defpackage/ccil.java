package defpackage;

import j$.util.DesugarCollections;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccil {
    public final cmfo a;
    public final int b;
    private final String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccil(cmgk cmgkVar, String str, int i) {
        cmgkVar.getClass();
        str.getClass();
        this.c = str;
        this.b = i;
        cmgg cmggVarC = cmgh.c();
        cmggVarC.d(cmfn.MLS_STATE);
        cmggVarC.g(str);
        cmggVarC.b(true);
        cmggVarC.f(cchw.a);
        this.a = cmgkVar.a(cmggVarC.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String m(int i, int i2) {
        return ccin.a(i) + "_" + cccs.a(i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(fcxy fcxyVar) {
        return h(3, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(fcxy fcxyVar) {
        return i(3, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(fcxy fcxyVar) {
        return j(3, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object d(fcxy fcxyVar) {
        return k(3, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        ccij ccijVar;
        if (fcxyVar instanceof ccij) {
            ccijVar = (ccij) fcxyVar;
            int i = ccijVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccijVar.c = i - Integer.MIN_VALUE;
            } else {
                ccijVar = new ccij(this, fcxyVar);
            }
        }
        Object objC = ccijVar.a;
        Object obj = fcyl.a;
        switch (ccijVar.c) {
            case 0:
                fctl.b(objC);
                ccijVar.c = 1;
                objC = c(ccijVar);
                if (objC != obj) {
                    if (objC != null) {
                        ccijVar.c = 2;
                        objC = d(ccijVar);
                        if (objC != obj) {
                            if (objC != null) {
                                ccijVar.c = 3;
                                objC = a(ccijVar);
                                if (objC != obj) {
                                    if (objC != null) {
                                        ccijVar.c = 4;
                                        objC = a(ccijVar);
                                        if (objC != obj) {
                                            objC.getClass();
                                            if ((((cccq) objC).b & 1) != 0) {
                                                ccijVar.c = 5;
                                                objC = a(ccijVar);
                                                if (objC != obj) {
                                                    objC.getClass();
                                                    if (((cccq) objC).d.size() > 0) {
                                                        ccijVar.c = 6;
                                                        Object objF = f(ccijVar);
                                                        if (objF != obj) {
                                                            return objF;
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return false;
                }
                return obj;
            case 1:
                fctl.b(objC);
                if (objC != null) {
                }
                return false;
            case 2:
                fctl.b(objC);
                if (objC != null) {
                }
                return false;
            case 3:
                fctl.b(objC);
                if (objC != null) {
                }
                return false;
            case 4:
                fctl.b(objC);
                objC.getClass();
                if ((((cccq) objC).b & 1) != 0) {
                }
                return false;
            case 5:
                fctl.b(objC);
                objC.getClass();
                if (((cccq) objC).d.size() > 0) {
                }
                return false;
            case 6:
                fctl.b(objC);
                return objC;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object f(fcxy fcxyVar) {
        return l(3, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object g(final ccio ccioVar, fcxy fcxyVar) {
        final String strM = m(3, this.b);
        Object objD = this.a.d(new fdap() { // from class: cchz
            /* JADX DEBUG: Class process forced to load method for inline: cchx.a(cchs):ccht */
            /* JADX DEBUG: Class process forced to load method for inline: cchy.c(cchr):void */
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                cchw cchwVar = (cchw) obj;
                cchwVar.getClass();
                cchr cchrVar = (cchr) cchwVar.toBuilder();
                cchrVar.getClass();
                DesugarCollections.unmodifiableMap(DesugarCollections.unmodifiableMap(((cchw) cchrVar.instance).b)).getClass();
                ccht cchtVar = ccht.a;
                evub evubVar = cchwVar.b;
                String str = strM;
                if (evubVar.containsKey(str)) {
                    cchtVar = (ccht) evubVar.get(str);
                }
                ccio ccioVar2 = ccioVar;
                cchtVar.getClass();
                cchs cchsVar = (cchs) cchtVar.toBuilder();
                cchsVar.getClass();
                cchsVar.copyOnWrite();
                ((ccht) cchsVar.instance).d = ccioVar2.a;
                cchsVar.copyOnWrite();
                ((ccht) cchsVar.instance).e = ccioVar2.b;
                cchy.b(str, cchx.a(cchsVar), cchrVar);
                return cchy.a(cchrVar);
            }
        }, fcxyVar);
        fcyl fcylVar = fcyl.a;
        if (objD != fcylVar) {
            objD = fctx.a;
        }
        return objD == fcylVar ? objD : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(int i, fcxy fcxyVar) throws Throwable {
        ccif ccifVar;
        String strM;
        if (fcxyVar instanceof ccif) {
            ccifVar = (ccif) fcxyVar;
            int i2 = ccifVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ccifVar.c = i2 - Integer.MIN_VALUE;
            } else {
                ccifVar = new ccif(this, fcxyVar);
            }
        }
        Object objC = ccifVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = ccifVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            strM = m(i, this.b);
            cmfo cmfoVar = this.a;
            ccifVar.d = strM;
            ccifVar.c = 1;
            objC = cmfoVar.c(ccifVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strM = ccifVar.d;
            fctl.b(objC);
        }
        ccht cchtVar = (ccht) DesugarCollections.unmodifiableMap(((cchw) objC).b).get(strM);
        if (cchtVar == null) {
            return null;
        }
        cccq cccqVar = cchtVar.h;
        return cccqVar == null ? cccq.a : cccqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(int i, fcxy fcxyVar) throws Throwable {
        ccig ccigVar;
        String strM;
        if (fcxyVar instanceof ccig) {
            ccigVar = (ccig) fcxyVar;
            int i2 = ccigVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ccigVar.c = i2 - Integer.MIN_VALUE;
            } else {
                ccigVar = new ccig(this, fcxyVar);
            }
        }
        Object objC = ccigVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = ccigVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            strM = m(i, this.b);
            cmfo cmfoVar = this.a;
            ccigVar.d = strM;
            ccigVar.c = 1;
            objC = cmfoVar.c(ccigVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strM = ccigVar.d;
            fctl.b(objC);
        }
        ccht cchtVar = (ccht) DesugarCollections.unmodifiableMap(((cchw) objC).b).get(strM);
        if (cchtVar == null) {
            return null;
        }
        String str = cchtVar.i;
        str.getClass();
        return new cccv(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(int i, fcxy fcxyVar) throws Throwable {
        ccih ccihVar;
        String strM;
        if (fcxyVar instanceof ccih) {
            ccihVar = (ccih) fcxyVar;
            int i2 = ccihVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ccihVar.c = i2 - Integer.MIN_VALUE;
            } else {
                ccihVar = new ccih(this, fcxyVar);
            }
        }
        Object objC = ccihVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = ccihVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            strM = m(i, this.b);
            cmfo cmfoVar = this.a;
            ccihVar.d = strM;
            ccihVar.c = 1;
            objC = cmfoVar.c(ccihVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strM = ccihVar.d;
            fctl.b(objC);
        }
        ccht cchtVar = (ccht) DesugarCollections.unmodifiableMap(((cchw) objC).b).get(strM);
        if (cchtVar == null) {
            return null;
        }
        evqs evqsVar = cchtVar.f;
        evqsVar.getClass();
        evqs evqsVar2 = cchtVar.g;
        evqsVar2.getClass();
        return new ccio(evqsVar, evqsVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(int i, fcxy fcxyVar) throws Throwable {
        ccii cciiVar;
        String strM;
        if (fcxyVar instanceof ccii) {
            cciiVar = (ccii) fcxyVar;
            int i2 = cciiVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cciiVar.c = i2 - Integer.MIN_VALUE;
            } else {
                cciiVar = new ccii(this, fcxyVar);
            }
        }
        Object objC = cciiVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = cciiVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            strM = m(i, this.b);
            cmfo cmfoVar = this.a;
            cciiVar.d = strM;
            cciiVar.c = 1;
            objC = cmfoVar.c(cciiVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strM = cciiVar.d;
            fctl.b(objC);
        }
        ccht cchtVar = (ccht) DesugarCollections.unmodifiableMap(((cchw) objC).b).get(strM);
        if (cchtVar == null) {
            return null;
        }
        evqs evqsVar = cchtVar.d;
        evqsVar.getClass();
        evqs evqsVar2 = cchtVar.e;
        evqsVar2.getClass();
        return new ccio(evqsVar, evqsVar2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object l(int i, fcxy fcxyVar) throws Throwable {
        ccik ccikVar;
        String strM;
        int iA;
        int iA2;
        if (fcxyVar instanceof ccik) {
            ccikVar = (ccik) fcxyVar;
            int i2 = ccikVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ccikVar.c = i2 - Integer.MIN_VALUE;
            } else {
                ccikVar = new ccik(this, fcxyVar);
            }
        }
        Object objC = ccikVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = ccikVar.c;
        boolean z = true;
        if (i3 == 0) {
            fctl.b(objC);
            strM = m(i, this.b);
            cmfo cmfoVar = this.a;
            ccikVar.d = strM;
            ccikVar.c = 1;
            objC = cmfoVar.c(ccikVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            strM = ccikVar.d;
            fctl.b(objC);
        }
        ccht cchtVar = (ccht) DesugarCollections.unmodifiableMap(((cchw) objC).b).get(strM);
        if ((cchtVar == null || (iA2 = cchv.a(cchtVar.c)) == 0 || iA2 != 3) && (cchtVar == null || (iA = cchv.a(cchtVar.c)) == 0 || iA != 4)) {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
