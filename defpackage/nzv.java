package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nzv implements nzw {
    private static final int[] a = {-1, -1, -1, -1, 2, 4, 6, 8, -1, -1, -1, -1, 2, 4, 6, 8};
    private static final int[] b = {7, 8, 9, 10, 11, 12, 13, 14, 16, 17, 19, 21, 23, 25, 28, 31, 34, 37, 41, 45, 50, 55, 60, 66, 73, 80, 88, 97, 107, 118, 130, 143, 157, 173, 190, 209, 230, 253, 279, 307, 337, 371, 408, 449, 494, 544, 598, 658, 724, 796, 876, 963, 1060, 1166, 1282, 1411, 1552, 1707, 1878, 2066, 2272, 2499, 2749, 3024, 3327, 3660, 4026, 4428, 4871, 5358, 5894, 6484, 7132, 7845, 8630, 9493, 10442, 11487, 12635, 13899, 15289, 16818, 18500, 20350, 22385, 24623, 27086, 29794, 32767};
    private final nnu c;
    private final nox d;
    private final nzz e;
    private final int f;
    private final byte[] g;
    private final mfr h;
    private final int i;
    private final mau j;
    private int k;
    private long l;
    private int m;
    private long n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nzv(nnu nnuVar, nox noxVar, nzz nzzVar) throws mby {
        this.c = nnuVar;
        this.d = noxVar;
        this.e = nzzVar;
        int iMax = Math.max(1, nzzVar.c / 10);
        this.i = iMax;
        mfr mfrVar = new mfr(nzzVar.f);
        mfrVar.h();
        int iH = mfrVar.h();
        this.f = iH;
        int i = nzzVar.b;
        int i2 = (((nzzVar.d - (i * 4)) * 8) / (nzzVar.e * i)) + 1;
        if (iH != i2) {
            throw new mby(a.s(iH, i2, "Expected frames per block: ", "; got: "), null, true, 1);
        }
        int iC = mgb.c(iMax, iH);
        this.g = new byte[nzzVar.d * iC];
        this.h = new mfr(iC * (iH + iH) * i);
        int i3 = ((nzzVar.c * nzzVar.d) * 8) / iH;
        mat matVar = new mat();
        matVar.c("audio/raw");
        matVar.h = i3;
        matVar.i = i3;
        matVar.n = (iMax + iMax) * i;
        matVar.E = nzzVar.b;
        matVar.F = nzzVar.c;
        matVar.G = 2;
        this.j = new mau(matVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int d(int i) {
        int i2 = this.e.b;
        return i / (i2 + i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int e(int i) {
        return (i + i) * this.e.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f(int i) {
        long jY = this.l + mgb.y(this.n, 1000000L, this.e.c);
        int iE = e(i);
        this.d.o(jY, 1, iE, this.m - iE, null);
        this.n += i;
        this.m -= iE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nzw
    public final void a(int i, long j) {
        this.c.w(new oac(this.e, this.f, i, j));
        nox noxVar = this.d;
        noxVar.i(this.j);
        noxVar.v();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nzw
    public final void b(long j) {
        this.k = 0;
        this.l = j;
        this.m = 0;
        this.n = 0L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0024  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x003b -> B:4:0x001f). Please report as a decompilation issue!!! */
    @Override // defpackage.nzw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(nns nnsVar, long j) {
        int iD;
        int iD2 = d(this.m);
        int i = this.i;
        int i2 = this.f;
        int iC = mgb.c(i - iD2, i2);
        nzz nzzVar = this.e;
        int i3 = nzzVar.d;
        int i4 = iC * i3;
        boolean z = j == 0;
        while (!z) {
            if (this.k >= i4) {
                break;
            }
            int iA = nnsVar.a(this.g, this.k, (int) Math.min(i4 - r11, j));
            if (iA == -1) {
                while (!z) {
                }
            } else {
                this.k += iA;
            }
        }
        int i5 = this.k / i3;
        if (i5 > 0) {
            byte[] bArr = this.g;
            mfr mfrVar = this.h;
            for (int i6 = 0; i6 < i5; i6++) {
                int i7 = 0;
                while (true) {
                    int i8 = nzzVar.b;
                    if (i7 < i8) {
                        byte[] bArr2 = mfrVar.a;
                        int i9 = (i3 / i8) - 4;
                        int i10 = (i6 * i3) + (i7 * 4);
                        int i11 = bArr[i10 + 1] & 255;
                        int i12 = bArr[i10] & 255;
                        int i13 = i5;
                        byte[] bArr3 = bArr;
                        int iMin = Math.min(bArr[i10 + 2] & 255, 88);
                        int[] iArr = b;
                        int i14 = iArr[iMin];
                        int i15 = (i6 * i2 * i8) + i7;
                        int iD3 = (short) (i12 | (i11 << 8));
                        int i16 = i15 + i15;
                        bArr2[i16] = (byte) (iD3 & 255);
                        bArr2[i16 + 1] = (byte) (iD3 >> 8);
                        for (int i17 = 0; i17 < i9 + i9; i17++) {
                            byte b2 = bArr3[(i8 * 4) + i10 + ((i17 / 8) * i8 * 4) + ((i17 / 2) % 4)];
                            int i18 = iMin;
                            int i19 = i17 % 2 == 0 ? b2 & 15 : (b2 & 255) >> 4;
                            int i20 = i19 & 7;
                            int i21 = (((i20 + i20) + 1) * i14) >> 3;
                            if ((i19 & 8) != 0) {
                                i21 = -i21;
                            }
                            i16 += i8 + i8;
                            iD3 = mgb.d(iD3 + i21, -32768, 32767);
                            bArr2[i16] = (byte) (iD3 & 255);
                            bArr2[i16 + 1] = (byte) (iD3 >> 8);
                            iMin = mgb.d(i18 + a[i19], 0, 88);
                            i14 = iArr[iMin];
                        }
                        i7++;
                        i5 = i13;
                        bArr = bArr3;
                    }
                }
            }
            int i22 = i5;
            int iE = e(i2 * i22);
            mfrVar.K(0);
            mfrVar.J(iE);
            this.k -= i22 * i3;
            int i23 = mfrVar.c;
            this.d.m(mfrVar, i23);
            int i24 = this.m + i23;
            this.m = i24;
            if (d(i24) >= i) {
                f(i);
            }
        }
        if (z && (iD = d(this.m)) > 0) {
            f(iD);
        }
        return z;
    }
}
