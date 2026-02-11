package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class adfk implements adfd {
    public final fcyh a;
    public final addt b;
    public final ehrb c;
    public final adht d;
    private final dopm e;
    private final doqz f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public adfk(fcyh fcyhVar, adht adhtVar, dopm dopmVar, doqz doqzVar, addt addtVar, ehrb ehrbVar) {
        fcyhVar.getClass();
        dopmVar.getClass();
        addtVar.getClass();
        this.a = fcyhVar;
        this.d = adhtVar;
        this.e = dopmVar;
        this.f = doqzVar;
        this.b = addtVar;
        this.c = ehrbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0095, code lost:
    
        if (r6 != r1) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00cf, code lost:
    
        if (r0 != r1) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b3 A[PHI: r6
      0x00b3: PHI (r6v26 java.lang.Object) = (r6v23 java.lang.Object), (r6v1 java.lang.Object) binds: [B:41:0x00b1, B:13:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.adfd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        adfe adfeVar;
        dlsu dlsuVar;
        boolean zBooleanValue;
        if (fcxyVar instanceof adfe) {
            adfeVar = (adfe) fcxyVar;
            int i = adfeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                adfeVar.c = i - Integer.MIN_VALUE;
            } else {
                adfeVar = new adfe(this, fcxyVar);
            }
        }
        Object objA = adfeVar.a;
        fcyl fcylVar = fcyl.a;
        switch (adfeVar.c) {
            case 0:
                fctl.b(objA);
                adfeVar.c = 1;
                objA = fdin.a(eicg.a(this.a), new adff(null, this), adfeVar);
                if (objA != fcylVar) {
                    if (!((Boolean) objA).booleanValue()) {
                        return adec.a;
                    }
                    adfeVar.c = 2;
                    objA = this.b.c(adfeVar);
                    if (objA != fcylVar) {
                        if (((Boolean) objA).booleanValue()) {
                            return adee.a;
                        }
                        addt addtVar = this.b;
                        adfeVar.c = 3;
                        objA = addtVar.b(adfeVar);
                        if (objA != fcylVar) {
                            dlsuVar = (dlsu) objA;
                            if (dlsuVar == null) {
                                dopm dopmVar = this.e;
                                adfeVar.c = 4;
                                objA = dopmVar.a(dlsuVar, adfeVar);
                                break;
                            } else {
                                adht adhtVar = this.d;
                                adfeVar.c = 5;
                                objA = crrj.a(adhtVar.a, new fdap() { // from class: adhs
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdap
                                    public final Object invoke(Object obj) {
                                        adhn adhnVar = (adhn) obj;
                                        adhnVar.getClass();
                                        return Boolean.valueOf(adhnVar.e);
                                    }
                                }, adfeVar);
                                if (objA != fcylVar) {
                                    zBooleanValue = ((Boolean) objA).booleanValue();
                                    if (!zBooleanValue) {
                                        adht adhtVar2 = this.d;
                                        adfeVar.c = 6;
                                        Object objB = crrj.b(adhtVar2.a, new fdap() { // from class: adho
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.fdap
                                            public final Object invoke(Object obj) {
                                                adhm adhmVar = (adhm) obj;
                                                adhmVar.copyOnWrite();
                                                adhn adhnVar = (adhn) adhmVar.instance;
                                                adhn adhnVar2 = adhn.a;
                                                adhnVar.b |= 4;
                                                adhnVar.e = true;
                                                return fctx.a;
                                            }
                                        }, adfeVar);
                                        if (objB != fcylVar) {
                                            objB = fctx.a;
                                            break;
                                        }
                                    }
                                    return new aded(!zBooleanValue);
                                }
                            }
                        }
                    }
                }
                return fcylVar;
            case 1:
                fctl.b(objA);
                if (!((Boolean) objA).booleanValue()) {
                }
                break;
            case 2:
                fctl.b(objA);
                if (((Boolean) objA).booleanValue()) {
                }
                break;
            case 3:
                fctl.b(objA);
                dlsuVar = (dlsu) objA;
                if (dlsuVar == null) {
                }
                return fcylVar;
            case 4:
                fctl.b(objA);
                dooy dooyVar = (dooy) objA;
                if (dooyVar != null) {
                    return new adeb(dooyVar);
                }
                adht adhtVar3 = this.d;
                adfeVar.c = 5;
                objA = crrj.a(adhtVar3.a, new fdap() { // from class: adhs
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        adhn adhnVar = (adhn) obj;
                        adhnVar.getClass();
                        return Boolean.valueOf(adhnVar.e);
                    }
                }, adfeVar);
                if (objA != fcylVar) {
                }
                return fcylVar;
            case 5:
                fctl.b(objA);
                zBooleanValue = ((Boolean) objA).booleanValue();
                if (!zBooleanValue) {
                }
                return new aded(!zBooleanValue);
            case 6:
                fctl.b(objA);
                zBooleanValue = false;
                return new aded(!zBooleanValue);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adfd
    public final Object b(fcxy fcxyVar) {
        Object objA = fdin.a(eicg.a(this.a), new adfg(null, this), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005b, code lost:
    
        if (r9 != r1) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.adfd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        adfi adfiVar;
        if (fcxyVar instanceof adfi) {
            adfiVar = (adfi) fcxyVar;
            int i = adfiVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                adfiVar.c = i - Integer.MIN_VALUE;
            } else {
                adfiVar = new adfi(this, fcxyVar);
            }
        }
        Object objB = adfiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = adfiVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objB);
            addt addtVar = this.b;
            adfiVar.c = 1;
            objB = addtVar.b(adfiVar);
            if (objB != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
            if (objB == dosh.a) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        fctl.b(objB);
        dlsu dlsuVar = (dlsu) objB;
        if (dlsuVar != null) {
            doqz doqzVar = this.f;
            adfj adfjVar = new adfj(null);
            adfiVar.c = 2;
            objB = doqzVar.b(dlsuVar, new fdae() { // from class: doqt
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    return fctx.a;
                }
            }, adfjVar, adfiVar);
        }
        return Boolean.valueOf(z);
    }
}
