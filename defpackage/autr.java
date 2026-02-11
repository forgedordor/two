package defpackage;

import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class autr implements autn {
    private static final cqce a = cqce.g("BugleCmsFolsom", "CmsUserEncryptionEligibilityCheckerImpl");
    private final fcsu b;
    private final Optional c;
    private final aurx d;
    private final cpgl e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public autr(fdjx fdjxVar, cpgn cpgnVar, fcsu fcsuVar, Optional optional, aurx aurxVar) {
        fdjxVar.getClass();
        cpgnVar.getClass();
        fcsuVar.getClass();
        aurxVar.getClass();
        this.b = fcsuVar;
        this.c = optional;
        this.d = aurxVar;
        this.e = cpgnVar.a(cpgm.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void d(ausn ausnVar) {
        cqbd cqbdVarC = a.c();
        cqbdVarC.A("UserEncryptionEligibility", ausnVar.name());
        cqbdVarC.I(ausnVar == ausn.g ? "Device is eligible for user encrypted backup." : "Device is not eligible for user encrypted backup.");
        cqbdVarC.r();
        e(ausnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e(ausn ausnVar) {
        ((ains) this.b.b()).e("Bugle.Cms.Folsom.KeyManager.Eligibility.Count", ausnVar.i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.autn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        auto autoVar;
        if (fcxyVar instanceof auto) {
            autoVar = (auto) fcxyVar;
            int i = autoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                autoVar.c = i - Integer.MIN_VALUE;
            } else {
                autoVar = new auto(this, fcxyVar);
            }
        }
        Object obj = autoVar.a;
        Object obj2 = fcyl.a;
        int i2 = autoVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            autoVar.c = 2;
            Object objB = b(autoVar);
            return objB == obj2 ? obj2 : objB;
        }
        if (i2 == 1) {
            fctl.b(obj);
            return (ausn) obj;
        }
        if (i2 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(obj);
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00be, code lost:
    
        if (r10 != r1) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b0 A[Catch: dcff -> 0x0034, TRY_ENTER, TryCatch #0 {dcff -> 0x0034, blocks: (B:14:0x002f, B:51:0x00c0, B:93:0x0122, B:97:0x012b, B:98:0x0143, B:108:0x0160, B:112:0x016d, B:90:0x011a, B:95:0x0126, B:85:0x010e, B:80:0x0103, B:75:0x00f7, B:96:0x0129, B:70:0x00ed, B:64:0x00df, B:66:0x00e5, B:59:0x00d2, B:61:0x00d8, B:54:0x00c5, B:56:0x00cb, B:49:0x00b0), top: B:122:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        autp autpVar;
        ausn ausnVar;
        String str;
        Integer num;
        Integer num2;
        if (fcxyVar instanceof autp) {
            autpVar = (autp) fcxyVar;
            int i = autpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                autpVar.c = i - Integer.MIN_VALUE;
            } else {
                autpVar = new autp(this, fcxyVar);
            }
        }
        Object objF = autpVar.a;
        Object obj = fcyl.a;
        int i2 = autpVar.c;
        try {
            if (i2 == 0) {
                fctl.b(objF);
                if (cpyl.a() && ((Boolean) ((cczi) cpyl.k.get()).e()).booleanValue() && cqbe.d()) {
                    this.c.isPresent();
                }
            } else if (i2 == 1) {
                fctl.b(objF);
                ausn ausnVar2 = (ausn) objF;
                if (ausnVar2 != null) {
                    return ausnVar2;
                }
            } else {
                if (i2 == 2) {
                    fctl.b(objF);
                    if (((Boolean) objF).booleanValue()) {
                        ausn ausnVar3 = ausn.c;
                        d(ausnVar3);
                        return ausnVar3;
                    }
                    autpVar.c = 3;
                    objF = c(autpVar);
                    if (objF != obj) {
                        if (!((Boolean) objF).booleanValue()) {
                        }
                    }
                    return obj;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objF);
                    Integer num3 = (Integer) objF;
                    if (num3 != null && num3.intValue() == 1) {
                        ausnVar = ausn.c;
                    } else if (num3 != null && num3.intValue() == 2) {
                        ausnVar = ausn.e;
                    } else if (num3 != null && num3.intValue() == 8) {
                        ausnVar = ausn.h;
                    } else {
                        if (num3 == null) {
                            num = null;
                        } else {
                            if (num3.intValue() != 3) {
                                num = num3;
                            }
                            ausnVar = ausn.f;
                        }
                        if (num3 != null && num3.intValue() == 4) {
                            num3 = num;
                            ausnVar = ausn.f;
                        }
                        if (num3 == null) {
                            num2 = null;
                        } else {
                            if (num3.intValue() != 5) {
                                num2 = num3;
                            }
                            ausnVar = ausn.g;
                        }
                        if (num3 == null) {
                            num2 = null;
                        } else {
                            if (num3.intValue() != 6) {
                                num2 = num3;
                            }
                            num3 = num2;
                            ausnVar = ausn.g;
                        }
                        if (num3 == null) {
                            num3 = null;
                        } else if (num3.intValue() == 7) {
                            num3 = num2;
                            ausnVar = ausn.g;
                        }
                        ausnVar = ausn.a;
                    }
                    num3.getClass();
                    int iIntValue = num3.intValue();
                    cqbd cqbdVarC = a.c();
                    cqbdVarC.A("UserEncryptionEligibility", ausnVar.name());
                    switch (iIntValue) {
                        case 1:
                            str = "UNSUPPORTED_FRAMEWORK";
                            break;
                        case 2:
                            str = "MISSING_LSKF";
                            break;
                        case 3:
                            str = "WAITING_FOR_KEY_GENERATION";
                            break;
                        case 4:
                            str = "WAITING_FOR_KEY_SNAPSHOT";
                            break;
                        case 5:
                            str = "WAITING_FOR_CONSENT";
                            break;
                        case 6:
                            str = "SYNC_IN_PROGRESS";
                            break;
                        case 7:
                            str = "SYNCED";
                            break;
                        case 8:
                            str = "PERMANENT_FAILURE";
                            break;
                        default:
                            str = "UNKNOWN";
                            break;
                    }
                    cqbdVarC.A("KeyRetrievalSyncStatus", str);
                    String str2 = "Device is eligible for user encrypted backup.";
                    if (ausnVar != ausn.g) {
                        str2 = "Device is not eligible for user encrypted backup.";
                    }
                    cqbdVarC.I(str2);
                    cqbdVarC.r();
                    e(ausnVar);
                    return ausnVar;
                }
                fctl.b(objF);
                if (!((Boolean) objF).booleanValue()) {
                    ausn ausnVar4 = ausn.d;
                    d(ausnVar4);
                    return ausnVar4;
                }
                eiju eijuVarB = this.e.b("FAKE ACCOUNT");
                autpVar.c = 4;
                objF = fdxs.c(eijuVarB, autpVar);
            }
            if (!craf.b) {
                ausn ausnVar5 = ausn.b;
                d(ausnVar5);
                return ausnVar5;
            }
            autpVar.c = 2;
            objF = this.e.f(autpVar);
            if (objF != obj) {
                if (((Boolean) objF).booleanValue()) {
                }
            }
            return obj;
        } catch (dcff e) {
            int i3 = e.a.g;
            if (i3 != 8 && i3 != 5) {
                throw e;
            }
            ausn ausnVar6 = ausn.g;
            d(ausnVar6);
            return ausnVar6;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        autq autqVar;
        if (fcxyVar instanceof autq) {
            autqVar = (autq) fcxyVar;
            int i = autqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                autqVar.c = i - Integer.MIN_VALUE;
            } else {
                autqVar = new autq(this, fcxyVar);
            }
        }
        Object objC = autqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = autqVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarQ = this.d.q();
            autqVar.c = 1;
            objC = fdxs.c(eijuVarQ, autqVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }
}
