package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class iqy extends icr implements jgg, iqp {
    public iqp a;
    public iqt b;
    private iqy c;
    private final Object d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public iqy(iqp iqpVar, iqt iqtVar) {
        this.a = iqpVar;
        this.b = iqtVar == null ? new iqt() : iqtVar;
        this.d = "androidx.compose.ui.input.nestedscroll.NestedScrollNode";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final iqp j() {
        if (this.C) {
            return f();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iqp
    public final long a(long j, long j2, int i) {
        long jA = this.a.a(j, j2, i);
        iqp iqpVarJ = j();
        return ihs.e(jA, iqpVarJ != null ? iqpVarJ.a(ihs.e(j, jA), ihs.d(j2, jA), i) : 0L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.iqp
    public final long b(long j, int i) {
        iqp iqpVarJ = j();
        long jB = iqpVarJ != null ? iqpVarJ.b(j, i) : 0L;
        return ihs.e(jB, this.a.b(ihs.d(j, jB), i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.iqp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(long j, long j2, fcxy fcxyVar) {
        iqv iqvVar;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7;
        if (fcxyVar instanceof iqv) {
            iqvVar = (iqv) fcxyVar;
            int i = iqvVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                iqvVar.e = i - Integer.MIN_VALUE;
            } else {
                iqvVar = new iqv(this, fcxyVar);
            }
        }
        iqv iqvVar2 = iqvVar;
        Object objC = iqvVar2.c;
        fcyl fcylVar = fcyl.a;
        int i2 = iqvVar2.e;
        if (i2 == 0) {
            fctl.b(objC);
            iqp iqpVar = this.a;
            iqvVar2.a = j;
            iqvVar2.b = j2;
            iqvVar2.e = 1;
            objC = iqpVar.c(j, j2, iqvVar2);
            if (objC != fcylVar) {
                j3 = j;
                j4 = j2;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j7 = iqvVar2.a;
            fctl.b(objC);
            j6 = ((kjo) objC).a;
            j5 = j7;
            return new kjo(kjo.d(j5, j6));
        }
        j4 = iqvVar2.b;
        j3 = iqvVar2.a;
        fctl.b(objC);
        j5 = ((kjo) objC).a;
        iqp iqpVarJ = this.C ? j() : this.c;
        if (iqpVarJ == null) {
            j6 = 0;
            return new kjo(kjo.d(j5, j6));
        }
        long jD = kjo.d(j3, j5);
        long jC = kjo.c(j4, j5);
        iqvVar2.a = j5;
        iqvVar2.e = 2;
        objC = iqpVarJ.c(jD, jC, iqvVar2);
        if (objC != fcylVar) {
            j7 = j5;
            j6 = ((kjo) objC).a;
            j5 = j7;
            return new kjo(kjo.d(j5, j6));
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004b, code lost:
    
        if (r9 != r1) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.iqp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(long j, fcxy fcxyVar) throws Throwable {
        iqw iqwVar;
        long j2;
        long j3;
        if (fcxyVar instanceof iqw) {
            iqwVar = (iqw) fcxyVar;
            int i = iqwVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                iqwVar.d = i - Integer.MIN_VALUE;
            } else {
                iqwVar = new iqw(this, fcxyVar);
            }
        }
        Object objD = iqwVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = iqwVar.d;
        if (i2 == 0) {
            fctl.b(objD);
            iqp iqpVarJ = j();
            if (iqpVarJ == null) {
                j2 = 0;
                iqp iqpVar = this.a;
                long jC = kjo.c(j, j2);
                iqwVar.a = j2;
                iqwVar.d = 2;
                objD = iqpVar.d(jC, iqwVar);
                if (objD != fcylVar) {
                    j3 = j2;
                    return new kjo(kjo.d(j3, ((kjo) objD).a));
                }
                return fcylVar;
            }
            iqwVar.a = j;
            iqwVar.d = 1;
            objD = iqpVarJ.d(j, iqwVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j3 = iqwVar.a;
                fctl.b(objD);
                return new kjo(kjo.d(j3, ((kjo) objD).a));
            }
            j = iqwVar.a;
            fctl.b(objD);
        }
        j2 = ((kjo) objD).a;
        iqp iqpVar2 = this.a;
        long jC2 = kjo.c(j, j2);
        iqwVar.a = j2;
        iqwVar.d = 2;
        objD = iqpVar2.d(jC2, iqwVar);
        if (objD != fcylVar) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public final void dU() {
        i();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jgg
    public final Object dZ() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final iqy f() {
        if (this.C) {
            return (iqy) jgh.a(this);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fdjx g() {
        fdjx fdjxVarG;
        iqy iqyVarF = f();
        if (iqyVarF != null && (fdjxVarG = iqyVarF.g()) != null) {
            return fdjxVarG;
        }
        fdjx fdjxVar = this.b.d;
        if (fdjxVar != null) {
            return fdjxVar;
        }
        throw new IllegalStateException("in order to access nested coroutine scope you need to attach dispatcher to the `Modifier.nestedScroll` first.");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h() {
        iqt iqtVar = this.b;
        if (iqtVar.a == this) {
            iqtVar.a = null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i() {
        iqt iqtVar = this.b;
        iqtVar.a = this;
        iqtVar.b = null;
        this.c = null;
        iqtVar.c = new iqx(this);
        iqtVar.d = E();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.icr
    public final void s() {
        fdci fdciVar = new fdci();
        jgh.b(this, new iqz(fdciVar));
        iqy iqyVar = (iqy) ((jgg) fdciVar.a);
        this.c = iqyVar;
        this.b.b = iqyVar;
        h();
    }
}
