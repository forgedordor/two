package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class cun extends ctu {
    private int f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cun() {
        this((byte[]) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int h(long j) {
        long j2;
        int i;
        int i2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i3 = -862048943;
        int iA = cum.a(j) * (-862048943);
        int i4 = iA ^ (iA << 16);
        int i5 = i4 >>> 7;
        int i6 = this.d;
        int i7 = i5 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr3 = this.a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j4 = jArr3[i9] >>> i10;
            int i11 = 1;
            long j5 = jArr3[i9 + 1] << (64 - i10);
            int i12 = i8;
            int i13 = 0;
            long j6 = i4 & 127;
            long j7 = (((-i10) >> 63) & j5) | j4;
            long j8 = (72340172838076673L * j6) ^ j7;
            long j9 = (~j8) & ((-72340172838076673L) + j8) & (-9187201950435737472L);
            while (j9 != 0) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j9) >> 3) + i7) & i6;
                int i14 = i3;
                if (this.b[iNumberOfTrailingZeros] == j) {
                    return iNumberOfTrailingZeros;
                }
                j9 &= j9 - 1;
                i3 = i14;
            }
            int i15 = i3;
            if ((j7 & ((~j7) << 6) & (-9187201950435737472L)) != 0) {
                int i16 = i(i5);
                if (this.f != 0 || ((this.a[i16 >> 3] >> ((i16 & 7) << 3)) & 255) == 254) {
                    j2 = 255;
                    i = 0;
                    i2 = 1;
                    j3 = 128;
                } else {
                    int i17 = this.d;
                    if (i17 > 8) {
                        j3 = 128;
                        if (Long.compare((this.e * 32) ^ Long.MIN_VALUE, (i17 * 25) ^ Long.MIN_VALUE) <= 0) {
                            long[] jArr4 = this.a;
                            int i18 = this.d;
                            long[] jArr5 = this.b;
                            Object[] objArr = this.c;
                            int i19 = i18 + 7;
                            j2 = 255;
                            int i20 = 0;
                            while (i20 < (i19 >> 3)) {
                                long j10 = jArr4[i20] & (-9187201950435737472L);
                                jArr4[i20] = (-72340172838076674L) & ((~j10) + (j10 >>> 7));
                                i20++;
                                i13 = i13;
                            }
                            i = i13;
                            int iB = fcur.B(jArr4);
                            int i21 = iB - 1;
                            long j11 = 72057594037927935L;
                            jArr4[i21] = (jArr4[i21] & 72057594037927935L) | (-72057594037927936L);
                            jArr4[iB] = jArr4[i];
                            int i22 = i;
                            while (i22 != i18) {
                                int i23 = i22 >> 3;
                                int i24 = (i22 & 7) << 3;
                                long j12 = (jArr4[i23] >> i24) & 255;
                                if (j12 != 128 && j12 == 254) {
                                    int iA2 = cum.a(jArr5[i22]) * i15;
                                    int i25 = iA2 ^ (iA2 << 16);
                                    int i26 = i25 & 127;
                                    int i27 = i25 >>> 7;
                                    int i28 = i(i27);
                                    int i29 = i27 & i18;
                                    long j13 = j11;
                                    int i30 = i11;
                                    long j14 = i26;
                                    if (((i28 - i29) & i18) / 8 == ((i22 - i29) & i18) / 8) {
                                        jArr4[i23] = (jArr4[i23] & (~(255 << i24))) | (j14 << i24);
                                        jArr4[fcur.B(jArr4)] = (jArr4[i] & j13) | Long.MIN_VALUE;
                                        i22++;
                                        i11 = i30;
                                        j11 = j13;
                                    } else {
                                        int i31 = i28 >> 3;
                                        long j15 = jArr4[i31];
                                        int i32 = (i28 & 7) << 3;
                                        long j16 = j14 << i32;
                                        long j17 = (~(255 << i32)) & j15;
                                        if (((j15 >> i32) & 255) == 128) {
                                            long j18 = ~(255 << i24);
                                            jArr4[i31] = j17 | j16;
                                            jArr4[i23] = (j18 & jArr4[i23]) | (128 << i24);
                                            jArr5[i28] = jArr5[i22];
                                            jArr5[i22] = 0;
                                            objArr[i28] = objArr[i22];
                                            objArr[i22] = null;
                                        } else {
                                            jArr4[i31] = j17 | j16;
                                            long j19 = jArr5[i28];
                                            jArr5[i28] = jArr5[i22];
                                            jArr5[i22] = j19;
                                            Object obj = objArr[i28];
                                            objArr[i28] = objArr[i22];
                                            objArr[i22] = obj;
                                            i22--;
                                        }
                                        jArr4[fcur.B(jArr4)] = (jArr4[i] & j13) | Long.MIN_VALUE;
                                        i22++;
                                        j11 = j13;
                                        i11 = i30;
                                    }
                                } else {
                                    i22++;
                                }
                            }
                            i2 = i11;
                            j();
                        }
                        i16 = i(i5);
                    } else {
                        j3 = 128;
                    }
                    j2 = 255;
                    i = 0;
                    i2 = 1;
                    int iB2 = cvp.b(this.d);
                    long[] jArr6 = this.a;
                    long[] jArr7 = this.b;
                    Object[] objArr2 = this.c;
                    int i33 = this.d;
                    k(iB2);
                    long[] jArr8 = this.a;
                    long[] jArr9 = this.b;
                    Object[] objArr3 = this.c;
                    int i34 = this.d;
                    int i35 = 0;
                    while (i35 < i33) {
                        if (((jArr6[i35 >> 3] >> ((i35 & 7) << 3)) & 255) < j3) {
                            long j20 = jArr7[i35];
                            int iA3 = cum.a(j20) * i15;
                            jArr = jArr8;
                            int i36 = i((iA3 ^ (iA3 << 16)) >>> 7);
                            int i37 = i36 >> 3;
                            int i38 = (i36 & 7) << 3;
                            jArr2 = jArr6;
                            long j21 = (jArr[i37] & (~(255 << i38))) | ((r15 & 127) << i38);
                            jArr[i37] = j21;
                            jArr[(((i36 - 7) & i34) + (i34 & 7)) >> 3] = j21;
                            jArr9[i36] = j20;
                            objArr3[i36] = objArr2[i35];
                        } else {
                            jArr = jArr8;
                            jArr2 = jArr6;
                        }
                        i35++;
                        jArr8 = jArr;
                        jArr6 = jArr2;
                    }
                    i16 = i(i5);
                }
                this.e++;
                int i39 = this.f;
                long[] jArr10 = this.a;
                int i40 = i16 >> 3;
                long j22 = jArr10[i40];
                int i41 = (i16 & 7) << 3;
                if (((j22 >> i41) & j2) != j3) {
                    i2 = i;
                }
                this.f = i39 - i2;
                int i42 = this.d;
                long j23 = (j6 << i41) | (j22 & (~(j2 << i41)));
                jArr10[i40] = j23;
                jArr10[(((i16 - 7) & i42) + (i42 & 7)) >> 3] = j23;
                return i16;
            }
            i8 = i12 + 8;
            i7 = (i7 + i8) & i6;
            i3 = i15;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int i(int i) {
        int i2 = this.d;
        int i3 = i & i2;
        int i4 = 0;
        while (true) {
            long[] jArr = this.a;
            int i5 = i3 >> 3;
            int i6 = (i3 & 7) << 3;
            long j = ((jArr[i5 + 1] << (64 - i6)) & ((-i6) >> 63)) | (jArr[i5] >>> i6);
            long j2 = j & ((~j) << 7) & (-9187201950435737472L);
            if (j2 != 0) {
                return (i3 + (Long.numberOfTrailingZeros(j2) >> 3)) & i2;
            }
            i4 += 8;
            i3 = (i3 + i4) & i2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void j() {
        this.f = cvp.a(this.d) - this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void k(int i) {
        long[] jArr;
        int iMax = i > 0 ? Math.max(7, cvp.c(i)) : 0;
        this.d = iMax;
        if (iMax == 0) {
            jArr = cvp.a;
        } else {
            jArr = new long[(iMax + 15) >> 3];
            fcur.t(jArr, -9187201950435737472L, jArr.length);
        }
        this.a = jArr;
        long[] jArr2 = this.a;
        int i2 = iMax >> 3;
        long j = 255 << ((iMax & 7) << 3);
        jArr2[i2] = (jArr2[i2] & (~j)) | j;
        j();
        this.b = new long[iMax];
        this.c = new Object[iMax];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x006a, code lost:
    
        if (((r5 & ((~r5) << 6)) & (-9187201950435737472L)) == 0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x006c, code lost:
    
        r11 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(long j) {
        int iNumberOfTrailingZeros;
        int iA = cum.a(j) * (-862048943);
        int i = this.d;
        int i2 = ((iA ^ (iA << 16)) >>> 7) & i;
        int i3 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i4 = i2 >> 3;
            int i5 = (i2 & 7) << 3;
            long j2 = (((-i5) >> 63) & (jArr[i4 + 1] << (64 - i5))) | (jArr[i4] >>> i5);
            long j3 = j2 ^ ((r1 & 127) * 72340172838076673L);
            long j4 = (~j3) & ((-72340172838076673L) + j3) & (-9187201950435737472L);
            while (true) {
                if (j4 == 0) {
                    break;
                }
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i2) & i;
                if (this.b[iNumberOfTrailingZeros] == j) {
                    break loop0;
                }
                j4 &= (-1) + j4;
            }
            i3 += 8;
            i2 = (i2 + i3) & i;
        }
        if (iNumberOfTrailingZeros < 0) {
            return null;
        }
        this.e--;
        long[] jArr2 = this.a;
        int i6 = this.d;
        int i7 = iNumberOfTrailingZeros >> 3;
        int i8 = (iNumberOfTrailingZeros & 7) << 3;
        long j5 = (jArr2[i7] & (~(255 << i8))) | (254 << i8);
        jArr2[i7] = j5;
        jArr2[(((iNumberOfTrailingZeros - 7) & i6) + (i6 & 7)) >> 3] = j5;
        Object[] objArr = this.c;
        Object obj = objArr[iNumberOfTrailingZeros];
        objArr[iNumberOfTrailingZeros] = null;
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        this.e = 0;
        if (this.a != cvp.a) {
            long[] jArr = this.a;
            fcur.t(jArr, -9187201950435737472L, jArr.length);
            long[] jArr2 = this.a;
            int i = this.d;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        fcur.d(this.c, null, 0, this.d);
        j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(long j, Object obj) {
        int iH = h(j);
        this.b[iH] = j;
        this.c[iH] = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(long j, Object obj) {
        int iH = h(j);
        Object[] objArr = this.c;
        Object obj2 = objArr[iH];
        this.b[iH] = j;
        objArr[iH] = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public cun(int i) {
        k(cvp.d(i));
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (6 int) A[MD:(int):void (m)] (LINE:4) call: cun.<init>(int):void type: THIS */
    public /* synthetic */ cun(byte[] bArr) {
        this(6);
    }
}
