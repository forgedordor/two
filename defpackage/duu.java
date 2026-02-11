package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class duu extends jbi implements jfv, jbr {
    private eba a;
    private ith b;
    private ebk c;
    public dwm e;
    public fdap f;
    public boolean g;
    public fdoa h;
    public boolean i;
    public long j = 0;
    public ivy k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public duu(fdap fdapVar, boolean z, ebk ebkVar, dwm dwmVar) {
        this.e = dwmVar;
        this.f = fdapVar;
        this.g = z;
        this.c = ebkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void B() {
        eba ebaVar = this.a;
        if (ebaVar != null) {
            ebk ebkVar = this.c;
            if (ebkVar != null) {
                ebkVar.b(new eaz(ebaVar));
            }
            this.a = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void C(fdap fdapVar, boolean z, ebk ebkVar, dwm dwmVar, boolean z2) {
        this.f = fdapVar;
        if (this.g != z) {
            this.g = z;
            z2 = true;
            if (!z) {
                B();
                ith ithVar = this.b;
                if (ithVar != null) {
                    M(ithVar);
                }
                this.b = null;
            }
        }
        if (!fdbq.f(this.c, ebkVar)) {
            B();
            this.c = ebkVar;
        }
        if (this.e != dwmVar) {
            this.e = dwmVar;
        } else if (!z2) {
            return;
        }
        ith ithVar2 = this.b;
        if (ithVar2 != null) {
            ithVar2.r();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfv
    public final /* synthetic */ long a() {
        return jge.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public /* synthetic */ void dM() {
        jfu.a(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jbr
    public final void dR(ivy ivyVar) {
        this.k = ivyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfv
    public final void dV() {
        ith ithVar = this.b;
        if (ithVar != null) {
            ithVar.dV();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfv
    public void dW(irs irsVar, iru iruVar, long j) {
        if (this.g && this.b == null) {
            duo duoVar = new duo(this);
            irs irsVar2 = itf.a;
            ito itoVar = new ito(null, null, null, duoVar);
            N(itoVar);
            this.b = itoVar;
        }
        ith ithVar = this.b;
        if (ithVar != null) {
            ithVar.dW(irsVar, iruVar, j);
        }
    }

    public abstract Object e(fdat fdatVar, fcxy fcxyVar);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfv
    public final /* synthetic */ void eb() {
        jfu.b(this);
    }

    public abstract void h(long j);

    public abstract void i(long j);

    public abstract boolean n();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object q(fcxy fcxyVar) throws Throwable {
        dup dupVar;
        if (fcxyVar instanceof dup) {
            dupVar = (dup) fcxyVar;
            int i = dupVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dupVar.c = i - Integer.MIN_VALUE;
            } else {
                dupVar = new dup(this, fcxyVar);
            }
        }
        Object obj = dupVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dupVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            eba ebaVar = this.a;
            if (ebaVar != null) {
                ebk ebkVar = this.c;
                if (ebkVar != null) {
                    eaz eazVar = new eaz(ebaVar);
                    dupVar.c = 1;
                    if (ebkVar.a(eazVar, dupVar) == fcylVar) {
                        return fcylVar;
                    }
                }
            }
            i(0L);
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(obj);
        this.a = null;
        i(0L);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public final void s() {
        this.i = false;
        B();
        this.k = null;
        this.j = 0L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0069, code lost:
    
        if (r2.a(r8, r0) != r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(dtg dtgVar, fcxy fcxyVar) throws Throwable {
        duq duqVar;
        ebk ebkVar;
        dtg dtgVar2;
        eba ebaVar;
        if (fcxyVar instanceof duq) {
            duqVar = (duq) fcxyVar;
            int i = duqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                duqVar.c = i - Integer.MIN_VALUE;
            } else {
                duqVar = new duq(this, fcxyVar);
            }
        }
        Object obj = duqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = duqVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            eba ebaVar2 = this.a;
            if (ebaVar2 != null && (ebkVar = this.c) != null) {
                eaz eazVar = new eaz(ebaVar2);
                duqVar.d = dtgVar;
                duqVar.c = 1;
                if (ebkVar.a(eazVar, duqVar) != fcylVar) {
                }
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ebaVar = duqVar.e;
                dtgVar2 = duqVar.d;
                fctl.b(obj);
                this.a = ebaVar;
                h(dtgVar2.a);
                return fctx.a;
            }
            dtgVar = duqVar.d;
            fctl.b(obj);
        }
        eba ebaVar3 = new eba();
        ebk ebkVar2 = this.c;
        if (ebkVar2 != null) {
            duqVar.d = dtgVar;
            duqVar.e = ebaVar3;
            duqVar.c = 2;
        }
        dtgVar2 = dtgVar;
        ebaVar = ebaVar3;
        this.a = ebaVar;
        h(dtgVar2.a);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jfv
    public final /* synthetic */ boolean y() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(dth dthVar, fcxy fcxyVar) throws Throwable {
        dur durVar;
        if (fcxyVar instanceof dur) {
            durVar = (dur) fcxyVar;
            int i = durVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                durVar.c = i - Integer.MIN_VALUE;
            } else {
                durVar = new dur(this, fcxyVar);
            }
        }
        Object obj = durVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = durVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            eba ebaVar = this.a;
            if (ebaVar != null) {
                ebk ebkVar = this.c;
                if (ebkVar != null) {
                    ebb ebbVar = new ebb(ebaVar);
                    durVar.d = dthVar;
                    durVar.c = 1;
                    if (ebkVar.a(ebbVar, durVar) == fcylVar) {
                        return fcylVar;
                    }
                }
            }
            i(dthVar.a);
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        dthVar = durVar.d;
        fctl.b(obj);
        this.a = null;
        i(dthVar.a);
        return fctx.a;
    }

    @Override // defpackage.jfv
    public final /* synthetic */ void A() {
    }
}
