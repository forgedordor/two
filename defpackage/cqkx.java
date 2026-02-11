package defpackage;

import java.util.function.Supplier;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqkx {
    private final fcsu a;
    private final fdjx b;
    private final eizx c;
    private final fctc d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cqkx(final fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fdjx fdjxVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fdjxVar.getClass();
        this.a = fcsuVar2;
        this.b = fdjxVar;
        this.c = new eizx();
        this.d = fctd.a(new fdae() { // from class: cqkj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                cmgk cmgkVar = (cmgk) fcsuVar.b();
                cmgg cmggVarC = cmgh.c();
                cmggVarC.d(cmfn.DEBUG_SETTINGS);
                cmggVarC.f(cbpt.a);
                cmggVarC.c(new Supplier() { // from class: cqkd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Supplier
                    public final Object get() {
                        return new evtj("Invalid proto data");
                    }
                });
                return cmgkVar.a(cmggVarC.a());
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final cmfo k() {
        return (cmfo) this.d.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void l(cbpt cbptVar) {
        ejaa.a(this.b, this.c, new cqkn(this, cbptVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) {
        cqkm cqkmVar;
        if (fcxyVar instanceof cqkm) {
            cqkmVar = (cqkm) fcxyVar;
            int i = cqkmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cqkmVar.c = i - Integer.MIN_VALUE;
            } else {
                cqkmVar = new cqkm(this, fcxyVar);
            }
        }
        Object objC = cqkmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cqkmVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            cmfo cmfoVarK = k();
            cqkmVar.c = 1;
            objC = cmfoVarK.c(cqkmVar);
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

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(final boolean z, fcxy fcxyVar) throws Throwable {
        cqko cqkoVar;
        if (fcxyVar instanceof cqko) {
            cqkoVar = (cqko) fcxyVar;
            int i = cqkoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cqkoVar.c = i - Integer.MIN_VALUE;
            } else {
                cqkoVar = new cqko(this, fcxyVar);
            }
        }
        Object objD = cqkoVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cqkoVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            cmfo cmfoVarK = k();
            fdap fdapVar = new fdap() { // from class: cqkf
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    cbps cbpsVar = (cbps) ((cbpt) obj).toBuilder();
                    cbpsVar.copyOnWrite();
                    cbpt cbptVar = (cbpt) cbpsVar.instance;
                    cbptVar.b |= 4;
                    cbptVar.e = z;
                    return (cbpt) cbpsVar.build();
                }
            };
            cqkoVar.c = 1;
            objD = cmfoVarK.d(fdapVar, cqkoVar);
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
        }
        cbpt cbptVar = (cbpt) objD;
        cbptVar.getClass();
        l(cbptVar);
        return cbptVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(final int i, fcxy fcxyVar) throws Throwable {
        cqkp cqkpVar;
        if (fcxyVar instanceof cqkp) {
            cqkpVar = (cqkp) fcxyVar;
            int i2 = cqkpVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cqkpVar.c = i2 - Integer.MIN_VALUE;
            } else {
                cqkpVar = new cqkp(this, fcxyVar);
            }
        }
        Object objD = cqkpVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = cqkpVar.c;
        if (i3 == 0) {
            fctl.b(objD);
            cmfo cmfoVarK = k();
            fdap fdapVar = new fdap() { // from class: cqkk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    cbps cbpsVar = (cbps) ((cbpt) obj).toBuilder();
                    cbpsVar.copyOnWrite();
                    cbpt cbptVar = (cbpt) cbpsVar.instance;
                    cbptVar.b |= 128;
                    cbptVar.j = i;
                    return (cbpt) cbpsVar.build();
                }
            };
            cqkpVar.c = 1;
            objD = cmfoVarK.d(fdapVar, cqkpVar);
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
        }
        cbpt cbptVar = (cbpt) objD;
        cbptVar.getClass();
        l(cbptVar);
        return cbptVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(final int i, fcxy fcxyVar) throws Throwable {
        cqkq cqkqVar;
        if (fcxyVar instanceof cqkq) {
            cqkqVar = (cqkq) fcxyVar;
            int i2 = cqkqVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cqkqVar.c = i2 - Integer.MIN_VALUE;
            } else {
                cqkqVar = new cqkq(this, fcxyVar);
            }
        }
        Object objD = cqkqVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = cqkqVar.c;
        if (i3 == 0) {
            fctl.b(objD);
            cmfo cmfoVarK = k();
            fdap fdapVar = new fdap() { // from class: cqkg
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    cbps cbpsVar = (cbps) ((cbpt) obj).toBuilder();
                    cbpsVar.copyOnWrite();
                    cbpt cbptVar = (cbpt) cbpsVar.instance;
                    cbptVar.b |= 256;
                    cbptVar.k = i;
                    return (cbpt) cbpsVar.build();
                }
            };
            cqkqVar.c = 1;
            objD = cmfoVarK.d(fdapVar, cqkqVar);
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
        }
        cbpt cbptVar = (cbpt) objD;
        cbptVar.getClass();
        l(cbptVar);
        return cbptVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(final boolean z, fcxy fcxyVar) throws Throwable {
        cqkr cqkrVar;
        if (fcxyVar instanceof cqkr) {
            cqkrVar = (cqkr) fcxyVar;
            int i = cqkrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cqkrVar.c = i - Integer.MIN_VALUE;
            } else {
                cqkrVar = new cqkr(this, fcxyVar);
            }
        }
        Object objD = cqkrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cqkrVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            cmfo cmfoVarK = k();
            fdap fdapVar = new fdap() { // from class: cqkc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    cbps cbpsVar = (cbps) ((cbpt) obj).toBuilder();
                    cbpsVar.copyOnWrite();
                    cbpt cbptVar = (cbpt) cbpsVar.instance;
                    cbptVar.b |= 64;
                    cbptVar.i = z;
                    return (cbpt) cbpsVar.build();
                }
            };
            cqkrVar.c = 1;
            objD = cmfoVarK.d(fdapVar, cqkrVar);
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
        }
        cbpt cbptVar = (cbpt) objD;
        cbptVar.getClass();
        l(cbptVar);
        return cbptVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(final boolean z, fcxy fcxyVar) throws Throwable {
        cqks cqksVar;
        if (fcxyVar instanceof cqks) {
            cqksVar = (cqks) fcxyVar;
            int i = cqksVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cqksVar.c = i - Integer.MIN_VALUE;
            } else {
                cqksVar = new cqks(this, fcxyVar);
            }
        }
        Object objD = cqksVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cqksVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            cmfo cmfoVarK = k();
            fdap fdapVar = new fdap() { // from class: cqkh
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    cbps cbpsVar = (cbps) ((cbpt) obj).toBuilder();
                    cbpsVar.copyOnWrite();
                    cbpt cbptVar = (cbpt) cbpsVar.instance;
                    cbptVar.b |= 32;
                    cbptVar.h = z;
                    return (cbpt) cbpsVar.build();
                }
            };
            cqksVar.c = 1;
            objD = cmfoVarK.d(fdapVar, cqksVar);
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
        }
        cbpt cbptVar = (cbpt) objD;
        cbptVar.getClass();
        l(cbptVar);
        return cbptVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(final boolean z, fcxy fcxyVar) throws Throwable {
        cqkt cqktVar;
        if (fcxyVar instanceof cqkt) {
            cqktVar = (cqkt) fcxyVar;
            int i = cqktVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cqktVar.c = i - Integer.MIN_VALUE;
            } else {
                cqktVar = new cqkt(this, fcxyVar);
            }
        }
        Object objD = cqktVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cqktVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            cmfo cmfoVarK = k();
            fdap fdapVar = new fdap() { // from class: cqkb
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    cbps cbpsVar = (cbps) ((cbpt) obj).toBuilder();
                    cbpsVar.copyOnWrite();
                    cbpt cbptVar = (cbpt) cbpsVar.instance;
                    cbptVar.b |= 8;
                    cbptVar.f = z;
                    return (cbpt) cbpsVar.build();
                }
            };
            cqktVar.c = 1;
            objD = cmfoVarK.d(fdapVar, cqktVar);
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
        }
        cbpt cbptVar = (cbpt) objD;
        cbptVar.getClass();
        l(cbptVar);
        return cbptVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(final boolean z, fcxy fcxyVar) throws Throwable {
        cqku cqkuVar;
        if (fcxyVar instanceof cqku) {
            cqkuVar = (cqku) fcxyVar;
            int i = cqkuVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cqkuVar.c = i - Integer.MIN_VALUE;
            } else {
                cqkuVar = new cqku(this, fcxyVar);
            }
        }
        Object objD = cqkuVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cqkuVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            cmfo cmfoVarK = k();
            fdap fdapVar = new fdap() { // from class: cqke
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    cbps cbpsVar = (cbps) ((cbpt) obj).toBuilder();
                    cbpsVar.copyOnWrite();
                    cbpt cbptVar = (cbpt) cbpsVar.instance;
                    cbptVar.b |= 2;
                    cbptVar.d = z;
                    return (cbpt) cbpsVar.build();
                }
            };
            cqkuVar.c = 1;
            objD = cmfoVarK.d(fdapVar, cqkuVar);
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
        }
        cbpt cbptVar = (cbpt) objD;
        cbptVar.getClass();
        l(cbptVar);
        return cbptVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(final boolean z, fcxy fcxyVar) throws Throwable {
        cqkv cqkvVar;
        if (fcxyVar instanceof cqkv) {
            cqkvVar = (cqkv) fcxyVar;
            int i = cqkvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cqkvVar.c = i - Integer.MIN_VALUE;
            } else {
                cqkvVar = new cqkv(this, fcxyVar);
            }
        }
        Object objD = cqkvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cqkvVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            cmfo cmfoVarK = k();
            fdap fdapVar = new fdap() { // from class: cqki
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    cbps cbpsVar = (cbps) ((cbpt) obj).toBuilder();
                    cbpsVar.copyOnWrite();
                    cbpt cbptVar = (cbpt) cbpsVar.instance;
                    cbptVar.b |= 16;
                    cbptVar.g = z;
                    return (cbpt) cbpsVar.build();
                }
            };
            cqkvVar.c = 1;
            objD = cmfoVarK.d(fdapVar, cqkvVar);
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
        }
        cbpt cbptVar = (cbpt) objD;
        cbptVar.getClass();
        l(cbptVar);
        return cbptVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(final boolean z, fcxy fcxyVar) throws Throwable {
        cqkw cqkwVar;
        if (fcxyVar instanceof cqkw) {
            cqkwVar = (cqkw) fcxyVar;
            int i = cqkwVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cqkwVar.c = i - Integer.MIN_VALUE;
            } else {
                cqkwVar = new cqkw(this, fcxyVar);
            }
        }
        Object objD = cqkwVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cqkwVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            cmfo cmfoVarK = k();
            fdap fdapVar = new fdap() { // from class: cqkl
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj) {
                    cbps cbpsVar = (cbps) ((cbpt) obj).toBuilder();
                    cbpsVar.copyOnWrite();
                    cbpt cbptVar = (cbpt) cbpsVar.instance;
                    cbptVar.b |= 1;
                    cbptVar.c = z;
                    return (cbpt) cbpsVar.build();
                }
            };
            cqkwVar.c = 1;
            objD = cmfoVarK.d(fdapVar, cqkwVar);
            if (objD == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
        }
        cbpt cbptVar = (cbpt) objD;
        cbptVar.getClass();
        l(cbptVar);
        return cbptVar;
    }
}
