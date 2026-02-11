package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import java.io.IOException;
import java.text.AttributedCharacterIterator;
import java.text.AttributedString;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.FieldPosition;
import java.text.Format;
import java.text.NumberFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class y extends Format {
    public static final /* synthetic */ int d = 0;
    private static final String[] e = {"number", "date", "time", "spellout", "ordinal", "duration"};
    private static final String[] f = {"", "currency", "percent", "integer"};
    private static final String[] g = {"", "short", "medium", ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LONG, "full"};
    private static final Locale h = new Locale("");
    static final long serialVersionUID = 7136212545847378652L;
    public transient Locale a;
    public transient aq b;
    public transient Map c;
    private transient DateFormat i;
    private transient NumberFormat j;
    private transient x k;
    private transient x l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public y(String str, Locale locale) {
        Cloneable decimalFormat;
        this.a = locale;
        try {
            aq aqVar = this.b;
            if (aqVar == null) {
                this.b = new aq(str);
            } else {
                aqVar.i(str);
            }
            Map map = this.c;
            if (map != null) {
                map.clear();
            }
            int iB = this.b.b() - 2;
            int i = 1;
            while (i < iB) {
                ap apVarD = this.b.d(i);
                if (apVarD.e == 6 && apVarD.b() == 2) {
                    aq aqVar2 = this.b;
                    int i2 = i + 3;
                    String strF = aqVar2.f(aqVar2.d(i + 2));
                    String strF2 = "";
                    ap apVarD2 = this.b.d(i2);
                    if (apVarD2.e == 11) {
                        strF2 = this.b.f(apVarD2);
                        i2 = i + 4;
                    }
                    int iC = c(strF, e);
                    if (iC == 0) {
                        int iC2 = c(strF2, f);
                        decimalFormat = iC2 != 0 ? iC2 != 1 ? iC2 != 2 ? iC2 != 3 ? new DecimalFormat(strF2, new DecimalFormatSymbols(this.a)) : NumberFormat.getIntegerInstance(this.a) : NumberFormat.getPercentInstance(this.a) : NumberFormat.getCurrencyInstance(this.a) : NumberFormat.getInstance(this.a);
                    } else if (iC == 1) {
                        int iC3 = c(strF2, g);
                        decimalFormat = iC3 != 0 ? iC3 != 1 ? iC3 != 2 ? iC3 != 3 ? iC3 != 4 ? new SimpleDateFormat(strF2, this.a) : DateFormat.getDateInstance(0, this.a) : DateFormat.getDateInstance(1, this.a) : DateFormat.getDateInstance(2, this.a) : DateFormat.getDateInstance(3, this.a) : DateFormat.getDateInstance(2, this.a);
                    } else {
                        if (iC != 2) {
                            throw new IllegalArgumentException(a.a(strF, "Unknown format type \"", "\""));
                        }
                        int iC4 = c(strF2, g);
                        decimalFormat = iC4 != 0 ? iC4 != 1 ? iC4 != 2 ? iC4 != 3 ? iC4 != 4 ? new SimpleDateFormat(strF2, this.a) : DateFormat.getTimeInstance(0, this.a) : DateFormat.getTimeInstance(1, this.a) : DateFormat.getTimeInstance(2, this.a) : DateFormat.getTimeInstance(3, this.a) : DateFormat.getTimeInstance(2, this.a);
                    }
                    if (this.c == null) {
                        this.c = new HashMap();
                    }
                    this.c.put(Integer.valueOf(i), decimalFormat);
                    i = i2;
                }
                i++;
            }
        } catch (RuntimeException e2) {
            aq aqVar3 = this.b;
            if (aqVar3 != null) {
                aqVar3.a = null;
                aqVar3.d = false;
                aqVar3.b.clear();
                ArrayList arrayList = aqVar3.c;
                if (arrayList != null) {
                    arrayList.clear();
                }
            }
            Map map2 = this.c;
            if (map2 != null) {
                map2.clear();
            }
            throw e2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final int c(String str, String[] strArr) {
        byte[] bArr = r.a;
        if (str.length() != 0 && (r.a(str.charAt(0)) || r.a(str.charAt(str.length() - 1)))) {
            int length = str.length();
            int i = 0;
            while (i < length && r.a(str.charAt(i))) {
                i++;
            }
            if (i < length) {
                while (true) {
                    int i2 = length - 1;
                    if (!r.a(str.charAt(i2))) {
                        break;
                    }
                    length = i2;
                }
            }
            str = str.substring(i, length);
        }
        String lowerCase = str.toLowerCase(h);
        for (int i3 = 0; i3 < strArr.length; i3++) {
            if (lowerCase.equals(strArr[i3])) {
                return i3;
            }
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void d(Object obj, t tVar, FieldPosition fieldPosition) throws IOException {
        if (obj == null || (obj instanceof Map)) {
            e(null, (Map) obj, tVar, fieldPosition);
        } else {
            e((Object[]) obj, null, tVar, fieldPosition);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e(Object[] objArr, Map map, t tVar, FieldPosition fieldPosition) throws IOException {
        if (objArr != null && this.b.d) {
            throw new IllegalArgumentException("This method is not available in MessageFormat objects that use alphanumeric argument names.");
        }
        b(0, null, objArr, map, null, tVar, fieldPosition);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f(int i, w wVar, Object[] objArr, Map map, Object[] objArr2, t tVar) throws IOException {
        if (this.b.f == 2) {
            throw new UnsupportedOperationException("JDK apostrophe mode not supported");
        }
        b(i, wVar, objArr, map, objArr2, tVar, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g(String str, ParsePosition parsePosition, Object[] objArr, Map map) {
        String str2;
        String strF;
        Object objValueOf;
        short s;
        short s2;
        int iIndexOf;
        boolean z;
        Object objValueOf2;
        Map map2;
        boolean z2;
        aq aqVar;
        int i;
        int i2;
        Format format;
        if (str == null) {
            return;
        }
        aq aqVar2 = this.b;
        String str3 = aqVar2.a;
        int iA = aqVar2.d(0).a();
        int index = parsePosition.getIndex();
        ParsePosition parsePosition2 = new ParsePosition(0);
        boolean z3 = true;
        int i3 = 1;
        while (true) {
            ap apVarD = this.b.d(i3);
            int i4 = apVarD.e;
            int i5 = apVarD.a - iA;
            if (i5 != 0 && !str3.regionMatches(iA, str, index, i5)) {
                parsePosition.setErrorIndex(index);
                return;
            }
            index += i5;
            if (i4 == 2) {
                parsePosition.setIndex(index);
                return;
            }
            if (i4 == 3 || i4 == 4) {
                str2 = str3;
                iA = apVarD.a();
            } else {
                int iC = this.b.c(i3);
                int iB = apVarD.b();
                ap apVarD2 = this.b.d(i3 + 1);
                if (objArr != null) {
                    s = apVarD2.c;
                    objValueOf = Integer.valueOf(s);
                    strF = null;
                } else {
                    strF = apVarD2.e == 9 ? this.b.f(apVarD2) : Integer.toString(apVarD2.c);
                    objValueOf = strF;
                    s = 0;
                }
                int i6 = i3 + 2;
                Map map3 = this.c;
                if (map3 != null && (format = (Format) map3.get(Integer.valueOf(i3))) != null) {
                    parsePosition2.setIndex(index);
                    objValueOf2 = format.parseObject(str, parsePosition2);
                    if (parsePosition2.getIndex() == index) {
                        parsePosition.setErrorIndex(index);
                        return;
                    }
                    str2 = str3;
                    iIndexOf = parsePosition2.getIndex();
                    z = z3;
                    s2 = s;
                } else if (iB == z3 || ((map2 = this.c) != null && map2.containsKey(Integer.valueOf(i3)))) {
                    str2 = str3;
                    boolean z4 = z3;
                    s2 = s;
                    StringBuilder sb = new StringBuilder();
                    aq aqVar3 = this.b;
                    String str4 = aqVar3.a;
                    int iA2 = aqVar3.d(iC).a();
                    int i7 = iC + 1;
                    while (true) {
                        ap apVarD3 = this.b.d(i7);
                        int i8 = apVarD3.e;
                        sb.append((CharSequence) str4, iA2, apVarD3.a);
                        if (i8 == 6 || i8 == 2) {
                            break;
                        }
                        i7++;
                        iA2 = apVarD3.a();
                    }
                    String string = sb.toString();
                    iIndexOf = string.length() != 0 ? str.indexOf(string, index) : str.length();
                    if (iIndexOf < 0) {
                        parsePosition.setErrorIndex(index);
                        return;
                    }
                    String strSubstring = str.substring(index, iIndexOf);
                    boolean zEquals = strSubstring.equals(a.b(objValueOf, "{", "}"));
                    z = !zEquals;
                    objValueOf2 = z4 == zEquals ? null : strSubstring;
                } else {
                    if (iB != 3) {
                        if (!an.b(iB) && iB != 5) {
                            throw new IllegalStateException("unexpected argType ".concat(an.a(iB)));
                        }
                        throw new UnsupportedOperationException("Parsing of plural/select/selectordinal argument is not supported.");
                    }
                    parsePosition2.setIndex(index);
                    aq aqVar4 = this.b;
                    int index2 = parsePosition2.getIndex();
                    double d2 = Double.NaN;
                    int i9 = index2;
                    int i10 = i6;
                    while (true) {
                        z2 = z3;
                        if (aqVar4.h(i10) == 7) {
                            str2 = str3;
                            s2 = s;
                            break;
                        }
                        double dA = aqVar4.a(aqVar4.d(i10));
                        int i11 = i10 + 2;
                        int iC2 = aqVar4.c(i11);
                        String str5 = aqVar4.a;
                        str2 = str3;
                        int iA3 = aqVar4.d(i11).a();
                        int i12 = 0;
                        while (true) {
                            i11++;
                            s2 = s;
                            ap apVarD4 = aqVar4.d(i11);
                            aqVar = aqVar4;
                            if (i11 == iC2 || apVarD4.e == 3) {
                                int i13 = apVarD4.a - iA3;
                                if (i13 != 0 && !str.regionMatches(index2, str5, iA3, i13)) {
                                    i = -1;
                                    break;
                                }
                                i12 += i13;
                                if (i11 == iC2) {
                                    i = i12;
                                    break;
                                }
                                iA3 = apVarD4.a();
                            }
                            aqVar4 = aqVar;
                            s = s2;
                        }
                        if (i >= 0 && (i2 = i + index2) > i9) {
                            if (i2 == str.length()) {
                                i9 = i2;
                                d2 = dA;
                                break;
                            } else {
                                i9 = i2;
                                d2 = dA;
                            }
                        }
                        i10 = iC2 + 1;
                        z3 = z2;
                        aqVar4 = aqVar;
                        str3 = str2;
                        s = s2;
                    }
                    if (i9 == index2) {
                        parsePosition2.setErrorIndex(index2);
                    } else {
                        parsePosition2.setIndex(i9);
                    }
                    if (parsePosition2.getIndex() == index) {
                        parsePosition.setErrorIndex(index);
                        return;
                    } else {
                        objValueOf2 = Double.valueOf(d2);
                        iIndexOf = parsePosition2.getIndex();
                        z = z2;
                    }
                }
                if (z) {
                    if (objArr != null) {
                        objArr[s2] = objValueOf2;
                    } else {
                        if (map != null) {
                            map.put(strF, objValueOf2);
                        }
                        iA = this.b.d(iC).a();
                        index = iIndexOf;
                        i3 = iC;
                    }
                    iA = this.b.d(iC).a();
                    index = iIndexOf;
                    i3 = iC;
                } else {
                    iA = this.b.d(iC).a();
                    index = iIndexOf;
                    i3 = iC;
                }
            }
            i3++;
            z3 = true;
            str3 = str2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final NumberFormat a() {
        if (this.j == null) {
            this.j = NumberFormat.getInstance(this.a);
        }
        return this.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0473  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x04fa A[LOOP:2: B:114:0x021a->B:261:0x04fa, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x04eb A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(int i, w wVar, Object[] objArr, Map map, Object[] objArr2, t tVar, FieldPosition fieldPosition) throws IOException {
        boolean z;
        Object objValueOf;
        Object obj;
        String str;
        FieldPosition fieldPosition2;
        int i2;
        Map map2;
        int i3;
        x xVar;
        double dA;
        Object[] objArr3;
        Map map3;
        Object[] objArr4;
        t tVar2;
        int i4;
        x xVar2;
        w wVar2;
        int i5;
        int i6;
        boolean z2;
        double d2;
        int i7;
        int i8;
        double d3;
        String str2;
        aj ajVar;
        double d4;
        Map map4;
        x xVar3;
        w wVar3;
        int i9;
        al alVarA;
        int i10;
        Format format;
        List list;
        int i11;
        int i12;
        y yVar = this;
        w wVar4 = wVar;
        Object[] objArr5 = objArr;
        Map map5 = map;
        Object[] objArr6 = objArr2;
        t tVar3 = tVar;
        aq aqVar = yVar.b;
        String str3 = aqVar.a;
        boolean z3 = true;
        int iA = aqVar.d(i).a();
        int i13 = i + 1;
        FieldPosition fieldPosition3 = fieldPosition;
        while (true) {
            ap apVarD = yVar.b.d(i13);
            int i14 = apVarD.e;
            int i15 = apVarD.a;
            try {
                tVar3.a.append(str3, iA, i15);
                tVar3.b += i15 - iA;
                if (i14 == 2) {
                    return;
                }
                int iA2 = apVarD.a();
                if (i14 != 5) {
                    if (i14 == 6) {
                        int iC = yVar.b.c(i13);
                        int iB = apVarD.b();
                        ap apVarD2 = yVar.b.d(i13 + 1);
                        String strF = yVar.b.f(apVarD2);
                        if (objArr5 != null) {
                            short s = apVarD2.c;
                            objValueOf = tVar3.c != null ? Integer.valueOf(s) : null;
                            if (s < 0 || s >= objArr5.length) {
                                z = z3;
                                obj = null;
                            } else {
                                obj = objArr5[s];
                                z = false;
                            }
                        } else if (objArr6 != null) {
                            int i16 = 0;
                            while (true) {
                                if (i16 >= objArr6.length) {
                                    z = z3;
                                    obj = null;
                                    break;
                                } else {
                                    if (strF.equals(objArr6[i16].toString())) {
                                        obj = objArr6[i16 + 1];
                                        z = false;
                                        break;
                                    }
                                    i16 += 2;
                                }
                            }
                            objValueOf = strF;
                        } else if (map5 == null || !map5.containsKey(strF)) {
                            z = z3;
                            objValueOf = strF;
                            obj = null;
                        } else {
                            obj = map5.get(strF);
                            objValueOf = strF;
                            z = false;
                        }
                        int iC2 = i13 + 2;
                        str = str3;
                        int i17 = tVar3.b;
                        if (z) {
                            tVar3.a(a.a(strF, "{", "}"));
                        } else if (obj == null) {
                            tVar3.a("null");
                        } else if (wVar4 == null || wVar4.e != i13) {
                            Map map6 = yVar.c;
                            int i18 = i13;
                            if (map6 == null || (format = (Format) map6.get(Integer.valueOf(i18))) == null) {
                                if (iB == 1 || ((map2 = yVar.c) != null && map2.containsKey(Integer.valueOf(i18)))) {
                                    fieldPosition2 = fieldPosition3;
                                    i2 = iC;
                                    if (obj instanceof Number) {
                                        tVar3.b(yVar.a(), obj);
                                    } else if (obj instanceof Date) {
                                        if (yVar.i == null) {
                                            yVar.i = DateFormat.getDateTimeInstance(3, 3, yVar.a);
                                        }
                                        tVar3.b(yVar.i, obj);
                                    } else {
                                        tVar3.a(obj.toString());
                                    }
                                } else if (iB == 3) {
                                    if (!(obj instanceof Number)) {
                                        throw new IllegalArgumentException(a.b(obj, "'", "' is not a Number"));
                                    }
                                    double dDoubleValue = ((Number) obj).doubleValue();
                                    aq aqVar2 = yVar.b;
                                    int iB2 = aqVar2.b();
                                    int i19 = i18 + 4;
                                    while (true) {
                                        int iC3 = aqVar2.c(i19);
                                        int i20 = iC3 + 1;
                                        if (i20 < iB2) {
                                            int i21 = iC3 + 2;
                                            ap apVarD3 = aqVar2.d(i20);
                                            double d5 = dDoubleValue;
                                            if (apVarD3.e == 7) {
                                                break;
                                            }
                                            double dA2 = aqVar2.a(apVarD3);
                                            int i22 = iC3 + 3;
                                            if (aqVar2.a.charAt(((ap) aqVar2.b.get(i21)).a) != '<') {
                                                if (d5 < dA2) {
                                                    break;
                                                }
                                                i19 = i22;
                                                dDoubleValue = d5;
                                            } else {
                                                if (d5 <= dA2) {
                                                    break;
                                                }
                                                i19 = i22;
                                                dDoubleValue = d5;
                                            }
                                        } else {
                                            break;
                                        }
                                    }
                                    yVar = this;
                                    yVar.f(i19, null, objArr, map5, objArr6, tVar3);
                                    tVar3 = tVar;
                                } else if (!an.b(iB)) {
                                    fieldPosition2 = fieldPosition3;
                                    i2 = iC;
                                    if (iB != 5) {
                                        throw new IllegalStateException("unexpected argType ".concat(an.a(iB)));
                                    }
                                    aq aqVar3 = yVar.b;
                                    String string = obj.toString();
                                    int iB3 = aqVar3.b();
                                    int i23 = 0;
                                    while (true) {
                                        int i24 = iC2 + 1;
                                        ap apVarD4 = aqVar3.d(iC2);
                                        if (apVarD4.e == 7) {
                                            break;
                                        }
                                        if (aqVar3.g(apVarD4, string)) {
                                            i3 = i24;
                                            break;
                                        }
                                        if (i23 == 0) {
                                            i23 = aqVar3.g(apVarD4, "other") ? i24 : 0;
                                        }
                                        int iC4 = aqVar3.c(i24) + 1;
                                        if (iC4 >= iB3) {
                                            break;
                                        } else {
                                            iC2 = iC4;
                                        }
                                    }
                                    i3 = i23;
                                    tVar3 = tVar;
                                    yVar.f(i3, null, objArr, map, objArr2, tVar3);
                                } else {
                                    if (!(obj instanceof Number)) {
                                        throw new IllegalArgumentException(a.b(obj, "'", "' is not a Number"));
                                    }
                                    if (iB == 4) {
                                        if (yVar.k == null) {
                                            yVar.k = new x(yVar, 1);
                                        }
                                        xVar = yVar.k;
                                    } else {
                                        if (yVar.l == null) {
                                            yVar.l = new x(yVar, 2);
                                        }
                                        xVar = yVar.l;
                                    }
                                    Number number = (Number) obj;
                                    aq aqVar4 = yVar.b;
                                    ap apVar = (ap) aqVar4.b.get(iC2);
                                    w wVar5 = new w(iC2, strF, number, ao.a(apVar.e) ? aqVar4.a(apVar) : 0.0d);
                                    aq aqVar5 = yVar.b;
                                    double dDoubleValue2 = number.doubleValue();
                                    int iB4 = aqVar5.b();
                                    ap apVarD5 = aqVar5.d(iC2);
                                    if (ao.a(apVarD5.e)) {
                                        dA = aqVar5.a(apVarD5);
                                        iC2 = i18 + 3;
                                    } else {
                                        dA = 0.0d;
                                    }
                                    String str4 = null;
                                    boolean z4 = false;
                                    int i25 = 0;
                                    while (true) {
                                        double d6 = dDoubleValue2;
                                        int i26 = iC2 + 1;
                                        ap apVarD6 = aqVar5.d(iC2);
                                        int i27 = iC2;
                                        if (apVarD6.e == 7) {
                                            fieldPosition2 = fieldPosition3;
                                            i2 = iC;
                                            yVar = this;
                                            objArr3 = objArr;
                                            map3 = map;
                                            objArr4 = objArr2;
                                            tVar2 = tVar;
                                            i4 = i25;
                                            break;
                                        }
                                        if (ao.a(aqVar5.h(i26))) {
                                            int i28 = i27 + 2;
                                            if (d6 == aqVar5.a(aqVar5.d(i26))) {
                                                yVar = this;
                                                objArr3 = objArr;
                                                map3 = map;
                                                objArr4 = objArr2;
                                                tVar2 = tVar;
                                                fieldPosition2 = fieldPosition3;
                                                i4 = i28;
                                                i2 = iC;
                                                break;
                                            }
                                            fieldPosition2 = fieldPosition3;
                                            xVar2 = xVar;
                                            wVar2 = wVar5;
                                            i26 = i28;
                                        } else if (z4) {
                                            fieldPosition2 = fieldPosition3;
                                            xVar2 = xVar;
                                            wVar2 = wVar5;
                                            i5 = i26;
                                            i6 = iB4;
                                            i2 = iC;
                                            z2 = z4;
                                            d2 = dA;
                                            z4 = z2;
                                            i26 = i5;
                                            iC2 = aqVar5.c(i26) + 1;
                                            i10 = i6;
                                            if (iC2 >= i10) {
                                                yVar = this;
                                                objArr3 = objArr;
                                                map3 = map;
                                                objArr4 = objArr2;
                                                tVar2 = tVar;
                                                i4 = i25;
                                                wVar5 = wVar2;
                                                break;
                                            }
                                            iB4 = i10;
                                            dDoubleValue2 = d6;
                                            iC = i2;
                                            dA = d2;
                                            fieldPosition3 = fieldPosition2;
                                            xVar = xVar2;
                                            wVar5 = wVar2;
                                        } else if (aqVar5.g(apVarD6, "other")) {
                                            if (i25 == 0) {
                                                if (str4 == null || !str4.equals("other")) {
                                                    fieldPosition2 = fieldPosition3;
                                                    xVar2 = xVar;
                                                    wVar2 = wVar5;
                                                    i25 = i26;
                                                } else {
                                                    fieldPosition2 = fieldPosition3;
                                                    xVar2 = xVar;
                                                    wVar2 = wVar5;
                                                    i25 = i26;
                                                    i6 = iB4;
                                                    i2 = iC;
                                                    d2 = dA;
                                                    z4 = true;
                                                    iC2 = aqVar5.c(i26) + 1;
                                                    i10 = i6;
                                                    if (iC2 >= i10) {
                                                    }
                                                }
                                            }
                                            fieldPosition2 = fieldPosition3;
                                            xVar2 = xVar;
                                            wVar2 = wVar5;
                                            i5 = i26;
                                            i6 = iB4;
                                            i2 = iC;
                                            z2 = z4;
                                            d2 = dA;
                                            z4 = z2;
                                            i26 = i5;
                                            iC2 = aqVar5.c(i26) + 1;
                                            i10 = i6;
                                            if (iC2 >= i10) {
                                            }
                                        } else {
                                            if (str4 == null) {
                                                int i29 = iC;
                                                boolean z5 = z4;
                                                double d7 = d6 - dA;
                                                if (xVar.b == null) {
                                                    Locale locale = xVar.a.a;
                                                    int i30 = xVar.c;
                                                    al alVar = al.a;
                                                    i5 = i26;
                                                    am amVar = am.a;
                                                    amVar.b();
                                                    i2 = i29;
                                                    String str5 = (String) (i30 == 1 ? amVar.b : amVar.c).get(locale.getLanguage());
                                                    if (str5 == null || str5.trim().length() == 0 || (alVarA = amVar.a(str5)) == null) {
                                                        alVarA = al.a;
                                                    }
                                                    xVar.b = alVarA;
                                                } else {
                                                    i5 = i26;
                                                    i2 = i29;
                                                }
                                                y yVar2 = xVar.a;
                                                int iC5 = wVar5.a;
                                                int iB5 = yVar2.b.b();
                                                z2 = z5;
                                                if (ao.a(yVar2.b.d(iC5).e)) {
                                                    iC5++;
                                                }
                                                while (true) {
                                                    d2 = dA;
                                                    i7 = iC5 + 1;
                                                    ap apVarD7 = yVar2.b.d(iC5);
                                                    int i31 = iC5;
                                                    fieldPosition2 = fieldPosition3;
                                                    if (apVarD7.e == 7) {
                                                        i7 = 0;
                                                        break;
                                                    }
                                                    if (yVar2.b.g(apVarD7, "other")) {
                                                        break;
                                                    }
                                                    if (ao.a(yVar2.b.h(i7))) {
                                                        i7 = i31 + 2;
                                                    }
                                                    iC5 = yVar2.b.c(i7) + 1;
                                                    if (iC5 >= iB5) {
                                                        i7 = 0;
                                                        break;
                                                    } else {
                                                        dA = d2;
                                                        fieldPosition3 = fieldPosition2;
                                                    }
                                                }
                                                String str6 = wVar5.b;
                                                int iC6 = i7 + 1;
                                                while (true) {
                                                    ap apVarD8 = yVar2.b.d(iC6);
                                                    int i32 = apVarD8.e;
                                                    if (i32 == 2) {
                                                        iC6 = 0;
                                                        break;
                                                    }
                                                    if (i32 == 5) {
                                                        iC6 = -1;
                                                        break;
                                                    }
                                                    if (i32 == 6) {
                                                        int iB6 = apVarD8.b();
                                                        if (str6.length() != 0 && (iB6 == 1 || iB6 == 2)) {
                                                            if (yVar2.b.g(yVar2.b.d(iC6 + 1), str6)) {
                                                                break;
                                                            }
                                                        }
                                                        xVar3 = xVar;
                                                        wVar3 = wVar5;
                                                        i9 = iB4;
                                                        iC6 = yVar2.b.c(iC6);
                                                    } else {
                                                        xVar3 = xVar;
                                                        wVar3 = wVar5;
                                                        i9 = iB4;
                                                    }
                                                    iC6++;
                                                    iB4 = i9;
                                                    xVar = xVar3;
                                                    wVar5 = wVar3;
                                                }
                                                wVar5.e = iC6;
                                                if (iC6 > 0 && (map4 = yVar2.c) != null) {
                                                    wVar5.f = (Format) map4.get(Integer.valueOf(iC6));
                                                }
                                                if (wVar5.f == null) {
                                                    wVar5.f = yVar2.a();
                                                    wVar5.h = true;
                                                }
                                                wVar5.g = wVar5.f.format(wVar5.c);
                                                ak akVar = xVar.b.h;
                                                if (Double.isInfinite(d7) || Double.isNaN(d7)) {
                                                    xVar2 = xVar;
                                                    wVar2 = wVar5;
                                                    i6 = iB4;
                                                } else {
                                                    if (d7 < 0.0d) {
                                                        i6 = iB4;
                                                        d4 = -d7;
                                                    } else {
                                                        i6 = iB4;
                                                        d4 = d7;
                                                    }
                                                    if (d4 < 1.0E9d) {
                                                        long j = (long) (d4 * 1000000.0d);
                                                        int i33 = 10;
                                                        i8 = 6;
                                                        while (i8 > 0) {
                                                            xVar2 = xVar;
                                                            wVar2 = wVar5;
                                                            if ((j % 1000000) % i33 != 0) {
                                                                break;
                                                            }
                                                            i33 *= 10;
                                                            i8--;
                                                            xVar = xVar2;
                                                            wVar5 = wVar2;
                                                        }
                                                        xVar2 = xVar;
                                                        wVar2 = wVar5;
                                                    } else {
                                                        xVar2 = xVar;
                                                        wVar2 = wVar5;
                                                        String str7 = String.format(Locale.ENGLISH, "%1.15e", Double.valueOf(d4));
                                                        int iLastIndexOf = str7.lastIndexOf(EnergyProfile.EVCONNECTOR_TYPE_OTHER);
                                                        int i34 = iLastIndexOf + 1;
                                                        if (str7.charAt(i34) == '+') {
                                                            i34 = iLastIndexOf + 2;
                                                        }
                                                        i8 = (iLastIndexOf - 2) - Integer.parseInt(str7.substring(i34));
                                                        if (i8 >= 0) {
                                                            while (true) {
                                                                iLastIndexOf--;
                                                                if (i8 <= 0 || str7.charAt(iLastIndexOf) != '0') {
                                                                    break;
                                                                } else {
                                                                    i8--;
                                                                }
                                                            }
                                                        }
                                                        ae aeVar = new ae(d7, i8);
                                                        d3 = aeVar.a;
                                                        if (!Double.isInfinite(d3) || Double.isNaN(d3)) {
                                                            str2 = "other";
                                                        } else {
                                                            Iterator it = akVar.b.iterator();
                                                            while (true) {
                                                                if (!it.hasNext()) {
                                                                    ajVar = null;
                                                                    break;
                                                                } else {
                                                                    ajVar = (aj) it.next();
                                                                    if (ajVar.b.a(aeVar)) {
                                                                        break;
                                                                    }
                                                                }
                                                            }
                                                            str2 = ajVar.a;
                                                        }
                                                        if (i25 == 0 && str2.equals("other")) {
                                                            str4 = str2;
                                                            z2 = true;
                                                        } else {
                                                            str4 = str2;
                                                        }
                                                    }
                                                }
                                                i8 = 0;
                                                ae aeVar2 = new ae(d7, i8);
                                                d3 = aeVar2.a;
                                                if (Double.isInfinite(d3)) {
                                                    str2 = "other";
                                                    if (i25 == 0) {
                                                        str4 = str2;
                                                    }
                                                }
                                            } else {
                                                fieldPosition2 = fieldPosition3;
                                                xVar2 = xVar;
                                                wVar2 = wVar5;
                                                i5 = i26;
                                                i6 = iB4;
                                                i2 = iC;
                                                z2 = z4;
                                                d2 = dA;
                                            }
                                            if (z2 || !aqVar5.g(apVarD6, str4)) {
                                                z4 = z2;
                                                i26 = i5;
                                            } else {
                                                i26 = i5;
                                                i25 = i26;
                                                z4 = true;
                                            }
                                            iC2 = aqVar5.c(i26) + 1;
                                            i10 = i6;
                                            if (iC2 >= i10) {
                                            }
                                        }
                                        i6 = iB4;
                                        i2 = iC;
                                        d2 = dA;
                                        iC2 = aqVar5.c(i26) + 1;
                                        i10 = i6;
                                        if (iC2 >= i10) {
                                        }
                                    }
                                    yVar.f(i4, wVar5, objArr3, map3, objArr4, tVar2);
                                    tVar3 = tVar;
                                }
                                list = tVar3.c;
                                if (list != null && i17 < (i12 = tVar3.b)) {
                                    list.add(new u(objValueOf, i17, i12));
                                }
                                if (fieldPosition2 == null && v.a.equals(fieldPosition2.getFieldAttribute())) {
                                    FieldPosition fieldPosition4 = fieldPosition2;
                                    fieldPosition4.setBeginIndex(i17);
                                    fieldPosition4.setEndIndex(tVar3.b);
                                    fieldPosition3 = null;
                                } else {
                                    fieldPosition3 = fieldPosition2;
                                }
                                int i35 = i2;
                                iA = yVar.b.d(i35).a();
                                i11 = i35;
                            } else {
                                tVar3.b(format, obj);
                            }
                        } else if (wVar4.d == 0.0d) {
                            tVar3.c(wVar4.f, wVar4.c, wVar4.g);
                        } else {
                            tVar3.b(wVar4.f, obj);
                        }
                        fieldPosition2 = fieldPosition3;
                        i2 = iC;
                        list = tVar3.c;
                        if (list != null) {
                            list.add(new u(objValueOf, i17, i12));
                        }
                        if (fieldPosition2 == null) {
                            fieldPosition3 = fieldPosition2;
                            int i352 = i2;
                            iA = yVar.b.d(i352).a();
                            i11 = i352;
                        }
                    }
                    i13 = i11 + 1;
                    wVar4 = wVar;
                    objArr5 = objArr;
                    map5 = map;
                    objArr6 = objArr2;
                    z3 = true;
                    str3 = str;
                } else if (wVar4.h) {
                    tVar3.c(wVar4.f, wVar4.c, wVar4.g);
                } else {
                    tVar3.b(yVar.a(), wVar4.c);
                }
                str = str3;
                iA = iA2;
                i11 = i13;
                i13 = i11 + 1;
                wVar4 = wVar;
                objArr5 = objArr;
                map5 = map;
                objArr6 = objArr2;
                z3 = true;
                str3 = str;
            } catch (IOException e2) {
                throw new at(e2);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.text.Format
    public final StringBuffer format(Object obj, StringBuffer stringBuffer, FieldPosition fieldPosition) throws IOException {
        d(obj, new t(stringBuffer), fieldPosition);
        return stringBuffer;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.text.Format
    public final AttributedCharacterIterator formatToCharacterIterator(Object obj) throws IOException {
        if (obj == null) {
            throw new NullPointerException("formatToCharacterIterator must be passed non-null object");
        }
        StringBuilder sb = new StringBuilder();
        t tVar = new t(sb);
        tVar.c = new ArrayList();
        d(obj, tVar, null);
        AttributedString attributedString = new AttributedString(sb.toString());
        for (u uVar : tVar.c) {
            attributedString.addAttribute(uVar.a, uVar.b, uVar.c, uVar.d);
        }
        return attributedString.getIterator();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.b.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.text.Format
    public final Object parseObject(String str, ParsePosition parsePosition) {
        if (this.b.d) {
            HashMap map = new HashMap();
            int index = parsePosition.getIndex();
            g(str, parsePosition, null, map);
            if (parsePosition.getIndex() == index) {
                return null;
            }
            return map;
        }
        int iC = 0;
        short s = -1;
        while (true) {
            if (iC != 0) {
                iC = this.b.c(iC);
            }
            while (true) {
                iC++;
                int iH = this.b.h(iC);
                if (iH == 6) {
                    break;
                }
                if (iH == 2) {
                    iC = -1;
                    break;
                }
            }
            if (iC < 0) {
                break;
            }
            short s2 = this.b.d(iC + 1).c;
            if (s2 > s) {
                s = s2;
            }
        }
        Object[] objArr = new Object[s + 1];
        int index2 = parsePosition.getIndex();
        g(str, parsePosition, objArr, null);
        if (parsePosition.getIndex() == index2) {
            return null;
        }
        return objArr;
    }
}
