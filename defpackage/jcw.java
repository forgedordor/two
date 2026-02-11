package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jcw {
    public final jcr a;
    public boolean b;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public int g;
    public int h;
    public boolean i;
    public boolean j;
    public int k;
    public boolean l;
    public boolean m;
    public int n;
    public jdm p;
    public int q = 5;
    public final jdv o = new jdv(this);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jcw(jcr jcrVar) {
        this.a = jcrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final jer a() {
        return this.a.v.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final kil b() {
        jdv jdvVar = this.o;
        if (jdvVar.j) {
            return new kil(jdvVar.d);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final kil c() {
        jdm jdmVar = this.p;
        if (jdmVar != null) {
            return jdmVar.l;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        this.o.x = true;
        jdm jdmVar = this.p;
        if (jdmVar != null) {
            jdmVar.r = true;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        this.e = true;
        this.f = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f() {
        int iAC = this.a.aC();
        if (iAC == 3) {
            if (this.o.y) {
                i(true);
            } else {
                j(true);
            }
        } else if (iAC == 4) {
            iAC = 4;
            if (this.o.y) {
            }
        }
        if (iAC == 4) {
            jdm jdmVar = this.p;
            if (jdmVar == null || !jdmVar.s) {
                k(true);
            } else {
                l(true);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(int i) {
        int i2 = this.k;
        this.k = i;
        if ((i2 == 0) != (i == 0)) {
            jcr jcrVarS = this.a.s();
            jcw jcwVar = jcrVarS != null ? jcrVarS.w : null;
            if (jcwVar != null) {
                if (i == 0) {
                    jcwVar.g(jcwVar.k - 1);
                } else {
                    jcwVar.g(jcwVar.k + 1);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(int i) {
        int i2 = this.n;
        this.n = i;
        if ((i2 == 0) != (i == 0)) {
            jcr jcrVarS = this.a.s();
            jcw jcwVar = jcrVarS != null ? jcrVarS.w : null;
            if (jcwVar != null) {
                if (i == 0) {
                    jcwVar.h(jcwVar.n - 1);
                } else {
                    jcwVar.h(jcwVar.n + 1);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(boolean z) {
        if (this.j != z) {
            this.j = z;
            if (z) {
                if (this.i) {
                    return;
                }
                g(this.k + 1);
            } else {
                if (this.i) {
                    return;
                }
                g(this.k - 1);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(boolean z) {
        if (this.i != z) {
            this.i = z;
            if (z) {
                if (this.j) {
                    return;
                }
                g(this.k + 1);
            } else {
                if (this.j) {
                    return;
                }
                g(this.k - 1);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(boolean z) {
        if (this.m != z) {
            this.m = z;
            if (z) {
                if (this.l) {
                    return;
                }
                h(this.n + 1);
            } else {
                if (this.l) {
                    return;
                }
                h(this.n - 1);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(boolean z) {
        if (this.l != z) {
            this.l = z;
            if (z) {
                if (this.m) {
                    return;
                }
                h(this.n + 1);
            } else {
                if (this.m) {
                    return;
                }
                h(this.n - 1);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m() {
        jdv jdvVar = this.o;
        if ((jdvVar.r != null || jdvVar.p().f() != null) && jdvVar.q) {
            jdvVar.q = false;
            jdvVar.r = jdvVar.p().f();
            jcr jcrVarS = this.a.s();
            if (jcrVarS != null) {
                jcr.ay(jcrVarS, false, 7);
            }
        }
        jdm jdmVar = this.p;
        if (jdmVar != null) {
            if (jdmVar.u == null) {
                jdf jdfVarC = jdmVar.q().C();
                jdfVarC.getClass();
                if (jdfVarC.f() == null) {
                    return;
                }
            }
            if (jdmVar.t) {
                jdmVar.t = false;
                jdf jdfVarC2 = jdmVar.q().C();
                jdfVarC2.getClass();
                jdmVar.u = jdfVarC2.f();
                jcr jcrVar = this.a;
                if (jcx.a(jcrVar)) {
                    jcr jcrVarS2 = jcrVar.s();
                    if (jcrVarS2 != null) {
                        jcr.ay(jcrVarS2, false, 7);
                        return;
                    }
                    return;
                }
                jcr jcrVarS3 = jcrVar.s();
                if (jcrVarS3 != null) {
                    jcr.aw(jcrVarS3, false, 7);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean n() {
        return this.o.v;
    }
}
