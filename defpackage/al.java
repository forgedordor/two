package defpackage;

import j$.util.DesugarCollections;
import java.io.Serializable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class al implements Serializable {
    public static final al a;
    static final Pattern b;
    static final Pattern c;
    static final Pattern d;
    static final Pattern e;
    static final Pattern f;
    static final Pattern g;
    private static final ac i;
    private static final aj j;
    private static final long serialVersionUID = 1;
    public final ak h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        z zVar = new z();
        i = zVar;
        aj ajVar = new aj("other", zVar, null, null);
        j = ajVar;
        ak akVar = new ak();
        akVar.a(ajVar);
        a = new al(akVar);
        b = Pattern.compile("\\s*\\Q\\E@\\s*");
        c = Pattern.compile("\\s*or\\s*");
        d = Pattern.compile("\\s*and\\s*");
        e = Pattern.compile("\\s*,\\s*");
        Pattern.compile("\\s*\\Q..\\E\\s*");
        f = Pattern.compile("\\s*~\\s*");
        g = Pattern.compile("\\s*;\\s*");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public al(ak akVar) {
        this.h = akVar;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = akVar.b.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((aj) it.next()).a);
        }
        DesugarCollections.unmodifiableSet(linkedHashSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r24v0, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r24v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r24v2, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r26v1, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r26v2, resolved type: boolean */
    /* JADX DEBUG: Multi-variable search result rejected for r26v3, resolved type: boolean */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0359  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x041c  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0432  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x0499  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0403 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static aj a(String str) throws NumberFormatException, ParseException {
        ag agVarA;
        ag agVarA2;
        boolean zEquals;
        ac acVar;
        int i2;
        int i3;
        ac acVar2;
        String str2;
        ag agVar;
        ag agVar2;
        int i4;
        String[] strArr;
        int i5;
        ac acVar3;
        int i6;
        int i7;
        int i8;
        int i9;
        boolean zEquals2;
        int i10;
        int i11;
        String strD;
        boolean z;
        boolean z2;
        double d2;
        String strD2;
        long j2;
        int length;
        String[] strArr2;
        long j3;
        double dMax;
        long[] jArr;
        if (str.length() == 0) {
            return j;
        }
        String lowerCase = str.toLowerCase(Locale.ENGLISH);
        int iIndexOf = lowerCase.indexOf(58);
        int i12 = 0;
        if (iIndexOf == -1) {
            throw new ParseException(a.a(lowerCase, "missing ':' in rule description '", "'"), 0);
        }
        String strTrim = lowerCase.substring(0, iIndexOf).trim();
        for (int i13 = 0; i13 < strTrim.length(); i13++) {
            char cCharAt = strTrim.charAt(i13);
            if (cCharAt < 'a' || cCharAt > 'z') {
                throw new ParseException(a.a(strTrim, "keyword '", " is not valid"), 0);
            }
        }
        String strTrim2 = lowerCase.substring(iIndexOf + 1).trim();
        String[] strArrSplit = b.split(strTrim2);
        int length2 = strArrSplit.length;
        int i14 = 2;
        if (length2 != 1) {
            if (length2 == 2) {
                agVarA = ag.a(strArrSplit[1]);
                if (agVarA.c == 2) {
                    agVarA2 = agVarA;
                    agVarA = null;
                }
            } else {
                if (length2 != 3) {
                    throw new IllegalArgumentException("Too many samples in ".concat(String.valueOf(strTrim2)));
                }
                agVarA = ag.a(strArrSplit[1]);
                agVarA2 = ag.a(strArrSplit[2]);
                if (agVarA.c != 1 || agVarA2.c != 2) {
                    throw new IllegalArgumentException("Must have @integer then @decimal in ".concat(String.valueOf(strTrim2)));
                }
            }
            zEquals = strTrim.equals("other");
            if (zEquals == (strArrSplit[0].length() != 0)) {
                throw new IllegalArgumentException("The keyword 'other' must have no constraints, just samples.");
            }
            if (zEquals) {
                acVar = i;
            } else {
                String[] strArrSplit2 = c.split(strArrSplit[0]);
                int i15 = 0;
                ac ahVar = null;
                while (i15 < strArrSplit2.length) {
                    String[] strArrSplit3 = d.split(strArrSplit2[i15]);
                    int i16 = i12;
                    ac aaVar = null;
                    while (i16 < strArrSplit3.length) {
                        ac aiVar = i;
                        String strTrim3 = strArrSplit3[i16].trim();
                        ArrayList arrayList = new ArrayList();
                        int i17 = i12;
                        int i18 = i14;
                        int i19 = -1;
                        while (i12 < strTrim3.length()) {
                            int i20 = i12 + 1;
                            char cCharAt2 = strTrim3.charAt(i12);
                            String[] strArr3 = strArrSplit2;
                            if (cCharAt2 > ' ' || !(cCharAt2 == ' ' || cCharAt2 == '\t' || cCharAt2 == '\n' || cCharAt2 == '\f' || cCharAt2 == '\r')) {
                                if (cCharAt2 <= '=' && cCharAt2 >= '!' && (cCharAt2 == '!' || cCharAt2 == '%' || cCharAt2 == ',' || cCharAt2 == '.' || cCharAt2 == '=')) {
                                    if (i19 >= 0) {
                                        arrayList.add(strTrim3.substring(i19, i12));
                                    }
                                    arrayList.add(strTrim3.substring(i12, i20));
                                    i19 = -1;
                                } else if (i19 < 0) {
                                    i19 = i12;
                                }
                            } else if (i19 >= 0) {
                                arrayList.add(strTrim3.substring(i19, i12));
                                i19 = -1;
                            }
                            i12 = i20;
                            strArrSplit2 = strArr3;
                        }
                        String[] strArr4 = strArrSplit2;
                        if (i19 >= 0) {
                            arrayList.add(strTrim3.substring(i19));
                        }
                        String[] strArr5 = (String[]) arrayList.toArray(new String[arrayList.size()]);
                        String str3 = strArr5[i17];
                        try {
                            int iHashCode = str3.hashCode();
                            int i21 = 5;
                            if (iHashCode != 102) {
                                if (iHashCode != 110) {
                                    if (iHashCode != 116) {
                                        if (iHashCode != 105) {
                                            if (iHashCode != 106) {
                                                if (iHashCode != 118) {
                                                    i2 = (iHashCode == 119 && str3.equals("w")) ? 5 : -1;
                                                } else if (str3.equals("v")) {
                                                    i2 = 4;
                                                }
                                            } else if (str3.equals("j")) {
                                                i2 = 6;
                                            }
                                        } else if (str3.equals("i")) {
                                            i2 = 1;
                                        }
                                    } else if (str3.equals("t")) {
                                        i2 = 3;
                                    }
                                } else if (str3.equals("n")) {
                                    i2 = i17;
                                }
                            } else if (str3.equals("f")) {
                                i2 = i18;
                            }
                            switch (i2) {
                                case 0:
                                    i3 = 1;
                                    if (strArr5.length > 1) {
                                        String strD3 = strArr5[1];
                                        if ("mod".equals(strD3) || "%".equals(strD3)) {
                                            i7 = Integer.parseInt(strArr5[i18]);
                                            strD3 = d(strArr5, 3, strTrim3);
                                            i8 = 4;
                                        } else {
                                            i7 = i17;
                                            i8 = i18;
                                        }
                                        if ("not".equals(strD3)) {
                                            int i22 = i8 + 1;
                                            String strD4 = d(strArr5, i8, strTrim3);
                                            if ("=".equals(strD4)) {
                                                throw e(strD4, strTrim3);
                                            }
                                            i8 = i22;
                                            strD3 = strD4;
                                        } else if ("!".equals(strD3)) {
                                            int i23 = i8 + 1;
                                            String strD5 = d(strArr5, i8, strTrim3);
                                            if (!"=".equals(strD5)) {
                                                throw e(strD5, strTrim3);
                                            }
                                            i8 = i23;
                                            strD3 = strD5;
                                        } else {
                                            i9 = 1;
                                            i4 = i15;
                                            if (!"is".equals(strD3) || "in".equals(strD3) || "=".equals(strD3)) {
                                                zEquals2 = "is".equals(strD3);
                                                if (!zEquals2 && i9 == 0) {
                                                    throw e(strD3, strTrim3);
                                                }
                                                i10 = i8 + 1;
                                                String strD6 = d(strArr5, i8, strTrim3);
                                                i11 = zEquals2 ? 1 : 0;
                                                strD = strD6;
                                                z = 1;
                                            } else {
                                                if (!"within".equals(strD3)) {
                                                    throw e(strD3, strTrim3);
                                                }
                                                i10 = i8 + 1;
                                                strD = d(strArr5, i8, strTrim3);
                                                i11 = i17;
                                                z = i11;
                                            }
                                            if ("not".equals(strD)) {
                                                z2 = i9;
                                            } else {
                                                if (i11 == 0 && i9 == 0) {
                                                    throw e(strD, strTrim3);
                                                }
                                                z2 = i9 ^ 1;
                                                strD = d(strArr5, i10, strTrim3);
                                                i10++;
                                            }
                                            ArrayList arrayList2 = new ArrayList();
                                            strArr = strArrSplit3;
                                            d2 = -9.223372036854776E18d;
                                            str2 = strTrim;
                                            strD2 = strD;
                                            agVar = agVarA;
                                            int i24 = i11;
                                            double dMin = 9.223372036854776E18d;
                                            while (true) {
                                                j2 = Long.parseLong(strD2);
                                                i5 = i16;
                                                length = strArr5.length;
                                                String str4 = strD2;
                                                if (i10 >= length) {
                                                    agVar2 = agVarA2;
                                                    int i25 = i10 + 1;
                                                    acVar2 = ahVar;
                                                    String strD7 = d(strArr5, i10, strTrim3);
                                                    int i26 = i10;
                                                    if (strD7.equals(".")) {
                                                        int i27 = i26 + 2;
                                                        String strD8 = d(strArr5, i25, strTrim3);
                                                        if (!strD8.equals(".")) {
                                                            throw e(strD8, strTrim3);
                                                        }
                                                        i10 = i26 + 3;
                                                        String strD9 = d(strArr5, i27, strTrim3);
                                                        long j4 = Long.parseLong(strD9);
                                                        if (i10 < length) {
                                                            int i28 = i26 + 4;
                                                            String strD10 = d(strArr5, i10, strTrim3);
                                                            if (!strD10.equals(",")) {
                                                                throw e(strD10, strTrim3);
                                                            }
                                                            strArr2 = strArr5;
                                                            str4 = strD10;
                                                            i10 = i28;
                                                        } else {
                                                            strArr2 = strArr5;
                                                            str4 = strD9;
                                                        }
                                                        j3 = j4;
                                                        if (j2 > j3) {
                                                            throw e(j2 + "~" + j3, strTrim3);
                                                        }
                                                        acVar3 = aaVar;
                                                        if (i7 != 0 && j3 >= i7) {
                                                            throw e(j3 + ">mod=" + i7, strTrim3);
                                                        }
                                                        arrayList2.add(Long.valueOf(j2));
                                                        arrayList2.add(Long.valueOf(j3));
                                                        dMin = Math.min(dMin, j2);
                                                        dMax = Math.max(d2, j3);
                                                        if (i10 >= length) {
                                                            String str5 = str4;
                                                            if (str5.equals(",")) {
                                                                throw e(str5, strTrim3);
                                                            }
                                                            i6 = i18;
                                                            if (arrayList2.size() == i6) {
                                                                jArr = null;
                                                            } else {
                                                                int size = arrayList2.size();
                                                                long[] jArr2 = new long[size];
                                                                for (int i29 = i17; i29 < size; i29++) {
                                                                    jArr2[i29] = ((Long) arrayList2.get(i29)).longValue();
                                                                }
                                                                jArr = jArr2;
                                                            }
                                                            if (dMin != dMax && i24 != 0 && z2 == 0) {
                                                                throw e("is not <range>", strTrim3);
                                                            }
                                                            aiVar = new ai(i7, z2, i3, z, dMin, dMax, jArr);
                                                        } else {
                                                            strD2 = d(strArr2, i10, strTrim3);
                                                            i10++;
                                                            strArr5 = strArr2;
                                                            d2 = dMax;
                                                            i16 = i5;
                                                            agVarA2 = agVar2;
                                                            ahVar = acVar2;
                                                            aaVar = acVar3;
                                                        }
                                                    } else {
                                                        if (!strD7.equals(",")) {
                                                            throw e(strD7, strTrim3);
                                                        }
                                                        str4 = strD7;
                                                        i10 = i25;
                                                    }
                                                } else {
                                                    acVar2 = ahVar;
                                                    agVar2 = agVarA2;
                                                }
                                                strArr2 = strArr5;
                                                j3 = j2;
                                                if (j2 > j3) {
                                                }
                                            }
                                        }
                                        i9 = i17;
                                        i4 = i15;
                                        if ("is".equals(strD3)) {
                                            zEquals2 = "is".equals(strD3);
                                            if (!zEquals2) {
                                            }
                                            i10 = i8 + 1;
                                            String strD62 = d(strArr5, i8, strTrim3);
                                            i11 = zEquals2 ? 1 : 0;
                                            strD = strD62;
                                            z = 1;
                                            if ("not".equals(strD)) {
                                            }
                                            ArrayList arrayList22 = new ArrayList();
                                            strArr = strArrSplit3;
                                            d2 = -9.223372036854776E18d;
                                            str2 = strTrim;
                                            strD2 = strD;
                                            agVar = agVarA;
                                            int i242 = i11;
                                            double dMin2 = 9.223372036854776E18d;
                                            while (true) {
                                                j2 = Long.parseLong(strD2);
                                                i5 = i16;
                                                length = strArr5.length;
                                                String str42 = strD2;
                                                if (i10 >= length) {
                                                }
                                                strArr2 = strArr5;
                                                j3 = j2;
                                                if (j2 > j3) {
                                                }
                                                strD2 = d(strArr2, i10, strTrim3);
                                                i10++;
                                                strArr5 = strArr2;
                                                d2 = dMax;
                                                i16 = i5;
                                                agVarA2 = agVar2;
                                                ahVar = acVar2;
                                                aaVar = acVar3;
                                            }
                                        }
                                    } else {
                                        acVar2 = ahVar;
                                        str2 = strTrim;
                                        agVar = agVarA;
                                        agVar2 = agVarA2;
                                        i4 = i15;
                                        strArr = strArrSplit3;
                                        i5 = i16;
                                        acVar3 = aaVar;
                                        i6 = i18;
                                    }
                                    aaVar = acVar3 == null ? aiVar : new aa(acVar3, aiVar);
                                    i16 = i5 + 1;
                                    i14 = i6;
                                    i12 = i17;
                                    strArrSplit2 = strArr4;
                                    strArrSplit3 = strArr;
                                    i15 = i4;
                                    strTrim = str2;
                                    agVarA = agVar;
                                    agVarA2 = agVar2;
                                    ahVar = acVar2;
                                    break;
                                case 1:
                                    i3 = i18;
                                    if (strArr5.length > 1) {
                                    }
                                    if (acVar3 == null) {
                                    }
                                    i16 = i5 + 1;
                                    i14 = i6;
                                    i12 = i17;
                                    strArrSplit2 = strArr4;
                                    strArrSplit3 = strArr;
                                    i15 = i4;
                                    strTrim = str2;
                                    agVarA = agVar;
                                    agVarA2 = agVar2;
                                    ahVar = acVar2;
                                    break;
                                case 2:
                                    i3 = 3;
                                    if (strArr5.length > 1) {
                                    }
                                    if (acVar3 == null) {
                                    }
                                    i16 = i5 + 1;
                                    i14 = i6;
                                    i12 = i17;
                                    strArrSplit2 = strArr4;
                                    strArrSplit3 = strArr;
                                    i15 = i4;
                                    strTrim = str2;
                                    agVarA = agVar;
                                    agVarA2 = agVar2;
                                    ahVar = acVar2;
                                    break;
                                case 3:
                                    i3 = 4;
                                    if (strArr5.length > 1) {
                                    }
                                    if (acVar3 == null) {
                                    }
                                    i16 = i5 + 1;
                                    i14 = i6;
                                    i12 = i17;
                                    strArrSplit2 = strArr4;
                                    strArrSplit3 = strArr;
                                    i15 = i4;
                                    strTrim = str2;
                                    agVarA = agVar;
                                    agVarA2 = agVar2;
                                    ahVar = acVar2;
                                    break;
                                case 4:
                                    i3 = i21;
                                    if (strArr5.length > 1) {
                                    }
                                    if (acVar3 == null) {
                                    }
                                    i16 = i5 + 1;
                                    i14 = i6;
                                    i12 = i17;
                                    strArrSplit2 = strArr4;
                                    strArrSplit3 = strArr;
                                    i15 = i4;
                                    strTrim = str2;
                                    agVarA = agVar;
                                    agVarA2 = agVar2;
                                    ahVar = acVar2;
                                    break;
                                case 5:
                                    i3 = 6;
                                    if (strArr5.length > 1) {
                                    }
                                    if (acVar3 == null) {
                                    }
                                    i16 = i5 + 1;
                                    i14 = i6;
                                    i12 = i17;
                                    strArrSplit2 = strArr4;
                                    strArrSplit3 = strArr;
                                    i15 = i4;
                                    strTrim = str2;
                                    agVarA = agVar;
                                    agVarA2 = agVar2;
                                    ahVar = acVar2;
                                    break;
                                case 6:
                                    i21 = 7;
                                    i3 = i21;
                                    if (strArr5.length > 1) {
                                    }
                                    if (acVar3 == null) {
                                    }
                                    i16 = i5 + 1;
                                    i14 = i6;
                                    i12 = i17;
                                    strArrSplit2 = strArr4;
                                    strArrSplit3 = strArr;
                                    i15 = i4;
                                    strTrim = str2;
                                    agVarA = agVar;
                                    agVarA2 = agVar2;
                                    ahVar = acVar2;
                                    break;
                                default:
                                    throw new IllegalArgumentException();
                            }
                        } catch (Exception unused) {
                            throw e(str3, strTrim3);
                        }
                    }
                    String[] strArr6 = strArrSplit2;
                    ac acVar4 = ahVar;
                    int i30 = i12;
                    String str6 = strTrim;
                    ag agVar3 = agVarA;
                    ag agVar4 = agVarA2;
                    int i31 = i15;
                    ac acVar5 = aaVar;
                    int i32 = i14;
                    ahVar = acVar4 == null ? acVar5 : new ah(acVar4, acVar5);
                    i14 = i32;
                    i12 = i30;
                    strTrim = str6;
                    agVarA = agVar3;
                    agVarA2 = agVar4;
                    i15 = i31 + 1;
                    strArrSplit2 = strArr6;
                }
                acVar = ahVar;
            }
            return new aj(strTrim, acVar, agVarA, agVarA2);
        }
        agVarA = null;
        agVarA2 = null;
        zEquals = strTrim.equals("other");
        if (zEquals == (strArrSplit[0].length() != 0)) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(StringBuilder sb, double d2, double d3, boolean z) {
        if (z) {
            sb.append(",");
        }
        if (d2 == d3) {
            sb.append(c(d2));
            return;
        }
        sb.append(c(d2) + ".." + c(d3));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String c(double d2) {
        long j2 = (long) d2;
        return d2 == ((double) j2) ? String.valueOf(j2) : String.valueOf(d2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String d(String[] strArr, int i2, String str) throws ParseException {
        if (i2 < strArr.length) {
            return strArr[i2];
        }
        throw new ParseException(a.a(str, "missing token at end of '", "'"), -1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ParseException e(String str, String str2) {
        return new ParseException(a.d(str2, str, "unexpected token '", "' in '", "'"), -1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        al alVar;
        return (obj instanceof al) && (alVar = (al) obj) != null && toString().equals(alVar.toString());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final int hashCode() {
        return this.h.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return this.h.toString();
    }
}
