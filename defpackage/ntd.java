package defpackage;

import android.util.Pair;
import com.android.vcard.VCardConfig;
import j$.util.Objects;
import java.math.RoundingMode;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ntd {
    public static final /* synthetic */ int a = 0;
    private static final byte[] b = mgb.af("OpusHead");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int a(int i) {
        return i & 16777215;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int b(int i) {
        return (i >> 24) & 255;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int c(mfr mfrVar) {
        mfrVar.K(16);
        return mfrVar.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static mbt d(mfr mfrVar) {
        short sC = mfrVar.C();
        mfrVar.L(2);
        String strY = mfrVar.y(sC);
        int iMax = Math.max(strY.lastIndexOf(43), strY.lastIndexOf(45));
        try {
            return new mbt(new mgj(Float.parseFloat(strY.substring(0, iMax)), Float.parseFloat(strY.substring(iMax, strY.length() - 1))));
        } catch (IndexOutOfBoundsException | NumberFormatException unused) {
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static mgk e(mfr mfrVar) {
        long jQ;
        long jQ2;
        mfrVar.K(8);
        if (b(mfrVar.e()) == 0) {
            jQ = mfrVar.r();
            jQ2 = mfrVar.r();
        } else {
            jQ = mfrVar.q();
            jQ2 = mfrVar.q();
        }
        return new mgk(jQ, jQ2, mfrVar.r());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r30v18, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x03b3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ntz f(ntw ntwVar, mgg mggVar, nof nofVar) throws mby {
        nsx ntbVar;
        boolean z;
        int iM;
        int iM2;
        int i;
        int iM3;
        int i2;
        int i3;
        long[] jArr;
        int[] iArr;
        int[] iArr2;
        long j;
        long j2;
        long[] jArr2;
        long j3;
        long[] jArr3;
        boolean z2;
        int[] iArr3;
        ntw ntwVar2;
        int[] iArr4;
        int i4;
        int i5;
        int length;
        long[] jArr4;
        long[] jArrCopyOf;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        long j4;
        long[] jArr5;
        int i14;
        int i15;
        ntw ntwVarA = ntwVar;
        mgh mghVarB = mggVar.b(1937011578);
        if (mghVarB != null) {
            ntbVar = new nta(mghVarB, ntwVarA.g);
        } else {
            mgh mghVarB2 = mggVar.b(1937013298);
            if (mghVarB2 == null) {
                throw new mby("Track has no sample table size information", null, true, 1);
            }
            ntbVar = new ntb(mghVarB2);
        }
        int iB = ntbVar.b();
        if (iB == 0) {
            return new ntz(ntwVarA, new long[0], new int[0], 0, new long[0], new int[0], 0L);
        }
        if (ntwVarA.b == 2) {
            long j5 = ntwVarA.f;
            if (j5 > 0) {
                mat matVar = new mat(ntwVarA.g);
                matVar.x = iB / (j5 / 1000000.0f);
                ntwVarA = ntwVarA.a(new mau(matVar));
            }
        }
        mgh mghVarB3 = mggVar.b(1937007471);
        if (mghVarB3 == null) {
            mghVarB3 = mggVar.b(1668232756);
            mee.f(mghVarB3);
            z = true;
        } else {
            z = false;
        }
        mgh mghVarB4 = mggVar.b(1937011555);
        mee.f(mghVarB4);
        mgh mghVarB5 = mggVar.b(1937011827);
        mee.f(mghVarB5);
        mgh mghVarB6 = mggVar.b(1937011571);
        mfr mfrVar = mghVarB6 != null ? mghVarB6.a : null;
        mgh mghVarB7 = mggVar.b(1668576371);
        mfr mfrVar2 = mghVarB7 != null ? mghVarB7.a : null;
        mfr mfrVar3 = mghVarB5.a;
        nsu nsuVar = new nsu(mghVarB4.a, mghVarB3.a, z);
        mfrVar3.K(12);
        int iM4 = mfrVar3.m() - 1;
        int iM5 = mfrVar3.m();
        int iM6 = mfrVar3.m();
        if (mfrVar2 != null) {
            mfrVar2.K(12);
            iM = mfrVar2.m();
        } else {
            iM = 0;
        }
        if (mfrVar != null) {
            mfrVar.K(12);
            iM2 = mfrVar.m();
            if (iM2 > 0) {
                iM3 = mfrVar.m() - 1;
                i = 0;
            } else {
                i = 0;
                iM3 = -1;
                mfrVar = null;
            }
        } else {
            iM2 = 0;
            i = 0;
            iM3 = -1;
        }
        int iA = ntbVar.a();
        mau mauVar = ntwVarA.g;
        if (iA != -1) {
            String str = mauVar.o;
            i2 = 1;
            if (("audio/raw".equals(str) || "audio/g711-mlaw".equals(str) || "audio/g711-alaw".equals(str)) && iM4 == 0) {
                if (iM == 0 && iM2 == 0) {
                    int i16 = nsuVar.a;
                    long[] jArr6 = new long[i16];
                    int[] iArr5 = new int[i16];
                    while (nsuVar.a()) {
                        int i17 = nsuVar.b;
                        jArr6[i17] = nsuVar.d;
                        iArr5[i17] = nsuVar.c;
                    }
                    long j6 = iM6;
                    int i18 = 8192 / iA;
                    int i19 = i;
                    int iC = i19;
                    while (i19 < i16) {
                        iC += mgb.c(iArr5[i19], i18);
                        i19++;
                    }
                    long[] jArr7 = new long[iC];
                    iArr = new int[iC];
                    long[] jArr8 = new long[iC];
                    iArr2 = new int[iC];
                    int i20 = i;
                    int i21 = i20;
                    int i22 = i21;
                    int i23 = i22;
                    int i24 = i23;
                    while (i22 < i16) {
                        int i25 = iArr5[i22];
                        long j7 = jArr6[i22];
                        int i26 = i24;
                        int i27 = i16;
                        int iMax = i23;
                        int i28 = i26;
                        int i29 = i21;
                        int i30 = i25;
                        while (i30 > 0) {
                            int iMin = Math.min(i18, i30);
                            jArr7[i28] = j7;
                            int i31 = i18;
                            int i32 = iA * iMin;
                            iArr[i28] = i32;
                            i29 += i32;
                            iMax = Math.max(iMax, i32);
                            jArr8[i28] = i20 * j6;
                            iArr2[i28] = 1;
                            j7 += iArr[i28];
                            i20 += iMin;
                            i30 -= iMin;
                            i28++;
                            i18 = i31;
                            iArr5 = iArr5;
                        }
                        int i33 = i18;
                        i22++;
                        int i34 = i28;
                        i23 = iMax;
                        i16 = i27;
                        i24 = i34;
                        i21 = i29;
                        i18 = i33;
                    }
                    j = j6 * i20;
                    j2 = i21;
                    jArr = jArr7;
                    jArr2 = jArr8;
                    i3 = i23;
                } else {
                    iM4 = i;
                }
            }
            int[] iArr6 = iArr2;
            int[] iArr7 = iArr;
            j3 = ntwVarA.f;
            if (j3 > 0) {
                long jZ = mgb.z(j2 * 8, 1000000L, j3, RoundingMode.HALF_DOWN);
                if (jZ > 0 && jZ < 2147483647L) {
                    mat matVar2 = new mat(mauVar);
                    matVar2.h = (int) jZ;
                    ntwVarA = ntwVarA.a(new mau(matVar2));
                }
            }
            long j8 = ntwVarA.c;
            long jY = mgb.y(j, 1000000L, j8);
            jArr3 = ntwVarA.i;
            if (jArr3 != null) {
                mgb.ao(jArr2, j8);
                return new ntz(ntwVarA, jArr, iArr7, i3, jArr2, iArr6, jY);
            }
            long[] jArr9 = jArr2;
            int length2 = jArr3.length;
            int i35 = 1;
            if (length2 == 1) {
                if (ntwVarA.b == 1 && (length = jArr9.length) >= 2) {
                    long[] jArr10 = ntwVarA.j;
                    mee.f(jArr10);
                    long j9 = jArr10[i];
                    long j10 = jArr3[i];
                    long j11 = ntwVarA.d;
                    long jY2 = mgb.y(j10, j8, j11);
                    j8 = j8;
                    long j12 = j9 + jY2;
                    int i36 = length - 1;
                    int i37 = i;
                    int iD = mgb.d(4, i37, i36);
                    int iD2 = mgb.d(length - 4, i37, i36);
                    long j13 = jArr9[i37];
                    if (j13 <= j9 && j9 < jArr9[iD] && jArr9[iD2] < j12 && j12 <= j) {
                        long j14 = ntwVarA.g.H;
                        long jY3 = mgb.y(j9 - j13, j14, j8);
                        long jY4 = mgb.y(j - j12, j14, j8);
                        if (jY3 != 0) {
                            if (jY3 <= 2147483647L && jY4 <= 2147483647L) {
                                nofVar.a = (int) jY3;
                                nofVar.b = (int) jY4;
                                mgb.ao(jArr9, j8);
                                return new ntz(ntwVarA, jArr, iArr7, i3, jArr9, iArr6, mgb.y(jArr3[0], 1000000L, j11));
                            }
                        } else if (jY4 != 0) {
                            jY3 = 0;
                            if (jY3 <= 2147483647L) {
                                nofVar.a = (int) jY3;
                                nofVar.b = (int) jY4;
                                mgb.ao(jArr9, j8);
                                return new ntz(ntwVarA, jArr, iArr7, i3, jArr9, iArr6, mgb.y(jArr3[0], 1000000L, j11));
                            }
                        }
                    }
                }
                length2 = 1;
                i35 = 1;
            }
            if (length2 == i35 && jArr3[0] == 0) {
                long[] jArr11 = ntwVarA.j;
                mee.f(jArr11);
                long j15 = jArr11[0];
                for (int i38 = 0; i38 < jArr9.length; i38++) {
                    jArr9[i38] = mgb.y(jArr9[i38] - j15, 1000000L, j8);
                }
                return new ntz(ntwVarA, jArr, iArr7, i3, jArr9, iArr6, mgb.y(j - j15, 1000000L, j8));
            }
            long[] jArr12 = jArr;
            int[] iArr8 = iArr7;
            int[] iArr9 = iArr6;
            int i39 = ntwVarA.b;
            boolean z3 = i39 == 1;
            long[] jArr13 = ntwVarA.j;
            int[] iArr10 = new int[length2];
            int[] iArr11 = new int[length2];
            mee.f(jArr13);
            int i40 = 0;
            int i41 = 0;
            int i42 = 0;
            boolean z4 = false;
            while (i41 < jArr3.length) {
                int[] iArr12 = iArr9;
                int[] iArr13 = iArr8;
                long j16 = jArr13[i41];
                if (j16 != -1) {
                    long j17 = jArr3[i41];
                    int i43 = i41;
                    int i44 = i42;
                    long j18 = j8;
                    ntwVar2 = ntwVarA;
                    i4 = i43;
                    iArr4 = iArr10;
                    long jY5 = mgb.y(j17, j18, ntwVarA.d);
                    j8 = j18;
                    int i45 = 1;
                    iArr4[i4] = mgb.al(jArr9, j16, true);
                    long j19 = j16 + jY5;
                    iArr11[i4] = mgb.ak(jArr9, j19, z3);
                    int i46 = iArr4[i4];
                    while (true) {
                        i5 = iArr4[i4];
                        if (i5 < 0 || (iArr12[i5] & i45) != 0) {
                            break;
                        }
                        iArr4[i4] = i5 - 1;
                        i45 = 1;
                    }
                    if (i5 < 0) {
                        iArr4[i4] = i46;
                        while (true) {
                            i5 = iArr4[i4];
                            if (i5 >= iArr11[i4] || (iArr12[i5] & 1) != 0) {
                                break;
                            }
                            iArr4[i4] = i5 + 1;
                        }
                    }
                    if (i39 == 2 && i5 != iArr11[i4]) {
                        while (true) {
                            int i47 = iArr11[i4];
                            if (i47 >= jArr9.length - 1) {
                                break;
                            }
                            int i48 = i47 + 1;
                            if (jArr9[i48] > j19) {
                                break;
                            }
                            iArr11[i4] = i48;
                        }
                    }
                    int i49 = iArr11[i4];
                    int i50 = iArr4[i4];
                    i42 = (i49 - i50) + i44;
                    z4 |= i40 != i50;
                    i40 = i49;
                } else {
                    ntwVar2 = ntwVarA;
                    iArr4 = iArr10;
                    i4 = i41;
                }
                i41 = i4 + 1;
                iArr10 = iArr4;
                iArr8 = iArr13;
                ntwVarA = ntwVar2;
                iArr9 = iArr12;
            }
            ntw ntwVar3 = ntwVarA;
            int[] iArr14 = iArr10;
            int i51 = i42;
            int[] iArr15 = iArr9;
            int[] iArr16 = iArr8;
            boolean z5 = z4 | (i51 != iB);
            long[] jArr14 = z5 ? new long[i51] : jArr12;
            int[] iArr17 = z5 ? new int[i51] : iArr16;
            if (true == z5) {
                i3 = 0;
            }
            int[] iArr18 = z5 ? new int[i51] : iArr15;
            long[] jArr15 = new long[i51];
            long j20 = 0;
            int i52 = 0;
            boolean z6 = false;
            int i53 = 0;
            int i54 = i3;
            while (i53 < jArr3.length) {
                long j21 = jArr13[i53];
                int i55 = iArr14[i53];
                int i56 = iArr11[i53];
                if (z5) {
                    int i57 = i56 - i55;
                    System.arraycopy(jArr12, i55, jArr14, i52, i57);
                    z2 = z6;
                    System.arraycopy(iArr16, i55, iArr17, i52, i57);
                    iArr3 = iArr15;
                    System.arraycopy(iArr3, i55, iArr18, i52, i57);
                } else {
                    z2 = z6;
                    iArr3 = iArr15;
                }
                boolean z7 = z2;
                int i58 = i52;
                int i59 = i55;
                while (i59 < i56) {
                    boolean z8 = z5;
                    long[] jArr16 = jArr15;
                    ntw ntwVar4 = ntwVar3;
                    long jY6 = mgb.y(j20, 1000000L, ntwVar4.d);
                    int[] iArr19 = iArr3;
                    int i60 = i54;
                    int i61 = i59;
                    long jY7 = mgb.y(jArr9[i59] - j21, 1000000L, j8);
                    z7 = (!(jY7 >= 0)) | z7;
                    jArr16[i58] = jY6 + jY7;
                    i54 = (!z8 || iArr17[i58] <= i60) ? i60 : iArr16[i61];
                    i58++;
                    i59 = i61 + 1;
                    z5 = z8;
                    ntwVar3 = ntwVar4;
                    jArr15 = jArr16;
                    iArr3 = iArr19;
                }
                iArr15 = iArr3;
                j20 += jArr3[i53];
                i53++;
                i52 = i58;
                z6 = z7;
                jArr15 = jArr15;
                z5 = z5;
            }
            long[] jArr17 = jArr15;
            boolean z9 = z6;
            ntw ntwVarA2 = ntwVar3;
            long jY8 = mgb.y(j20, 1000000L, ntwVarA2.d);
            if (z9) {
                mat matVar3 = new mat(ntwVarA2.g);
                matVar3.s = true;
                ntwVarA2 = ntwVarA2.a(new mau(matVar3));
            }
            return new ntz(ntwVarA2, jArr14, iArr17, i54, jArr17, iArr18, jY8);
        }
        i2 = 1;
        long[] jArr18 = new long[iB];
        int[] iArr20 = new int[iB];
        long[] jArr19 = new long[iB];
        mfr mfrVar4 = mfrVar2;
        int[] iArrCopyOf = new int[iB];
        nsx nsxVar = ntbVar;
        int i62 = iM2;
        int i63 = iM4;
        int i64 = iM5;
        long j22 = 0;
        long j23 = 0;
        int iM7 = iM3;
        int i65 = iM;
        int i66 = i;
        int iE = i66;
        int i67 = iE;
        int i68 = i67;
        int iM8 = i68;
        long j24 = 0;
        while (true) {
            if (i66 >= iB) {
                jArr4 = jArr18;
                jArrCopyOf = jArr19;
                iArr = iArr20;
                break;
            }
            long j25 = j22;
            int i69 = i2;
            while (true) {
                if (i68 != 0) {
                    i14 = i68;
                    i15 = i69;
                    break;
                }
                boolean zA = nsuVar.a();
                if (zA == 0) {
                    i14 = i;
                    i15 = zA;
                    break;
                }
                j25 = nsuVar.d;
                i68 = nsuVar.c;
                iB = iB;
                i69 = zA;
            }
            int i70 = iB;
            if (i15 == 0) {
                mff.f("BoxParsers", "Unexpected end of chunk data");
                long[] jArrCopyOf2 = Arrays.copyOf(jArr18, i66);
                int[] iArrCopyOf2 = Arrays.copyOf(iArr20, i66);
                jArrCopyOf = Arrays.copyOf(jArr19, i66);
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i66);
                jArr4 = jArrCopyOf2;
                iArr = iArrCopyOf2;
                iB = i66;
                break;
            }
            if (mfrVar4 != null) {
                while (true) {
                    if (iM8 != 0) {
                        break;
                    }
                    if (i65 <= 0) {
                        iM8 = i;
                        break;
                    }
                    i65--;
                    iM8 = mfrVar4.m();
                    iE = mfrVar4.e();
                }
                iM8--;
            }
            jArr18[i66] = j25;
            int iC2 = nsxVar.c();
            iArr20[i66] = iC2;
            long[] jArr20 = jArr18;
            int[] iArr21 = iArr20;
            j24 += iC2;
            if (iC2 > i67) {
                i67 = iC2;
            }
            jArr19[i66] = j23 + iE;
            iArrCopyOf[i66] = mfrVar == null ? i2 : i;
            if (i66 == iM7) {
                iArrCopyOf[i66] = i2;
                i62--;
                if (i62 > 0) {
                    mee.f(mfrVar);
                    iM7 = mfrVar.m() - 1;
                }
            }
            j23 += iM6;
            i64--;
            if (i64 == 0) {
                if (i63 > 0) {
                    int iM9 = mfrVar3.m();
                    iM6 = mfrVar3.e();
                    i63--;
                    i64 = iM9;
                } else {
                    i64 = i;
                }
            }
            long j26 = j25 + iArr21[i66];
            i68 = i14 - 1;
            i66++;
            iB = i70;
            jArr18 = jArr20;
            j22 = j26;
            iArr20 = iArr21;
        }
        iArr2 = iArrCopyOf;
        long j27 = j23 + iE;
        if (mfrVar4 != null) {
            while (i65 > 0) {
                if (mfrVar4.m() != 0) {
                    i6 = i;
                    break;
                }
                mfrVar4.e();
                i65--;
            }
            i6 = i2;
            if (i62 == 0) {
                i7 = i6;
                i8 = iB;
                i9 = i68;
                i10 = i62;
            } else if (i64 == 0) {
                if (i68 != 0) {
                    i7 = i6;
                    i8 = iB;
                    i10 = i;
                    i13 = i10;
                    i9 = i68;
                } else if (i63 != 0) {
                    i7 = i6;
                    i8 = iB;
                    i10 = i;
                    i13 = i10;
                    i9 = i13;
                } else if (iM8 != 0) {
                    i7 = i6;
                    i8 = iB;
                    i10 = i;
                    i13 = i10;
                    i9 = i13;
                    i11 = i9;
                    i12 = iM8;
                    int i71 = ntwVarA.a;
                    jArr5 = jArrCopyOf;
                    j4 = j27;
                    StringBuilder sb = new StringBuilder("Inconsistent stbl box for track ");
                    sb.append(i71);
                    sb.append(": remainingSynchronizationSamples ");
                    sb.append(i10);
                    sb.append(", remainingSamplesAtTimestampDelta ");
                    sb.append(i13);
                    sb.append(", remainingSamplesInChunk ");
                    sb.append(i9);
                    sb.append(", remainingTimestampDeltaChanges ");
                    sb.append(i11);
                    sb.append(", remainingSamplesAtTimestampOffset ");
                    sb.append(i12);
                    sb.append(i2 != i7 ? ", ctts invalid" : "");
                    mff.f("BoxParsers", sb.toString());
                    iB = i8;
                    i3 = i67;
                    j2 = j24;
                    jArr2 = jArr5;
                    j = j4;
                    jArr = jArr4;
                } else if (i6 == 0) {
                    i8 = iB;
                    i10 = i;
                    i13 = i10;
                    i9 = i13;
                    i11 = i9;
                    i12 = i11;
                    i7 = i12;
                    int i712 = ntwVarA.a;
                    jArr5 = jArrCopyOf;
                    j4 = j27;
                    StringBuilder sb2 = new StringBuilder("Inconsistent stbl box for track ");
                    sb2.append(i712);
                    sb2.append(": remainingSynchronizationSamples ");
                    sb2.append(i10);
                    sb2.append(", remainingSamplesAtTimestampDelta ");
                    sb2.append(i13);
                    sb2.append(", remainingSamplesInChunk ");
                    sb2.append(i9);
                    sb2.append(", remainingTimestampDeltaChanges ");
                    sb2.append(i11);
                    sb2.append(", remainingSamplesAtTimestampOffset ");
                    sb2.append(i12);
                    sb2.append(i2 != i7 ? ", ctts invalid" : "");
                    mff.f("BoxParsers", sb2.toString());
                    iB = i8;
                    i3 = i67;
                    j2 = j24;
                    jArr2 = jArr5;
                    j = j4;
                    jArr = jArr4;
                } else {
                    i8 = iB;
                    jArr5 = jArrCopyOf;
                    j4 = j27;
                    iB = i8;
                    i3 = i67;
                    j2 = j24;
                    jArr2 = jArr5;
                    j = j4;
                    jArr = jArr4;
                }
                i11 = i63;
                i12 = iM8;
                int i7122 = ntwVarA.a;
                jArr5 = jArrCopyOf;
                j4 = j27;
                StringBuilder sb22 = new StringBuilder("Inconsistent stbl box for track ");
                sb22.append(i7122);
                sb22.append(": remainingSynchronizationSamples ");
                sb22.append(i10);
                sb22.append(", remainingSamplesAtTimestampDelta ");
                sb22.append(i13);
                sb22.append(", remainingSamplesInChunk ");
                sb22.append(i9);
                sb22.append(", remainingTimestampDeltaChanges ");
                sb22.append(i11);
                sb22.append(", remainingSamplesAtTimestampOffset ");
                sb22.append(i12);
                sb22.append(i2 != i7 ? ", ctts invalid" : "");
                mff.f("BoxParsers", sb22.toString());
                iB = i8;
                i3 = i67;
                j2 = j24;
                jArr2 = jArr5;
                j = j4;
                jArr = jArr4;
            } else {
                i7 = i6;
                i8 = iB;
                i10 = i;
                i9 = i68;
            }
            i11 = i63;
            i12 = iM8;
            i13 = i64;
            int i71222 = ntwVarA.a;
            jArr5 = jArrCopyOf;
            j4 = j27;
            StringBuilder sb222 = new StringBuilder("Inconsistent stbl box for track ");
            sb222.append(i71222);
            sb222.append(": remainingSynchronizationSamples ");
            sb222.append(i10);
            sb222.append(", remainingSamplesAtTimestampDelta ");
            sb222.append(i13);
            sb222.append(", remainingSamplesInChunk ");
            sb222.append(i9);
            sb222.append(", remainingTimestampDeltaChanges ");
            sb222.append(i11);
            sb222.append(", remainingSamplesAtTimestampOffset ");
            sb222.append(i12);
            sb222.append(i2 != i7 ? ", ctts invalid" : "");
            mff.f("BoxParsers", sb222.toString());
            iB = i8;
            i3 = i67;
            j2 = j24;
            jArr2 = jArr5;
            j = j4;
            jArr = jArr4;
        } else {
            i6 = i2;
            if (i62 == 0) {
            }
            i11 = i63;
            i12 = iM8;
            i13 = i64;
            int i712222 = ntwVarA.a;
            jArr5 = jArrCopyOf;
            j4 = j27;
            StringBuilder sb2222 = new StringBuilder("Inconsistent stbl box for track ");
            sb2222.append(i712222);
            sb2222.append(": remainingSynchronizationSamples ");
            sb2222.append(i10);
            sb2222.append(", remainingSamplesAtTimestampDelta ");
            sb2222.append(i13);
            sb2222.append(", remainingSamplesInChunk ");
            sb2222.append(i9);
            sb2222.append(", remainingTimestampDeltaChanges ");
            sb2222.append(i11);
            sb2222.append(", remainingSamplesAtTimestampOffset ");
            sb2222.append(i12);
            sb2222.append(i2 != i7 ? ", ctts invalid" : "");
            mff.f("BoxParsers", sb2222.toString());
            iB = i8;
            i3 = i67;
            j2 = j24;
            jArr2 = jArr5;
            j = j4;
            jArr = jArr4;
        }
        int[] iArr62 = iArr2;
        int[] iArr72 = iArr;
        j3 = ntwVarA.f;
        if (j3 > 0) {
        }
        long j82 = ntwVarA.c;
        long jY9 = mgb.y(j, 1000000L, j82);
        jArr3 = ntwVarA.i;
        if (jArr3 != null) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v109, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r5v24, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r5v25, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x0b10  */
    /* JADX WARN: Removed duplicated region for block: B:544:0x0b12  */
    /* JADX WARN: Removed duplicated region for block: B:600:0x0cdc  */
    /* JADX WARN: Removed duplicated region for block: B:601:0x0ce0  */
    /* JADX WARN: Removed duplicated region for block: B:611:0x0d3f  */
    /* JADX WARN: Removed duplicated region for block: B:612:0x0d69  */
    /* JADX WARN: Removed duplicated region for block: B:619:0x0d74 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:627:0x01cd A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static List g(mgg mggVar, nof nofVar, long j, mao maoVar, boolean z, boolean z2, ejvr ejvrVar) {
        int i;
        long jY;
        long jR;
        int i2;
        int i3;
        long j2;
        long j3;
        long jY2;
        int iB;
        int i4;
        int i5;
        char c;
        int i6;
        String str;
        mgh mghVarB;
        ArrayList arrayList;
        int i7;
        mgg mggVar2;
        long[] jArr;
        long[] jArr2;
        mau mauVar;
        ejvr ejvrVar2;
        ntw ntwVar;
        Pair pairCreate;
        int i8;
        int i9;
        int i10;
        int i11;
        ArrayList arrayList2;
        int i12;
        mao maoVar2;
        String str2;
        int i13;
        mgg mggVar3;
        int i14;
        char c2;
        int i15;
        int i16;
        String str3;
        int i17;
        int i18;
        boolean z3;
        int i19;
        String str4;
        int i20;
        int i21;
        nsz nszVar;
        int i22;
        mgv mgvVar;
        int i23;
        ekgb ekgbVarG;
        boolean z4;
        int i24;
        boolean z5;
        int i25;
        String str5;
        boolean z6;
        ekgb ekgbVarG2;
        boolean z7;
        boolean z8;
        mao maoVarB;
        String str6;
        mfr mfrVar;
        long j4;
        String str7;
        ekgb ekgbVar;
        ntw ntwVar2;
        ArrayList arrayList3;
        mgg mggVar4 = mggVar;
        ArrayList arrayList4 = new ArrayList();
        int i26 = 0;
        while (true) {
            List list = mggVar4.c;
            if (i26 >= list.size()) {
                return arrayList4;
            }
            mgg mggVar5 = (mgg) list.get(i26);
            if (mggVar5.d != 1953653099) {
                arrayList3 = arrayList4;
                i7 = i26;
            } else {
                mgh mghVarB2 = mggVar4.b(1836476516);
                mee.f(mghVarB2);
                mgg mggVarA = mggVar5.a(1835297121);
                mee.f(mggVarA);
                mgh mghVarB3 = mggVarA.b(1751411826);
                mee.f(mghVarB3);
                int iC = c(mghVarB3.a);
                int i27 = iC == 1936684398 ? 1 : iC == 1986618469 ? 2 : (iC == 1952807028 || iC == 1935832172 || iC == 1937072756 || iC == 1668047728) ? 3 : iC == 1835365473 ? 5 : -1;
                if (i27 == -1) {
                    ejvrVar2 = ejvrVar;
                    arrayList = arrayList4;
                    i7 = i26;
                    mggVar2 = mggVar5;
                } else {
                    mgh mghVarB4 = mggVar5.b(1953196132);
                    mee.f(mghVarB4);
                    mfr mfrVar2 = mghVarB4.a;
                    mfrVar2.K(8);
                    int iB2 = b(mfrVar2.e());
                    mfrVar2.L(iB2 == 0 ? 8 : 16);
                    int iE = mfrVar2.e();
                    mfrVar2.L(4);
                    int i28 = mfrVar2.b;
                    int i29 = 0;
                    int i30 = 1;
                    while (true) {
                        int i31 = iB2 == 0 ? 4 : 8;
                        i = 0;
                        jY = -9223372036854775807L;
                        if (i29 >= i31) {
                            mfrVar2.L(i31);
                            break;
                        }
                        if (mfrVar2.a[i28 + i29] != -1) {
                            jR = iB2 == 0 ? mfrVar2.r() : mfrVar2.s();
                            if (jR == 0) {
                                break;
                            }
                        } else {
                            i29++;
                        }
                    }
                    jR = -9223372036854775807L;
                    mfrVar2.L(10);
                    int iN = mfrVar2.n();
                    mfrVar2.L(4);
                    int iE2 = mfrVar2.e();
                    int iE3 = mfrVar2.e();
                    mfrVar2.L(4);
                    int iE4 = mfrVar2.e();
                    int iE5 = mfrVar2.e();
                    int i32 = 65536;
                    if (iE2 != 0) {
                        if (iE2 == 0) {
                            i32 = iE4;
                        } else if (iE3 != -65536) {
                            i32 = iE4;
                            iE2 = 0;
                        } else if (iE4 != 65536) {
                            iE3 = -65536;
                            i32 = iE4;
                            iE2 = 0;
                        } else if (iE5 == 0) {
                            i3 = 270;
                            i2 = i3;
                            j2 = j == -9223372036854775807L ? jR : j;
                            long j5 = e(mghVarB2.a).c;
                            if (j2 == -9223372036854775807L) {
                                j3 = j5;
                                jY2 = -9223372036854775807L;
                            } else {
                                j3 = j5;
                                jY2 = mgb.y(j2, 1000000L, j3);
                            }
                            mgg mggVarA2 = mggVarA.a(1835626086);
                            mee.f(mggVarA2);
                            mgg mggVarA3 = mggVarA2.a(1937007212);
                            mee.f(mggVarA3);
                            mgh mghVarB5 = mggVarA.b(1835296868);
                            mee.f(mghVarB5);
                            mfr mfrVar3 = mghVarB5.a;
                            mfrVar3.K(8);
                            iB = b(mfrVar3.e());
                            mfrVar3.L(iB == 0 ? 8 : 16);
                            long jR2 = mfrVar3.r();
                            int i33 = mfrVar3.b;
                            i4 = 0;
                            while (true) {
                                i5 = iB == 0 ? 4 : 8;
                                if (i4 >= i5) {
                                    c = 65535;
                                    mfrVar3.L(i5);
                                    break;
                                }
                                c = 65535;
                                if (mfrVar3.a[i33 + i4] != -1) {
                                    long jR3 = iB == 0 ? mfrVar3.r() : mfrVar3.s();
                                    if (jR3 != 0) {
                                        jY = mgb.y(jR3, 1000000L, jR2);
                                    }
                                } else {
                                    i4++;
                                }
                            }
                            int iN2 = mfrVar3.n();
                            char[] cArr = {(char) (((iN2 >> 10) & 31) + 96), (char) (((iN2 >> 5) & 31) + 96), (char) ((iN2 & 31) + 96)};
                            for (i6 = 0; i6 < 3; i6++) {
                                char c3 = cArr[i6];
                                if (c3 < 'a' || c3 > 'z') {
                                    str = null;
                                    break;
                                }
                            }
                            str = new String(cArr);
                            mghVarB = mggVarA3.b(1937011556);
                            if (mghVarB == null) {
                                throw new mby("Malformed sample table (stbl) missing sample description (stsd)", null, true, 1);
                            }
                            mfr mfrVar4 = mghVarB.a;
                            mfrVar4.K(12);
                            int iE6 = mfrVar4.e();
                            char c4 = c;
                            nsz nszVar2 = new nsz(iE6);
                            int i34 = 0;
                            while (i34 < iE6) {
                                int i35 = i27;
                                int i36 = mfrVar4.b;
                                int iE7 = mfrVar4.e();
                                String str8 = "childAtomSize must be positive";
                                nnv.b(iE7 > 0 ? i30 : i, "childAtomSize must be positive");
                                int i37 = iE6;
                                int iE8 = mfrVar4.e();
                                int i38 = i36;
                                if (iE8 == 1635148593 || iE8 == 1635148595 || iE8 == 1701733238 || iE8 == 1831958048 || iE8 == 1836070006 || iE8 == 1752589105 || iE8 == 1751479857 || iE8 == 1932670515 || iE8 == 1211250227 || iE8 == 1748121139 || iE8 == 1987063864 || iE8 == 1987063865 || iE8 == 1635135537 || iE8 == 1685479798 || iE8 == 1685479729 || iE8 == 1685481573 || iE8 == 1685481521 || iE8 == 1634760241) {
                                    i8 = i37;
                                    i9 = i35;
                                    int i39 = iE;
                                    int i40 = iE7;
                                    mfrVar4.K(i38 + 16);
                                    mfrVar4.L(16);
                                    int iN3 = mfrVar4.n();
                                    i10 = i34;
                                    int iN4 = mfrVar4.n();
                                    i11 = i26;
                                    mfrVar4.L(50);
                                    int i41 = mfrVar4.b;
                                    arrayList2 = arrayList4;
                                    int iIntValue = 1701733238;
                                    if (iE8 == 1701733238) {
                                        Pair pairJ = j(mfrVar4, i38, i40);
                                        if (pairJ != null) {
                                            iIntValue = ((Integer) pairJ.first).intValue();
                                            if (maoVar == null) {
                                                i38 = i38;
                                                maoVarB = null;
                                            } else {
                                                i38 = i38;
                                                maoVarB = maoVar.b(((ntx) pairJ.second).b);
                                            }
                                            nszVar2.a[i10] = (ntx) pairJ.second;
                                        } else {
                                            i38 = i38;
                                            maoVarB = maoVar;
                                        }
                                        i12 = iIntValue;
                                        mfrVar4.K(i41);
                                        maoVar2 = maoVarB;
                                    } else {
                                        i38 = i38;
                                        i12 = iE8;
                                        maoVar2 = maoVar;
                                    }
                                    if (i12 == 1831958048) {
                                        str2 = "video/mpeg";
                                    } else if (i12 == 1211250227) {
                                        str2 = "video/3gpp";
                                        i12 = 1211250227;
                                    } else {
                                        str2 = null;
                                    }
                                    mao maoVar3 = maoVar2;
                                    String str9 = str;
                                    String str10 = str2;
                                    i13 = iN;
                                    mggVar3 = mggVar5;
                                    int i42 = i2;
                                    float fM = 1.0f;
                                    int i43 = 8;
                                    int iB3 = -1;
                                    int iA = -1;
                                    int i44 = 8;
                                    List listR = null;
                                    int i45 = -1;
                                    mgv mgvVar2 = null;
                                    int i46 = -1;
                                    ByteBuffer byteBufferN = null;
                                    nsv nsvVar = null;
                                    nst nstVarL = null;
                                    int i47 = -1;
                                    int i48 = -1;
                                    byte[] bArrCopyOfRange = null;
                                    int i49 = -1;
                                    boolean z9 = false;
                                    int i50 = -1;
                                    String str11 = null;
                                    while (i41 - i38 < i40) {
                                        mfrVar4.K(i41);
                                        int i51 = mfrVar4.b;
                                        int iE9 = mfrVar4.e();
                                        int i52 = i41;
                                        if (iE9 != 0) {
                                            i17 = iE9;
                                        } else {
                                            if (mfrVar4.b - i38 == i40) {
                                                break;
                                            }
                                            i17 = 0;
                                        }
                                        if (i17 > 0) {
                                            i18 = i40;
                                            z3 = true;
                                        } else {
                                            i18 = i40;
                                            z3 = false;
                                        }
                                        nnv.b(z3, str8);
                                        int iE10 = mfrVar4.e();
                                        if (iE10 == 1635148611) {
                                            int i53 = i51 + 8;
                                            nnv.b(str10 == null, null);
                                            mfrVar4.K(i53);
                                            nmx nmxVarA = nmx.a(mfrVar4);
                                            List list2 = nmxVarA.a;
                                            nszVar2.c = nmxVarA.b;
                                            if (z9) {
                                                z8 = true;
                                            } else {
                                                fM = nmxVarA.k;
                                                z8 = false;
                                            }
                                            String str12 = nmxVarA.l;
                                            int i54 = nmxVarA.j;
                                            int i55 = nmxVarA.g;
                                            int i56 = nmxVarA.h;
                                            int i57 = nmxVarA.i;
                                            int i58 = nmxVarA.e;
                                            i20 = nmxVarA.f;
                                            i21 = i12;
                                            str11 = str12;
                                            str4 = str8;
                                            z9 = z8;
                                            nszVar = nszVar2;
                                            i43 = i58;
                                            iA = i55;
                                            i46 = i56;
                                            iB3 = i57;
                                            listR = list2;
                                            str10 = "video/avc";
                                            i48 = i54;
                                        } else if (iE10 == 1752589123) {
                                            int i59 = i51 + 8;
                                            nnv.b(str10 == null, null);
                                            mfrVar4.K(i59);
                                            nog nogVarA = nog.a(mfrVar4);
                                            List list3 = nogVarA.a;
                                            nszVar2.c = nogVarA.b;
                                            if (z9) {
                                                z7 = true;
                                            } else {
                                                fM = nogVarA.l;
                                                z7 = false;
                                            }
                                            int i60 = nogVarA.m;
                                            int i61 = nogVarA.c;
                                            String str13 = nogVarA.n;
                                            int i62 = nogVarA.k;
                                            if (i62 == -1) {
                                                i62 = i45;
                                            }
                                            int i63 = nogVarA.d;
                                            int i64 = nogVarA.e;
                                            int i65 = nogVarA.h;
                                            int i66 = nogVarA.i;
                                            int i67 = nogVarA.j;
                                            int i68 = nogVarA.f;
                                            int i69 = nogVarA.g;
                                            mgvVar2 = nogVarA.o;
                                            i43 = i68;
                                            i49 = i64;
                                            i21 = i12;
                                            i20 = i69;
                                            str11 = str13;
                                            str4 = str8;
                                            nszVar = nszVar2;
                                            i50 = i63;
                                            iB3 = i67;
                                            str10 = "video/hevc";
                                            i48 = i60;
                                            z9 = z7;
                                            i45 = i62;
                                            iA = i65;
                                            i46 = i66;
                                            listR = list3;
                                            i47 = i61;
                                        } else {
                                            if (iE10 == 1818785347) {
                                                int i70 = i51 + 8;
                                                nnv.b("video/hevc".equals(str10), "lhvC must follow hvcC atom");
                                                if (mgvVar2 != null) {
                                                    z6 = mgvVar2.a.size() >= 2;
                                                } else {
                                                    z6 = false;
                                                    mgvVar2 = null;
                                                }
                                                nnv.b(z6, "must have at least two layers");
                                                mfrVar4.K(i70);
                                                mee.f(mgvVar2);
                                                nog nogVarB = nog.b(mfrVar4, true, mgvVar2);
                                                nnv.b(nszVar2.c == nogVarB.b, "nalUnitLengthFieldLength must be same for both hvcC and lhvC atoms");
                                                int i71 = nogVarB.h;
                                                if (i71 != -1) {
                                                    nnv.b(iA == i71, "colorSpace must be the same for both views");
                                                }
                                                int i72 = nogVarB.i;
                                                if (i72 != -1) {
                                                    nnv.b(i46 == i72, "colorRange must be the same for both views");
                                                }
                                                int i73 = nogVarB.j;
                                                if (i73 != -1) {
                                                    nnv.b(iB3 == i73, "colorTransfer must be the same for both views");
                                                }
                                                nnv.b(i43 == nogVarB.f, "bitdepthLuma must be the same for both views");
                                                nnv.b(i44 == nogVarB.g, "bitdepthChroma must be the same for both views");
                                                if (listR != null) {
                                                    int i74 = ekgb.d;
                                                    ekfw ekfwVar = new ekfw();
                                                    ekfwVar.j(listR);
                                                    ekfwVar.j(nogVarB.a);
                                                    ekgbVarG2 = ekfwVar.g();
                                                } else {
                                                    nnv.b(false, "initializationData must be already set from hvcC atom");
                                                    ekgbVarG2 = null;
                                                }
                                                i21 = i12;
                                                str11 = nogVarB.n;
                                                listR = ekgbVarG2;
                                                str10 = "video/mv-hevc";
                                                str4 = str8;
                                                nszVar = nszVar2;
                                                i20 = i44;
                                            } else {
                                                if (iE10 == 1986361461) {
                                                    mfrVar4.K(i51 + 8);
                                                    int i75 = mfrVar4.b;
                                                    i19 = i43;
                                                    nsw nswVar = null;
                                                    while (i75 - i51 < i17) {
                                                        mfrVar4.K(i75);
                                                        int iE11 = mfrVar4.e();
                                                        if (iE11 > 0) {
                                                            i24 = i75;
                                                            z5 = true;
                                                        } else {
                                                            i24 = i75;
                                                            z5 = false;
                                                        }
                                                        nnv.b(z5, str8);
                                                        int i76 = i44;
                                                        if (mfrVar4.e() == 1702454643) {
                                                            mfrVar4.K(i24 + 8);
                                                            int i77 = mfrVar4.b;
                                                            while (true) {
                                                                if (i77 - i24 >= iE11) {
                                                                    i25 = iE11;
                                                                    str5 = str8;
                                                                    nswVar = null;
                                                                    break;
                                                                }
                                                                mfrVar4.K(i77);
                                                                int iE12 = mfrVar4.e();
                                                                nnv.b(iE12 > 0, str8);
                                                                i25 = iE11;
                                                                if (mfrVar4.e() == 1937011305) {
                                                                    mfrVar4.L(4);
                                                                    int iJ = mfrVar4.j();
                                                                    str5 = str8;
                                                                    nswVar = new nsw(new nsy(1 == (iJ & 1), (iJ & 2) == 2, (iJ & 8) == 8));
                                                                } else {
                                                                    i77 += iE12;
                                                                    iE11 = i25;
                                                                }
                                                            }
                                                        } else {
                                                            i25 = iE11;
                                                            str5 = str8;
                                                        }
                                                        i75 = i24 + i25;
                                                        i44 = i76;
                                                        str8 = str5;
                                                    }
                                                    str4 = str8;
                                                    i20 = i44;
                                                    ntc ntcVar = nswVar == null ? null : new ntc(nswVar);
                                                    if (ntcVar != null) {
                                                        if (mgvVar2 == null) {
                                                            mgvVar2 = null;
                                                        } else if (mgvVar2.a.size() >= 2) {
                                                            nsy nsyVar = ntcVar.a.a;
                                                            nnv.b(nsyVar.a && nsyVar.b, "both eye views must be marked as available");
                                                            nnv.b(!nsyVar.c, "for MV-HEVC, eye_views_reversed must be set to false");
                                                        }
                                                        if (i45 == -1) {
                                                            i21 = i12;
                                                            nszVar = nszVar2;
                                                            if (true != ntcVar.a.a.c) {
                                                                i43 = i19;
                                                                i45 = 4;
                                                            } else {
                                                                i43 = i19;
                                                                i45 = 5;
                                                            }
                                                            i41 = i52 + i17;
                                                            i40 = i18;
                                                            i12 = i21;
                                                            i44 = i20;
                                                            str8 = str4;
                                                            nszVar2 = nszVar;
                                                        } else {
                                                            i21 = i12;
                                                            nszVar = nszVar2;
                                                            i43 = i19;
                                                            break;
                                                            i41 = i52 + i17;
                                                            i40 = i18;
                                                            i12 = i21;
                                                            i44 = i20;
                                                            str8 = str4;
                                                            nszVar2 = nszVar;
                                                        }
                                                    }
                                                    i21 = i12;
                                                    nszVar = nszVar2;
                                                    i22 = i45;
                                                    mgvVar = mgvVar2;
                                                    i23 = i46;
                                                } else {
                                                    i19 = i43;
                                                    str4 = str8;
                                                    i20 = i44;
                                                    if (iE10 == 1685480259 || iE10 == 1685485123 || iE10 == 1685485379) {
                                                        i21 = i12;
                                                        nszVar = nszVar2;
                                                        i22 = i45;
                                                        mgvVar = mgvVar2;
                                                        i23 = i46;
                                                        int i78 = i17 - 8;
                                                        int i79 = i51 + 8;
                                                        byte[] bArr = new byte[i78];
                                                        mfrVar4.F(bArr, 0, i78);
                                                        if (listR != null) {
                                                            int i80 = ekgb.d;
                                                            ekfw ekfwVar2 = new ekfw();
                                                            ekfwVar2.j(listR);
                                                            ekfwVar2.h(bArr);
                                                            ekgbVarG = ekfwVar2.g();
                                                        } else {
                                                            nnv.b(false, "initializationData must already be set from hvcC or avcC atom");
                                                            ekgbVarG = null;
                                                        }
                                                        mfrVar4.K(i79);
                                                        mgd mgdVarA = mgd.a(mfrVar4);
                                                        if (mgdVarA != null) {
                                                            str11 = mgdVarA.a;
                                                            str10 = "video/dolby-vision";
                                                        }
                                                        listR = ekgbVarG;
                                                    } else if (iE10 == 1987076931) {
                                                        int i81 = i51 + 12;
                                                        nnv.b(str10 == null, null);
                                                        mfrVar4.K(i81);
                                                        byte bJ = (byte) mfrVar4.j();
                                                        byte bJ2 = (byte) mfrVar4.j();
                                                        int iJ2 = mfrVar4.j();
                                                        int i82 = iJ2 >> 4;
                                                        int i83 = iJ2 >> 1;
                                                        String str14 = i12 == 1987063864 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                                        if (str14.equals("video/x-vnd.on2.vp9")) {
                                                            listR = mek.c(bJ, bJ2, (byte) i82, (byte) (i83 & 7));
                                                        }
                                                        int i84 = iJ2 & 1;
                                                        int iJ3 = mfrVar4.j();
                                                        int iJ4 = mfrVar4.j();
                                                        i21 = i12;
                                                        iA = mag.a(iJ3);
                                                        i20 = i82;
                                                        i46 = 1 != i84 ? 2 : 1;
                                                        str10 = str14;
                                                        nszVar = nszVar2;
                                                        iB3 = mag.b(iJ4);
                                                        i43 = i20;
                                                    } else if (iE10 == 1635135811) {
                                                        int i85 = i17 - 8;
                                                        byte[] bArr2 = new byte[i85];
                                                        mfrVar4.F(bArr2, 0, i85);
                                                        ekgb ekgbVarR = ekgb.r(bArr2);
                                                        mfrVar4.K(i51 + 8);
                                                        mag magVarK = k(mfrVar4);
                                                        int i86 = magVarK.g;
                                                        int i87 = magVarK.h;
                                                        int i88 = magVarK.c;
                                                        int i89 = magVarK.d;
                                                        iB3 = magVarK.e;
                                                        str10 = "video/av01";
                                                        iA = i88;
                                                        listR = ekgbVarR;
                                                        i21 = i12;
                                                        i43 = i86;
                                                        i20 = i87;
                                                        i46 = i89;
                                                        nszVar = nszVar2;
                                                    } else if (iE10 == 1668050025) {
                                                        if (byteBufferN == null) {
                                                            byteBufferN = n();
                                                        }
                                                        ByteBuffer byteBuffer = byteBufferN;
                                                        byteBuffer.position(21);
                                                        byteBuffer.putShort(mfrVar4.C());
                                                        byteBuffer.putShort(mfrVar4.C());
                                                        byteBufferN = byteBuffer;
                                                        i21 = i12;
                                                        nszVar = nszVar2;
                                                        i43 = i19;
                                                    } else {
                                                        if (iE10 == 1835295606) {
                                                            if (byteBufferN == null) {
                                                                byteBufferN = n();
                                                            }
                                                            ByteBuffer byteBuffer2 = byteBufferN;
                                                            short sC = mfrVar4.C();
                                                            short sC2 = mfrVar4.C();
                                                            short sC3 = mfrVar4.C();
                                                            short sC4 = mfrVar4.C();
                                                            i21 = i12;
                                                            short sC5 = mfrVar4.C();
                                                            mgvVar = mgvVar2;
                                                            short sC6 = mfrVar4.C();
                                                            i23 = i46;
                                                            short sC7 = mfrVar4.C();
                                                            nszVar = nszVar2;
                                                            short sC8 = mfrVar4.C();
                                                            long jR4 = mfrVar4.r();
                                                            long jR5 = mfrVar4.r();
                                                            i22 = i45;
                                                            byteBuffer2.position(1);
                                                            byteBuffer2.putShort(sC5);
                                                            byteBuffer2.putShort(sC6);
                                                            byteBuffer2.putShort(sC);
                                                            byteBuffer2.putShort(sC2);
                                                            byteBuffer2.putShort(sC3);
                                                            byteBuffer2.putShort(sC4);
                                                            byteBuffer2.putShort(sC7);
                                                            byteBuffer2.putShort(sC8);
                                                            byteBuffer2.putShort((short) (jR4 / 10000));
                                                            byteBuffer2.putShort((short) (jR5 / 10000));
                                                            byteBufferN = byteBuffer2;
                                                        } else {
                                                            i21 = i12;
                                                            nszVar = nszVar2;
                                                            i22 = i45;
                                                            mgvVar = mgvVar2;
                                                            i23 = i46;
                                                            if (iE10 == 1681012275) {
                                                                nnv.b(str10 == null, null);
                                                                str10 = "video/3gpp";
                                                            } else if (iE10 == 1702061171) {
                                                                nnv.b(str10 == null, null);
                                                                nsv nsvVarM = m(mfrVar4, i51);
                                                                String str15 = nsvVarM.a;
                                                                byte[] bArr3 = nsvVarM.b;
                                                                if (bArr3 != null) {
                                                                    nsvVar = nsvVarM;
                                                                    listR = ekgb.r(bArr3);
                                                                    i43 = i19;
                                                                    mgvVar2 = mgvVar;
                                                                    i46 = i23;
                                                                    i45 = i22;
                                                                    str10 = str15;
                                                                    i41 = i52 + i17;
                                                                    i40 = i18;
                                                                    i12 = i21;
                                                                    i44 = i20;
                                                                    str8 = str4;
                                                                    nszVar2 = nszVar;
                                                                } else {
                                                                    nsvVar = nsvVarM;
                                                                    str10 = str15;
                                                                }
                                                            } else if (iE10 == 1651798644) {
                                                                nstVarL = l(mfrVar4, i51);
                                                            } else {
                                                                if (iE10 == 1885434736) {
                                                                    mfrVar4.K(i51 + 8);
                                                                    fM = mfrVar4.m() / mfrVar4.m();
                                                                    i43 = i19;
                                                                    mgvVar2 = mgvVar;
                                                                    i46 = i23;
                                                                    i45 = i22;
                                                                    z9 = true;
                                                                } else if (iE10 == 1937126244) {
                                                                    int i90 = i51 + 8;
                                                                    while (i90 - i51 < i17) {
                                                                        mfrVar4.K(i90);
                                                                        int iE13 = mfrVar4.e() + i90;
                                                                        if (mfrVar4.e() == 1886547818) {
                                                                            bArrCopyOfRange = Arrays.copyOfRange(mfrVar4.a, i90, iE13);
                                                                        } else {
                                                                            i90 = iE13;
                                                                        }
                                                                    }
                                                                    i43 = i19;
                                                                    mgvVar2 = mgvVar;
                                                                    i46 = i23;
                                                                    i45 = i22;
                                                                    bArrCopyOfRange = null;
                                                                } else if (iE10 == 1936995172) {
                                                                    int iJ5 = mfrVar4.j();
                                                                    mfrVar4.L(3);
                                                                    if (iJ5 == 0) {
                                                                        int iJ6 = mfrVar4.j();
                                                                        if (iJ6 != 0) {
                                                                            if (iJ6 != 1) {
                                                                                if (iJ6 != 2) {
                                                                                    if (iJ6 == 3) {
                                                                                        i45 = 3;
                                                                                        i43 = i19;
                                                                                        mgvVar2 = mgvVar;
                                                                                        i46 = i23;
                                                                                        break;
                                                                                    }
                                                                                } else {
                                                                                    i43 = i19;
                                                                                    mgvVar2 = mgvVar;
                                                                                    i46 = i23;
                                                                                    i45 = 2;
                                                                                }
                                                                            } else {
                                                                                i43 = i19;
                                                                                mgvVar2 = mgvVar;
                                                                                i46 = i23;
                                                                                i45 = 1;
                                                                            }
                                                                        } else {
                                                                            i43 = i19;
                                                                            mgvVar2 = mgvVar;
                                                                            i46 = i23;
                                                                            i45 = 0;
                                                                        }
                                                                    }
                                                                } else if (iE10 == 1634760259) {
                                                                    int i91 = i17 - 12;
                                                                    byte[] bArr4 = new byte[i91];
                                                                    mfrVar4.K(i51 + 12);
                                                                    mfrVar4.F(bArr4, 0, i91);
                                                                    ekgb ekgbVarR2 = ekgb.r(bArr4);
                                                                    mfr mfrVar5 = new mfr(bArr4);
                                                                    mfq mfqVar = new mfq(mfrVar5.a);
                                                                    mfqVar.l(mfrVar5.b * 8);
                                                                    int i92 = 1;
                                                                    mfqVar.o(1);
                                                                    int i93 = 8;
                                                                    int iD = mfqVar.d(8);
                                                                    int i94 = 0;
                                                                    int iA2 = -1;
                                                                    int i95 = -1;
                                                                    int iB4 = -1;
                                                                    int i96 = -1;
                                                                    int iD2 = -1;
                                                                    while (i94 < iD) {
                                                                        mfqVar.o(i92);
                                                                        int iD3 = mfqVar.d(i93);
                                                                        int i97 = 0;
                                                                        while (i97 < iD3) {
                                                                            mfqVar.n(6);
                                                                            boolean zP = mfqVar.p();
                                                                            mfqVar.m();
                                                                            mfqVar.o(11);
                                                                            mfqVar.n(4);
                                                                            iD2 = mfqVar.d(4) + 8;
                                                                            mfqVar.o(1);
                                                                            if (zP) {
                                                                                int iD4 = mfqVar.d(i93);
                                                                                int iD5 = mfqVar.d(i93);
                                                                                mfqVar.o(1);
                                                                                boolean zP2 = mfqVar.p();
                                                                                iA2 = mag.a(iD4);
                                                                                int i98 = true != zP2 ? 2 : 1;
                                                                                iB4 = mag.b(iD5);
                                                                                i95 = i98;
                                                                            }
                                                                            i97++;
                                                                            i96 = iD2;
                                                                            i93 = 8;
                                                                        }
                                                                        i94++;
                                                                        i93 = 8;
                                                                        i92 = 1;
                                                                    }
                                                                    mag magVar = new mag(iA2, i95, iB4, null, i96, iD2);
                                                                    int i99 = magVar.g;
                                                                    int i100 = magVar.h;
                                                                    int i101 = magVar.c;
                                                                    listR = ekgbVarR2;
                                                                    i43 = i99;
                                                                    i20 = i100;
                                                                    i46 = magVar.d;
                                                                    str10 = "video/apv";
                                                                    mgvVar2 = mgvVar;
                                                                    i45 = i22;
                                                                    iB3 = magVar.e;
                                                                    iA = i101;
                                                                } else if (iE10 == 1668246642 && iA == -1) {
                                                                    if (iB3 == -1) {
                                                                        int iE14 = mfrVar4.e();
                                                                        if (iE14 == 1852009592 || iE14 == 1852009571) {
                                                                            int iN5 = mfrVar4.n();
                                                                            int iN6 = mfrVar4.n();
                                                                            mfrVar4.L(2);
                                                                            if (i17 != 19) {
                                                                                z4 = false;
                                                                                int iA3 = mag.a(iN5);
                                                                                int i102 = true != z4 ? 2 : 1;
                                                                                iA = iA3;
                                                                                i46 = i102;
                                                                                i43 = i19;
                                                                                mgvVar2 = mgvVar;
                                                                                i45 = i22;
                                                                                iB3 = mag.b(iN6);
                                                                            } else if ((mfrVar4.j() & 128) != 0) {
                                                                                i17 = 19;
                                                                                z4 = true;
                                                                                int iA32 = mag.a(iN5);
                                                                                if (true != z4) {
                                                                                }
                                                                                iA = iA32;
                                                                                i46 = i102;
                                                                                i43 = i19;
                                                                                mgvVar2 = mgvVar;
                                                                                i45 = i22;
                                                                                iB3 = mag.b(iN6);
                                                                            } else {
                                                                                i17 = 19;
                                                                                z4 = false;
                                                                                int iA322 = mag.a(iN5);
                                                                                if (true != z4) {
                                                                                }
                                                                                iA = iA322;
                                                                                i46 = i102;
                                                                                i43 = i19;
                                                                                mgvVar2 = mgvVar;
                                                                                i45 = i22;
                                                                                iB3 = mag.b(iN6);
                                                                            }
                                                                        } else {
                                                                            mff.f("BoxParsers", "Unsupported color type: ".concat(mgi.e(iE14)));
                                                                            iB3 = -1;
                                                                            iA = -1;
                                                                        }
                                                                    } else {
                                                                        iA = -1;
                                                                    }
                                                                }
                                                                i41 = i52 + i17;
                                                                i40 = i18;
                                                                i12 = i21;
                                                                i44 = i20;
                                                                str8 = str4;
                                                                nszVar2 = nszVar;
                                                            }
                                                        }
                                                        i43 = i19;
                                                        mgvVar2 = mgvVar;
                                                        i46 = i23;
                                                        i45 = i22;
                                                    }
                                                }
                                                i43 = i19;
                                                mgvVar2 = mgvVar;
                                                i46 = i23;
                                                i45 = i22;
                                                i41 = i52 + i17;
                                                i40 = i18;
                                                i12 = i21;
                                                i44 = i20;
                                                str8 = str4;
                                                nszVar2 = nszVar;
                                            }
                                            break;
                                            i41 = i52 + i17;
                                            i40 = i18;
                                            i12 = i21;
                                            i44 = i20;
                                            str8 = str4;
                                            nszVar2 = nszVar;
                                        }
                                        i41 = i52 + i17;
                                        i40 = i18;
                                        i12 = i21;
                                        i44 = i20;
                                        str8 = str4;
                                        nszVar2 = nszVar;
                                    }
                                    int i103 = i43;
                                    i14 = i40;
                                    nsz nszVar3 = nszVar2;
                                    int i104 = i44;
                                    int i105 = i45;
                                    int i106 = i46;
                                    c2 = 65535;
                                    if (str10 == null) {
                                        str3 = str9;
                                        i16 = i42;
                                        i15 = i39;
                                        nszVar2 = nszVar3;
                                    } else {
                                        mat matVar = new mat();
                                        i15 = i39;
                                        matVar.b(i15);
                                        matVar.c(str10);
                                        matVar.j = str11;
                                        matVar.t = iN3;
                                        matVar.u = iN4;
                                        matVar.v = i50;
                                        matVar.w = i49;
                                        matVar.z = fM;
                                        i16 = i42;
                                        matVar.y = i16;
                                        matVar.A = bArrCopyOfRange;
                                        matVar.B = i105;
                                        matVar.p = listR;
                                        matVar.o = i48;
                                        matVar.D = i47;
                                        matVar.q = maoVar3;
                                        str3 = str9;
                                        matVar.d = str3;
                                        matVar.C = new mag(iA, i106, iB3, byteBufferN != null ? byteBufferN.array() : null, i103, i104);
                                        if (nstVarL != null) {
                                            nst nstVar = nstVarL;
                                            matVar.h = eonc.f(nstVar.a);
                                            matVar.i = eonc.f(nstVar.b);
                                        } else if (nsvVar != null) {
                                            nsv nsvVar2 = nsvVar;
                                            matVar.h = eonc.f(nsvVar2.c);
                                            matVar.i = eonc.f(nsvVar2.d);
                                        }
                                        nszVar2 = nszVar3;
                                        nszVar2.b = new mau(matVar);
                                    }
                                } else if (iE8 == 1836069985 || iE8 == 1701733217 || iE8 == 1633889587 || iE8 == 1700998451 || iE8 == 1633889588 || iE8 == 1835823201 || iE8 == 1685353315 || iE8 == 1685353317 || iE8 == 1685353320 || iE8 == 1685353324 || iE8 == 1685353336 || iE8 == 1935764850 || iE8 == 1935767394 || iE8 == 1819304813 || iE8 == 1936684916 || iE8 == 1953984371 || iE8 == 778924082 || iE8 == 778924083 || iE8 == 1835557169 || iE8 == 1835560241 || iE8 == 1634492771 || iE8 == 1634492791 || iE8 == 1970037111 || iE8 == 1332770163 || iE8 == 1716281667 || iE8 == 1767992678) {
                                    i8 = i37;
                                    i9 = i35;
                                    int i107 = iE;
                                    o(mfrVar4, iE8, i38, iE7, i107, str, z2, maoVar, nszVar2, i34);
                                    i38 = i38;
                                    i14 = iE7;
                                    i15 = i107;
                                    str3 = str;
                                    i10 = i34;
                                    arrayList2 = arrayList4;
                                    i13 = iN;
                                    i11 = i26;
                                    mggVar3 = mggVar5;
                                    i16 = i2;
                                    c2 = 65535;
                                } else {
                                    if (iE8 == 1414810956 || iE8 == 1954034535 || iE8 == 2004251764 || iE8 == 1937010800 || iE8 == 1664495672) {
                                        mfrVar4.K(i38 + 16);
                                        if (iE8 == 1414810956) {
                                            str7 = "application/ttml+xml";
                                        } else if (iE8 == 1954034535) {
                                            int i108 = iE7 - 16;
                                            byte[] bArr5 = new byte[i108];
                                            mfrVar4.F(bArr5, i, i108);
                                            ekgb ekgbVarR3 = ekgb.r(bArr5);
                                            str6 = "application/x-quicktime-tx3g";
                                            ekgbVar = ekgbVarR3;
                                            mfrVar = mfrVar4;
                                            j4 = Long.MAX_VALUE;
                                            mat matVar2 = new mat();
                                            matVar2.b(iE);
                                            matVar2.c(str6);
                                            matVar2.d = str;
                                            matVar2.r = j4;
                                            matVar2.p = ekgbVar;
                                            nszVar2.b = new mau(matVar2);
                                            i15 = iE;
                                            i8 = i37;
                                            str3 = str;
                                            i9 = i35;
                                            arrayList2 = arrayList4;
                                            i13 = iN;
                                            i11 = i26;
                                            mggVar3 = mggVar5;
                                            i16 = i2;
                                            mfrVar4 = mfrVar;
                                        } else if (iE8 == 2004251764) {
                                            str7 = "application/x-mp4-vtt";
                                        } else if (iE8 == 1937010800) {
                                            str6 = "application/ttml+xml";
                                            mfrVar = mfrVar4;
                                            j4 = 0;
                                            ekgbVar = null;
                                            mat matVar22 = new mat();
                                            matVar22.b(iE);
                                            matVar22.c(str6);
                                            matVar22.d = str;
                                            matVar22.r = j4;
                                            matVar22.p = ekgbVar;
                                            nszVar2.b = new mau(matVar22);
                                            i15 = iE;
                                            i8 = i37;
                                            str3 = str;
                                            i9 = i35;
                                            arrayList2 = arrayList4;
                                            i13 = iN;
                                            i11 = i26;
                                            mggVar3 = mggVar5;
                                            i16 = i2;
                                            mfrVar4 = mfrVar;
                                        } else {
                                            nszVar2.d = i30;
                                            str6 = "application/x-mp4-cea-608";
                                            mfrVar = mfrVar4;
                                            j4 = Long.MAX_VALUE;
                                            ekgbVar = null;
                                            mat matVar222 = new mat();
                                            matVar222.b(iE);
                                            matVar222.c(str6);
                                            matVar222.d = str;
                                            matVar222.r = j4;
                                            matVar222.p = ekgbVar;
                                            nszVar2.b = new mau(matVar222);
                                            i15 = iE;
                                            i8 = i37;
                                            str3 = str;
                                            i9 = i35;
                                            arrayList2 = arrayList4;
                                            i13 = iN;
                                            i11 = i26;
                                            mggVar3 = mggVar5;
                                            i16 = i2;
                                            mfrVar4 = mfrVar;
                                        }
                                        str6 = str7;
                                        mfrVar = mfrVar4;
                                        j4 = Long.MAX_VALUE;
                                        ekgbVar = null;
                                        mat matVar2222 = new mat();
                                        matVar2222.b(iE);
                                        matVar2222.c(str6);
                                        matVar2222.d = str;
                                        matVar2222.r = j4;
                                        matVar2222.p = ekgbVar;
                                        nszVar2.b = new mau(matVar2222);
                                        i15 = iE;
                                        i8 = i37;
                                        str3 = str;
                                        i9 = i35;
                                        arrayList2 = arrayList4;
                                        i13 = iN;
                                        i11 = i26;
                                        mggVar3 = mggVar5;
                                        i16 = i2;
                                        mfrVar4 = mfrVar;
                                    } else {
                                        if (iE8 == 1835365492) {
                                            mfrVar4.K(i38 + 16);
                                            mfrVar4.w();
                                            String strW = mfrVar4.w();
                                            if (strW != null) {
                                                mat matVar3 = new mat();
                                                matVar3.b(iE);
                                                matVar3.c(strW);
                                                nszVar2.b = new mau(matVar3);
                                            }
                                        } else if (iE8 == 1667329389) {
                                            mat matVar4 = new mat();
                                            matVar4.b(iE);
                                            matVar4.c("application/x-camera-motion");
                                            nszVar2.b = new mau(matVar4);
                                        }
                                        i15 = iE;
                                        i8 = i37;
                                        str3 = str;
                                        i9 = i35;
                                        arrayList2 = arrayList4;
                                        i13 = iN;
                                        i11 = i26;
                                        mggVar3 = mggVar5;
                                        i16 = i2;
                                    }
                                    i14 = iE7;
                                    c2 = c4;
                                    i10 = i34;
                                }
                                mfrVar4.K(i38 + i14);
                                i34 = i10 + 1;
                                i2 = i16;
                                str = str3;
                                c4 = c2;
                                i27 = i9;
                                iN = i13;
                                mggVar5 = mggVar3;
                                i26 = i11;
                                arrayList4 = arrayList2;
                                i30 = 1;
                                i = 0;
                                iE = i15;
                                iE6 = i8;
                            }
                            int i109 = i27;
                            int i110 = iE;
                            arrayList = arrayList4;
                            int i111 = iN;
                            i7 = i26;
                            mgg mggVar6 = mggVar5;
                            if (z) {
                                mggVar2 = mggVar6;
                            } else {
                                mggVar2 = mggVar6;
                                mgg mggVarA4 = mggVar2.a(1701082227);
                                if (mggVarA4 != null) {
                                    mgh mghVarB6 = mggVarA4.b(1701606260);
                                    if (mghVarB6 == null) {
                                        pairCreate = null;
                                    } else {
                                        mfr mfrVar6 = mghVarB6.a;
                                        mfrVar6.K(8);
                                        int iB5 = b(mfrVar6.e());
                                        int iM = mfrVar6.m();
                                        long[] jArr3 = new long[iM];
                                        long[] jArr4 = new long[iM];
                                        for (int i112 = 0; i112 < iM; i112++) {
                                            jArr3[i112] = iB5 == 1 ? mfrVar6.s() : mfrVar6.r();
                                            jArr4[i112] = iB5 == 1 ? mfrVar6.q() : mfrVar6.e();
                                            if (mfrVar6.C() != 1) {
                                                throw new IllegalArgumentException("Unsupported media rate.");
                                            }
                                            mfrVar6.L(2);
                                        }
                                        pairCreate = Pair.create(jArr3, jArr4);
                                    }
                                    if (pairCreate != null) {
                                        jArr = (long[]) pairCreate.first;
                                        jArr2 = (long[]) pairCreate.second;
                                    }
                                    mauVar = nszVar2.b;
                                    if (mauVar != null) {
                                        ejvrVar2 = ejvrVar;
                                    } else {
                                        if (i111 != 0) {
                                            mgf mgfVar = new mgf(i111);
                                            mat matVar5 = new mat(mauVar);
                                            mbt mbtVar = mauVar.l;
                                            matVar5.k = mbtVar != null ? mbtVar.c(mgfVar) : new mbt(mgfVar);
                                            mauVar = new mau(matVar5);
                                        }
                                        mau mauVar2 = mauVar;
                                        ejvrVar2 = ejvrVar;
                                        ntwVar = new ntw(i110, i109, jR2, j3, jY2, jY, mauVar2, nszVar2.d, nszVar2.a, nszVar2.c, jArr, jArr2);
                                        ntwVar2 = (ntw) ejvrVar2.apply(ntwVar);
                                        if (ntwVar2 == null) {
                                            mgg mggVarA5 = mggVar2.a(1835297121);
                                            mee.f(mggVarA5);
                                            mgg mggVarA6 = mggVarA5.a(1835626086);
                                            mee.f(mggVarA6);
                                            mgg mggVarA7 = mggVarA6.a(1937007212);
                                            mee.f(mggVarA7);
                                            ntz ntzVarF = f(ntwVar2, mggVarA7, nofVar);
                                            arrayList3 = arrayList;
                                            arrayList3.add(ntzVarF);
                                        } else {
                                            arrayList3 = arrayList;
                                        }
                                    }
                                }
                            }
                            jArr = null;
                            jArr2 = null;
                            mauVar = nszVar2.b;
                            if (mauVar != null) {
                            }
                        } else {
                            iE3 = -65536;
                            iE2 = 0;
                        }
                        if (iE2 != -65536 && iE3 == 0 && i32 == 0 && iE5 == -65536) {
                            i3 = 180;
                            i2 = i3;
                            if (j == -9223372036854775807L) {
                            }
                            long j52 = e(mghVarB2.a).c;
                            if (j2 == -9223372036854775807L) {
                            }
                            mgg mggVarA22 = mggVarA.a(1835626086);
                            mee.f(mggVarA22);
                            mgg mggVarA32 = mggVarA22.a(1937007212);
                            mee.f(mggVarA32);
                            mgh mghVarB52 = mggVarA.b(1835296868);
                            mee.f(mghVarB52);
                            mfr mfrVar32 = mghVarB52.a;
                            mfrVar32.K(8);
                            iB = b(mfrVar32.e());
                            mfrVar32.L(iB == 0 ? 8 : 16);
                            long jR22 = mfrVar32.r();
                            int i332 = mfrVar32.b;
                            i4 = 0;
                            while (true) {
                                if (iB == 0) {
                                }
                                if (i4 >= i5) {
                                }
                                i4++;
                            }
                            int iN22 = mfrVar32.n();
                            char[] cArr2 = {(char) (((iN22 >> 10) & 31) + 96), (char) (((iN22 >> 5) & 31) + 96), (char) ((iN22 & 31) + 96)};
                            while (i6 < 3) {
                            }
                            str = new String(cArr2);
                            mghVarB = mggVarA32.b(1937011556);
                            if (mghVarB == null) {
                            }
                        } else {
                            i2 = 0;
                            if (j == -9223372036854775807L) {
                            }
                            long j522 = e(mghVarB2.a).c;
                            if (j2 == -9223372036854775807L) {
                            }
                            mgg mggVarA222 = mggVarA.a(1835626086);
                            mee.f(mggVarA222);
                            mgg mggVarA322 = mggVarA222.a(1937007212);
                            mee.f(mggVarA322);
                            mgh mghVarB522 = mggVarA.b(1835296868);
                            mee.f(mghVarB522);
                            mfr mfrVar322 = mghVarB522.a;
                            mfrVar322.K(8);
                            iB = b(mfrVar322.e());
                            mfrVar322.L(iB == 0 ? 8 : 16);
                            long jR222 = mfrVar322.r();
                            int i3322 = mfrVar322.b;
                            i4 = 0;
                            while (true) {
                                if (iB == 0) {
                                }
                                if (i4 >= i5) {
                                }
                                i4++;
                            }
                            int iN222 = mfrVar322.n();
                            char[] cArr22 = {(char) (((iN222 >> 10) & 31) + 96), (char) (((iN222 >> 5) & 31) + 96), (char) ((iN222 & 31) + 96)};
                            while (i6 < 3) {
                            }
                            str = new String(cArr22);
                            mghVarB = mggVarA322.b(1937011556);
                            if (mghVarB == null) {
                            }
                        }
                    } else {
                        if (iE3 == 65536) {
                            if (iE4 != -65536) {
                                iE3 = 65536;
                            } else if (iE5 == 0) {
                                i3 = 90;
                                i2 = i3;
                                if (j == -9223372036854775807L) {
                                }
                                long j5222 = e(mghVarB2.a).c;
                                if (j2 == -9223372036854775807L) {
                                }
                                mgg mggVarA2222 = mggVarA.a(1835626086);
                                mee.f(mggVarA2222);
                                mgg mggVarA3222 = mggVarA2222.a(1937007212);
                                mee.f(mggVarA3222);
                                mgh mghVarB5222 = mggVarA.b(1835296868);
                                mee.f(mghVarB5222);
                                mfr mfrVar3222 = mghVarB5222.a;
                                mfrVar3222.K(8);
                                iB = b(mfrVar3222.e());
                                mfrVar3222.L(iB == 0 ? 8 : 16);
                                long jR2222 = mfrVar3222.r();
                                int i33222 = mfrVar3222.b;
                                i4 = 0;
                                while (true) {
                                    if (iB == 0) {
                                    }
                                    if (i4 >= i5) {
                                    }
                                    i4++;
                                }
                                int iN2222 = mfrVar3222.n();
                                char[] cArr222 = {(char) (((iN2222 >> 10) & 31) + 96), (char) (((iN2222 >> 5) & 31) + 96), (char) ((iN2222 & 31) + 96)};
                                while (i6 < 3) {
                                }
                                str = new String(cArr222);
                                mghVarB = mggVarA3222.b(1937011556);
                                if (mghVarB == null) {
                                }
                            } else {
                                iE3 = 65536;
                                iE4 = -65536;
                            }
                        }
                        iE2 = 0;
                        if (iE2 == 0) {
                        }
                        if (iE2 != -65536) {
                        }
                        i2 = 0;
                        if (j == -9223372036854775807L) {
                        }
                        long j52222 = e(mghVarB2.a).c;
                        if (j2 == -9223372036854775807L) {
                        }
                        mgg mggVarA22222 = mggVarA.a(1835626086);
                        mee.f(mggVarA22222);
                        mgg mggVarA32222 = mggVarA22222.a(1937007212);
                        mee.f(mggVarA32222);
                        mgh mghVarB52222 = mggVarA.b(1835296868);
                        mee.f(mghVarB52222);
                        mfr mfrVar32222 = mghVarB52222.a;
                        mfrVar32222.K(8);
                        iB = b(mfrVar32222.e());
                        mfrVar32222.L(iB == 0 ? 8 : 16);
                        long jR22222 = mfrVar32222.r();
                        int i332222 = mfrVar32222.b;
                        i4 = 0;
                        while (true) {
                            if (iB == 0) {
                            }
                            if (i4 >= i5) {
                            }
                            i4++;
                        }
                        int iN22222 = mfrVar32222.n();
                        char[] cArr2222 = {(char) (((iN22222 >> 10) & 31) + 96), (char) (((iN22222 >> 5) & 31) + 96), (char) ((iN22222 & 31) + 96)};
                        while (i6 < 3) {
                        }
                        str = new String(cArr2222);
                        mghVarB = mggVarA32222.b(1937011556);
                        if (mghVarB == null) {
                        }
                    }
                }
                ntwVar = null;
                ntwVar2 = (ntw) ejvrVar2.apply(ntwVar);
                if (ntwVar2 == null) {
                }
            }
            i26 = i7 + 1;
            mggVar4 = mggVar;
            arrayList4 = arrayList3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void h(mfr mfrVar) {
        int i = mfrVar.b;
        mfrVar.L(4);
        if (mfrVar.e() != 1751411826) {
            i += 4;
        }
        mfrVar.K(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int i(mfr mfrVar) {
        int iJ = mfrVar.j();
        int i = iJ & 127;
        while ((iJ & 128) == 128) {
            iJ = mfrVar.j();
            i = (i << 7) | (iJ & 127);
        }
        return i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Pair j(mfr mfrVar, int i, int i2) throws mby {
        Integer num;
        ntx ntxVar;
        Pair pairCreate;
        int i3;
        int i4;
        Integer num2;
        boolean z;
        int i5 = mfrVar.b;
        while (i5 - i < i2) {
            mfrVar.K(i5);
            int iE = mfrVar.e();
            nnv.b(iE > 0, "childAtomSize must be positive");
            if (mfrVar.e() == 1936289382) {
                int i6 = i5 + 8;
                int i7 = 0;
                int i8 = -1;
                Integer numValueOf = null;
                String strY = null;
                while (i6 - i5 < iE) {
                    mfrVar.K(i6);
                    int iE2 = mfrVar.e();
                    int iE3 = mfrVar.e();
                    if (iE3 == 1718775137) {
                        numValueOf = Integer.valueOf(mfrVar.e());
                    } else if (iE3 == 1935894637) {
                        mfrVar.L(4);
                        strY = mfrVar.y(4);
                    } else if (iE3 == 1935894633) {
                        i8 = i6;
                        i7 = iE2;
                    }
                    i6 += iE2;
                }
                byte[] bArr = null;
                if ("cenc".equals(strY) || "cbc1".equals(strY) || "cens".equals(strY) || "cbcs".equals(strY)) {
                    nnv.b(numValueOf != null, "frma atom is mandatory");
                    nnv.b(i8 != -1, "schi atom is mandatory");
                    int i9 = i8 + 8;
                    while (true) {
                        if (i9 - i8 >= i7) {
                            num = numValueOf;
                            ntxVar = null;
                            break;
                        }
                        mfrVar.K(i9);
                        int iE4 = mfrVar.e();
                        if (mfrVar.e() == 1952804451) {
                            int iB = b(mfrVar.e());
                            mfrVar.L(1);
                            if (iB == 0) {
                                mfrVar.L(1);
                                i4 = 0;
                                i3 = 0;
                            } else {
                                int iJ = mfrVar.j();
                                i3 = iJ & 15;
                                i4 = (iJ & 240) >> 4;
                            }
                            if (mfrVar.j() == 1) {
                                num2 = numValueOf;
                                z = true;
                            } else {
                                num2 = numValueOf;
                                z = false;
                            }
                            int iJ2 = mfrVar.j();
                            byte[] bArr2 = new byte[16];
                            mfrVar.F(bArr2, 0, 16);
                            if (z && iJ2 == 0) {
                                int iJ3 = mfrVar.j();
                                byte[] bArr3 = new byte[iJ3];
                                mfrVar.F(bArr3, 0, iJ3);
                                bArr = bArr3;
                            }
                            num = num2;
                            ntxVar = new ntx(z, strY, iJ2, bArr2, i4, i3, bArr);
                        } else {
                            i9 += iE4;
                        }
                    }
                    nnv.b(ntxVar != null, "tenc atom is mandatory");
                    String str = mgb.a;
                    pairCreate = Pair.create(num, ntxVar);
                } else {
                    pairCreate = null;
                }
                if (pairCreate != null) {
                    return pairCreate;
                }
            }
            i5 += iE;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static mag k(mfr mfrVar) {
        int i;
        int i2;
        int i3;
        int iB;
        int iD;
        mfq mfqVar = new mfq(mfrVar.a);
        mfqVar.l(mfrVar.b * 8);
        mfqVar.o(1);
        int iD2 = mfqVar.d(3);
        mfqVar.n(6);
        boolean zP = mfqVar.p();
        boolean zP2 = mfqVar.p();
        int i4 = 10;
        boolean z = false;
        if (iD2 != 2) {
            if (iD2 > 2) {
                if (true != zP) {
                    i4 = 8;
                }
                i = i4;
            } else {
                i = -1;
            }
        } else if (zP) {
            if (true == zP2) {
                i4 = 12;
            }
            i = i4;
        } else {
            zP = false;
            iD2 = 2;
            if (iD2 > 2) {
            }
        }
        int i5 = i;
        int i6 = 13;
        mfqVar.n(13);
        mfqVar.m();
        int iD3 = mfqVar.d(4);
        if (iD3 != 1) {
            mff.e("BoxParsers", a.g(iD3, "Unsupported obu_type: "));
            return new mag(-1, -1, -1, null, i, i5);
        }
        if (mfqVar.p()) {
            mff.e("BoxParsers", "Unsupported obu_extension_flag");
            return new mag(-1, -1, -1, null, i, i5);
        }
        boolean zP3 = mfqVar.p();
        mfqVar.m();
        if (zP3 && mfqVar.d(8) > 127) {
            mff.e("BoxParsers", "Excessive obu_size");
            return new mag(-1, -1, -1, null, i, i5);
        }
        int iD4 = mfqVar.d(3);
        mfqVar.m();
        if (mfqVar.p()) {
            mff.e("BoxParsers", "Unsupported reduced_still_picture_header");
            return new mag(-1, -1, -1, null, i, i5);
        }
        if (mfqVar.p()) {
            mff.e("BoxParsers", "Unsupported timing_info_present_flag");
            return new mag(-1, -1, -1, null, i, i5);
        }
        if (mfqVar.p()) {
            mff.e("BoxParsers", "Unsupported initial_display_delay_present_flag");
            return new mag(-1, -1, -1, null, i, i5);
        }
        int iD5 = mfqVar.d(5);
        for (int i7 = 0; i7 <= iD5; i7++) {
            mfqVar.n(12);
            if (mfqVar.d(5) > 7) {
                mfqVar.m();
            }
        }
        int iD6 = mfqVar.d(4);
        int iD7 = mfqVar.d(4);
        mfqVar.n(iD6 + 1);
        mfqVar.n(iD7 + 1);
        if (mfqVar.p()) {
            mfqVar.n(7);
        }
        mfqVar.n(7);
        boolean zP4 = mfqVar.p();
        if (zP4) {
            mfqVar.n(2);
        }
        if ((mfqVar.p() || mfqVar.d(1) > 0) && !mfqVar.p()) {
            mfqVar.n(1);
        }
        if (zP4) {
            mfqVar.n(3);
        }
        mfqVar.n(3);
        boolean zP5 = mfqVar.p();
        if (iD4 != 2) {
            if (iD4 != 1) {
            }
            if (mfqVar.p()) {
                i2 = -1;
                i3 = -1;
                iB = -1;
            } else {
                int iD8 = mfqVar.d(8);
                int iD9 = mfqVar.d(8);
                int iD10 = mfqVar.d(8);
                if (z || iD8 != 1) {
                    i6 = iD9;
                    iD = mfqVar.d(1);
                    int i8 = iD != 1 ? 2 : 1;
                    int iA = mag.a(iD8);
                    i3 = i8;
                    iB = mag.b(i6);
                    i2 = iA;
                } else if (iD9 != 13) {
                    iD8 = 1;
                    i6 = iD9;
                    iD = mfqVar.d(1);
                    if (iD != 1) {
                    }
                    int iA2 = mag.a(iD8);
                    i3 = i8;
                    iB = mag.b(i6);
                    i2 = iA2;
                } else if (iD10 == 0) {
                    iD = 1;
                    iD8 = 1;
                    if (iD != 1) {
                    }
                    int iA22 = mag.a(iD8);
                    i3 = i8;
                    iB = mag.b(i6);
                    i2 = iA22;
                } else {
                    iD8 = 1;
                    iD = mfqVar.d(1);
                    if (iD != 1) {
                    }
                    int iA222 = mag.a(iD8);
                    i3 = i8;
                    iB = mag.b(i6);
                    i2 = iA222;
                }
            }
            return new mag(i2, i3, iB, null, i, i5);
        }
        if (zP5) {
            mfqVar.m();
        }
        if (mfqVar.p()) {
            z = true;
        }
        if (mfqVar.p()) {
        }
        return new mag(i2, i3, iB, null, i, i5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static nst l(mfr mfrVar, int i) {
        mfrVar.K(i + 8);
        mfrVar.L(4);
        return new nst(mfrVar.r(), mfrVar.r());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static nsv m(mfr mfrVar, int i) {
        mfrVar.K(i + 12);
        mfrVar.L(1);
        i(mfrVar);
        mfrVar.L(2);
        int iJ = mfrVar.j();
        if ((iJ & 128) != 0) {
            mfrVar.L(2);
        }
        if ((iJ & 64) != 0) {
            mfrVar.L(mfrVar.j());
        }
        if ((iJ & 32) != 0) {
            mfrVar.L(2);
        }
        mfrVar.L(1);
        i(mfrVar);
        String strE = mbw.e(mfrVar.j());
        if ("audio/mpeg".equals(strE) || "audio/vnd.dts".equals(strE) || "audio/vnd.dts.hd".equals(strE)) {
            return new nsv(strE, null, -1L, -1L);
        }
        mfrVar.L(4);
        long jR = mfrVar.r();
        long jR2 = mfrVar.r();
        mfrVar.L(1);
        int i2 = i(mfrVar);
        long j = jR2;
        byte[] bArr = new byte[i2];
        mfrVar.F(bArr, 0, i2);
        if (j <= 0) {
            j = -1;
        }
        return new nsv(strE, bArr, j, jR > 0 ? jR : -1L);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ByteBuffer n() {
        return ByteBuffer.allocate(25).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r3v4, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r3v64, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0459  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0592 A[PHI: r10
      0x0592: PHI (r10v46 int) = (r10v33 int), (r10v29 int) binds: [B:361:0x06c0, B:258:0x058f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0610  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:367:0x06d6  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0718  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0722  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0769  */
    /* JADX WARN: Removed duplicated region for block: B:428:0x07cf  */
    /* JADX WARN: Removed duplicated region for block: B:435:0x07e2  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x09e8  */
    /* JADX WARN: Removed duplicated region for block: B:527:0x082e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void o(mfr mfrVar, int i, int i2, int i3, int i4, String str, boolean z, mao maoVar, nsz nszVar, int i5) throws mby {
        int iN;
        int iN2;
        int iK;
        int iE;
        int i6;
        String str2;
        int i7;
        String str3;
        int i8;
        String str4;
        int i9;
        int i10;
        List list;
        int i11;
        int i12;
        int i13;
        nst nstVarL;
        String str5;
        int i14;
        int i15;
        String str6;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        boolean zP;
        int iD;
        int iD2;
        int i21;
        int i22;
        boolean z2;
        boolean z3;
        int i23;
        int i24;
        int i25;
        int i26;
        String str7;
        int i27;
        int i28 = i;
        int i29 = i3;
        mao maoVarB = maoVar;
        mfrVar.K(i2 + 16);
        if (z) {
            iN = mfrVar.n();
            mfrVar.L(6);
        } else {
            mfrVar.L(8);
            iN = 0;
        }
        int i30 = 0;
        if (iN == 0 || iN == 1) {
            iN2 = mfrVar.n();
            mfrVar.L(6);
            iK = mfrVar.k();
            mfrVar.K(mfrVar.b - 4);
            iE = mfrVar.e();
            if (iN == 1) {
                mfrVar.L(16);
            }
            i6 = -1;
        } else {
            if (iN != 2) {
                return;
            }
            mfrVar.L(16);
            int iRound = (int) Math.round(Double.longBitsToDouble(mfrVar.q()));
            int iM = mfrVar.m();
            mfrVar.L(4);
            int iM2 = mfrVar.m();
            int iM3 = mfrVar.m();
            int i31 = iM3 & 1;
            int i32 = iM3 & 2;
            if (i31 == 0) {
                if (iM2 == 8) {
                    i27 = 3;
                } else if (iM2 == 16) {
                    i27 = i32 != 0 ? VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES : 2;
                } else if (iM2 == 24) {
                    i27 = i32 != 0 ? 1342177280 : 21;
                } else if (iM2 == 32) {
                    i27 = i32 != 0 ? 1610612736 : 22;
                } else {
                    i27 = -1;
                }
                mfrVar.L(8);
                iK = iRound;
                iN2 = iM;
                i6 = i27;
                iE = 0;
            } else {
                if (iM2 == 32) {
                    i27 = 4;
                }
                mfrVar.L(8);
                iK = iRound;
                iN2 = iM;
                i6 = i27;
                iE = 0;
            }
        }
        if (i28 == 1767992678) {
            iN2 = -1;
            iK = -1;
        } else {
            if (i28 == 1935764850) {
                iK = 8000;
            } else if (i28 == 1935767394) {
                iK = 16000;
                i28 = 1935767394;
            }
            iN2 = 1;
        }
        int i33 = mfrVar.b;
        if (i28 == 1701733217) {
            Pair pairJ = j(mfrVar, i2, i29);
            if (pairJ != null) {
                int iIntValue = ((Integer) pairJ.first).intValue();
                maoVarB = maoVarB == null ? null : maoVarB.b(((ntx) pairJ.second).b);
                nszVar.a[i5] = (ntx) pairJ.second;
                i28 = iIntValue;
            } else {
                i28 = 1701733217;
            }
            mfrVar.K(i33);
        }
        if (i28 == 1633889587) {
            str2 = "audio/ac3";
        } else if (i28 == 1700998451) {
            str2 = "audio/eac3";
        } else if (i28 == 1633889588) {
            str2 = "audio/ac4";
        } else if (i28 == 1685353315) {
            str2 = "audio/vnd.dts";
        } else if (i28 == 1685353320 || i28 == 1685353324) {
            str2 = "audio/vnd.dts.hd";
        } else if (i28 == 1685353317) {
            str2 = "audio/vnd.dts.hd;profile=lbr";
        } else if (i28 == 1685353336) {
            str2 = "audio/vnd.dts.uhd;profile=p2";
        } else if (i28 == 1935764850) {
            str2 = "audio/3gpp";
        } else if (i28 == 1935767394) {
            str2 = "audio/amr-wb";
        } else if (i28 != 1936684916) {
            if (i28 == 1953984371) {
                i6 = VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES;
            } else if (i28 != 1819304813) {
                str2 = (i28 == 778924082 || i28 == 778924083) ? "audio/mpeg" : i28 == 1835557169 ? "audio/mha1" : i28 == 1835560241 ? "audio/mhm1" : i28 == 1634492771 ? "audio/alac" : i28 == 1634492791 ? "audio/g711-alaw" : i28 == 1970037111 ? "audio/g711-mlaw" : i28 == 1332770163 ? "audio/opus" : i28 == 1716281667 ? "audio/flac" : i28 == 1835823201 ? "audio/true-hd" : i28 == 1767992678 ? "audio/iamf" : null;
            } else if (i6 == -1) {
                str2 = "audio/raw";
                i6 = 2;
            }
            str2 = "audio/raw";
        }
        nst nstVar = null;
        String str8 = null;
        List listR = null;
        nsv nsvVar = null;
        while (i33 - i2 < i29) {
            mfrVar.K(i33);
            int iE2 = mfrVar.e();
            nsv nsvVar2 = nsvVar;
            nnv.b(iE2 > 0 ? 1 : i30, "childAtomSize must be positive");
            int iE3 = mfrVar.e();
            if (iE3 == 1835557187) {
                mfrVar.K(i33 + 8);
                mfrVar.L(1);
                int iJ = mfrVar.j();
                mfrVar.L(1);
                if (Objects.equals(str2, "audio/mhm1")) {
                    Object[] objArr = new Object[1];
                    objArr[i30] = Integer.valueOf(iJ);
                    str7 = String.format("mhm1.%02X", objArr);
                } else {
                    Object[] objArr2 = new Object[1];
                    objArr2[i30] = Integer.valueOf(iJ);
                    str7 = String.format("mha1.%02X", objArr2);
                }
                int iN3 = mfrVar.n();
                byte[] bArr = new byte[iN3];
                String str9 = str7;
                int i34 = i30;
                mfrVar.F(bArr, i34, iN3);
                if (listR == null) {
                    listR = ekgb.r(bArr);
                    nsvVar = nsvVar2;
                    str5 = str2;
                    i8 = iE2;
                    i10 = i33;
                    nstVarL = nstVar;
                    i12 = i34;
                    str8 = str9;
                } else {
                    listR = ekgb.s(bArr, (byte[]) listR.get(i34));
                    nsvVar = nsvVar2;
                    str5 = str2;
                    i8 = iE2;
                    i10 = i33;
                    str8 = str9;
                    i12 = 0;
                    nstVarL = nstVar;
                }
                i7 = i6;
            } else {
                if (iE3 == 1835557200) {
                    mfrVar.K(i33 + 8);
                    int iJ2 = mfrVar.j();
                    if (iJ2 > 0) {
                        byte[] bArr2 = new byte[iJ2];
                        i7 = i6;
                        mfrVar.F(bArr2, 0, iJ2);
                        if (listR == null) {
                            listR = ekgb.r(bArr2);
                            nsvVar = nsvVar2;
                            str5 = str2;
                            i8 = iE2;
                            i10 = i33;
                            nstVarL = nstVar;
                            i12 = 0;
                        } else {
                            listR = ekgb.s((byte[]) listR.get(0), bArr2);
                            nsvVar = nsvVar2;
                            str5 = str2;
                            i8 = iE2;
                            i10 = i33;
                            i12 = 0;
                            nstVarL = nstVar;
                        }
                    } else {
                        i7 = i6;
                        str3 = str2;
                        i8 = iE2;
                        str4 = str8;
                        i9 = iN2;
                        i10 = i33;
                        list = listR;
                        i12 = 0;
                        nstVarL = nstVar;
                        nsvVar = nsvVar2;
                        str5 = str3;
                        iN2 = i9;
                        listR = list;
                    }
                } else {
                    i7 = i6;
                    if (iE3 == 1702061171) {
                        str3 = str2;
                        i8 = iE2;
                        str4 = str8;
                        i9 = iN2;
                        i10 = i33;
                        list = listR;
                        i11 = i10;
                    } else if (z && iE3 == 2002876005) {
                        int i35 = mfrVar.b;
                        nnv.b(i35 >= i33, null);
                        while (i35 - i33 < iE2) {
                            mfrVar.K(i35);
                            int iE4 = mfrVar.e();
                            i8 = iE2;
                            nnv.b(iE4 > 0, "childAtomSize must be positive");
                            if (mfrVar.e() != 1702061171) {
                                i35 += iE4;
                                iE2 = i8;
                            } else {
                                str4 = str8;
                                i9 = iN2;
                                i10 = i33;
                                list = listR;
                                i11 = i35;
                                str3 = str2;
                            }
                        }
                        i8 = iE2;
                        str3 = str2;
                        str4 = str8;
                        i9 = iN2;
                        i10 = i33;
                        list = listR;
                        i13 = -1;
                        i11 = -1;
                        if (i11 != i13) {
                            nsv nsvVarM = m(mfrVar, i11);
                            String str10 = nsvVarM.a;
                            byte[] bArr3 = nsvVarM.b;
                            if (bArr3 != null) {
                                if ("audio/vorbis".equals(str10)) {
                                    mfr mfrVar2 = new mfr(bArr3);
                                    int i36 = 1;
                                    mfrVar2.L(1);
                                    int i37 = 0;
                                    while (mfrVar2.a() > 0 && mfrVar2.d() == 255) {
                                        mfrVar2.L(i36);
                                        i37 += 255;
                                        i36 = 1;
                                    }
                                    int iJ3 = i37 + mfrVar2.j();
                                    int i38 = 0;
                                    while (mfrVar2.a() > 0 && mfrVar2.d() == 255) {
                                        mfrVar2.L(1);
                                        i38 += 255;
                                    }
                                    int iJ4 = i38 + mfrVar2.j();
                                    byte[] bArr4 = new byte[iJ3];
                                    int i39 = mfrVar2.b;
                                    i12 = 0;
                                    System.arraycopy(bArr3, i39, bArr4, 0, iJ3);
                                    int i40 = i39 + iJ3 + iJ4;
                                    int length = bArr3.length - i40;
                                    byte[] bArr5 = new byte[length];
                                    System.arraycopy(bArr3, i40, bArr5, 0, length);
                                    listR = ekgb.s(bArr4, bArr5);
                                    nstVarL = nstVar;
                                    nsvVar = nsvVarM;
                                    iN2 = i9;
                                } else {
                                    i12 = 0;
                                    if ("audio/mp4a-latm".equals(str10)) {
                                        nmr nmrVarA = nms.a(bArr3);
                                        iK = nmrVarA.a;
                                        iN2 = nmrVarA.b;
                                        str4 = nmrVarA.c;
                                    } else {
                                        iN2 = i9;
                                    }
                                    listR = ekgb.r(bArr3);
                                    nstVarL = nstVar;
                                    nsvVar = nsvVarM;
                                }
                                str5 = str10;
                            } else {
                                i12 = 0;
                                nstVarL = nstVar;
                                nsvVar = nsvVarM;
                                iN2 = i9;
                                str5 = str10;
                                listR = list;
                            }
                        }
                        i12 = 0;
                        nstVarL = nstVar;
                        nsvVar = nsvVar2;
                        str5 = str3;
                        iN2 = i9;
                        listR = list;
                    } else {
                        i8 = iE2;
                        if (iE3 == 1651798644) {
                            nsvVar = nsvVar2;
                            str5 = str2;
                            nstVarL = l(mfrVar, i33);
                            i10 = i33;
                            i12 = 0;
                        } else {
                            if (iE3 == 1684103987) {
                                mfrVar.K(i33 + 8);
                                String string = Integer.toString(i4);
                                int[] iArr = nmt.a;
                                mfq mfqVar = new mfq();
                                mfqVar.i(mfrVar);
                                int i41 = nmt.b[mfqVar.d(2)];
                                mfqVar.n(8);
                                int i42 = nmt.d[mfqVar.d(3)];
                                int i43 = mfqVar.d(1) != 0 ? i42 + 1 : i42;
                                i10 = i33;
                                int i44 = nmt.e[mfqVar.d(5)] * 1000;
                                mfqVar.h();
                                mfrVar.K(mfqVar.b());
                                mat matVar = new mat();
                                matVar.a = string;
                                matVar.c("audio/ac3");
                                matVar.E = i43;
                                matVar.F = i41;
                                matVar.q = maoVarB;
                                matVar.d = str;
                                matVar.h = i44;
                                matVar.i = i44;
                                nszVar.b = new mau(matVar);
                                str3 = str2;
                                str4 = str8;
                                i9 = iN2;
                                list = listR;
                            } else {
                                i10 = i33;
                                if (iE3 == 1684366131) {
                                    mfrVar.K(i10 + 8);
                                    String string2 = Integer.toString(i4);
                                    int[] iArr2 = nmt.a;
                                    mfq mfqVar2 = new mfq();
                                    mfqVar2.i(mfrVar);
                                    int iD3 = mfqVar2.d(13) * 1000;
                                    mfqVar2.n(3);
                                    int i45 = nmt.b[mfqVar2.d(2)];
                                    mfqVar2.n(10);
                                    int i46 = nmt.d[mfqVar2.d(3)];
                                    if (mfqVar2.d(1) != 0) {
                                        i46++;
                                    }
                                    int i47 = i46;
                                    mfqVar2.n(3);
                                    int iD4 = mfqVar2.d(4);
                                    mfqVar2.n(1);
                                    list = listR;
                                    if (iD4 > 0) {
                                        mfqVar2.n(6);
                                        if (mfqVar2.d(1) != 0) {
                                            i47 += 2;
                                        }
                                        mfqVar2.n(1);
                                    }
                                    int i48 = i47;
                                    str4 = str8;
                                    if (mfqVar2.a() > 7) {
                                        mfqVar2.n(7);
                                        String str11 = mfqVar2.d(1) != 0 ? "audio/eac3-joc" : "audio/eac3";
                                        mfqVar2.h();
                                        mfrVar.K(mfqVar2.b());
                                        mat matVar2 = new mat();
                                        matVar2.a = string2;
                                        matVar2.c(str11);
                                        matVar2.E = i48;
                                        matVar2.F = i45;
                                        matVar2.q = maoVarB;
                                        matVar2.d = str;
                                        matVar2.i = iD3;
                                        nszVar.b = new mau(matVar2);
                                        str3 = str2;
                                        i9 = iN2;
                                    }
                                } else {
                                    str4 = str8;
                                    list = listR;
                                    if (iE3 == 1684103988) {
                                        mfrVar.K(i10 + 8);
                                        String string3 = Integer.toString(i4);
                                        int i49 = nmw.a;
                                        mfq mfqVar3 = new mfq();
                                        mfqVar3.i(mfrVar);
                                        int iA = mfqVar3.a();
                                        int iD5 = mfqVar3.d(3);
                                        if (iD5 > 1) {
                                            throw new mby("Unsupported AC-4 DSI version: " + iD5, null, false, 1);
                                        }
                                        int iD6 = mfqVar3.d(7);
                                        int i50 = true != mfqVar3.p() ? 44100 : 48000;
                                        mfqVar3.n(4);
                                        int iD7 = mfqVar3.d(9);
                                        if (iD6 <= 1) {
                                            i14 = iD6;
                                            i15 = 1;
                                        } else {
                                            if (iD5 == 0) {
                                                throw new mby("Invalid AC-4 DSI version: 0", null, false, 1);
                                            }
                                            if (mfqVar3.p()) {
                                                mfqVar3.n(16);
                                                if (mfqVar3.p()) {
                                                    mfqVar3.n(128);
                                                }
                                            }
                                            i14 = iD6;
                                            i15 = 1;
                                        }
                                        if (iD5 == i15) {
                                            if (!nmw.e(mfqVar3)) {
                                                throw new mby("Invalid AC-4 DSI bitrate.", null, false, i15);
                                            }
                                            mfqVar3.h();
                                        }
                                        nmu nmuVar = new nmu();
                                        int i51 = iK;
                                        int i52 = 0;
                                        while (i52 < iD7) {
                                            if (iD5 == 0) {
                                                zP = mfqVar3.p();
                                                str6 = str2;
                                                i16 = iN2;
                                                iD = mfqVar3.d(5);
                                                iD2 = mfqVar3.d(5);
                                                i21 = 0;
                                                i22 = 0;
                                                z2 = false;
                                            } else {
                                                int i53 = iD7;
                                                int iD8 = mfqVar3.d(8);
                                                i16 = iN2;
                                                int iD9 = mfqVar3.d(8);
                                                str6 = str2;
                                                int iD10 = iD9 == 255 ? mfqVar3.d(16) + 255 : iD9;
                                                if (iD8 > 2) {
                                                    mfqVar3.n(iD10 * 8);
                                                    i52++;
                                                    iD7 = i53;
                                                    iN2 = i16;
                                                    str2 = str6;
                                                } else {
                                                    int iA2 = (iA - mfqVar3.a()) / 8;
                                                    int iD11 = mfqVar3.d(5);
                                                    i22 = iA2;
                                                    z2 = iD11 == 31;
                                                    i21 = iD10;
                                                    iD = iD11;
                                                    iD2 = iD8;
                                                    zP = false;
                                                }
                                            }
                                            nmuVar.f = iD2;
                                            if (zP || z2) {
                                                z3 = zP;
                                            } else {
                                                z3 = zP;
                                                if (iD == 6) {
                                                    int iD12 = mfqVar3.d(7);
                                                    for (int i54 = 0; i54 < iD12; i54++) {
                                                        mfqVar3.n(15);
                                                    }
                                                    if (iD2 <= 0) {
                                                        i17 = 8;
                                                        mfqVar3.h();
                                                        if (iD5 == 1) {
                                                            int iA3 = ((iA - mfqVar3.a()) / i17) - i22;
                                                            if (i21 < iA3) {
                                                                throw new mby("pres_bytes is smaller than presentation bytes read.", null, false, 1);
                                                            }
                                                            mfqVar3.o(i21 - iA3);
                                                        }
                                                        if (nmuVar.a && nmuVar.b == -1) {
                                                            throw new mby("Can't determine channel mode of presentation " + i52, null, false, 1);
                                                        }
                                                        if (nmuVar.a) {
                                                            int i55 = nmuVar.b;
                                                            boolean z4 = nmuVar.d;
                                                            int i56 = nmuVar.e;
                                                            switch (i55) {
                                                                case 0:
                                                                    i20 = 11;
                                                                    i19 = 1;
                                                                    break;
                                                                case 1:
                                                                    i20 = 11;
                                                                    i19 = 2;
                                                                    break;
                                                                case 2:
                                                                    i20 = 11;
                                                                    i19 = 3;
                                                                    break;
                                                                case 3:
                                                                    i20 = 11;
                                                                    i19 = 5;
                                                                    break;
                                                                case 4:
                                                                    i20 = 11;
                                                                    i19 = 6;
                                                                    break;
                                                                case 5:
                                                                case 7:
                                                                case 9:
                                                                    i20 = 11;
                                                                    i19 = 7;
                                                                    break;
                                                                case 6:
                                                                case 8:
                                                                case 10:
                                                                    i19 = i17;
                                                                    i20 = 11;
                                                                    break;
                                                                case 11:
                                                                    i20 = 11;
                                                                    i19 = 11;
                                                                    break;
                                                                case 12:
                                                                    i19 = 12;
                                                                    i20 = 11;
                                                                    break;
                                                                case 13:
                                                                    i20 = 11;
                                                                    i19 = 13;
                                                                    break;
                                                                case 14:
                                                                    i20 = 11;
                                                                    i19 = 14;
                                                                    break;
                                                                case 15:
                                                                    i20 = 11;
                                                                    i19 = 24;
                                                                    break;
                                                                default:
                                                                    i20 = 11;
                                                                    i19 = -1;
                                                                    break;
                                                            }
                                                            if (i55 == i20 || i55 == 12 || i55 == 13 || i55 == 14) {
                                                                if (!z4) {
                                                                    i19 -= 2;
                                                                }
                                                                if (i56 == 0) {
                                                                    i19 -= 4;
                                                                } else if (i56 == 1) {
                                                                    i19 -= 2;
                                                                }
                                                            }
                                                        } else {
                                                            i18 = nmuVar.c + 1;
                                                            if (nmuVar.g == 4 && i18 == 17) {
                                                                i19 = 21;
                                                            }
                                                            if (i18 > 0) {
                                                                throw new mby("Can't determine channel count of presentation.", null, false, 1);
                                                            }
                                                            String strI = mgb.I("ac-4.%02d.%02d.%02d", Integer.valueOf(i14), Integer.valueOf(nmuVar.f), Integer.valueOf(nmuVar.g));
                                                            mat matVar3 = new mat();
                                                            matVar3.a = string3;
                                                            matVar3.c("audio/ac4");
                                                            matVar3.E = i18;
                                                            matVar3.F = i50;
                                                            matVar3.q = maoVarB;
                                                            matVar3.d = str;
                                                            matVar3.j = strI;
                                                            nszVar.b = new mau(matVar3);
                                                            iK = i51;
                                                            i9 = i16;
                                                            str3 = str6;
                                                        }
                                                        i18 = i19;
                                                        if (i18 > 0) {
                                                        }
                                                    } else {
                                                        if (mfqVar3.p() && !nmw.e(mfqVar3)) {
                                                            throw new mby("Can't parse bitrate DSI.", null, false, 1);
                                                        }
                                                        if (mfqVar3.p()) {
                                                            mfqVar3.h();
                                                            mfqVar3.o(mfqVar3.d(16));
                                                            int iD13 = mfqVar3.d(5);
                                                            for (int i57 = 0; i57 < iD13; i57++) {
                                                                mfqVar3.n(3);
                                                                mfqVar3.n(8);
                                                            }
                                                            i17 = 8;
                                                        }
                                                        mfqVar3.h();
                                                        if (iD5 == 1) {
                                                        }
                                                        if (nmuVar.a) {
                                                            throw new mby("Can't determine channel mode of presentation " + i52, null, false, 1);
                                                        }
                                                        if (nmuVar.a) {
                                                        }
                                                        i18 = i19;
                                                        if (i18 > 0) {
                                                        }
                                                    }
                                                }
                                            }
                                            nmuVar.g = mfqVar3.d(3);
                                            if (mfqVar3.p()) {
                                                mfqVar3.n(5);
                                            }
                                            mfqVar3.n(2);
                                            if (iD5 == 1) {
                                                if (iD2 == 1) {
                                                    mfqVar3.n(2);
                                                } else if (iD2 == 2) {
                                                    iD2 = 2;
                                                    mfqVar3.n(2);
                                                }
                                            }
                                            mfqVar3.n(5);
                                            mfqVar3.n(10);
                                            if (iD5 == 1) {
                                                if (iD2 > 0) {
                                                    nmuVar.a = mfqVar3.p();
                                                }
                                                if (nmuVar.a) {
                                                    if (iD2 == 1) {
                                                        i26 = 1;
                                                    } else if (iD2 == 2) {
                                                        i26 = 2;
                                                    } else {
                                                        i23 = iD2;
                                                        mfqVar3.n(24);
                                                    }
                                                    int iD14 = mfqVar3.d(5);
                                                    if (iD14 >= 0 && iD14 <= 15) {
                                                        nmuVar.b = iD14;
                                                    }
                                                    if (iD14 >= 11 && iD14 <= 14) {
                                                        nmuVar.d = mfqVar3.p();
                                                        nmuVar.e = mfqVar3.d(2);
                                                    }
                                                    i23 = i26;
                                                    mfqVar3.n(24);
                                                } else {
                                                    i23 = iD2;
                                                }
                                                if (iD2 != 1) {
                                                    i24 = 2;
                                                    if (iD2 != 2) {
                                                        i25 = i23;
                                                        iD2 = i25;
                                                    }
                                                } else {
                                                    i24 = 2;
                                                }
                                                if (mfqVar3.p() && mfqVar3.p()) {
                                                    mfqVar3.n(i24);
                                                }
                                                if (mfqVar3.p()) {
                                                    mfqVar3.m();
                                                    int i58 = 8;
                                                    int iD15 = mfqVar3.d(8);
                                                    i25 = i23;
                                                    int i59 = 0;
                                                    while (i59 < iD15) {
                                                        mfqVar3.n(i58);
                                                        i59++;
                                                        i58 = 8;
                                                    }
                                                }
                                                iD2 = i25;
                                            }
                                            if (!z3 && !z2) {
                                                mfqVar3.m();
                                                if (iD == 0 || iD == 1 || iD == 2) {
                                                    if (iD2 == 0) {
                                                        for (int i60 = 0; i60 < 2; i60++) {
                                                            nmw.c(mfqVar3, nmuVar);
                                                        }
                                                        iD2 = 0;
                                                        mfqVar3.m();
                                                        if (mfqVar3.p()) {
                                                        }
                                                        if (iD2 <= 0) {
                                                        }
                                                    } else {
                                                        for (int i61 = 0; i61 < 2; i61++) {
                                                            nmw.d(mfqVar3, nmuVar);
                                                        }
                                                        mfqVar3.m();
                                                        if (mfqVar3.p()) {
                                                        }
                                                        if (iD2 <= 0) {
                                                        }
                                                    }
                                                } else if (iD != 3 && iD != 4) {
                                                    if (iD != 5) {
                                                        int iD16 = mfqVar3.d(7);
                                                        for (int i62 = 0; i62 < iD16; i62++) {
                                                            mfqVar3.n(8);
                                                        }
                                                    } else if (iD2 == 0) {
                                                        nmw.c(mfqVar3, nmuVar);
                                                        iD2 = 0;
                                                    } else {
                                                        int iD17 = mfqVar3.d(3);
                                                        for (int i63 = 0; i63 < iD17 + 2; i63++) {
                                                            nmw.d(mfqVar3, nmuVar);
                                                        }
                                                    }
                                                    mfqVar3.m();
                                                    if (mfqVar3.p()) {
                                                    }
                                                    if (iD2 <= 0) {
                                                    }
                                                } else if (iD2 == 0) {
                                                    for (int i64 = 0; i64 < 3; i64++) {
                                                        nmw.c(mfqVar3, nmuVar);
                                                    }
                                                    iD2 = 0;
                                                    mfqVar3.m();
                                                    if (mfqVar3.p()) {
                                                    }
                                                    if (iD2 <= 0) {
                                                    }
                                                } else {
                                                    for (int i65 = 0; i65 < 3; i65++) {
                                                        nmw.d(mfqVar3, nmuVar);
                                                    }
                                                    mfqVar3.m();
                                                    if (mfqVar3.p()) {
                                                    }
                                                    if (iD2 <= 0) {
                                                    }
                                                }
                                            } else if (iD2 == 0) {
                                                nmw.c(mfqVar3, nmuVar);
                                                iD2 = 0;
                                                mfqVar3.m();
                                                if (mfqVar3.p()) {
                                                }
                                                if (iD2 <= 0) {
                                                }
                                            } else {
                                                nmw.d(mfqVar3, nmuVar);
                                                mfqVar3.m();
                                                if (mfqVar3.p()) {
                                                }
                                                if (iD2 <= 0) {
                                                }
                                            }
                                        }
                                        str6 = str2;
                                        i16 = iN2;
                                        i17 = 8;
                                        if (nmuVar.a) {
                                        }
                                        i18 = i19;
                                        if (i18 > 0) {
                                        }
                                    } else {
                                        str5 = str2;
                                        int i66 = iN2;
                                        int i67 = iK;
                                        if (iE3 != 1684892784) {
                                            if (iE3 == 1684305011 || iE3 == 1969517683) {
                                                mat matVar4 = new mat();
                                                matVar4.b(i4);
                                                str3 = str5;
                                                matVar4.c(str3);
                                                i9 = i66;
                                                matVar4.E = i9;
                                                iK = i67;
                                                matVar4.F = iK;
                                                matVar4.q = maoVarB;
                                                matVar4.d = str;
                                                nszVar.b = new mau(matVar4);
                                            } else if (iE3 == 1682927731) {
                                                int i68 = i8 - 8;
                                                byte[] bArr6 = b;
                                                int length2 = bArr6.length;
                                                byte[] bArrCopyOf = Arrays.copyOf(bArr6, length2 + i68);
                                                mfrVar.K(i10 + 8);
                                                mfrVar.F(bArrCopyOf, length2, i68);
                                                listR = nom.c(bArrCopyOf);
                                                nstVarL = nstVar;
                                                nsvVar = nsvVar2;
                                                str8 = str4;
                                                iK = i67;
                                                iN2 = i66;
                                            } else {
                                                if (iE3 == 1684425825) {
                                                    byte[] bArr7 = new byte[i8 - 8];
                                                    bArr7[0] = 102;
                                                    bArr7[1] = 76;
                                                    bArr7[2] = 97;
                                                    bArr7[3] = 67;
                                                    mfrVar.K(i10 + 12);
                                                    mfrVar.F(bArr7, 4, i8 - 12);
                                                    listR = ekgb.r(bArr7);
                                                } else if (iE3 == 1634492771) {
                                                    int i69 = i8 - 12;
                                                    byte[] bArr8 = new byte[i69];
                                                    mfrVar.K(i10 + 12);
                                                    mfrVar.F(bArr8, 0, i69);
                                                    byte[] bArr9 = mek.a;
                                                    mfr mfrVar3 = new mfr(bArr8);
                                                    mfrVar3.K(9);
                                                    int iJ5 = mfrVar3.j();
                                                    mfrVar3.K(20);
                                                    Pair pairCreate = Pair.create(Integer.valueOf(mfrVar3.m()), Integer.valueOf(iJ5));
                                                    int iIntValue2 = ((Integer) pairCreate.first).intValue();
                                                    int iIntValue3 = ((Integer) pairCreate.second).intValue();
                                                    listR = ekgb.r(bArr8);
                                                    nsvVar = nsvVar2;
                                                    iN2 = iIntValue3;
                                                    iK = iIntValue2;
                                                    str8 = str4;
                                                    i12 = 0;
                                                    nstVarL = nstVar;
                                                } else if (iE3 == 1767990114) {
                                                    mfrVar.K(i10 + 9);
                                                    long j = 0;
                                                    for (int i70 = 0; i70 < 9; i70++) {
                                                        if (mfrVar.b == mfrVar.c) {
                                                            throw new IllegalStateException("Attempting to read a byte over the limit.");
                                                        }
                                                        long j2 = mfrVar.j();
                                                        j |= (j2 & 127) << (i70 * 7);
                                                        if ((j2 & 128) == 0) {
                                                            int iA4 = eonc.a(j);
                                                            byte[] bArr10 = new byte[iA4];
                                                            mfrVar.F(bArr10, 0, iA4);
                                                            listR = ekgb.r(bArr10);
                                                        }
                                                    }
                                                    int iA42 = eonc.a(j);
                                                    byte[] bArr102 = new byte[iA42];
                                                    mfrVar.F(bArr102, 0, iA42);
                                                    listR = ekgb.r(bArr102);
                                                } else {
                                                    iK = i67;
                                                    i9 = i66;
                                                    str3 = str5;
                                                }
                                                nstVarL = nstVar;
                                                nsvVar = nsvVar2;
                                                str8 = str4;
                                                iK = i67;
                                                iN2 = i66;
                                                i12 = 0;
                                            }
                                            i12 = 0;
                                            nstVarL = nstVar;
                                            nsvVar = nsvVar2;
                                            str5 = str3;
                                            iN2 = i9;
                                            listR = list;
                                        } else {
                                            if (iE <= 0) {
                                                throw new mby(a.g(iE, "Invalid sample rate for Dolby TrueHD MLP stream: "), null, true, 1);
                                            }
                                            nstVarL = nstVar;
                                            nsvVar = nsvVar2;
                                            iK = iE;
                                            listR = list;
                                            str8 = str4;
                                            iN2 = 2;
                                        }
                                        i12 = 0;
                                    }
                                }
                            }
                            i12 = 0;
                            nstVarL = nstVar;
                            nsvVar = nsvVar2;
                            str5 = str3;
                            iN2 = i9;
                            listR = list;
                        }
                    }
                    i13 = -1;
                    if (i11 != i13) {
                    }
                    i12 = 0;
                    nstVarL = nstVar;
                    nsvVar = nsvVar2;
                    str5 = str3;
                    iN2 = i9;
                    listR = list;
                }
                str8 = str4;
            }
            nstVar = nstVarL;
            i30 = i12;
            i6 = i7;
            str2 = str5;
            i33 = i10 + i8;
            i29 = i3;
        }
        String str12 = str2;
        int i71 = i6;
        String str13 = str8;
        int i72 = iN2;
        List list2 = listR;
        nsv nsvVar3 = nsvVar;
        if (nszVar.b != null || str12 == null) {
            return;
        }
        mat matVar5 = new mat();
        matVar5.b(i4);
        matVar5.c(str12);
        matVar5.j = str13;
        matVar5.E = i72;
        matVar5.F = iK;
        matVar5.G = i71;
        matVar5.p = list2;
        matVar5.q = maoVarB;
        matVar5.d = str;
        if (nsvVar3 != null) {
            matVar5.h = eonc.f(nsvVar3.c);
            matVar5.i = eonc.f(nsvVar3.d);
        } else if (nstVar != null) {
            nst nstVar2 = nstVar;
            matVar5.h = eonc.f(nstVar2.a);
            matVar5.i = eonc.f(nstVar2.b);
        }
        nszVar.b = new mau(matVar5);
    }
}
