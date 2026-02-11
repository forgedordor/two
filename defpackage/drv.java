package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class drv<T> extends duu {
    public dsd a;
    public dwm b;
    public dvj c;
    public dvj d;
    private kio l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public drv(dsd dsdVar, dwm dwmVar, dvj dvjVar) {
        super(dro.a, true, null, dwmVar);
        this.a = dsdVar;
        this.b = dwmVar;
        this.c = dvjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.duu, defpackage.icr
    public final void dM() {
        dV();
        if (this.C) {
            kio kioVarG = jbg.g(this);
            kio kioVar = this.l;
            if (kioVar == null || !fdbq.f(kioVar, kioVarG)) {
                this.l = kioVarG;
                j(this.c);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public final void dU() {
        j(this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.duu
    public final Object e(fdat fdatVar, fcxy fcxyVar) {
        Object objL = dsd.l(this.a, new drq(fdatVar, this, null), fcxyVar);
        return objL == fcyl.a ? objL : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(float f, fcxy fcxyVar) throws Throwable {
        drr drrVar;
        fdcf fdcfVar;
        if (fcxyVar instanceof drr) {
            drrVar = (drr) fcxyVar;
            int i = drrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                drrVar.c = i - Integer.MIN_VALUE;
            } else {
                drrVar = new drr(this, fcxyVar);
            }
        }
        Object obj = drrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = drrVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fdcf fdcfVar2 = new fdcf();
            fdcfVar2.a = f;
            dsd dsdVar = this.a;
            drt drtVar = new drt(this, fdcfVar2, f, null);
            drrVar.d = fdcfVar2;
            drrVar.c = 2;
            if (dsd.l(dsdVar, drtVar, drrVar) == fcylVar) {
                return fcylVar;
            }
            fdcfVar = fdcfVar2;
        } else {
            if (i2 == 1) {
                fctl.b(obj);
                return obj;
            }
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdcfVar = drrVar.d;
            fctl.b(obj);
        }
        return new Float(fdcfVar.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.duu
    public final void i(long j) {
        if (this.C) {
            fdil.d(E(), null, null, new dru(this, j, null), 3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(dvj dvjVar) {
        if (dvjVar == null) {
            ddz ddzVar = drd.a;
            ddz ddzVar2 = drd.a;
            fdap fdapVar = drd.b;
            kio kioVarG = jbg.g(this);
            this.l = kioVarG;
            dvjVar = dro.a(this.a, kioVarG, fdapVar, ddzVar2);
        }
        this.d = dvjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean k() {
        return jbg.h(this) == kji.b && this.b == dwm.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.duu
    public final boolean n() {
        return this.a.e() != null;
    }

    @Override // defpackage.duu
    public final void h(long j) {
    }
}
