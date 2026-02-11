package defpackage;

import java.util.Arrays;
import java.util.Collections;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nyb implements nyf {
    private static final byte[] c = {73, 68, 51};
    private final boolean d;
    private final String g;
    private final int h;
    private final String i;
    private String j;
    private nox k;
    private nox l;
    private int m;
    private int n;
    private int o;
    private boolean p;
    private boolean q;
    private int t;
    private boolean u;
    private int v;
    private nox w;
    private long x;
    private final mfq e = new mfq(new byte[7]);
    private final mfr f = new mfr(Arrays.copyOf(c, 10));
    private int r = -1;
    private int s = -1;
    public long a = -9223372036854775807L;
    public long b = -9223372036854775807L;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nyb(boolean z, String str, int i, String str2) {
        this.d = z;
        this.g = str;
        this.h = i;
        this.i = str2;
        h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean f(int i) {
        return (i & 65526) == 65520;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g() {
        this.q = false;
        h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h() {
        this.m = 0;
        this.n = 0;
        this.o = 256;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void i() {
        this.m = 3;
        this.n = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void j(nox noxVar, long j, int i, int i2) {
        this.m = 4;
        this.n = i;
        this.w = noxVar;
        this.x = j;
        this.v = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean k(mfr mfrVar, byte[] bArr, int i) {
        int iMin = Math.min(mfrVar.a(), i - this.n);
        mfrVar.F(bArr, this.n, iMin);
        int i2 = this.n + iMin;
        this.n = i2;
        return i2 == i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean l(byte b) {
        return f((b & 255) | 65280);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean m(mfr mfrVar, byte[] bArr, int i) {
        if (mfrVar.a() < i) {
            return false;
        }
        mfrVar.F(bArr, 0, i);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x022f, code lost:
    
        r17.m = 1;
        r17.n = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0235, code lost:
    
        i();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0238, code lost:
    
        r18.K(r13);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x021b, code lost:
    
        r17.t = (r14 & 8) >> 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0224, code lost:
    
        if (1 == ((r14 & 1) ^ 1)) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0226, code lost:
    
        r1 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0228, code lost:
    
        r1 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0229, code lost:
    
        r17.p = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x022d, code lost:
    
        if (r17.q != false) goto L101;
     */
    /* JADX WARN: Removed duplicated region for block: B:143:0x021b A[EDGE_INSN: B:143:0x021b->B:94:0x021b BREAK  A[LOOP:1: B:48:0x0178->B:169:0x0178], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01d7  */
    @Override // defpackage.nyf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(mfr mfrVar) {
        char c2;
        int i;
        int i2;
        boolean z;
        int i3;
        int i4;
        int i5;
        mee.f(this.k);
        String str = mgb.a;
        while (mfrVar.a() > 0) {
            int i6 = this.m;
            char c3 = 7;
            int i7 = 4;
            int i8 = 3;
            int i9 = 2;
            if (i6 == 0) {
                byte[] bArr = mfrVar.a;
                int i10 = mfrVar.b;
                int i11 = mfrVar.c;
                while (true) {
                    if (i10 >= i11) {
                        mfrVar.K(i10);
                        break;
                    }
                    int i12 = i10 + 1;
                    byte b = bArr[i10];
                    int i13 = b & 255;
                    int i14 = i8;
                    if (this.o != 512 || !l((byte) i13)) {
                        c2 = c3;
                    } else {
                        if (this.q) {
                            break;
                        }
                        int i15 = i10 - 1;
                        mfrVar.K(i10);
                        mfq mfqVar = this.e;
                        if (m(mfrVar, mfqVar.a, 1)) {
                            mfqVar.l(i7);
                            int iD = mfqVar.d(1);
                            int i16 = this.r;
                            if (i16 == -1 || iD == i16) {
                                if (this.s == -1) {
                                    if (!m(mfrVar, mfqVar.a, i7)) {
                                        mfqVar.l(14);
                                        int iD2 = mfqVar.d(13);
                                        c2 = 7;
                                        if (iD2 >= 7) {
                                            byte[] bArr2 = mfrVar.a;
                                            int i17 = mfrVar.c;
                                            int i18 = i15 + iD2;
                                            if (i18 < i17) {
                                                byte b2 = bArr2[i18];
                                                if (b2 != -1) {
                                                    if (b2 == 73 && ((i4 = i18 + 1) == i17 || (bArr2[i4] == 68 && ((i5 = i18 + 2) == i17 || bArr2[i5] == 51)))) {
                                                        break;
                                                    }
                                                } else {
                                                    int i19 = i18 + 1;
                                                    if (i19 == i17) {
                                                        break;
                                                    }
                                                    byte b3 = bArr2[i19];
                                                    if (l(b3) && ((b3 & 8) >> 3) == iD) {
                                                        break;
                                                    }
                                                }
                                            } else {
                                                break;
                                            }
                                        }
                                    } else {
                                        break;
                                    }
                                } else {
                                    if (!m(mfrVar, mfqVar.a, 1)) {
                                        break;
                                    }
                                    mfqVar.l(i9);
                                    if (mfqVar.d(i7) == this.s) {
                                        mfrVar.K(i10 + 1);
                                        if (!m(mfrVar, mfqVar.a, i7)) {
                                        }
                                    }
                                    c2 = 7;
                                }
                            }
                        } else {
                            c2 = 7;
                        }
                    }
                    int i20 = this.o;
                    int i21 = i20 | i13;
                    if (i21 == 329) {
                        i = i14;
                        i2 = 2;
                        z = false;
                        i3 = 768;
                    } else if (i21 == 511) {
                        i = i14;
                        i2 = 2;
                        z = false;
                        i3 = 512;
                    } else if (i21 == 836) {
                        i = i14;
                        i2 = 2;
                        z = false;
                        i3 = 1024;
                    } else {
                        if (i21 == 1075) {
                            this.m = 2;
                            this.n = i14;
                            this.v = 0;
                            this.f.K(0);
                            mfrVar.K(i12);
                            break;
                        }
                        if (i20 != 256) {
                            this.o = 256;
                            c3 = c2;
                            i8 = i14;
                            i7 = 4;
                            i9 = 2;
                        } else {
                            i = i14;
                            i2 = 2;
                            z = false;
                            i8 = i;
                            c3 = c2;
                            i10 = i12;
                            i7 = 4;
                            i9 = i2;
                        }
                    }
                    this.o = i3;
                    i8 = i;
                    c3 = c2;
                    i10 = i12;
                    i7 = 4;
                    i9 = i2;
                }
            } else if (i6 != 1) {
                if (i6 == 2) {
                    mfr mfrVar2 = this.f;
                    if (k(mfrVar, mfrVar2.a, 10)) {
                        this.l.m(mfrVar2, 10);
                        mfrVar2.K(6);
                        j(this.l, 0L, 10, mfrVar2.i() + 10);
                    }
                } else if (i6 != 3) {
                    int iMin = Math.min(mfrVar.a(), this.v - this.n);
                    this.w.m(mfrVar, iMin);
                    int i22 = this.n + iMin;
                    this.n = i22;
                    if (i22 == this.v) {
                        mee.c(this.b != -9223372036854775807L);
                        this.w.o(this.b, 1, this.v, 0, null);
                        this.b += this.x;
                        h();
                    }
                } else {
                    int i23 = true != this.p ? 5 : 7;
                    mfq mfqVar2 = this.e;
                    if (k(mfrVar, mfqVar2.a, i23)) {
                        mfqVar2.l(0);
                        if (this.u) {
                            mfqVar2.n(10);
                        } else {
                            int iD3 = mfqVar2.d(2) + 1;
                            if (iD3 != 2) {
                                mff.f("AdtsReader", a.e(iD3, "Detected audio object type: ", ", but assuming AAC LC."));
                            }
                            mfqVar2.n(5);
                            int iD4 = mfqVar2.d(3);
                            int i24 = this.s;
                            int i25 = nms.a;
                            byte[] bArr3 = {(byte) (((i24 >> 1) & 7) | 16), (byte) (((iD4 << 3) & 120) | ((i24 << 7) & 128))};
                            nmr nmrVarA = nms.a(bArr3);
                            mat matVar = new mat();
                            matVar.a = this.j;
                            matVar.a(this.i);
                            matVar.c("audio/mp4a-latm");
                            matVar.j = nmrVarA.c;
                            matVar.E = nmrVarA.b;
                            matVar.F = nmrVarA.a;
                            matVar.p = Collections.singletonList(bArr3);
                            matVar.d = this.g;
                            matVar.f = this.h;
                            mau mauVar = new mau(matVar);
                            this.a = 1024000000 / mauVar.H;
                            this.k.i(mauVar);
                            this.u = true;
                        }
                        mfqVar2.n(4);
                        int iD5 = mfqVar2.d(13);
                        int i26 = iD5 - 7;
                        if (this.p) {
                            i26 = iD5 - 9;
                        }
                        j(this.k, this.a, 0, i26);
                    }
                }
            } else if (mfrVar.a() != 0) {
                mfq mfqVar3 = this.e;
                mfqVar3.a[0] = mfrVar.a[mfrVar.b];
                mfqVar3.l(2);
                int iD6 = mfqVar3.d(4);
                int i27 = this.s;
                if (i27 == -1 || iD6 == i27) {
                    if (!this.q) {
                        this.q = true;
                        this.r = this.t;
                        this.s = iD6;
                    }
                    i();
                } else {
                    g();
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nyf
    public final void b(nnu nnuVar, nzq nzqVar) {
        nzqVar.c();
        this.j = nzqVar.b();
        nox noxVarP = nnuVar.p(nzqVar.a(), 1);
        this.k = noxVarP;
        this.w = noxVarP;
        if (!this.d) {
            this.l = new nno();
            return;
        }
        nzqVar.c();
        nox noxVarP2 = nnuVar.p(nzqVar.a(), 5);
        this.l = noxVarP2;
        mat matVar = new mat();
        matVar.a = nzqVar.b();
        matVar.a(this.i);
        matVar.c("application/id3");
        noxVarP2.i(new mau(matVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nyf
    public final void d(long j, int i) {
        this.b = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nyf
    public final void e() {
        this.b = -9223372036854775807L;
        g();
    }

    @Override // defpackage.nyf
    public final void c(boolean z) {
    }
}
