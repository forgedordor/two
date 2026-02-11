package defpackage;

import android.os.Handler;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jua {
    public final jty a;
    public final jud b;
    public boolean c;
    public Object d;
    private final cuu e;
    private boolean f;
    private boolean g;
    private long h;
    private final fdae i;
    private final ihp j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public jua() {
        this(null);
        ctk.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void g(jcr jcrVar, long j, boolean z) {
        long j2;
        char c;
        jer jerVarX = jcrVar.x();
        jdv jdvVarV = jcrVar.v();
        int iW = jdvVarV.w();
        int iV = jdvVarV.v();
        int iA = kjb.a(j) + iW;
        int iB = kjb.b(j) + iV;
        int iB2 = kjb.b(j);
        int iA2 = kjb.a(j);
        ihp ihpVar = this.j;
        ihpVar.b(iA2, iB2, iA, iB);
        while (true) {
            j2 = 4294967295L;
            c = ' ';
            if (jerVarX == null) {
                break;
            }
            jfe jfeVar = jerVarX.E;
            long j3 = jerVarX.z;
            long jFloatToRawIntBits = (Float.floatToRawIntBits(kjb.a(j3)) << 32) | (Float.floatToRawIntBits(kjb.b(j3)) & 4294967295L);
            float fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
            float fIntBitsToFloat2 = Float.intBitsToFloat((int) (4294967295L & jFloatToRawIntBits));
            ihpVar.a += fIntBitsToFloat;
            ihpVar.b += fIntBitsToFloat2;
            ihpVar.c += fIntBitsToFloat;
            ihpVar.d += fIntBitsToFloat2;
            jerVarX = jerVarX.x;
            if (jfeVar != null) {
                float[] fArrM = jfeVar.m();
                if (!ijv.a(fArrM)) {
                    iju.b(fArrM, ihpVar);
                }
            }
        }
        int i = (int) ihpVar.a;
        int i2 = (int) ihpVar.b;
        int i3 = (int) ihpVar.c;
        int i4 = (int) ihpVar.d;
        int i5 = jcrVar.c;
        if (z) {
            jcr jcrVarS = jcrVar.s();
            if (jcrVarS == null) {
            }
            jty jtyVar = this.a;
            jee jeeVar = jcrVar.v;
            jtyVar.a(i5, i, i2, i3, i4, i, jeeVar.j(1024), jeeVar.j(16));
        } else {
            jty jtyVar2 = this.a;
            int i6 = i5 & 67108863;
            long[] jArr = jtyVar2.a;
            int i7 = jtyVar2.c;
            int i8 = 0;
            while (i8 < jArr.length - 2 && i8 < i7) {
                int i9 = i8 + 2;
                long j4 = j2;
                long j5 = jArr[i9];
                char c2 = c;
                if ((((int) j5) & 67108863) == i6) {
                    jArr[i8] = (i << c2) | (i2 & j4);
                    jArr[i8 + 1] = (i3 << c2) | (i4 & j4);
                    jArr[i9] = 2305843009213693952L | j5;
                    break;
                } else {
                    i8 += 3;
                    j2 = j4;
                    c = c2;
                }
            }
            jcr jcrVarS2 = jcrVar.s();
            int i10 = jcrVarS2 == null ? jcrVarS2.c : -1;
            jty jtyVar3 = this.a;
            jee jeeVar2 = jcrVar.v;
            jtyVar3.a(i5, i, i2, i3, i4, i10, jeeVar2.j(1024), jeeVar2.j(16));
        }
        b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(jcr jcrVar) {
        hum humVarQ = jcrVar.q();
        Object[] objArr = humVarQ.a;
        int i = humVarQ.b;
        for (int i2 = 0; i2 < i; i2++) {
            jcr jcrVar2 = (jcr) objArr[i2];
            g(jcrVar2, jcrVar2.x().z, false);
            h(jcrVar2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final long i(jcr jcrVar) {
        float[] fArrM;
        int iA;
        jer jerVarX = jcrVar.x();
        jer jerVarW = jcrVar.w();
        long jB = 0;
        while (jerVarW != null && jerVarW != jerVarX) {
            jfe jfeVar = jerVarW.E;
            jB = kjc.b(jB, jerVarW.z);
            jerVarW = jerVarW.x;
            if (jfeVar != null && (iA = jub.a((fArrM = jfeVar.m()))) != 3) {
                if ((iA & 2) == 0) {
                    return 9223372034707292159L;
                }
                jB = iju.a(fArrM, jB);
            }
        }
        return kjc.c(jB);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0154  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        Throwable th;
        long j;
        long j2;
        Handler handler = ibu.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f) {
            this.f = false;
            cuu cuuVar = this.e;
            Object[] objArr = cuuVar.b;
            int i = cuuVar.c;
            for (int i2 = 0; i2 < i; i2++) {
                ((fdae) objArr[i2]).invoke();
            }
            jty jtyVar = this.a;
            long[] jArr = jtyVar.a;
            int i3 = jtyVar.c;
            for (int i4 = 0; i4 < jArr.length - 2 && i4 < i3; i4 += 3) {
                long j3 = jArr[i4 + 2];
                if ((((int) (j3 >> 61)) & 1) != 0) {
                    long j4 = jArr[i4];
                    long j5 = jArr[i4 + 1];
                    if (((juc) this.b.a.a(((int) j3) & 67108863)) != null) {
                        throw null;
                    }
                }
            }
            long[] jArr2 = jtyVar.a;
            int i5 = jtyVar.c;
            for (int i6 = 0; i6 < jArr2.length - 2 && i6 < i5; i6 += 3) {
                int i7 = i6 + 2;
                jArr2[i7] = jArr2[i7] & (-2305843009213693953L);
            }
        }
        if (this.c) {
            this.c = false;
            cuh cuhVar = this.b.a;
            Object[] objArr2 = cuhVar.c;
            long[] jArr3 = cuhVar.a;
            int length = jArr3.length - 2;
            if (length >= 0) {
                th = null;
                int i8 = 0;
                j = 128;
                while (true) {
                    long j6 = jArr3[i8];
                    j2 = 255;
                    if ((((~j6) << 7) & j6 & (-9187201950435737472L)) != -9187201950435737472L) {
                        int i9 = 8 - ((~(i8 - length)) >>> 31);
                        for (int i10 = 0; i10 < i9; i10++) {
                            if ((j6 & 255) < 128 && ((juc) objArr2[(i8 << 3) + i10]) != null) {
                                throw null;
                            }
                            j6 >>= 8;
                        }
                        if (i9 != 8) {
                            break;
                        } else if (i8 == length) {
                            break;
                        } else {
                            i8++;
                        }
                    }
                }
            } else {
                th = null;
                j = 128;
                j2 = 255;
            }
        }
        if (this.g) {
            this.g = false;
            jty jtyVar2 = this.a;
            long[] jArr4 = jtyVar2.a;
            int i11 = jtyVar2.c;
            long[] jArr5 = jtyVar2.b;
            int i12 = 0;
            for (int i13 = 0; i13 < jArr4.length - 2 && i12 < jArr5.length - 2 && i13 < i11; i13 += 3) {
                int i14 = i13 + 2;
                if (jArr4[i14] != 2305843009213693951L) {
                    jArr5[i12] = jArr4[i13];
                    jArr5[i12 + 1] = jArr4[i13 + 1];
                    jArr5[i12 + 2] = jArr4[i14];
                    i12 += 3;
                }
            }
            jtyVar2.c = i12;
            jtyVar2.a = jArr5;
            jtyVar2.b = jArr4;
        }
        jud judVar = this.b;
        if (judVar.b > jCurrentTimeMillis) {
            return;
        }
        cuh cuhVar2 = judVar.a;
        Object[] objArr3 = cuhVar2.c;
        long[] jArr6 = cuhVar2.a;
        int length2 = jArr6.length - 2;
        if (length2 >= 0) {
            int i15 = 0;
            while (true) {
                long j7 = jArr6[i15];
                if ((((~j7) << 7) & j7 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i16 = 8 - ((~(i15 - length2)) >>> 31);
                    for (int i17 = 0; i17 < i16; i17++) {
                        if ((j7 & j2) < j && ((juc) objArr3[(i15 << 3) + i17]) != null) {
                            throw th;
                        }
                        j7 >>= 8;
                    }
                    if (i16 != 8) {
                        break;
                    } else if (i15 == length2) {
                        break;
                    } else {
                        i15++;
                    }
                }
            }
        }
        judVar.b = -1L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        this.f = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v5, resolved type: android.os.Handler */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object, java.lang.Runnable] */
    public final void c(jcr jcrVar) {
        this.f = true;
        int i = jcrVar.c & 67108863;
        jty jtyVar = this.a;
        long[] jArr = jtyVar.a;
        int i2 = jtyVar.c;
        boolean z = false;
        int i3 = 0;
        while (true) {
            if (i3 >= jArr.length - 2 || i3 >= i2) {
                break;
            }
            int i4 = i3 + 2;
            long j = jArr[i4];
            if ((((int) j) & 67108863) == i) {
                jArr[i4] = 2305843009213693952L | j;
                break;
            }
            i3 += 3;
        }
        ?? r11 = this.d;
        boolean z2 = r11 != 0;
        long j2 = this.b.b;
        if (j2 >= 0) {
            z = z2;
        } else if (z2) {
            return;
        }
        if (this.h == j2 && z) {
            return;
        }
        if (r11 != 0) {
            ibu.a.removeCallbacks(r11);
        }
        Handler handler = ibu.a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jMax = Math.max(j2, 16 + jCurrentTimeMillis);
        this.h = jMax;
        final fdae fdaeVar = this.i;
        Runnable runnable = new Runnable() { // from class: ibt
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                Handler handler2 = ibu.a;
                fdaeVar.invoke();
            }
        };
        ibu.a.postDelayed(runnable, jMax - jCurrentTimeMillis);
        this.d = runnable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(jcr jcrVar) {
        long jI = i(jcrVar);
        if (!jub.b(jI)) {
            h(jcrVar);
            return;
        }
        jcrVar.f = jI;
        jcrVar.aB();
        hum humVarQ = jcrVar.q();
        Object[] objArr = humVarQ.a;
        int i = humVarQ.b;
        for (int i2 = 0; i2 < i; i2++) {
            jcr jcrVar2 = (jcr) objArr[i2];
            e(jcrVar2, jcrVar2.x().z, false);
        }
        c(jcrVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(jcr jcrVar, long j, boolean z) {
        char c;
        long j2;
        int i;
        long jC;
        int i2;
        char c2;
        int i3;
        long j3;
        char c3;
        int i4;
        char c4;
        long[] jArr;
        float[] fArrM;
        int iA;
        jdv jdvVarV = jcrVar.v();
        int iW = jdvVarV.w();
        int iV = jdvVarV.v();
        jcr jcrVarS = jcrVar.s();
        long j4 = jcrVar.d;
        long j5 = jcrVar.e;
        long j6 = j5 >> 32;
        long j7 = j5 & 4294967295L;
        int i5 = 1;
        if (jcrVarS != null) {
            char c5 = ' ';
            boolean z2 = jcrVarS.g;
            j2 = 4294967295L;
            long j8 = jcrVarS.d;
            boolean zB = jub.b(j8);
            i = 0;
            long jI = jcrVarS.f;
            if (!zB) {
                jer jerVarX = jcrVar.x();
                long jB = 0;
                while (true) {
                    if (jerVarX == null) {
                        jC = kjc.c(jB);
                        c = c5;
                        break;
                    }
                    jfe jfeVar = jerVarX.E;
                    jB = kjc.b(jB, jerVarX.z);
                    jerVarX = jerVarX.x;
                    if (jfeVar != null && (iA = jub.a((fArrM = jfeVar.m()))) != 3) {
                        if ((iA & 2) == 0) {
                            jC = 9223372034707292159L;
                            c = c5;
                            break;
                        }
                        jB = iju.a(fArrM, jB);
                    }
                }
            } else {
                if (z2) {
                    jI = i(jcrVarS);
                    jcrVarS.f = jI;
                    jcrVarS.aB();
                }
                i2 = !jub.b(jI) ? 1 : 0;
                jC = kjb.d(kjb.d(j8, jI), j);
                c2 = c5;
                if (i2 == 0 || !jub.b(jC)) {
                    g(jcrVar, j, z);
                }
                jcrVar.d = jC;
                jcrVar.e = (iW << c2) | (iV & j2);
                int iA2 = kjb.a(jC);
                int iB = kjb.b(jC);
                int i6 = iA2 + iW;
                int i7 = iB + iV;
                if (!z && kjb.f(jC, j4) && ((int) j6) == iW && ((int) j7) == iV) {
                    return;
                }
                int i8 = jcrVar.c;
                if (z) {
                    jcr jcrVarS2 = jcrVar.s();
                    int i9 = jcrVarS2 == null ? jcrVarS2.c : -1;
                    jty jtyVar = this.a;
                    jee jeeVar = jcrVar.v;
                    jtyVar.a(i8, iA2, iB, i6, i7, i9, jeeVar.j(1024), jeeVar.j(16));
                } else {
                    jty jtyVar2 = this.a;
                    int i10 = 67108863;
                    int i11 = i8 & 67108863;
                    long[] jArr2 = jtyVar2.a;
                    int i12 = jtyVar2.c;
                    int i13 = i;
                    while (i13 < jArr2.length - 2 && i13 < i12) {
                        int i14 = i13 + 2;
                        long j9 = jArr2[i14];
                        int i15 = i10;
                        if ((((int) j9) & i15) == i11) {
                            long j10 = jArr2[i13];
                            jArr2[i13] = (iA2 << c2) | (iB & j2);
                            jArr2[i13 + 1] = (i6 << c2) | (i7 & j2);
                            long j11 = 2305843009213693952L;
                            jArr2[i14] = j9 | 2305843009213693952L;
                            int i16 = iB - ((int) j10);
                            if (((iA2 - ((int) (j10 >> c2)) != 0 ? 1 : i) | (i16 != 0 ? 1 : i)) != 0) {
                                long j12 = -4503599560261633L;
                                long j13 = j9 & (-4503599560261633L);
                                long[] jArr3 = jtyVar2.a;
                                long[] jArr4 = jtyVar2.b;
                                int i17 = jtyVar2.c / 3;
                                long j14 = (i13 + 3) & i15;
                                char c6 = 26;
                                jArr4[i] = j13 | (j14 << 26);
                                while (i5 > 0) {
                                    i5--;
                                    long j15 = jArr4[i5];
                                    int i18 = ((int) j15) & i15;
                                    int i19 = ((int) (j15 >> c6)) & i15;
                                    char c7 = 511;
                                    int i20 = ((int) (j15 >> 52)) & 511;
                                    if (i20 == 511) {
                                        j3 = j12;
                                        i3 = i17;
                                    } else {
                                        i3 = i20 + i19;
                                        j3 = j12;
                                    }
                                    while (i19 < jArr3.length - 2 && i19 < i3) {
                                        int i21 = i19 + 3;
                                        int i22 = i19 + 2;
                                        long j16 = jArr3[i22];
                                        long j17 = j11;
                                        if ((((int) (j16 >> c6)) & i15) == i18) {
                                            long j18 = jArr3[i19];
                                            int i23 = i19 + 1;
                                            c4 = c6;
                                            jArr = jArr3;
                                            long j19 = jArr[i23];
                                            i4 = i16;
                                            jArr[i19] = ((((int) j18) + i4) & j2) | ((((int) (j18 >> c2)) + r6) << c2);
                                            jArr[i23] = ((((int) j19) + i4) & j2) | ((((int) (j19 >> c2)) + r6) << c2);
                                            jArr[i22] = j16 | j17;
                                            c3 = 511;
                                            if ((((int) (j16 >> 52)) & 511) > 0) {
                                                jArr4[i5] = (j16 & j3) | ((i21 & i15) << c4);
                                                i5++;
                                            }
                                        } else {
                                            c3 = c7;
                                            i4 = i16;
                                            c4 = c6;
                                            jArr = jArr3;
                                        }
                                        c6 = c4;
                                        i19 = i21;
                                        c7 = c3;
                                        j11 = j17;
                                        jArr3 = jArr;
                                        i16 = i4;
                                    }
                                    c6 = c6;
                                    j12 = j3;
                                    j11 = j11;
                                    jArr3 = jArr3;
                                    i16 = i16;
                                }
                            }
                        } else {
                            i13 += 3;
                            i10 = i15;
                        }
                    }
                    jcr jcrVarS22 = jcrVar.s();
                    int i92 = jcrVarS22 == null ? jcrVarS22.c : -1;
                    jty jtyVar3 = this.a;
                    jee jeeVar2 = jcrVar.v;
                    jtyVar3.a(i8, iA2, iB, i6, i7, i92, jeeVar2.j(1024), jeeVar2.j(16));
                }
                b();
                return;
            }
        } else {
            c = ' ';
            j2 = 4294967295L;
            i = 0;
            jC = j;
        }
        i2 = i;
        c2 = c;
        if (i2 == 0) {
        }
        g(jcrVar, j, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(jcr jcrVar) {
        int i = jcrVar.c & 67108863;
        jty jtyVar = this.a;
        long[] jArr = jtyVar.a;
        int i2 = jtyVar.c;
        int i3 = 0;
        while (true) {
            if (i3 >= jArr.length - 2 || i3 >= i2) {
                break;
            }
            int i4 = i3 + 2;
            if ((((int) jArr[i4]) & 67108863) == i) {
                jArr[i3] = -1;
                jArr[i3 + 1] = -1;
                jArr[i4] = 2305843009213693951L;
                break;
            }
            i3 += 3;
        }
        b();
        this.g = true;
    }

    public jua(byte[] bArr) {
        this.a = new jty();
        this.b = new jud();
        this.e = new cuu((byte[]) null);
        this.h = -1L;
        this.i = new jtz(this);
        this.j = new ihp();
    }
}
