package defpackage;

import androidx.car.app.model.Alert;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jbx extends jer {
    private static final ikb h;
    public final jgc f;
    public jdf g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        iii iiiVar = new iii();
        iiiVar.k(ije.e);
        iiiVar.r(1.0f);
        iiiVar.s(1);
        h = iiiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jbx(jcr jcrVar) {
        super(jcrVar);
        jgc jgcVar = new jgc();
        this.f = jgcVar;
        jgcVar.y = this;
        this.g = jcrVar.j != null ? new jbw(this) : null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void G() {
        if (this.k) {
            return;
        }
        this.t.v().A();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jer
    public final /* synthetic */ icr A() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jer
    public final jdf C() {
        return this.g;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jer
    public final void D() {
        if (this.g == null) {
            this.g = new jbw(this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:83:0x00fd */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:86:0x00b3 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:88:0x00b3 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:91:0x00f8 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [icr] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [icr] */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v10, types: [hum] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13, types: [hum] */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // defpackage.jer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void E(jel jelVar, long j, jbu jbuVar, int i, boolean z) {
        int i2;
        boolean z2;
        boolean z3;
        long j2 = j;
        jcr jcrVar = this.t;
        jel jelVar2 = jelVar;
        if (jelVar2.c(jcrVar)) {
            if (aC(j2)) {
                i2 = i;
                z2 = z;
            } else {
                i2 = i;
                if (ita.b(i2, 1) && (Float.floatToRawIntBits(X(j2, aa())) & Alert.DURATION_SHOW_INDEFINITELY) < 2139095040) {
                    z2 = false;
                }
            }
            z3 = true;
            if (z3) {
                return;
            }
            int i3 = jbuVar.c;
            hum humVarP = jcrVar.p();
            Object[] objArr = humVarP.a;
            int i4 = humVarP.b - 1;
            loop0: while (i4 >= 0) {
                jcr jcrVar2 = (jcr) objArr[i4];
                if (jcrVar2.f()) {
                    jelVar2.b(jcrVar2, j2, jbuVar, i2, z2);
                    long jB = jbuVar.b();
                    if (jbn.a(jB) < 0.0f && jbn.d(jB) && !jbn.c(jB)) {
                        icr icrVarAd = super.ad(jet.h(16));
                        if (icrVarAd == null || !icrVarAd.C) {
                            break;
                        }
                        if (!icrVarAd.D().C) {
                            itw.d("visitLocalDescendants called on an unattached node");
                        }
                        icr icrVarD = icrVarAd.D();
                        if ((icrVarD.u & 16) == 0) {
                            break;
                        }
                        while (icrVarD != null) {
                            if ((icrVarD.t & 16) != 0) {
                                jbi jbiVarA = icrVarD;
                                ?? humVar = 0;
                                while (jbiVarA != 0) {
                                    if (jbiVarA instanceof jfv) {
                                        if (((jfv) jbiVarA).y()) {
                                            jbuVar.c = jbuVar.a() - 1;
                                        }
                                    } else if ((jbiVarA.t & 16) != 0 && (jbiVarA instanceof jbi)) {
                                        icr icrVar = jbiVarA.E;
                                        int i5 = 0;
                                        jbiVarA = jbiVarA;
                                        humVar = humVar;
                                        while (icrVar != null) {
                                            if ((icrVar.t & 16) != 0) {
                                                i5++;
                                                humVar = humVar;
                                                if (i5 == 1) {
                                                    jbiVarA = icrVar;
                                                } else {
                                                    if (humVar == 0) {
                                                        humVar = new hum(new icr[16]);
                                                    }
                                                    if (jbiVarA != 0) {
                                                        humVar.n(jbiVarA);
                                                    }
                                                    humVar.n(icrVar);
                                                    jbiVarA = 0;
                                                }
                                            }
                                            icrVar = icrVar.w;
                                            jbiVarA = jbiVarA;
                                            humVar = humVar;
                                        }
                                        if (i5 != 1) {
                                        }
                                    }
                                    jbiVarA = jbg.a(humVar);
                                }
                            }
                            icrVarD = icrVarD.w;
                        }
                        break loop0;
                    }
                }
                i4--;
                jelVar2 = jelVar;
                j2 = j;
                i2 = i;
            }
            jbuVar.c = i3;
            return;
        }
        i2 = i;
        z2 = z;
        z3 = false;
        if (z3) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jer
    public final void F(ijb ijbVar, ini iniVar) throws Throwable {
        jcr jcrVar = this.t;
        jfh jfhVarA = jcv.a(jcrVar);
        hum humVarP = jcrVar.p();
        Object[] objArr = humVarP.a;
        int i = humVarP.b;
        for (int i2 = 0; i2 < i; i2++) {
            jcr jcrVar2 = (jcr) objArr[i2];
            if (jcrVar2.f()) {
                jcrVar2.L(ijbVar, iniVar);
            }
        }
        if (jfhVarA.A()) {
            aj(ijbVar, h);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ivt
    public final int a(int i) {
        jbz jbzVarR = this.t.r();
        ixm ixmVarA = jbzVarR.a();
        jcr jcrVar = jbzVarR.a;
        return ixmVarA.a(jcrVar.x(), jcrVar.D(), i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ivt
    public final int b(int i) {
        jbz jbzVarR = this.t.r();
        ixm ixmVarA = jbzVarR.a();
        jcr jcrVar = jbzVarR.a;
        return ixmVarA.b(jcrVar.x(), jcrVar.D(), i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ivt
    public final int c(int i) {
        jbz jbzVarR = this.t.r();
        ixm ixmVarA = jbzVarR.a();
        jcr jcrVar = jbzVarR.a;
        return ixmVarA.c(jcrVar.x(), jcrVar.D(), i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ivt
    public final int d(int i) {
        jbz jbzVarR = this.t.r();
        ixm ixmVarA = jbzVarR.a();
        jcr jcrVar = jbzVarR.a;
        return ixmVarA.d(jcrVar.x(), jcrVar.D(), i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixk
    public final iyl e(long j) {
        if (this.v) {
            jdf jdfVar = this.g;
            jdfVar.getClass();
            j = jdfVar.d;
        }
        z(j);
        jcr jcrVar = this.t;
        hum humVarQ = jcrVar.q();
        Object[] objArr = humVarQ.a;
        int i = humVarQ.b;
        for (int i2 = 0; i2 < i; i2++) {
            ((jcr) objArr[i2]).v().G = 3;
        }
        ay(jcrVar.q.e(this, jcrVar.D(), j));
        ar();
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jer, defpackage.iyl
    protected final void ef(long j, float f, fdap fdapVar) {
        super.ef(j, f, fdapVar);
        G();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jde
    public final int s(itz itzVar) {
        jdf jdfVar = this.g;
        if (jdfVar != null) {
            return jdfVar.s(itzVar);
        }
        jdv jdvVar = (jdv) af();
        if (!jdvVar.l) {
            if (jdvVar.D() == 1) {
                jaj jajVar = jdvVar.w;
                jajVar.f = true;
                if (jajVar.b) {
                    jdvVar.r();
                }
            } else {
                jdvVar.w.g = true;
            }
        }
        jdvVar.i().l = true;
        jdvVar.k();
        jdvVar.i().l = false;
        Integer num = (Integer) jdvVar.w.h.get(itzVar);
        if (num == null) {
            return Integer.MIN_VALUE;
        }
        return num.intValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jer, defpackage.iyl
    public final void x(long j, float f, ini iniVar) {
        super.x(j, f, iniVar);
        G();
    }
}
