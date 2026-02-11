package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdnq implements fdoc, fdne {
    public Object a = fdny.p;
    public fdiu b;
    final /* synthetic */ fdnw c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdnq(fdnw fdnwVar) {
        this.c = fdnwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdne
    public final void C(fdzf fdzfVar, int i) {
        fdiu fdiuVar = this.b;
        if (fdiuVar != null) {
            fdiuVar.C(fdzfVar, i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f8 A[SYNTHETIC] */
    @Override // defpackage.fdoc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        fdau fdauVar;
        Object objN;
        boolean z = true;
        if (this.a == fdny.p || this.a == fdny.l) {
            fdnw fdnwVar = this.c;
            fdhz fdhzVar = fdnwVar.d;
            fdoh fdohVar = (fdoh) fdhzVar.a;
            while (true) {
                boolean z2 = false;
                if (fdnwVar.y()) {
                    this.a = fdny.l;
                    Throwable thO = fdnwVar.o();
                    if (thO != null) {
                        throw fdzh.b(thO);
                    }
                    z = false;
                } else {
                    fdhy fdhyVar = fdnwVar.b;
                    long jB = fdhyVar.b();
                    long j = fdny.b;
                    long j2 = jB / j;
                    int i = (int) (jB % j);
                    if (fdohVar.b != j2) {
                        fdoh fdohVarS = fdnwVar.s(j2, fdohVar);
                        if (fdohVarS != null) {
                            fdohVar = fdohVarS;
                        } else {
                            continue;
                        }
                    }
                    fdnw fdnwVar2 = fdnwVar;
                    Object objN2 = fdnwVar2.n(fdohVar, i, jB, null);
                    fdzi fdziVar = fdny.m;
                    if (objN2 == fdziVar) {
                        throw new IllegalStateException("unreachable");
                    }
                    fdzi fdziVar2 = fdny.o;
                    if (objN2 == fdziVar2) {
                        if (jB < fdnwVar2.h()) {
                            fdohVar.p();
                        }
                        fdnwVar = fdnwVar2;
                    } else {
                        fdzi fdziVar3 = fdny.n;
                        if (objN2 == fdziVar3) {
                            fdiu fdiuVarA = fdiw.a(fcym.c(fcxyVar));
                            try {
                                this.b = fdiuVarA;
                                Object objN3 = fdnwVar2.n(fdohVar, i, jB, this);
                                if (objN3 == fdziVar) {
                                    fdnw.D(this, fdohVar, i);
                                } else {
                                    fdiu fdiuVar = null;
                                    if (objN3 == fdziVar2) {
                                        if (jB < fdnwVar2.h()) {
                                            fdohVar.p();
                                        }
                                        fdoh fdohVar2 = (fdoh) fdhzVar.a;
                                        while (true) {
                                            if (fdnwVar2.y()) {
                                                fdiu fdiuVar2 = this.b;
                                                fdiuVar2.getClass();
                                                this.b = fdiuVar;
                                                this.a = fdny.l;
                                                Throwable thO2 = fdnwVar2.o();
                                                if (thO2 == null) {
                                                    fdiuVar2.w(Boolean.valueOf(z2));
                                                } else {
                                                    if (fdkb.b) {
                                                        thO2 = fdzh.a(thO2, fdiuVar2);
                                                    }
                                                    fdiuVar2.w(fctl.a(thO2));
                                                }
                                            } else {
                                                long jB2 = fdhyVar.b();
                                                fdhy fdhyVar2 = fdhyVar;
                                                long j3 = jB2 / j;
                                                int i2 = (int) (jB2 % j);
                                                if (fdohVar2.b == j3) {
                                                    objN = fdnwVar2.n(fdohVar2, i2, jB2, this);
                                                    if (objN != fdziVar) {
                                                        fdnw.D(this, fdohVar2, i2);
                                                        break;
                                                    }
                                                    if (objN == fdziVar2) {
                                                        if (jB2 < fdnwVar2.h()) {
                                                            fdohVar2.p();
                                                        }
                                                        fdhyVar = fdhyVar2;
                                                        fdiuVar = null;
                                                        z2 = false;
                                                    } else {
                                                        if (objN == fdziVar3) {
                                                            throw new IllegalStateException("unexpected");
                                                        }
                                                        fdohVar2.p();
                                                        this.a = objN;
                                                        fdauVar = null;
                                                        this.b = null;
                                                    }
                                                } else {
                                                    fdoh fdohVarS2 = fdnwVar2.s(j3, fdohVar2);
                                                    if (fdohVarS2 != null) {
                                                        fdohVar2 = fdohVarS2;
                                                        objN = fdnwVar2.n(fdohVar2, i2, jB2, this);
                                                        if (objN != fdziVar) {
                                                        }
                                                    } else {
                                                        continue;
                                                        fdhyVar = fdhyVar2;
                                                        fdiuVar = null;
                                                        z2 = false;
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        fdohVar.p();
                                        this.a = objN3;
                                        fdauVar = null;
                                        this.b = null;
                                    }
                                    fdiuVarA.f(true, fdauVar);
                                }
                                Object objM = fdiuVarA.m();
                                if (objM == fcyl.a) {
                                    fcxyVar.getClass();
                                }
                                return objM;
                            } catch (Throwable th) {
                                fdiuVarA.E();
                                throw th;
                            }
                        }
                        fdohVar.p();
                        this.a = objN2;
                        z = true;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdoc
    public final Object b() throws Throwable {
        Object obj = this.a;
        fdzi fdziVar = fdny.p;
        if (obj == fdziVar) {
            throw new IllegalStateException("`hasNext()` has not been invoked");
        }
        this.a = fdziVar;
        if (obj != fdny.l) {
            return obj;
        }
        throw fdzh.b(this.c.p());
    }
}
