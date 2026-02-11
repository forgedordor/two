package defpackage;

import j$.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nyd implements nyf {
    private final mfr a;
    private final String c;
    private final int d;
    private String f;
    private nox g;
    private int i;
    private int j;
    private long k;
    private mau l;
    private int m;
    private int n;
    private int h = 0;
    private long q = -9223372036854775807L;
    private final AtomicInteger b = new AtomicInteger();
    private int o = -1;
    private int p = -1;
    private final String e = "video/mp2t";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nyd(String str, int i, int i2) {
        this.a = new mfr(new byte[i2]);
        this.c = str;
        this.d = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f(nnp nnpVar) {
        int i;
        int i2 = nnpVar.b;
        if (i2 == -2147483647 || (i = nnpVar.c) == -1) {
            return;
        }
        mau mauVar = this.l;
        if (mauVar != null && i == mauVar.G && i2 == mauVar.H && Objects.equals(nnpVar.a, mauVar.o)) {
            return;
        }
        mau mauVar2 = this.l;
        mat matVar = mauVar2 == null ? new mat() : new mat(mauVar2);
        matVar.a = this.f;
        matVar.a(this.e);
        matVar.c(nnpVar.a);
        matVar.E = i;
        matVar.F = i2;
        matVar.d = this.c;
        matVar.f = this.d;
        mau mauVar3 = new mau(matVar);
        this.l = mauVar3;
        this.g.i(mauVar3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean g(mfr mfrVar, byte[] bArr, int i) {
        int iMin = Math.min(mfrVar.a(), i - this.i);
        mfrVar.F(bArr, this.i, iMin);
        int i2 = this.i + iMin;
        this.i = i2;
        return i2 == i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:184:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x04a3  */
    @Override // defpackage.nyf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(mfr mfrVar) throws mby {
        int iD;
        long jY;
        int i;
        int i2;
        int i3;
        int iD2;
        int i4;
        int iD3;
        long jY2;
        int i5;
        char c;
        char c2;
        int i6;
        int i7;
        byte b;
        boolean z;
        int i8;
        int i9;
        byte b2;
        int i10;
        byte b3;
        int i11;
        int i12;
        byte b4;
        mee.g(this.g);
        while (mfrVar.a() > 0) {
            int i13 = this.h;
            if (i13 == 0) {
                while (true) {
                    if (mfrVar.a() > 0) {
                        int i14 = this.j << 8;
                        this.j = i14;
                        int iJ = i14 | mfrVar.j();
                        this.j = iJ;
                        int[] iArr = nnq.a;
                        int i15 = (iJ == 2147385345 || iJ == -25230976 || iJ == 536864768 || iJ == -14745368) ? 1 : (iJ == 1683496997 || iJ == 622876772) ? 2 : (iJ == 1078008818 || iJ == -233094848) ? 3 : (iJ == 1908687592 || iJ == -398277519) ? 4 : 0;
                        this.n = i15;
                        if (i15 != 0) {
                            byte[] bArr = this.a.a;
                            int i16 = this.j;
                            bArr[0] = (byte) ((i16 >> 24) & 255);
                            bArr[1] = (byte) ((i16 >> 16) & 255);
                            bArr[2] = (byte) ((i16 >> 8) & 255);
                            bArr[3] = (byte) (i16 & 255);
                            this.i = 4;
                            this.j = 0;
                            if (i15 == 3 || i15 == 4) {
                                this.h = 4;
                            } else if (i15 == 1) {
                                this.h = 1;
                            } else {
                                this.h = 2;
                            }
                        }
                    }
                }
            } else if (i13 == 1) {
                mfr mfrVar2 = this.a;
                if (g(mfrVar, mfrVar2.a, 18)) {
                    byte[] bArr2 = mfrVar2.a;
                    if (this.l == null) {
                        String str = this.f;
                        String str2 = this.c;
                        int i17 = this.d;
                        mfq mfqVarA = nnq.a(bArr2);
                        mfqVarA.n(60);
                        c = '\b';
                        int i18 = nnq.a[mfqVarA.d(6)];
                        int i19 = nnq.b[mfqVarA.d(4)];
                        c2 = 7;
                        int iD4 = mfqVarA.d(5);
                        int i20 = iD4 >= 29 ? -1 : (nnq.c[iD4] * 1000) / 2;
                        mfqVarA.n(10);
                        int i21 = i18 + (mfqVarA.d(2) > 0 ? 1 : 0);
                        mat matVar = new mat();
                        matVar.a = str;
                        matVar.a("video/mp2t");
                        matVar.c("audio/vnd.dts");
                        matVar.h = i20;
                        matVar.E = i21;
                        matVar.F = i19;
                        matVar.q = null;
                        matVar.d = str2;
                        matVar.f = i17;
                        mau mauVar = new mau(matVar);
                        this.l = mauVar;
                        this.g.i(mauVar);
                    } else {
                        c = '\b';
                        c2 = 7;
                    }
                    int[] iArr2 = nnq.a;
                    byte b5 = bArr2[0];
                    if (b5 != -2) {
                        if (b5 == -1) {
                            i11 = (bArr2[c2] & 3) << 12;
                            i12 = (bArr2[6] & 255) << 4;
                            b4 = bArr2[9];
                        } else if (b5 != 31) {
                            i6 = (bArr2[5] & 3) << 12;
                            i7 = (bArr2[6] & 255) << 4;
                            b = bArr2[c2];
                        } else {
                            i11 = (bArr2[6] & 3) << 12;
                            i12 = (bArr2[c2] & 255) << 4;
                            b4 = bArr2[c];
                        }
                        i8 = (i11 | i12 | ((b4 & 60) >> 2)) + 1;
                        z = true;
                        if (z) {
                            i8 = (i8 * 16) / 14;
                        }
                        this.m = i8;
                        if (b5 == -2) {
                            if (b5 == -1) {
                                i9 = (bArr2[4] & 7) << 4;
                                b3 = bArr2[c2];
                            } else if (b5 != 31) {
                                i9 = (bArr2[4] & 1) << 6;
                                b2 = bArr2[5];
                            } else {
                                i9 = (bArr2[5] & 7) << 4;
                                b3 = bArr2[6];
                            }
                            i10 = b3 & 60;
                            this.k = eonc.a(mgb.x((((i10 >> 2) | i9) + 1) * 32, this.l.H));
                            mfrVar2.K(0);
                            this.g.m(mfrVar2, 18);
                            this.h = 6;
                        } else {
                            i9 = (bArr2[5] & 1) << 6;
                            b2 = bArr2[4];
                        }
                        i10 = b2 & 252;
                        this.k = eonc.a(mgb.x((((i10 >> 2) | i9) + 1) * 32, this.l.H));
                        mfrVar2.K(0);
                        this.g.m(mfrVar2, 18);
                        this.h = 6;
                    } else {
                        i6 = (bArr2[4] & 3) << 12;
                        i7 = (bArr2[c2] & 255) << 4;
                        b = bArr2[6];
                    }
                    i8 = (i6 | i7 | ((b & 240) >> 4)) + 1;
                    z = false;
                    if (z) {
                    }
                    this.m = i8;
                    if (b5 == -2) {
                    }
                    i10 = b2 & 252;
                    this.k = eonc.a(mgb.x((((i10 >> 2) | i9) + 1) * 32, this.l.H));
                    mfrVar2.K(0);
                    this.g.m(mfrVar2, 18);
                    this.h = 6;
                }
            } else if (i13 == 2) {
                mfr mfrVar3 = this.a;
                if (g(mfrVar, mfrVar3.a, 7)) {
                    mfq mfqVarA2 = nnq.a(mfrVar3.a);
                    mfqVarA2.n(42);
                    this.o = mfqVarA2.d(true == mfqVarA2.p() ? 12 : 8) + 1;
                    this.h = 3;
                }
            } else if (i13 == 3) {
                mfr mfrVar4 = this.a;
                if (g(mfrVar, mfrVar4.a, this.o)) {
                    mfq mfqVarA3 = nnq.a(mfrVar4.a);
                    mfqVarA3.n(40);
                    int iD5 = mfqVarA3.d(2);
                    boolean zP = mfqVarA3.p();
                    int i22 = true != zP ? 16 : 20;
                    mfqVarA3.n(true != zP ? 8 : 12);
                    int iD6 = mfqVarA3.d(i22) + 1;
                    boolean zP2 = mfqVarA3.p();
                    if (zP2) {
                        iD2 = mfqVarA3.d(2);
                        int iD7 = mfqVarA3.d(3) + 1;
                        if (mfqVarA3.p()) {
                            mfqVarA3.n(36);
                        }
                        int iD8 = mfqVarA3.d(3) + 1;
                        int iD9 = mfqVarA3.d(3) + 1;
                        if (iD8 != 1 || iD9 != 1) {
                            throw new mby("Multiple audio presentations or assets not supported", null, false, 1);
                        }
                        int i23 = iD5 + 1;
                        int iD10 = mfqVarA3.d(i23);
                        for (int i24 = 0; i24 < i23; i24++) {
                            if (((iD10 >> i24) & 1) == 1) {
                                mfqVarA3.n(8);
                            }
                        }
                        i3 = iD7 * 512;
                        if (mfqVarA3.p()) {
                            mfqVarA3.n(2);
                            int iD11 = (mfqVarA3.d(2) + 1) << 2;
                            int iD12 = mfqVarA3.d(2) + 1;
                            for (int i25 = 0; i25 < iD12; i25++) {
                                mfqVarA3.n(iD11);
                            }
                        }
                    } else {
                        i3 = 0;
                        iD2 = -1;
                    }
                    mfqVarA3.n(i22);
                    mfqVarA3.n(12);
                    if (zP2) {
                        if (mfqVarA3.p()) {
                            mfqVarA3.n(4);
                        }
                        if (mfqVarA3.p()) {
                            mfqVarA3.n(24);
                        }
                        if (mfqVarA3.p()) {
                            mfqVarA3.o(mfqVarA3.d(10) + 1);
                        }
                        mfqVarA3.n(5);
                        i4 = nnq.d[mfqVarA3.d(4)];
                        iD3 = mfqVarA3.d(8) + 1;
                    } else {
                        i4 = -2147483647;
                        iD3 = -1;
                    }
                    int i26 = i4;
                    if (zP2) {
                        if (iD2 == 0) {
                            i5 = 32000;
                        } else if (iD2 == 1) {
                            i5 = 44100;
                        } else {
                            if (iD2 != 2) {
                                throw new mby("Unsupported reference clock code in DTS HD header: " + iD2, null, true, 1);
                            }
                            i5 = 48000;
                        }
                        jY2 = mgb.y(i3, 1000000L, i5);
                    } else {
                        jY2 = -9223372036854775807L;
                    }
                    nnp nnpVar = new nnp("audio/vnd.dts.hd;profile=lbr", iD3, i26, iD6, jY2);
                    f(nnpVar);
                    this.m = nnpVar.d;
                    long j = nnpVar.e;
                    if (j == -9223372036854775807L) {
                        j = 0;
                    }
                    this.k = j;
                    mfrVar4.K(0);
                    this.g.m(mfrVar4, this.o);
                    this.h = 6;
                } else {
                    continue;
                }
            } else if (i13 == 4) {
                mfr mfrVar5 = this.a;
                if (g(mfrVar, mfrVar5.a, 6)) {
                    mfq mfqVarA4 = nnq.a(mfrVar5.a);
                    mfqVarA4.n(32);
                    int iB = nnq.b(mfqVarA4, nnq.i) + 1;
                    this.p = iB;
                    int i27 = this.i;
                    if (i27 > iB) {
                        int i28 = i27 - iB;
                        this.i = i27 - i28;
                        mfrVar.K(mfrVar.b - i28);
                    }
                    this.h = 5;
                }
            } else if (i13 != 5) {
                int iMin = Math.min(mfrVar.a(), this.m - this.i);
                this.g.m(mfrVar, iMin);
                int i29 = this.i + iMin;
                this.i = i29;
                if (i29 == this.m) {
                    mee.c(this.q != -9223372036854775807L);
                    this.g.o(this.q, this.n == 4 ? 0 : 1, this.m, 0, null);
                    this.q += this.k;
                    this.h = 0;
                }
            } else {
                mfr mfrVar6 = this.a;
                if (g(mfrVar, mfrVar6.a, this.p)) {
                    byte[] bArr3 = mfrVar6.a;
                    AtomicInteger atomicInteger = this.b;
                    mfq mfqVarA5 = nnq.a(bArr3);
                    int iD13 = mfqVarA5.d(32);
                    int iB2 = nnq.b(mfqVarA5, nnq.e);
                    int i30 = iB2 + 1;
                    char c3 = iD13 == 1078008818 ? (char) 1 : (char) 0;
                    if (c3 == 0) {
                        iD = -2147483647;
                        jY = -9223372036854775807L;
                    } else {
                        if (!mfqVarA5.p()) {
                            throw new mby("Only supports full channel mask-based audio presentation", null, false, 1);
                        }
                        int i31 = iB2 - 1;
                        int i32 = bArr3[i31] << 8;
                        int i33 = bArr3[iB2] & 255;
                        String str3 = mgb.a;
                        int iE = 65535;
                        for (int i34 = 0; i34 < i31; i34++) {
                            int iA = eoni.a(bArr3[i34]);
                            iE = mgb.e(iA & 15, mgb.e(iA >> 4, iE));
                        }
                        if ((((char) i32) | i33) != iE) {
                            throw new mby("CRC check failed", null, true, 1);
                        }
                        int iD14 = mfqVarA5.d(2);
                        if (iD14 == 0) {
                            i = 512;
                        } else if (iD14 == 1) {
                            i = 480;
                        } else {
                            if (iD14 != 2) {
                                throw new mby("Unsupported base duration index in DTS UHD header: " + iD14, null, true, 1);
                            }
                            i = 384;
                        }
                        int iD15 = mfqVarA5.d(3) + 1;
                        int iD16 = mfqVarA5.d(2);
                        if (iD16 == 0) {
                            i2 = 32000;
                        } else if (iD16 == 1) {
                            i2 = 44100;
                        } else {
                            if (iD16 != 2) {
                                throw new mby("Unsupported clock rate index in DTS UHD header: " + iD16, null, true, 1);
                            }
                            i2 = 48000;
                        }
                        if (mfqVarA5.p()) {
                            mfqVarA5.n(36);
                        }
                        int i35 = i * iD15;
                        iD = (1 << mfqVarA5.d(2)) * i2;
                        jY = mgb.y(i35, 1000000L, i2);
                    }
                    int i36 = iD;
                    int iB3 = 0;
                    for (char c4 = 0; c4 < c3; c4 = 1) {
                        iB3 += nnq.b(mfqVarA5, nnq.f);
                    }
                    for (int i37 = 0; i37 <= 0; i37++) {
                        if (c3 != 0) {
                            atomicInteger.set(nnq.b(mfqVarA5, nnq.g));
                        }
                        iB3 += atomicInteger.get() != 0 ? nnq.b(mfqVarA5, nnq.h) : 0;
                    }
                    nnp nnpVar2 = new nnp("audio/vnd.dts.uhd;profile=p2", 2, i36, i30 + iB3, jY);
                    if (this.n == 3) {
                        f(nnpVar2);
                    }
                    this.m = nnpVar2.d;
                    long j2 = nnpVar2.e;
                    if (j2 == -9223372036854775807L) {
                        j2 = 0;
                    }
                    this.k = j2;
                    mfrVar6.K(0);
                    this.g.m(mfrVar6, this.p);
                    this.h = 6;
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nyf
    public final void b(nnu nnuVar, nzq nzqVar) {
        nzqVar.c();
        this.f = nzqVar.b();
        this.g = nnuVar.p(nzqVar.a(), 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nyf
    public final void d(long j, int i) {
        this.q = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nyf
    public final void e() {
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.q = -9223372036854775807L;
        this.b.set(0);
    }

    @Override // defpackage.nyf
    public final void c(boolean z) {
    }
}
