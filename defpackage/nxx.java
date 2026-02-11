package defpackage;

import j$.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nxx implements nyf {
    public long a;
    private final mfq b;
    private final mfr c;
    private final String d;
    private final int e;
    private final String f;
    private String g;
    private nox h;
    private int i;
    private int j;
    private boolean k;
    private long l;
    private mau m;
    private int n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nxx(String str) {
        this(null, 0, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02a6  */
    @Override // defpackage.nyf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(mfr mfrVar) {
        String str;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        mee.g(this.h);
        while (mfrVar.a() > 0) {
            int i15 = this.i;
            if (i15 == 0) {
                while (true) {
                    if (mfrVar.a() <= 0) {
                        break;
                    }
                    if (this.k) {
                        int iJ = mfrVar.j();
                        if (iJ == 119) {
                            this.k = false;
                            this.i = 1;
                            byte[] bArr = this.c.a;
                            bArr[0] = 11;
                            bArr[1] = 119;
                            this.j = 2;
                            break;
                        }
                        this.k = iJ == 11;
                    } else {
                        this.k = mfrVar.j() == 11;
                    }
                }
            } else if (i15 != 1) {
                int iMin = Math.min(mfrVar.a(), this.n - this.j);
                this.h.m(mfrVar, iMin);
                int i16 = this.j + iMin;
                this.j = i16;
                if (i16 == this.n) {
                    mee.c(this.a != -9223372036854775807L);
                    this.h.o(this.a, 1, this.n, 0, null);
                    this.a += this.l;
                    this.i = 0;
                }
            } else {
                mfr mfrVar2 = this.c;
                byte[] bArr2 = mfrVar2.a;
                int iMin2 = Math.min(mfrVar.a(), 128 - this.j);
                mfrVar.F(bArr2, this.j, iMin2);
                int i17 = this.j + iMin2;
                this.j = i17;
                if (i17 == 128) {
                    mfq mfqVar = this.b;
                    mfqVar.l(0);
                    int[] iArr = nmt.a;
                    int iC = mfqVar.c();
                    mfqVar.n(40);
                    int iD = mfqVar.d(5);
                    mfqVar.l(iC);
                    if (iD > 10) {
                        mfqVar.n(16);
                        int iD2 = mfqVar.d(2);
                        char c = iD2 != 0 ? iD2 != 1 ? iD2 != 2 ? (char) 65535 : (char) 2 : (char) 1 : (char) 0;
                        mfqVar.n(3);
                        int iD3 = mfqVar.d(11) + 1;
                        int iD4 = mfqVar.d(2);
                        if (iD4 == 3) {
                            i8 = nmt.c[mfqVar.d(2)];
                            i7 = 3;
                            i6 = 6;
                        } else {
                            int iD5 = mfqVar.d(2);
                            i6 = nmt.a[iD5];
                            i7 = iD5;
                            i8 = nmt.b[iD4];
                        }
                        i5 = iD3 + iD3;
                        int i18 = (i5 * i8) / (i6 * 32);
                        int iD6 = mfqVar.d(3);
                        boolean zP = mfqVar.p();
                        i3 = nmt.d[iD6] + (zP ? 1 : 0);
                        mfqVar.n(10);
                        if (mfqVar.p()) {
                            mfqVar.n(8);
                        }
                        if (iD6 == 0) {
                            mfqVar.n(5);
                            if (mfqVar.p()) {
                                mfqVar.n(8);
                            }
                            i9 = 0;
                            iD6 = 0;
                        } else {
                            i9 = iD6;
                        }
                        if (c == 1) {
                            if (mfqVar.p()) {
                                mfqVar.n(16);
                            }
                            c = 1;
                        }
                        if (mfqVar.p()) {
                            if (i9 > 2) {
                                mfqVar.n(2);
                            }
                            if ((i9 & 1) == 0 || i9 <= 2) {
                                i13 = 6;
                            } else {
                                i13 = 6;
                                mfqVar.n(6);
                            }
                            if ((i9 & 4) != 0) {
                                mfqVar.n(i13);
                            }
                            if (zP && mfqVar.p()) {
                                mfqVar.n(5);
                            }
                            if (c == 0) {
                                if (mfqVar.p()) {
                                    mfqVar.n(6);
                                }
                                if (i9 == 0 && mfqVar.p()) {
                                    mfqVar.n(6);
                                }
                                if (mfqVar.p()) {
                                    mfqVar.n(6);
                                }
                                int iD7 = mfqVar.d(2);
                                if (iD7 == 1) {
                                    mfqVar.n(5);
                                } else if (iD7 == 2) {
                                    mfqVar.n(12);
                                } else if (iD7 == 3) {
                                    int iD8 = mfqVar.d(5);
                                    if (mfqVar.p()) {
                                        mfqVar.n(5);
                                        if (mfqVar.p()) {
                                            mfqVar.n(4);
                                        }
                                        if (mfqVar.p()) {
                                            mfqVar.n(4);
                                        }
                                        if (mfqVar.p()) {
                                            mfqVar.n(4);
                                        }
                                        if (mfqVar.p()) {
                                            mfqVar.n(4);
                                        }
                                        if (mfqVar.p()) {
                                            mfqVar.n(4);
                                        }
                                        if (mfqVar.p()) {
                                            mfqVar.n(4);
                                        }
                                        if (mfqVar.p()) {
                                            mfqVar.n(4);
                                        }
                                        if (mfqVar.p()) {
                                            if (mfqVar.p()) {
                                                mfqVar.n(4);
                                            }
                                            if (mfqVar.p()) {
                                                mfqVar.n(4);
                                            }
                                        }
                                    }
                                    if (mfqVar.p()) {
                                        mfqVar.n(5);
                                        if (mfqVar.p()) {
                                            mfqVar.n(7);
                                            if (mfqVar.p()) {
                                                i14 = 8;
                                                mfqVar.n(8);
                                            } else {
                                                i14 = 8;
                                            }
                                            mfqVar.n((iD8 + 2) * i14);
                                            mfqVar.h();
                                        }
                                    }
                                }
                                if (i9 < 2) {
                                    if (mfqVar.p()) {
                                        mfqVar.n(14);
                                    }
                                    if (iD6 == 0 && mfqVar.p()) {
                                        mfqVar.n(14);
                                    }
                                }
                                if (!mfqVar.p()) {
                                    i10 = i7;
                                    c = 0;
                                } else if (i7 == 0) {
                                    mfqVar.n(5);
                                    c = 0;
                                    i10 = 0;
                                } else {
                                    for (int i19 = 0; i19 < i6; i19++) {
                                        if (mfqVar.p()) {
                                            mfqVar.n(5);
                                        }
                                    }
                                    i10 = i7;
                                    c = 0;
                                }
                            }
                            if (mfqVar.p()) {
                            }
                            if (c == 0) {
                                mfqVar.m();
                            }
                            if (c == 2) {
                                i11 = 6;
                                if (!mfqVar.p()) {
                                    i4 = i6 * 256;
                                    i2 = i8;
                                    i = i18;
                                }
                            }
                        } else {
                            i10 = i7;
                            if (mfqVar.p()) {
                                mfqVar.n(5);
                                if (i9 == 2) {
                                    mfqVar.n(4);
                                    i9 = 2;
                                }
                                if (i9 >= 6) {
                                    mfqVar.n(2);
                                }
                                if (mfqVar.p()) {
                                    i12 = 8;
                                    mfqVar.n(8);
                                } else {
                                    i12 = 8;
                                }
                                if (i9 == 0 && mfqVar.p()) {
                                    mfqVar.n(i12);
                                }
                                if (iD4 < 3) {
                                    mfqVar.m();
                                }
                            }
                            if (c == 0 && i10 != 3) {
                                mfqVar.m();
                            }
                            if (c == 2 || !(i10 == 3 || mfqVar.p())) {
                                i11 = 6;
                            } else {
                                i11 = 6;
                                mfqVar.n(6);
                            }
                            str = (!mfqVar.p() && mfqVar.d(i11) == 1 && mfqVar.d(8) == 1) ? "audio/eac3-joc" : "audio/eac3";
                            i4 = i6 * 256;
                            i2 = i8;
                            i = i18;
                        }
                    } else {
                        mfqVar.n(32);
                        int iD9 = mfqVar.d(2);
                        str = iD9 == 3 ? null : "audio/ac3";
                        int iD10 = mfqVar.d(6);
                        i = nmt.e[iD10 / 2] * 1000;
                        int iA = nmt.a(iD9, iD10);
                        mfqVar.n(8);
                        int iD11 = mfqVar.d(3);
                        if ((iD11 & 1) != 0 && iD11 != 1) {
                            mfqVar.n(2);
                        }
                        if ((iD11 & 4) != 0) {
                            mfqVar.n(2);
                        }
                        if (iD11 == 2) {
                            mfqVar.n(2);
                        }
                        i2 = iD9 < 3 ? nmt.b[iD9] : -1;
                        i3 = nmt.d[iD11] + (mfqVar.p() ? 1 : 0);
                        i4 = 1536;
                        i5 = iA;
                    }
                    int i20 = i3;
                    mau mauVar = this.m;
                    if (mauVar == null || i20 != mauVar.G || i2 != mauVar.H || !Objects.equals(str, mauVar.o)) {
                        mat matVar = new mat();
                        matVar.a = this.g;
                        matVar.a(this.f);
                        matVar.c(str);
                        matVar.E = i20;
                        matVar.F = i2;
                        matVar.d = this.d;
                        matVar.f = this.e;
                        matVar.i = i;
                        if ("audio/ac3".equals(str)) {
                            matVar.h = i;
                        }
                        mau mauVar2 = new mau(matVar);
                        this.m = mauVar2;
                        this.h.i(mauVar2);
                    }
                    this.n = i5;
                    this.l = (i4 * 1000000) / this.m.H;
                    mfrVar2.K(0);
                    this.h.m(mfrVar2, 128);
                    this.i = 2;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nyf
    public final void b(nnu nnuVar, nzq nzqVar) {
        nzqVar.c();
        this.g = nzqVar.b();
        this.h = nnuVar.p(nzqVar.a(), 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nyf
    public final void d(long j, int i) {
        this.a = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nyf
    public final void e() {
        this.i = 0;
        this.j = 0;
        this.k = false;
        this.a = -9223372036854775807L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public nxx(String str, int i, String str2) {
        mfq mfqVar = new mfq(new byte[128]);
        this.b = mfqVar;
        this.c = new mfr(mfqVar.a);
        this.i = 0;
        this.a = -9223372036854775807L;
        this.d = str;
        this.e = i;
        this.f = str2;
    }

    @Override // defpackage.nyf
    public final void c(boolean z) {
    }
}
