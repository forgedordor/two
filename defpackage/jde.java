package defpackage;

import androidx.compose.ui.platform.AndroidComposeView;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class jde extends iyl implements jdw, jdz {
    private static final fdap f = jda.a;
    private jdb g;
    private jft h;
    public fdap i;
    public boolean j;
    public boolean k;
    public boolean l;
    public final iyk m;
    public jfx n;
    public cuz o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jde() {
        fdap fdapVar = iyn.a;
        this.m = new iwz(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected static final void W(jer jerVar) {
        jaj jajVar;
        jer jerVar2 = jerVar.w;
        if (!fdbq.f(jerVar2 != null ? jerVar2.t : null, jerVar.t)) {
            ((jdv) jerVar.af()).w.e();
            return;
        }
        jak jakVarH = jerVar.af().h();
        if (jakVarH == null || (jajVar = ((jdv) jakVarH).w) == null) {
            return;
        }
        jajVar.e();
    }

    public abstract long I();

    public abstract ivy J();

    public abstract ixn K();

    @Override // defpackage.jdw
    public abstract jcr L();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final jdb M() {
        jdb jdbVar = this.g;
        if (jdbVar != null) {
            return jdbVar;
        }
        jdb jdbVar2 = new jdb(this);
        this.g = jdbVar2;
        return jdbVar2;
    }

    public abstract jde N();

    public abstract jde O();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:47:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P(jcr jcrVar, iyw iywVar) {
        char c;
        long j;
        long j2;
        long j3;
        long[] jArr;
        Object[] objArr;
        long[] jArr2;
        long j4;
        int i;
        char c2;
        long j5;
        int i2;
        Object[] objArr2;
        long j6;
        int i3;
        int i4;
        cuz cuzVar = this.o;
        char c3 = 7;
        long j7 = -9187201950435737472L;
        int i5 = 8;
        if (cuzVar != null) {
            Object[] objArr3 = cuzVar.c;
            long[] jArr3 = cuzVar.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                int i6 = 0;
                long j8 = 128;
                while (true) {
                    long j9 = jArr3[i6];
                    j2 = 255;
                    if ((((~j9) << c3) & j9 & j7) != j7) {
                        int i7 = 8 - ((~(i6 - length)) >>> 31);
                        int i8 = 0;
                        while (i8 < i7) {
                            if ((j9 & 255) < j8) {
                                c2 = c3;
                                cva cvaVar = (cva) objArr3[(i6 << 3) + i8];
                                j5 = j7;
                                Object[] objArr4 = cvaVar.b;
                                long[] jArr4 = cvaVar.a;
                                int length2 = jArr4.length - 2;
                                if (length2 >= 0) {
                                    objArr2 = objArr3;
                                    j6 = j8;
                                    int i9 = 0;
                                    int i10 = i5;
                                    while (true) {
                                        long j10 = jArr4[i9];
                                        jArr2 = jArr3;
                                        j4 = j9;
                                        if ((((~j10) << c2) & j10 & j5) != j5) {
                                            int i11 = 8 - ((~(i9 - length2)) >>> 31);
                                            int i12 = 0;
                                            while (i12 < i11) {
                                                if ((j10 & 255) < j6) {
                                                    int i13 = (i9 << 3) + i12;
                                                    jcr jcrVar2 = (jcr) ((jgj) objArr4[i13]).get();
                                                    i3 = i12;
                                                    if (jcrVar2 != null) {
                                                        boolean zD = jcrVar2.d();
                                                        i4 = i8;
                                                        if (!zD) {
                                                        }
                                                    } else {
                                                        i4 = i8;
                                                    }
                                                    cvaVar.f(i13);
                                                } else {
                                                    i3 = i12;
                                                    i4 = i8;
                                                }
                                                j10 >>= i10;
                                                i12 = i3 + 1;
                                                i8 = i4;
                                            }
                                            i = i8;
                                            i2 = i10;
                                            if (i11 == i2) {
                                                break;
                                            }
                                        } else {
                                            i = i8;
                                            i2 = i10;
                                        }
                                        if (i9 != length2) {
                                            i9++;
                                            i10 = i2;
                                            jArr3 = jArr2;
                                            j9 = j4;
                                            i8 = i;
                                        }
                                    }
                                    i5 = i2;
                                    j9 = j4 >> i2;
                                    c3 = c2;
                                    j7 = j5;
                                    j8 = j6;
                                    objArr3 = objArr2;
                                    i8 = i + 1;
                                    jArr3 = jArr2;
                                } else {
                                    jArr2 = jArr3;
                                    j4 = j9;
                                    i = i8;
                                }
                            } else {
                                jArr2 = jArr3;
                                j4 = j9;
                                i = i8;
                                c2 = c3;
                                j5 = j7;
                            }
                            i2 = i5;
                            objArr2 = objArr3;
                            j6 = j8;
                            i5 = i2;
                            j9 = j4 >> i2;
                            c3 = c2;
                            j7 = j5;
                            j8 = j6;
                            objArr3 = objArr2;
                            i8 = i + 1;
                            jArr3 = jArr2;
                        }
                        jArr = jArr3;
                        c = c3;
                        j = j7;
                        objArr = objArr3;
                        j3 = j8;
                        if (i7 != i5) {
                            break;
                        }
                    } else {
                        jArr = jArr3;
                        c = c3;
                        j = j7;
                        objArr = objArr3;
                        j3 = j8;
                    }
                    if (i6 == length) {
                        break;
                    }
                    i6++;
                    c3 = c;
                    j7 = j;
                    j8 = j3;
                    objArr3 = objArr;
                    jArr3 = jArr;
                    i5 = 8;
                }
            } else {
                c = 7;
                j = -9187201950435737472L;
                j2 = 255;
                j3 = 128;
            }
        }
        cuz cuzVar2 = this.o;
        if (cuzVar2 != null) {
            long[] jArr5 = cuzVar2.a;
            int length3 = jArr5.length - 2;
            if (length3 >= 0) {
                int i14 = 0;
                while (true) {
                    long j11 = jArr5[i14];
                    if ((((~j11) << c) & j11 & j) != j) {
                        int i15 = 8 - ((~(i14 - length3)) >>> 31);
                        for (int i16 = 0; i16 < i15; i16++) {
                            if ((j11 & j2) < j3) {
                                int i17 = (i14 << 3) + i16;
                                if (((cva) cuzVar2.c[i17]).k()) {
                                    cuzVar2.c(i17);
                                }
                            }
                            j11 >>= 8;
                        }
                        if (i15 != 8) {
                            break;
                        }
                    }
                    if (i14 == length3) {
                        break;
                    } else {
                        i14++;
                    }
                }
            }
        }
        cuz cuzVar3 = this.o;
        if (cuzVar3 == null) {
            cuzVar3 = new cuz((byte[]) null);
            this.o = cuzVar3;
        }
        Object objF = cuzVar3.f(iywVar);
        if (objF == null) {
            objF = new cva((byte[]) null);
            cuzVar3.e(iywVar, objF);
        }
        ((cva) objF).e(new jgj(jcrVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void Q(jft jftVar, long j, long j2) {
        long j3;
        char c;
        long j4;
        long j5;
        jcr jcrVar;
        long j6;
        jde jdeVarO;
        jfr jfrVar;
        cuz cuzVar = this.o;
        jfx jfxVar = this.n;
        if (jfxVar == null) {
            jfxVar = new jfx();
            this.n = jfxVar;
        }
        jfx jfxVar2 = jfxVar;
        jfh jfhVar = L().k;
        if (jfhVar != null && (jfrVar = ((AndroidComposeView) jfhVar).A) != null) {
            jfrVar.d(jftVar, f, new jdc(this, j, j2, jftVar));
        }
        boolean zEv = ev();
        jde jdeVarO2 = O();
        int i = jfxVar2.a;
        for (int i2 = 0; i2 < i; i2++) {
            byte b = jfxVar2.d[i2];
            if (b == 3) {
                cva cvaVar = jfxVar2.f;
                iyw iywVar = jfxVar2.b[i2];
                iywVar.getClass();
                cvaVar.e(iywVar);
            } else if (b != 0 && cuzVar != null) {
                iyw iywVar2 = jfxVar2.b[i2];
                iywVar2.getClass();
                cva cvaVar2 = (cva) cuzVar.b(iywVar2);
                if (cvaVar2 != null) {
                    jfxVar2.e.c(cvaVar2);
                }
            }
        }
        int i3 = jfxVar2.a;
        int i4 = 0;
        for (int i5 = 0; i5 < i3; i5++) {
            byte[] bArr = jfxVar2.d;
            if (bArr[i5] == 2) {
                i4++;
            } else if (i4 > 0) {
                iyw[] iywVarArr = jfxVar2.b;
                iywVarArr[i5 - i4] = iywVarArr[i5];
            }
            bArr[i5] = 2;
        }
        int i6 = jfxVar2.a;
        for (int i7 = i6 - i4; i7 < i6; i7++) {
            jfxVar2.b[i7] = null;
        }
        jfxVar2.a -= i4;
        long j7 = -9187201950435737472L;
        if (jdeVarO2 != null) {
            cva cvaVar3 = jfxVar2.f;
            Object[] objArr = cvaVar3.b;
            long[] jArr = cvaVar3.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                c = 7;
                j4 = 128;
                int i8 = 0;
                while (true) {
                    long j8 = jArr[i8];
                    j5 = 255;
                    if ((((~j8) << 7) & j8 & j7) != j7) {
                        int i9 = 8 - ((~(i8 - length)) >>> 31);
                        int i10 = 0;
                        while (i10 < i9) {
                            if ((j8 & 255) < 128) {
                                iyw iywVar3 = (iyw) objArr[(i8 << 3) + i10];
                                j6 = j7;
                                jde jdeVar = jdeVarO2;
                                while (true) {
                                    jfx jfxVar3 = jdeVar.n;
                                    if ((jfxVar3 != null && fcur.Q(jfxVar3.b, iywVar3)) || (jdeVarO = jdeVar.O()) == null) {
                                        break;
                                    } else {
                                        jdeVar = jdeVarO;
                                    }
                                }
                                cuz cuzVar2 = jdeVar.o;
                                cva cvaVar4 = cuzVar2 != null ? (cva) cuzVar2.b(iywVar3) : null;
                                if (cvaVar4 != null) {
                                    jdeVarO2.S(cvaVar4);
                                }
                            } else {
                                j6 = j7;
                            }
                            j8 >>= 8;
                            i10++;
                            j7 = j6;
                        }
                        j3 = j7;
                        if (i9 != 8) {
                            break;
                        }
                    } else {
                        j3 = j7;
                    }
                    if (i8 == length) {
                        break;
                    }
                    i8++;
                    j7 = j3;
                }
            } else {
                j3 = -9187201950435737472L;
                c = 7;
                j4 = 128;
                j5 = 255;
            }
        }
        jfxVar2.f.a();
        cva cvaVar5 = jfxVar2.e;
        Object[] objArr2 = cvaVar5.b;
        long[] jArr2 = cvaVar5.a;
        int length2 = jArr2.length - 2;
        if (length2 >= 0) {
            int i11 = 0;
            while (true) {
                long j9 = jArr2[i11];
                if ((((~j9) << c) & j9 & j3) != j3) {
                    int i12 = 8 - ((~(i11 - length2)) >>> 31);
                    for (int i13 = 0; i13 < i12; i13++) {
                        if ((j9 & j5) < j4 && (jcrVar = (jcr) ((jgj) objArr2[(i11 << 3) + i13]).get()) != null) {
                            if (zEv) {
                                jcrVar.ab(false);
                            } else {
                                jcrVar.ac(false);
                            }
                        }
                        j9 >>= 8;
                    }
                    if (i12 != 8) {
                        break;
                    }
                }
                if (i11 == length2) {
                    break;
                } else {
                    i11++;
                }
            }
        }
        cvaVar5.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void R(ixn ixnVar) {
        int i;
        cuz cuzVar = this.o;
        if (this.l) {
            return;
        }
        fdap fdapVarN = ixnVar.n();
        if (fdapVarN != null) {
            boolean z = this.i != fdapVarN;
            long jC = 9223372034707292159L;
            long jG = 0;
            if (!z && M().a) {
                ivy ivyVarJ = J();
                jC = kjc.c(ivz.c(ivyVarJ));
                jG = ivyVarJ.g();
                z = (kjb.f(jC, M().b) && kjg.e(jG, M().c)) ? false : true;
            }
            long j = jC;
            long j2 = jG;
            if (z) {
                jft jftVar = this.h;
                if (jftVar != null) {
                    jftVar.a = ixnVar;
                } else {
                    jftVar = new jft(ixnVar, this);
                    this.h = jftVar;
                }
                Q(jftVar, j, j2);
                this.i = ixnVar.n();
                return;
            }
            return;
        }
        if (cuzVar != null) {
            Object[] objArr = cuzVar.c;
            long[] jArr = cuzVar.a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i2 = 0;
                while (true) {
                    long j3 = jArr[i2];
                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i3 = i2 - length;
                        int i4 = 0;
                        while (true) {
                            i = 8 - ((~i3) >>> 31);
                            if (i4 >= i) {
                                break;
                            }
                            if ((255 & j3) < 128) {
                                S((cva) objArr[(i2 << 3) + i4]);
                            }
                            j3 >>= 8;
                            i4++;
                        }
                        if (i != 8) {
                            break;
                        } else if (i2 == length) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                }
            }
            cuzVar.d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void S(cva cvaVar) {
        int i;
        jcr jcrVar;
        Object[] objArr = cvaVar.b;
        long[] jArr = cvaVar.a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i2 = 0;
        while (true) {
            long j = jArr[i2];
            if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                int i3 = i2 - length;
                int i4 = 0;
                while (true) {
                    i = 8 - ((~i3) >>> 31);
                    if (i4 >= i) {
                        break;
                    }
                    if ((255 & j) < 128 && (jcrVar = (jcr) ((jgj) objArr[(i2 << 3) + i4]).get()) != null) {
                        if (ev()) {
                            jcrVar.ab(false);
                        } else {
                            jcrVar.ac(false);
                        }
                    }
                    j >>= 8;
                    i4++;
                }
                if (i != 8) {
                    return;
                }
            }
            if (i2 == length) {
                return;
            } else {
                i2++;
            }
        }
    }

    public abstract void T();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jdz
    public final void U(boolean z) {
        jde jdeVarO = O();
        jcr jcrVarL = jdeVarO != null ? jdeVarO.L() : null;
        if (fdbq.f(jcrVarL, L())) {
            this.j = z;
        } else {
            if ((jcrVarL == null || jcrVarL.aC() != 3) && (jcrVarL == null || jcrVarL.aC() != 4)) {
                return;
            }
            this.j = z;
        }
    }

    public abstract boolean V();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kiy
    public final /* synthetic */ float eg(long j) {
        return kix.a(this, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final /* synthetic */ float eh(float f2) {
        return kin.a(this, f2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixq
    public final int ei(itz itzVar) {
        int iS;
        if (!V() || (iS = s(itzVar)) == Integer.MIN_VALUE) {
            return Integer.MIN_VALUE;
        }
        boolean z = itzVar instanceof izp;
        long j = this.e;
        return iS + (z ? kjb.a(j) : kjb.b(j));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixp
    public final /* synthetic */ ixn ej(int i, int i2, Map map, fdap fdapVar) {
        return ixo.a(this, i, i2, map, fdapVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final /* synthetic */ float el(int i) {
        return kin.b(this, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final /* synthetic */ float em(long j) {
        return kin.c(this, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final /* synthetic */ float en(float f2) {
        return kin.d(this, f2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final /* synthetic */ int eo(long j) {
        return kin.e(this, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final /* synthetic */ int ep(float f2) {
        return kin.f(this, f2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final /* synthetic */ long eq(long j) {
        return kin.g(this, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final /* synthetic */ long er(long j) {
        return kin.h(this, j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kiy
    public final /* synthetic */ long es(float f2) {
        return kix.b(this, f2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kio
    public final /* synthetic */ long et(float f2) {
        return kin.i(this, f2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ixp
    public final ixn eu(int i, int i2, Map map, fdap fdapVar, fdap fdapVar2) {
        if ((i & (-16777216)) != 0 || ((-16777216) & i2) != 0) {
            itw.d(a.z(i2, i, "Size(", " x ", ") is out of range. Each dimension must be between 0 and 16777215."));
        }
        return new jdd(i, i2, map, fdapVar, fdapVar2, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ivu
    public boolean ev() {
        return false;
    }

    public abstract int s(itz itzVar);
}
