package defpackage;

import android.util.Pair;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bog {
    final List b = Collections.list(new boe());
    public final ByteOrder c;
    private static final Pattern d = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");
    private static final Pattern e = Pattern.compile("^(\\d{4}):(\\d{2}):(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
    private static final Pattern f = Pattern.compile("^(\\d{4})-(\\d{2})-(\\d{2})\\s(\\d{2}):(\\d{2}):(\\d{2})$");
    static final List a = Collections.list(new bod());

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bog(ByteOrder byteOrder) {
        this.c = byteOrder;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Pair d(String str) throws NumberFormatException {
        if (str.contains(",")) {
            String[] strArrSplit = str.split(",", -1);
            Pair pairD = d(strArrSplit[0]);
            if (((Integer) pairD.first).intValue() != 2) {
                for (int i = 1; i < strArrSplit.length; i++) {
                    Pair pairD2 = d(strArrSplit[i]);
                    int iIntValue = (((Integer) pairD2.first).equals(pairD.first) || ((Integer) pairD2.second).equals(pairD.first)) ? ((Integer) pairD.first).intValue() : -1;
                    int iIntValue2 = (((Integer) pairD.second).intValue() == -1 || !(((Integer) pairD2.first).equals(pairD.second) || ((Integer) pairD2.second).equals(pairD.second))) ? -1 : ((Integer) pairD.second).intValue();
                    if (iIntValue == -1) {
                        if (iIntValue2 == -1) {
                            return new Pair(2, -1);
                        }
                        iIntValue = -1;
                    }
                    if (iIntValue == -1) {
                        pairD = new Pair(Integer.valueOf(iIntValue2), -1);
                    } else if (iIntValue2 == -1) {
                        pairD = new Pair(Integer.valueOf(iIntValue), -1);
                    }
                }
            }
            return pairD;
        }
        if (!str.contains("/")) {
            try {
                try {
                    long j = Long.parseLong(str);
                    return (j < 0 || j > 65535) ? j < 0 ? new Pair(9, -1) : new Pair(4, -1) : new Pair(3, 4);
                } catch (NumberFormatException unused) {
                    Double.parseDouble(str);
                    return new Pair(12, -1);
                }
            } catch (NumberFormatException unused2) {
                return new Pair(2, -1);
            }
        }
        String[] strArrSplit2 = str.split("/", -1);
        if (strArrSplit2.length == 2) {
            try {
                long j2 = (long) Double.parseDouble(strArrSplit2[0]);
                long j3 = (long) Double.parseDouble(strArrSplit2[1]);
                if (j2 >= 0 && j3 >= 0) {
                    if (j2 <= 2147483647L && j3 <= 2147483647L) {
                        return new Pair(10, 5);
                    }
                    return new Pair(5, -1);
                }
                return new Pair(10, -1);
            } catch (NumberFormatException unused3) {
            }
        }
        return new Pair(2, -1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0046, code lost:
    
        if (r8 != false) goto L15;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x02bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void e(String str, String str2, List list) throws NumberFormatException {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int length;
        boc bocVar;
        bog bogVar = this;
        String str3 = str;
        String strReplaceAll = str2;
        if (("DateTime".equals(str3) || "DateTimeOriginal".equals(str3) || "DateTimeDigitized".equals(str3)) && strReplaceAll != null) {
            boolean zFind = e.matcher(strReplaceAll).find();
            boolean zFind2 = f.matcher(strReplaceAll).find();
            if (strReplaceAll.length() == 19) {
                if (zFind) {
                    if (zFind2) {
                    }
                }
                strReplaceAll = strReplaceAll.replaceAll("-", ":");
            }
            bbs.f("ExifData", a.n(strReplaceAll, str3, "Invalid value for ", " : "));
            return;
        }
        int i6 = 1;
        if (true == "ISOSpeedRatings".equals(str3)) {
            str3 = "PhotographicSensitivity";
        }
        String str4 = str3;
        int i7 = 3;
        int i8 = 2;
        if (strReplaceAll != null && boh.c.contains(str4)) {
            if (str4.equals("GPSTimeStamp")) {
                Matcher matcher = d.matcher(strReplaceAll);
                if (!matcher.find()) {
                    bbs.f("ExifData", a.n(strReplaceAll, str4, "Invalid value for ", " : "));
                    return;
                }
                StringBuilder sb = new StringBuilder();
                String strGroup = matcher.group(1);
                lcg.i(strGroup);
                sb.append(Integer.parseInt(strGroup));
                sb.append("/1,");
                String strGroup2 = matcher.group(2);
                lcg.i(strGroup2);
                sb.append(Integer.parseInt(strGroup2));
                sb.append("/1,");
                String strGroup3 = matcher.group(3);
                lcg.i(strGroup3);
                sb.append(Integer.parseInt(strGroup3));
                sb.append("/1");
                strReplaceAll = sb.toString();
            } else {
                try {
                    strReplaceAll = new bom((long) (Double.parseDouble(strReplaceAll) * 10000.0d), 10000L).toString();
                } catch (NumberFormatException e2) {
                    bbs.g("ExifData", a.n(strReplaceAll, str4, "Invalid value for ", " : "), e2);
                    return;
                }
            }
        }
        int i9 = 0;
        while (true) {
            String str5 = boh.d;
            if (i9 >= 4) {
                return;
            }
            boj bojVar = (boj) ((HashMap) a.get(i9)).get(str4);
            if (bojVar == null) {
                i = i7;
                i2 = i8;
            } else {
                if (strReplaceAll == null) {
                    ((Map) list.get(i9)).remove(str4);
                } else {
                    Pair pairD = d(strReplaceAll);
                    int iIntValue = ((Integer) pairD.first).intValue();
                    int i10 = bojVar.c;
                    int i11 = -1;
                    if (i10 == iIntValue || i10 == ((Integer) pairD.second).intValue()) {
                        switch (i10) {
                            case 1:
                                i = i7;
                                int i12 = i6;
                                i2 = i8;
                                Map map = (Map) list.get(i9);
                                length = strReplaceAll.length();
                                int i13 = boc.g;
                                i6 = i12;
                                if (length == i6 || strReplaceAll.charAt(0) < '0' || strReplaceAll.charAt(0) > '1') {
                                    byte[] bytes = strReplaceAll.getBytes(boc.a);
                                    bocVar = new boc(i6, bytes.length, bytes);
                                } else {
                                    byte[] bArr = new byte[i6];
                                    bArr[0] = (byte) (strReplaceAll.charAt(0) - '0');
                                    bocVar = new boc(i6, i6, bArr);
                                }
                                map.put(str4, bocVar);
                                break;
                            case 2:
                            case 7:
                                i = i7;
                                Map map2 = (Map) list.get(i9);
                                int i14 = boc.g;
                                byte[] bytes2 = (strReplaceAll + (char) 0).getBytes(boc.a);
                                i2 = 2;
                                map2.put(str4, new boc(2, bytes2.length, bytes2));
                                i6 = i6;
                                break;
                            case 3:
                                int i15 = i7;
                                int i16 = i6;
                                String[] strArrSplit = strReplaceAll.split(",", -1);
                                int length2 = strArrSplit.length;
                                int[] iArr = new int[length2];
                                for (int i17 = 0; i17 < strArrSplit.length; i17++) {
                                    iArr[i17] = Integer.parseInt(strArrSplit[i17]);
                                }
                                Map map3 = (Map) list.get(i9);
                                ByteOrder byteOrder = bogVar.c;
                                ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[boc.c[i15] * length2]);
                                byteBufferWrap.order(byteOrder);
                                for (int i18 = 0; i18 < length2; i18++) {
                                    byteBufferWrap.putShort((short) iArr[i18]);
                                }
                                byte[] bArrArray = byteBufferWrap.array();
                                i = i15;
                                map3.put(str4, new boc(i, length2, bArrArray));
                                i6 = i16;
                                i2 = 2;
                                break;
                            case 4:
                                i3 = i7;
                                i4 = i6;
                                String[] strArrSplit2 = strReplaceAll.split(",", -1);
                                long[] jArr = new long[strArrSplit2.length];
                                for (int i19 = 0; i19 < strArrSplit2.length; i19++) {
                                    jArr[i19] = Long.parseLong(strArrSplit2[i19]);
                                }
                                ((Map) list.get(i9)).put(str4, boc.c(jArr, bogVar.c));
                                i6 = i4;
                                i = i3;
                                i2 = 2;
                                break;
                            case 5:
                                i4 = i6;
                                int i20 = -1;
                                String[] strArrSplit3 = strReplaceAll.split(",", -1);
                                int length3 = strArrSplit3.length;
                                bom[] bomVarArr = new bom[length3];
                                int i21 = 0;
                                while (i21 < strArrSplit3.length) {
                                    String[] strArrSplit4 = strArrSplit3[i21].split("/", i20);
                                    bomVarArr[i21] = new bom((long) Double.parseDouble(strArrSplit4[0]), (long) Double.parseDouble(strArrSplit4[i4]));
                                    i21++;
                                    i7 = i7;
                                    i20 = -1;
                                }
                                i3 = i7;
                                Map map4 = (Map) list.get(i9);
                                bogVar = this;
                                ByteOrder byteOrder2 = bogVar.c;
                                ByteBuffer byteBufferWrap2 = ByteBuffer.wrap(new byte[boc.c[5] * length3]);
                                byteBufferWrap2.order(byteOrder2);
                                for (int i22 = 0; i22 < length3; i22++) {
                                    bom bomVar = bomVarArr[i22];
                                    byteBufferWrap2.putInt((int) bomVar.a);
                                    byteBufferWrap2.putInt((int) bomVar.b);
                                }
                                map4.put(str4, new boc(5, length3, byteBufferWrap2.array()));
                                i6 = i4;
                                i = i3;
                                i2 = 2;
                                break;
                            case 9:
                                i5 = i6;
                                String[] strArrSplit5 = strReplaceAll.split(",", -1);
                                int length4 = strArrSplit5.length;
                                int[] iArr2 = new int[length4];
                                for (int i23 = 0; i23 < strArrSplit5.length; i23++) {
                                    iArr2[i23] = Integer.parseInt(strArrSplit5[i23]);
                                }
                                Map map5 = (Map) list.get(i9);
                                ByteOrder byteOrder3 = bogVar.c;
                                ByteBuffer byteBufferWrap3 = ByteBuffer.wrap(new byte[boc.c[9] * length4]);
                                byteBufferWrap3.order(byteOrder3);
                                for (int i24 = 0; i24 < length4; i24++) {
                                    byteBufferWrap3.putInt(iArr2[i24]);
                                }
                                map5.put(str4, new boc(9, length4, byteBufferWrap3.array()));
                                i6 = i5;
                                i = i7;
                                i2 = 2;
                                break;
                            case 10:
                                String[] strArrSplit6 = strReplaceAll.split(",", -1);
                                int length5 = strArrSplit6.length;
                                bom[] bomVarArr2 = new bom[length5];
                                int i25 = 0;
                                while (i25 < strArrSplit6.length) {
                                    String[] strArrSplit7 = strArrSplit6[i25].split("/", i11);
                                    int i26 = i6;
                                    int i27 = i25;
                                    bomVarArr2[i27] = new bom((long) Double.parseDouble(strArrSplit7[0]), (long) Double.parseDouble(strArrSplit7[i26]));
                                    i25 = i27 + 1;
                                    i6 = i26;
                                    strArrSplit6 = strArrSplit6;
                                    i11 = -1;
                                }
                                i5 = i6;
                                Map map6 = (Map) list.get(i9);
                                ByteOrder byteOrder4 = bogVar.c;
                                ByteBuffer byteBufferWrap4 = ByteBuffer.wrap(new byte[boc.c[10] * length5]);
                                byteBufferWrap4.order(byteOrder4);
                                for (int i28 = 0; i28 < length5; i28++) {
                                    bom bomVar2 = bomVarArr2[i28];
                                    byteBufferWrap4.putInt((int) bomVar2.a);
                                    byteBufferWrap4.putInt((int) bomVar2.b);
                                }
                                map6.put(str4, new boc(10, length5, byteBufferWrap4.array()));
                                i6 = i5;
                                i = i7;
                                i2 = 2;
                                break;
                        }
                    } else {
                        int i29 = bojVar.d;
                        if (i29 == -1 || !(i29 == ((Integer) pairD.first).intValue() || i29 == ((Integer) pairD.second).intValue())) {
                            if (i10 != i6) {
                                if (i10 == 7 || i10 == i8) {
                                }
                            }
                            i = i7;
                            int i122 = i6;
                            i2 = i8;
                            Map map7 = (Map) list.get(i9);
                            length = strReplaceAll.length();
                            int i132 = boc.g;
                            i6 = i122;
                            if (length == i6) {
                                byte[] bytes3 = strReplaceAll.getBytes(boc.a);
                                bocVar = new boc(i6, bytes3.length, bytes3);
                                map7.put(str4, bocVar);
                            }
                        } else {
                            i10 = i29;
                            switch (i10) {
                            }
                        }
                    }
                }
                i = i7;
                i2 = i8;
            }
            i9++;
            i7 = i;
            i8 = i2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(String str, String str2, List list) throws NumberFormatException {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (((Map) it.next()).containsKey(str)) {
                return;
            }
        }
        e(str, str2, list);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str, String str2) throws NumberFormatException {
        e(str, str2, this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(int i) throws NumberFormatException {
        int i2;
        if (i == 0) {
            i2 = 1;
        } else if (i == 90) {
            i2 = 6;
        } else if (i == 180) {
            i2 = 3;
        } else if (i != 270) {
            bbs.f("ExifData", a.e(i, "Unexpected orientation value: ", ". Must be one of 0, 90, 180, 270."));
            i2 = 0;
        } else {
            i2 = 8;
        }
        b("Orientation", String.valueOf(i2));
    }
}
