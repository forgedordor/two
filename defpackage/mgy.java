package defpackage;

import j$.util.Objects;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mgy {
    public static final byte[] a = {0, 0, 0, 1};
    public static final float[] b = {1.0f, 1.0f, 1.0909091f, 0.90909094f, 1.4545455f, 1.2121212f, 2.1818182f, 1.8181819f, 2.909091f, 2.4242425f, 1.6363636f, 1.3636364f, 1.939394f, 1.6161616f, 1.3333334f, 1.5f, 2.0f};
    private static final Object c = new Object();
    private static int[] d = new int[10];

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int a(int i, int i2, int i3, int i4) {
        return i - ((i2 == 1 ? 2 : 1) * (i3 + i4));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int b(int i, int i2, int i3, int i4) {
        int i5 = 2;
        if (i2 != 1 && i2 != 2) {
            i5 = 1;
        }
        return i - (i5 * (i3 + i4));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int c(byte[] bArr, int i, int i2, boolean[] zArr) {
        int i3 = i2 - i;
        mee.c(i3 >= 0);
        if (i3 == 0) {
            return i2;
        }
        if (zArr[0]) {
            j(zArr);
            return i - 3;
        }
        if (i3 > 1 && zArr[1] && bArr[i] == 1) {
            j(zArr);
            return i - 2;
        }
        if (i3 > 2 && zArr[2] && bArr[i] == 0 && bArr[i + 1] == 1) {
            j(zArr);
            return i - 1;
        }
        int i4 = i2 - 1;
        int i5 = i + 2;
        while (i5 < i4) {
            byte b2 = bArr[i5];
            if ((b2 & 254) == 0) {
                int i6 = i5 - 2;
                if (bArr[i6] == 0 && bArr[i5 - 1] == 0 && b2 == 1) {
                    j(zArr);
                    return i6;
                }
                i5 = i6;
            }
            i5 += 3;
        }
        zArr[0] = i3 <= 2 ? !(i3 != 2 ? !(zArr[1] && bArr[i4] == 1) : !(zArr[2] && bArr[i2 + (-2)] == 0 && bArr[i4] == 1)) : bArr[i2 + (-3)] == 0 && bArr[i2 + (-2)] == 0 && bArr[i4] == 1;
        zArr[1] = i3 <= 1 ? zArr[2] && bArr[i4] == 0 : bArr[i2 + (-2)] == 0 && bArr[i4] == 0;
        zArr[2] = bArr[i4] == 0;
        return i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int d(mau mauVar) {
        String str = mauVar.o;
        if (Objects.equals(str, "video/avc")) {
            return 1;
        }
        return (Objects.equals(str, "video/hevc") || mbw.h(mauVar.k, "video/hevc")) ? 2 : 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int e(byte[] bArr, int i) {
        int i2;
        synchronized (c) {
            int i3 = 0;
            int i4 = 0;
            while (i3 < i) {
                while (true) {
                    try {
                        if (i3 >= i - 2) {
                            i3 = i;
                            break;
                        }
                        int i5 = i3 + 1;
                        if (bArr[i3] == 0 && bArr[i5] == 0 && bArr[i3 + 2] == 3) {
                            break;
                        }
                        i3 = i5;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (i3 < i) {
                    int[] iArr = d;
                    int length = iArr.length;
                    if (length <= i4) {
                        d = Arrays.copyOf(iArr, length + length);
                    }
                    d[i4] = i3;
                    i3 += 3;
                    i4++;
                }
            }
            i2 = i - i4;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = 0; i8 < i4; i8++) {
                int i9 = d[i8] - i6;
                System.arraycopy(bArr, i6, bArr, i7, i9);
                int i10 = i7 + i9;
                int i11 = i10 + 1;
                bArr[i10] = 0;
                i7 = i10 + 2;
                bArr[i11] = 0;
                i6 += i9 + 3;
            }
            System.arraycopy(bArr, i6, bArr, i7, i2 - i7);
        }
        return i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static mgm f(mgz mgzVar) {
        mgzVar.e();
        return new mgm(mgzVar.a(6), mgzVar.a(6), mgzVar.a(3) - 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static mgn g(mgz mgzVar, boolean z, int i, mgn mgnVar) {
        int[] iArr;
        int i2;
        boolean z2;
        int i3;
        int i4;
        boolean zH;
        int iA;
        int i5;
        int[] iArr2 = new int[6];
        if (z) {
            int iA2 = mgzVar.a(2);
            zH = mgzVar.h();
            iA = mgzVar.a(5);
            i5 = 0;
            for (int i6 = 0; i6 < 32; i6++) {
                if (mgzVar.h()) {
                    i5 |= 1 << i6;
                }
            }
            for (int i7 = 0; i7 < 6; i7++) {
                iArr2[i7] = mgzVar.a(8);
            }
            i2 = iA2;
        } else {
            if (mgnVar == null) {
                iArr = iArr2;
                i2 = 0;
                z2 = false;
                i3 = 0;
                i4 = 0;
                int iA3 = mgzVar.a(8);
                int i8 = 0;
                for (int i9 = 0; i9 < i; i9++) {
                    if (mgzVar.h()) {
                        i8 += 88;
                    }
                    if (mgzVar.h()) {
                        i8 += 8;
                    }
                }
                mgzVar.f(i8);
                if (i > 0) {
                    int i10 = 8 - i;
                    mgzVar.f(i10 + i10);
                }
                return new mgn(i2, z2, i3, i4, iArr, iA3);
            }
            int i11 = mgnVar.a;
            zH = mgnVar.b;
            iA = mgnVar.c;
            i5 = mgnVar.d;
            iArr2 = mgnVar.e;
            i2 = i11;
        }
        iArr = iArr2;
        z2 = zH;
        i3 = iA;
        i4 = i5;
        int iA32 = mgzVar.a(8);
        int i82 = 0;
        while (i9 < i) {
        }
        mgzVar.f(i82);
        if (i > 0) {
        }
        return new mgn(i2, z2, i3, i4, iArr, iA32);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v11, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r10v1, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r13v12, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r4v28, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0397  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static mgs h(byte[] bArr, int i, int i2, mgv mgvVar) {
        int i3;
        boolean z;
        int i4;
        int iB;
        int iA;
        int iB2;
        int i5;
        int i6;
        int i7;
        int iB3;
        int i8;
        int i9;
        int i10;
        int iB4;
        int i11;
        float f;
        int i12;
        int i13;
        int i14;
        int i15;
        int iB5;
        int i16;
        mgu mguVar;
        int iA2;
        int i17;
        int i18;
        int i19;
        int i20;
        mgq mgqVar;
        mgm mgmVarF = f(new mgz(bArr, i, i2));
        mgz mgzVar = new mgz(bArr, i + 2, i2);
        int i21 = 4;
        mgzVar.f(4);
        int iA3 = mgzVar.a(3);
        int i22 = mgmVarF.b;
        if (i22 == 0 || iA3 != 7) {
            i3 = iA3;
            z = false;
        } else {
            z = true;
            i3 = 7;
        }
        if (mgvVar != null) {
            ekgb ekgbVar = mgvVar.a;
            i4 = !ekgbVar.isEmpty() ? ((mgl) ekgbVar.get(Math.min(i22, ekgbVar.size() - 1))).a : 0;
        }
        mgn mgnVarG = null;
        if (!z) {
            mgzVar.e();
            mgnVarG = g(mgzVar, true, i3, null);
        } else if (mgvVar != null) {
            mgo mgoVar = mgvVar.b;
            int i23 = mgoVar.b[i4];
            ekgb ekgbVar2 = mgoVar.a;
            if (ekgbVar2.size() > i23) {
                mgnVarG = (mgn) ekgbVar2.get(i23);
            }
        }
        mgn mgnVar = mgnVarG;
        mgzVar.b();
        if (z) {
            int iA4 = mgzVar.h() ? mgzVar.a(8) : -1;
            if (mgvVar != null && (mgqVar = mgvVar.c) != null) {
                if (iA4 == -1) {
                    iA4 = mgqVar.b[i4];
                }
                if (iA4 != -1) {
                    ekgb ekgbVar3 = mgqVar.a;
                    if (ekgbVar3.size() > iA4) {
                        mgp mgpVar = (mgp) ekgbVar3.get(iA4);
                        int i24 = mgpVar.a;
                        int i25 = mgpVar.d;
                        int i26 = mgpVar.e;
                        iB2 = mgpVar.b;
                        i5 = i25;
                        i8 = i26;
                        i6 = i8;
                        iB3 = mgpVar.c;
                        i7 = i5;
                    }
                }
            }
            i8 = 0;
            i9 = 0;
            iB3 = 0;
            i7 = 0;
            i5 = 0;
            i6 = 0;
            int iB6 = mgzVar.b();
            if (z) {
                int iMax = -1;
                for (int i27 = true != mgzVar.h() ? i3 : 0; i27 <= i3; i27++) {
                    mgzVar.b();
                    iMax = Math.max(mgzVar.b(), iMax);
                    mgzVar.b();
                }
                i10 = iMax;
            } else {
                i10 = -1;
            }
            mgzVar.b();
            mgzVar.b();
            mgzVar.b();
            mgzVar.b();
            mgzVar.b();
            mgzVar.b();
            if (mgzVar.h()) {
                if (z && mgzVar.h()) {
                    mgzVar.f(6);
                } else if (mgzVar.h()) {
                    int i28 = 0;
                    while (i28 < i21) {
                        int i29 = 0;
                        while (i29 < 6) {
                            if (mgzVar.h()) {
                                int iMin = Math.min(64, 1 << ((i28 + i28) + i21));
                                if (i28 > 1) {
                                    mgzVar.c();
                                }
                                for (int i30 = 0; i30 < iMin; i30++) {
                                    mgzVar.c();
                                }
                            } else {
                                mgzVar.b();
                            }
                            i29 += i28 == 3 ? 3 : 1;
                            i21 = 4;
                        }
                        i28++;
                        i21 = 4;
                    }
                }
            }
            mgzVar.f(2);
            if (mgzVar.h()) {
                mgzVar.f(8);
                mgzVar.b();
                mgzVar.b();
                mgzVar.e();
            }
            iB4 = mgzVar.b();
            int[] iArr = new int[0];
            int[] iArrCopyOf = new int[0];
            i11 = 0;
            int i31 = -1;
            int i32 = -1;
            while (i11 < iB4) {
                if (i11 == 0 || !mgzVar.h()) {
                    i17 = iB4;
                    i18 = i4;
                    i19 = iB6;
                    int iB7 = mgzVar.b();
                    int iB8 = mgzVar.b();
                    iArr = new int[iB7];
                    int i33 = 0;
                    while (i33 < iB7) {
                        iArr[i33] = (i33 > 0 ? iArr[i33 - 1] : 0) - (mgzVar.b() + 1);
                        mgzVar.e();
                        i33++;
                    }
                    int[] iArr2 = new int[iB8];
                    int i34 = 0;
                    while (i34 < iB8) {
                        iArr2[i34] = (i34 > 0 ? iArr2[i34 - 1] : 0) + mgzVar.b() + 1;
                        mgzVar.e();
                        i34++;
                    }
                    i32 = iB8;
                    iArrCopyOf = iArr2;
                    i31 = iB7;
                } else {
                    i17 = iB4;
                    int i35 = i31 + i32;
                    boolean zH = mgzVar.h();
                    int iB9 = mgzVar.b() + 1;
                    int i36 = 1 - ((zH ? 1 : 0) + (zH ? 1 : 0));
                    int[] iArr3 = iArr;
                    int i37 = i35 + 1;
                    i18 = i4;
                    boolean[] zArr = new boolean[i37];
                    for (int i38 = 0; i38 <= i35; i38++) {
                        if (mgzVar.h()) {
                            zArr[i38] = true;
                        } else {
                            zArr[i38] = mgzVar.h();
                        }
                    }
                    int i39 = i32 - 1;
                    int[] iArr4 = new int[i37];
                    int[] iArr5 = new int[i37];
                    int i40 = 0;
                    while (true) {
                        i20 = i36 * iB9;
                        if (i39 < 0) {
                            break;
                        }
                        int i41 = iArrCopyOf[i39] + i20;
                        if (i41 < 0 && zArr[i31 + i39]) {
                            iArr4[i40] = i41;
                            i40++;
                        }
                        i39--;
                    }
                    if (i20 < 0 && zArr[i35]) {
                        iArr4[i40] = i20;
                        i40++;
                    }
                    i19 = iB6;
                    int i42 = i40;
                    for (int i43 = 0; i43 < i31; i43++) {
                        int i44 = iArr3[i43] + i20;
                        if (i44 < 0 && zArr[i43]) {
                            iArr4[i42] = i44;
                            i42++;
                        }
                    }
                    int[] iArrCopyOf2 = Arrays.copyOf(iArr4, i42);
                    int i45 = 0;
                    for (int i46 = i31 - 1; i46 >= 0; i46--) {
                        int i47 = iArr3[i46] + i20;
                        if (i47 > 0 && zArr[i46]) {
                            iArr5[i45] = i47;
                            i45++;
                        }
                    }
                    if (i20 > 0 && zArr[i35]) {
                        iArr5[i45] = i20;
                        i45++;
                    }
                    int i48 = i45;
                    for (int i49 = 0; i49 < i32; i49++) {
                        int i50 = iArrCopyOf[i49] + i20;
                        if (i50 > 0 && zArr[i31 + i49]) {
                            iArr5[i48] = i50;
                            i48++;
                        }
                    }
                    iArrCopyOf = Arrays.copyOf(iArr5, i48);
                    i31 = i42;
                    i32 = i48;
                    iArr = iArrCopyOf2;
                }
                i11++;
                iB4 = i17;
                iB6 = i19;
                i4 = i18;
            }
            int i51 = i4;
            int i52 = iB6;
            if (mgzVar.h()) {
                int iB10 = mgzVar.b();
                for (int i53 = 0; i53 < iB10; i53++) {
                    mgzVar.f(i52 + 5);
                }
            }
            mgzVar.f(2);
            float f2 = 1.0f;
            if (mgzVar.h()) {
                f = 1.0f;
                i12 = i8;
                i13 = -1;
                i14 = -1;
                i15 = -1;
            } else {
                if (mgzVar.h()) {
                    int iA5 = mgzVar.a(8);
                    if (iA5 == 255) {
                        int iA6 = mgzVar.a(16);
                        int iA7 = mgzVar.a(16);
                        if (iA6 != 0 && iA7 != 0) {
                            f2 = iA6 / iA7;
                        }
                    } else if (iA5 < 17) {
                        f2 = b[iA5];
                    } else {
                        mff.f("NalUnitUtil", a.g(iA5, "Unexpected aspect_ratio_idc value: "));
                    }
                }
                if (mgzVar.h()) {
                    mgzVar.e();
                }
                if (mgzVar.h()) {
                    mgzVar.f(3);
                    i16 = true != mgzVar.h() ? 2 : 1;
                    if (mgzVar.h()) {
                        int iA8 = mgzVar.a(8);
                        int iA9 = mgzVar.a(8);
                        mgzVar.f(8);
                        iA2 = mag.a(iA8);
                        iB5 = mag.b(iA9);
                        if (mgzVar.h()) {
                            mgzVar.b();
                            mgzVar.b();
                        }
                        mgzVar.e();
                        if (mgzVar.h()) {
                            i8 += i8;
                        }
                        i15 = iB5;
                        f = f2;
                        i14 = i16;
                        i12 = i8;
                        i13 = iA2;
                    } else {
                        iB5 = -1;
                        iA2 = -1;
                        if (mgzVar.h()) {
                        }
                        mgzVar.e();
                        if (mgzVar.h()) {
                        }
                        i15 = iB5;
                        f = f2;
                        i14 = i16;
                        i12 = i8;
                        i13 = iA2;
                    }
                } else {
                    if (mgvVar != null && (mguVar = mgvVar.d) != null) {
                        int i54 = mguVar.b[i51];
                        ekgb ekgbVar4 = mguVar.a;
                        if (ekgbVar4.size() > i54) {
                            mgt mgtVar = (mgt) ekgbVar4.get(i54);
                            int i55 = mgtVar.a;
                            int i56 = mgtVar.b;
                            iB5 = mgtVar.c;
                            iA2 = i55;
                            i16 = i56;
                            if (mgzVar.h()) {
                            }
                            mgzVar.e();
                            if (mgzVar.h()) {
                            }
                            i15 = iB5;
                            f = f2;
                            i14 = i16;
                            i12 = i8;
                            i13 = iA2;
                        }
                    }
                    iB5 = -1;
                    i16 = -1;
                    iA2 = -1;
                    if (mgzVar.h()) {
                    }
                    mgzVar.e();
                    if (mgzVar.h()) {
                    }
                    i15 = iB5;
                    f = f2;
                    i14 = i16;
                    i12 = i8;
                    i13 = iA2;
                }
            }
            return new mgs(i3, mgnVar, i9, iB3, i7, i12, i5, i6, f, i10, i13, i14, i15);
        }
        int iB11 = mgzVar.b();
        if (iB11 == 3) {
            mgzVar.e();
            iB11 = 3;
        }
        int iB12 = mgzVar.b();
        int iB13 = mgzVar.b();
        if (mgzVar.h()) {
            int iB14 = mgzVar.b();
            int iB15 = mgzVar.b();
            int iB16 = mgzVar.b();
            int iB17 = mgzVar.b();
            iB = b(iB12, iB11, iB14, iB15);
            iA = a(iB13, iB11, iB16, iB17);
        } else {
            iB = iB12;
            iA = iB13;
        }
        iB2 = mgzVar.b();
        i5 = iB12;
        i6 = iB13;
        i7 = iB;
        iB3 = mgzVar.b();
        i8 = iA;
        i9 = iB2;
        int iB62 = mgzVar.b();
        if (z) {
        }
        mgzVar.b();
        mgzVar.b();
        mgzVar.b();
        mgzVar.b();
        mgzVar.b();
        mgzVar.b();
        if (mgzVar.h()) {
        }
        mgzVar.f(2);
        if (mgzVar.h()) {
        }
        iB4 = mgzVar.b();
        int[] iArr6 = new int[0];
        int[] iArrCopyOf3 = new int[0];
        i11 = 0;
        int i312 = -1;
        int i322 = -1;
        while (i11 < iB4) {
        }
        int i512 = i4;
        int i522 = iB62;
        if (mgzVar.h()) {
        }
        mgzVar.f(2);
        float f22 = 1.0f;
        if (mgzVar.h()) {
        }
        return new mgs(i3, mgnVar, i9, iB3, i7, i12, i5, i6, f, i10, i13, i14, i15);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x015f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static mgx i(byte[] bArr, int i, int i2) {
        int iB;
        int i3;
        int i4;
        int iB2;
        int iB3;
        int i5;
        int iB4;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        float f;
        int i11;
        int iA;
        int iB5;
        int i12;
        mgz mgzVar = new mgz(bArr, i + 1, i2);
        int iA2 = mgzVar.a(8);
        int iA3 = mgzVar.a(8);
        int iA4 = mgzVar.a(8);
        int iB6 = mgzVar.b();
        if (iA2 == 100 || iA2 == 110 || iA2 == 122 || iA2 == 244 || iA2 == 44 || iA2 == 83 || iA2 == 86 || iA2 == 118 || iA2 == 128) {
            iB = mgzVar.b();
            if (iB != 3) {
                mgzVar.h();
                i3 = 3;
            } else {
                i3 = iB;
            }
            i4 = 16;
            iB2 = mgzVar.b();
            iB3 = mgzVar.b();
            mgzVar.e();
            if (mgzVar.h()) {
                int i13 = i3 != 3 ? 8 : 12;
                int i14 = 0;
                while (i14 < i13) {
                    if (mgzVar.h()) {
                        int i15 = i14 < 6 ? 16 : 64;
                        int iC = 8;
                        int i16 = 8;
                        for (int i17 = 0; i17 < i15; i17++) {
                            if (iC != 0) {
                                iC = ((i16 + mgzVar.c()) + 256) % 256;
                            }
                            if (iC != 0) {
                                i16 = iC;
                            }
                        }
                    }
                    i14++;
                }
            }
        } else if (iA2 == 138) {
            iA2 = 138;
            iB = mgzVar.b();
            if (iB != 3) {
            }
            i4 = 16;
            iB2 = mgzVar.b();
            iB3 = mgzVar.b();
            mgzVar.e();
            if (mgzVar.h()) {
            }
        } else {
            iB = 1;
            i4 = 16;
            iB2 = 0;
            iB3 = 0;
        }
        mgzVar.b();
        int iB7 = mgzVar.b();
        if (iB7 == 0) {
            mgzVar.b();
        } else if (iB7 == 1) {
            mgzVar.h();
            mgzVar.c();
            mgzVar.c();
            long jB = mgzVar.b();
            for (int i18 = 0; i18 < jB; i18++) {
                mgzVar.b();
            }
        }
        mgzVar.b();
        mgzVar.e();
        int iB8 = mgzVar.b() + 1;
        int iB9 = mgzVar.b() + 1;
        boolean zH = mgzVar.h();
        int i19 = 2 - (zH ? 1 : 0);
        if (!zH) {
            mgzVar.e();
        }
        mgzVar.e();
        int i20 = iB8 * 16;
        int i21 = iB9 * i19 * 16;
        if (mgzVar.h()) {
            int iB10 = mgzVar.b();
            int iB11 = mgzVar.b();
            int iB12 = mgzVar.b();
            int iB13 = mgzVar.b();
            if (iB == 0) {
                i12 = 1;
            } else {
                i12 = iB == 3 ? 1 : 2;
                i19 *= iB == 1 ? 2 : 1;
            }
            i20 -= (iB10 + iB11) * i12;
            i21 -= (iB12 + iB13) * i19;
        }
        int i22 = i20;
        if (iA2 == 44 || iA2 == 86 || iA2 == 100 || iA2 == 110 || iA2 == 122) {
            i5 = iA2;
        } else {
            if (iA2 != 244) {
                iB4 = i4;
                i6 = iA2;
                float f2 = 1.0f;
                int i23 = -1;
                if (mgzVar.h()) {
                    i7 = i21;
                    i8 = -1;
                    i9 = -1;
                    i10 = iB2;
                    f = 1.0f;
                    i11 = -1;
                } else {
                    if (mgzVar.h()) {
                        int iA5 = mgzVar.a(8);
                        if (iA5 == 255) {
                            int i24 = i4;
                            int iA6 = mgzVar.a(i24);
                            int iA7 = mgzVar.a(i24);
                            if (iA6 != 0 && iA7 != 0) {
                                f2 = iA6 / iA7;
                            }
                        } else if (iA5 < 17) {
                            f2 = b[iA5];
                        } else {
                            mff.f("NalUnitUtil", a.g(iA5, "Unexpected aspect_ratio_idc value: "));
                        }
                    }
                    if (mgzVar.h()) {
                        mgzVar.e();
                    }
                    if (mgzVar.h()) {
                        mgzVar.f(3);
                        int i25 = true != mgzVar.h() ? 2 : 1;
                        if (mgzVar.h()) {
                            int iA8 = mgzVar.a(8);
                            int iA9 = mgzVar.a(8);
                            mgzVar.f(8);
                            iA = mag.a(iA8);
                            iB5 = mag.b(iA9);
                        } else {
                            iA = -1;
                            iB5 = -1;
                        }
                        i23 = i25;
                    } else {
                        iA = -1;
                        iB5 = -1;
                    }
                    if (mgzVar.h()) {
                        mgzVar.b();
                        mgzVar.b();
                    }
                    if (mgzVar.h()) {
                        mgzVar.f(65);
                    }
                    boolean zH2 = mgzVar.h();
                    if (zH2) {
                        m(mgzVar);
                    }
                    boolean zH3 = mgzVar.h();
                    if (zH3) {
                        m(mgzVar);
                    }
                    if (zH2 || zH3) {
                        mgzVar.e();
                    }
                    mgzVar.e();
                    if (mgzVar.h()) {
                        mgzVar.e();
                        mgzVar.b();
                        mgzVar.b();
                        mgzVar.b();
                        mgzVar.b();
                        iB4 = mgzVar.b();
                        mgzVar.b();
                    }
                    i8 = iA;
                    i9 = i23;
                    i10 = iB2;
                    f = f2;
                    i11 = iB5;
                    i7 = i21;
                }
                return new mgx(i6, iA3, iA4, iB6, i22, i7, f, i10, iB3, i8, i9, i11, iB4);
            }
            i5 = 244;
        }
        if ((iA3 & 16) != 0) {
            i6 = i5;
            iB4 = 0;
        } else {
            iB4 = i4;
            i6 = i5;
        }
        float f22 = 1.0f;
        int i232 = -1;
        if (mgzVar.h()) {
        }
        return new mgx(i6, iA3, iA4, iB6, i22, i7, f, i10, iB3, i8, i9, i11, iB4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void j(boolean[] zArr) {
        zArr[0] = false;
        zArr[1] = false;
        zArr[2] = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean k(byte[] bArr, int i, mau mauVar) {
        String str = mauVar.o;
        if (Objects.equals(str, "video/avc")) {
            byte b2 = bArr[4];
            if (((b2 & 96) >> 5) != 0) {
                return true;
            }
            int i2 = b2 & 31;
            return (i2 == 1 || i2 == 9 || i2 == 14) ? false : true;
        }
        if (Objects.equals(str, "video/hevc")) {
            mgm mgmVarF = f(new mgz(bArr, 4, i + 4));
            int i3 = mgmVarF.a;
            if (i3 == 35) {
                return false;
            }
            if (i3 <= 14 && i3 % 2 == 0 && mgmVarF.c == mauVar.F - 1) {
                return false;
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static mgw l(byte[] bArr, int i) {
        mgz mgzVar = new mgz(bArr, 4, i);
        int iB = mgzVar.b();
        mgzVar.b();
        mgzVar.e();
        mgzVar.h();
        return new mgw(iB);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void m(mgz mgzVar) {
        int iB = mgzVar.b() + 1;
        mgzVar.f(8);
        for (int i = 0; i < iB; i++) {
            mgzVar.b();
            mgzVar.b();
            mgzVar.e();
        }
        mgzVar.f(20);
    }
}
