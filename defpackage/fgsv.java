package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgsv {
    public static final String[] a = {"*|", "|", "_", "-"};
    private static final String[] d = {"-", "_"};
    public final String b;
    public int c = 0;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgsv(String str) {
        fgqz.g(str);
        this.b = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String f(String str) {
        StringBuilder sbE = fgre.e();
        char c = 0;
        for (char c2 : str.toCharArray()) {
            if (c2 == '\\') {
                if (c == '\\') {
                    sbE.append('\\');
                    c = 0;
                }
            } else {
                sbE.append(c2);
            }
            c = c2;
        }
        return fgre.c(sbE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int p() {
        return this.b.length() - this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final char a() {
        int i = this.c;
        this.c = i + 1;
        return this.b.charAt(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0053 A[LOOP:0: B:3:0x0009->B:37:0x0053, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0055 A[EDGE_INSN: B:45:0x0055->B:38:0x0055 BREAK  A[LOOP:0: B:3:0x0009->B:37:0x0053], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String b(char c, char c2) {
        char c3 = 0;
        boolean z = false;
        boolean z2 = false;
        int i = 0;
        boolean z3 = false;
        int i2 = -1;
        int i3 = -1;
        while (!i()) {
            char cA = a();
            if (c3 != '\\') {
                char c4 = '\'';
                if (cA == '\'') {
                    if (!z) {
                        z2 = !z2;
                    }
                    if (!z2 && !z && !z3) {
                        if (c4 != c) {
                            i++;
                            if (i2 == -1) {
                                i2 = this.c;
                            }
                        } else if (c4 == c2) {
                            i--;
                        }
                    }
                    if (i <= 0) {
                        break;
                    }
                    c3 = cA;
                } else {
                    c4 = cA;
                }
                if (c4 == '\"' && !z2) {
                    z = !z;
                }
                if (!z2) {
                    if (c4 != c) {
                    }
                }
                if (i <= 0) {
                }
            } else if (cA == 'Q') {
                z3 = true;
            } else if (cA == 'E') {
                z3 = false;
            }
            if (i > 0 && c3 != 0) {
                i3 = this.c;
            }
            if (i <= 0) {
            }
        }
        String strSubstring = i3 >= 0 ? this.b.substring(i2, i3) : "";
        if (i > 0) {
            fgqz.a(a.a(strSubstring, "Did not find balanced marker at '", "'"));
        }
        return strSubstring;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String c() {
        return d(d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String d(String... strArr) {
        int i = this.c;
        boolean z = false;
        while (!i()) {
            if (this.b.charAt(this.c) == '\\' && p() > 1) {
                this.c += 2;
                z = true;
            } else {
                if (!n() && !m(strArr)) {
                    break;
                }
                this.c++;
            }
        }
        String strSubstring = this.b.substring(i, this.c);
        return z ? f(strSubstring) : strSubstring;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String e() {
        String str = this.b;
        String strSubstring = str.substring(this.c);
        this.c = str.length();
        return strSubstring;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(String str) {
        if (!k(str)) {
            throw new IllegalStateException("Queue did not match expected sequence");
        }
        int length = str.length();
        if (length > p()) {
            throw new IllegalStateException("Queue not long enough to consume sequence");
        }
        this.c += length;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean h() {
        boolean z = false;
        while (!i() && fgre.i(this.b.charAt(this.c))) {
            this.c++;
            z = true;
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean i() {
        return p() == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean j(String str) {
        if (!k(str)) {
            return false;
        }
        this.c += str.length();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean k(String str) {
        return this.b.regionMatches(true, this.c, str, 0, str.length());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean l(char... cArr) {
        if (!i()) {
            for (int i = 0; i < 5; i++) {
                if (this.b.charAt(this.c) == cArr[i]) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean m(String... strArr) {
        for (String str : strArr) {
            if (k(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean n() {
        return !i() && Character.isLetterOrDigit(this.b.charAt(this.c));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String o() {
        String strE;
        String str = this.b;
        int iIndexOf = str.indexOf(")", this.c);
        if (iIndexOf != -1) {
            strE = str.substring(this.c, iIndexOf);
            this.c += strE.length();
        } else {
            strE = e();
        }
        j(")");
        return strE;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.b.substring(this.c);
    }
}
