package defpackage;

import java.util.Arrays;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ekqi {
    private static final ejvf d = ejvf.m(" \t\n\r\f\u000b\u0085\u2028\u2029\u200d\uffef�\ufffe\uffff").k();
    private static final ejvf e = new ejva(new ejvd(new ejvd(new ejuu(0, 31), new ejuv(127)), ejvf.m(" @,:<>"))).o();
    private static final ejvf f = new ejva(new ejvd(new ejvd(new ejuu(0, 31), new ejuv(127)), ejvf.m(" @,:<>+%"))).o();
    public final String a;
    public final String b;
    public final boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f1 A[EDGE_INSN: B:77:0x00f1->B:78:0x00f2 BREAK  A[LOOP:0: B:49:0x00ad->B:65:0x00d2]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ekqi(String str) {
        int iIndexOf;
        int iLastIndexOf = str.lastIndexOf(64);
        boolean z = true;
        if (iLastIndexOf <= 0 || iLastIndexOf == str.length() - 1) {
            this.a = null;
            this.b = null;
        } else {
            this.a = str.substring(0, iLastIndexOf);
            this.b = str.substring(iLastIndexOf + 1);
        }
        String str2 = this.a;
        String str3 = this.b;
        if (str2 == null || str3 == null || str2.length() == 0 || str3.length() == 0) {
            z = false;
            break;
        }
        ejvf ejvfVar = d;
        if (ejvfVar.d(str3) < 0 && str3.length() >= 4 && (iIndexOf = str3.indexOf(46)) != -1 && !str3.contains("..") && str3.charAt(0) != '.') {
            int iIndexOf2 = str3.indexOf(".", iIndexOf + 1);
            if ((str3.charAt(str3.length() - 1) != '.' || iIndexOf2 != -1) && f.i(str3)) {
                ejvf ejvfVar2 = ejuq.a;
                if (ejvfVar2.i(str3)) {
                    if (!str2.startsWith("\"")) {
                        if (ejvfVar.d(str2) < 0 && !str2.contains("..") && e.i(str2) && ejvfVar2.i(str2)) {
                            z = false;
                            break;
                        }
                    } else {
                        int length = str2.length() - 1;
                        if (length > 0 && str2.endsWith("\"")) {
                            int i = 1;
                            while (i < length) {
                                char cCharAt = str2.charAt(i);
                                if (cCharAt == '\"' || cCharAt == 127 || ((cCharAt < ' ' && !ejvfVar.c(cCharAt)) || cCharAt >= 128 || (cCharAt == '\\' && (i = i + 1) >= length))) {
                                    z = false;
                                    break;
                                }
                                i++;
                            }
                        }
                    }
                }
            }
        }
        this.c = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ekqi) {
            ekqi ekqiVar = (ekqi) obj;
            if (ejwh.a(this.a, ekqiVar.a) && ejwh.a(this.b, ekqiVar.b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, this.b});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.a + "@" + this.b;
    }
}
