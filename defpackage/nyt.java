package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nyt implements nyf {
    private String f;
    private nox g;
    private boolean j;
    private int l;
    private int m;
    private int o;
    private int p;
    private int t;
    private boolean v;
    private final String a = "video/mp2t";
    private int e = 0;
    private final mfr b = new mfr(new byte[15], 2);
    private final mfq c = new mfq();
    private final mfr d = new mfr();
    private final nyu q = new nyu();
    private int r = -2147483647;
    private int s = -1;
    private long u = -1;
    private boolean k = true;
    private boolean n = true;
    private double h = -9.223372036854776E18d;
    private double i = -9.223372036854776E18d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void f(mfr mfrVar, mfr mfrVar2, boolean z) {
        int i = mfrVar.b;
        int iMin = Math.min(mfrVar.a(), mfrVar2.a());
        mfrVar.F(mfrVar2.a, mfrVar2.b, iMin);
        mfrVar2.L(iMin);
        if (z) {
            mfrVar.K(i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0364 A[SYNTHETIC] */
    @Override // defpackage.nyf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(mfr mfrVar) throws mby {
        int i;
        int i2;
        int iD;
        int iD2;
        int i3;
        char c;
        byte[] bArr;
        long j;
        long j2;
        int iD3;
        char c2;
        long jE;
        mee.g(this.g);
        while (mfrVar.a() > 0) {
            int i4 = this.e;
            int i5 = 8;
            int i6 = 1;
            if (i4 != 0) {
                int i7 = 3;
                if (i4 != 1) {
                    nyu nyuVar = this.q;
                    int i8 = nyuVar.a;
                    if (i8 == 1 || i8 == 17) {
                        f(mfrVar, this.d, true);
                    }
                    int iMin = Math.min(mfrVar.a(), nyuVar.c - this.o);
                    this.g.m(mfrVar, iMin);
                    int i9 = this.o + iMin;
                    this.o = i9;
                    if (i9 != nyuVar.c) {
                        continue;
                    } else {
                        int i10 = nyuVar.a;
                        if (i10 == 1) {
                            mfq mfqVar = new mfq(this.d.a);
                            int iD4 = mfqVar.d(8);
                            int iD5 = mfqVar.d(5);
                            if (iD5 != 31) {
                                switch (iD5) {
                                    case 0:
                                        iD2 = 96000;
                                        break;
                                    case 1:
                                        iD2 = 88200;
                                        break;
                                    case 2:
                                        iD2 = 64000;
                                        break;
                                    case 3:
                                        iD2 = 48000;
                                        break;
                                    case 4:
                                        iD2 = 44100;
                                        break;
                                    case 5:
                                        iD2 = 32000;
                                        break;
                                    case 6:
                                        iD2 = 24000;
                                        break;
                                    case 7:
                                        iD2 = 22050;
                                        break;
                                    case 8:
                                        iD2 = 16000;
                                        break;
                                    case 9:
                                        iD2 = 12000;
                                        break;
                                    case 10:
                                        iD2 = 11025;
                                        break;
                                    case 11:
                                        iD2 = 8000;
                                        break;
                                    case 12:
                                        iD2 = 7350;
                                        break;
                                    case 13:
                                    case 14:
                                    default:
                                        throw new mby(a.g(iD5, "Unsupported sampling rate index "), null, false, 1);
                                    case 15:
                                        iD2 = 57600;
                                        break;
                                    case 16:
                                        iD2 = 51200;
                                        break;
                                    case 17:
                                        iD2 = 40000;
                                        break;
                                    case 18:
                                        iD2 = 38400;
                                        break;
                                    case 19:
                                        iD2 = 34150;
                                        break;
                                    case 20:
                                        iD2 = 28800;
                                        break;
                                    case 21:
                                        iD2 = 25600;
                                        break;
                                    case 22:
                                        iD2 = 20000;
                                        break;
                                    case 23:
                                        iD2 = 19200;
                                        break;
                                    case 24:
                                        iD2 = 17075;
                                        break;
                                    case 25:
                                        iD2 = 14400;
                                        break;
                                    case 26:
                                        iD2 = 12800;
                                        break;
                                    case 27:
                                        iD2 = 9600;
                                        break;
                                }
                            } else {
                                iD2 = mfqVar.d(24);
                            }
                            int iD6 = mfqVar.d(3);
                            int i11 = 4;
                            if (iD6 == 0) {
                                i3 = 768;
                            } else if (iD6 == 1) {
                                i3 = 1024;
                            } else if (iD6 == 2 || iD6 == 3) {
                                i3 = 2048;
                            } else {
                                if (iD6 != 4) {
                                    throw new mby(a.g(iD6, "Unsupported coreSbrFrameLengthIndex "), null, false, 1);
                                }
                                i3 = 4096;
                            }
                            int i12 = i3;
                            if (iD6 == 0 || iD6 == 1) {
                                c = 0;
                            } else if (iD6 == 2) {
                                c = 2;
                            } else if (iD6 == 3) {
                                c = 3;
                            } else {
                                if (iD6 != 4) {
                                    throw new mby(a.g(iD6, "Unsupported coreSbrFrameLengthIndex "), null, false, 1);
                                }
                                c = 1;
                            }
                            mfqVar.n(2);
                            nyv.c(mfqVar);
                            int iD7 = mfqVar.d(5);
                            int i13 = 0;
                            int iA = 0;
                            while (true) {
                                int i14 = i6;
                                int i15 = 16;
                                if (i13 < iD7 + 1) {
                                    int iD8 = mfqVar.d(3);
                                    iA += nyv.a(mfqVar, 5, 8, 16) + 1;
                                    if ((iD8 == 0 || iD8 == 2) && mfqVar.p()) {
                                        nyv.c(mfqVar);
                                    }
                                    i13++;
                                    i6 = i14;
                                } else {
                                    int iA2 = nyv.a(mfqVar, 4, 8, 16) + 1;
                                    mfqVar.m();
                                    int i16 = 0;
                                    while (true) {
                                        double d = 2.0d;
                                        if (i16 < iA2) {
                                            int iD9 = mfqVar.d(2);
                                            if (iD9 == 0) {
                                                nyv.d(mfqVar);
                                                if (c > 0) {
                                                    nyv.b(mfqVar);
                                                }
                                            } else if (iD9 == i14) {
                                                if (nyv.d(mfqVar)) {
                                                    mfqVar.m();
                                                }
                                                if (c > 0) {
                                                    nyv.b(mfqVar);
                                                    iD3 = mfqVar.d(2);
                                                    c2 = c;
                                                } else {
                                                    iD3 = 0;
                                                    c2 = 0;
                                                }
                                                if (iD3 > 0) {
                                                    mfqVar.n(6);
                                                    int iD10 = mfqVar.d(2);
                                                    mfqVar.n(i11);
                                                    if (mfqVar.p()) {
                                                        mfqVar.n(5);
                                                    }
                                                    if (iD3 == 2 || iD3 == i7) {
                                                        mfqVar.n(6);
                                                    }
                                                    if (iD10 == 2) {
                                                        mfqVar.m();
                                                    }
                                                }
                                                int iFloor = ((int) Math.floor(Math.log(iA - 1) / Math.log(2.0d))) + 1;
                                                int iD11 = mfqVar.d(2);
                                                if (iD11 > 0 && mfqVar.p()) {
                                                    mfqVar.n(iFloor);
                                                }
                                                if (mfqVar.p()) {
                                                    mfqVar.n(iFloor);
                                                }
                                                if (c2 == 0 && iD11 == 0) {
                                                    mfqVar.m();
                                                }
                                            } else if (iD9 == i7) {
                                                nyv.a(mfqVar, i11, i5, i15);
                                                int iA3 = nyv.a(mfqVar, i11, i5, i15);
                                                if (mfqVar.p()) {
                                                    nyv.a(mfqVar, i5, i15, 0);
                                                }
                                                mfqVar.m();
                                                if (iA3 > 0) {
                                                    mfqVar.n(iA3 * 8);
                                                }
                                            }
                                            i16++;
                                            i5 = 8;
                                            i15 = 16;
                                            i11 = 4;
                                            i7 = 3;
                                            i14 = 1;
                                        } else {
                                            if (mfqVar.p()) {
                                                int i17 = 8;
                                                int iA4 = nyv.a(mfqVar, 2, 4, 8) + 1;
                                                bArr = null;
                                                int i18 = 0;
                                                while (i18 < iA4) {
                                                    int iA5 = nyv.a(mfqVar, 4, i17, 16);
                                                    int iA6 = nyv.a(mfqVar, 4, i17, 16);
                                                    if (iA5 == 7) {
                                                        int iD12 = mfqVar.d(4) + 1;
                                                        mfqVar.n(4);
                                                        byte[] bArr2 = new byte[iD12];
                                                        for (int i19 = 0; i19 < iD12; i19++) {
                                                            bArr2[i19] = (byte) mfqVar.d(i17);
                                                        }
                                                        bArr = bArr2;
                                                    } else {
                                                        mfqVar.n(iA6 * i17);
                                                    }
                                                    i18++;
                                                    i17 = 8;
                                                }
                                            } else {
                                                bArr = null;
                                            }
                                            switch (iD2) {
                                                case 14700:
                                                case 16000:
                                                    d = 3.0d;
                                                    this.r = (int) (iD2 * d);
                                                    this.s = (int) (i12 * d);
                                                    j = this.u;
                                                    j2 = nyuVar.b;
                                                    if (j != j2) {
                                                        this.u = j2;
                                                        String strConcat = iD4 != -1 ? "mhm1".concat(String.valueOf(String.format(".%02X", Integer.valueOf(iD4)))) : "mhm1";
                                                        ekgb ekgbVarS = (bArr == null || bArr.length <= 0) ? null : ekgb.s(mgb.b, bArr);
                                                        mat matVar = new mat();
                                                        matVar.a = this.f;
                                                        matVar.a(this.a);
                                                        matVar.c("audio/mhm1");
                                                        matVar.F = this.r;
                                                        matVar.j = strConcat;
                                                        matVar.p = ekgbVarS;
                                                        this.g.i(new mau(matVar));
                                                    }
                                                    i2 = 1;
                                                    this.v = true;
                                                    break;
                                                case 22050:
                                                case 24000:
                                                    this.r = (int) (iD2 * d);
                                                    this.s = (int) (i12 * d);
                                                    j = this.u;
                                                    j2 = nyuVar.b;
                                                    if (j != j2) {
                                                    }
                                                    i2 = 1;
                                                    this.v = true;
                                                    break;
                                                case 29400:
                                                case 32000:
                                                case 58800:
                                                case 64000:
                                                    d = 1.5d;
                                                    this.r = (int) (iD2 * d);
                                                    this.s = (int) (i12 * d);
                                                    j = this.u;
                                                    j2 = nyuVar.b;
                                                    if (j != j2) {
                                                    }
                                                    i2 = 1;
                                                    this.v = true;
                                                    break;
                                                case 44100:
                                                case 48000:
                                                case 88200:
                                                case 96000:
                                                    d = 1.0d;
                                                    this.r = (int) (iD2 * d);
                                                    this.s = (int) (i12 * d);
                                                    j = this.u;
                                                    j2 = nyuVar.b;
                                                    if (j != j2) {
                                                    }
                                                    i2 = 1;
                                                    this.v = true;
                                                    break;
                                                default:
                                                    throw new mby(a.g(iD2, "Unsupported sampling rate "), null, false, 1);
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            if (i10 == 17) {
                                mfq mfqVar2 = new mfq(this.d.a);
                                if (mfqVar2.p()) {
                                    mfqVar2.n(2);
                                    iD = mfqVar2.d(13);
                                } else {
                                    iD = 0;
                                }
                                this.t = iD;
                            } else if (i10 == 2) {
                                if (this.v) {
                                    this.k = false;
                                    i = 1;
                                } else {
                                    i = 0;
                                }
                                int i20 = this.s - this.t;
                                double d2 = this.r;
                                long jRound = Math.round(this.h);
                                double d3 = i20;
                                if (this.j) {
                                    this.j = false;
                                    this.h = this.i;
                                } else {
                                    this.h += (d3 * 1000000.0d) / d2;
                                }
                                this.g.o(jRound, i, this.p, 0, null);
                                this.v = false;
                                this.t = 0;
                                this.p = 0;
                            }
                            i2 = 1;
                        }
                        this.e = i2;
                    }
                } else {
                    mfr mfrVar2 = this.b;
                    f(mfrVar, mfrVar2, false);
                    if (mfrVar2.a() == 0) {
                        int i21 = mfrVar2.c;
                        mfq mfqVar3 = this.c;
                        mfqVar3.k(mfrVar2.a, i21);
                        nyu nyuVar2 = this.q;
                        mfqVar3.b();
                        int iA7 = nyv.a(mfqVar3, 3, 8, 8);
                        nyuVar2.a = iA7;
                        if (iA7 != -1) {
                            mee.a(Math.max(Math.max(2, 8), 32) <= 63);
                            eolp.b(eolp.b(3L, 255L), 4294967296L);
                            if (mfqVar3.a() < 2) {
                                jE = -1;
                                nyuVar2.b = jE;
                                if (jE != -1) {
                                    if (jE > 16) {
                                        throw new mby(a.u(jE, "Contains sub-stream with an invalid packet label "), null, false, 1);
                                    }
                                    if (jE == 0) {
                                        int i22 = nyuVar2.a;
                                        if (i22 == 1) {
                                            throw new mby("Mpegh3daConfig packet with invalid packet label 0", null, true, 1);
                                        }
                                        if (i22 == 2) {
                                            throw new mby("Mpegh3daFrame packet with invalid packet label 0", null, true, 1);
                                        }
                                        if (i22 == 17) {
                                            throw new mby("AudioTruncation packet with invalid packet label 0", null, true, 1);
                                        }
                                    }
                                    int iA8 = nyv.a(mfqVar3, 11, 24, 24);
                                    nyuVar2.c = iA8;
                                    if (iA8 != -1) {
                                        this.o = 0;
                                        this.p += iA8 + i21;
                                        mfrVar2.K(0);
                                        this.g.m(mfrVar2, mfrVar2.c);
                                        mfrVar2.G(2);
                                        this.d.G(nyuVar2.c);
                                        this.n = true;
                                        this.e = 2;
                                    }
                                }
                            } else {
                                jE = mfqVar3.e(2);
                                if (jE == 3) {
                                    if (mfqVar3.a() >= 8) {
                                        long jE2 = mfqVar3.e(8);
                                        long j3 = jE2 + 3;
                                        if (jE2 != 255) {
                                            jE = j3;
                                        } else if (mfqVar3.a() >= 32) {
                                            jE = j3 + mfqVar3.e(32);
                                        }
                                    }
                                }
                                nyuVar2.b = jE;
                                if (jE != -1) {
                                }
                            }
                        }
                        int i23 = mfrVar2.c;
                        if (i23 < 15) {
                            mfrVar2.J(i23 + 1);
                            this.n = false;
                        }
                    } else {
                        this.n = false;
                    }
                }
            } else {
                int i24 = this.l;
                if ((i24 & 2) == 0) {
                    mfrVar.K(mfrVar.c);
                } else {
                    if ((i24 & 4) == 0) {
                        while (mfrVar.a() > 0) {
                            int i25 = this.m << 8;
                            this.m = i25;
                            int iJ = i25 | mfrVar.j();
                            this.m = iJ;
                            if ((iJ & 16777215) == 12583333) {
                                mfrVar.K(mfrVar.b - 3);
                                this.m = 0;
                            }
                        }
                    }
                    this.e = 1;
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
        this.l = i;
        if (!this.k && (this.p != 0 || !this.n)) {
            this.j = true;
        }
        if (j != -9223372036854775807L) {
            double d = j;
            if (this.j) {
                this.i = d;
            } else {
                this.h = d;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nyf
    public final void e() {
        this.e = 0;
        this.m = 0;
        this.b.G(2);
        this.o = 0;
        this.p = 0;
        this.r = -2147483647;
        this.s = -1;
        this.t = 0;
        this.u = -1L;
        this.v = false;
        this.j = false;
        this.n = true;
        this.k = true;
        this.h = -9.223372036854776E18d;
        this.i = -9.223372036854776E18d;
    }

    @Override // defpackage.nyf
    public final void c(boolean z) {
    }
}
