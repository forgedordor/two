package defpackage;

import java.util.Arrays;
import java.util.Collections;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nyk implements nyf {
    private static final float[] a = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 1.0f};
    private final nzu b;
    private nyj g;
    private long h;
    private String i;
    private nox j;
    private boolean k;
    private final boolean[] d = new boolean[4];
    private final nyi e = new nyi();
    private long l = -9223372036854775807L;
    private final nyw f = new nyw(178);
    private final mfr c = new mfr();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nyk(nzu nzuVar) {
        this.b = nzuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013d  */
    @Override // defpackage.nyf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(mfr mfrVar) {
        int i;
        int i2;
        int i3;
        boolean z;
        int i4;
        boolean z2;
        float f;
        mee.g(this.g);
        mee.g(this.j);
        int i5 = mfrVar.b;
        int i6 = mfrVar.c;
        byte[] bArr = mfrVar.a;
        this.h += mfrVar.a();
        this.j.m(mfrVar, mfrVar.a());
        while (true) {
            int iC = mgy.c(bArr, i5, i6, this.d);
            if (iC == i6) {
                break;
            }
            int i7 = iC + 3;
            byte b = mfrVar.a[i7];
            int i8 = b & 255;
            int i9 = iC - i5;
            if (this.k) {
                i = i6;
                i2 = i7;
            } else {
                if (i9 > 0) {
                    this.e.a(bArr, i5, iC);
                }
                int i10 = i9 < 0 ? -i9 : 0;
                nyi nyiVar = this.e;
                int i11 = nyiVar.c;
                if (i11 != 0) {
                    i = i6;
                    if (i11 == 1) {
                        i2 = i7;
                        if (i8 != 181) {
                            mff.f("H263Reader", "Unexpected start code value");
                            nyiVar.b();
                        } else {
                            nyiVar.c = 2;
                        }
                    } else if (i11 == 2) {
                        i2 = i7;
                        if (i8 > 31) {
                            mff.f("H263Reader", "Unexpected start code value");
                            nyiVar.b();
                        } else {
                            nyiVar.c = 3;
                        }
                    } else if (i11 != 3) {
                        if (i8 != 179) {
                            if (i8 == 181) {
                                i8 = 181;
                            } else {
                                i2 = i7;
                            }
                        }
                        nyiVar.d -= i10;
                        nyiVar.b = false;
                        nox noxVar = this.j;
                        int i12 = nyiVar.e;
                        String str = this.i;
                        mee.f(str);
                        byte[] bArrCopyOf = Arrays.copyOf(nyiVar.f, nyiVar.d);
                        mfq mfqVar = new mfq(bArrCopyOf);
                        mfqVar.o(i12);
                        mfqVar.o(4);
                        mfqVar.m();
                        mfqVar.n(8);
                        if (mfqVar.p()) {
                            mfqVar.n(4);
                            mfqVar.n(3);
                        }
                        int iD = mfqVar.d(4);
                        i2 = i7;
                        if (iD == 15) {
                            int iD2 = mfqVar.d(8);
                            int iD3 = mfqVar.d(8);
                            if (iD3 == 0) {
                                mff.f("H263Reader", "Invalid aspect ratio");
                                f = 1.0f;
                                if (mfqVar.p()) {
                                    mfqVar.n(2);
                                    mfqVar.n(1);
                                    if (mfqVar.p()) {
                                        mfqVar.n(15);
                                        mfqVar.m();
                                        mfqVar.n(15);
                                        mfqVar.m();
                                        mfqVar.n(15);
                                        mfqVar.m();
                                        mfqVar.n(3);
                                        mfqVar.n(11);
                                        mfqVar.m();
                                        mfqVar.n(15);
                                        mfqVar.m();
                                    }
                                }
                                if (mfqVar.d(2) != 0) {
                                    mff.f("H263Reader", "Unhandled video object layer shape");
                                }
                                mfqVar.m();
                                int iD4 = mfqVar.d(16);
                                mfqVar.m();
                                if (mfqVar.p()) {
                                    if (iD4 == 0) {
                                        mff.f("H263Reader", "Invalid vop_increment_time_resolution");
                                    } else {
                                        int i13 = iD4 - 1;
                                        int i14 = 0;
                                        while (i13 > 0) {
                                            i13 >>= 1;
                                            i14++;
                                        }
                                        mfqVar.n(i14);
                                    }
                                }
                                mfqVar.m();
                                int iD5 = mfqVar.d(13);
                                mfqVar.m();
                                int iD6 = mfqVar.d(13);
                                mfqVar.m();
                                mfqVar.m();
                                mat matVar = new mat();
                                matVar.a = str;
                                matVar.a("video/mp2t");
                                matVar.c("video/mp4v-es");
                                matVar.t = iD5;
                                matVar.u = iD6;
                                matVar.z = f;
                                matVar.p = Collections.singletonList(bArrCopyOf);
                                noxVar.i(new mau(matVar));
                                this.k = true;
                            } else {
                                f = iD2 / iD3;
                                if (mfqVar.p()) {
                                }
                                if (mfqVar.d(2) != 0) {
                                }
                                mfqVar.m();
                                int iD42 = mfqVar.d(16);
                                mfqVar.m();
                                if (mfqVar.p()) {
                                }
                                mfqVar.m();
                                int iD52 = mfqVar.d(13);
                                mfqVar.m();
                                int iD62 = mfqVar.d(13);
                                mfqVar.m();
                                mfqVar.m();
                                mat matVar2 = new mat();
                                matVar2.a = str;
                                matVar2.a("video/mp2t");
                                matVar2.c("video/mp4v-es");
                                matVar2.t = iD52;
                                matVar2.u = iD62;
                                matVar2.z = f;
                                matVar2.p = Collections.singletonList(bArrCopyOf);
                                noxVar.i(new mau(matVar2));
                                this.k = true;
                            }
                        } else if (iD < 7) {
                            f = a[iD];
                            if (mfqVar.p()) {
                            }
                            if (mfqVar.d(2) != 0) {
                            }
                            mfqVar.m();
                            int iD422 = mfqVar.d(16);
                            mfqVar.m();
                            if (mfqVar.p()) {
                            }
                            mfqVar.m();
                            int iD522 = mfqVar.d(13);
                            mfqVar.m();
                            int iD622 = mfqVar.d(13);
                            mfqVar.m();
                            mfqVar.m();
                            mat matVar22 = new mat();
                            matVar22.a = str;
                            matVar22.a("video/mp2t");
                            matVar22.c("video/mp4v-es");
                            matVar22.t = iD522;
                            matVar22.u = iD622;
                            matVar22.z = f;
                            matVar22.p = Collections.singletonList(bArrCopyOf);
                            noxVar.i(new mau(matVar22));
                            this.k = true;
                        } else {
                            mff.f("H263Reader", "Invalid aspect ratio");
                            f = 1.0f;
                            if (mfqVar.p()) {
                            }
                            if (mfqVar.d(2) != 0) {
                            }
                            mfqVar.m();
                            int iD4222 = mfqVar.d(16);
                            mfqVar.m();
                            if (mfqVar.p()) {
                            }
                            mfqVar.m();
                            int iD5222 = mfqVar.d(13);
                            mfqVar.m();
                            int iD6222 = mfqVar.d(13);
                            mfqVar.m();
                            mfqVar.m();
                            mat matVar222 = new mat();
                            matVar222.a = str;
                            matVar222.a("video/mp2t");
                            matVar222.c("video/mp4v-es");
                            matVar222.t = iD5222;
                            matVar222.u = iD6222;
                            matVar222.z = f;
                            matVar222.p = Collections.singletonList(bArrCopyOf);
                            noxVar.i(new mau(matVar222));
                            this.k = true;
                        }
                    } else {
                        i2 = i7;
                        if ((b & 240) != 32) {
                            mff.f("H263Reader", "Unexpected start code value");
                            nyiVar.b();
                        } else {
                            nyiVar.e = nyiVar.d;
                            nyiVar.c = 4;
                        }
                    }
                } else {
                    i = i6;
                    i2 = i7;
                    if (i8 == 176) {
                        nyiVar.c = 1;
                        nyiVar.b = true;
                        i8 = 176;
                    }
                }
                nyiVar.a(nyi.a, 0, 3);
            }
            this.g.a(bArr, i5, iC);
            nyw nywVar = this.f;
            if (i9 > 0) {
                nywVar.a(bArr, i5, iC);
                i3 = 0;
            } else {
                i3 = -i9;
            }
            if (nywVar.d(i3)) {
                int iE = mgy.e(nywVar.b, nywVar.c);
                mfr mfrVar2 = this.c;
                String str2 = mgb.a;
                mfrVar2.I(nywVar.b, iE);
                this.b.a(this.l, mfrVar2);
            }
            if (i8 == 178) {
                z = true;
                if (mfrVar.a[iC + 2] == 1) {
                    nywVar.c(178);
                }
                i8 = 178;
            } else {
                z = true;
            }
            int i15 = i - iC;
            this.g.b(this.h - i15, i15, this.k);
            nyj nyjVar = this.g;
            long j = this.l;
            nyjVar.d = i8;
            nyjVar.c = false;
            if (i8 == 182) {
                i4 = i8;
                z2 = z;
            } else if (i8 == 179) {
                z2 = z;
                i4 = 179;
            } else {
                i4 = i8;
                z2 = false;
            }
            nyjVar.a = z2;
            nyjVar.b = i4 == 182 ? z : false;
            nyjVar.e = 0;
            nyjVar.f = j;
            i6 = i;
            i5 = i2;
        }
        if (!this.k) {
            this.e.a(bArr, i5, i6);
        }
        this.g.a(bArr, i5, i6);
        this.f.a(bArr, i5, i6);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nyf
    public final void b(nnu nnuVar, nzq nzqVar) {
        nzqVar.c();
        this.i = nzqVar.b();
        this.j = nnuVar.p(nzqVar.a(), 2);
        this.g = new nyj(this.j);
        this.b.b(nnuVar, nzqVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nyf
    public final void c(boolean z) {
        mee.g(this.g);
        if (z) {
            this.g.b(this.h, 0, this.k);
            this.g.c();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nyf
    public final void d(long j, int i) {
        this.l = j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nyf
    public final void e() {
        mgy.j(this.d);
        this.e.b();
        nyj nyjVar = this.g;
        if (nyjVar != null) {
            nyjVar.c();
        }
        this.f.b();
        this.h = 0L;
        this.l = -9223372036854775807L;
    }
}
