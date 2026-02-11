package defpackage;

import j$.util.DesugarCollections;
import java.net.IDN;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffay {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        fffd fffdVar = fffd.a;
        fffc.b("\"\\");
        fffc.b("\t ,=");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0238, code lost:
    
        throw new java.lang.IllegalArgumentException("Failed requirement.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x023f, code lost:
    
        throw new java.lang.IllegalArgumentException("Failed requirement.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x0246, code lost:
    
        throw new java.lang.IllegalArgumentException("Failed requirement.");
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0231, code lost:
    
        throw new java.lang.IllegalArgumentException("Failed requirement.");
     */
    /* JADX WARN: Removed duplicated region for block: B:216:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x0435  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04b3  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x04d4  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0148 A[Catch: IllegalArgumentException -> 0x0263, TryCatch #0 {IllegalArgumentException -> 0x0263, blocks: (B:44:0x0106, B:46:0x0110, B:48:0x011a, B:51:0x012a, B:71:0x01bc, B:55:0x0148, B:57:0x0154, B:60:0x0165, B:62:0x0171, B:66:0x019d, B:68:0x01a9, B:76:0x01d2, B:79:0x01d8, B:95:0x01f7), top: B:285:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0163 A[PHI: r5 r6
      0x0163: PHI (r5v27 int) = (r5v26 int), (r5v31 int) binds: [B:54:0x0146, B:58:0x0161] A[DONT_GENERATE, DONT_INLINE]
      0x0163: PHI (r6v15 int) = (r6v14 int), (r6v22 int) binds: [B:54:0x0146, B:58:0x0161] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0165 A[Catch: IllegalArgumentException -> 0x0263, TryCatch #0 {IllegalArgumentException -> 0x0263, blocks: (B:44:0x0106, B:46:0x0110, B:48:0x011a, B:51:0x012a, B:71:0x01bc, B:55:0x0148, B:57:0x0154, B:60:0x0165, B:62:0x0171, B:66:0x019d, B:68:0x01a9, B:76:0x01d2, B:79:0x01d8, B:95:0x01f7), top: B:285:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0199 A[PHI: r4 r6
      0x0199: PHI (r4v26 int) = (r4v24 int), (r4v29 int) binds: [B:59:0x0163, B:63:0x0197] A[DONT_GENERATE, DONT_INLINE]
      0x0199: PHI (r6v16 int) = (r6v15 int), (r6v19 int) binds: [B:59:0x0163, B:63:0x0197] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x019d A[Catch: IllegalArgumentException -> 0x0263, TryCatch #0 {IllegalArgumentException -> 0x0263, blocks: (B:44:0x0106, B:46:0x0110, B:48:0x011a, B:51:0x012a, B:71:0x01bc, B:55:0x0148, B:57:0x0154, B:60:0x0165, B:62:0x0171, B:66:0x019d, B:68:0x01a9, B:76:0x01d2, B:79:0x01d8, B:95:0x01f7), top: B:285:0x0106 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ba A[PHI: r1 r4 r31
      0x01ba: PHI (r1v29 int) = (r1v11 int), (r1v28 int), (r1v11 int) binds: [B:65:0x019b, B:68:0x01a9, B:62:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x01ba: PHI (r4v27 int) = (r4v26 int), (r4v26 int), (r4v32 int) binds: [B:65:0x019b, B:68:0x01a9, B:62:0x0171] A[DONT_GENERATE, DONT_INLINE]
      0x01ba: PHI (r31v4 int) = (r31v3 int), (r31v3 int), (r31v5 int) binds: [B:65:0x019b, B:68:0x01a9, B:62:0x0171] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void a(fexz fexzVar, feyq feyqVar, feyn feynVar) {
        int i;
        boolean z;
        List listUnmodifiableList;
        List listUnmodifiableList2;
        List list;
        int i2;
        int i3;
        ArrayList arrayList;
        int i4;
        feyq feyqVar2;
        fexx fexxVar;
        boolean z2;
        boolean z3;
        String str;
        boolean z4;
        String strA;
        String strA2;
        String strA3;
        int i5;
        char c;
        List listR;
        List listR2;
        int i6;
        int size;
        String strM;
        List list2;
        int i7;
        int i8;
        int i9;
        ArrayList arrayList2;
        String str2;
        long j;
        char c2;
        int i10;
        long j2;
        if (fexzVar == fexz.a) {
            return;
        }
        Pattern pattern = fexx.a;
        int iA = feynVar.a();
        boolean z5 = false;
        int i11 = 0;
        ArrayList arrayList3 = null;
        while (true) {
            i = 2;
            z = true;
            if (i11 >= iA) {
                break;
            }
            if (fdgn.j("Set-Cookie", feynVar.c(i11), true)) {
                if (arrayList3 == null) {
                    arrayList3 = new ArrayList(2);
                }
                arrayList3.add(feynVar.d(i11));
            }
            i11++;
        }
        if (arrayList3 != null) {
            listUnmodifiableList = DesugarCollections.unmodifiableList(arrayList3);
            listUnmodifiableList.getClass();
        } else {
            listUnmodifiableList = fcvo.a;
        }
        List list3 = listUnmodifiableList;
        int size2 = list3.size();
        int i12 = 0;
        ArrayList arrayList4 = null;
        loop1: while (i12 < size2) {
            String str3 = (String) list3.get(i12);
            str3.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            char c3 = ';';
            int iD = fezr.D(str3, ';', z5 ? 1 : 0, 6);
            char c4 = '=';
            int iD2 = fezr.D(str3, '=', iD, i);
            if (iD2 == iD) {
                list = list3;
                i2 = size2;
                i3 = i12;
                i4 = i;
                z3 = z;
                arrayList = arrayList4;
                fexxVar = null;
                z2 = z5 ? 1 : 0;
            } else {
                String strM2 = fezr.m(str3, z5 ? 1 : 0, iD2);
                if (strM2.length() != 0 && fezr.c(strM2) == -1) {
                    String strM3 = fezr.m(str3, iD2 + 1, iD);
                    if (fezr.c(strM3) == -1) {
                        int length = str3.length();
                        int i13 = iD + 1;
                        long j3 = 253402300799999L;
                        boolean z6 = z5 ? 1 : 0;
                        boolean z7 = z6;
                        boolean z8 = z7;
                        boolean z9 = z;
                        long timeInMillis = 253402300799999L;
                        String str4 = null;
                        long j4 = -1;
                        String str5 = null;
                        ?? r3 = z5;
                        while (true) {
                            if (i13 < length) {
                                int iA2 = fezr.a(str3, c3, i13, length);
                                int iA3 = fezr.a(str3, c4, i13, iA2);
                                String strM4 = fezr.m(str3, i13, iA3);
                                String strM5 = iA3 < iA2 ? fezr.m(str3, iA3 + 1, iA2) : "";
                                if (fdgn.j(strM4, "expires", z)) {
                                    try {
                                        int length2 = strM5.length();
                                        int iA4 = fexw.a(strM5, r3, length2, r3);
                                        Pattern pattern2 = fexx.d;
                                        Matcher matcher = pattern2.matcher(strM5);
                                        list2 = list3;
                                        i7 = length;
                                        i8 = size2;
                                        i9 = i12;
                                        arrayList2 = arrayList4;
                                        str2 = str3;
                                        int i14 = -1;
                                        int i15 = -1;
                                        int iO = -1;
                                        int i16 = -1;
                                        int i17 = -1;
                                        int i18 = -1;
                                        while (iA4 < length2) {
                                            j = jCurrentTimeMillis;
                                            try {
                                                int iA5 = fexw.a(strM5, iA4 + 1, length2, true);
                                                matcher.region(iA4, iA5);
                                                int i19 = -1;
                                                if (i15 != -1) {
                                                    if (i16 != i19) {
                                                        if (iO != i19) {
                                                            Pattern pattern3 = fexx.b;
                                                            if (matcher.usePattern(pattern3).matches()) {
                                                                String strGroup = matcher.group(1);
                                                                strGroup.getClass();
                                                                Locale locale = Locale.US;
                                                                locale.getClass();
                                                                String lowerCase = strGroup.toLowerCase(locale);
                                                                lowerCase.getClass();
                                                                String strPattern = pattern3.pattern();
                                                                strPattern.getClass();
                                                                i10 = i15;
                                                                iO = fdgn.O(strPattern, lowerCase, 0, false, 6) / 4;
                                                                i15 = i10;
                                                            } else {
                                                                iO = -1;
                                                                i19 = -1;
                                                                i10 = i15;
                                                                if (i14 != i19) {
                                                                    i15 = i10;
                                                                } else if (matcher.usePattern(fexx.a).matches()) {
                                                                    String strGroup2 = matcher.group(1);
                                                                    strGroup2.getClass();
                                                                    i14 = Integer.parseInt(strGroup2);
                                                                    i15 = i10;
                                                                } else {
                                                                    i15 = i10;
                                                                    i14 = -1;
                                                                }
                                                            }
                                                        } else {
                                                            i10 = i15;
                                                            if (i14 != i19) {
                                                            }
                                                        }
                                                    } else if (matcher.usePattern(fexx.c).matches()) {
                                                        String strGroup3 = matcher.group(1);
                                                        strGroup3.getClass();
                                                        i16 = Integer.parseInt(strGroup3);
                                                    } else {
                                                        i16 = -1;
                                                        i19 = -1;
                                                        if (iO != i19) {
                                                        }
                                                    }
                                                } else if (matcher.usePattern(pattern2).matches()) {
                                                    String strGroup4 = matcher.group(1);
                                                    strGroup4.getClass();
                                                    i15 = Integer.parseInt(strGroup4);
                                                    try {
                                                        String strGroup5 = matcher.group(2);
                                                        strGroup5.getClass();
                                                        int i20 = Integer.parseInt(strGroup5);
                                                        String strGroup6 = matcher.group(3);
                                                        strGroup6.getClass();
                                                        i18 = Integer.parseInt(strGroup6);
                                                        i17 = i20;
                                                    } catch (IllegalArgumentException unused) {
                                                        c2 = 2;
                                                    }
                                                } else {
                                                    i15 = -1;
                                                    i19 = -1;
                                                    if (i16 != i19) {
                                                    }
                                                }
                                                iA4 = fexw.a(strM5, iA5 + 1, length2, false);
                                                jCurrentTimeMillis = j;
                                            } catch (IllegalArgumentException unused2) {
                                                c2 = 2;
                                                i13 = iA2 + 1;
                                                list3 = list2;
                                                length = i7;
                                                size2 = i8;
                                                i12 = i9;
                                                arrayList4 = arrayList2;
                                                str3 = str2;
                                                jCurrentTimeMillis = j;
                                                r3 = 0;
                                                z = true;
                                                c3 = ';';
                                                c4 = '=';
                                            }
                                        }
                                        j = jCurrentTimeMillis;
                                        if (i14 >= 70 && i14 < 100) {
                                            i14 += 1900;
                                        }
                                        if (i14 >= 0 && i14 < 70) {
                                            i14 += 2000;
                                        }
                                        if (i14 < 1601) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        if (iO == -1) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        if (i16 <= 0 || i16 >= 32) {
                                            break loop1;
                                        }
                                        if (i15 < 0 || i15 >= 24) {
                                            break loop1;
                                        }
                                        if (i17 < 0 || i17 >= 60) {
                                            break loop1;
                                        }
                                        if (i18 < 0 || i18 >= 60) {
                                            break loop1;
                                        }
                                        GregorianCalendar gregorianCalendar = new GregorianCalendar(fezr.d);
                                        gregorianCalendar.setLenient(false);
                                        gregorianCalendar.set(1, i14);
                                        c2 = 2;
                                        try {
                                            gregorianCalendar.set(2, iO - 1);
                                            gregorianCalendar.set(5, i16);
                                            gregorianCalendar.set(11, i15);
                                            gregorianCalendar.set(12, i17);
                                            gregorianCalendar.set(13, i18);
                                            gregorianCalendar.set(14, 0);
                                            timeInMillis = gregorianCalendar.getTimeInMillis();
                                            z8 = true;
                                        } catch (NumberFormatException | IllegalArgumentException unused3) {
                                        }
                                    } catch (IllegalArgumentException unused4) {
                                        list2 = list3;
                                        i7 = length;
                                        i8 = size2;
                                        i9 = i12;
                                        arrayList2 = arrayList4;
                                        str2 = str3;
                                        j = jCurrentTimeMillis;
                                    }
                                } else {
                                    list2 = list3;
                                    i7 = length;
                                    i8 = size2;
                                    i9 = i12;
                                    arrayList2 = arrayList4;
                                    str2 = str3;
                                    j = jCurrentTimeMillis;
                                    c2 = 2;
                                    if (fdgn.j(strM4, "max-age", true)) {
                                        try {
                                            j2 = Long.parseLong(strM5);
                                        } catch (NumberFormatException e) {
                                            if (!new fdgl("-?\\d+").e(strM5)) {
                                                throw e;
                                            }
                                            if (!fdgn.t(strM5, "-")) {
                                                j4 = Long.MAX_VALUE;
                                            }
                                        }
                                        j4 = j2 <= 0 ? Long.MIN_VALUE : j2;
                                        z8 = true;
                                    } else if (fdgn.j(strM4, "domain", true)) {
                                        if (fdgn.n(strM5, ".")) {
                                            throw new IllegalArgumentException("Failed requirement.");
                                        }
                                        String strA4 = fezo.a(fdgn.A(strM5, "."));
                                        if (strA4 == null) {
                                            throw new IllegalArgumentException();
                                        }
                                        str4 = strA4;
                                        z9 = false;
                                    } else if (fdgn.j(strM4, "path", true)) {
                                        str5 = strM5;
                                    } else if (fdgn.j(strM4, "secure", true)) {
                                        z6 = true;
                                    } else if (fdgn.j(strM4, "httponly", true)) {
                                        z7 = true;
                                    }
                                }
                                i13 = iA2 + 1;
                                list3 = list2;
                                length = i7;
                                size2 = i8;
                                i12 = i9;
                                arrayList4 = arrayList2;
                                str3 = str2;
                                jCurrentTimeMillis = j;
                                r3 = 0;
                                z = true;
                                c3 = ';';
                                c4 = '=';
                            } else {
                                list = list3;
                                i2 = size2;
                                i3 = i12;
                                arrayList = arrayList4;
                                long j5 = jCurrentTimeMillis;
                                i4 = 2;
                                if (j4 == Long.MIN_VALUE) {
                                    feyqVar2 = feyqVar;
                                    j3 = Long.MIN_VALUE;
                                } else if (j4 != -1) {
                                    long j6 = j5 + (j4 <= 9223372036854775L ? j4 * 1000 : Long.MAX_VALUE);
                                    if (j6 < j5 || j6 > 253402300799999L) {
                                        feyqVar2 = feyqVar;
                                    } else {
                                        feyqVar2 = feyqVar;
                                        j3 = j6;
                                    }
                                } else {
                                    feyqVar2 = feyqVar;
                                    j3 = timeInMillis;
                                }
                                String str6 = feyqVar2.c;
                                if (str4 == null) {
                                    str4 = str6;
                                } else if (!fdbq.f(str6, str4) && (!fdgn.n(str6, str4) || str6.charAt((str6.length() - str4.length()) - 1) != '.' || fezr.t(str6))) {
                                    fexxVar = null;
                                    z2 = false;
                                    z3 = true;
                                }
                                if (str6.length() != str4.length()) {
                                    ffdx ffdxVar = ffdx.c;
                                    String unicode = IDN.toUnicode(str4);
                                    unicode.getClass();
                                    List listA = ffdxVar.a(unicode);
                                    AtomicBoolean atomicBoolean = ffdxVar.d;
                                    if (atomicBoolean.get() || !atomicBoolean.compareAndSet(false, true)) {
                                        try {
                                            ffdxVar.e.await();
                                        } catch (InterruptedException unused5) {
                                            Thread.currentThread().interrupt();
                                        }
                                    } else {
                                        ffdxVar.b();
                                    }
                                    if (ffdxVar.f == null) {
                                        throw new IllegalStateException("Unable to load publicsuffixes.gz resource from the classpath.");
                                    }
                                    int size3 = listA.size();
                                    byte[][] bArr = new byte[size3][];
                                    for (int i21 = 0; i21 < size3; i21++) {
                                        String str7 = (String) listA.get(i21);
                                        Charset charset = StandardCharsets.UTF_8;
                                        charset.getClass();
                                        byte[] bytes = str7.getBytes(charset);
                                        bytes.getClass();
                                        bArr[i21] = bytes;
                                    }
                                    int i22 = 0;
                                    while (true) {
                                        if (i22 >= size3) {
                                            strA = null;
                                            break;
                                        }
                                        byte[] bArr2 = ffdxVar.f;
                                        if (bArr2 == null) {
                                            fdbq.c("publicSuffixListBytes");
                                            bArr2 = null;
                                        }
                                        strA = ffdw.a(bArr2, bArr, i22);
                                        if (strA != null) {
                                            break;
                                        } else {
                                            i22++;
                                        }
                                    }
                                    if (size3 > 1) {
                                        byte[][] bArr3 = (byte[][]) bArr.clone();
                                        int length3 = bArr3.length - 1;
                                        for (int i23 = 0; i23 < length3; i23++) {
                                            bArr3[i23] = ffdx.a;
                                            byte[] bArr4 = ffdxVar.f;
                                            if (bArr4 == null) {
                                                fdbq.c("publicSuffixListBytes");
                                                bArr4 = null;
                                            }
                                            strA2 = ffdw.a(bArr4, bArr3, i23);
                                            if (strA2 != null) {
                                                break;
                                            }
                                        }
                                        strA2 = null;
                                        if (strA2 == null) {
                                            int i24 = size3 - 1;
                                            for (int i25 = 0; i25 < i24; i25++) {
                                                byte[] bArr5 = ffdxVar.g;
                                                if (bArr5 == null) {
                                                    fdbq.c("publicSuffixExceptionListBytes");
                                                    bArr5 = null;
                                                }
                                                strA3 = ffdw.a(bArr5, bArr, i25);
                                                if (strA3 != null) {
                                                    break;
                                                }
                                            }
                                            strA3 = null;
                                            if (strA3 == null) {
                                                listR2 = fdgn.R("!".concat(strA3), new char[]{'.'});
                                            } else if (strA == null && strA2 == null) {
                                                listR2 = ffdx.b;
                                            } else {
                                                if (strA != null) {
                                                    i5 = 1;
                                                    c = 0;
                                                    listR = fdgn.R(strA, new char[]{'.'});
                                                } else {
                                                    i5 = 1;
                                                    c = 0;
                                                    listR = fcvo.a;
                                                }
                                                if (strA2 != null) {
                                                    char[] cArr = new char[i5];
                                                    cArr[c] = '.';
                                                    listR2 = fdgn.R(strA2, cArr);
                                                } else {
                                                    listR2 = fcvo.a;
                                                }
                                                if (listR.size() > listR2.size()) {
                                                    listR2 = listR;
                                                }
                                            }
                                            if (listA.size() != listR2.size()) {
                                                i6 = 0;
                                                if (((String) listR2.get(0)).charAt(0) != '!') {
                                                    strM = null;
                                                    z3 = true;
                                                }
                                                if (strM == null) {
                                                    fexxVar = null;
                                                    z2 = false;
                                                }
                                            } else {
                                                i6 = 0;
                                            }
                                            if (((String) listR2.get(i6)).charAt(i6) != '!') {
                                                size = listA.size() - listR2.size();
                                                z3 = true;
                                            } else {
                                                z3 = true;
                                                size = listA.size() - (listR2.size() + 1);
                                            }
                                            strM = fdey.m(fdey.h(fcva.ax(ffdxVar.a(str4)), size), ".", 62);
                                            if (strM == null) {
                                            }
                                        } else {
                                            strA3 = null;
                                            if (strA3 == null) {
                                            }
                                            if (listA.size() != listR2.size()) {
                                            }
                                            if (((String) listR2.get(i6)).charAt(i6) != '!') {
                                            }
                                            strM = fdey.m(fdey.h(fcva.ax(ffdxVar.a(str4)), size), ".", 62);
                                            if (strM == null) {
                                            }
                                        }
                                    } else {
                                        strA2 = null;
                                        if (strA2 == null) {
                                        }
                                    }
                                } else {
                                    z3 = true;
                                }
                                String str8 = str5;
                                if (str8 == null || !fdgn.t(str8, "/")) {
                                    String strB = feyqVar2.b();
                                    z2 = false;
                                    int iP = fdgn.P(strB, '/', 0, 6);
                                    if (iP != 0) {
                                        String strSubstring = strB.substring(0, iP);
                                        strSubstring.getClass();
                                        z4 = z6;
                                        str = strSubstring;
                                    } else {
                                        str = "/";
                                        z4 = z6;
                                    }
                                } else {
                                    str = str8;
                                    z4 = z6;
                                    z2 = false;
                                }
                                fexxVar = new fexx(strM2, strM3, j3, str4, str, z4, z7, z8, z9);
                            }
                        }
                    }
                }
            }
            if (fexxVar == null) {
                arrayList4 = arrayList;
            } else {
                arrayList4 = arrayList == null ? new ArrayList() : arrayList;
                arrayList4.add(fexxVar);
            }
            i12 = i3 + 1;
            z5 = z2;
            z = z3;
            size2 = i2;
            i = i4;
            list3 = list;
        }
        ArrayList arrayList5 = arrayList4;
        if (arrayList5 != null) {
            listUnmodifiableList2 = DesugarCollections.unmodifiableList(arrayList5);
            listUnmodifiableList2.getClass();
        } else {
            listUnmodifiableList2 = fcvo.a;
        }
        if (listUnmodifiableList2.isEmpty()) {
            return;
        }
        listUnmodifiableList2.getClass();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean b(fezh fezhVar) {
        if (fdbq.f(fezhVar.a.b, "HEAD")) {
            return false;
        }
        int i = fezhVar.d;
        return (((i >= 100 && i < 200) || i == 204 || i == 304) && fezr.i(fezhVar) == -1 && !fdgn.j("chunked", fezh.b(fezhVar, "Transfer-Encoding"), true)) ? false : true;
    }
}
