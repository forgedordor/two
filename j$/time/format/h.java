package j$.time.format;

import j$.time.temporal.ChronoField;

/* loaded from: classes9.dex */
public final class h implements InterfaceC0031e {
    public final /* synthetic */ int a;
    public final Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ h(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(StringBuilder sb, int i) {
        sb.append((char) ((i / 10) + 48));
        sb.append((char) ((i % 10) + 48));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int b(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if (cCharAt < '0' || cCharAt > '9') {
            return -1;
        }
        return cCharAt - '0';
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // j$.time.format.InterfaceC0031e
    public final boolean f(x xVar, StringBuilder sb) {
        switch (this.a) {
            case 0:
                Long lA = xVar.a(ChronoField.OFFSET_SECONDS);
                if (lA != null) {
                    sb.append("GMT");
                    int iK = j$.desugar.sun.nio.fs.g.K(lA.longValue());
                    if (iK != 0) {
                        int iAbs = Math.abs((iK / 3600) % 100);
                        int iAbs2 = Math.abs((iK / 60) % 60);
                        int iAbs3 = Math.abs(iK % 60);
                        sb.append(iK < 0 ? "-" : "+");
                        if (((TextStyle) this.b) != TextStyle.FULL) {
                            if (iAbs >= 10) {
                                sb.append((char) ((iAbs / 10) + 48));
                            }
                            sb.append((char) ((iAbs % 10) + 48));
                            if (iAbs2 != 0 || iAbs3 != 0) {
                                sb.append(':');
                                a(sb, iAbs2);
                                if (iAbs3 != 0) {
                                    sb.append(':');
                                    a(sb, iAbs3);
                                    break;
                                }
                            }
                        } else {
                            a(sb, iAbs);
                            sb.append(':');
                            a(sb, iAbs2);
                            if (iAbs3 != 0) {
                                sb.append(':');
                                a(sb, iAbs3);
                                break;
                            }
                        }
                    }
                }
                break;
            default:
                sb.append((String) this.b);
                break;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0124 A[PHI: r6 r14
      0x0124: PHI (r6v3 int) = (r6v2 int), (r6v4 int), (r6v4 int), (r6v4 int), (r6v4 int), (r6v4 int), (r6v4 int) binds: [B:50:0x00ce, B:55:0x00de, B:57:0x00e4, B:58:0x00e6, B:60:0x00ec, B:62:0x00f8, B:63:0x00fa] A[DONT_GENERATE, DONT_INLINE]
      0x0124: PHI (r14v5 int) = (r14v4 int), (r14v7 int), (r14v7 int), (r14v7 int), (r14v7 int), (r14v7 int), (r14v7 int) binds: [B:50:0x00ce, B:55:0x00de, B:57:0x00e4, B:58:0x00e6, B:60:0x00ec, B:62:0x00f8, B:63:0x00fa] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // j$.time.format.InterfaceC0031e
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int j(v vVar, CharSequence charSequence, int i) {
        int i2;
        int iB;
        int i3;
        int i4;
        int i5;
        int i6;
        switch (this.a) {
            case 0:
                int length = charSequence.length();
                if (vVar.h(charSequence, i, "GMT", 0, 3)) {
                    int i7 = i + 3;
                    if (i7 == length) {
                        return vVar.g(ChronoField.OFFSET_SECONDS, 0L, i, i7);
                    }
                    char cCharAt = charSequence.charAt(i7);
                    if (cCharAt == '+') {
                        i2 = 1;
                    } else {
                        if (cCharAt != '-') {
                            return vVar.g(ChronoField.OFFSET_SECONDS, 0L, i, i7);
                        }
                        i2 = -1;
                    }
                    int i8 = i + 4;
                    int i9 = 0;
                    if (((TextStyle) this.b) == TextStyle.FULL) {
                        int i10 = i + 5;
                        int iB2 = b(charSequence, i8);
                        int i11 = i + 6;
                        int iB3 = b(charSequence, i10);
                        if (iB2 >= 0 && iB3 >= 0) {
                            int i12 = i + 7;
                            if (charSequence.charAt(i11) == ':') {
                                iB = (iB2 * 10) + iB3;
                                int iB4 = b(charSequence, i12);
                                i6 = i + 9;
                                int iB5 = b(charSequence, i + 8);
                                if (iB4 >= 0 && iB5 >= 0) {
                                    i5 = (iB4 * 10) + iB5;
                                    int i13 = i + 11;
                                    if (i13 < length && charSequence.charAt(i6) == ':') {
                                        int iB6 = b(charSequence, i + 10);
                                        int iB7 = b(charSequence, i13);
                                        if (iB6 >= 0 && iB7 >= 0) {
                                            i9 = (iB6 * 10) + iB7;
                                            i6 = i + 12;
                                        }
                                    }
                                    i4 = i9;
                                    i3 = i6;
                                    i9 = i5;
                                }
                            }
                        }
                    } else {
                        int i14 = i + 5;
                        iB = b(charSequence, i8);
                        if (iB >= 0) {
                            if (i14 >= length) {
                                i3 = i14;
                                i4 = 0;
                            } else {
                                int iB8 = b(charSequence, i14);
                                if (iB8 >= 0) {
                                    iB = (iB * 10) + iB8;
                                    i14 = i + 6;
                                }
                                int i15 = i14 + 2;
                                if (i15 < length && charSequence.charAt(i14) == ':' && i15 < length && charSequence.charAt(i14) == ':') {
                                    int iB9 = b(charSequence, i14 + 1);
                                    int iB10 = b(charSequence, i15);
                                    if (iB9 >= 0 && iB10 >= 0) {
                                        i5 = (iB9 * 10) + iB10;
                                        int i16 = i14 + 3;
                                        int i17 = i14 + 5;
                                        if (i17 < length && charSequence.charAt(i16) == ':') {
                                            int iB11 = b(charSequence, i14 + 4);
                                            int iB12 = b(charSequence, i17);
                                            if (iB11 >= 0 && iB12 >= 0) {
                                                i9 = (iB11 * 10) + iB12;
                                                i6 = i14 + 6;
                                                i4 = i9;
                                                i3 = i6;
                                                i9 = i5;
                                            }
                                        }
                                        i3 = i16;
                                        i9 = i5;
                                    }
                                    i4 = 0;
                                }
                            }
                        }
                    }
                    return vVar.g(ChronoField.OFFSET_SECONDS, ((i9 * 60) + (iB * 3600) + i4) * i2, i, i3);
                }
                return ~i;
            default:
                String str = (String) this.b;
                if (i > charSequence.length() || i < 0) {
                    throw new IndexOutOfBoundsException();
                }
                return !vVar.h(charSequence, i, str, 0, str.length()) ? ~i : str.length() + i;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        switch (this.a) {
            case 0:
                return "LocalizedOffset(" + String.valueOf((TextStyle) this.b) + ")";
            default:
                return "'" + ((String) this.b).replace("'", "''") + "'";
        }
    }
}
