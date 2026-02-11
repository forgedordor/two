package defpackage;

import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.Reader;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class etdb implements Closeable {
    public long d;
    public int e;
    public String f;
    public int[] h;
    private final Reader j;
    private int[] n;
    private String[] o;
    public int i = 2;
    public final char[] a = new char[1024];
    public int b = 0;
    private int k = 0;
    private int l = 0;
    private int m = 0;
    public int c = 0;
    public int g = 1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        etac.a = new etda();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public etdb(Reader reader) {
        int[] iArr = new int[32];
        this.n = iArr;
        iArr[0] = 6;
        this.o = new String[32];
        this.h = new int[32];
        reader.getClass();
        this.j = reader;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void A(int i) throws etde {
        int i2 = this.g;
        if (i2 - 1 >= 1280) {
            throw new etde("Nesting limit 1280 reached" + g());
        }
        int[] iArr = this.n;
        if (i2 == iArr.length) {
            int i3 = i2 + i2;
            this.n = Arrays.copyOf(iArr, i3);
            this.h = Arrays.copyOf(this.h, i3);
            this.o = (String[]) Arrays.copyOf(this.o, i3);
        }
        int[] iArr2 = this.n;
        int i4 = this.g;
        this.g = i4 + 1;
        iArr2[i4] = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void B(char c) throws etde {
        do {
            int i = this.b;
            int i2 = this.k;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = this.a[i];
                if (c2 == c) {
                    this.b = i3;
                    return;
                }
                if (c2 == '\\') {
                    this.b = i3;
                    v();
                    i = this.b;
                    i2 = this.k;
                } else {
                    if (c2 == '\n') {
                        this.l++;
                        this.m = i3;
                    }
                    i = i3;
                }
            }
            this.b = i;
        } while (E(1));
        throw x("Unterminated string");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void C() {
        char c;
        do {
            if (this.b >= this.k && !E(1)) {
                return;
            }
            char[] cArr = this.a;
            int i = this.b;
            int i2 = i + 1;
            this.b = i2;
            c = cArr[i];
            if (c == '\n') {
                this.l++;
                this.m = i2;
                return;
            }
        } while (c != '\r');
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0047, code lost:
    
        z();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void D() throws etde {
        do {
            int i = 0;
            while (true) {
                int i2 = this.b + i;
                if (i2 < this.k) {
                    char c = this.a[i2];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i++;
                                            }
                                            return;
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    this.b = i2;
                }
            }
            this.b += i;
            return;
        } while (E(1));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean E(int i) throws IOException {
        int i2;
        int i3 = this.m;
        int i4 = this.b;
        this.m = i3 - i4;
        char[] cArr = this.a;
        int i5 = this.k;
        if (i5 != i4) {
            int i6 = i5 - i4;
            this.k = i6;
            System.arraycopy(cArr, i4, cArr, 0, i6);
        } else {
            this.k = 0;
        }
        this.b = 0;
        do {
            Reader reader = this.j;
            int i7 = this.k;
            int i8 = reader.read(cArr, i7, 1024 - i7);
            if (i8 == -1) {
                return false;
            }
            i2 = this.k + i8;
            this.k = i2;
            if (this.l == 0 && this.m == 0 && i2 > 0 && cArr[0] == 65279) {
                this.b++;
                this.m = 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean F(char c) throws etde {
        if (c == '\t' || c == '\n' || c == '\f' || c == '\r' || c == ' ') {
            return false;
        }
        if (c != '#') {
            if (c == ',') {
                return false;
            }
            if (c != '/' && c != '=') {
                if (c == '{' || c == '}' || c == ':') {
                    return false;
                }
                if (c != ';') {
                    switch (c) {
                        case '[':
                        case ']':
                            return false;
                        case '\\':
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        z();
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final char v() throws etde {
        int i;
        if (this.b == this.k && !E(1)) {
            throw x("Unterminated escape sequence");
        }
        char[] cArr = this.a;
        int i2 = this.b;
        int i3 = i2 + 1;
        this.b = i3;
        char c = cArr[i2];
        if (c == '\n') {
            this.l++;
            this.m = i3;
            return c;
        }
        if (c == '\"' || c == '\'' || c == '/' || c == '\\') {
            return c;
        }
        if (c == 'b') {
            return '\b';
        }
        if (c == 'f') {
            return '\f';
        }
        if (c == 'n') {
            return '\n';
        }
        if (c == 'r') {
            return '\r';
        }
        if (c == 't') {
            return '\t';
        }
        if (c != 'u') {
            throw x("Invalid escape sequence");
        }
        if (i2 + 5 > this.k && !E(4)) {
            throw x("Unterminated escape sequence");
        }
        int i4 = this.b;
        int i5 = i4 + 4;
        int i6 = 0;
        while (i4 < i5) {
            int i7 = i6 << 4;
            char c2 = cArr[i4];
            if (c2 >= '0' && c2 <= '9') {
                i = c2 - '0';
            } else if (c2 >= 'a' && c2 <= 'f') {
                i = c2 - 'W';
            } else {
                if (c2 < 'A' || c2 > 'F') {
                    throw x("Malformed Unicode escape \\u".concat(new String(cArr, this.b, 4)));
                }
                i = c2 - '7';
            }
            i6 = i7 + i;
            i4++;
        }
        this.b += 4;
        return (char) i6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int w(boolean z) throws IOException {
        int i;
        int i2 = this.b;
        int i3 = this.k;
        while (true) {
            if (i2 == i3) {
                this.b = i2;
                if (!E(1)) {
                    if (z) {
                        throw new EOFException("End of input".concat(g()));
                    }
                    return -1;
                }
                i2 = this.b;
                i3 = this.k;
            }
            char[] cArr = this.a;
            int i4 = i2 + 1;
            char c = cArr[i2];
            if (c == '\n') {
                this.l++;
                this.m = i4;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.b = i4;
                    if (i4 == i3) {
                        this.b = i2;
                        boolean zE = E(2);
                        this.b++;
                        if (!zE) {
                            return 47;
                        }
                    }
                    z();
                    int i5 = this.b;
                    char c2 = cArr[i5];
                    if (c2 == '*') {
                        this.b = i5 + 1;
                        while (true) {
                            if (this.b + 2 > this.k && !E(2)) {
                                throw x("Unterminated comment");
                            }
                            int i6 = this.b;
                            if (cArr[i6] != '\n') {
                                while (i < 2) {
                                    i = cArr[this.b + i] == "*/".charAt(i) ? i + 1 : 0;
                                }
                                i2 = this.b + 2;
                                i3 = this.k;
                                break;
                            }
                            this.l++;
                            this.m = i6 + 1;
                            this.b++;
                        }
                    } else {
                        if (c2 != '/') {
                            return 47;
                        }
                        this.b = i5 + 1;
                        C();
                        i2 = this.b;
                        i3 = this.k;
                    }
                } else {
                    if (c != '#') {
                        this.b = i4;
                        return c;
                    }
                    this.b = i4;
                    z();
                    C();
                    i2 = this.b;
                    i3 = this.k;
                }
            }
            i2 = i4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final etde x(String str) throws etde {
        throw new etde(str + g() + "\nSee " + etat.a("malformed-json"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final String y(boolean z) {
        StringBuilder sb = new StringBuilder("$");
        int i = 0;
        while (true) {
            int i2 = this.g;
            if (i >= i2) {
                return sb.toString();
            }
            int i3 = this.n[i];
            switch (i3) {
                case 1:
                case 2:
                    int i4 = this.h[i];
                    if (z && i4 > 0 && i == i2 - 1) {
                        i4--;
                    }
                    sb.append('[');
                    sb.append(i4);
                    sb.append(']');
                    break;
                case 3:
                case 4:
                case 5:
                    sb.append('.');
                    String str = this.o[i];
                    if (str == null) {
                        break;
                    } else {
                        sb.append(str);
                        break;
                    }
                case 6:
                case 7:
                case 8:
                    break;
                default:
                    throw new AssertionError(a.g(i3, "Unknown scope value: "));
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void z() throws etde {
        if (this.i != 1) {
            throw x("Use JsonReader.setStrictness(Strictness.LENIENT) to accept malformed JSON");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final double a() throws IOException, NumberFormatException {
        int iB = this.c;
        if (iB == 0) {
            iB = b();
        }
        if (iB == 15) {
            this.c = 0;
            int[] iArr = this.h;
            int i = this.g - 1;
            iArr[i] = iArr[i] + 1;
            return this.d;
        }
        if (iB == 16) {
            char[] cArr = this.a;
            int i2 = this.b;
            int i3 = this.e;
            this.f = new String(cArr, i2, i3);
            this.b = i2 + i3;
        } else if (iB == 8 || iB == 9) {
            this.f = i(iB == 8 ? '\'' : '\"');
        } else if (iB == 10) {
            this.f = k();
        } else if (iB != 11) {
            throw d("a double");
        }
        this.c = 11;
        double d = Double.parseDouble(this.f);
        if (this.i != 1 && (Double.isNaN(d) || Double.isInfinite(d))) {
            throw x("JSON forbids NaN and infinities: " + d);
        }
        this.f = null;
        this.c = 0;
        int[] iArr2 = this.h;
        int i4 = this.g - 1;
        iArr2[i4] = iArr2[i4] + 1;
        return d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0197, code lost:
    
        r23 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x021c, code lost:
    
        r23 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0222, code lost:
    
        if (F(r1) == false) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x023a, code lost:
    
        if (r3 == 0) goto L176;
     */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:202:0x028e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:203:0x028f  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x02a6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:225:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int b() throws IOException {
        int i;
        int i2;
        int iW;
        int iW2;
        int i3;
        int iW3;
        int i4;
        String str;
        String str2;
        int i5;
        char c;
        char c2;
        long j;
        char[] cArr;
        int i6;
        int i7;
        int i8;
        int[] iArr = this.n;
        int i9 = this.g - 1;
        int i10 = iArr[i9];
        int i11 = 3;
        int i12 = 1;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    i = 2;
                    i2 = 4;
                } else if (i10 == 5) {
                    i2 = 4;
                    i = 2;
                } else if (i10 == 4) {
                    iArr[i9] = 5;
                    int iW4 = w(true);
                    if (iW4 != 58) {
                        if (iW4 != 61) {
                            throw x("Expected ':'");
                        }
                        z();
                        if (this.b < this.k || E(1)) {
                            char[] cArr2 = this.a;
                            int i13 = this.b;
                            if (cArr2[i13] == '>') {
                                this.b = i13 + 1;
                            }
                        }
                    }
                } else if (i10 == 6) {
                    if (this.i == 1) {
                        w(true);
                        int i14 = this.b;
                        this.b = i14 - 1;
                        if (i14 + 4 <= this.k || E(5)) {
                            int i15 = this.b;
                            char[] cArr3 = this.a;
                            if (cArr3[i15] == ')' && cArr3[i15 + 1] == ']' && cArr3[i15 + 2] == '}' && cArr3[i15 + 3] == '\'' && cArr3[i15 + 4] == '\n') {
                                this.b = i15 + 5;
                            }
                        }
                    }
                    this.n[this.g - 1] = 7;
                } else if (i10 == 7) {
                    i3 = 0;
                    if (w(false) == -1) {
                        i11 = 17;
                        this.c = i11;
                        return i11;
                    }
                    z();
                    this.b--;
                } else {
                    i3 = 0;
                    if (i10 == 8) {
                        throw new IllegalStateException("JsonReader is closed");
                    }
                }
                iArr[i9] = i2;
                if (i10 != 5 || (iW2 = w(true)) == 44) {
                    iW = w(true);
                    if (iW != 34) {
                        i11 = 13;
                    } else {
                        if (iW == 39) {
                            z();
                            this.c = 12;
                            return 12;
                        }
                        if (iW != 125) {
                            z();
                            this.b--;
                            if (!F((char) iW)) {
                                throw x("Expected name");
                            }
                            i11 = 14;
                        } else {
                            if (i10 == 5) {
                                throw x("Expected name");
                            }
                            i11 = i;
                        }
                    }
                } else if (iW2 != 59) {
                    if (iW2 != 125) {
                        throw x("Unterminated object");
                    }
                    i11 = i;
                } else {
                    z();
                    iW = w(true);
                    if (iW != 34) {
                    }
                }
                this.c = i11;
                return i11;
            }
            int iW5 = w(true);
            if (iW5 != 44) {
                if (iW5 != 59) {
                    if (iW5 != 93) {
                        throw x("Unterminated array");
                    }
                    i11 = 4;
                    this.c = i11;
                    return i11;
                }
                z();
            }
            iW3 = w(true);
            if (iW3 == 34) {
                if (iW3 == 39) {
                    z();
                    this.c = 8;
                    return 8;
                }
                if (iW3 == 44 || iW3 == 59) {
                    i4 = 1;
                } else if (iW3 != 91) {
                    if (iW3 == 93) {
                        i4 = 1;
                        if (i10 == 1) {
                            i11 = 4;
                        }
                    } else if (iW3 != 123) {
                        int i16 = this.b - 1;
                        this.b = i16;
                        char[] cArr4 = this.a;
                        char c3 = cArr4[i16];
                        if (c3 == 't' || c3 == 'T') {
                            str = "TRUE";
                            str2 = "true";
                            i5 = 5;
                        } else if (c3 == 'f' || c3 == 'F') {
                            str = "FALSE";
                            str2 = "false";
                            i5 = 6;
                        } else {
                            if (c3 == 'n' || c3 == 'N') {
                                str = "NULL";
                                str2 = "null";
                                i5 = 7;
                            }
                            i5 = i3;
                            if (i5 == 0) {
                                return i5;
                            }
                            int i17 = this.b;
                            int i18 = this.k;
                            int i19 = i3;
                            int i20 = i19;
                            int i21 = i20;
                            boolean z = true;
                            long j2 = 0;
                            while (true) {
                                if (i17 + i19 == i18) {
                                    if (i19 == 1024) {
                                        break;
                                    }
                                    if (!E(i19 + 1)) {
                                        cArr = cArr4;
                                        j = 0;
                                        break;
                                    }
                                    int i22 = this.b;
                                    i18 = this.k;
                                    i17 = i22;
                                    c2 = cArr4[i17 + i19];
                                    j = 0;
                                    if (c2 != '+') {
                                    }
                                } else {
                                    c2 = cArr4[i17 + i19];
                                    j = 0;
                                    if (c2 != '+') {
                                        cArr = cArr4;
                                        i6 = 6;
                                        if (i20 != 5) {
                                            break;
                                        }
                                        i20 = i6;
                                        i19++;
                                        cArr4 = cArr;
                                        i12 = 1;
                                    } else if (c2 == 'E' || c2 == 'e') {
                                        cArr = cArr4;
                                        if (i20 != 2 && i20 != 4) {
                                            break;
                                        }
                                        i20 = 5;
                                        i19++;
                                        cArr4 = cArr;
                                        i12 = 1;
                                    } else if (c2 == '-') {
                                        cArr = cArr4;
                                        i6 = 6;
                                        if (i20 == 0) {
                                            i20 = 1;
                                            i21 = 1;
                                            i19++;
                                            cArr4 = cArr;
                                            i12 = 1;
                                        } else {
                                            if (i20 != 5) {
                                                break;
                                            }
                                            i20 = i6;
                                            i19++;
                                            cArr4 = cArr;
                                            i12 = 1;
                                        }
                                    } else if (c2 == '.') {
                                        cArr = cArr4;
                                        if (i20 != 2) {
                                            break;
                                        }
                                        i20 = 3;
                                        i19++;
                                        cArr4 = cArr;
                                        i12 = 1;
                                    } else {
                                        if (c2 < '0' || c2 > '9') {
                                            break;
                                        }
                                        if (i20 == i12 || i20 == 0) {
                                            cArr = cArr4;
                                            j2 = -(c2 - '0');
                                            i20 = 2;
                                        } else if (i20 != 2) {
                                            cArr = cArr4;
                                            if (i20 == 3) {
                                                i20 = 4;
                                            } else if (i20 == 5 || i20 == 6) {
                                                i20 = 7;
                                            }
                                        } else {
                                            if (j2 == 0) {
                                                break;
                                            }
                                            cArr = cArr4;
                                            long j3 = (10 * j2) - (c2 - '0');
                                            z &= j2 > -922337203685477580L || (j2 == -922337203685477580L && j3 < j2);
                                            j2 = j3;
                                        }
                                        i19++;
                                        cArr4 = cArr;
                                        i12 = 1;
                                    }
                                }
                                if (i7 == 0) {
                                    return i7;
                                }
                                if (!F(cArr[this.b])) {
                                    throw x("Expected value");
                                }
                                z();
                                this.c = 10;
                                return 10;
                            }
                            int i23 = 2;
                            if (i20 == 2) {
                                if (z) {
                                    if (j2 != Long.MIN_VALUE) {
                                        i8 = i21;
                                    } else if (i21 != 0) {
                                        i8 = 1;
                                    }
                                    if (j2 != j) {
                                        if (i8 == 0) {
                                        }
                                        this.d = j2;
                                        this.b += i19;
                                        this.c = 15;
                                        i7 = 15;
                                    }
                                    j2 = -j2;
                                    this.d = j2;
                                    this.b += i19;
                                    this.c = 15;
                                    i7 = 15;
                                }
                                i23 = 2;
                                i20 = 2;
                                if (i20 != i23) {
                                }
                                this.e = i19;
                                i7 = 16;
                                this.c = 16;
                            } else if (i20 != i23 || i20 == 4 || i20 == 7) {
                                this.e = i19;
                                i7 = 16;
                                this.c = 16;
                            } else {
                                i7 = 0;
                            }
                            if (i7 == 0) {
                            }
                        }
                        int i24 = i3;
                        while (true) {
                            int length = str2.length();
                            if (i24 < length) {
                                if ((this.b + i24 >= this.k && !E(i24 + 1)) || ((c = cArr4[this.b + i24]) != str2.charAt(i24) && c != str.charAt(i24))) {
                                    break;
                                }
                                i24++;
                            } else {
                                if ((this.b + length < this.k || E(length + 1)) && F(cArr4[this.b + length])) {
                                    break;
                                }
                                this.b += length;
                                this.c = i5;
                            }
                        }
                        i5 = i3;
                        if (i5 == 0) {
                        }
                    } else {
                        i11 = 1;
                    }
                }
                if (i10 != i4 && i10 != 2) {
                    throw x("Unexpected value");
                }
                z();
                this.b--;
                this.c = 7;
                return 7;
            }
            i11 = 9;
            this.c = i11;
            return i11;
        }
        iArr[i9] = 2;
        i3 = 0;
        iW3 = w(true);
        if (iW3 == 34) {
        }
        this.c = i11;
        return i11;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c() throws IOException, NumberFormatException {
        int iB = this.c;
        if (iB == 0) {
            iB = b();
        }
        if (iB == 15) {
            long j = this.d;
            int i = (int) j;
            if (j == i) {
                this.c = 0;
                int[] iArr = this.h;
                int i2 = this.g - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new NumberFormatException("Expected an int but was " + j + g());
        }
        if (iB == 16) {
            char[] cArr = this.a;
            int i3 = this.b;
            int i4 = this.e;
            this.f = new String(cArr, i3, i4);
            this.b = i3 + i4;
        } else {
            if (iB != 8 && iB != 9 && iB != 10) {
                throw d("an int");
            }
            if (iB == 10) {
                this.f = k();
            } else {
                this.f = i(iB == 8 ? '\'' : '\"');
            }
            try {
                int i5 = Integer.parseInt(this.f);
                this.c = 0;
                int[] iArr2 = this.h;
                int i6 = this.g - 1;
                iArr2[i6] = iArr2[i6] + 1;
                return i5;
            } catch (NumberFormatException unused) {
            }
        }
        this.c = 11;
        double d = Double.parseDouble(this.f);
        int i7 = (int) d;
        if (i7 == d) {
            this.f = null;
            this.c = 0;
            int[] iArr3 = this.h;
            int i8 = this.g - 1;
            iArr3[i8] = iArr3[i8] + 1;
            return i7;
        }
        throw new NumberFormatException("Expected an int but was " + this.f + g());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.c = 0;
        this.n[0] = 8;
        this.g = 1;
        this.j.close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final IllegalStateException d(String str) throws IOException {
        int iT = t();
        String strA = etdc.a(t());
        String strG = g();
        StringBuilder sb = new StringBuilder("Expected ");
        sb.append(str);
        sb.append(" but was ");
        sb.append(strA);
        sb.append(strG);
        sb.append("\nSee ");
        sb.append(etat.a(iT == 9 ? "adapter-not-null-safe" : "unexpected-json-structure"));
        return new IllegalStateException(sb.toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String e() {
        return y(false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String f() {
        return y(true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String g() {
        int i = this.l + 1;
        int i2 = this.b - this.m;
        return " at line " + i + " column " + (i2 + 1) + " path " + e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String h() throws IOException {
        String strI;
        int iB = this.c;
        if (iB == 0) {
            iB = b();
        }
        if (iB == 14) {
            strI = k();
        } else if (iB == 12) {
            strI = i('\'');
        } else {
            if (iB != 13) {
                throw d("a name");
            }
            strI = i('\"');
        }
        this.c = 0;
        this.o[this.g - 1] = strI;
        return strI;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x005d, code lost:
    
        r3 = r1 - r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x005f, code lost:
    
        if (r0 != null) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0061, code lost:
    
        r0 = new java.lang.StringBuilder(java.lang.Math.max(r3 + r3, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x006d, code lost:
    
        r0.append(r4, r2, r3);
        r9.b = r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String i(char c) throws etde {
        StringBuilder sb = null;
        do {
            int i = this.b;
            int i2 = this.k;
            int i3 = i;
            while (true) {
                char[] cArr = this.a;
                if (i >= i2) {
                    break;
                }
                int i4 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    int i5 = (i4 - i3) - 1;
                    this.b = i4;
                    if (sb == null) {
                        return new String(cArr, i3, i5);
                    }
                    sb.append(cArr, i3, i5);
                    return sb.toString();
                }
                if (c2 == '\\') {
                    int i6 = i4 - i3;
                    int i7 = i6 - 1;
                    this.b = i4;
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i6 + i6, 16));
                    }
                    sb.append(cArr, i3, i7);
                    sb.append(v());
                    i3 = this.b;
                    i2 = this.k;
                    i = i3;
                } else {
                    if (c2 == '\n') {
                        this.l++;
                        this.m = i4;
                    }
                    i = i4;
                }
            }
        } while (E(1));
        throw x("Unterminated string");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String j() throws IOException {
        String string;
        int iB = this.c;
        if (iB == 0) {
            iB = b();
        }
        if (iB == 10) {
            string = k();
        } else if (iB == 8) {
            string = i('\'');
        } else if (iB == 9) {
            string = i('\"');
        } else if (iB == 11) {
            string = this.f;
            this.f = null;
        } else if (iB == 15) {
            string = Long.toString(this.d);
        } else {
            if (iB != 16) {
                throw d("a string");
            }
            String str = new String(this.a, this.b, this.e);
            this.b += this.e;
            string = str;
        }
        this.c = 0;
        int[] iArr = this.h;
        int i = this.g - 1;
        iArr[i] = iArr[i] + 1;
        return string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0048, code lost:
    
        z();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0042. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String k() throws etde {
        String string;
        int i = 0;
        StringBuilder sb = null;
        do {
            int i2 = 0;
            while (true) {
                int i3 = this.b + i2;
                if (i3 < this.k) {
                    char c = this.a[i3];
                    if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
                        if (c != '#') {
                            if (c != ',') {
                                if (c != '/' && c != '=') {
                                    if (c != '{' && c != '}' && c != ':') {
                                        if (c != ';') {
                                            switch (c) {
                                                case '[':
                                                case ']':
                                                    break;
                                                case '\\':
                                                    break;
                                                default:
                                                    i2++;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else if (i2 >= 1024) {
                    if (sb == null) {
                        sb = new StringBuilder(Math.max(i2, 16));
                    }
                    sb.append(this.a, this.b, i2);
                    this.b += i2;
                } else if (E(i2 + 1)) {
                }
            }
            i = i2;
            if (sb != null) {
                string = new String(this.a, this.b, i);
            } else {
                sb.append(this.a, this.b, i);
                string = sb.toString();
            }
            this.b += i;
            return string;
        } while (E(1));
        if (sb != null) {
        }
        this.b += i;
        return string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l() throws IOException {
        int iB = this.c;
        if (iB == 0) {
            iB = b();
        }
        if (iB != 3) {
            throw d("BEGIN_ARRAY");
        }
        A(1);
        this.h[this.g - 1] = 0;
        this.c = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m() throws IOException {
        int iB = this.c;
        if (iB == 0) {
            iB = b();
        }
        if (iB != 1) {
            throw d("BEGIN_OBJECT");
        }
        A(3);
        this.c = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n() throws IOException {
        int iB = this.c;
        if (iB == 0) {
            iB = b();
        }
        if (iB != 4) {
            throw d("END_ARRAY");
        }
        int i = this.g;
        this.g = i - 1;
        int[] iArr = this.h;
        int i2 = i - 2;
        iArr[i2] = iArr[i2] + 1;
        this.c = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void o() throws IOException {
        int iB = this.c;
        if (iB == 0) {
            iB = b();
        }
        if (iB != 2) {
            throw d("END_OBJECT");
        }
        int i = this.g;
        int i2 = i - 1;
        this.g = i2;
        this.o[i2] = null;
        int[] iArr = this.h;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.c = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p() {
        int iB = this.c;
        if (iB == 0) {
            iB = b();
        }
        if (iB != 7) {
            throw d("null");
        }
        this.c = 0;
        int[] iArr = this.h;
        int i = this.g - 1;
        iArr[i] = iArr[i] + 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final void q() throws IOException {
        int i = 0;
        do {
            int iB = this.c;
            if (iB == 0) {
                iB = b();
            }
            switch (iB) {
                case 1:
                    A(3);
                    i++;
                    this.c = 0;
                    break;
                case 2:
                    if (i == 0) {
                        this.o[this.g - 1] = null;
                        i = 0;
                    }
                    this.g--;
                    i--;
                    this.c = 0;
                    break;
                case 3:
                    A(1);
                    i++;
                    this.c = 0;
                    break;
                case 4:
                    this.g--;
                    i--;
                    this.c = 0;
                    break;
                case 5:
                case 6:
                case 7:
                case 11:
                case 15:
                default:
                    this.c = 0;
                    break;
                case 8:
                    B('\'');
                    this.c = 0;
                    break;
                case 9:
                    B('\"');
                    this.c = 0;
                    break;
                case 10:
                    D();
                    this.c = 0;
                    break;
                case 12:
                    B('\'');
                    if (i == 0) {
                        this.o[this.g - 1] = "<skipped>";
                        i = 0;
                    }
                    this.c = 0;
                    break;
                case 13:
                    B('\"');
                    if (i == 0) {
                        this.o[this.g - 1] = "<skipped>";
                        i = 0;
                    }
                    this.c = 0;
                    break;
                case 14:
                    D();
                    if (i == 0) {
                        this.o[this.g - 1] = "<skipped>";
                        i = 0;
                    }
                    this.c = 0;
                    break;
                case 16:
                    this.b += this.e;
                    this.c = 0;
                    break;
                case 17:
                    break;
            }
            return;
        } while (i > 0);
        int[] iArr = this.h;
        int i2 = this.g - 1;
        iArr[i2] = iArr[i2] + 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean r() throws IOException {
        int iB = this.c;
        if (iB == 0) {
            iB = b();
        }
        return (iB == 2 || iB == 4 || iB == 17) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean s() throws IOException {
        int iB = this.c;
        if (iB == 0) {
            iB = b();
        }
        if (iB == 5) {
            this.c = 0;
            int[] iArr = this.h;
            int i = this.g - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iB != 6) {
            throw d("a boolean");
        }
        this.c = 0;
        int[] iArr2 = this.h;
        int i2 = this.g - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int t() throws IOException {
        int iB = this.c;
        if (iB == 0) {
            iB = b();
        }
        switch (iB) {
            case 1:
                return 3;
            case 2:
                return 4;
            case 3:
                return 1;
            case 4:
                return 2;
            case 5:
            case 6:
                return 8;
            case 7:
                return 9;
            case 8:
            case 9:
            case 10:
            case 11:
                return 6;
            case 12:
            case 13:
            case 14:
                return 5;
            case 15:
            case 16:
                return 7;
            default:
                return 10;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return String.valueOf(getClass().getSimpleName()).concat(g());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void u(int i) {
        if (i == 0) {
            throw null;
        }
        this.i = i;
    }
}
