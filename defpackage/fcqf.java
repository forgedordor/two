package defpackage;

import java.security.cert.CertificateParsingException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLSession;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fcqf implements HostnameVerifier {
    public static final fcqf a = new fcqf();
    private static final Pattern b = Pattern.compile("([0-9a-fA-F]*:[0-9a-fA-F:.]*)|([\\d.]+)");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private fcqf() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static List a(X509Certificate x509Certificate, int i) throws CertificateParsingException {
        Integer num;
        String str;
        ArrayList arrayList = new ArrayList();
        try {
            Collection<List<?>> subjectAlternativeNames = x509Certificate.getSubjectAlternativeNames();
            if (subjectAlternativeNames == null) {
                return Collections.EMPTY_LIST;
            }
            for (List<?> list : subjectAlternativeNames) {
                if (list != null && list.size() >= 2 && (num = (Integer) list.get(0)) != null && num.intValue() == i && (str = (String) list.get(1)) != null) {
                    arrayList.add(str);
                }
            }
            return arrayList;
        } catch (CertificateParsingException unused) {
            return Collections.EMPTY_LIST;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean b(String str, String str2) {
        if (str != null && str.length() != 0 && !str.startsWith(".") && !str.endsWith("..") && str2 != null && str2.length() != 0 && !str2.startsWith(".") && !str2.endsWith("..")) {
            if (!str.endsWith(".")) {
                str = str.concat(".");
            }
            if (!str2.endsWith(".")) {
                str2 = str2.concat(".");
            }
            String strC = ejuf.c(str2);
            if (!strC.contains("*")) {
                return str.equals(strC);
            }
            if (!strC.startsWith("*.") || strC.indexOf(42, 1) != -1 || str.length() < strC.length() || "*.".equals(strC)) {
                return false;
            }
            String strSubstring = strC.substring(1);
            if (!str.endsWith(strSubstring)) {
                return false;
            }
            int length = str.length() - strSubstring.length();
            return length <= 0 || str.lastIndexOf(46, length + (-1)) == -1;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r7v17, resolved type: java.lang.Object[] */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x021a, code lost:
    
        throw new java.lang.IllegalStateException("Unexpected end of DN: ".concat(java.lang.String.valueOf(r4)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0152, code lost:
    
        r7 = r3.d;
        r8 = new java.lang.String(r9, r7, r3.e - r7);
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // javax.net.ssl.HostnameVerifier
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean verify(String str, SSLSession sSLSession) throws CertificateParsingException {
        boolean z;
        boolean z2;
        String str2;
        int i;
        char[] cArr;
        char c;
        int i2;
        char c2;
        int length = str.length();
        boolean z3 = false;
        int i3 = 0;
        while (i3 < length && str.charAt(i3) < 128) {
            i3++;
        }
        int i4 = length;
        while (true) {
            z = true;
            if (i3 >= length) {
                break;
            }
            char cCharAt = str.charAt(i3);
            if (cCharAt < 2048) {
                i4 += (127 - cCharAt) >>> 31;
                i3++;
            } else {
                int length2 = str.length();
                int i5 = 0;
                while (i3 < length2) {
                    char cCharAt2 = str.charAt(i3);
                    if (cCharAt2 < 2048) {
                        i5 += (127 - cCharAt2) >>> 31;
                    } else {
                        i5 += 2;
                        if (cCharAt2 >= 55296 && cCharAt2 <= 57343) {
                            if (Character.codePointAt(str, i3) == cCharAt2) {
                                throw new IllegalArgumentException(a.g(i3, "Unpaired surrogate at index "));
                            }
                            i3++;
                        }
                    }
                    i3++;
                }
                i4 += i5;
            }
        }
        if (i4 < length) {
            throw new IllegalArgumentException("UTF-8 length does not fit in int: " + (i4 + 4294967296L));
        }
        if (i4 != str.length()) {
            return false;
        }
        try {
            X509Certificate x509Certificate = (X509Certificate) sSLSession.getPeerCertificates()[0];
            if (b.matcher(str).matches()) {
                List listA = a(x509Certificate, 7);
                int size = listA.size();
                for (int i6 = 0; i6 < size; i6++) {
                    if (str.equalsIgnoreCase((String) listA.get(i6))) {
                        return true;
                    }
                }
                return false;
            }
            String strC = ejuf.c(str);
            List listA2 = a(x509Certificate, 2);
            int size2 = listA2.size();
            int i7 = 0;
            Object[] objArr = false;
            while (i7 < size2) {
                if (b(strC, (String) listA2.get(i7))) {
                    return true;
                }
                i7++;
                objArr = true;
            }
            if (objArr == true) {
                return false;
            }
            fcqc fcqcVar = new fcqc(x509Certificate.getSubjectX500Principal());
            fcqcVar.c = 0;
            fcqcVar.d = 0;
            fcqcVar.e = 0;
            fcqcVar.f = 0;
            String str3 = fcqcVar.a;
            fcqcVar.g = str3.toCharArray();
            String strC2 = fcqcVar.c();
            if (strC2 == null) {
                z2 = z3;
                str2 = null;
            } else {
                while (true) {
                    String str4 = "";
                    int i8 = fcqcVar.c;
                    int i9 = fcqcVar.b;
                    if (i8 == i9) {
                        break;
                    }
                    char c3 = fcqcVar.g[i8];
                    z2 = z3;
                    boolean z4 = z;
                    if (c3 == '\"') {
                        int i10 = i8 + 1;
                        fcqcVar.c = i10;
                        fcqcVar.d = i10;
                        fcqcVar.e = i10;
                        while (true) {
                            int i11 = fcqcVar.c;
                            if (i11 == i9) {
                                throw new IllegalStateException("Unexpected end of DN: ".concat(String.valueOf(str3)));
                            }
                            char[] cArr2 = fcqcVar.g;
                            char c4 = cArr2[i11];
                            if (c4 == '\"') {
                                fcqcVar.c = i11 + 1;
                                while (true) {
                                    int i12 = fcqcVar.c;
                                    if (i12 >= i9 || fcqcVar.g[i12] != ' ') {
                                        break;
                                    }
                                    fcqcVar.c = i12 + 1;
                                }
                                char[] cArr3 = fcqcVar.g;
                                int i13 = fcqcVar.d;
                                str4 = new String(cArr3, i13, fcqcVar.e - i13);
                            } else {
                                if (c4 == '\\') {
                                    cArr2[fcqcVar.e] = fcqcVar.a();
                                } else {
                                    cArr2[fcqcVar.e] = c4;
                                }
                                fcqcVar.c++;
                                fcqcVar.e++;
                            }
                        }
                    } else if (c3 == '#') {
                        if (i8 + 4 >= i9) {
                            throw new IllegalStateException("Unexpected end of DN: ".concat(String.valueOf(str3)));
                        }
                        fcqcVar.d = i8;
                        fcqcVar.c = i8 + 1;
                        while (true) {
                            i = fcqcVar.c;
                            if (i == i9 || (c = (cArr = fcqcVar.g)[i]) == '+' || c == ',' || c == ';') {
                                break;
                            }
                            if (c == ' ') {
                                fcqcVar.e = i;
                                fcqcVar.c = i + 1;
                                while (true) {
                                    int i14 = fcqcVar.c;
                                    if (i14 >= i9 || fcqcVar.g[i14] != ' ') {
                                        break;
                                    }
                                    fcqcVar.c = i14 + 1;
                                }
                            } else {
                                if (c >= 'A' && c <= 'F') {
                                    cArr[i] = (char) (c + ' ');
                                }
                                fcqcVar.c = i + 1;
                            }
                        }
                        fcqcVar.e = i;
                        int i15 = fcqcVar.e;
                        int i16 = fcqcVar.d;
                        int i17 = i15 - i16;
                        if (i17 < 5 || (i17 & 1) == 0) {
                            break;
                        }
                        int i18 = i17 >> 1;
                        byte[] bArr = new byte[i18];
                        int i19 = i16 + 1;
                        int i20 = z2 ? 1 : 0;
                        while (i20 < i18) {
                            bArr[i20] = (byte) fcqcVar.b(i19);
                            i20++;
                            i19 += 2;
                        }
                        str4 = new String(fcqcVar.g, fcqcVar.d, i17);
                    } else if (c3 != '+' && c3 != ',' && c3 != ';') {
                        try {
                            fcqcVar.d = i8;
                            fcqcVar.e = i8;
                            while (true) {
                                int i21 = fcqcVar.c;
                                if (i21 >= i9) {
                                    char[] cArr4 = fcqcVar.g;
                                    int i22 = fcqcVar.d;
                                    str4 = new String(cArr4, i22, fcqcVar.e - i22);
                                    break;
                                }
                                char[] cArr5 = fcqcVar.g;
                                char c5 = cArr5[i21];
                                if (c5 == ' ') {
                                    int i23 = fcqcVar.e;
                                    fcqcVar.f = i23;
                                    fcqcVar.c = i21 + 1;
                                    fcqcVar.e = i23 + 1;
                                    cArr5[i23] = ' ';
                                    while (true) {
                                        i2 = fcqcVar.c;
                                        if (i2 >= i9) {
                                            break;
                                        }
                                        char[] cArr6 = fcqcVar.g;
                                        if (cArr6[i2] != ' ') {
                                            break;
                                        }
                                        int i24 = fcqcVar.e;
                                        fcqcVar.e = i24 + 1;
                                        cArr6[i24] = ' ';
                                        fcqcVar.c = i2 + 1;
                                    }
                                    if (i2 == i9 || (c2 = fcqcVar.g[i2]) == ',' || c2 == '+' || c2 == ';') {
                                        break;
                                    }
                                } else {
                                    if (c5 == ';') {
                                        break;
                                    }
                                    if (c5 == '\\') {
                                        int i25 = fcqcVar.e;
                                        fcqcVar.e = i25 + 1;
                                        cArr5[i25] = fcqcVar.a();
                                        fcqcVar.c++;
                                    } else {
                                        if (c5 == '+' || c5 == ',') {
                                            break;
                                        }
                                        int i26 = fcqcVar.e;
                                        fcqcVar.e = i26 + 1;
                                        cArr5[i26] = c5;
                                        fcqcVar.c = i21 + 1;
                                    }
                                }
                            }
                            char[] cArr7 = fcqcVar.g;
                            int i27 = fcqcVar.d;
                            str4 = new String(cArr7, i27, fcqcVar.f - i27);
                        } catch (SSLException unused) {
                            return z2;
                        }
                    }
                    if ("cn".equalsIgnoreCase(strC2)) {
                        str2 = str4;
                        break;
                    }
                    int i28 = fcqcVar.c;
                    if (i28 >= i9) {
                        break;
                    }
                    char c6 = fcqcVar.g[i28];
                    if (c6 != ',' && c6 != ';' && c6 != '+') {
                        throw new IllegalStateException("Malformed DN: ".concat(String.valueOf(str3)));
                    }
                    fcqcVar.c = i28 + 1;
                    strC2 = fcqcVar.c();
                    if (strC2 == null) {
                        throw new IllegalStateException("Malformed DN: ".concat(String.valueOf(str3)));
                    }
                    z3 = z2 ? 1 : 0;
                    z = z4;
                }
            }
            return str2 != null ? b(strC, str2) : z2;
        } catch (SSLException unused2) {
            return false;
        }
    }
}
