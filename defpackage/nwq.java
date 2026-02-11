package defpackage;

import android.graphics.PointF;
import android.text.Layout;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nwq implements nvn {
    private static final Pattern a = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
    private final boolean b;
    private final nwp c;
    private final mfr d;
    private Map e;
    private float f;
    private float g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nwq() {
        this(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static float d(int i) {
        if (i == 0) {
            return 0.05f;
        }
        if (i != 1) {
            return i != 2 ? -3.4028235E38f : 0.95f;
        }
        return 0.5f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int e(long j, List list, List list2) {
        int i;
        int size = list.size();
        while (true) {
            size--;
            if (size < 0) {
                i = 0;
                break;
            }
            if (((Long) list.get(size)).longValue() == j) {
                return size;
            }
            if (((Long) list.get(size)).longValue() < j) {
                i = size + 1;
                break;
            }
        }
        list.add(i, Long.valueOf(j));
        list2.add(i, i == 0 ? new ArrayList() : new ArrayList((Collection) list2.get(i - 1)));
        return i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static long f(String str) {
        Matcher matcher = a.matcher(str.trim());
        if (!matcher.matches()) {
            return -9223372036854775807L;
        }
        String strGroup = matcher.group(1);
        String str2 = mgb.a;
        long j = Long.parseLong(strGroup) * 3600000000L;
        long j2 = Long.parseLong(matcher.group(2)) * 60000000;
        return j + j2 + (Long.parseLong(matcher.group(3)) * 1000000) + (Long.parseLong(matcher.group(4)) * 10000);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0142  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void g(mfr mfrVar, Charset charset) throws NumberFormatException {
        boolean z;
        int i;
        String strTrim;
        int iA;
        Integer numB;
        Integer numB2;
        float f;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        int i2;
        int i3;
        nwt nwtVar;
        int i4;
        while (true) {
            String strV = mfrVar.v(charset);
            if (strV == null) {
                return;
            }
            int i5 = 91;
            int i6 = 2;
            int i7 = 0;
            if ("[Script Info]".equalsIgnoreCase(strV)) {
                while (true) {
                    String strV2 = mfrVar.v(charset);
                    if (strV2 == null || (mfrVar.a() != 0 && mfrVar.c(charset) == 91)) {
                        break;
                    }
                    String[] strArrSplit = strV2.split(":");
                    if (strArrSplit.length == 2) {
                        String strC = ejuf.c(strArrSplit[0].trim());
                        switch (strC.hashCode()) {
                            case 1879649548:
                                if (!strC.equals("playresx")) {
                                    z = -1;
                                    break;
                                } else {
                                    z = false;
                                    break;
                                }
                            case 1879649549:
                                if (strC.equals("playresy")) {
                                    z = true;
                                    break;
                                }
                                break;
                        }
                        if (!z) {
                            this.f = Float.parseFloat(strArrSplit[1].trim());
                        } else if (z) {
                            try {
                                this.g = Float.parseFloat(strArrSplit[1].trim());
                            } catch (NumberFormatException unused) {
                            }
                        }
                    }
                }
            } else if ("[V4+ Styles]".equalsIgnoreCase(strV)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                nwr nwrVar = null;
                while (true) {
                    String strV3 = mfrVar.v(charset);
                    if (strV3 != null && (mfrVar.a() == 0 || mfrVar.c(charset) != i5)) {
                        if (strV3.startsWith("Format:")) {
                            String[] strArrSplit2 = TextUtils.split(strV3.substring(7), ",");
                            int i8 = i7;
                            int i9 = -1;
                            int i10 = -1;
                            int i11 = -1;
                            int i12 = -1;
                            int i13 = -1;
                            int i14 = -1;
                            int i15 = -1;
                            int i16 = -1;
                            int i17 = -1;
                            int i18 = -1;
                            while (true) {
                                int length = strArrSplit2.length;
                                if (i8 < length) {
                                    String strC2 = ejuf.c(strArrSplit2[i8].trim());
                                    switch (strC2.hashCode()) {
                                        case -1178781136:
                                            if (!strC2.equals("italic")) {
                                                i = -1;
                                                break;
                                            } else {
                                                i = 6;
                                                break;
                                            }
                                        case -1026963764:
                                            if (strC2.equals("underline")) {
                                                i = 7;
                                                break;
                                            }
                                            break;
                                        case -192095652:
                                            if (strC2.equals("strikeout")) {
                                                i = 8;
                                                break;
                                            }
                                            break;
                                        case -70925746:
                                            if (strC2.equals("primarycolour")) {
                                                i = i6;
                                                break;
                                            }
                                            break;
                                        case 3029637:
                                            if (strC2.equals("bold")) {
                                                i = 5;
                                                break;
                                            }
                                            break;
                                        case 3373707:
                                            if (strC2.equals("name")) {
                                                i = i7;
                                                break;
                                            }
                                            break;
                                        case 366554320:
                                            if (strC2.equals("fontsize")) {
                                                i = 4;
                                                break;
                                            }
                                            break;
                                        case 767321349:
                                            if (strC2.equals("borderstyle")) {
                                                i = 9;
                                                break;
                                            }
                                            break;
                                        case 1767875043:
                                            if (strC2.equals("alignment")) {
                                                i = 1;
                                                break;
                                            }
                                            break;
                                        case 1988365454:
                                            if (strC2.equals("outlinecolour")) {
                                                i = 3;
                                                break;
                                            }
                                            break;
                                    }
                                    switch (i) {
                                        case 0:
                                            i9 = i8;
                                            break;
                                        case 1:
                                            i10 = i8;
                                            break;
                                        case 2:
                                            i11 = i8;
                                            break;
                                        case 3:
                                            i12 = i8;
                                            break;
                                        case 4:
                                            i13 = i8;
                                            break;
                                        case 5:
                                            i14 = i8;
                                            break;
                                        case 6:
                                            i15 = i8;
                                            break;
                                        case 7:
                                            i16 = i8;
                                            break;
                                        case 8:
                                            i17 = i8;
                                            break;
                                        case 9:
                                            i18 = i8;
                                            break;
                                    }
                                    i8++;
                                } else {
                                    nwrVar = i9 != -1 ? new nwr(i9, i10, i11, i12, i13, i14, i15, i16, i17, i18, length) : null;
                                    i5 = 91;
                                }
                            }
                        } else {
                            if (strV3.startsWith("Style:")) {
                                if (nwrVar == null) {
                                    mff.f("SsaParser", "Skipping 'Style:' line before 'Format:' line: ".concat(strV3));
                                } else {
                                    mee.a(strV3.startsWith("Style:"));
                                    String[] strArrSplit3 = TextUtils.split(strV3.substring(6), ",");
                                    int length2 = strArrSplit3.length;
                                    int i19 = nwrVar.k;
                                    if (length2 != i19) {
                                        Integer numValueOf = Integer.valueOf(i19);
                                        Integer numValueOf2 = Integer.valueOf(length2);
                                        Object[] objArr = new Object[3];
                                        objArr[i7] = numValueOf;
                                        objArr[1] = numValueOf2;
                                        objArr[i6] = strV3;
                                        mff.f("SsaStyle", mgb.I("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", objArr));
                                    } else {
                                        try {
                                            strTrim = strArrSplit3[nwrVar.a].trim();
                                            int i20 = nwrVar.b;
                                            iA = i20 != -1 ? nwt.a(strArrSplit3[i20].trim()) : -1;
                                            int i21 = nwrVar.c;
                                            numB = i21 != -1 ? nwt.b(strArrSplit3[i21].trim()) : null;
                                            int i22 = nwrVar.d;
                                            numB2 = i22 != -1 ? nwt.b(strArrSplit3[i22].trim()) : null;
                                            int i23 = nwrVar.e;
                                            f = -3.4028235E38f;
                                            if (i23 != -1) {
                                                String strTrim2 = strArrSplit3[i23].trim();
                                                try {
                                                    f = Float.parseFloat(strTrim2);
                                                } catch (NumberFormatException e) {
                                                    mff.g("SsaStyle", a.a(strTrim2, "Failed to parse font size: '", "'"), e);
                                                }
                                            }
                                            int i24 = nwrVar.f;
                                            z2 = i24 != -1 && nwt.c(strArrSplit3[i24].trim());
                                            int i25 = nwrVar.g;
                                            z3 = i25 != -1 && nwt.c(strArrSplit3[i25].trim());
                                            int i26 = nwrVar.h;
                                            z4 = i26 != -1 && nwt.c(strArrSplit3[i26].trim());
                                            int i27 = nwrVar.i;
                                            z5 = i27 != -1 && nwt.c(strArrSplit3[i27].trim());
                                            i2 = nwrVar.j;
                                        } catch (RuntimeException e2) {
                                            mff.g("SsaStyle", a.a(strV3, "Skipping malformed 'Style:' line: '", "'"), e2);
                                        }
                                        if (i2 != -1) {
                                            String strTrim3 = strArrSplit3[i2].trim();
                                            try {
                                                i4 = Integer.parseInt(strTrim3.trim());
                                            } catch (NumberFormatException unused2) {
                                            }
                                            if (i4 == 1 || i4 == 3) {
                                                i3 = i4;
                                                nwtVar = new nwt(strTrim, iA, numB, numB2, f, z2, z3, z4, z5, i3);
                                                if (nwtVar != null) {
                                                    linkedHashMap.put(nwtVar.a, nwtVar);
                                                }
                                            }
                                            mff.f("SsaStyle", "Ignoring unknown BorderStyle: ".concat(String.valueOf(strTrim3)));
                                            i3 = -1;
                                            nwtVar = new nwt(strTrim, iA, numB, numB2, f, z2, z3, z4, z5, i3);
                                            if (nwtVar != null) {
                                            }
                                        } else {
                                            i3 = -1;
                                            nwtVar = new nwt(strTrim, iA, numB, numB2, f, z2, z3, z4, z5, i3);
                                            if (nwtVar != null) {
                                            }
                                        }
                                    }
                                    nwtVar = null;
                                    if (nwtVar != null) {
                                    }
                                }
                            }
                            i5 = 91;
                            i6 = 2;
                            i7 = 0;
                        }
                    }
                }
                this.e = linkedHashMap;
            } else if ("[V4 Styles]".equalsIgnoreCase(strV)) {
                mff.e("SsaParser", "[V4 Styles] are not supported");
            } else if ("[Events]".equalsIgnoreCase(strV)) {
                return;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nvn
    public final /* synthetic */ nva a(byte[] bArr, int i, int i2) {
        return nvj.a(this, bArr, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't wrap try/catch for region: R(12:46|(5:194|47|48|192|49)|(2:(4:52|53|188|54)(1:55)|56)(2:57|(1:59)(8:62|(1:64)|186|67|(1:69)(1:71)|72|(2:74|205)(2:75|204)|76))|60|(0)|186|67|(0)(0)|72|(0)(0)|76|44) */
    /* JADX WARN: Removed duplicated region for block: B:107:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x028e  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x029f A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x02b3  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02b5 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02c3  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02c9 A[FALL_THROUGH] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0303 A[LOOP:2: B:144:0x0301->B:145:0x0303, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:166:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03a3 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018c A[Catch: RuntimeException -> 0x01a1, TRY_LEAVE, TryCatch #0 {RuntimeException -> 0x01a1, blocks: (B:67:0x0180, B:69:0x018c), top: B:186:0x0180 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01df  */
    @Override // defpackage.nvn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(byte[] bArr, int i, int i2, nvm nvmVar, meo meoVar) throws NumberFormatException {
        nwp nwpVarA;
        Charset charset;
        nwp nwpVar;
        mfr mfrVar;
        int i3;
        long jF;
        nwt nwtVar;
        Matcher matcher;
        PointF pointF;
        mdt mdtVar;
        float f;
        int i4;
        Layout.Alignment alignment;
        int i5;
        int i6;
        int iE;
        int iE2;
        int i7;
        Integer num;
        long j;
        Matcher matcher2;
        Matcher matcher3;
        int iA;
        Matcher matcher4;
        Matcher matcher5;
        boolean zFind;
        boolean zFind2;
        PointF pointF2;
        String strGroup;
        String strGroup2;
        nwq nwqVar = this;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        mfr mfrVar2 = nwqVar.d;
        mfrVar2.I(bArr, i + i2);
        mfrVar2.K(i);
        Charset charsetA = mfrVar2.A();
        if (charsetA == null) {
            charsetA = StandardCharsets.UTF_8;
        }
        if (nwqVar.b) {
            nwpVarA = nwqVar.c;
        } else {
            nwqVar.g(mfrVar2, charsetA);
            nwpVarA = null;
        }
        while (true) {
            String strV = mfrVar2.v(charsetA);
            if (strV == null) {
                long j2 = nvmVar.b;
                ArrayList arrayList3 = (j2 == -9223372036854775807L || !nvmVar.c) ? null : new ArrayList();
                int i8 = 0;
                while (i8 < arrayList.size()) {
                    List list = (List) arrayList.get(i8);
                    if (!list.isEmpty()) {
                        if (i8 != arrayList.size() - 1) {
                            throw new IllegalStateException();
                        }
                        long jLongValue = ((Long) arrayList2.get(i8)).longValue();
                        long jLongValue2 = ((Long) arrayList2.get(i8 + 1)).longValue();
                        nut nutVar = new nut(list, jLongValue, jLongValue2 - jLongValue);
                        if (j2 == -9223372036854775807L || jLongValue2 >= j2) {
                            meoVar.a(nutVar);
                        } else if (arrayList3 != null) {
                            arrayList3.add(nutVar);
                        }
                    } else if (i8 == 0) {
                        i8 = 0;
                        if (i8 != arrayList.size() - 1) {
                        }
                    }
                    i8++;
                }
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i9 = 0; i9 < size; i9++) {
                        meoVar.a((nut) arrayList3.get(i9));
                    }
                    return;
                }
                return;
            }
            if (strV.startsWith("Format:")) {
                nwpVarA = nwp.a(strV);
            } else if (strV.startsWith("Dialogue:")) {
                if (nwpVarA == null) {
                    mff.f("SsaParser", "Skipping dialogue line before complete format: ".concat(strV));
                } else {
                    mee.a(strV.startsWith("Dialogue:"));
                    String strSubstring = strV.substring(9);
                    int i10 = nwpVarA.f;
                    String[] strArrSplit = strSubstring.split(",", i10);
                    if (strArrSplit.length != i10) {
                        mff.f("SsaParser", "Skipping dialogue line with fewer columns than format: ".concat(strV));
                    } else {
                        int i11 = nwpVarA.a;
                        if (i11 != -1) {
                            try {
                                i3 = Integer.parseInt(strArrSplit[i11].trim());
                            } catch (RuntimeException unused) {
                                mff.f("SsaParser", "Fail to parse layer: ".concat(String.valueOf(strArrSplit[nwpVarA.a])));
                            }
                            jF = f(strArrSplit[nwpVarA.b]);
                            if (jF != -9223372036854775807L) {
                                mff.f("SsaParser", "Skipping invalid timing: ".concat(strV));
                            } else {
                                long jF2 = f(strArrSplit[nwpVarA.c]);
                                if (jF2 == -9223372036854775807L || jF2 <= jF) {
                                    charset = charsetA;
                                    nwpVar = nwpVarA;
                                    mfrVar = mfrVar2;
                                    mff.f("SsaParser", "Skipping invalid timing: ".concat(strV));
                                } else {
                                    Map map = nwqVar.e;
                                    if (map != null) {
                                        int i12 = nwpVarA.d;
                                        charset = charsetA;
                                        nwtVar = i12 != -1 ? (nwt) map.get(strArrSplit[i12].trim()) : null;
                                        String str = strArrSplit[nwpVarA.e];
                                        matcher = nws.a.matcher(str);
                                        nwpVar = nwpVarA;
                                        mfrVar = mfrVar2;
                                        int i13 = -1;
                                        pointF = null;
                                        while (matcher.find()) {
                                            String strGroup3 = matcher.group(1);
                                            mee.f(strGroup3);
                                            try {
                                                matcher4 = nws.b.matcher(strGroup3);
                                                matcher2 = matcher;
                                                try {
                                                    matcher5 = nws.c.matcher(strGroup3);
                                                    zFind = matcher4.find();
                                                    zFind2 = matcher5.find();
                                                } catch (RuntimeException unused2) {
                                                    j = jF2;
                                                }
                                            } catch (RuntimeException unused3) {
                                                j = jF2;
                                                matcher2 = matcher;
                                            }
                                            if (zFind) {
                                                if (zFind2) {
                                                    j = jF2;
                                                    try {
                                                        mff.e("SsaStyle.Overrides", "Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='" + strGroup3 + "'");
                                                    } catch (RuntimeException unused4) {
                                                    }
                                                } else {
                                                    j = jF2;
                                                }
                                                strGroup = matcher4.group(1);
                                                strGroup2 = matcher4.group(2);
                                            } else {
                                                j = jF2;
                                                if (zFind2) {
                                                    strGroup = matcher5.group(1);
                                                    strGroup2 = matcher5.group(2);
                                                } else {
                                                    pointF2 = null;
                                                    if (pointF2 != null) {
                                                        pointF = pointF2;
                                                    }
                                                    matcher3 = nws.d.matcher(strGroup3);
                                                    if (matcher3.find()) {
                                                        iA = -1;
                                                    } else {
                                                        String strGroup4 = matcher3.group(1);
                                                        mee.f(strGroup4);
                                                        iA = nwt.a(strGroup4);
                                                    }
                                                    if (iA == -1) {
                                                        matcher = matcher2;
                                                        i13 = iA;
                                                    } else {
                                                        matcher = matcher2;
                                                    }
                                                    jF2 = j;
                                                }
                                            }
                                            mee.f(strGroup);
                                            float f2 = Float.parseFloat(strGroup.trim());
                                            mee.f(strGroup2);
                                            pointF2 = new PointF(f2, Float.parseFloat(strGroup2.trim()));
                                            if (pointF2 != null) {
                                            }
                                            matcher3 = nws.d.matcher(strGroup3);
                                            if (matcher3.find()) {
                                            }
                                            if (iA == -1) {
                                            }
                                            jF2 = j;
                                        }
                                        long j3 = jF2;
                                        String strReplace = nws.a.matcher(str).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                        float f3 = nwqVar.f;
                                        float f4 = nwqVar.g;
                                        SpannableString spannableString = new SpannableString(strReplace);
                                        mdtVar = new mdt();
                                        mdtVar.a = spannableString;
                                        mdtVar.l = i3;
                                        if (nwtVar == null) {
                                            Integer num2 = nwtVar.c;
                                            f = -3.4028235E38f;
                                            if (num2 != null) {
                                                spannableString.setSpan(new ForegroundColorSpan(num2.intValue()), 0, spannableString.length(), 33);
                                            }
                                            if (nwtVar.j == 3 && (num = nwtVar.d) != null) {
                                                spannableString.setSpan(new BackgroundColorSpan(num.intValue()), 0, spannableString.length(), 33);
                                            }
                                            float f5 = nwtVar.e;
                                            if (f5 != -3.4028235E38f && f4 != -3.4028235E38f) {
                                                mdtVar.d(f5 / f4, 1);
                                            }
                                            if (!nwtVar.f) {
                                                i7 = 0;
                                                if (nwtVar.g) {
                                                    spannableString.setSpan(new StyleSpan(2), 0, spannableString.length(), 33);
                                                }
                                            } else if (nwtVar.g) {
                                                i7 = 0;
                                                spannableString.setSpan(new StyleSpan(3), 0, spannableString.length(), 33);
                                            } else {
                                                i7 = 0;
                                                spannableString.setSpan(new StyleSpan(1), 0, spannableString.length(), 33);
                                            }
                                            if (nwtVar.h) {
                                                spannableString.setSpan(new UnderlineSpan(), i7, spannableString.length(), 33);
                                            }
                                            if (nwtVar.i) {
                                                spannableString.setSpan(new StrikethroughSpan(), i7, spannableString.length(), 33);
                                            }
                                        } else {
                                            f = -3.4028235E38f;
                                        }
                                        i4 = i13 == -1 ? i13 : nwtVar != null ? nwtVar.b : -1;
                                        switch (i4) {
                                            case 0:
                                            default:
                                                mff.f("SsaParser", a.g(i4, "Unknown alignment: "));
                                            case -1:
                                                alignment = null;
                                                break;
                                            case 1:
                                            case 4:
                                            case 7:
                                                alignment = Layout.Alignment.ALIGN_NORMAL;
                                                break;
                                            case 2:
                                            case 5:
                                            case 8:
                                                alignment = Layout.Alignment.ALIGN_CENTER;
                                                break;
                                            case 3:
                                            case 6:
                                            case 9:
                                                alignment = Layout.Alignment.ALIGN_OPPOSITE;
                                                break;
                                        }
                                        mdtVar.c = alignment;
                                        switch (i4) {
                                            case 0:
                                            default:
                                                mff.f("SsaParser", a.g(i4, "Unknown alignment: "));
                                            case -1:
                                                i5 = Integer.MIN_VALUE;
                                                break;
                                            case 1:
                                            case 4:
                                            case 7:
                                                i5 = 0;
                                                break;
                                            case 2:
                                            case 5:
                                            case 8:
                                                i5 = 1;
                                                break;
                                            case 3:
                                            case 6:
                                            case 9:
                                                i5 = 2;
                                                break;
                                        }
                                        mdtVar.g = i5;
                                        switch (i4) {
                                            case 0:
                                            default:
                                                mff.f("SsaParser", a.g(i4, "Unknown alignment: "));
                                            case -1:
                                                i6 = Integer.MIN_VALUE;
                                                break;
                                            case 1:
                                            case 2:
                                            case 3:
                                                i6 = 2;
                                                break;
                                            case 4:
                                            case 5:
                                            case 6:
                                                i6 = 1;
                                                break;
                                            case 7:
                                            case 8:
                                            case 9:
                                                i6 = 0;
                                                break;
                                        }
                                        mdtVar.e = i6;
                                        if (pointF != null || f4 == f || f3 == f) {
                                            mdtVar.f = d(mdtVar.g);
                                            mdtVar.c(d(i6), 0);
                                        } else {
                                            mdtVar.f = pointF.x / f3;
                                            mdtVar.c(pointF.y / f4, 0);
                                        }
                                        mdu mduVarA = mdtVar.a();
                                        iE2 = e(j3, arrayList2, arrayList);
                                        for (iE = e(jF, arrayList2, arrayList); iE < iE2; iE++) {
                                            ((List) arrayList.get(iE)).add(mduVarA);
                                        }
                                    } else {
                                        charset = charsetA;
                                    }
                                    String str2 = strArrSplit[nwpVarA.e];
                                    matcher = nws.a.matcher(str2);
                                    nwpVar = nwpVarA;
                                    mfrVar = mfrVar2;
                                    int i132 = -1;
                                    pointF = null;
                                    while (matcher.find()) {
                                    }
                                    long j32 = jF2;
                                    String strReplace2 = nws.a.matcher(str2).replaceAll("").replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " ");
                                    float f32 = nwqVar.f;
                                    float f42 = nwqVar.g;
                                    SpannableString spannableString2 = new SpannableString(strReplace2);
                                    mdtVar = new mdt();
                                    mdtVar.a = spannableString2;
                                    mdtVar.l = i3;
                                    if (nwtVar == null) {
                                    }
                                    if (i132 == -1) {
                                    }
                                    switch (i4) {
                                    }
                                    mdtVar.c = alignment;
                                    switch (i4) {
                                    }
                                    mdtVar.g = i5;
                                    switch (i4) {
                                    }
                                    mdtVar.e = i6;
                                    if (pointF != null) {
                                        mdtVar.f = d(mdtVar.g);
                                        mdtVar.c(d(i6), 0);
                                        mdu mduVarA2 = mdtVar.a();
                                        iE2 = e(j32, arrayList2, arrayList);
                                        while (iE < iE2) {
                                        }
                                    }
                                }
                                nwqVar = this;
                                nwpVarA = nwpVar;
                                charsetA = charset;
                                mfrVar2 = mfrVar;
                            }
                        } else {
                            i3 = 0;
                            jF = f(strArrSplit[nwpVarA.b]);
                            if (jF != -9223372036854775807L) {
                            }
                        }
                    }
                }
                charset = charsetA;
                nwpVar = nwpVarA;
                mfrVar = mfrVar2;
                nwqVar = this;
                nwpVarA = nwpVar;
                charsetA = charset;
                mfrVar2 = mfrVar;
            } else {
                charset = charsetA;
                nwpVar = nwpVarA;
                mfrVar = mfrVar2;
                nwqVar = this;
                nwpVarA = nwpVar;
                charsetA = charset;
                mfrVar2 = mfrVar;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public nwq(List list) throws NumberFormatException {
        this.f = -3.4028235E38f;
        this.g = -3.4028235E38f;
        this.d = new mfr();
        if (list == null || list.isEmpty()) {
            this.b = false;
            this.c = null;
            return;
        }
        this.b = true;
        String strJ = mgb.J((byte[]) list.get(0));
        mee.a(strJ.startsWith("Format:"));
        nwp nwpVarA = nwp.a(strJ);
        mee.f(nwpVarA);
        this.c = nwpVarA;
        g(new mfr((byte[]) list.get(1)), StandardCharsets.UTF_8);
    }

    @Override // defpackage.nvn
    public final /* synthetic */ void c() {
    }
}
