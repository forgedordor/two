package defpackage;

import java.util.ArrayList;
import org.chromium.net.NetError;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ipi {
    private float[] a = new float[64];

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:346:0x056a */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:357:0x0699 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:360:0x0103 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0402  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0416  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x041b  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x043d A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r23v0 */
    /* JADX WARN: Type inference failed for: r23v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r23v2 */
    /* JADX WARN: Type inference failed for: r23v4 */
    /* JADX WARN: Type inference failed for: r23v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r23v6 */
    /* JADX WARN: Type inference failed for: r24v0 */
    /* JADX WARN: Type inference failed for: r24v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r24v2 */
    /* JADX WARN: Type inference failed for: r24v4 */
    /* JADX WARN: Type inference failed for: r24v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r24v6 */
    /* JADX WARN: Type inference failed for: r28v3 */
    /* JADX WARN: Type inference failed for: r28v4, types: [long] */
    /* JADX WARN: Type inference failed for: r28v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ ArrayList a(ipi ipiVar, String str) {
        int length;
        int i;
        int i2;
        char cCharAt;
        char c;
        int i3;
        int i4;
        int i5;
        float f;
        long j;
        int i6;
        boolean z;
        char c2;
        char cCharAt2;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        boolean z2;
        int i15;
        long j2;
        int iFloatToRawIntBits;
        long jFloatToRawIntBits;
        int i16;
        long j3;
        int i17;
        int i18;
        int i19;
        int i20;
        float fIntBitsToFloat;
        ArrayList arrayList = new ArrayList();
        int i21 = 0;
        while (true) {
            length = str.length();
            i = 32;
            if (i21 >= length || fdbq.a(str.charAt(i21), 32) > 0) {
                break;
            }
            i21++;
        }
        while (length > i21) {
            int i22 = length - 1;
            if (fdbq.a(str.charAt(i22), 32) > 0) {
                break;
            }
            length = i22;
        }
        int i23 = 0;
        while (i21 < length) {
            while (true) {
                i2 = i21 + 1;
                cCharAt = str.charAt(i21);
                int i24 = cCharAt | ' ';
                if ((i24 - 97) * (i24 + NetError.ERR_ALPN_NEGOTIATION_FAILED) > 0 || i24 == 101) {
                    if (i2 >= length) {
                        cCharAt = 0;
                    } else {
                        i21 = i2;
                    }
                }
            }
            if (cCharAt != 0) {
                if ((cCharAt | ' ') != 122) {
                    i23 = 0;
                    while (true) {
                        if (i2 >= length || fdbq.a(str.charAt(i2), i) > 0) {
                            float[] fArr = ioc.a;
                            if (i2 == length) {
                                int i25 = i;
                                jFloatToRawIntBits = (i2 << i25) | (Float.floatToRawIntBits(Float.NaN) & 4294967295L);
                                i3 = length;
                                i4 = i25;
                                j = 4294967295L;
                                i11 = i23;
                                i5 = 0;
                            } else {
                                int i26 = i;
                                int i27 = i23;
                                char cCharAt3 = str.charAt(i2);
                                boolean z3 = cCharAt3 == '-';
                                i5 = 0;
                                if (z3) {
                                    int i28 = i2 + 1;
                                    if (i28 == length) {
                                        jFloatToRawIntBits = (i28 << i26) | (Float.floatToRawIntBits(Float.NaN) & 4294967295L);
                                        i3 = length;
                                        i4 = i26;
                                        j = 4294967295L;
                                    } else {
                                        i4 = i26;
                                        char cCharAt4 = str.charAt(i28);
                                        j = 4294967295L;
                                        if (((char) (cCharAt4 - '0')) >= '\n' && cCharAt4 != '.') {
                                            jFloatToRawIntBits = (i28 << i4) | (Float.floatToRawIntBits(Float.NaN) & 4294967295L);
                                            i3 = length;
                                        } else {
                                            i6 = i28;
                                            cCharAt3 = cCharAt4;
                                        }
                                    }
                                    i11 = i27;
                                } else {
                                    i4 = i26;
                                    j = 4294967295L;
                                    i6 = i2;
                                }
                                int length2 = str.length();
                                int i29 = i6;
                                long j4 = 0;
                                while (true) {
                                    if (i29 != length) {
                                        f = 0.0f;
                                        int i30 = cCharAt3 - '0';
                                        z = 1;
                                        if (((char) i30) < '\n') {
                                            long j5 = j4 * 10;
                                            i29++;
                                            cCharAt3 = i29 < length2 ? str.charAt(i29) : (char) 0;
                                            j4 = j5 + i30;
                                        }
                                    } else {
                                        f = 0.0f;
                                        z = 1;
                                    }
                                }
                                int i31 = i29 - i6;
                                if (i29 == length || cCharAt3 != '.') {
                                    c2 = '0';
                                    cCharAt2 = cCharAt3;
                                    i7 = i29;
                                    i8 = i7;
                                    i9 = 0;
                                    i10 = i31;
                                } else {
                                    int i32 = i29 + 1;
                                    int i33 = i32;
                                    c2 = '0';
                                    while (true) {
                                        if (length - i33 >= 4) {
                                            i19 = i31;
                                            long jCharAt = str.charAt(i33) | (str.charAt(i33 + 1) << 16) | (str.charAt(i33 + 2) << i4) | (str.charAt(i33 + 3) << 48);
                                            long j6 = jCharAt + 19703549022044230L;
                                            long j7 = jCharAt - 13511005043687472L;
                                            int i34 = ((j6 | j7) & (-35747867511423104L)) != 0 ? -1 : (int) ((j7 * 281475406208040961L) >>> 48);
                                            if (i34 >= 0) {
                                                i33 += 4;
                                                j4 = (j4 * 10000) + i34;
                                                i31 = i19;
                                            }
                                        } else {
                                            i19 = i31;
                                        }
                                    }
                                    cCharAt2 = i33 < length2 ? str.charAt(i33) : (char) 0;
                                    while (true) {
                                        if (i33 != length) {
                                            int i35 = cCharAt2 - '0';
                                            i20 = i33;
                                            if (((char) i35) < '\n') {
                                                long j8 = j4 * 10;
                                                i33 = i20 + 1;
                                                cCharAt2 = i33 < length2 ? str.charAt(i33) : (char) 0;
                                                j4 = j8 + i35;
                                            }
                                        } else {
                                            i20 = i33;
                                        }
                                    }
                                    int i36 = i32 - i20;
                                    i10 = i19 - i36;
                                    i8 = i32;
                                    i9 = i36;
                                    i7 = i20;
                                }
                                if (i10 == 0) {
                                    jFloatToRawIntBits = (i7 << i4) | (Float.floatToRawIntBits(Float.NaN) & j);
                                    i3 = length;
                                    i11 = i27;
                                    c = cCharAt;
                                    fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits & j));
                                    int i37 = (int) (jFloatToRawIntBits >>> i4);
                                    if (Float.isNaN(fIntBitsToFloat)) {
                                        i2 = i37;
                                        i23 = i11;
                                    } else {
                                        float[] fArr2 = ipiVar.a;
                                        i23 = i11 + 1;
                                        fArr2[i11] = fIntBitsToFloat;
                                        int length3 = fArr2.length;
                                        if (i23 >= length3) {
                                            float[] fArr3 = new float[i23 + i23];
                                            ipiVar.a = fArr3;
                                            fcur.k(fArr2, fArr3, length3);
                                        }
                                        i2 = i37;
                                    }
                                    while (i2 < i3 && str.charAt(i2) == ',') {
                                        i2++;
                                    }
                                    if (i2 < i3 && !Float.isNaN(fIntBitsToFloat)) {
                                        length = i3;
                                        cCharAt = c;
                                        i = i4;
                                    }
                                } else {
                                    int i38 = i9;
                                    if ((cCharAt2 | ' ') == 101) {
                                        int i39 = i7 + 1;
                                        char cCharAt5 = i39 < length2 ? str.charAt(i39) : (char) 0;
                                        boolean z4 = cCharAt5 == '-' ? z : false;
                                        boolean z5 = z4;
                                        int i40 = (z4 || cCharAt5 == '+') ? i7 + 2 : i39;
                                        char cCharAt6 = str.charAt(i40);
                                        i13 = 0;
                                        while (true) {
                                            i18 = i40;
                                            if (i40 != length) {
                                                int i41 = cCharAt6 - '0';
                                                i11 = i27;
                                                if (((char) i41) < '\n') {
                                                    if (i13 < 1024) {
                                                        i13 = (i13 * 10) + i41;
                                                    }
                                                    int i42 = i18 + 1;
                                                    if (i42 < length2) {
                                                        char cCharAt7 = str.charAt(i42);
                                                        i40 = i42;
                                                        i27 = i11;
                                                        cCharAt6 = cCharAt7;
                                                    } else {
                                                        i40 = i42;
                                                        i27 = i11;
                                                        cCharAt6 = 0;
                                                    }
                                                }
                                            } else {
                                                i11 = i27;
                                            }
                                        }
                                        if (z5) {
                                            i13 = -i13;
                                        }
                                        i38 += i13;
                                        i12 = i18;
                                    } else {
                                        i11 = i27;
                                        i12 = i7;
                                        i13 = 0;
                                    }
                                    if (i10 > 19) {
                                        char cCharAt8 = str.charAt(i6);
                                        int i43 = i6;
                                        while (true) {
                                            i16 = i13;
                                            if (i12 != length) {
                                                if (cCharAt8 == c2) {
                                                    i10--;
                                                } else if (cCharAt8 != '.') {
                                                }
                                                int i44 = i43 + 1;
                                                if (i44 < length2) {
                                                    i43 = i44;
                                                    cCharAt8 = str.charAt(i44);
                                                } else {
                                                    i43 = i44;
                                                    cCharAt8 = 0;
                                                }
                                                i13 = i16;
                                                c2 = '0';
                                            }
                                        }
                                        if (i10 > 19) {
                                            c = cCharAt;
                                            i3 = length;
                                            i14 = i2;
                                            char cCharAt9 = str.charAt(i6);
                                            j2 = 0;
                                            while (true) {
                                                if (i6 != i29 && Long.compare(j2 ^ Long.MIN_VALUE, 1000000000000000000L ^ Long.MIN_VALUE) < 0) {
                                                    long j9 = j2 * 10;
                                                    int i45 = cCharAt9 - '0';
                                                    i6++;
                                                    cCharAt9 = i6 < length2 ? str.charAt(i6) : (char) 0;
                                                    j2 = j9 + i45;
                                                }
                                            }
                                            if (Long.compare(j2 ^ Long.MIN_VALUE, 1000000000000000000L ^ Long.MIN_VALUE) >= 0) {
                                                i17 = (i29 - i6) + i16;
                                            } else {
                                                char cCharAt10 = str.charAt(i8);
                                                int i46 = i8;
                                                for (j3 = 1000000000000000000L; i46 != i7 && Long.compare(j2 ^ Long.MIN_VALUE, j3 ^ Long.MIN_VALUE) < 0; j3 = 1000000000000000000L) {
                                                    i46++;
                                                    j2 = (j2 * 10) + (cCharAt10 - '0');
                                                    cCharAt10 = i46 < length2 ? str.charAt(i46) : (char) 0;
                                                }
                                                i17 = (i8 - i46) + i16;
                                            }
                                            i15 = i17;
                                            z2 = z;
                                        } else {
                                            c = cCharAt;
                                            i3 = length;
                                            i14 = i2;
                                            z2 = false;
                                            i15 = i38;
                                            j2 = j4;
                                        }
                                        long j10 = i12 << i4;
                                        if (i15 >= -10 && i15 < 11 && !z2 && Long.compare(j2 ^ Long.MIN_VALUE, 16777216 ^ Long.MIN_VALUE) <= 0) {
                                            float f2 = j2;
                                            float f3 = i15 < 0 ? f2 / ioc.a[-i15] : f2 * ioc.a[i15];
                                            if (z3) {
                                                f3 = -f3;
                                            }
                                            iFloatToRawIntBits = Float.floatToRawIntBits(f3);
                                        } else if (j2 == 0) {
                                            iFloatToRawIntBits = Float.floatToRawIntBits(f);
                                        } else if (i15 < -126 || i15 >= 128) {
                                            String strSubstring = str.substring(i14, i12);
                                            strSubstring.getClass();
                                            iFloatToRawIntBits = Float.floatToRawIntBits(Float.parseFloat(strSubstring));
                                        } else {
                                            long j11 = ioc.b[i15 + 325];
                                            int iNumberOfLeadingZeros = Long.numberOfLeadingZeros(j2);
                                            long j12 = j2 << iNumberOfLeadingZeros;
                                            long j13 = j12 & j;
                                            long j14 = j12 >>> i4;
                                            long j15 = j11 & j;
                                            long j16 = j11 >>> i4;
                                            long j17 = (j13 * j15) >>> i4;
                                            long j18 = j13 * j16;
                                            long j19 = (j14 * j16) + ((((j15 * j14) + j17) + (j18 & j)) >>> i4) + (j18 >>> i4);
                                            int i47 = (int) (j19 >>> 63);
                                            int i48 = iNumberOfLeadingZeros + (i47 ^ 1);
                                            long j20 = 511 & j19;
                                            if (j20 != 511) {
                                                long j21 = j19 >>> (i47 + 9);
                                                if (j20 == 0 && (j21 & 3) == 1) {
                                                    String strSubstring2 = str.substring(i14, i12);
                                                    strSubstring2.getClass();
                                                    iFloatToRawIntBits = Float.floatToRawIntBits(Float.parseFloat(strSubstring2));
                                                } else {
                                                    long j22 = (j21 + 1) >>> z;
                                                    if (j22 >= 9007199254740992L) {
                                                        i48--;
                                                        j22 = 4503599627370496L;
                                                    }
                                                    long j23 = j22;
                                                    long j24 = (((i15 * 217706) >> 16) + 1087) - i48;
                                                    if (j24 < 1 || j24 > 2046) {
                                                        String strSubstring3 = str.substring(i14, i12);
                                                        strSubstring3.getClass();
                                                        iFloatToRawIntBits = Float.floatToRawIntBits(Float.parseFloat(strSubstring3));
                                                    } else {
                                                        iFloatToRawIntBits = Float.floatToRawIntBits((float) Double.longBitsToDouble((j23 & (-4503599627370497L)) | (j24 << 52) | (z == z3 ? Long.MIN_VALUE : 0L)));
                                                    }
                                                }
                                            }
                                        }
                                        jFloatToRawIntBits = j10 | (iFloatToRawIntBits & j);
                                        fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits & j));
                                        int i372 = (int) (jFloatToRawIntBits >>> i4);
                                        if (Float.isNaN(fIntBitsToFloat)) {
                                        }
                                        while (i2 < i3) {
                                            i2++;
                                        }
                                        if (i2 < i3) {
                                        }
                                    }
                                }
                            }
                            f = 0.0f;
                            c = cCharAt;
                            fIntBitsToFloat = Float.intBitsToFloat((int) (jFloatToRawIntBits & j));
                            int i3722 = (int) (jFloatToRawIntBits >>> i4);
                            if (Float.isNaN(fIntBitsToFloat)) {
                            }
                            while (i2 < i3) {
                            }
                            if (i2 < i3) {
                            }
                        } else {
                            i2++;
                        }
                    }
                } else {
                    c = cCharAt;
                    i3 = length;
                    i4 = i;
                    i5 = 0;
                    f = 0.0f;
                }
                i21 = i2;
                float[] fArr4 = ipiVar.a;
                int i49 = 2;
                switch (c) {
                    case 'A':
                        int i50 = i23 - 7;
                        for (int i51 = i5; i51 <= i50; i51 += 7) {
                            arrayList.add(new ion(fArr4[i51], fArr4[i51 + 1], fArr4[i51 + 2], Float.compare(fArr4[i51 + 3], 0.0f) != 0 ? 1 : i5, Float.compare(fArr4[i51 + 4], 0.0f) != 0 ? 1 : i5, fArr4[i51 + 5], fArr4[i51 + 6]));
                        }
                        break;
                    case 'C':
                        int i52 = i23 - 6;
                        for (int i53 = i5; i53 <= i52; i53 += 6) {
                            arrayList.add(new iop(fArr4[i53], fArr4[i53 + 1], fArr4[i53 + 2], fArr4[i53 + 3], fArr4[i53 + 4], fArr4[i53 + 5]));
                        }
                        break;
                    case 'H':
                        int i54 = i23 - 1;
                        for (int i55 = i5; i55 <= i54; i55++) {
                            arrayList.add(new ioq(fArr4[i55]));
                        }
                        break;
                    case 'L':
                        int i56 = i23 - 2;
                        for (int i57 = i5; i57 <= i56; i57 += 2) {
                            arrayList.add(new ior(fArr4[i57], fArr4[i57 + 1]));
                        }
                        break;
                    case 'M':
                        int i58 = i23 - 2;
                        if (i58 >= 0) {
                            arrayList.add(new ios(fArr4[i5], fArr4[1]));
                            while (i49 <= i58) {
                                arrayList.add(new ior(fArr4[i49], fArr4[i49 + 1]));
                                i49 += 2;
                            }
                            break;
                        }
                        break;
                    case 'Q':
                        int i59 = i23 - 4;
                        for (int i60 = i5; i60 <= i59; i60 += 4) {
                            arrayList.add(new iot(fArr4[i60], fArr4[i60 + 1], fArr4[i60 + 2], fArr4[i60 + 3]));
                        }
                        break;
                    case 'S':
                        int i61 = i23 - 4;
                        for (int i62 = i5; i62 <= i61; i62 += 4) {
                            arrayList.add(new iou(fArr4[i62], fArr4[i62 + 1], fArr4[i62 + 2], fArr4[i62 + 3]));
                        }
                        break;
                    case 'T':
                        int i63 = i23 - 2;
                        for (int i64 = i5; i64 <= i63; i64 += 2) {
                            arrayList.add(new iov(fArr4[i64], fArr4[i64 + 1]));
                        }
                        break;
                    case 'V':
                        int i65 = i23 - 1;
                        for (int i66 = i5; i66 <= i65; i66++) {
                            arrayList.add(new ipg(fArr4[i66]));
                        }
                        break;
                    case 'Z':
                    case 'z':
                        arrayList.add(ioo.a);
                        break;
                    case 'a':
                        int i67 = i23 - 7;
                        int i68 = i5;
                        while (i68 <= i67) {
                            float f4 = f;
                            arrayList.add(new iox(fArr4[i68], fArr4[i68 + 1], fArr4[i68 + 2], Float.compare(fArr4[i68 + 3], f4) != 0 ? 1 : i5, Float.compare(fArr4[i68 + 4], f4) != 0 ? 1 : i5, fArr4[i68 + 5], fArr4[i68 + 6]));
                            i68 += 7;
                            f = 0.0f;
                        }
                        break;
                    case 'c':
                        int i69 = i23 - 6;
                        for (int i70 = i5; i70 <= i69; i70 += 6) {
                            arrayList.add(new ioy(fArr4[i70], fArr4[i70 + 1], fArr4[i70 + 2], fArr4[i70 + 3], fArr4[i70 + 4], fArr4[i70 + 5]));
                        }
                        break;
                    case 'h':
                        int i71 = i23 - 1;
                        for (int i72 = i5; i72 <= i71; i72++) {
                            arrayList.add(new ioz(fArr4[i72]));
                        }
                        break;
                    case 'l':
                        int i73 = i23 - 2;
                        for (int i74 = i5; i74 <= i73; i74 += 2) {
                            arrayList.add(new ipa(fArr4[i74], fArr4[i74 + 1]));
                        }
                        break;
                    case 'm':
                        int i75 = i23 - 2;
                        if (i75 >= 0) {
                            arrayList.add(new ipb(fArr4[i5], fArr4[1]));
                            while (i49 <= i75) {
                                arrayList.add(new ipa(fArr4[i49], fArr4[i49 + 1]));
                                i49 += 2;
                            }
                            break;
                        }
                        break;
                    case 'q':
                        int i76 = i23 - 4;
                        for (int i77 = i5; i77 <= i76; i77 += 4) {
                            arrayList.add(new ipc(fArr4[i77], fArr4[i77 + 1], fArr4[i77 + 2], fArr4[i77 + 3]));
                        }
                        break;
                    case 's':
                        int i78 = i23 - 4;
                        for (int i79 = i5; i79 <= i78; i79 += 4) {
                            arrayList.add(new ipd(fArr4[i79], fArr4[i79 + 1], fArr4[i79 + 2], fArr4[i79 + 3]));
                        }
                        break;
                    case 't':
                        int i80 = i23 - 2;
                        for (int i81 = i5; i81 <= i80; i81 += 2) {
                            arrayList.add(new ipe(fArr4[i81], fArr4[i81 + 1]));
                        }
                        break;
                    case 'v':
                        int i82 = i23 - 1;
                        for (int i83 = i5; i83 <= i82; i83++) {
                            arrayList.add(new ipf(fArr4[i83]));
                        }
                        break;
                    default:
                        throw new IllegalArgumentException("Unknown command for: " + c);
                }
                length = i3;
                i = i4;
            } else {
                i21 = i2;
            }
        }
        return arrayList;
    }
}
