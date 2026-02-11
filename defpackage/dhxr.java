package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public abstract class dhxr implements dhwz {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object j(dhxr dhxrVar, fcxy fcxyVar) throws Throwable {
        dhxl dhxlVar;
        if (fcxyVar instanceof dhxl) {
            dhxlVar = (dhxl) fcxyVar;
            int i = dhxlVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhxlVar.c = i - Integer.MIN_VALUE;
            } else {
                dhxlVar = new dhxl(dhxrVar, fcxyVar);
            }
        }
        Object objI = dhxlVar.a;
        Object obj = fcyl.a;
        int i2 = dhxlVar.c;
        if (i2 == 0) {
            fctl.b(objI);
            dhxlVar.c = 1;
            objI = dhxrVar.i(dhxlVar);
            if (objI == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objI);
        }
        if ((((dhxc) objI).b & 8) == 0) {
            objI = null;
        }
        dhxc dhxcVar = (dhxc) objI;
        if (dhxcVar != null) {
            return dhxcVar.f;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object k(dhxr dhxrVar, fcxy fcxyVar) throws Throwable {
        dhxm dhxmVar;
        if (fcxyVar instanceof dhxm) {
            dhxmVar = (dhxm) fcxyVar;
            int i = dhxmVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhxmVar.c = i - Integer.MIN_VALUE;
            } else {
                dhxmVar = new dhxm(dhxrVar, fcxyVar);
            }
        }
        Object objI = dhxmVar.a;
        Object obj = fcyl.a;
        int i2 = dhxmVar.c;
        if (i2 == 0) {
            fctl.b(objI);
            dhxmVar.c = 1;
            objI = dhxrVar.i(dhxmVar);
            if (objI == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objI);
        }
        if ((((dhxc) objI).b & 4) == 0) {
            objI = null;
        }
        dhxc dhxcVar = (dhxc) objI;
        if (dhxcVar != null) {
            return new Long(dhxcVar.e);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object l(dhxr dhxrVar, fcxy fcxyVar) throws Throwable {
        dhxn dhxnVar;
        if (fcxyVar instanceof dhxn) {
            dhxnVar = (dhxn) fcxyVar;
            int i = dhxnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhxnVar.c = i - Integer.MIN_VALUE;
            } else {
                dhxnVar = new dhxn(dhxrVar, fcxyVar);
            }
        }
        Object objI = dhxnVar.a;
        Object obj = fcyl.a;
        int i2 = dhxnVar.c;
        if (i2 == 0) {
            fctl.b(objI);
            dhxnVar.c = 1;
            objI = dhxrVar.i(dhxnVar);
            if (objI == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objI);
        }
        if (1 != (((dhxc) objI).b & 1)) {
            objI = null;
        }
        dhxc dhxcVar = (dhxc) objI;
        if (dhxcVar != null) {
            return dhxcVar.c;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object m(dhxr dhxrVar, fcxy fcxyVar) throws Throwable {
        dhxo dhxoVar;
        if (fcxyVar instanceof dhxo) {
            dhxoVar = (dhxo) fcxyVar;
            int i = dhxoVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhxoVar.c = i - Integer.MIN_VALUE;
            } else {
                dhxoVar = new dhxo(dhxrVar, fcxyVar);
            }
        }
        Object objI = dhxoVar.a;
        Object obj = fcyl.a;
        int i2 = dhxoVar.c;
        if (i2 == 0) {
            fctl.b(objI);
            dhxoVar.c = 1;
            objI = dhxrVar.i(dhxoVar);
            if (objI == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objI);
        }
        return Boolean.valueOf(((dhxc) objI).g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object n(dhxr dhxrVar, fcxy fcxyVar) throws Throwable {
        dhxp dhxpVar;
        if (fcxyVar instanceof dhxp) {
            dhxpVar = (dhxp) fcxyVar;
            int i = dhxpVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhxpVar.c = i - Integer.MIN_VALUE;
            } else {
                dhxpVar = new dhxp(dhxrVar, fcxyVar);
            }
        }
        Object objI = dhxpVar.a;
        Object obj = fcyl.a;
        int i2 = dhxpVar.c;
        if (i2 == 0) {
            fctl.b(objI);
            dhxpVar.c = 1;
            objI = dhxrVar.i(dhxpVar);
            if (objI == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objI);
        }
        if ((((dhxc) objI).b & 32) == 0) {
            objI = null;
        }
        dhxc dhxcVar = (dhxc) objI;
        if (dhxcVar != null) {
            return dhxcVar.h;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static /* synthetic */ Object o(dhxr dhxrVar, fcxy fcxyVar) throws Throwable {
        dhxq dhxqVar;
        if (fcxyVar instanceof dhxq) {
            dhxqVar = (dhxq) fcxyVar;
            int i = dhxqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhxqVar.c = i - Integer.MIN_VALUE;
            } else {
                dhxqVar = new dhxq(dhxrVar, fcxyVar);
            }
        }
        Object objI = dhxqVar.a;
        Object obj = fcyl.a;
        int i2 = dhxqVar.c;
        if (i2 == 0) {
            fctl.b(objI);
            dhxqVar.c = 1;
            objI = dhxrVar.i(dhxqVar);
            if (objI == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objI);
        }
        return Boolean.valueOf(((dhxc) objI).i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhwz
    public final Object a(fcxy fcxyVar) {
        return j(this, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhwz
    public final Object b(fcxy fcxyVar) {
        return k(this, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhwz
    public final Object c(fcxy fcxyVar) {
        return l(this, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhwz
    public final Object d(fcxy fcxyVar) {
        return m(this, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhwz
    public final Object e(fcxy fcxyVar) {
        return n(this, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhwz
    public final Object f(fcxy fcxyVar) {
        return o(this, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhwz
    public final Object g(fcxy fcxyVar) {
        Object objP = p(new fdap() { // from class: dhxj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dhxb dhxbVar = (dhxb) obj;
                dhxbVar.getClass();
                dhxbVar.copyOnWrite();
                dhxc dhxcVar = (dhxc) dhxbVar.instance;
                dhxc dhxcVar2 = dhxc.a;
                dhxcVar.b &= -5;
                dhxcVar.e = 0L;
                dhxbVar.copyOnWrite();
                dhxc dhxcVar3 = (dhxc) dhxbVar.instance;
                dhxcVar3.b &= -9;
                dhxc dhxcVar4 = dhxc.a;
                dhxcVar3.f = dhxcVar4.f;
                dhxbVar.copyOnWrite();
                dhxc dhxcVar5 = (dhxc) dhxbVar.instance;
                dhxcVar5.b &= -3;
                dhxcVar5.d = dhxcVar4.d;
                return fctx.a;
            }
        }, fcxyVar);
        return objP == fcyl.a ? objP : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhwz
    public final Object h(final evqs evqsVar, final evqs evqsVar2, final long j, fcxy fcxyVar) {
        Object objP = p(new fdap() { // from class: dhxk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dhxb dhxbVar = (dhxb) obj;
                dhxbVar.getClass();
                dhxbVar.copyOnWrite();
                dhxc dhxcVar = (dhxc) dhxbVar.instance;
                dhxc dhxcVar2 = dhxc.a;
                dhxcVar.b |= 1;
                dhxcVar.c = evqsVar2;
                evqs evqsVar3 = evqsVar;
                if (evqsVar3 != null) {
                    dhxbVar.copyOnWrite();
                    dhxc dhxcVar3 = (dhxc) dhxbVar.instance;
                    dhxcVar3.b |= 2;
                    dhxcVar3.d = evqsVar3;
                }
                long j2 = j;
                dhxbVar.copyOnWrite();
                dhxc dhxcVar4 = (dhxc) dhxbVar.instance;
                dhxcVar4.b |= 4;
                dhxcVar4.e = j2;
                dhxbVar.copyOnWrite();
                dhxc dhxcVar5 = (dhxc) dhxbVar.instance;
                dhxcVar5.b &= -9;
                dhxc dhxcVar6 = dhxc.a;
                dhxcVar5.f = dhxcVar6.f;
                dhxbVar.copyOnWrite();
                dhxc dhxcVar7 = (dhxc) dhxbVar.instance;
                dhxcVar7.b |= 16;
                dhxcVar7.g = false;
                dhxbVar.copyOnWrite();
                dhxc dhxcVar8 = (dhxc) dhxbVar.instance;
                dhxcVar8.b &= -33;
                dhxcVar8.h = dhxcVar6.h;
                dhxbVar.copyOnWrite();
                dhxc dhxcVar9 = (dhxc) dhxbVar.instance;
                dhxcVar9.b &= -65;
                dhxcVar9.i = false;
                return fctx.a;
            }
        }, fcxyVar);
        return objP == fcyl.a ? objP : fctx.a;
    }

    protected abstract Object i(fcxy fcxyVar);

    protected abstract Object p(fdap fdapVar, fcxy fcxyVar);
}
