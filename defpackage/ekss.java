package defpackage;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Formattable;
import java.util.Formatter;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ekss extends ekwm implements ekwi {
    public final Object[] a;
    public final StringBuilder b;
    public int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected ekss(ekub ekubVar, Object[] objArr, StringBuilder sb) {
        super(ekubVar);
        this.c = 0;
        this.a = objArr;
        this.b = sb;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(StringBuilder sb, Object obj, String str) {
        sb.append("[INVALID: format=");
        sb.append(str);
        sb.append(", type=");
        sb.append(obj.getClass().getCanonicalName());
        sb.append(", value=");
        sb.append(ektc.b(obj));
        sb.append("]");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:106:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x015b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c(eksx eksxVar, StringBuilder sb) {
        int i;
        int i2;
        eksu eksuVar;
        int i3;
        ekst ekstVar;
        ekwh ekwgVar;
        ekwh ekwkVar;
        int i4;
        Object[] objArr;
        if (eksxVar.j() == null) {
            sb.append(ektc.b(eksxVar.k()));
            return;
        }
        ekss ekssVar = new ekss(eksxVar.j(), eksxVar.S(), sb);
        String strE = ekssVar.e();
        int i5 = 0;
        int iB = ekwp.b(strE, 0);
        int i6 = -1;
        int i7 = 0;
        int i8 = -1;
        while (true) {
            int i9 = 1;
            if (iB < 0) {
                int i10 = ekssVar.d;
                if (((i10 + 1) & i10) != 0 || (ekssVar.e > 31 && i10 != -1)) {
                    throw new ekwo(String.format("unreferenced arguments [first missing index=%d]", Integer.valueOf(Integer.numberOfTrailingZeros(~i10))));
                }
                ekwn ekwnVarD = ekssVar.d();
                String strE2 = ekssVar.e();
                int i11 = ekssVar.c;
                int length = ekssVar.e().length();
                StringBuilder sb2 = ekssVar.b;
                ekwnVarD.a(sb2, strE2, i11, length);
                if (eksxVar.S().length > ekssVar.e + 1) {
                    sb2.append(" [ERROR: UNUSED LOG ARGUMENTS]");
                    return;
                }
                return;
            }
            int i12 = iB + 1;
            int i13 = i5;
            int i14 = i12;
            while (i14 < strE.length()) {
                int i15 = i14 + 1;
                char cCharAt = strE.charAt(i14);
                char c = (char) (cCharAt - '0');
                if (c >= '\n') {
                    if (cCharAt == '$') {
                        if (i14 - i12 == 0) {
                            throw ekwo.b("missing index", strE, iB, i15);
                        }
                        if (strE.charAt(i12) == '0') {
                            throw ekwo.b("index has leading zero", strE, iB, i15);
                        }
                        int i16 = i13 - 1;
                        if (i15 == strE.length()) {
                            throw ekwo.c("unterminated parameter", strE, iB);
                        }
                        i = i14 + 2;
                        strE.charAt(i15);
                        i8 = i16;
                    } else {
                        if (cCharAt != '<') {
                            i8 = i7;
                            i7++;
                            i2 = i15 + i6;
                            while (i2 < strE.length()) {
                                if (((char) ((strE.charAt(i2) & 65503) - 65)) < 26) {
                                    char cCharAt2 = strE.charAt(i2);
                                    int i17 = cCharAt2 & ' ';
                                    boolean z = i17 == 0;
                                    eksu eksuVar2 = eksu.a;
                                    if (i12 != i2 || z) {
                                        int i18 = true != z ? 0 : 128;
                                        while (i12 != i2) {
                                            i3 = i9;
                                            int i19 = i12 + 1;
                                            char cCharAt3 = strE.charAt(i12);
                                            char c2 = '.';
                                            if (cCharAt3 >= ' ' && cCharAt3 <= '0') {
                                                int iA = eksu.a(cCharAt3);
                                                if (iA >= 0) {
                                                    int i20 = i3 << iA;
                                                    if ((i18 & i20) != 0) {
                                                        throw ekwo.a("repeated flag", strE, i12);
                                                    }
                                                    i18 |= i20;
                                                    i12 = i19;
                                                    i9 = i3;
                                                    i6 = -1;
                                                } else {
                                                    if (cCharAt3 != '.') {
                                                        throw ekwo.a("invalid flag", strE, i12);
                                                    }
                                                    eksuVar = new eksu(i18, -1, eksu.b(strE, i19, i2));
                                                    ekstVar = ekst.k[ekst.a(cCharAt2)];
                                                    if (i17 == 0 && (ekstVar == null || (ekstVar.n & 128) == 0)) {
                                                        ekstVar = null;
                                                    }
                                                    int i21 = i2 + 1;
                                                    if (ekstVar == null) {
                                                        if (!eksuVar.e(ekstVar.n, ekstVar.m.f)) {
                                                            throw ekwo.b("invalid format specifier", strE, iB, i21);
                                                        }
                                                        Map map = ekwj.c;
                                                        if (i8 >= 10 || !eksuVar.c()) {
                                                            ekwkVar = new ekwj(i8, ekstVar, eksuVar);
                                                            ekwgVar = ekwkVar;
                                                        } else {
                                                            ekwh[] ekwhVarArr = (ekwj[]) ekwj.c.get(ekstVar);
                                                            ekwhVarArr.getClass();
                                                            ekwgVar = ekwhVarArr[i8];
                                                        }
                                                    } else if (cCharAt2 == 't' || cCharAt2 == 'T') {
                                                        if (!eksuVar.e(160, false)) {
                                                            throw ekwo.b("invalid format specification", strE, iB, i21);
                                                        }
                                                        int i22 = i2 + 2;
                                                        if (i22 > strE.length()) {
                                                            throw ekwo.a("truncated format specifier", strE, iB);
                                                        }
                                                        ekwf ekwfVar = (ekwf) ekwf.F.get(Character.valueOf(strE.charAt(i21)));
                                                        if (ekwfVar == null) {
                                                            throw ekwo.a("illegal date/time conversion", strE, i21);
                                                        }
                                                        ekwgVar = new ekwg(eksuVar, i8, ekwfVar);
                                                        i21 = i22;
                                                    } else {
                                                        if (cCharAt2 != 'h' && cCharAt2 != 'H') {
                                                            throw ekwo.b("invalid format specification", strE, iB, i21);
                                                        }
                                                        if (!eksuVar.e(160, false)) {
                                                            throw ekwo.b("invalid format specification", strE, iB, i21);
                                                        }
                                                        ekwkVar = new ekwk(eksuVar, i8);
                                                        ekwgVar = ekwkVar;
                                                    }
                                                    i4 = ekwgVar.a;
                                                    if (i4 < 32) {
                                                        ekssVar.d |= i3 << i4;
                                                    }
                                                    ekssVar.e = Math.max(ekssVar.e, i4);
                                                    ekwn ekwnVarD2 = ekssVar.d();
                                                    String strE3 = ekssVar.e();
                                                    int i23 = ekssVar.c;
                                                    StringBuilder sb3 = ekssVar.b;
                                                    ekwnVarD2.a(sb3, strE3, i23, iB);
                                                    objArr = ekssVar.a;
                                                    if (i4 >= objArr.length) {
                                                        Object obj = objArr[i4];
                                                        if (obj != null) {
                                                            ekwgVar.a(ekssVar, obj);
                                                        } else {
                                                            sb3.append("null");
                                                        }
                                                    } else {
                                                        sb3.append("[ERROR: MISSING LOG ARGUMENT]");
                                                    }
                                                    ekssVar.c = i21;
                                                    iB = ekwp.b(strE, i21);
                                                    i5 = 0;
                                                    i6 = -1;
                                                }
                                            } else {
                                                if (cCharAt3 > '9') {
                                                    throw ekwo.a("invalid flag", strE, i12);
                                                }
                                                int i24 = cCharAt3 - '0';
                                                while (true) {
                                                    if (i19 == i2) {
                                                        eksuVar = new eksu(i18, i24, -1);
                                                        break;
                                                    }
                                                    int i25 = i19 + 1;
                                                    char cCharAt4 = strE.charAt(i19);
                                                    if (cCharAt4 == c2) {
                                                        eksuVar = new eksu(i18, i24, eksu.b(strE, i25, i2));
                                                        break;
                                                    }
                                                    char c3 = (char) (cCharAt4 - '0');
                                                    if (c3 >= '\n') {
                                                        throw ekwo.a("invalid width character", strE, i19);
                                                    }
                                                    i24 = (i24 * 10) + c3;
                                                    if (i24 > 999999) {
                                                        throw ekwo.b("width too large", strE, i12, i2);
                                                    }
                                                    i19 = i25;
                                                    c2 = '.';
                                                }
                                            }
                                        }
                                        eksuVar = new eksu(i18, i6, i6);
                                    } else {
                                        eksuVar = eksu.a;
                                    }
                                    i3 = i9;
                                    ekstVar = ekst.k[ekst.a(cCharAt2)];
                                    if (i17 == 0) {
                                        ekstVar = null;
                                    }
                                    int i212 = i2 + 1;
                                    if (ekstVar == null) {
                                    }
                                    i4 = ekwgVar.a;
                                    if (i4 < 32) {
                                    }
                                    ekssVar.e = Math.max(ekssVar.e, i4);
                                    ekwn ekwnVarD22 = ekssVar.d();
                                    String strE32 = ekssVar.e();
                                    int i232 = ekssVar.c;
                                    StringBuilder sb32 = ekssVar.b;
                                    ekwnVarD22.a(sb32, strE32, i232, iB);
                                    objArr = ekssVar.a;
                                    if (i4 >= objArr.length) {
                                    }
                                    ekssVar.c = i212;
                                    iB = ekwp.b(strE, i212);
                                    i5 = 0;
                                    i6 = -1;
                                } else {
                                    i2++;
                                    i6 = -1;
                                }
                            }
                            throw ekwo.c("unterminated parameter", strE, iB);
                        }
                        if (i8 == i6) {
                            throw ekwo.b("invalid relative parameter", strE, iB, i15);
                        }
                        if (i15 == strE.length()) {
                            throw ekwo.c("unterminated parameter", strE, iB);
                        }
                        i = i14 + 2;
                        strE.charAt(i15);
                    }
                    i12 = i15;
                    i15 = i;
                    i2 = i15 + i6;
                    while (i2 < strE.length()) {
                    }
                    throw ekwo.c("unterminated parameter", strE, iB);
                }
                i13 = (i13 * 10) + c;
                if (i13 >= 1000000) {
                    throw ekwo.b("index too large", strE, iB, i15);
                }
                i14 = i15;
            }
            throw ekwo.c("unterminated parameter", strE, iB);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:105:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0094  */
    @Override // defpackage.ekwi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(Object obj, ekst ekstVar, eksu eksuVar) throws IOException {
        boolean zIsValidCodePoint;
        int iOrdinal = ekstVar.m.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                zIsValidCodePoint = obj instanceof Boolean;
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    if (iOrdinal != 4) {
                        throw null;
                    }
                    zIsValidCodePoint = (obj instanceof Double) || (obj instanceof Float) || (obj instanceof BigDecimal);
                } else if ((obj instanceof Integer) || (obj instanceof Long) || (obj instanceof Byte) || (obj instanceof Short) || (obj instanceof BigInteger)) {
                }
            } else if (!(obj instanceof Character)) {
                if ((obj instanceof Integer) || (obj instanceof Byte) || (obj instanceof Short)) {
                    zIsValidCodePoint = Character.isValidCodePoint(((Number) obj).intValue());
                }
            }
            if (!zIsValidCodePoint) {
                a(this.b, obj, ekstVar.o);
                return;
            }
        }
        StringBuilder sb = this.b;
        int iOrdinal2 = ekstVar.ordinal();
        if (iOrdinal2 != 0) {
            if (iOrdinal2 == 1) {
                if (eksuVar.c()) {
                    sb.append(obj);
                    return;
                }
            } else if (iOrdinal2 != 2) {
                if (iOrdinal2 != 3) {
                    if (iOrdinal2 == 5) {
                        if (!eksuVar.c()) {
                            int i = eksuVar.b;
                            int i2 = i & 128;
                            eksu eksuVar2 = i2 == 0 ? eksu.a : (i2 == i && eksuVar.c == -1 && eksuVar.d == -1) ? eksuVar : new eksu(i2, -1, -1);
                            if (eksuVar2.equals(eksuVar)) {
                                Number number = (Number) obj;
                                boolean zD = eksuVar.d();
                                long jLongValue = number.longValue();
                                if (number instanceof Long) {
                                    ektc.c(sb, jLongValue, zD);
                                    return;
                                }
                                if (number instanceof Integer) {
                                    ektc.c(sb, jLongValue & 4294967295L, zD);
                                    return;
                                }
                                if (number instanceof Byte) {
                                    ektc.c(sb, jLongValue & 255, zD);
                                    return;
                                }
                                if (number instanceof Short) {
                                    ektc.c(sb, jLongValue & 65535, zD);
                                    return;
                                } else {
                                    if (!(number instanceof BigInteger)) {
                                        throw new IllegalStateException("unsupported number type: ".concat(String.valueOf(String.valueOf(number.getClass()))));
                                    }
                                    String string = ((BigInteger) number).toString(16);
                                    if (zD) {
                                        string = string.toUpperCase(ektc.a);
                                    }
                                    sb.append(string);
                                    return;
                                }
                            }
                        }
                    }
                }
            } else if (eksuVar.c()) {
                if (obj instanceof Character) {
                    sb.append(obj);
                    return;
                }
                int iIntValue = ((Number) obj).intValue();
                if ((iIntValue >>> 16) == 0) {
                    sb.append((char) iIntValue);
                    return;
                } else {
                    sb.append(Character.toChars(iIntValue));
                    return;
                }
            }
        } else {
            if (obj instanceof Formattable) {
                Formattable formattable = (Formattable) obj;
                int i3 = eksuVar.b;
                int i4 = i3 & 162;
                if (i4 != 0) {
                    i4 = ((i3 & 32) == 0 ? 0 : 1) | ((i3 & 128) != 0 ? 2 : 0) | ((i3 & 2) == 0 ? 0 : 4);
                }
                int length = sb.length();
                Formatter formatter = new Formatter(sb, ektc.a);
                try {
                    formattable.formatTo(formatter, i4, eksuVar.c, eksuVar.d);
                    return;
                } catch (RuntimeException e) {
                    sb.setLength(length);
                    try {
                        formatter.out().append(ektc.a(formattable, e));
                        return;
                    } catch (IOException unused) {
                        return;
                    }
                }
            }
            if (eksuVar.c()) {
                sb.append(ektc.b(obj));
                return;
            }
        }
        String string2 = ekstVar.o;
        if (!eksuVar.c()) {
            int i5 = ekstVar.l;
            if (eksuVar.d()) {
                i5 &= 65503;
            }
            StringBuilder sb2 = new StringBuilder("%");
            eksuVar.f(sb2);
            sb2.append((char) i5);
            string2 = sb2.toString();
        }
        sb.append(String.format(ektc.a, string2, obj));
    }
}
