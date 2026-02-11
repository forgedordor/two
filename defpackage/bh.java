package defpackage;

import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes.dex */
public class bh {
    protected int A;
    protected int B;
    public int C;
    protected int D;
    protected int E;
    public int F;
    public int G;
    public float H;
    public float I;
    public Object J;
    public int K;
    int L;
    int M;
    int N;
    int O;
    boolean P;
    boolean Q;
    boolean R;
    boolean S;
    boolean T;
    boolean U;
    public int V;
    public int W;
    boolean X;
    boolean Y;
    public float Z;
    public float aa;
    bh ab;
    bh ac;
    public int ad;
    public int ae;
    private int af;
    private int ag;
    final bg i;
    final bg j;
    final bg k;
    final bg l;
    final bg m;
    final bg n;
    final bg o;
    final bg p;
    protected final ArrayList q;
    public bh r;
    int s;
    int t;
    public float u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;
    public int a = -1;
    public int b = -1;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public int h = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bh() {
        bg bgVar = new bg(this, 2);
        this.i = bgVar;
        bg bgVar2 = new bg(this, 3);
        this.j = bgVar2;
        bg bgVar3 = new bg(this, 4);
        this.k = bgVar3;
        bg bgVar4 = new bg(this, 5);
        this.l = bgVar4;
        bg bgVar5 = new bg(this, 6);
        this.m = bgVar5;
        bg bgVar6 = new bg(this, 8);
        this.n = bgVar6;
        bg bgVar7 = new bg(this, 9);
        this.o = bgVar7;
        this.p = new bg(this, 7);
        ArrayList arrayList = new ArrayList();
        this.q = arrayList;
        this.r = null;
        this.s = 0;
        this.t = 0;
        this.u = 0.0f;
        this.v = -1;
        this.w = 0;
        this.x = 0;
        this.af = 0;
        this.ag = 0;
        this.y = 0;
        this.z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.H = 0.5f;
        this.I = 0.5f;
        this.ad = 1;
        this.ae = 1;
        this.K = 0;
        this.V = 0;
        this.W = 0;
        this.Z = 0.0f;
        this.aa = 0.0f;
        this.ab = null;
        this.ac = null;
        arrayList.add(bgVar);
        arrayList.add(bgVar2);
        arrayList.add(bgVar3);
        arrayList.add(bgVar4);
        arrayList.add(bgVar6);
        arrayList.add(bgVar7);
        arrayList.add(bgVar5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void A(bc bcVar, boolean z, boolean z2, bg bgVar, bg bgVar2, int i, int i2, int i3, int i4, float f, boolean z3, boolean z4, int i5, int i6, int i7) {
        be beVarE = bcVar.e(bgVar);
        be beVarE2 = bcVar.e(bgVar2);
        be beVarE3 = bcVar.e(bgVar.b);
        be beVarE4 = bcVar.e(bgVar2.b);
        int iA = bgVar.a();
        int iA2 = bgVar2.a();
        int i8 = this.K;
        boolean z5 = i8 != 8;
        int i9 = i8 == 8 ? 0 : i3;
        boolean z6 = (!z5) | z2;
        if (beVarE3 == null && beVarE4 == null) {
            az azVarA = bcVar.a();
            azVarA.g(beVarE, i);
            bcVar.g(azVarA);
            if (z3) {
                return;
            }
            if (z) {
                bcVar.g(bc.c(bcVar, beVarE2, beVarE, i4, true));
                return;
            } else {
                if (z6) {
                    bcVar.g(bc.c(bcVar, beVarE2, beVarE, i9, false));
                    return;
                }
                az azVarA2 = bcVar.a();
                azVarA2.g(beVarE2, i2);
                bcVar.g(azVarA2);
                return;
            }
        }
        if (beVarE3 != null && beVarE4 == null) {
            az azVarA3 = bcVar.a();
            azVarA3.h(beVarE, beVarE3, iA);
            bcVar.g(azVarA3);
            if (z) {
                bcVar.g(bc.c(bcVar, beVarE2, beVarE, i4, true));
                return;
            }
            if (z3) {
                return;
            }
            if (z6) {
                az azVarA4 = bcVar.a();
                azVarA4.h(beVarE2, beVarE, i9);
                bcVar.g(azVarA4);
                return;
            } else {
                az azVarA5 = bcVar.a();
                azVarA5.g(beVarE2, i2);
                bcVar.g(azVarA5);
                return;
            }
        }
        if (beVarE3 == null) {
            az azVarA6 = bcVar.a();
            azVarA6.h(beVarE2, beVarE4, -iA2);
            bcVar.g(azVarA6);
            if (z) {
                bcVar.g(bc.c(bcVar, beVarE2, beVarE, i4, true));
                return;
            }
            if (z3) {
                return;
            }
            if (z6) {
                az azVarA7 = bcVar.a();
                azVarA7.h(beVarE2, beVarE, i9);
                bcVar.g(azVarA7);
                return;
            } else {
                az azVarA8 = bcVar.a();
                azVarA8.g(beVarE, i);
                bcVar.g(azVarA8);
                return;
            }
        }
        if (!z6) {
            int i10 = i6;
            if (z3) {
                bcVar.i(beVarE, beVarE3, iA, 3);
                bcVar.j(beVarE2, beVarE4, -iA2, 3);
                bcVar.g(bc.b(bcVar, beVarE, beVarE3, iA, f, beVarE4, beVarE2, iA2, true));
                return;
            }
            if (z4) {
                return;
            }
            int i11 = -iA2;
            if (i5 == 1) {
                if (i10 <= i9) {
                    i10 = i9;
                }
                if (i7 > 0) {
                    if (i7 < i10) {
                        i10 = i7;
                    } else {
                        bcVar.j(beVarE2, beVarE, i7, 3);
                    }
                }
                bcVar.n(beVarE2, beVarE, i10, 3);
                bcVar.i(beVarE, beVarE3, iA, 2);
                bcVar.j(beVarE2, beVarE4, i11, 2);
                bcVar.m(beVarE, beVarE3, iA, f, beVarE4, beVarE2, iA2);
                return;
            }
            if (i10 != 0 || i7 != 0) {
                if (i7 > 0) {
                    bcVar.j(beVarE2, beVarE, i7, 3);
                }
                bcVar.i(beVarE, beVarE3, iA, 2);
                bcVar.j(beVarE2, beVarE4, i11, 2);
                bcVar.m(beVarE, beVarE3, iA, f, beVarE4, beVarE2, iA2);
                return;
            }
            az azVarA9 = bcVar.a();
            azVarA9.h(beVarE, beVarE3, iA);
            bcVar.g(azVarA9);
            az azVarA10 = bcVar.a();
            azVarA10.h(beVarE2, beVarE4, i11);
            bcVar.g(azVarA10);
            return;
        }
        if (z) {
            bcVar.g(bc.c(bcVar, beVarE2, beVarE, i4, true));
        } else {
            az azVarA11 = bcVar.a();
            azVarA11.h(beVarE2, beVarE, i9);
            bcVar.g(azVarA11);
        }
        int i12 = bgVar.h;
        if (i12 != bgVar2.h) {
            int i13 = -iA2;
            if (i12 == 2) {
                az azVarA12 = bcVar.a();
                azVarA12.h(beVarE, beVarE3, iA);
                bcVar.g(azVarA12);
                be beVarF = bcVar.f();
                az azVarA13 = bcVar.a();
                azVarA13.j(beVarE2, beVarE4, beVarF, i13);
                bcVar.g(azVarA13);
                return;
            }
            be beVarF2 = bcVar.f();
            az azVarA14 = bcVar.a();
            azVarA14.i(beVarE, beVarE3, beVarF2, iA);
            bcVar.g(azVarA14);
            az azVarA15 = bcVar.a();
            azVarA15.h(beVarE2, beVarE4, i13);
            bcVar.g(azVarA15);
            return;
        }
        if (beVarE3 == beVarE4) {
            bcVar.g(bc.b(bcVar, beVarE, beVarE3, 0, 0.5f, beVarE4, beVarE2, 0, true));
            return;
        }
        if (z4) {
            return;
        }
        int i14 = -iA2;
        int i15 = bgVar.i;
        be beVarF3 = bcVar.f();
        az azVarA16 = bcVar.a();
        azVarA16.i(beVarE, beVarE3, beVarF3, iA);
        if (i15 != 2) {
            bcVar.k(azVarA16, (int) (-azVarA16.d.a(beVarF3)));
        }
        bcVar.g(azVarA16);
        int i16 = bgVar2.i;
        be beVarF4 = bcVar.f();
        az azVarA17 = bcVar.a();
        azVarA17.j(beVarE2, beVarE4, beVarF4, i14);
        if (i16 != 2) {
            bcVar.k(azVarA17, (int) (-azVarA17.d.a(beVarF4)));
        }
        bcVar.g(azVarA17);
        bcVar.g(bc.b(bcVar, beVarE, beVarE3, iA, f, beVarE4, beVarE2, iA2, false));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        return this.x + this.t;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b() {
        return this.af + this.A;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c() {
        return this.ag + this.B;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int d() {
        if (this.K == 8) {
            return 0;
        }
        return this.t;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int e() {
        int iMax = this.t;
        if (this.ae == 3) {
            if (this.d == 1) {
                iMax = Math.max(this.g, iMax);
            } else {
                iMax = this.g;
                if (iMax > 0) {
                    this.t = iMax;
                } else {
                    iMax = 0;
                }
            }
            int i = this.h;
            if (i > 0 && i < iMax) {
                return i;
            }
        }
        return iMax;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int f() {
        int iMax = this.s;
        if (this.ad == 3) {
            if (this.c == 1) {
                iMax = Math.max(this.e, iMax);
            } else {
                iMax = this.e;
                if (iMax > 0) {
                    this.s = iMax;
                } else {
                    iMax = 0;
                }
            }
            int i = this.f;
            if (i > 0 && i < iMax) {
                return i;
            }
        }
        return iMax;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int g() {
        return this.w + this.s;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int h() {
        if (this.K == 8) {
            return 0;
        }
        return this.s;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void i() {
        this.i.b();
        this.j.b();
        this.k.b();
        this.l.b();
        this.m.b();
        this.n.b();
        this.o.b();
        this.p.b();
        this.r = null;
        this.s = 0;
        this.t = 0;
        this.u = 0.0f;
        this.v = -1;
        this.w = 0;
        this.x = 0;
        this.af = 0;
        this.ag = 0;
        this.y = 0;
        this.z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.D = 0;
        this.E = 0;
        this.F = 0;
        this.G = 0;
        this.H = 0.5f;
        this.I = 0.5f;
        this.ad = 1;
        this.ae = 1;
        this.J = null;
        this.K = 0;
        this.T = false;
        this.U = false;
        this.V = 0;
        this.W = 0;
        this.X = false;
        this.Y = false;
        this.Z = 0.0f;
        this.aa = 0.0f;
        this.a = -1;
        this.b = -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void j(ba baVar) {
        this.i.e();
        this.j.e();
        this.k.e();
        this.l.e();
        this.m.e();
        this.p.e();
        this.n.e();
        this.o.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(int i) {
        this.t = i;
        int i2 = this.E;
        if (i < i2) {
            this.t = i2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(int i, int i2) {
        this.w = i;
        int i3 = i2 - i;
        this.s = i3;
        int i4 = this.D;
        if (i3 < i4) {
            this.s = i4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(int i) {
        if (i < 0) {
            this.E = 0;
        } else {
            this.E = i;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n(int i) {
        if (i < 0) {
            this.D = 0;
        } else {
            this.D = i;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void o(int i, int i2) {
        this.A = i;
        this.B = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p(int i, int i2) {
        this.x = i;
        int i3 = i2 - i;
        this.t = i3;
        int i4 = this.E;
        if (i3 < i4) {
            this.t = i4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void q(int i) {
        this.s = i;
        int i2 = this.D;
        if (i < i2) {
            this.s = i2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void r() {
        int i = this.w;
        int i2 = this.x;
        int i3 = this.s + i;
        int i4 = this.t + i2;
        this.af = i;
        this.ag = i2;
        this.y = i3 - i;
        this.z = i4 - i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean s() {
        return this.C > 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean t() {
        return this.r == null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "(" + this.w + ", " + this.x + ") - (" + this.s + " x " + this.t + ") wrap: (" + this.F + " x " + this.G + ")";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bg u(int i) {
        switch (i - 1) {
            case 1:
                return this.i;
            case 2:
                return this.j;
            case 3:
                return this.k;
            case 4:
                return this.l;
            case 5:
                return this.m;
            case 6:
            default:
                return this.p;
            case 7:
                return this.n;
            case 8:
                return this.o;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void v(int i, bh bhVar, int i2, int i3, int i4) {
        u(i).d(bhVar.u(i2), i3, i4, 2, 0, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void w(int i) {
        this.ad = i;
        if (i == 2) {
            q(this.F);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void x(int i) {
        this.ae = i;
        if (i == 2) {
            k(this.G);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0394  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0413  */
    /* JADX WARN: Removed duplicated region for block: B:228:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void y(bc bcVar) {
        be beVar;
        boolean z;
        boolean z2;
        int i;
        bg bgVar;
        int i2;
        float f;
        int i3;
        int i4;
        boolean z3;
        boolean z4;
        bh bhVar;
        int i5;
        int i6;
        bg bgVar2;
        be beVar2;
        be beVar3;
        be beVar4;
        be beVar5;
        bg bgVar3;
        bg bgVar4;
        boolean z5;
        be beVar6;
        int i7;
        boolean z6;
        boolean z7;
        int i8;
        int i9;
        char c;
        boolean z8;
        be beVar7;
        bc bcVar2;
        bh bhVar2;
        int i10;
        bg bgVar5;
        bg bgVar6;
        boolean z9;
        bg bgVar7;
        boolean z10;
        bg bgVar8;
        boolean z11;
        boolean z12;
        bh bhVar3;
        bh bhVar4;
        bh bhVar5;
        bh bhVar6;
        bh bhVar7;
        bh bhVar8;
        bc bcVar3 = bcVar;
        bg bgVar9 = this.i;
        bg bgVar10 = this.j;
        bg bgVar11 = this.k;
        bg bgVar12 = this.m;
        bg bgVar13 = this.l;
        be beVarE = bcVar3.e(bgVar9);
        be beVarE2 = bcVar3.e(bgVar11);
        be beVarE3 = bcVar3.e(bgVar10);
        be beVarE4 = bcVar3.e(bgVar13);
        be beVarE5 = bcVar3.e(bgVar12);
        bh bhVar9 = this.r;
        if (bhVar9 != null) {
            bg bgVar14 = bgVar9.b;
            if ((bgVar14 == null || bgVar14.b != bgVar9) && ((bgVar7 = bgVar11.b) == null || bgVar7.b != bgVar11)) {
                z10 = false;
            } else {
                ((bi) bhVar9).A(this, 0);
                z10 = true;
            }
            bg bgVar15 = bgVar10.b;
            if ((bgVar15 == null || bgVar15.b != bgVar10) && ((bgVar8 = bgVar13.b) == null || bgVar8.b != bgVar13)) {
                z11 = false;
            } else {
                ((bi) this.r).A(this, 1);
                z11 = true;
            }
            bh bhVar10 = this.r;
            beVar = beVarE5;
            if (bhVar10.ad != 2 || z10) {
                z12 = z10;
            } else {
                bg bgVar16 = bgVar9.b;
                if (bgVar16 == null || (bhVar8 = bgVar16.a) != bhVar10) {
                    be beVarE6 = bcVar3.e(bhVar10.i);
                    az azVarA = bcVar3.a();
                    z12 = z10;
                    azVarA.i(beVarE, beVarE6, bcVar3.f(), 0);
                    bcVar3.g(azVarA);
                } else {
                    if (bhVar8 == bhVar10) {
                        bgVar9.i = 2;
                    }
                    z12 = z10;
                }
                bg bgVar17 = bgVar11.b;
                if (bgVar17 == null || (bhVar7 = bgVar17.a) != (bhVar6 = this.r)) {
                    be beVarE7 = bcVar3.e(this.r.k);
                    az azVarA2 = bcVar3.a();
                    azVarA2.i(beVarE7, beVarE2, bcVar3.f(), 0);
                    bcVar3.g(azVarA2);
                } else if (bhVar7 == bhVar6) {
                    bgVar11.i = 2;
                }
            }
            bh bhVar11 = this.r;
            if (bhVar11.ae != 2 || z11) {
                z2 = z11;
                z = z12;
            } else {
                bg bgVar18 = bgVar10.b;
                if (bgVar18 == null || (bhVar5 = bgVar18.a) != bhVar11) {
                    be beVarE8 = bcVar3.e(bhVar11.j);
                    az azVarA3 = bcVar3.a();
                    azVarA3.i(beVarE3, beVarE8, bcVar3.f(), 0);
                    bcVar3.g(azVarA3);
                } else if (bhVar5 == bhVar11) {
                    bgVar10.i = 2;
                }
                bg bgVar19 = bgVar13.b;
                if (bgVar19 == null || (bhVar4 = bgVar19.a) != (bhVar3 = this.r)) {
                    be beVarE9 = bcVar3.e(this.r.l);
                    az azVarA4 = bcVar3.a();
                    azVarA4.i(beVarE9, beVarE4, bcVar3.f(), 0);
                    bcVar3.g(azVarA4);
                    z2 = z11;
                    z = z12;
                } else {
                    if (bhVar4 == bhVar3) {
                        bgVar13.i = 2;
                    }
                    z2 = z11;
                    z = z12;
                }
            }
        } else {
            beVar = beVarE5;
            z = false;
            z2 = false;
        }
        int i11 = this.s;
        int i12 = this.D;
        int i13 = i11 < i12 ? i12 : i11;
        int i14 = this.t;
        boolean z13 = z;
        int i15 = this.E;
        int i16 = i14 >= i15 ? i14 : i15;
        int i17 = this.ad;
        boolean z14 = i17 != 3;
        int i18 = this.ae;
        boolean z15 = i18 != 3;
        if (!z14 && bgVar9 != null && bgVar11 != null && (bgVar9.b == null || bgVar11.b == null)) {
            z14 = true;
        }
        if (z15 || bgVar10 == null || bgVar13 == null) {
            i = i13;
        } else {
            bg bgVar20 = bgVar10.b;
            i = i13;
            if ((bgVar20 == null || bgVar13.b == null) && (this.C == 0 || (bgVar12 != null && (bgVar20 == null || bgVar12.b == null)))) {
                z15 = true;
            }
        }
        int i19 = this.v;
        float f2 = this.u;
        if (f2 > 0.0f) {
            bgVar = bgVar12;
            if (this.K != 8) {
                if (i17 == 3) {
                    if (i18 == 3) {
                        if (z14 && !z15) {
                            f = f2;
                            i3 = i16;
                            i4 = i;
                            z3 = true;
                            i2 = 0;
                        } else if (z14 || !z15) {
                            i2 = i19;
                            f = f2;
                            i3 = i16;
                            i4 = i;
                            z3 = true;
                        } else {
                            if (i19 == -1) {
                                f2 = 1.0f / f2;
                            }
                            f = f2;
                            i3 = i16;
                            i4 = i;
                            z3 = true;
                            i2 = 1;
                        }
                        z4 = true;
                    } else {
                        i4 = (int) (i14 * f2);
                        f = f2;
                        i3 = i16;
                        z3 = true;
                        i17 = 3;
                        i2 = 0;
                        z4 = false;
                        z14 = true;
                    }
                } else if (i17 != 3) {
                    if (i18 == 3) {
                        if (i19 == -1) {
                            f2 = 1.0f / f2;
                        }
                        i3 = (int) (i11 * f2);
                        f = f2;
                        i4 = i;
                        z3 = true;
                        i2 = 1;
                        z4 = false;
                        z15 = true;
                    }
                }
            }
            boolean z16 = (z4 || !(i2 == 0 || i2 == -1)) ? false : z3;
            boolean z17 = (i17 == 2 || !(this instanceof bi)) ? false : z3;
            if (this.a != 2) {
                bhVar = this;
                i5 = i2;
                i6 = i3;
                bgVar2 = bgVar13;
                beVar2 = beVarE3;
                beVar3 = beVarE4;
                beVar4 = beVar;
                beVar5 = beVarE;
                bgVar3 = bgVar10;
                bgVar4 = bgVar;
                z5 = false;
                beVar6 = beVarE2;
            } else if (!z16 || bgVar9.b == null || bgVar11.b == null) {
                beVar4 = beVar;
                z5 = false;
                boolean z18 = z16;
                int i20 = this.w;
                i6 = i3;
                bgVar2 = bgVar13;
                i5 = i2;
                beVar2 = beVarE3;
                beVar3 = beVarE4;
                beVar5 = beVarE;
                bgVar3 = bgVar10;
                bgVar4 = bgVar;
                beVar6 = beVarE2;
                bcVar3 = bcVar;
                A(bcVar3, z17, z14, bgVar9, bgVar11, i20, i20 + i4, i4, i12, this.H, z18, z13, this.c, this.e, this.f);
                bhVar = this;
            } else {
                be beVarE10 = bcVar3.e(bgVar9);
                be beVarE11 = bcVar3.e(bgVar11);
                be beVarE12 = bcVar3.e(bgVar9.b);
                be beVarE13 = bcVar3.e(bgVar11.b);
                bcVar3.i(beVarE10, beVarE12, bgVar9.a(), 3);
                bcVar3.j(beVarE11, beVarE13, -bgVar11.a(), 3);
                if (z13) {
                    beVar4 = beVar;
                    z5 = false;
                } else {
                    beVar4 = beVar;
                    z5 = false;
                    bcVar3.m(beVarE10, beVarE12, bgVar9.a(), this.H, beVarE13, beVarE11, bgVar11.a());
                }
                bcVar3 = bcVar;
                bhVar = this;
                i5 = i2;
                i6 = i3;
                bgVar2 = bgVar13;
                beVar6 = beVarE2;
                beVar2 = beVarE3;
                beVar3 = beVarE4;
                beVar5 = beVarE;
                bgVar3 = bgVar10;
                bgVar4 = bgVar;
            }
            if (bhVar.b != 2) {
                return;
            }
            boolean z19 = (bhVar.ae == 2 && (bhVar instanceof bi)) ? true : z5;
            if (z4) {
                i7 = i5;
                z6 = true;
                if (i7 == 1 || i7 == -1) {
                    z7 = true;
                }
                i8 = bhVar.C;
                if (i8 <= 0) {
                    be beVar8 = beVar2;
                    bcVar3.n(beVar4, beVar8, i8, 5);
                    bg bgVar21 = bgVar4;
                    if (bgVar21.b != null) {
                        i10 = bhVar.C;
                        bgVar5 = bgVar21;
                    } else {
                        i10 = i6;
                        bgVar5 = bgVar2;
                    }
                    if (z7) {
                        bgVar6 = bgVar3;
                        if (bgVar6.b != null) {
                            bg bgVar22 = bgVar2;
                            if (bgVar22.b != null) {
                                be beVarE14 = bcVar3.e(bgVar6);
                                be beVarE15 = bcVar3.e(bgVar22);
                                be beVarE16 = bcVar3.e(bgVar6.b);
                                be beVarE17 = bcVar3.e(bgVar22.b);
                                bcVar3.i(beVarE14, beVarE16, bgVar6.a(), 3);
                                bcVar3.j(beVarE15, beVarE17, -bgVar22.a(), 3);
                                if (!z2) {
                                    bcVar.m(beVarE14, beVarE16, bgVar6.a(), bhVar.I, beVarE17, beVarE15, bgVar22.a());
                                }
                                bcVar2 = bcVar;
                                bhVar2 = bhVar;
                                i9 = i7;
                                beVar7 = beVar8;
                            }
                        }
                        z9 = z6;
                    } else {
                        bgVar6 = bgVar3;
                        z9 = z5;
                    }
                    int i21 = bhVar.x;
                    int i22 = i10;
                    bg bgVar23 = bgVar6;
                    bh bhVar12 = bhVar;
                    bcVar2 = bcVar;
                    i9 = i7;
                    bhVar12.A(bcVar2, z19, z15, bgVar23, bgVar5, i21, i21 + i10, i22, bhVar.E, bhVar.I, z9, z2, bhVar.d, bhVar.g, bhVar.h);
                    bcVar2.n(beVar3, beVar8, i6, 5);
                    bhVar2 = bhVar12;
                    beVar7 = beVar8;
                } else {
                    i9 = i7;
                    boolean z20 = z2;
                    boolean z21 = z15;
                    bg bgVar24 = bgVar3;
                    bg bgVar25 = bgVar2;
                    be beVar9 = beVar2;
                    be beVar10 = beVar3;
                    if (!z7) {
                        c = 3;
                        z8 = z5;
                    } else if (bgVar24.b == null || bgVar25.b == null) {
                        c = 3;
                        z8 = true;
                    } else {
                        be beVarE18 = bcVar3.e(bgVar24);
                        be beVarE19 = bcVar3.e(bgVar25);
                        be beVarE20 = bcVar3.e(bgVar24.b);
                        be beVarE21 = bcVar3.e(bgVar25.b);
                        bcVar3.i(beVarE18, beVarE20, bgVar24.a(), 3);
                        bcVar3.j(beVarE19, beVarE21, -bgVar25.a(), 3);
                        if (!z20) {
                            bcVar.m(beVarE18, beVarE20, bgVar24.a(), bhVar.I, beVarE21, beVarE19, bgVar25.a());
                        }
                        bcVar2 = bcVar;
                        bhVar2 = bhVar;
                        beVar7 = beVar9;
                        beVar3 = beVar10;
                    }
                    int i23 = bhVar.x;
                    beVar7 = beVar9;
                    beVar3 = beVar10;
                    bcVar2 = bcVar;
                    bhVar2 = bhVar;
                    bhVar2.A(bcVar2, z19, z21, bgVar24, bgVar25, i23, i23 + i6, i6, bhVar.E, bhVar.I, z8, z20, bhVar.d, bhVar.g, bhVar.h);
                }
                if (z4) {
                    return;
                }
                az azVarA5 = bcVar2.a();
                int i24 = i9;
                if (i24 == 0) {
                    azVarA5.e(beVar6, beVar5, beVar3, beVar7, f);
                    bcVar2.g(azVarA5);
                    return;
                }
                be beVar11 = beVar5;
                be beVar12 = beVar6;
                be beVar13 = beVar3;
                if (i24 == 1) {
                    azVarA5.e(beVar13, beVar7, beVar12, beVar11, f);
                    bcVar2.g(azVarA5);
                    return;
                }
                be beVar14 = beVar7;
                int i25 = bhVar2.e;
                if (i25 > 0) {
                    bcVar2.i(beVar12, beVar11, i25, 3);
                }
                int i26 = bhVar2.g;
                if (i26 > 0) {
                    bcVar2.i(beVar13, beVar14, i26, 3);
                }
                azVarA5.e(beVar12, beVar11, beVar13, beVar14, f);
                be beVarD = bcVar2.d();
                be beVarD2 = bcVar2.d();
                beVarD.c = 4;
                beVarD2.c = 4;
                azVarA5.c(beVarD, beVarD2);
                bcVar2.g(azVarA5);
                return;
            }
            i7 = i5;
            z6 = true;
            z7 = z5;
            i8 = bhVar.C;
            if (i8 <= 0) {
            }
            if (z4) {
            }
        } else {
            bgVar = bgVar12;
        }
        i2 = i19;
        f = f2;
        i3 = i16;
        i4 = i;
        z3 = true;
        z4 = false;
        if (z4) {
        }
        if (i17 == 2) {
        }
        if (this.a != 2) {
        }
        if (bhVar.b != 2) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void z() {
        int i;
        int i2;
        int iP = bc.p(this.i);
        int iP2 = bc.p(this.j);
        int iP3 = bc.p(this.k) - iP;
        int iP4 = bc.p(this.l) - iP2;
        this.w = iP;
        this.x = iP2;
        if (this.K == 8) {
            this.s = 0;
            this.t = 0;
            return;
        }
        if (this.ad == 1 && iP3 < (i2 = this.s)) {
            iP3 = i2;
        }
        if (this.ae == 1 && iP4 < (i = this.t)) {
            iP4 = i;
        }
        this.s = iP3;
        this.t = iP4;
        int i3 = this.E;
        if (iP4 < i3) {
            this.t = i3;
        }
        int i4 = this.D;
        if (iP3 < i4) {
            this.s = i4;
        }
    }
}
