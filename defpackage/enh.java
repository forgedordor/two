package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class enh extends icr implements jac, iuo, jcd {
    private static final enf e = new enf();
    public eni a;
    public enc b;
    public boolean c;
    public dwm d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public enh(eni eniVar, enc encVar, boolean z, dwm dwmVar) {
        this.a = eniVar;
        this.b = encVar;
        this.c = z;
        this.d = dwmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean j(int i) {
        if (iun.a(i, 1)) {
            return false;
        }
        if (iun.a(i, 2)) {
            return true;
        }
        if (iun.a(i, 5)) {
            return this.c;
        }
        if (iun.a(i, 6)) {
            return !this.c;
        }
        if (iun.a(i, 3)) {
            int iOrdinal = jbg.h(this).ordinal();
            if (iOrdinal == 0) {
                return this.c;
            }
            if (iOrdinal == 1) {
                return !this.c;
            }
            throw new fctg();
        }
        if (!iun.a(i, 4)) {
            end.a();
            throw new fcta();
        }
        int iOrdinal2 = jbg.h(this).ordinal();
        if (iOrdinal2 == 0) {
            return !this.c;
        }
        if (iOrdinal2 == 1) {
            return this.c;
        }
        throw new fctg();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iuo
    public final Object a(int i, fdap fdapVar) {
        if (this.a.b() <= 0 || !this.a.e() || !this.C) {
            return fdapVar.invoke(e);
        }
        int iC = j(i) ? this.a.c() : this.a.a();
        fdci fdciVar = new fdci();
        fdciVar.a = this.b.a(iC, iC);
        int iD = this.a.d();
        int iG = fddu.g(iD + iD, this.a.b());
        Object objInvoke = null;
        for (int i2 = 0; objInvoke == null && i((enb) fdciVar.a, i) && i2 < iG; i2++) {
            enb enbVar = (enb) fdciVar.a;
            int i3 = enbVar.a;
            int i4 = enbVar.b;
            if (j(i)) {
                i4++;
            } else {
                i3--;
            }
            enb enbVarA = this.b.a(i3, i4);
            this.b.b((enb) fdciVar.a);
            fdciVar.a = enbVarA;
            jci.d(this);
            objInvoke = fdapVar.invoke(new eng(this, fdciVar, i));
        }
        this.b.b((enb) fdciVar.a);
        jci.d(this);
        return objInvoke;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final ixn b(ixp ixpVar, ixk ixkVar, long j) {
        final iyl iylVarE = ixkVar.e(j);
        return ixpVar.ej(iylVarE.a, iylVarE.b, fcvp.a, new fdap() { // from class: ene
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                ((iyk) obj).s(iylVarE, 0, 0, 0.0f);
                return fctx.a;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final /* synthetic */ int e(ivu ivuVar, ivt ivtVar, int i) {
        return jcc.a(this, ivuVar, ivtVar, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final /* synthetic */ int f(ivu ivuVar, ivt ivtVar, int i) {
        return jcc.b(this, ivuVar, ivtVar, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final /* synthetic */ int g(ivu ivuVar, ivt ivtVar, int i) {
        return jcc.c(this, ivuVar, ivtVar, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jcd
    public final /* synthetic */ int h(ivu ivuVar, ivt ivtVar, int i) {
        return jcc.d(this, ivuVar, ivtVar, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0057  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(enb enbVar, int i) {
        if (!iun.a(i, 5) && !iun.a(i, 6)) {
            if (iun.a(i, 3) || iun.a(i, 4)) {
                if (this.d != dwm.a) {
                }
            } else if (!iun.a(i, 1) && !iun.a(i, 2)) {
                end.a();
                throw new fcta();
            }
            if (j(i)) {
            }
        } else if (this.d != dwm.b) {
            if (j(i)) {
                if (enbVar.a > 0) {
                    return true;
                }
            } else if (enbVar.b < this.a.b() - 1) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jac
    public final jaa p() {
        return jad.a(new fcti(iuq.a, this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jaf
    public final /* synthetic */ Object q(izw izwVar) {
        return jab.a(this, izwVar);
    }
}
