package defpackage;

import java.io.Serializable;
import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eomf implements Serializable {
    private static final long serialVersionUID = 0;
    public final String a;
    public final int b;
    private final boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private eomf(String str, int i, boolean z) {
        this.a = str;
        this.b = i;
        this.c = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eomf a(String str, int i) {
        ejwl.d(d(i), "Port out of range: %s", i);
        eomf eomfVarB = b(str);
        ejwl.f(!eomfVarB.c(), "Host has a port: %s", str);
        return new eomf(eomfVarB.a, i, eomfVarB.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static eomf b(String str) {
        String str2;
        boolean z;
        String strSubstring;
        String strSubstring2;
        Integer num;
        String[] strArr;
        str.getClass();
        if (!str.startsWith("[")) {
            int iIndexOf = str.indexOf(58);
            if (iIndexOf >= 0) {
                int i = iIndexOf + 1;
                if (str.indexOf(58, i) == -1) {
                    strSubstring = str.substring(0, iIndexOf);
                    strSubstring2 = str.substring(i);
                }
            }
            str2 = null;
            z = iIndexOf >= 0;
            strSubstring = str;
            if (ejwk.c(str2)) {
                Integer numG = eonc.g(str2);
                ejwl.f(numG != null, "Unparseable port number: %s", str);
                ejwl.f(d(numG.intValue()), "Port number out of range: %s", str);
                num = numG;
            } else {
                num = -1;
            }
            return new eomf(strSubstring, num.intValue(), z);
        }
        ejwl.f(str.charAt(0) == '[', "Bracketed host-port string must start with a bracket: %s", str);
        int iIndexOf2 = str.indexOf(58);
        int iLastIndexOf = str.lastIndexOf(93);
        ejwl.f(iIndexOf2 >= 0 && iLastIndexOf > iIndexOf2, "Invalid bracketed host/port: %s", str);
        String strSubstring3 = str.substring(1, iLastIndexOf);
        int i2 = iLastIndexOf + 1;
        if (i2 == str.length()) {
            strArr = new String[]{strSubstring3, ""};
        } else {
            ejwl.f(str.charAt(i2) == ':', "Only a colon may follow a close bracket: %s", str);
            int i3 = iLastIndexOf + 2;
            for (int i4 = i3; i4 < str.length(); i4++) {
                ejwl.f(Character.isDigit(str.charAt(i4)), "Port must be numeric: %s", str);
            }
            strArr = new String[]{strSubstring3, str.substring(i3)};
        }
        strSubstring = strArr[0];
        strSubstring2 = strArr[1];
        str2 = strSubstring2;
        z = false;
        if (ejwk.c(str2)) {
        }
        return new eomf(strSubstring, num.intValue(), z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean d(int i) {
        return i >= 0 && i <= 65535;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c() {
        return this.b >= 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof eomf) {
            eomf eomfVar = (eomf) obj;
            if (ejwh.a(this.a, eomfVar.a) && this.b == eomfVar.b) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Integer.valueOf(this.b)});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        String str = this.a;
        StringBuilder sb = new StringBuilder(str.length() + 8);
        if (str.indexOf(58) >= 0) {
            sb.append('[');
            sb.append(str);
            sb.append(']');
        } else {
            sb.append(str);
        }
        if (c()) {
            sb.append(':');
            sb.append(this.b);
        }
        return sb.toString();
    }
}
