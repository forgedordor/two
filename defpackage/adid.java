package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class adid implements adhu {
    private final ecjh a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public adid(ecjh ecjhVar) {
        ecjhVar.getClass();
        this.a = ecjhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adhu
    public final Object a(fcxy fcxyVar) {
        return crrj.a(this.a, new fdap() { // from class: adhw
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                adil adilVar = (adil) obj;
                adilVar.getClass();
                return Boolean.valueOf(adilVar.c);
            }
        }, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.adhu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        adib adibVar;
        if (fcxyVar instanceof adib) {
            adibVar = (adib) fcxyVar;
            int i = adibVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                adibVar.c = i - Integer.MIN_VALUE;
            } else {
                adibVar = new adib(this, fcxyVar);
            }
        }
        Object objA = adibVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = adibVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ecjh ecjhVar = this.a;
            fdap fdapVar = new fdap() { // from class: adhz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    adil adilVar = (adil) obj;
                    adilVar.getClass();
                    adik adikVarB = adik.b(adilVar.e);
                    return adikVarB == null ? adik.UNASSIGNED : adikVarB;
                }
            };
            adibVar.c = 1;
            objA = crrj.a(ecjhVar, fdapVar, adibVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adhu
    public final Object c(fcxy fcxyVar) {
        Object objB = crrj.b(this.a, new fdap() { // from class: adhx
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                adii adiiVar = (adii) obj;
                adiiVar.copyOnWrite();
                adil adilVar = (adil) adiiVar.instance;
                adil adilVar2 = adil.a;
                adilVar.b |= 1;
                adilVar.c = true;
                return fctx.a;
            }
        }, fcxyVar);
        return objB == fcyl.a ? objB : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adhu
    public final Object d(final adik adikVar, fcxy fcxyVar) {
        Object objB = crrj.b(this.a, new fdap() { // from class: adhv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                adii adiiVar = (adii) obj;
                adiiVar.copyOnWrite();
                adil adilVar = (adil) adiiVar.instance;
                adil adilVar2 = adil.a;
                adilVar.e = adikVar.d;
                adilVar.b |= 4;
                return fctx.a;
            }
        }, fcxyVar);
        return objB == fcyl.a ? objB : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.adhu
    public final Object e(final adik adikVar, fcxy fcxyVar) {
        Object objB = crrj.b(this.a, new fdap() { // from class: adia
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                adii adiiVar = (adii) obj;
                adiiVar.copyOnWrite();
                adil adilVar = (adil) adiiVar.instance;
                adil adilVar2 = adil.a;
                adilVar.d = adikVar.d;
                adilVar.b |= 2;
                return fctx.a;
            }
        }, fcxyVar);
        return objB == fcyl.a ? objB : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.adhu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        adic adicVar;
        if (fcxyVar instanceof adic) {
            adicVar = (adic) fcxyVar;
            int i = adicVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                adicVar.c = i - Integer.MIN_VALUE;
            } else {
                adicVar = new adic(this, fcxyVar);
            }
        }
        Object objA = adicVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = adicVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            ecjh ecjhVar = this.a;
            fdap fdapVar = new fdap() { // from class: adhy
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    adil adilVar = (adil) obj;
                    adilVar.getClass();
                    adik adikVarB = adik.b(adilVar.d);
                    return adikVarB == null ? adik.UNASSIGNED : adikVarB;
                }
            };
            adicVar.c = 1;
            objA = crrj.a(ecjhVar, fdapVar, adicVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }
}
