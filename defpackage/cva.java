package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class cva extends cvr {
    private int e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cva() {
        this((byte[]) null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int m(Object obj) {
        long j;
        long j2;
        int i;
        int i2;
        long j3;
        long[] jArr;
        long[] jArr2;
        int i3 = -862048943;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 >>> 7;
        int i6 = this.c;
        int i7 = i5 & i6;
        int i8 = 0;
        while (true) {
            long[] jArr3 = this.a;
            int i9 = i7 >> 3;
            int i10 = (i7 & 7) << 3;
            long j4 = jArr3[i9] >>> i10;
            int i11 = 1;
            long j5 = jArr3[i9 + 1] << (64 - i10);
            int i12 = i4;
            int i13 = 0;
            long j6 = i4 & 127;
            long j7 = (j5 & ((-i10) >> 63)) | j4;
            long j8 = (72340172838076673L * j6) ^ j7;
            long j9 = (j8 - 72340172838076673L) & (~j8) & (-9187201950435737472L);
            while (j9 != 0) {
                int iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j9) >> 3) + i7) & i6;
                int i14 = i3;
                if (fdbq.f(this.b[iNumberOfTrailingZeros], obj)) {
                    return iNumberOfTrailingZeros;
                }
                j9 &= j9 - 1;
                i3 = i14;
            }
            int i15 = i3;
            long j10 = j7 & ((~j7) << 6) & (-9187201950435737472L);
            int i16 = 8;
            if (j10 != 0) {
                int iN = n(i5);
                long j11 = 255;
                if (this.e != 0 || ((this.a[iN >> 3] >> ((iN & 7) << 3)) & 255) == 254) {
                    j = j6;
                    j2 = 255;
                    i = 0;
                    i2 = 1;
                    j3 = 128;
                } else {
                    int i17 = this.c;
                    if (i17 > 8) {
                        j3 = 128;
                        if (Long.compare((this.d * 32) ^ Long.MIN_VALUE, (i17 * 25) ^ Long.MIN_VALUE) <= 0) {
                            long[] jArr4 = this.a;
                            int i18 = this.c;
                            Object[] objArr = this.b;
                            int i19 = i18 + 7;
                            int i20 = 0;
                            while (i20 < (i19 >> 3)) {
                                long j12 = jArr4[i20] & (-9187201950435737472L);
                                jArr4[i20] = (-72340172838076674L) & ((~j12) + (j12 >>> 7));
                                i20++;
                                i16 = i16;
                                j11 = j11;
                            }
                            int i21 = i16;
                            j2 = j11;
                            int iB = fcur.B(jArr4);
                            int i22 = iB - 1;
                            jArr4[i22] = (jArr4[i22] & 72057594037927935L) | (-72057594037927936L);
                            jArr4[iB] = jArr4[0];
                            int i23 = 0;
                            while (i23 != i18) {
                                int i24 = i23 >> 3;
                                int i25 = (i23 & 7) << 3;
                                long j13 = (jArr4[i24] >> i25) & j2;
                                if (j13 != 128 && j13 == 254) {
                                    Object obj2 = objArr[i23];
                                    int iHashCode2 = (obj2 != null ? obj2.hashCode() : i13) * i15;
                                    int i26 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i27 = i26 & 127;
                                    int i28 = i26 >>> 7;
                                    int iN2 = n(i28);
                                    int i29 = i28 & i18;
                                    int i30 = i13;
                                    int i31 = ((iN2 - i29) & i18) / 8;
                                    int i32 = ((i23 - i29) & i18) / i21;
                                    int i33 = i21;
                                    int i34 = i11;
                                    long j14 = i27;
                                    if (i31 == i32) {
                                        jArr4[i24] = ((~(j2 << i25)) & jArr4[i24]) | (j14 << i25);
                                        jArr4[fcur.B(jArr4)] = (jArr4[i30] & 72057594037927935L) | Long.MIN_VALUE;
                                        i23++;
                                        i11 = i34;
                                        i13 = i30;
                                        i21 = i33;
                                    } else {
                                        int i35 = iN2 >> 3;
                                        long j15 = jArr4[i35];
                                        int i36 = (iN2 & 7) << 3;
                                        long j16 = j14 << i36;
                                        long j17 = j6;
                                        long[] jArr5 = jArr4;
                                        long j18 = j15 & (~(j2 << i36));
                                        if (((j15 >> i36) & j2) == 128) {
                                            long j19 = ~(j2 << i25);
                                            jArr5[i35] = j18 | j16;
                                            jArr5[i24] = (j19 & jArr5[i24]) | (128 << i25);
                                            objArr[iN2] = objArr[i23];
                                            objArr[i23] = null;
                                        } else {
                                            jArr5[i35] = j18 | j16;
                                            Object obj3 = objArr[iN2];
                                            objArr[iN2] = objArr[i23];
                                            objArr[i23] = obj3;
                                            i23--;
                                        }
                                        jArr5[fcur.B(jArr5)] = (jArr5[i30] & 72057594037927935L) | Long.MIN_VALUE;
                                        i23++;
                                        jArr4 = jArr5;
                                        i11 = i34;
                                        i13 = i30;
                                        i21 = i33;
                                        j6 = j17;
                                    }
                                } else {
                                    i23++;
                                }
                            }
                            j = j6;
                            i = i13;
                            i2 = i11;
                            o();
                        }
                        iN = n(i5);
                    } else {
                        j3 = 128;
                    }
                    j = j6;
                    j2 = 255;
                    i = 0;
                    i2 = 1;
                    int iB2 = cvp.b(this.c);
                    long[] jArr6 = this.a;
                    Object[] objArr2 = this.b;
                    int i37 = this.c;
                    p(iB2);
                    long[] jArr7 = this.a;
                    Object[] objArr3 = this.b;
                    int i38 = this.c;
                    int i39 = 0;
                    while (i39 < i37) {
                        if (((jArr6[i39 >> 3] >> ((i39 & 7) << 3)) & 255) < j3) {
                            Object obj4 = objArr2[i39];
                            int iHashCode3 = (obj4 != null ? obj4.hashCode() : 0) * i15;
                            int iN3 = n((iHashCode3 ^ (iHashCode3 << 16)) >>> 7);
                            int i40 = iN3 >> 3;
                            int i41 = (iN3 & 7) << 3;
                            jArr = jArr7;
                            jArr2 = jArr6;
                            long j20 = ((~(255 << i41)) & jArr7[i40]) | ((r10 & 127) << i41);
                            jArr[i40] = j20;
                            jArr[(((iN3 - 7) & i38) + (i38 & 7)) >> 3] = j20;
                            objArr3[iN3] = obj4;
                        } else {
                            jArr = jArr7;
                            jArr2 = jArr6;
                        }
                        i39++;
                        jArr6 = jArr2;
                        jArr7 = jArr;
                    }
                    iN = n(i5);
                }
                this.d++;
                int i42 = this.e;
                long[] jArr8 = this.a;
                int i43 = iN >> 3;
                long j21 = jArr8[i43];
                int i44 = (iN & 7) << 3;
                if (((j21 >> i44) & j2) != j3) {
                    i2 = i;
                }
                this.e = i42 - i2;
                int i45 = this.c;
                long j22 = (j21 & (~(j2 << i44))) | (j << i44);
                jArr8[i43] = j22;
                jArr8[(((iN - 7) & i45) + (i45 & 7)) >> 3] = j22;
                return iN;
            }
            i8 += 8;
            i7 = (i7 + i8) & i6;
            i4 = i12;
            i3 = i15;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int n(int i) {
        int i2 = this.c;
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
    private final void o() {
        this.e = cvp.a(this.c) - this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void p(int i) {
        long[] jArr;
        int i2 = 0;
        int iMax = i > 0 ? Math.max(7, cvp.c(i)) : 0;
        this.c = iMax;
        if (iMax == 0) {
            jArr = cvp.a;
        } else {
            jArr = new long[(iMax + 15) >> 3];
            fcur.t(jArr, -9187201950435737472L, jArr.length);
            i2 = iMax;
        }
        this.a = jArr;
        long[] jArr2 = this.a;
        int i3 = i2 >> 3;
        long j = 255 << ((7 & i2) << 3);
        jArr2[i3] = j | (jArr2[i3] & (~j));
        o();
        this.b = iMax == 0 ? cwe.c : new Object[iMax];
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        this.d = 0;
        if (this.a != cvp.a) {
            long[] jArr = this.a;
            fcur.t(jArr, -9187201950435737472L, jArr.length);
            long[] jArr2 = this.a;
            int i = this.c;
            int i2 = i >> 3;
            long j = 255 << ((i & 7) << 3);
            jArr2[i2] = (jArr2[i2] & (~j)) | j;
        }
        fcur.d(this.b, null, 0, this.c);
        o();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x006d, code lost:
    
        if (((r4 & ((~r4) << 6)) & (-9187201950435737472L)) == 0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x006f, code lost:
    
        r10 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Object obj) {
        int iNumberOfTrailingZeros;
        int i = 0;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int i2 = this.c;
        int i3 = iHashCode * (-862048943);
        int i4 = (i3 ^ (i3 << 16)) >>> 7;
        loop0: while (true) {
            int i5 = i4 & i2;
            long[] jArr = this.a;
            int i6 = i5 >> 3;
            int i7 = (i5 & 7) << 3;
            long j = (((-i7) >> 63) & (jArr[i6 + 1] << (64 - i7))) | (jArr[i6] >>> i7);
            long j2 = j ^ ((r1 & 127) * 72340172838076673L);
            long j3 = (~j2) & ((-72340172838076673L) + j2) & (-9187201950435737472L);
            while (true) {
                if (j3 == 0) {
                    break;
                }
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i5) & i2;
                if (fdbq.f(this.b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                } else {
                    j3 &= (-1) + j3;
                }
            }
            i += 8;
            i4 = i5 + i;
        }
        if (iNumberOfTrailingZeros >= 0) {
            f(iNumberOfTrailingZeros);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(cvr cvrVar) {
        int i;
        cvrVar.getClass();
        Object[] objArr = cvrVar.b;
        long[] jArr = cvrVar.a;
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
                    if ((255 & j) < 128) {
                        e(objArr[(i2 << 3) + i4]);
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

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(Iterable iterable) {
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            e(it.next());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(Object obj) {
        this.b[m(obj)] = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(int i) {
        this.d--;
        long[] jArr = this.a;
        int i2 = i >> 3;
        int i3 = this.c;
        int i4 = (i & 7) << 3;
        long j = (jArr[i2] & (~(255 << i4))) | (254 << i4);
        jArr[i2] = j;
        jArr[(((i - 7) & i3) + (i3 & 7)) >> 3] = j;
        this.b[i] = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean g(Object obj) {
        int i = this.d;
        this.b[m(obj)] = obj;
        return this.d != i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean h(Iterable iterable) {
        int i = this.d;
        d(iterable);
        return i != this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0072, code lost:
    
        if (((((~r7) << 6) & r7) & (-9187201950435737472L)) == 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0074, code lost:
    
        r9 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(Object obj) {
        int iNumberOfTrailingZeros;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int i = this.c;
        int i2 = iHashCode * (-862048943);
        int i3 = i2 ^ (i2 << 16);
        int i4 = (i3 >>> 7) & i;
        int i5 = 0;
        loop0: while (true) {
            long[] jArr = this.a;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            int i8 = i3;
            long j = (((-i7) >> 63) & (jArr[i6 + 1] << (64 - i7))) | (jArr[i6] >>> i7);
            long j2 = ((i3 & 127) * 72340172838076673L) ^ j;
            long j3 = (~j2) & ((-72340172838076673L) + j2) & (-9187201950435737472L);
            while (true) {
                if (j3 == 0) {
                    break;
                }
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j3) >> 3) + i4) & i;
                if (fdbq.f(this.b[iNumberOfTrailingZeros], obj)) {
                    break loop0;
                }
                j3 &= (-1) + j3;
            }
            i5 += 8;
            i4 = (i4 + i5) & i;
            i3 = i8;
        }
        boolean z = iNumberOfTrailingZeros >= 0;
        if (z) {
            f(iNumberOfTrailingZeros);
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public cva(int i) {
        p(cvp.d(i));
    }

    /* JADX DEBUG: Can't inline method, not implemented redirect type for insn: 0x0001: CONSTRUCTOR (6 int) A[MD:(int):void (m)] (LINE:4) call: cva.<init>(int):void type: THIS */
    public /* synthetic */ cva(byte[] bArr) {
        this(6);
    }
}
