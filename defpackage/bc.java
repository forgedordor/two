package defpackage;

import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bc {
    private static int h = 1000;
    public az[] c;
    public final ba g;
    int a = 0;
    public final bb b = new bb();
    private int i = 32;
    private int j = 32;
    public boolean[] d = new boolean[32];
    public int e = 1;
    public int f = 0;
    private int k = 32;
    private be[] l = new be[h];
    private int m = 0;
    private az[] n = new az[32];

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bc() {
        this.c = null;
        this.c = new az[32];
        r();
        this.g = new ba();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static az b(bc bcVar, be beVar, be beVar2, int i, float f, be beVar3, be beVar4, int i2, boolean z) {
        az azVarA = bcVar.a();
        azVarA.d(beVar, beVar2, i, f, beVar3, beVar4, i2);
        if (z) {
            be beVarD = bcVar.d();
            be beVarD2 = bcVar.d();
            beVarD.c = 4;
            beVarD2.c = 4;
            azVarA.c(beVarD, beVarD2);
        }
        return azVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static az c(bc bcVar, be beVar, be beVar2, int i, boolean z) {
        az azVarA = bcVar.a();
        azVarA.h(beVar, beVar2, i);
        if (z) {
            bcVar.k(azVarA, 1);
        }
        return azVarA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int p(Object obj) {
        be beVar = ((bg) obj).f;
        if (beVar != null) {
            return (int) (beVar.d + 0.5f);
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void q() {
        int i = this.i;
        int i2 = i + i;
        this.i = i2;
        this.c = (az[]) Arrays.copyOf(this.c, i2);
        ba baVar = this.g;
        baVar.a = (be[]) Arrays.copyOf(baVar.a, this.i);
        int i3 = this.i;
        this.d = new boolean[i3];
        this.j = i3;
        this.k = i3;
        this.b.a.clear();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void r() {
        int i = 0;
        while (true) {
            az[] azVarArr = this.c;
            if (i >= azVarArr.length) {
                return;
            }
            az azVar = azVarArr[i];
            if (azVar != null) {
                this.g.b.b(azVar);
            }
            this.c[i] = null;
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final be s(int i) {
        be beVar = (be) this.g.c.a();
        if (beVar == null) {
            beVar = new be(i);
        } else {
            beVar.b();
            beVar.h = i;
        }
        int i2 = this.m;
        int i3 = h;
        if (i2 >= i3) {
            int i4 = i3 + i3;
            h = i4;
            this.l = (be[]) Arrays.copyOf(this.l, i4);
        }
        be[] beVarArr = this.l;
        int i5 = this.m;
        this.m = i5 + 1;
        beVarArr[i5] = beVar;
        return beVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final az a() {
        ba baVar = this.g;
        az azVar = (az) baVar.b.a();
        if (azVar == null) {
            return new az(baVar);
        }
        azVar.a = null;
        ay ayVar = azVar.d;
        ayVar.f = -1;
        ayVar.g = -1;
        ayVar.h = false;
        ayVar.a = 0;
        azVar.b = 0.0f;
        azVar.e = false;
        return azVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final be d() {
        if (this.e + 1 >= this.j) {
            q();
        }
        be beVarS = s(4);
        int i = this.a + 1;
        this.a = i;
        this.e++;
        beVarS.a = i;
        this.g.a[i] = beVarS;
        return beVarS;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final be e(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.e + 1 >= this.j) {
            q();
        }
        bg bgVar = (bg) obj;
        be beVar = bgVar.f;
        if (beVar == null) {
            bgVar.e();
            beVar = bgVar.f;
        }
        int i = beVar.a;
        if (i != -1) {
            if (i <= this.a && this.g.a[i] != null) {
                return beVar;
            }
            if (i != -1) {
                beVar.b();
            }
        }
        int i2 = this.a + 1;
        this.a = i2;
        this.e++;
        beVar.a = i2;
        beVar.h = 1;
        this.g.a[i2] = beVar;
        return beVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final be f() {
        if (this.e + 1 >= this.j) {
            q();
        }
        be beVarS = s(3);
        int i = this.a + 1;
        this.a = i;
        this.e++;
        beVarS.a = i;
        this.g.a[i] = beVarS;
        return beVarS;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:112:0x00fa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g(az azVar) {
        az[] azVarArr;
        if (this.f + 1 >= this.k || this.e + 1 >= this.j) {
            q();
        }
        if (!azVar.e) {
            if (this.f > 0) {
                ay ayVar = azVar.d;
                az[] azVarArr2 = this.c;
                int i = ayVar.f;
                loop0: while (true) {
                    for (int i2 = 0; i != -1 && i2 < ayVar.a; i2++) {
                        ba baVar = ayVar.b;
                        be beVar = baVar.a[ayVar.c[i]];
                        if (beVar.b != -1) {
                            float f = ayVar.e[i];
                            ayVar.c(beVar);
                            az azVar2 = azVarArr2[beVar.b];
                            if (!azVar2.e) {
                                ay ayVar2 = azVar2.d;
                                int i3 = ayVar2.f;
                                for (int i4 = 0; i3 != -1 && i4 < ayVar2.a; i4++) {
                                    ayVar.e(baVar.a[ayVar2.c[i3]], ayVar2.e[i3] * f);
                                    i3 = ayVar2.d[i3];
                                }
                            }
                            azVar.b += azVar2.b * f;
                            azVar2.a.a(azVar);
                            i = ayVar.f;
                        } else {
                            i = ayVar.d[i];
                        }
                    }
                    break loop0;
                }
                if (ayVar.a == 0) {
                    azVar.e = true;
                }
            }
            float f2 = azVar.b;
            if (f2 < 0.0f) {
                azVar.b = -f2;
                ay ayVar3 = azVar.d;
                int i5 = ayVar3.f;
                for (int i6 = 0; i5 != -1 && i6 < ayVar3.a; i6++) {
                    float[] fArr = ayVar3.e;
                    fArr[i5] = -fArr[i5];
                    i5 = ayVar3.d[i5];
                }
            }
            ay ayVar4 = azVar.d;
            int i7 = ayVar4.f;
            be beVar2 = null;
            be beVar3 = null;
            for (int i8 = 0; i7 != -1 && i8 < ayVar4.a; i8++) {
                float[] fArr2 = ayVar4.e;
                float f3 = fArr2[i7];
                if (f3 < 0.0f) {
                    if (f3 > -0.001f) {
                        fArr2[i7] = 0.0f;
                        f3 = 0.0f;
                    }
                    if (f3 == 0.0f) {
                        be beVar4 = ayVar4.b.a[ayVar4.c[i7]];
                        if (beVar4.h == 1) {
                            if (f3 < 0.0f) {
                                beVar2 = beVar4;
                                break;
                            } else if (beVar3 == null) {
                                beVar3 = beVar4;
                            }
                        } else if (f3 < 0.0f && (beVar2 == null || beVar4.c < beVar2.c)) {
                            beVar2 = beVar4;
                        }
                    }
                    i7 = ayVar4.d[i7];
                } else {
                    if (f3 < 0.001f) {
                        fArr2[i7] = 0.0f;
                        f3 = 0.0f;
                    }
                    if (f3 == 0.0f) {
                    }
                    i7 = ayVar4.d[i7];
                }
            }
            if (beVar3 != null) {
                beVar2 = beVar3;
            }
            if (beVar2 != null) {
                azVar.a(beVar2);
            }
            if (ayVar4.a == 0) {
                azVar.e = true;
            }
            be beVar5 = azVar.a;
            if (beVar5 == null) {
                return;
            }
            if (beVar5.h != 1 && azVar.b < 0.0f) {
                return;
            }
        }
        az azVar3 = this.c[this.f];
        if (azVar3 != null) {
            this.g.b.b(azVar3);
        }
        if (!azVar.e) {
            azVar.b();
        }
        az[] azVarArr3 = this.c;
        int i9 = this.f;
        azVarArr3[i9] = azVar;
        be beVar6 = azVar.a;
        beVar6.b = i9;
        this.f = i9 + 1;
        int i10 = beVar6.g;
        if (i10 > 0) {
            while (true) {
                azVarArr = this.n;
                int length = azVarArr.length;
                if (length >= i10) {
                    break;
                } else {
                    this.n = new az[length + length];
                }
            }
            for (int i11 = 0; i11 < i10; i11++) {
                azVarArr[i11] = azVar.a.f[i11];
            }
            for (int i12 = 0; i12 < i10; i12++) {
                az azVar4 = azVarArr[i12];
                if (azVar4 != azVar) {
                    azVar4.d.g(azVar4, azVar);
                    azVar4.b();
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(be beVar, int i) {
        int i2 = beVar.b;
        if (i2 != -1) {
            az azVar = this.c[i2];
            if (azVar.e) {
                azVar.b = i;
                return;
            }
            az azVarA = a();
            azVarA.g(beVar, i);
            g(azVarA);
            return;
        }
        float f = i;
        az azVarA2 = a();
        azVarA2.a = beVar;
        beVar.d = f;
        azVarA2.b = f;
        azVarA2.e = true;
        g(azVarA2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(be beVar, be beVar2, int i, int i2) {
        az azVarA = a();
        be beVarF = f();
        beVarF.c = i2;
        azVarA.i(beVar, beVar2, beVarF, i);
        g(azVarA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(be beVar, be beVar2, int i, int i2) {
        az azVarA = a();
        be beVarF = f();
        beVarF.c = i2;
        azVarA.j(beVar, beVar2, beVarF, i);
        g(azVarA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(az azVar, int i) {
        azVar.d.f(d(), i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l() {
        ba baVar;
        int i = 0;
        while (true) {
            baVar = this.g;
            be[] beVarArr = baVar.a;
            if (i >= beVarArr.length) {
                break;
            }
            be beVar = beVarArr[i];
            if (beVar != null) {
                beVar.b();
            }
            i++;
        }
        bd bdVar = baVar.c;
        be[] beVarArr2 = this.l;
        int i2 = this.m;
        int length = beVarArr2.length;
        if (i2 > length) {
            i2 = length;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            be beVar2 = beVarArr2[i3];
            int i4 = bdVar.b;
            if (i4 < 256) {
                bdVar.a[i4] = beVar2;
                bdVar.b = i4 + 1;
            }
        }
        this.m = 0;
        Arrays.fill(baVar.a, (Object) null);
        this.a = 0;
        this.b.a.clear();
        this.e = 1;
        for (int i5 = 0; i5 < this.f; i5++) {
            this.c[i5].c = false;
        }
        r();
        this.f = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(be beVar, be beVar2, int i, float f, be beVar3, be beVar4, int i2) {
        az azVarA = a();
        azVarA.d(beVar, beVar2, i, f, beVar3, beVar4, i2);
        be beVarD = d();
        be beVarD2 = d();
        beVarD.c = 4;
        beVarD2.c = 4;
        azVarA.c(beVarD, beVarD2);
        g(azVarA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n(be beVar, be beVar2, int i, int i2) {
        az azVarA = a();
        azVarA.h(beVar, beVar2, i);
        be beVarD = d();
        be beVarD2 = d();
        beVarD.c = i2;
        beVarD2.c = i2;
        azVarA.c(beVarD, beVarD2);
        g(azVarA);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void o(bb bbVar) {
        int i = 0;
        while (true) {
            if (i >= this.f) {
                break;
            }
            az azVar = this.c[i];
            if (azVar.a.h != 1 && azVar.b < 0.0f) {
                while (true) {
                    float f = Float.MAX_VALUE;
                    int i2 = -1;
                    int i3 = -1;
                    int i4 = 0;
                    for (int i5 = 0; i5 < this.f; i5++) {
                        az azVar2 = this.c[i5];
                        if (azVar2.a.h != 1 && azVar2.b < 0.0f) {
                            for (int i6 = 1; i6 < this.e; i6++) {
                                be beVar = this.g.a[i6];
                                float fA = azVar2.d.a(beVar);
                                if (fA > 0.0f) {
                                    for (int i7 = 0; i7 < 6; i7++) {
                                        float f2 = beVar.e[i7] / fA;
                                        if ((f2 < f && i7 == i4) || i7 > i4) {
                                            f = f2;
                                            i2 = i5;
                                            i3 = i6;
                                            i4 = i7;
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (i2 == -1) {
                        break;
                    }
                    az azVar3 = this.c[i2];
                    azVar3.a.b = -1;
                    azVar3.a(this.g.a[i3]);
                    azVar3.a.b = i2;
                    for (int i8 = 0; i8 < this.f; i8++) {
                        this.c[i8].k(azVar3);
                    }
                    bbVar.a(this);
                }
            } else {
                i++;
            }
        }
        for (int i9 = 0; i9 < this.f; i9++) {
            az azVar4 = this.c[i9];
            if (azVar4.a.h != 1 && azVar4.b < 0.0f) {
                return;
            }
        }
    }
}
