package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class feyp {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int a(String str) {
        str.getClass();
        if (fdbq.f(str, "http")) {
            return 80;
        }
        return !fdbq.f(str, "https") ? -1 : 443;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final feyq b(String str) {
        str.getClass();
        feyo feyoVar = new feyo();
        feyoVar.c(null, str);
        return feyoVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ String c(String str, int i, int i2, boolean z, int i3) {
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        boolean z2 = true;
        if (1 == (i3 & 1)) {
            i = 0;
        }
        boolean z3 = z & ((i3 & 4) == 0);
        str.getClass();
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%') {
                z2 = z3;
            } else if (cCharAt != '+' || !z3) {
                iCharCount++;
            }
            ffez ffezVar = new ffez();
            ffezVar.V(str, i, iCharCount);
            while (iCharCount < i2) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (iCodePointAt == 37) {
                    int i4 = iCharCount + 2;
                    if (i4 < i2) {
                        int iF = fezr.f(str.charAt(iCharCount + 1));
                        int iF2 = fezr.f(str.charAt(i4));
                        if (iF == -1 || iF2 == -1) {
                            iCodePointAt = 37;
                            ffezVar.W(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            ffezVar.P((iF << 4) + iF2);
                            iCharCount = Character.charCount(37) + i4;
                        }
                    } else {
                        iCodePointAt = 37;
                    }
                }
                if (iCodePointAt == 43 && z2) {
                    ffezVar.P(32);
                    iCharCount++;
                } else {
                    ffezVar.W(iCodePointAt);
                    iCharCount += Character.charCount(iCodePointAt);
                }
            }
            return ffezVar.n();
        }
        String strSubstring = str.substring(i, i2);
        strSubstring.getClass();
        return strSubstring;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final List d(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iN = fdgn.N(str, '&', i, 4);
            if (iN == -1) {
                iN = str.length();
            }
            int iN2 = fdgn.N(str, '=', i, 4);
            if (iN2 == -1 || iN2 > iN) {
                String strSubstring = str.substring(i, iN);
                strSubstring.getClass();
                arrayList.add(strSubstring);
                arrayList.add(null);
            } else {
                String strSubstring2 = str.substring(i, iN2);
                strSubstring2.getClass();
                arrayList.add(strSubstring2);
                String strSubstring3 = str.substring(iN2 + 1, iN);
                strSubstring3.getClass();
                arrayList.add(strSubstring3);
            }
            i = iN + 1;
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ String e(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, int i3) {
        char c;
        int i4;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z5 = true;
        int i5 = 1 == (i3 & 1) ? 0 : i;
        boolean z6 = ((i3 & 8) == 0) & z;
        boolean z7 = ((i3 & 16) == 0) & z2;
        boolean z8 = ((i3 & 32) == 0) & z3;
        boolean z9 = ((i3 & 64) == 0) & z4;
        str.getClass();
        int iCharCount = i5;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i6 = 43;
            int i7 = 127;
            if (iCodePointAt >= 32 && iCodePointAt != 127 && ((iCodePointAt < 128 || z9) && !fdgn.J(str2, (char) iCodePointAt) && (iCodePointAt != 37 || (z6 && (!z7 || f(str, iCharCount, length)))))) {
                if (iCodePointAt == 43 && z8) {
                    z8 = true;
                } else {
                    iCharCount += Character.charCount(iCodePointAt);
                }
            }
            ffez ffezVar = new ffez();
            ffezVar.V(str, i5, iCharCount);
            ffez ffezVar2 = null;
            while (iCharCount < length) {
                int iCodePointAt2 = str.codePointAt(iCharCount);
                if (z6) {
                    if (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12) {
                        if (iCodePointAt2 == 13) {
                            iCodePointAt2 = 13;
                        }
                    }
                    c = '%';
                } else if (iCodePointAt2 == i6 && z8) {
                    ffezVar.ac(z5 != z6 ? "%2B" : "+");
                    c = '%';
                } else {
                    if (iCodePointAt2 >= 32 && iCodePointAt2 != i7) {
                        if ((iCodePointAt2 < 128 || z9) && !fdgn.J(str2, (char) iCodePointAt2)) {
                            if (iCodePointAt2 != 37) {
                                i4 = iCodePointAt2;
                            } else if (z6 && (!z7 || f(str, iCharCount, length))) {
                                i4 = 37;
                            }
                            ffezVar.W(iCodePointAt2);
                            iCodePointAt2 = i4;
                            c = '%';
                        }
                    }
                    if (ffezVar2 == null) {
                        ffezVar2 = new ffez();
                    }
                    ffezVar2.W(iCodePointAt2);
                    while (!ffezVar2.E()) {
                        byte bD = ffezVar2.d();
                        ffezVar.P(37);
                        char[] cArr = feyq.a;
                        ffezVar.P(cArr[(bD & 255) >> 4]);
                        ffezVar.P(cArr[bD & 15]);
                    }
                    c = '%';
                }
                iCharCount += Character.charCount(iCodePointAt2);
                z5 = true;
                i6 = 43;
                i7 = 127;
            }
            return ffezVar.n();
        }
        String strSubstring = str.substring(i5, length);
        strSubstring.getClass();
        return strSubstring;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final boolean f(String str, int i, int i2) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && fezr.f(str.charAt(i + 1)) != -1 && fezr.f(str.charAt(i3)) != -1;
    }
}
