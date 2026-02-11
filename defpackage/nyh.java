package defpackage;

import android.util.Pair;
import java.util.Arrays;
import java.util.Collections;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nyh implements nyf {
    private static final double[] a = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private String b;
    private nox c;
    private final nzu d;
    private final String e;
    private final mfr f;
    private final nyw g;
    private final boolean[] h = new boolean[4];
    private final nyg i = new nyg();
    private long j;
    private boolean k;
    private boolean l;
    private long m;
    private long n;
    private long o;
    private long p;
    private boolean q;
    private boolean r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nyh(nzu nzuVar, String str) {
        mfr mfrVar;
        this.d = nzuVar;
        this.e = str;
        if (nzuVar != null) {
            this.g = new nyw(178);
            mfrVar = new mfr();
        } else {
            mfrVar = null;
            this.g = null;
        }
        this.f = mfrVar;
        this.n = -9223372036854775807L;
        this.p = -9223372036854775807L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010a  */
    @Override // defpackage.nyf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(mfr mfrVar) {
        int i;
        long j;
        boolean z;
        boolean z2;
        int i2;
        int i3;
        int i4;
        float f;
        int i5;
        long j2;
        byte b;
        int i6;
        mee.g(this.c);
        int i7 = mfrVar.b;
        int i8 = mfrVar.c;
        byte[] bArr = mfrVar.a;
        this.j += mfrVar.a();
        this.c.m(mfrVar, mfrVar.a());
        while (true) {
            int iC = mgy.c(bArr, i7, i8, this.h);
            if (iC == i8) {
                break;
            }
            int i9 = iC + 3;
            int i10 = mfrVar.a[i9] & 255;
            int i11 = iC - i7;
            if (this.l) {
                i = i8;
            } else {
                if (i11 > 0) {
                    this.i.a(bArr, i7, iC);
                }
                int i12 = i11 < 0 ? -i11 : 0;
                nyg nygVar = this.i;
                if (nygVar.b) {
                    int i13 = nygVar.c - i12;
                    nygVar.c = i13;
                    if (nygVar.d == 0 && i10 == 181) {
                        nygVar.d = i13;
                        i = i8;
                        i10 = 181;
                    } else {
                        nygVar.b = false;
                        String str = this.b;
                        mee.f(str);
                        String str2 = this.e;
                        byte[] bArrCopyOf = Arrays.copyOf(nygVar.e, nygVar.c);
                        int i14 = bArrCopyOf[4] & 255;
                        byte b2 = bArrCopyOf[5];
                        i = i8;
                        int i15 = bArrCopyOf[6] & 255;
                        int i16 = (i14 << 4) | ((b2 & 255) >> 4);
                        int i17 = (bArrCopyOf[7] & 240) >> 4;
                        int i18 = ((b2 & 15) << 8) | i15;
                        if (i17 == 2) {
                            i3 = i18 * 4;
                            i4 = i16 * 3;
                        } else if (i17 == 3) {
                            i3 = i18 * 16;
                            i4 = i16 * 9;
                        } else if (i17 != 4) {
                            f = 1.0f;
                            mat matVar = new mat();
                            matVar.a = str;
                            matVar.a(str2);
                            matVar.c("video/mpeg2");
                            matVar.t = i16;
                            matVar.u = i18;
                            matVar.z = f;
                            matVar.p = Collections.singletonList(bArrCopyOf);
                            mau mauVar = new mau(matVar);
                            i5 = (bArrCopyOf[7] & 15) - 1;
                            j2 = 0;
                            if (i5 >= 0 && i5 < 8) {
                                double d = a[i5];
                                b = bArrCopyOf[nygVar.d + 9];
                                i6 = (b & 96) >> 5;
                                if (i6 != (b & 31)) {
                                    d *= (i6 + 1.0d) / (r9 + 1);
                                }
                                j2 = (long) (1000000.0d / d);
                            }
                            Pair pairCreate = Pair.create(mauVar, Long.valueOf(j2));
                            this.c.i((mau) pairCreate.first);
                            this.m = ((Long) pairCreate.second).longValue();
                            this.l = true;
                        } else {
                            i3 = i18 * 121;
                            i4 = i16 * 100;
                        }
                        f = i3 / i4;
                        mat matVar2 = new mat();
                        matVar2.a = str;
                        matVar2.a(str2);
                        matVar2.c("video/mpeg2");
                        matVar2.t = i16;
                        matVar2.u = i18;
                        matVar2.z = f;
                        matVar2.p = Collections.singletonList(bArrCopyOf);
                        mau mauVar2 = new mau(matVar2);
                        i5 = (bArrCopyOf[7] & 15) - 1;
                        j2 = 0;
                        if (i5 >= 0) {
                            double d2 = a[i5];
                            b = bArrCopyOf[nygVar.d + 9];
                            i6 = (b & 96) >> 5;
                            if (i6 != (b & 31)) {
                            }
                            j2 = (long) (1000000.0d / d2);
                        }
                        Pair pairCreate2 = Pair.create(mauVar2, Long.valueOf(j2));
                        this.c.i((mau) pairCreate2.first);
                        this.m = ((Long) pairCreate2.second).longValue();
                        this.l = true;
                    }
                } else {
                    i = i8;
                    if (i10 == 179) {
                        nygVar.b = true;
                        i10 = 179;
                    }
                }
                nygVar.a(nyg.a, 0, 3);
            }
            nyw nywVar = this.g;
            if (nywVar != null) {
                if (i11 > 0) {
                    nywVar.a(bArr, i7, iC);
                    i2 = 0;
                } else {
                    i2 = -i11;
                }
                if (nywVar.d(i2)) {
                    int iE = mgy.e(nywVar.b, nywVar.c);
                    mfr mfrVar2 = this.f;
                    String str3 = mgb.a;
                    mfrVar2.I(nywVar.b, iE);
                    this.d.a(this.p, mfrVar2);
                }
                if (i10 == 178) {
                    if (mfrVar.a[iC + 2] == 1) {
                        nywVar.c(178);
                    }
                    i10 = 178;
                }
            }
            if (i10 == 0 || i10 == 179) {
                int i19 = i - iC;
                if (this.r && this.l) {
                    j = -9223372036854775807L;
                    long j3 = this.p;
                    if (j3 != -9223372036854775807L) {
                        j = -9223372036854775807L;
                        this.c.o(j3, this.q ? 1 : 0, ((int) (this.j - this.o)) - i19, i19, null);
                    }
                } else {
                    j = -9223372036854775807L;
                }
                if (!this.k || this.r) {
                    this.o = this.j - i19;
                    long j4 = this.n;
                    if (j4 == j) {
                        long j5 = this.p;
                        j4 = j5 != j ? j5 + this.m : j;
                    }
                    this.p = j4;
                    z = false;
                    this.q = false;
                    this.n = j;
                    z2 = true;
                    this.k = true;
                } else {
                    z2 = true;
                    z = false;
                }
                this.r = i10 == 0 ? z2 : z;
            } else if (i10 == 184) {
                this.q = true;
            }
            i7 = i9;
            i8 = i;
        }
        if (!this.l) {
            this.i.a(bArr, i7, i8);
        }
        nyw nywVar2 = this.g;
        if (nywVar2 != null) {
            nywVar2.a(bArr, i7, i8);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nyf
    public final void b(nnu nnuVar, nzq nzqVar) {
        nzqVar.c();
        this.b = nzqVar.b();
        this.c = nnuVar.p(nzqVar.a(), 2);
        nzu nzuVar = this.d;
        if (nzuVar != null) {
            nzuVar.b(nnuVar, nzqVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nyf
    public final void c(boolean z) {
        mee.g(this.c);
        if (z) {
            boolean z2 = this.q;
            long j = this.j - this.o;
            this.c.o(this.p, z2 ? 1 : 0, (int) j, 0, null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nyf
    public final void d(long j, int i) {
        this.n = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nyf
    public final void e() {
        mgy.j(this.h);
        nyg nygVar = this.i;
        nygVar.b = false;
        nygVar.c = 0;
        nygVar.d = 0;
        nyw nywVar = this.g;
        if (nywVar != null) {
            nywVar.b();
        }
        this.j = 0L;
        this.k = false;
        this.n = -9223372036854775807L;
        this.p = -9223372036854775807L;
    }
}
