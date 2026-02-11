package defpackage;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eomq {
    private static final char[] b = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    private static final ejvf c = ejvf.m("-_.*").g(new ejuu('0', '9')).g(new ejuu('A', 'Z')).g(new ejuu('a', 'z'));
    public static final Charset a = StandardCharsets.UTF_8;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(String str, Charset charset) {
        char c2;
        char c3;
        int i;
        int i2;
        int codePoint;
        int i3;
        char[] cArr;
        if (charset.equals(a)) {
            ekqm ekqmVar = eomj.a;
            str.getClass();
            int i4 = 0;
            while (i4 < str.length()) {
                char cCharAt = str.charAt(i4);
                eomn eomnVar = (eomn) ekqmVar;
                boolean[] zArr = eomnVar.d;
                if (cCharAt >= zArr.length || !zArr[cCharAt]) {
                    int length = str.length();
                    char[] cArrA = ekqq.a();
                    int i5 = 0;
                    int i6 = 0;
                    while (i4 < length) {
                        if (i4 >= length) {
                            throw new IndexOutOfBoundsException("Index exceeds specified range");
                        }
                        int i7 = i4 + 1;
                        char cCharAt2 = str.charAt(i4);
                        if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                            c3 = '%';
                            i = 0;
                            i2 = 1;
                            codePoint = cCharAt2;
                        } else {
                            c3 = '%';
                            i = 0;
                            i2 = 1;
                            if (cCharAt2 > 56319) {
                                throw new IllegalArgumentException("Unexpected low surrogate character '" + cCharAt2 + "' with value " + ((int) cCharAt2) + " at index " + i4 + " in '" + str + "'");
                            }
                            if (i7 == length) {
                                codePoint = -cCharAt2;
                            } else {
                                char cCharAt3 = str.charAt(i7);
                                if (!Character.isLowSurrogate(cCharAt3)) {
                                    throw new IllegalArgumentException("Expected low surrogate but got char '" + cCharAt3 + "' with value " + ((int) cCharAt3) + " at index " + i7 + " in '" + str + "'");
                                }
                                codePoint = Character.toCodePoint(cCharAt2, cCharAt3);
                            }
                        }
                        if (codePoint < 0) {
                            throw new IllegalArgumentException("Trailing high surrogate at end of input");
                        }
                        if (codePoint < zArr.length && zArr[codePoint]) {
                            cArr = null;
                        } else if (codePoint == 32 && eomnVar.c) {
                            cArr = eomn.a;
                        } else if (codePoint <= 127) {
                            cArr = new char[3];
                            cArr[i] = c3;
                            char[] cArr2 = eomn.b;
                            cArr[2] = cArr2[codePoint & 15];
                            cArr[i2] = cArr2[codePoint >>> 4];
                        } else if (codePoint <= 2047) {
                            cArr = new char[6];
                            cArr[i] = c3;
                            cArr[3] = c3;
                            char[] cArr3 = eomn.b;
                            cArr[5] = cArr3[codePoint & 15];
                            cArr[4] = cArr3[(3 & (codePoint >>> 4)) | 8];
                            cArr[2] = cArr3[(codePoint >>> 6) & 15];
                            cArr[i2] = cArr3[(codePoint >>> 10) | 12];
                        } else {
                            i3 = 2;
                            if (codePoint <= 65535) {
                                cArr = new char[9];
                                cArr[i] = c3;
                                cArr[i2] = 'E';
                                cArr[3] = c3;
                                cArr[6] = c3;
                                char[] cArr4 = eomn.b;
                                cArr[8] = cArr4[codePoint & 15];
                                cArr[7] = cArr4[((codePoint >>> 4) & 3) | 8];
                                cArr[5] = cArr4[(codePoint >>> 6) & 15];
                                cArr[4] = cArr4[((codePoint >>> 10) & 3) | 8];
                                cArr[2] = cArr4[codePoint >>> 12];
                            } else {
                                if (codePoint > 1114111) {
                                    throw new IllegalArgumentException(a.g(codePoint, "Invalid unicode character value "));
                                }
                                cArr = new char[12];
                                cArr[i] = c3;
                                cArr[i2] = 'F';
                                cArr[3] = c3;
                                cArr[6] = c3;
                                cArr[9] = c3;
                                char[] cArr5 = eomn.b;
                                cArr[11] = cArr5[codePoint & 15];
                                cArr[10] = cArr5[((codePoint >>> 4) & 3) | 8];
                                cArr[8] = cArr5[(codePoint >>> 6) & 15];
                                cArr[7] = cArr5[((codePoint >>> 10) & 3) | 8];
                                cArr[5] = cArr5[(codePoint >>> 12) & 15];
                                cArr[4] = cArr5[((codePoint >>> 16) & 3) | 8];
                                cArr[2] = cArr5[codePoint >>> 18];
                            }
                            int i8 = i2;
                            int i9 = (i8 == Character.isSupplementaryCodePoint(codePoint) ? i8 : i3) + i4;
                            if (cArr != null) {
                                int i10 = i4 - i5;
                                int i11 = i6 + i10;
                                int length2 = cArrA.length;
                                int length3 = cArr.length;
                                int i12 = i11 + length3;
                                if (length2 < i12) {
                                    cArrA = ekqr.a(cArrA, i6, i12 + (length - i4) + 32);
                                }
                                if (i10 > 0) {
                                    str.getChars(i5, i4, cArrA, i6);
                                    i6 = i11;
                                }
                                System.arraycopy(cArr, i, cArrA, i6, length3);
                                i6 += length3;
                                i5 = i9;
                            }
                            i4 = i9;
                            while (i4 < length) {
                                char cCharAt4 = str.charAt(i4);
                                if (cCharAt4 >= zArr.length || !zArr[cCharAt4]) {
                                    break;
                                }
                                i4++;
                            }
                        }
                        i3 = 2;
                        int i82 = i2;
                        int i92 = (i82 == Character.isSupplementaryCodePoint(codePoint) ? i82 : i3) + i4;
                        if (cArr != null) {
                        }
                        i4 = i92;
                        while (i4 < length) {
                        }
                    }
                    int i13 = length - i5;
                    if (i13 > 0) {
                        int i14 = i13 + i6;
                        if (cArrA.length < i14) {
                            cArrA = ekqr.a(cArrA, i6, i14);
                        }
                        str.getChars(i5, length, cArrA, i6);
                        i6 = i14;
                    }
                    return new String(cArrA, 0, i6);
                }
                i4++;
            }
        } else {
            int i15 = 0;
            char c4 = '%';
            int length4 = str.length();
            StringBuilder sb = new StringBuilder(length4 + length4);
            byte[] bytes = str.getBytes(charset);
            int length5 = bytes.length;
            boolean z = false;
            int i16 = 0;
            while (i15 < length5) {
                byte b2 = bytes[i15];
                int i17 = b2 & 255;
                char c5 = (char) i17;
                if (c.c(c5)) {
                    sb.append(c5);
                    i16++;
                    c2 = c4;
                } else if (i17 == 32) {
                    sb.append('+');
                    i16++;
                    c2 = c4;
                    z = true;
                } else {
                    c2 = c4;
                    sb.append(c2);
                    char[] cArr6 = b;
                    sb.append(cArr6[i17 >> 4]);
                    sb.append(cArr6[b2 & 15]);
                    i16 += 3;
                }
                i15++;
                c4 = c2;
            }
            if (z || i16 != str.length()) {
                return sb.toString();
            }
        }
        return str;
    }
}
