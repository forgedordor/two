package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class feyo {
    public String a;
    public String d;
    public final List f;
    public List g;
    public String h;
    public String b = "";
    public String c = "";
    public int e = -1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public feyo() {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        arrayList.add("");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int d() {
        int i = this.e;
        if (i != -1) {
            return i;
        }
        char[] cArr = feyq.a;
        String str = this.a;
        str.getClass();
        return feyp.a(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final feyq a() {
        ArrayList arrayList;
        String str = this.a;
        if (str == null) {
            throw new IllegalStateException("scheme == null");
        }
        char[] cArr = feyq.a;
        String strC = feyp.c(this.b, 0, 0, false, 7);
        String strC2 = feyp.c(this.c, 0, 0, false, 7);
        String str2 = this.d;
        if (str2 == null) {
            throw new IllegalStateException("host == null");
        }
        int iD = d();
        List list = this.f;
        ArrayList arrayList2 = new ArrayList(fcva.p(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(feyp.c((String) it.next(), 0, 0, false, 7));
        }
        List<String> list2 = this.g;
        if (list2 != null) {
            ArrayList arrayList3 = new ArrayList(fcva.p(list2, 10));
            for (String str3 : list2) {
                arrayList3.add(str3 != null ? feyp.c(str3, 0, 0, true, 3) : null);
            }
            arrayList = arrayList3;
        } else {
            arrayList = null;
        }
        String str4 = this.h;
        return new feyq(str, strC, strC2, str2, iD, arrayList2, arrayList, str4 != null ? feyp.c(str4, 0, 0, false, 7) : null, toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str) {
        List listD;
        if (str != null) {
            char[] cArr = feyq.a;
            listD = feyp.d(feyp.e(str, 0, 0, " \"'<>#", true, false, true, false, 211));
        } else {
            listD = null;
        }
        this.g = listD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:123:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(feyq feyqVar, String str) {
        int i;
        char c;
        char c2;
        boolean z;
        int iB;
        String str2;
        int i2;
        int i3;
        char cCharAt;
        int i4;
        String str3;
        int iB2;
        char c3;
        char cCharAt2;
        String str4 = str;
        int iD = fezr.d(str4, 0, str4.length());
        int iE = fezr.e(str4, iD, str4.length());
        if (iE - iD < 2) {
            i = -1;
        } else {
            char cCharAt3 = str4.charAt(iD);
            if ((fdbq.a(cCharAt3, 97) >= 0 && fdbq.a(cCharAt3, 122) <= 0) || (fdbq.a(cCharAt3, 65) >= 0 && fdbq.a(cCharAt3, 90) <= 0)) {
                i = iD + 1;
                while (true) {
                    if (i >= iE) {
                        break;
                    }
                    char cCharAt4 = str4.charAt(i);
                    if ((cCharAt4 >= 'a' && cCharAt4 < '{') || ((cCharAt4 >= 'A' && cCharAt4 < '[') || ((cCharAt4 >= '0' && cCharAt4 < ':') || cCharAt4 == '+' || cCharAt4 == '-' || cCharAt4 == '.'))) {
                        i++;
                    } else if (cCharAt4 != ':') {
                        break;
                    }
                }
            }
        }
        if (i != -1) {
            if (fdgn.m(str4, "https:", iD, true)) {
                this.a = "https";
                iD += 6;
            } else {
                if (!fdgn.m(str4, "http:", iD, true)) {
                    String strSubstring = str4.substring(0, i);
                    strSubstring.getClass();
                    throw new IllegalArgumentException(a.a(strSubstring, "Expected URL scheme 'http' or 'https' but was '", "'"));
                }
                this.a = "http";
                iD += 5;
            }
        } else {
            if (feyqVar == null) {
                String strConcat = str4;
                if (strConcat.length() > 6) {
                    strConcat = fdgn.Z(strConcat, 6).concat("...");
                }
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no scheme was found for ".concat(strConcat));
            }
            this.a = feyqVar.b;
        }
        int i5 = iD;
        int i6 = 0;
        while (true) {
            c = '\\';
            c2 = '/';
            if (i5 >= iE || !((cCharAt2 = str4.charAt(i5)) == '/' || cCharAt2 == '\\')) {
                break;
            }
            i6++;
            i5++;
        }
        char c4 = '?';
        char c5 = '#';
        if (i6 < 2 && feyqVar != null) {
            z = true;
            if (fdbq.f(feyqVar.b, this.a)) {
                this.b = feyqVar.d();
                this.c = feyqVar.a();
                this.d = feyqVar.c;
                this.e = feyqVar.d;
                List list = this.f;
                list.clear();
                list.addAll(feyqVar.h());
                if (iD == iE || str4.charAt(iD) == '#') {
                    b(feyqVar.c());
                }
                str2 = str4;
            }
            iB2 = fezr.b(str2, "?#", iD, iE);
            if (iD != iB2) {
                char cCharAt5 = str2.charAt(iD);
                if (cCharAt5 == '/' || cCharAt5 == '\\') {
                    List list2 = this.f;
                    list2.clear();
                    list2.add("");
                    iD++;
                } else {
                    this.f.set(r2.size() - 1, "");
                }
                int i7 = iD;
                while (i7 < iB2) {
                    int iB3 = fezr.b(str2, "/\\", i7, iB2);
                    String strE = feyp.e(str2, i7, iB3, " \"<>^`{}|/\\?#", true, false, false, false, 240);
                    if (!fdbq.f(strE, ".")) {
                        boolean z2 = z;
                        if (!fdgn.j(strE, "%2e", z2)) {
                            if (fdbq.f(strE, "..") || fdgn.j(strE, "%2e.", z2) || fdgn.j(strE, ".%2e", z2) || fdgn.j(strE, "%2e%2e", z2)) {
                                List list3 = this.f;
                                if (((String) list3.remove(list3.size() - 1)).length() != 0 || list3.isEmpty()) {
                                    list3.add("");
                                } else {
                                    list3.set(list3.size() - 1, "");
                                }
                            } else {
                                List list4 = this.f;
                                if (((CharSequence) list4.get(list4.size() - 1)).length() == 0) {
                                    list4.set(list4.size() - 1, strE);
                                } else {
                                    list4.add(strE);
                                }
                                if (iB3 < iB2) {
                                    list4.add("");
                                }
                            }
                        }
                    }
                    i7 = iB3 < iB2 ? iB3 + 1 : iB3;
                    z = true;
                }
            }
            if (iB2 < iE || str2.charAt(iB2) != '?') {
                c3 = '#';
            } else {
                c3 = '#';
                int iA = fezr.a(str2, '#', iB2, iE);
                this.g = feyp.d(feyp.e(str2, iB2 + 1, iA, " \"'<>#", true, false, true, false, 208));
                iB2 = iA;
            }
            if (iB2 < iE || str2.charAt(iB2) != c3) {
            }
            this.h = feyp.e(str2, iB2 + 1, iE, "", true, false, false, true, 176);
            return;
        }
        z = true;
        int i8 = iD + i6;
        boolean z3 = false;
        boolean z4 = false;
        while (true) {
            iB = fezr.b(str4, "@/\\?#", i8, iE);
            if (iB == iE || (cCharAt = str4.charAt(iB)) == c5 || cCharAt == c2 || cCharAt == c || cCharAt == c4) {
                break;
            }
            if (cCharAt == '@') {
                if (z3) {
                    int i9 = i8;
                    i4 = iB;
                    String str5 = this.c;
                    char[] cArr = feyq.a;
                    str3 = str;
                    this.c = str5 + "%40" + feyp.e(str3, i9, i4, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 240);
                } else {
                    int i10 = i8;
                    int iA2 = fezr.a(str4, ':', i10, iB);
                    char[] cArr2 = feyq.a;
                    String strE2 = feyp.e(str, i10, iA2, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 240);
                    if (z4) {
                        strE2 = this.b + "%40" + strE2;
                    }
                    this.b = strE2;
                    if (iA2 != iB) {
                        int i11 = iA2 + 1;
                        i4 = iB;
                        this.c = feyp.e(str, i11, i4, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, 240);
                        z3 = z;
                    } else {
                        i4 = iB;
                    }
                    str3 = str;
                    z4 = z;
                }
                i8 = i4 + 1;
                str4 = str3;
                c4 = '?';
                c = '\\';
                c2 = '/';
                c5 = '#';
            }
        }
        int i12 = i8;
        iD = iB;
        str2 = str4;
        int i13 = i12;
        while (true) {
            if (i13 < iD) {
                char cCharAt6 = str2.charAt(i13);
                if (cCharAt6 == ':') {
                    i2 = i13;
                    break;
                }
                if (cCharAt6 == '[') {
                    do {
                        i13++;
                        if (i13 < iD) {
                        }
                    } while (str2.charAt(i13) != ']');
                }
                i13++;
            } else {
                i2 = iD;
                break;
            }
        }
        int i14 = i2 + 1;
        if (i14 < iD) {
            char[] cArr3 = feyq.a;
            this.d = fezo.a(feyp.c(str2, i12, i2, false, 4));
            try {
                i3 = Integer.parseInt(feyp.e(str2, i14, iD, "", false, false, false, false, 248));
            } catch (NumberFormatException unused) {
            }
            if (i3 <= 0 || i3 >= 65536) {
                i3 = -1;
            }
            this.e = i3;
            if (i3 == -1) {
                String strSubstring2 = str2.substring(i14, iD);
                strSubstring2.getClass();
                throw new IllegalArgumentException(a.a(strSubstring2, "Invalid URL port: \"", "\""));
            }
        } else {
            char[] cArr4 = feyq.a;
            this.d = fezo.a(feyp.c(str2, i12, i2, false, 4));
            String str6 = this.a;
            str6.getClass();
            this.e = feyp.a(str6);
        }
        if (this.d == null) {
            String strSubstring3 = str2.substring(i12, i2);
            strSubstring3.getClass();
            throw new IllegalArgumentException(a.a(strSubstring3, "Invalid URL host: \"", "\""));
        }
        iB2 = fezr.b(str2, "?#", iD, iE);
        if (iD != iB2) {
        }
        if (iB2 < iE) {
            c3 = '#';
        }
        if (iB2 < iE) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.a;
        if (str != null) {
            sb.append(str);
            sb.append("://");
        } else {
            sb.append("//");
        }
        if (this.b.length() > 0 || this.c.length() > 0) {
            sb.append(this.b);
            if (this.c.length() > 0) {
                sb.append(':');
                sb.append(this.c);
            }
            sb.append('@');
        }
        String str2 = this.d;
        if (str2 != null) {
            if (fdgn.J(str2, ':')) {
                sb.append('[');
                sb.append(this.d);
                sb.append(']');
            } else {
                sb.append(this.d);
            }
        }
        if (this.e != -1 || this.a != null) {
            int iD = d();
            if (this.a != null) {
                char[] cArr = feyq.a;
                String str3 = this.a;
                str3.getClass();
                if (iD != feyp.a(str3)) {
                    sb.append(':');
                    sb.append(iD);
                }
            }
        }
        char[] cArr2 = feyq.a;
        List list = this.f;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            sb.append('/');
            sb.append((String) list.get(i));
        }
        if (this.g != null) {
            sb.append('?');
            List list2 = this.g;
            list2.getClass();
            fddo fddoVarQ = fddu.q(fddu.r(0, list2.size()), 2);
            int i2 = fddoVarQ.a;
            int i3 = fddoVarQ.b;
            int i4 = fddoVarQ.c;
            if ((i4 > 0 && i2 <= i3) || (i4 < 0 && i3 <= i2)) {
                while (true) {
                    String str4 = (String) list2.get(i2);
                    String str5 = (String) list2.get(i2 + 1);
                    if (i2 > 0) {
                        sb.append('&');
                    }
                    sb.append(str4);
                    if (str5 != null) {
                        sb.append('=');
                        sb.append(str5);
                    }
                    if (i2 == i3) {
                        break;
                    }
                    i2 += i4;
                }
            }
        }
        if (this.h != null) {
            sb.append('#');
            sb.append(this.h);
        }
        return sb.toString();
    }
}
