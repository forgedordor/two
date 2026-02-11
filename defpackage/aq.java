package defpackage;

import java.util.ArrayList;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class aq implements Cloneable {
    public static final int[] e;
    private static final int h;
    public String a;
    public ArrayList c;
    public boolean d;
    private boolean g;
    public ArrayList b = new ArrayList();
    public final int f = h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    static {
        char c;
        String strA = o.a();
        int iHashCode = strA.hashCode();
        int i = 1;
        if (iHashCode != -413919155) {
            c = (iHashCode == -99796978 && strA.equals("DOUBLE_OPTIONAL")) ? (char) 0 : (char) 65535;
        } else if (strA.equals("DOUBLE_REQUIRED")) {
            c = 1;
        }
        if (c != 0) {
            if (c != 1) {
                throw new IllegalArgumentException();
            }
            i = 2;
        }
        h = i;
        e = new int[]{1, 2, 3, 4, 5, 6};
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aq() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int j(int i) {
        char cCharAt;
        while (i < this.a.length() && (((cCharAt = this.a.charAt(i)) >= '0' || "+-.".indexOf(cCharAt) >= 0) && (cCharAt <= '9' || cCharAt == 'e' || cCharAt == 'E' || cCharAt == 8734))) {
            i++;
        }
        return i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int k(int i) {
        String str = this.a;
        byte[] bArr = r.a;
        while (i < str.length()) {
            char cCharAt = str.charAt(i);
            if (cCharAt > 255) {
                if (cCharAt >= 8206) {
                    if (cCharAt > 12336) {
                        if (cCharAt >= 64830 && cCharAt <= 65094 && (cCharAt <= 64831 || cCharAt >= 65093)) {
                            break;
                        }
                    } else if (((r.c[r.b[(cCharAt - 8192) >> 5]] >> (cCharAt & 31)) & 1) != 0) {
                        break;
                    }
                } else {
                    continue;
                }
                i++;
            } else {
                if (r.a[cCharAt] != 0) {
                    break;
                }
                i++;
            }
        }
        return i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int l(int i) {
        String str = this.a;
        byte[] bArr = r.a;
        while (i < str.length() && r.a(str.charAt(i))) {
            i++;
        }
        return i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String m() {
        return o(this.a, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String n(int i) {
        return o(this.a, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String o(String str, int i) {
        StringBuilder sb = new StringBuilder(44);
        if (i == 0) {
            sb.append("\"");
        } else {
            sb.append("[at pattern index ");
            sb.append(i);
            sb.append("] \"");
        }
        if (str.length() - i <= 24) {
            if (i != 0) {
                str = str.substring(i);
            }
            sb.append(str);
        } else {
            int i2 = i + 20;
            int i3 = i + 19;
            if (true == Character.isHighSurrogate(str.charAt(i3))) {
                i2 = i3;
            }
            sb.append((CharSequence) str, i, i2);
            sb.append(" ...");
        }
        sb.append("\"");
        return sb.toString();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void p(double d, int i, int i2) {
        int size;
        ArrayList arrayList = this.c;
        if (arrayList == null) {
            this.c = new ArrayList();
            size = 0;
        } else {
            size = arrayList.size();
            if (size > 32767) {
                throw new IndexOutOfBoundsException("Too many numeric values");
            }
        }
        this.c.add(Double.valueOf(d));
        v(14, i, i2, size);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0083, code lost:
    
        p(java.lang.Double.parseDouble(r6.a.substring(r7, r8)), r7, r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0090, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0059 A[LOOP:0: B:23:0x0059->B:35:0x0078, LOOP_START, PHI: r0 r1 r3
      0x0059: PHI (r0v7 char) = (r0v6 char), (r0v12 char) binds: [B:12:0x0031, B:35:0x0078] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r1v5 int) = (r1v4 int), (r1v6 int) binds: [B:12:0x0031, B:35:0x0078] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r3v1 int) = (r3v0 int), (r3v3 int) binds: [B:12:0x0031, B:35:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void q(int i, int i2, boolean z) {
        int i3;
        char cCharAt = this.a.charAt(i);
        int i4 = i + 1;
        int i5 = 0;
        if (cCharAt != '-') {
            if (cCharAt == '+') {
                if (i4 != i2) {
                    char cCharAt2 = this.a.charAt(i4);
                    i4 = i + 2;
                    cCharAt = cCharAt2;
                }
            }
            i3 = 0;
            if (cCharAt == 8734) {
            }
        } else if (i4 != i2) {
            char cCharAt3 = this.a.charAt(i4);
            i4 = i + 2;
            cCharAt = cCharAt3;
            i3 = 1;
            if (cCharAt == 8734) {
                while (true) {
                    int i6 = i2 - i;
                    if (cCharAt < '0' || cCharAt > '9' || (i5 = (i5 * 10) + (cCharAt - '0')) > i3 + 32767) {
                        break;
                    }
                    if (i4 == i2) {
                        if (i3 != 0) {
                            i5 = -i5;
                        }
                        v(13, i, i6, i5);
                        return;
                    } else {
                        char cCharAt4 = this.a.charAt(i4);
                        i4++;
                        cCharAt = cCharAt4;
                    }
                }
            } else if (z && i4 == i2) {
                p(1 != i3 ? Double.POSITIVE_INFINITY : Double.NEGATIVE_INFINITY, i, i2 - i);
                return;
            }
        }
        throw new NumberFormatException("Bad syntax for numeric value: ".concat(String.valueOf(this.a.substring(i, i2))));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean r(int i) {
        return i > 0 || ((ap) this.b.get(0)).e == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean s(int i) {
        char cCharAt = this.a.charAt(i);
        if (cCharAt != 's' && cCharAt != 'S') {
            return false;
        }
        char cCharAt2 = this.a.charAt(i + 1);
        if (cCharAt2 != 'e' && cCharAt2 != 'E') {
            return false;
        }
        int i2 = i + 3;
        char cCharAt3 = this.a.charAt(i + 2);
        if (cCharAt3 != 'l' && cCharAt3 != 'L') {
            return false;
        }
        int i3 = i + 4;
        char cCharAt4 = this.a.charAt(i2);
        if (cCharAt4 != 'e' && cCharAt4 != 'E') {
            return false;
        }
        int i4 = i + 5;
        char cCharAt5 = this.a.charAt(i3);
        if (cCharAt5 != 'c' && cCharAt5 != 'C') {
            return false;
        }
        char cCharAt6 = this.a.charAt(i4);
        return cCharAt6 == 't' || cCharAt6 == 'T';
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:480:0x0110 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:482:? */
    /* JADX DEBUG: Multi-variable search result rejected for r15v6, resolved type: boolean */
    /* JADX WARN: Code restructure failed: missing block: B:341:0x05ec, code lost:
    
        throw new java.lang.IllegalArgumentException("No message fragment after " + defpackage.an.a(r4).toLowerCase(java.util.Locale.ENGLISH) + " selector: " + n(r11));
     */
    /* JADX WARN: Code restructure failed: missing block: B:347:0x062b, code lost:
    
        if (r9 == r(r6)) goto L443;
     */
    /* JADX WARN: Code restructure failed: missing block: B:348:0x062d, code lost:
    
        if (r3 == false) goto L444;
     */
    /* JADX WARN: Code restructure failed: missing block: B:352:0x0667, code lost:
    
        throw new java.lang.IllegalArgumentException("Missing 'other' keyword in " + defpackage.an.a(r4).toLowerCase(java.util.Locale.ENGLISH) + " pattern in " + m());
     */
    /* JADX WARN: Code restructure failed: missing block: B:354:0x0691, code lost:
    
        throw new java.lang.IllegalArgumentException("Bad " + defpackage.an.a(r4).toLowerCase(java.util.Locale.ENGLISH) + " pattern syntax: " + n(r13));
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x030b A[PHI: r9
      0x030b: PHI (r9v24 int) = (r9v6 int), (r9v8 int), (r9v6 int) binds: [B:174:0x0291, B:206:0x030a, B:169:0x0284] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:210:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x06cc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0160  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int t(int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int iL;
        char cCharAt;
        int i9;
        int iL2;
        int iK;
        int i10;
        char cCharAt2;
        char cCharAt3;
        char cCharAt4;
        int iIndexOf;
        int i11;
        int i12 = i3;
        int i13 = i4;
        if (i12 > 32767) {
            throw new IndexOutOfBoundsException();
        }
        int size = this.b.size();
        boolean z = true;
        v(1, i, i2, i12);
        int length = i + i2;
        loop0: while (length < this.a.length()) {
            int i14 = length + 1;
            char cCharAt5 = this.a.charAt(length);
            if (cCharAt5 == '\'') {
                if (i14 == this.a.length()) {
                    v(4, i14, 0, 39);
                } else {
                    char cCharAt6 = this.a.charAt(i14);
                    if (cCharAt6 == '\'') {
                        length += 2;
                        v(3, i14, z ? 1 : 0, 0);
                    } else {
                        if (this.f != 2 && cCharAt6 != '{' && cCharAt6 != '}') {
                            if (i13 != 3) {
                                i11 = i13;
                            } else if (cCharAt6 != '|') {
                                i11 = 3;
                            }
                            if (!an.b(i11) || cCharAt6 != '#') {
                                v(4, i14, 0, 39);
                            }
                        }
                        v(3, length, z ? 1 : 0, 0);
                        while (true) {
                            iIndexOf = this.a.indexOf(39, i14 + (z ? 1 : 0));
                            if (iIndexOf < 0) {
                                length = this.a.length();
                                v(4, length, 0, 39);
                                break;
                            }
                            i14 = iIndexOf + 1;
                            if (i14 >= this.a.length() || this.a.charAt(i14) != '\'') {
                                break;
                            }
                            v(3, i14, z ? 1 : 0, 0);
                        }
                        v(3, iIndexOf, z ? 1 : 0, 0);
                        length = i14;
                    }
                }
            } else if (an.b(i13) && cCharAt5 == '#') {
                v(5, length, z ? 1 : 0, 0);
            } else {
                if (cCharAt5 != '{') {
                    if (i12 <= 0 || cCharAt5 != '}') {
                        i5 = 3;
                        if (i13 == 3 && cCharAt5 == '|') {
                            i13 = 3;
                        }
                    } else {
                        cCharAt5 = '}';
                        i5 = 3;
                    }
                    u(size, 2, length, (i13 == i5 && cCharAt5 == '}') ? 0 : 1, i12);
                    return i13 == i5 ? length : i14;
                }
                int size2 = this.b.size();
                v(6, length, z ? 1 : 0, 0);
                int iL3 = l(length + 1);
                if (iL3 == this.a.length()) {
                    throw new IllegalArgumentException("Unmatched '{' braces in message ".concat(m()));
                }
                int iK2 = k(iL3);
                String str = this.a;
                char c = 65535;
                if (iL3 >= iK2) {
                    i8 = -2;
                    if (i8 < 0) {
                        int i15 = iK2 - iL3;
                        if (i15 > 65535 || i8 > 32767) {
                            throw new IndexOutOfBoundsException("Argument number too large: ".concat(n(iL3)));
                        }
                        v(8, iL3, i15, i8);
                    } else {
                        if (i8 != -1) {
                            throw new IllegalArgumentException("Bad argument syntax: ".concat(n(iL3)));
                        }
                        int i16 = iK2 - iL3;
                        if (i16 > 65535) {
                            throw new IndexOutOfBoundsException("Argument name too long: ".concat(n(iL3)));
                        }
                        this.d = z;
                        v(9, iL3, i16, 0);
                    }
                    iL = l(iK2);
                    if (iL != this.a.length()) {
                        throw new IllegalArgumentException("Unmatched '{' braces in message ".concat(m()));
                    }
                    char cCharAt7 = this.a.charAt(iL);
                    if (cCharAt7 != '}') {
                        if (cCharAt7 != ',') {
                            throw new IllegalArgumentException("Bad argument syntax: ".concat(n(iL3)));
                        }
                        int iL4 = l(iL + 1);
                        int i17 = iL4;
                        while (true) {
                            char c2 = c;
                            if (i17 >= this.a.length() || (((cCharAt4 = this.a.charAt(i17)) < 'a' || cCharAt4 > 'z') && (cCharAt4 < 'A' || cCharAt4 > 'Z'))) {
                                break;
                            }
                            i17++;
                            c = c2;
                        }
                        int i18 = i17 - iL4;
                        int iL5 = l(i17);
                        if (iL5 == this.a.length()) {
                            throw new IllegalArgumentException("Unmatched '{' braces in message ".concat(m()));
                        }
                        if (i18 != 0) {
                            char cCharAt8 = this.a.charAt(iL5);
                            if (cCharAt8 != ',') {
                                if (cCharAt8 == '}') {
                                    cCharAt8 = '}';
                                }
                            }
                            if (i18 > 65535) {
                                throw new IndexOutOfBoundsException("Argument type name too long: ".concat(n(iL3)));
                            }
                            if (i18 == 6) {
                                int i19 = iL4 + 1;
                                char cCharAt9 = this.a.charAt(iL4);
                                if (cCharAt9 == 'c' || cCharAt9 == 'C') {
                                    int i20 = iL4 + 2;
                                    char cCharAt10 = this.a.charAt(i19);
                                    if (cCharAt10 == 'h' || cCharAt10 == 'H') {
                                        int i21 = iL4 + 3;
                                        char cCharAt11 = this.a.charAt(i20);
                                        if (cCharAt11 == 'o' || cCharAt11 == 'O') {
                                            int i22 = iL4 + 4;
                                            char cCharAt12 = this.a.charAt(i21);
                                            if (cCharAt12 == 'i' || cCharAt12 == 'I') {
                                                int i23 = iL4 + 5;
                                                char cCharAt13 = this.a.charAt(i22);
                                                if ((cCharAt13 == 'c' || cCharAt13 == 'C') && ((cCharAt2 = this.a.charAt(i23)) == 'e' || cCharAt2 == 'E')) {
                                                    i9 = 3;
                                                } else {
                                                    char cCharAt14 = this.a.charAt(iL4);
                                                    if (cCharAt14 == 'p' || cCharAt14 == 'P') {
                                                        int i24 = iL4 + 2;
                                                        char cCharAt15 = this.a.charAt(i19);
                                                        if (cCharAt15 == 'l' || cCharAt15 == 'L') {
                                                            int i25 = iL4 + 3;
                                                            char cCharAt16 = this.a.charAt(i24);
                                                            if (cCharAt16 == 'u' || cCharAt16 == 'U') {
                                                                int i26 = iL4 + 4;
                                                                char cCharAt17 = this.a.charAt(i25);
                                                                if (cCharAt17 == 'r' || cCharAt17 == 'R') {
                                                                    int i27 = iL4 + 5;
                                                                    char cCharAt18 = this.a.charAt(i26);
                                                                    i9 = ((cCharAt18 == 'a' || cCharAt18 == 'A') && ((cCharAt3 = this.a.charAt(i27)) == 'l' || cCharAt3 == 'L')) ? 4 : s(iL4) ? 5 : 2;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                                ((ap) this.b.get(size2)).c = (short) (i9 - 1);
                                                if (i9 == 2) {
                                                    v(10, iL4, i18, 0);
                                                }
                                                if (cCharAt8 != '}') {
                                                    int i28 = iL5 + 1;
                                                    if (i9 == 2) {
                                                        iL2 = i28;
                                                        int i29 = 0;
                                                        while (iL2 < this.a.length()) {
                                                            int i30 = iL2 + 1;
                                                            char cCharAt19 = this.a.charAt(iL2);
                                                            if (cCharAt19 == '\'') {
                                                                int iIndexOf2 = this.a.indexOf(39, i30);
                                                                if (iIndexOf2 < 0) {
                                                                    throw new IllegalArgumentException("Quoted literal argument style text reaches to the end of the message: ".concat(n(i28)));
                                                                }
                                                                iL2 = iIndexOf2 + 1;
                                                            } else {
                                                                if (cCharAt19 == '{') {
                                                                    i29++;
                                                                } else if (cCharAt19 == '}') {
                                                                    if (i29 > 0) {
                                                                        i29--;
                                                                    } else {
                                                                        int i31 = iL2 - i28;
                                                                        if (i31 > 65535) {
                                                                            throw new IndexOutOfBoundsException("Argument style text too long: ".concat(n(i28)));
                                                                        }
                                                                        v(11, i28, i31, 0);
                                                                    }
                                                                }
                                                                iL2 = i30;
                                                            }
                                                        }
                                                        throw new IllegalArgumentException("Unmatched '{' braces in message ".concat(m()));
                                                    }
                                                    if (i9 == 3) {
                                                        int iL6 = l(i28);
                                                        if (iL6 == this.a.length() || this.a.charAt(iL6) == '}') {
                                                            throw new IllegalArgumentException("Missing choice argument pattern in ".concat(m()));
                                                        }
                                                        while (true) {
                                                            int iJ = j(iL6);
                                                            int i32 = iJ - iL6;
                                                            if (i32 == 0) {
                                                                throw new IllegalArgumentException("Bad choice pattern syntax: ".concat(n(i28)));
                                                            }
                                                            if (i32 > 65535) {
                                                                throw new IndexOutOfBoundsException("Choice number too long: ".concat(n(iL6)));
                                                            }
                                                            q(iL6, iJ, true);
                                                            int iL7 = l(iJ);
                                                            if (iL7 == this.a.length()) {
                                                                throw new IllegalArgumentException("Bad choice pattern syntax: ".concat(n(i28)));
                                                            }
                                                            char cCharAt20 = this.a.charAt(iL7);
                                                            if (cCharAt20 != '#' && cCharAt20 != '<' && cCharAt20 != 8804) {
                                                                throw new IllegalArgumentException("Expected choice separator (#<≤) instead of '" + cCharAt20 + "' in choice pattern " + n(i28));
                                                            }
                                                            v(12, iL7, 1, 0);
                                                            iL2 = t(iL7 + 1, 0, i12 + 1, 3);
                                                            if (iL2 == this.a.length()) {
                                                                break;
                                                            }
                                                            if (this.a.charAt(iL2) != '}') {
                                                                iL6 = l(iL2 + 1);
                                                            } else if (!r(i12)) {
                                                                throw new IllegalArgumentException("Bad choice pattern syntax: ".concat(n(i28)));
                                                            }
                                                        }
                                                    } else {
                                                        int iJ2 = i28;
                                                        boolean z2 = false;
                                                        boolean z3 = true;
                                                        while (true) {
                                                            iL2 = l(iJ2);
                                                            boolean z4 = iL2 == this.a.length();
                                                            if (z4 || this.a.charAt(iL2) == '}') {
                                                                break;
                                                            }
                                                            if (an.b(i9) && this.a.charAt(iL2) == '=') {
                                                                int i33 = iL2 + 1;
                                                                iK = j(i33);
                                                                int i34 = iK - iL2;
                                                                if (i34 == 1) {
                                                                    throw new IllegalArgumentException("Bad " + an.a(i9).toLowerCase(Locale.ENGLISH) + " pattern syntax: " + n(i28));
                                                                }
                                                                if (i34 > 65535) {
                                                                    throw new IndexOutOfBoundsException("Argument selector too long: ".concat(n(iL2)));
                                                                }
                                                                v(12, iL2, i34, 0);
                                                                q(i33, iK, false);
                                                            } else {
                                                                iK = k(iL2);
                                                                int i35 = iK - iL2;
                                                                if (i35 == 0) {
                                                                    throw new IllegalArgumentException("Bad " + an.a(i9).toLowerCase(Locale.ENGLISH) + " pattern syntax: " + n(i28));
                                                                }
                                                                if (an.b(i9) && i35 == 6) {
                                                                    if (iK >= this.a.length() || !this.a.regionMatches(iL2, "offset:", 0, 7)) {
                                                                        i35 = 6;
                                                                    } else {
                                                                        if (!z3) {
                                                                            throw new IllegalArgumentException("Plural argument 'offset:' (if present) must precede key-message pairs: ".concat(n(i28)));
                                                                        }
                                                                        int iL8 = l(iK + 1);
                                                                        iJ2 = j(iL8);
                                                                        if (iJ2 == iL8) {
                                                                            throw new IllegalArgumentException("Missing value for plural 'offset:' ".concat(n(i28)));
                                                                        }
                                                                        if (iJ2 - iL8 > 65535) {
                                                                            throw new IndexOutOfBoundsException("Plural offset value too long: ".concat(n(iL8)));
                                                                        }
                                                                        q(iL8, iJ2, false);
                                                                        z3 = false;
                                                                    }
                                                                }
                                                                if (i35 > 65535) {
                                                                    throw new IndexOutOfBoundsException("Argument selector too long: ".concat(n(iL2)));
                                                                }
                                                                v(12, iL2, i35, 0);
                                                                if (this.a.regionMatches(iL2, "other", 0, i35)) {
                                                                    z2 = true;
                                                                }
                                                            }
                                                            int iL9 = l(iK);
                                                            if (iL9 == this.a.length() || this.a.charAt(iL9) != '{') {
                                                                break loop0;
                                                            }
                                                            iJ2 = t(iL9, 1, i12 + 1, i9);
                                                            z3 = false;
                                                        }
                                                    }
                                                    i10 = iL2;
                                                } else {
                                                    if (i9 != 2) {
                                                        throw new IllegalArgumentException("No style field for complex argument: ".concat(n(iL3)));
                                                    }
                                                    i10 = iL5;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (i18 == 13) {
                                if (s(iL4)) {
                                    char cCharAt21 = this.a.charAt(iL4 + 6);
                                    if (cCharAt21 == 'o' || cCharAt21 == 'O') {
                                        int i36 = iL4 + 8;
                                        char cCharAt22 = this.a.charAt(iL4 + 7);
                                        if (cCharAt22 == 'r' || cCharAt22 == 'R') {
                                            int i37 = iL4 + 9;
                                            char cCharAt23 = this.a.charAt(i36);
                                            if (cCharAt23 == 'd' || cCharAt23 == 'D') {
                                                int i38 = iL4 + 10;
                                                char cCharAt24 = this.a.charAt(i37);
                                                if (cCharAt24 == 'i' || cCharAt24 == 'I') {
                                                    int i39 = iL4 + 11;
                                                    char cCharAt25 = this.a.charAt(i38);
                                                    if (cCharAt25 == 'n' || cCharAt25 == 'N') {
                                                        int i40 = iL4 + 12;
                                                        char cCharAt26 = this.a.charAt(i39);
                                                        if ((cCharAt26 == 'a' || cCharAt26 == 'A') && ((cCharAt = this.a.charAt(i40)) == 'l' || cCharAt == 'L')) {
                                                            i18 = 13;
                                                            i9 = 6;
                                                            ((ap) this.b.get(size2)).c = (short) (i9 - 1);
                                                            if (i9 == 2) {
                                                            }
                                                            if (cCharAt8 != '}') {
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                i18 = 13;
                                ((ap) this.b.get(size2)).c = (short) (i9 - 1);
                                if (i9 == 2) {
                                }
                                if (cCharAt8 != '}') {
                                }
                            }
                        }
                        throw new IllegalArgumentException("Bad argument syntax: ".concat(n(iL3)));
                    }
                    i9 = z ? 1 : 0;
                    i10 = iL;
                    u(size2, 7, i10, 1, i9 - 1);
                    length = i10 + 1;
                    z = true;
                } else {
                    int i41 = iL3 + 1;
                    char cCharAt27 = str.charAt(iL3);
                    if (cCharAt27 != '0') {
                        if (cCharAt27 >= '1' && cCharAt27 <= '9') {
                            i6 = cCharAt27 - '0';
                            i7 = 0;
                        }
                        i8 = -1;
                        if (i8 < 0) {
                        }
                        iL = l(iK2);
                        if (iL != this.a.length()) {
                        }
                    } else if (i41 == iK2) {
                        i8 = 0;
                        if (i8 < 0) {
                        }
                        iL = l(iK2);
                        if (iL != this.a.length()) {
                        }
                    } else {
                        i6 = 0;
                        i7 = z ? 1 : 0;
                    }
                    while (i41 < iK2) {
                        int i42 = i41 + 1;
                        char cCharAt28 = str.charAt(i41);
                        if (cCharAt28 < '0' || cCharAt28 > '9') {
                            i8 = -1;
                            break;
                        }
                        i7 |= (i6 >= 214748364 ? (char) 0 : z ? 1 : 0) ^ (z ? 1 : 0);
                        i6 = (i6 * 10) + (cCharAt28 - '0');
                        i41 = i42;
                    }
                    if (i7 == 0) {
                        i8 = i6;
                    }
                    if (i8 < 0) {
                    }
                    iL = l(iK2);
                    if (iL != this.a.length()) {
                    }
                }
            }
            size = size;
            i12 = i12;
            length = i14;
            z = true;
        }
        int i43 = i12;
        int i44 = size;
        if (i43 > 0 && (i43 != 1 || i13 != 3 || ((ap) this.b.get(0)).e == 1)) {
            throw new IllegalArgumentException("Unmatched '{' braces in message ".concat(m()));
        }
        u(i44, 2, length, 0, i43);
        return length;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void u(int i, int i2, int i3, int i4, int i5) {
        ((ap) this.b.get(i)).d = this.b.size();
        v(i2, i3, i4, i5);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void v(int i, int i2, int i3, int i4) {
        this.b.add(new ap(i, i2, i3, i4));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final double a(ap apVar) {
        int i = apVar.e;
        if (i == 13) {
            return apVar.c;
        }
        if (i == 14) {
            return ((Double) this.c.get(apVar.c)).doubleValue();
        }
        return -1.23456789E8d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b() {
        return this.b.size();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c(int i) {
        int i2 = ((ap) this.b.get(i)).d;
        return i2 < i ? i : i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object clone() {
        return e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ap d(int i) {
        return (ap) this.b.get(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final aq e() {
        try {
            aq aqVar = (aq) super.clone();
            aqVar.b = (ArrayList) this.b.clone();
            ArrayList arrayList = this.c;
            if (arrayList != null) {
                aqVar.c = (ArrayList) arrayList.clone();
            }
            aqVar.g = false;
            return aqVar;
        } catch (CloneNotSupportedException e2) {
            throw new ar(e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        String str;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        aq aqVar = (aq) obj;
        int i = this.f;
        int i2 = aqVar.f;
        if (i != 0) {
            return i == i2 && ((str = this.a) != null ? str.equals(aqVar.a) : aqVar.a == null) && this.b.equals(aqVar.b);
        }
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String f(ap apVar) {
        int i = apVar.a;
        return this.a.substring(i, apVar.b + i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean g(ap apVar, String str) {
        return this.a.regionMatches(apVar.a, str, 0, apVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int h(int i) {
        return ((ap) this.b.get(i)).e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        int i = this.f;
        if (i == 0) {
            throw null;
        }
        int i2 = i * 37;
        String str = this.a;
        return ((i2 + (str != null ? str.hashCode() : 0)) * 37) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(String str) {
        this.a = str;
        this.d = false;
        this.b.clear();
        ArrayList arrayList = this.c;
        if (arrayList != null) {
            arrayList.clear();
        }
        t(0, 0, 0, 1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public aq(String str) {
        i(str);
    }
}
