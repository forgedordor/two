package defpackage;

import android.text.Layout;
import android.text.TextUtils;
import com.android.vcard.VCardBuilder;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import com.google.android.ims.rcsservice.chatsession.message.groupmanagement.GroupManagementRequest;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class nxa implements nvn {
    private final XmlPullParserFactory i;
    private static final Pattern c = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
    private static final Pattern d = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
    private static final Pattern e = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
    static final Pattern a = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
    static final Pattern b = Pattern.compile("^([-+]?\\d+\\.?\\d*?)% ([-+]?\\d+\\.?\\d*?)%$");
    private static final Pattern f = Pattern.compile("^([-+]?\\d+\\.?\\d*?)px ([-+]?\\d+\\.?\\d*?)px$");
    private static final Pattern g = Pattern.compile("^(\\d+) (\\d+)$");
    private static final nwy h = new nwy(30.0f, 1, 1);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public nxa() throws XmlPullParserException {
        try {
            XmlPullParserFactory xmlPullParserFactoryNewInstance = XmlPullParserFactory.newInstance();
            this.i = xmlPullParserFactoryNewInstance;
            xmlPullParserFactoryNewInstance.setNamespaceAware(true);
        } catch (XmlPullParserException e2) {
            throw new RuntimeException("Couldn't create XmlPullParserFactory instance", e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static long d(String str, nwy nwyVar) throws NumberFormatException, nvc {
        double d2;
        double d3;
        Matcher matcher = c.matcher(str);
        char c2 = 2;
        if (matcher.matches()) {
            String strGroup = matcher.group(1);
            mee.f(strGroup);
            long j = Long.parseLong(strGroup) * 3600;
            String strGroup2 = matcher.group(2);
            mee.f(strGroup2);
            long j2 = Long.parseLong(strGroup2) * 60;
            String strGroup3 = matcher.group(3);
            mee.f(strGroup3);
            double d4 = Long.parseLong(strGroup3);
            String strGroup4 = matcher.group(4);
            double d5 = strGroup4 != null ? Double.parseDouble(strGroup4) : 0.0d;
            double d6 = j + j2 + d4;
            return (long) ((d6 + d5 + (matcher.group(5) != null ? Long.parseLong(r0) / nwyVar.a : 0.0d) + (matcher.group(6) != null ? (Long.parseLong(r0) / nwyVar.b) / nwyVar.a : 0.0d)) * 1000000.0d);
        }
        Matcher matcher2 = d.matcher(str);
        if (!matcher2.matches()) {
            throw new nvc("Malformed time expression: ".concat(String.valueOf(str)));
        }
        String strGroup5 = matcher2.group(1);
        mee.f(strGroup5);
        double d7 = Double.parseDouble(strGroup5);
        String strGroup6 = matcher2.group(2);
        mee.f(strGroup6);
        int iHashCode = strGroup6.hashCode();
        if (iHashCode != 102) {
            if (iHashCode != 104) {
                if (iHashCode != 109) {
                    if (iHashCode != 3494) {
                        if (iHashCode != 115) {
                            c2 = (iHashCode == 116 && strGroup6.equals("t")) ? (char) 5 : (char) 65535;
                        } else if (!strGroup6.equals("s")) {
                        }
                    } else if (strGroup6.equals("ms")) {
                        c2 = 3;
                    }
                } else if (strGroup6.equals("m")) {
                    c2 = 1;
                }
            } else if (strGroup6.equals("h")) {
                c2 = 0;
            }
        } else if (strGroup6.equals("f")) {
            c2 = 4;
        }
        if (c2 == 0) {
            d2 = 3600.0d;
        } else {
            if (c2 != 1) {
                if (c2 == 3) {
                    d3 = 1000.0d;
                } else {
                    if (c2 != 4) {
                        if (c2 == 5) {
                            d3 = nwyVar.c;
                        }
                        return (long) (d7 * 1000000.0d);
                    }
                    d3 = nwyVar.a;
                }
                d7 /= d3;
                return (long) (d7 * 1000000.0d);
            }
            d2 = 60.0d;
        }
        d7 *= d2;
        return (long) (d7 * 1000000.0d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Layout.Alignment e(String str) {
        char c2;
        String strC = ejuf.c(str);
        switch (strC.hashCode()) {
            case -1364013995:
                if (!strC.equals("center")) {
                    c2 = 65535;
                    break;
                } else {
                    c2 = 4;
                    break;
                }
            case 100571:
                if (strC.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_END_TIME)) {
                    c2 = 3;
                    break;
                }
                break;
            case 3317767:
                if (strC.equals("left")) {
                    c2 = 0;
                    break;
                }
                break;
            case 108511772:
                if (strC.equals("right")) {
                    c2 = 2;
                    break;
                }
                break;
            case 109757538:
                if (strC.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME)) {
                    c2 = 1;
                    break;
                }
                break;
        }
        if (c2 == 0 || c2 == 1) {
            return Layout.Alignment.ALIGN_NORMAL;
        }
        if (c2 == 2 || c2 == 3) {
            return Layout.Alignment.ALIGN_OPPOSITE;
        }
        if (c2 != 4) {
            return null;
        }
        return Layout.Alignment.ALIGN_CENTER;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static nxd f(nxd nxdVar) {
        return nxdVar == null ? new nxd() : nxdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v82, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r6v83, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r6v84, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r6v91, resolved type: java.lang.Object[] */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static nxd g(XmlPullParser xmlPullParser, nxd nxdVar) throws nvc {
        String attributeValue;
        int i;
        Matcher matcher;
        int i2;
        Object[] objArr;
        ekpf ekpfVarC;
        nww nwwVar;
        int attributeCount = xmlPullParser.getAttributeCount();
        nxd nxdVarF = nxdVar;
        for (int i3 = 0; i3 < attributeCount; i3++) {
            attributeValue = xmlPullParser.getAttributeValue(i3);
            i = -1;
            switch (xmlPullParser.getAttributeName(i3)) {
                case "id":
                    if ("style".equals(xmlPullParser.getName())) {
                        nxdVarF = f(nxdVarF);
                        nxdVarF.l = attributeValue;
                        break;
                    } else {
                        break;
                    }
                case "backgroundColor":
                    nxdVarF = f(nxdVarF);
                    try {
                        nxdVarF.b(mel.b(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused) {
                        mff.f("TtmlParser", "Failed parsing background value: ".concat(String.valueOf(attributeValue)));
                        break;
                    }
                case "color":
                    nxdVarF = f(nxdVarF);
                    try {
                        nxdVarF.c(mel.b(attributeValue));
                        break;
                    } catch (IllegalArgumentException unused2) {
                        mff.f("TtmlParser", "Failed parsing color value: ".concat(String.valueOf(attributeValue)));
                        break;
                    }
                case "fontFamily":
                    nxdVarF = f(nxdVarF);
                    nxdVarF.a = attributeValue;
                    break;
                case "fontSize":
                    try {
                        nxdVarF = f(nxdVarF);
                        String[] strArrAh = mgb.ah(attributeValue, "\\s+");
                        int length = strArrAh.length;
                        if (length == 1) {
                            matcher = e.matcher(attributeValue);
                        } else {
                            if (length != 2) {
                                throw new nvc(a.e(length, "Invalid number of entries for fontSize: ", "."));
                            }
                            matcher = e.matcher(strArrAh[1]);
                            mff.f("TtmlParser", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
                        }
                        if (!matcher.matches()) {
                            throw new nvc(a.a(attributeValue, "Invalid expression for fontSize: '", "'."));
                        }
                        String strGroup = matcher.group(3);
                        mee.f(strGroup);
                        int iHashCode = strGroup.hashCode();
                        if (iHashCode != 37) {
                            if (iHashCode != 3240) {
                                if (iHashCode == 3592 && strGroup.equals("px")) {
                                    i = 0;
                                }
                            } else if (strGroup.equals("em")) {
                                i = 1;
                            }
                        } else if (strGroup.equals("%")) {
                            i = 2;
                        }
                        if (i == 0) {
                            nxdVarF.j = 1;
                        } else if (i == 1) {
                            nxdVarF.j = 2;
                        } else {
                            if (i != 2) {
                                throw new nvc(a.a(strGroup, "Invalid unit for fontSize: '", "'."));
                            }
                            nxdVarF.j = 3;
                        }
                        String strGroup2 = matcher.group(1);
                        mee.f(strGroup2);
                        nxdVarF.k = Float.parseFloat(strGroup2);
                        break;
                    } catch (nvc unused3) {
                        mff.f("TtmlParser", "Failed parsing fontSize value: ".concat(String.valueOf(attributeValue)));
                        break;
                    }
                    break;
                case "fontWeight":
                    nxdVarF = f(nxdVarF);
                    nxdVarF.h = "bold".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    break;
                case "fontStyle":
                    nxdVarF = f(nxdVarF);
                    nxdVarF.i = "italic".equalsIgnoreCase(attributeValue) ? 1 : 0;
                    break;
                case "textAlign":
                    nxdVarF = f(nxdVarF);
                    nxdVarF.o = e(attributeValue);
                    break;
                case "multiRowAlign":
                    nxdVarF = f(nxdVarF);
                    nxdVarF.p = e(attributeValue);
                    break;
                case "textCombine":
                    String strC = ejuf.c(attributeValue);
                    int iHashCode2 = strC.hashCode();
                    if (iHashCode2 != 96673) {
                        if (iHashCode2 == 3387192 && strC.equals("none")) {
                            i = 0;
                        }
                    } else if (strC.equals("all")) {
                        i = 1;
                    }
                    if (i != 0) {
                        if (i != 1) {
                            break;
                        } else {
                            nxdVarF = f(nxdVarF);
                            nxdVarF.q = 1;
                            break;
                        }
                    } else {
                        nxdVarF = f(nxdVarF);
                        nxdVarF.q = 0;
                        break;
                    }
                    break;
                case "ruby":
                    String strC2 = ejuf.c(attributeValue);
                    switch (strC2.hashCode()) {
                        case -618561360:
                            if (strC2.equals("baseContainer")) {
                                i = 2;
                                break;
                            }
                            break;
                        case -410956671:
                            if (strC2.equals("container")) {
                                i = 0;
                                break;
                            }
                            break;
                        case -250518009:
                            if (strC2.equals("delimiter")) {
                                i = 5;
                                break;
                            }
                            break;
                        case -136074796:
                            if (strC2.equals("textContainer")) {
                                i = 4;
                                break;
                            }
                            break;
                        case 3016401:
                            if (strC2.equals("base")) {
                                i = 1;
                                break;
                            }
                            break;
                        case 3556653:
                            if (strC2.equals(ConversationSuggestion.SUGGESTION_PROPERTY_TEXT)) {
                                i = 3;
                                break;
                            }
                            break;
                    }
                    if (i != 0) {
                        if (i == 1 || i == 2) {
                            nxdVarF = f(nxdVarF);
                            i2 = 2;
                        } else {
                            i2 = 3;
                            if (i != 3 && i != 4) {
                                if (i != 5) {
                                    break;
                                } else {
                                    nxdVarF = f(nxdVarF);
                                    nxdVarF.m = 4;
                                    break;
                                }
                            } else {
                                nxdVarF = f(nxdVarF);
                            }
                        }
                        nxdVarF.m = i2;
                        break;
                    } else {
                        nxdVarF = f(nxdVarF);
                        nxdVarF.m = 1;
                        break;
                    }
                case "rubyPosition":
                    String strC3 = ejuf.c(attributeValue);
                    int iHashCode3 = strC3.hashCode();
                    if (iHashCode3 != -1392885889) {
                        if (iHashCode3 == 92734940 && strC3.equals("after")) {
                            i = 1;
                        }
                    } else if (strC3.equals("before")) {
                        i = 0;
                    }
                    if (i != 0) {
                        if (i != 1) {
                            break;
                        } else {
                            nxdVarF = f(nxdVarF);
                            nxdVarF.n = 2;
                            break;
                        }
                    } else {
                        nxdVarF = f(nxdVarF);
                        nxdVarF.n = 1;
                        break;
                    }
                    break;
                case "textDecoration":
                    String strC4 = ejuf.c(attributeValue);
                    switch (strC4.hashCode()) {
                        case -1461280213:
                            if (strC4.equals("nounderline")) {
                                i = 3;
                                break;
                            }
                            break;
                        case -1026963764:
                            if (strC4.equals("underline")) {
                                i = 2;
                                break;
                            }
                            break;
                        case 913457136:
                            if (strC4.equals("nolinethrough")) {
                                i = 1;
                                break;
                            }
                            break;
                        case 1679736913:
                            if (strC4.equals("linethrough")) {
                                i = 0;
                                break;
                            }
                            break;
                    }
                    if (i != 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i != 3) {
                                    break;
                                } else {
                                    nxdVarF = f(nxdVarF);
                                    nxdVarF.g = 0;
                                    break;
                                }
                            } else {
                                nxdVarF = f(nxdVarF);
                                nxdVarF.g = 1;
                                break;
                            }
                        } else {
                            nxdVarF = f(nxdVarF);
                            nxdVarF.f = 0;
                            break;
                        }
                    } else {
                        nxdVarF = f(nxdVarF);
                        nxdVarF.f = 1;
                        break;
                    }
                case "textEmphasis":
                    nxdVarF = f(nxdVarF);
                    Pattern pattern = nww.a;
                    nww nwwVar2 = null;
                    if (attributeValue != null) {
                        String strC5 = ejuf.c(attributeValue.trim());
                        if (!strC5.isEmpty()) {
                            ekhx ekhxVarP = ekhx.p(TextUtils.split(strC5, nww.a));
                            String str = (String) ekis.i(ekpg.c(nww.e, ekhxVarP), "outside");
                            int iHashCode4 = str.hashCode();
                            if (iHashCode4 != -1106037339) {
                                objArr = (iHashCode4 == 92734940 && str.equals("after")) ? false : -1;
                                int i4 = objArr == false ? objArr != true ? 1 : -2 : 2;
                                ekpfVarC = ekpg.c(nww.b, ekhxVarP);
                                if (ekpfVarC.isEmpty()) {
                                    String str2 = (String) ((ekox) ekpfVarC).iterator().next();
                                    if (str2.hashCode() == 3387192 && str2.equals("none")) {
                                        i = 0;
                                    }
                                    nwwVar = new nww(i, 0, i4);
                                } else {
                                    ekpf ekpfVarC2 = ekpg.c(nww.d, ekhxVarP);
                                    ekpf ekpfVarC3 = ekpg.c(nww.c, ekhxVarP);
                                    if (ekpfVarC2.isEmpty() && ekpfVarC3.isEmpty()) {
                                        nwwVar = new nww(-1, 0, i4);
                                    } else {
                                        String str3 = (String) ekis.i(ekpfVarC2, "filled");
                                        int i5 = (str3.hashCode() == 3417674 && str3.equals("open")) ? 2 : 1;
                                        String str4 = (String) ekis.i(ekpfVarC3, "circle");
                                        int iHashCode5 = str4.hashCode();
                                        if (iHashCode5 != -905816648) {
                                            if (iHashCode5 == 99657 && str4.equals("dot")) {
                                                i = 0;
                                            }
                                        } else if (str4.equals("sesame")) {
                                            i = 1;
                                        }
                                        nwwVar = new nww(i != 0 ? i != 1 ? 1 : 3 : 2, i5, i4);
                                    }
                                }
                                nwwVar2 = nwwVar;
                            } else {
                                if (str.equals("outside")) {
                                    objArr = true;
                                }
                                if (objArr == false) {
                                }
                                ekpfVarC = ekpg.c(nww.b, ekhxVarP);
                                if (ekpfVarC.isEmpty()) {
                                }
                                nwwVar2 = nwwVar;
                            }
                        }
                    }
                    nxdVarF.r = nwwVar2;
                    break;
                case "shear":
                    nxd nxdVarF2 = f(nxdVarF);
                    Matcher matcher2 = a.matcher(attributeValue);
                    float fMin = Float.MAX_VALUE;
                    if (matcher2.matches()) {
                        try {
                            String strGroup3 = matcher2.group(1);
                            mee.f(strGroup3);
                            fMin = Math.min(100.0f, Math.max(-100.0f, Float.parseFloat(strGroup3)));
                        } catch (NumberFormatException e2) {
                            mff.g("TtmlParser", "Failed to parse shear: ".concat(String.valueOf(attributeValue)), e2);
                        }
                    } else {
                        mff.f("TtmlParser", "Invalid value for shear: ".concat(String.valueOf(attributeValue)));
                    }
                    nxdVarF2.s = fMin;
                    nxdVarF = nxdVarF2;
                    break;
                case "origin":
                    nxdVarF = f(nxdVarF);
                    nxdVarF.t = attributeValue;
                    break;
                case "extent":
                    nxdVarF = f(nxdVarF);
                    nxdVarF.u = attributeValue;
                    break;
            }
        }
        return nxdVarF;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String[] h(String str) {
        String strTrim = str.trim();
        return strTrim.isEmpty() ? new String[0] : mgb.ah(strTrim, "\\s+");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Can't wrap try/catch for region: R(13:40|365|41|42|383|43|(1:(6:46|385|50|51|55|(0)(0))(1:47))(1:48)|49|385|50|51|55|(0)(0)) */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x048f A[Catch: IOException -> 0x06d8, XmlPullParserException -> 0x06e1, TRY_LEAVE, TryCatch #14 {IOException -> 0x06d8, XmlPullParserException -> 0x06e1, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x0068, B:11:0x0077, B:14:0x0081, B:16:0x0089, B:18:0x0090, B:20:0x009a, B:24:0x00ab, B:26:0x00c4, B:28:0x00d0, B:29:0x00d4, B:31:0x00e0, B:32:0x00e4, B:55:0x0156, B:67:0x01a9, B:70:0x01bf, B:72:0x01c5, B:74:0x01cd, B:76:0x01d5, B:78:0x01dd, B:80:0x01e5, B:82:0x01ed, B:84:0x01f3, B:86:0x01fb, B:88:0x0203, B:90:0x0209, B:92:0x020f, B:94:0x0217, B:96:0x021f, B:99:0x0228, B:352:0x06be, B:100:0x024e, B:102:0x0254, B:104:0x025d, B:106:0x026c, B:108:0x0277, B:110:0x0289, B:112:0x028d, B:235:0x04eb, B:113:0x0291, B:116:0x029b, B:118:0x02a1, B:120:0x02ac, B:122:0x02b2, B:123:0x02b9, B:126:0x02c3, B:234:0x04e6, B:130:0x02ce, B:132:0x02d6, B:134:0x02dc, B:136:0x02e4, B:138:0x02e8, B:141:0x02fd, B:155:0x0374, B:157:0x037e, B:159:0x0384, B:161:0x038c, B:163:0x0390, B:166:0x03a5, B:180:0x0438, B:182:0x0440, B:203:0x0487, B:205:0x048f, B:232:0x04d9, B:168:0x03c6, B:169:0x03d5, B:172:0x03dd, B:175:0x03ed, B:177:0x0414, B:178:0x0423, B:143:0x0319, B:144:0x0323, B:147:0x032d, B:150:0x0338, B:152:0x035a, B:153:0x0365, B:240:0x04fd, B:243:0x051b, B:290:0x05ac, B:277:0x0578, B:280:0x0581, B:331:0x061f, B:281:0x0586, B:284:0x0590, B:287:0x059b, B:288:0x05a1, B:289:0x05a7, B:296:0x05ba, B:300:0x05c4, B:304:0x05cd, B:314:0x05e1, B:321:0x05f3, B:323:0x0606, B:325:0x060b, B:317:0x05e8, B:58:0x0161, B:60:0x016d, B:63:0x0178, B:65:0x0197, B:36:0x00fb, B:38:0x0107, B:41:0x0113, B:43:0x0121, B:50:0x013c, B:54:0x014c, B:335:0x063f, B:338:0x0681, B:340:0x068b, B:342:0x069c, B:345:0x06af, B:349:0x06b7, B:353:0x06d2), top: B:387:0x0008, inners: #0, #4, #5, #8, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x04c8  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x04d2  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x04e6 A[Catch: IOException -> 0x06d8, XmlPullParserException -> 0x06e1, TryCatch #14 {IOException -> 0x06d8, XmlPullParserException -> 0x06e1, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x0068, B:11:0x0077, B:14:0x0081, B:16:0x0089, B:18:0x0090, B:20:0x009a, B:24:0x00ab, B:26:0x00c4, B:28:0x00d0, B:29:0x00d4, B:31:0x00e0, B:32:0x00e4, B:55:0x0156, B:67:0x01a9, B:70:0x01bf, B:72:0x01c5, B:74:0x01cd, B:76:0x01d5, B:78:0x01dd, B:80:0x01e5, B:82:0x01ed, B:84:0x01f3, B:86:0x01fb, B:88:0x0203, B:90:0x0209, B:92:0x020f, B:94:0x0217, B:96:0x021f, B:99:0x0228, B:352:0x06be, B:100:0x024e, B:102:0x0254, B:104:0x025d, B:106:0x026c, B:108:0x0277, B:110:0x0289, B:112:0x028d, B:235:0x04eb, B:113:0x0291, B:116:0x029b, B:118:0x02a1, B:120:0x02ac, B:122:0x02b2, B:123:0x02b9, B:126:0x02c3, B:234:0x04e6, B:130:0x02ce, B:132:0x02d6, B:134:0x02dc, B:136:0x02e4, B:138:0x02e8, B:141:0x02fd, B:155:0x0374, B:157:0x037e, B:159:0x0384, B:161:0x038c, B:163:0x0390, B:166:0x03a5, B:180:0x0438, B:182:0x0440, B:203:0x0487, B:205:0x048f, B:232:0x04d9, B:168:0x03c6, B:169:0x03d5, B:172:0x03dd, B:175:0x03ed, B:177:0x0414, B:178:0x0423, B:143:0x0319, B:144:0x0323, B:147:0x032d, B:150:0x0338, B:152:0x035a, B:153:0x0365, B:240:0x04fd, B:243:0x051b, B:290:0x05ac, B:277:0x0578, B:280:0x0581, B:331:0x061f, B:281:0x0586, B:284:0x0590, B:287:0x059b, B:288:0x05a1, B:289:0x05a7, B:296:0x05ba, B:300:0x05c4, B:304:0x05cd, B:314:0x05e1, B:321:0x05f3, B:323:0x0606, B:325:0x060b, B:317:0x05e8, B:58:0x0161, B:60:0x016d, B:63:0x0178, B:65:0x0197, B:36:0x00fb, B:38:0x0107, B:41:0x0113, B:43:0x0121, B:50:0x013c, B:54:0x014c, B:335:0x063f, B:338:0x0681, B:340:0x068b, B:342:0x069c, B:345:0x06af, B:349:0x06b7, B:353:0x06d2), top: B:387:0x0008, inners: #0, #4, #5, #8, #10 }] */
    /* JADX WARN: Removed duplicated region for block: B:238:0x04f5 A[LOOP:1: B:102:0x0254->B:238:0x04f5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x04f1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0161 A[Catch: IOException -> 0x06d8, XmlPullParserException -> 0x06e1, TryCatch #14 {IOException -> 0x06d8, XmlPullParserException -> 0x06e1, blocks: (B:3:0x0008, B:6:0x005c, B:8:0x0068, B:11:0x0077, B:14:0x0081, B:16:0x0089, B:18:0x0090, B:20:0x009a, B:24:0x00ab, B:26:0x00c4, B:28:0x00d0, B:29:0x00d4, B:31:0x00e0, B:32:0x00e4, B:55:0x0156, B:67:0x01a9, B:70:0x01bf, B:72:0x01c5, B:74:0x01cd, B:76:0x01d5, B:78:0x01dd, B:80:0x01e5, B:82:0x01ed, B:84:0x01f3, B:86:0x01fb, B:88:0x0203, B:90:0x0209, B:92:0x020f, B:94:0x0217, B:96:0x021f, B:99:0x0228, B:352:0x06be, B:100:0x024e, B:102:0x0254, B:104:0x025d, B:106:0x026c, B:108:0x0277, B:110:0x0289, B:112:0x028d, B:235:0x04eb, B:113:0x0291, B:116:0x029b, B:118:0x02a1, B:120:0x02ac, B:122:0x02b2, B:123:0x02b9, B:126:0x02c3, B:234:0x04e6, B:130:0x02ce, B:132:0x02d6, B:134:0x02dc, B:136:0x02e4, B:138:0x02e8, B:141:0x02fd, B:155:0x0374, B:157:0x037e, B:159:0x0384, B:161:0x038c, B:163:0x0390, B:166:0x03a5, B:180:0x0438, B:182:0x0440, B:203:0x0487, B:205:0x048f, B:232:0x04d9, B:168:0x03c6, B:169:0x03d5, B:172:0x03dd, B:175:0x03ed, B:177:0x0414, B:178:0x0423, B:143:0x0319, B:144:0x0323, B:147:0x032d, B:150:0x0338, B:152:0x035a, B:153:0x0365, B:240:0x04fd, B:243:0x051b, B:290:0x05ac, B:277:0x0578, B:280:0x0581, B:331:0x061f, B:281:0x0586, B:284:0x0590, B:287:0x059b, B:288:0x05a1, B:289:0x05a7, B:296:0x05ba, B:300:0x05c4, B:304:0x05cd, B:314:0x05e1, B:321:0x05f3, B:323:0x0606, B:325:0x060b, B:317:0x05e8, B:58:0x0161, B:60:0x016d, B:63:0x0178, B:65:0x0197, B:36:0x00fb, B:38:0x0107, B:41:0x0113, B:43:0x0121, B:50:0x013c, B:54:0x014c, B:335:0x063f, B:338:0x0681, B:340:0x068b, B:342:0x069c, B:345:0x06af, B:349:0x06b7, B:353:0x06d2), top: B:387:0x0008, inners: #0, #4, #5, #8, #10 }] */
    @Override // defpackage.nvn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final nva a(byte[] bArr, int i, int i2) throws XmlPullParserException, NumberFormatException, IOException, nvc {
        String str;
        String str2;
        String str3;
        ArrayDeque arrayDeque;
        nwy nwyVar;
        nxe nxeVar;
        int i3;
        nxe nxeVar2;
        int i4;
        int i5;
        nwx nwxVar;
        long j;
        nwx nwxVar2;
        char c2;
        ArrayDeque arrayDeque2;
        float f2;
        float f3;
        float f4;
        String str4;
        float f5;
        float f6;
        int i6;
        float f7;
        String strA;
        nxb nxbVar;
        char c3;
        char c4;
        String strA2;
        nxd nxdVar;
        String strA3;
        nxd nxdVar2;
        String strA4;
        float f8;
        int i7;
        int i8;
        boolean z;
        String strA5;
        String str5 = "";
        String str6 = "\n";
        String str7 = "http://www.w3.org/ns/ttml#parameter";
        try {
            XmlPullParser xmlPullParserNewPullParser = this.i.newPullParser();
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            HashMap map3 = new HashMap();
            map2.put("", new nxb("", -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, Integer.MIN_VALUE, -3.4028235E38f, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f, Integer.MIN_VALUE));
            xmlPullParserNewPullParser.setInput(new ByteArrayInputStream(bArr, i, i2), null);
            ArrayDeque arrayDeque3 = new ArrayDeque();
            int eventType = xmlPullParserNewPullParser.getEventType();
            nwy nwyVar2 = h;
            nxe nxeVar3 = null;
            nwz nwzVar = null;
            nwy nwyVar3 = nwyVar2;
            int i9 = 0;
            int i10 = 15;
            while (eventType != 1) {
                nwx nwxVar3 = (nwx) arrayDeque3.peek();
                if (i9 == 0) {
                    String name = xmlPullParserNewPullParser.getName();
                    str = str5;
                    if (eventType == 2) {
                        if ("tt".equals(name)) {
                            String attributeValue = xmlPullParserNewPullParser.getAttributeValue(str7, "frameRate");
                            int i11 = attributeValue != null ? Integer.parseInt(attributeValue) : 30;
                            nxeVar2 = nxeVar3;
                            String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue(str7, "frameRateMultiplier");
                            if (attributeValue2 != null) {
                                i4 = i9;
                                mee.b(mgb.ah(attributeValue2, " ").length == 2, "frameRateMultiplier doesn't have 2 parts");
                                f8 = Integer.parseInt(r14[0]) / Integer.parseInt(r14[1]);
                            } else {
                                i4 = i9;
                                f8 = 1.0f;
                            }
                            int i12 = nwyVar2.b;
                            float f9 = f8;
                            String attributeValue3 = xmlPullParserNewPullParser.getAttributeValue(str7, "subFrameRate");
                            if (attributeValue3 != null) {
                                i12 = Integer.parseInt(attributeValue3);
                            }
                            int i13 = nwyVar2.c;
                            nwyVar = nwyVar2;
                            String attributeValue4 = xmlPullParserNewPullParser.getAttributeValue(str7, "tickRate");
                            if (attributeValue4 != null) {
                                i13 = Integer.parseInt(attributeValue4);
                            }
                            nwy nwyVar4 = new nwy(i11 * f9, i12, i13);
                            String attributeValue5 = xmlPullParserNewPullParser.getAttributeValue(str7, "cellResolution");
                            if (attributeValue5 == null) {
                                str3 = str7;
                                nwyVar3 = nwyVar4;
                                i10 = 15;
                                strA5 = mgc.a(xmlPullParserNewPullParser, "extent");
                                if (strA5 != null) {
                                    nwzVar = null;
                                } else {
                                    Matcher matcher = f.matcher(strA5);
                                    if (matcher.matches()) {
                                        try {
                                            String strGroup = matcher.group(1);
                                            mee.f(strGroup);
                                            int i14 = Integer.parseInt(strGroup);
                                            String strGroup2 = matcher.group(2);
                                            mee.f(strGroup2);
                                            nwzVar = new nwz(i14, Integer.parseInt(strGroup2));
                                        } catch (NumberFormatException unused) {
                                            mff.f("TtmlParser", "Ignoring malformed tts extent: ".concat(strA5));
                                        }
                                    } else {
                                        mff.f("TtmlParser", "Ignoring non-pixel tts extent: ".concat(strA5));
                                    }
                                    nwzVar = null;
                                }
                            } else {
                                Matcher matcher2 = g.matcher(attributeValue5);
                                if (matcher2.matches()) {
                                    try {
                                        String strGroup3 = matcher2.group(1);
                                        mee.f(strGroup3);
                                        i7 = Integer.parseInt(strGroup3);
                                        str3 = str7;
                                    } catch (NumberFormatException unused2) {
                                        str3 = str7;
                                    }
                                    try {
                                        String strGroup4 = matcher2.group(2);
                                        mee.f(strGroup4);
                                        i8 = Integer.parseInt(strGroup4);
                                    } catch (NumberFormatException unused3) {
                                        nwyVar3 = nwyVar4;
                                        mff.f("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                        i10 = 15;
                                        strA5 = mgc.a(xmlPullParserNewPullParser, "extent");
                                        if (strA5 != null) {
                                        }
                                        xmlPullParserNewPullParser.next();
                                        eventType = xmlPullParserNewPullParser.getEventType();
                                        arrayDeque3 = arrayDeque;
                                        str6 = str2;
                                        str5 = str;
                                        nwyVar2 = nwyVar;
                                        str7 = str3;
                                    }
                                    if (i7 == 0) {
                                        z = false;
                                    } else if (i8 != 0) {
                                        nwyVar3 = nwyVar4;
                                        z = true;
                                        mee.b(z, a.s(i8, i7, "Invalid cell resolution ", " "));
                                        i10 = i8;
                                        strA5 = mgc.a(xmlPullParserNewPullParser, "extent");
                                        if (strA5 != null) {
                                        }
                                    } else {
                                        i8 = 0;
                                        z = false;
                                    }
                                    nwyVar3 = nwyVar4;
                                    mee.b(z, a.s(i8, i7, "Invalid cell resolution ", " "));
                                    i10 = i8;
                                    strA5 = mgc.a(xmlPullParserNewPullParser, "extent");
                                    if (strA5 != null) {
                                    }
                                } else {
                                    mff.f("TtmlParser", "Ignoring malformed cell resolution: ".concat(attributeValue5));
                                    str3 = str7;
                                    nwyVar3 = nwyVar4;
                                    i10 = 15;
                                    strA5 = mgc.a(xmlPullParserNewPullParser, "extent");
                                    if (strA5 != null) {
                                    }
                                }
                            }
                            xmlPullParserNewPullParser.next();
                            eventType = xmlPullParserNewPullParser.getEventType();
                            arrayDeque3 = arrayDeque;
                            str6 = str2;
                            str5 = str;
                            nwyVar2 = nwyVar;
                            str7 = str3;
                        } else {
                            str3 = str7;
                            nwyVar = nwyVar2;
                            nxeVar2 = nxeVar3;
                            i4 = i9;
                        }
                        nwy nwyVar5 = nwyVar3;
                        int i15 = i10;
                        nwz nwzVar2 = nwzVar;
                        String str8 = "metadata";
                        String str9 = str6;
                        if (name.equals("tt") || name.equals("head") || name.equals("body") || name.equals("div") || name.equals("p") || name.equals("span") || name.equals("br") || name.equals("style") || name.equals("styling") || name.equals("layout") || name.equals("region") || name.equals("metadata") || name.equals("image") || name.equals(GroupManagementRequest.DATA_TAG) || name.equals("information")) {
                            if ("head".equals(name)) {
                                while (true) {
                                    xmlPullParserNewPullParser.next();
                                    if (mgc.c(xmlPullParserNewPullParser, "style")) {
                                        String strA6 = mgc.a(xmlPullParserNewPullParser, "style");
                                        nxd nxdVarG = g(xmlPullParserNewPullParser, new nxd());
                                        if (strA6 != null) {
                                            String[] strArrH = h(strA6);
                                            int length = strArrH.length;
                                            arrayDeque2 = arrayDeque3;
                                            int i16 = 0;
                                            while (i16 < length) {
                                                int i17 = i16;
                                                nxdVarG.d((nxd) map.get(strArrH[i17]));
                                                i16 = i17 + 1;
                                            }
                                        } else {
                                            arrayDeque2 = arrayDeque3;
                                        }
                                        String str10 = nxdVarG.l;
                                        if (str10 != null) {
                                            map.put(str10, nxdVarG);
                                        }
                                    } else {
                                        arrayDeque2 = arrayDeque3;
                                        if (mgc.c(xmlPullParserNewPullParser, "region")) {
                                            String strA7 = mgc.a(xmlPullParserNewPullParser, "id");
                                            if (strA7 != null) {
                                                String strA8 = mgc.a(xmlPullParserNewPullParser, "origin");
                                                if (strA8 == null && (strA3 = mgc.a(xmlPullParserNewPullParser, "style")) != null && (nxdVar2 = (nxd) map.get(strA3)) != null) {
                                                    strA8 = nxdVar2.t;
                                                }
                                                if (strA8 != null) {
                                                    Matcher matcher3 = b.matcher(strA8);
                                                    Matcher matcher4 = f.matcher(strA8);
                                                    if (matcher3.matches()) {
                                                        f2 = 100.0f;
                                                        try {
                                                            String strGroup5 = matcher3.group(1);
                                                            mee.f(strGroup5);
                                                            f4 = Float.parseFloat(strGroup5) / 100.0f;
                                                            String strGroup6 = matcher3.group(2);
                                                            mee.f(strGroup6);
                                                            f3 = Float.parseFloat(strGroup6) / 100.0f;
                                                        } catch (NumberFormatException unused4) {
                                                            mff.f("TtmlParser", "Ignoring region with malformed origin: ".concat(strA8));
                                                        }
                                                    } else {
                                                        f2 = 100.0f;
                                                        if (!matcher4.matches()) {
                                                            mff.f("TtmlParser", "Ignoring region with unsupported origin: ".concat(strA8));
                                                        } else if (nwzVar2 == null) {
                                                            mff.f("TtmlParser", "Ignoring region with missing tts:extent: ".concat(strA8));
                                                        } else {
                                                            try {
                                                                String strGroup7 = matcher4.group(1);
                                                                mee.f(strGroup7);
                                                                int i18 = Integer.parseInt(strGroup7);
                                                                String strGroup8 = matcher4.group(2);
                                                                mee.f(strGroup8);
                                                                f4 = i18 / nwzVar2.a;
                                                                f3 = Integer.parseInt(strGroup8) / nwzVar2.b;
                                                            } catch (NumberFormatException unused5) {
                                                                mff.f("TtmlParser", "Ignoring region with malformed origin: ".concat(strA8));
                                                            }
                                                        }
                                                        str4 = str8;
                                                        nxbVar = null;
                                                        if (nxbVar != null) {
                                                            map2.put(nxbVar.a, nxbVar);
                                                        }
                                                        if (mgc.b(xmlPullParserNewPullParser, "head")) {
                                                            str8 = str4;
                                                            arrayDeque3 = arrayDeque2;
                                                        } else {
                                                            arrayDeque = arrayDeque2;
                                                        }
                                                    }
                                                } else {
                                                    f2 = 100.0f;
                                                    f3 = 0.0f;
                                                    f4 = 0.0f;
                                                }
                                                float f10 = f4;
                                                String strA9 = mgc.a(xmlPullParserNewPullParser, "extent");
                                                if (strA9 == null && (strA2 = mgc.a(xmlPullParserNewPullParser, "style")) != null && (nxdVar = (nxd) map.get(strA2)) != null) {
                                                    strA9 = nxdVar.u;
                                                }
                                                if (strA9 != null) {
                                                    Matcher matcher5 = b.matcher(strA9);
                                                    str4 = str8;
                                                    Matcher matcher6 = f.matcher(strA9);
                                                    if (matcher5.matches()) {
                                                        try {
                                                            String strGroup9 = matcher5.group(1);
                                                            mee.f(strGroup9);
                                                            float f11 = Float.parseFloat(strGroup9) / f2;
                                                            String strGroup10 = matcher5.group(2);
                                                            mee.f(strGroup10);
                                                            f6 = Float.parseFloat(strGroup10) / f2;
                                                            f5 = f11;
                                                        } catch (NumberFormatException unused6) {
                                                            mff.f("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strA8)));
                                                        }
                                                    } else {
                                                        if (!matcher6.matches()) {
                                                            mff.f("TtmlParser", "Ignoring region with unsupported extent: ".concat(String.valueOf(strA8)));
                                                        } else if (nwzVar2 == null) {
                                                            mff.f("TtmlParser", "Ignoring region with missing tts:extent: ".concat(String.valueOf(strA8)));
                                                        } else {
                                                            try {
                                                                String strGroup11 = matcher6.group(1);
                                                                mee.f(strGroup11);
                                                                int i19 = Integer.parseInt(strGroup11);
                                                                String strGroup12 = matcher6.group(2);
                                                                mee.f(strGroup12);
                                                                float f12 = i19 / nwzVar2.a;
                                                                f6 = Integer.parseInt(strGroup12) / nwzVar2.b;
                                                                f5 = f12;
                                                            } catch (NumberFormatException unused7) {
                                                                mff.f("TtmlParser", "Ignoring region with malformed extent: ".concat(String.valueOf(strA8)));
                                                            }
                                                        }
                                                        nxbVar = null;
                                                    }
                                                    if (nxbVar != null) {
                                                    }
                                                    if (mgc.b(xmlPullParserNewPullParser, "head")) {
                                                    }
                                                } else {
                                                    str4 = str8;
                                                    f5 = 1.0f;
                                                    f6 = 1.0f;
                                                }
                                                String strA10 = mgc.a(xmlPullParserNewPullParser, "displayAlign");
                                                if (strA10 != null) {
                                                    String strC = ejuf.c(strA10);
                                                    int iHashCode = strC.hashCode();
                                                    if (iHashCode != -1364013995) {
                                                        c4 = (iHashCode == 92734940 && strC.equals("after")) ? (char) 1 : (char) 65535;
                                                        if (c4 != 0) {
                                                            f7 = f3 + (f6 / 2.0f);
                                                            i6 = 1;
                                                        } else if (c4 != 1) {
                                                            i6 = 0;
                                                            f7 = f3;
                                                        } else {
                                                            f7 = f3 + f6;
                                                            i6 = 2;
                                                        }
                                                        float f13 = 1.0f / i15;
                                                        strA = mgc.a(xmlPullParserNewPullParser, "writingMode");
                                                        if (strA == null) {
                                                            String strC2 = ejuf.c(strA);
                                                            int iHashCode2 = strC2.hashCode();
                                                            if (iHashCode2 == 3694) {
                                                                if (strC2.equals("tb")) {
                                                                    c3 = 0;
                                                                }
                                                                if (c3 == 0) {
                                                                }
                                                            } else if (iHashCode2 != 3553396) {
                                                                c3 = (iHashCode2 == 3553576 && strC2.equals("tbrl")) ? (char) 2 : (char) 65535;
                                                                int i20 = (c3 == 0 || c3 == 1) ? 2 : c3 != 2 ? Integer.MIN_VALUE : 1;
                                                                nxbVar = new nxb(strA7, f10, f7, 0, i6, f5, f6, 1, f13, i20);
                                                                if (nxbVar != null) {
                                                                }
                                                                if (mgc.b(xmlPullParserNewPullParser, "head")) {
                                                                }
                                                            } else {
                                                                if (strC2.equals("tblr")) {
                                                                    c3 = 1;
                                                                }
                                                                if (c3 == 0) {
                                                                    nxbVar = new nxb(strA7, f10, f7, 0, i6, f5, f6, 1, f13, i20);
                                                                    if (nxbVar != null) {
                                                                    }
                                                                    if (mgc.b(xmlPullParserNewPullParser, "head")) {
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    } else {
                                                        if (strC.equals("center")) {
                                                            c4 = 0;
                                                        }
                                                        if (c4 != 0) {
                                                        }
                                                        float f132 = 1.0f / i15;
                                                        strA = mgc.a(xmlPullParserNewPullParser, "writingMode");
                                                        if (strA == null) {
                                                        }
                                                    }
                                                }
                                            } else {
                                                str4 = str8;
                                                nxbVar = null;
                                                if (nxbVar != null) {
                                                }
                                                if (mgc.b(xmlPullParserNewPullParser, "head")) {
                                                }
                                            }
                                        } else if (mgc.c(xmlPullParserNewPullParser, str8)) {
                                            do {
                                                xmlPullParserNewPullParser.next();
                                                if (mgc.c(xmlPullParserNewPullParser, "image") && (strA4 = mgc.a(xmlPullParserNewPullParser, "id")) != null) {
                                                    map3.put(strA4, xmlPullParserNewPullParser.nextText());
                                                }
                                            } while (!mgc.b(xmlPullParserNewPullParser, str8));
                                        }
                                    }
                                    str4 = str8;
                                    if (mgc.b(xmlPullParserNewPullParser, "head")) {
                                    }
                                }
                            } else {
                                ArrayDeque arrayDeque4 = arrayDeque3;
                                try {
                                    int attributeCount = xmlPullParserNewPullParser.getAttributeCount();
                                    nxd nxdVarG2 = g(xmlPullParserNewPullParser, null);
                                    long j2 = -9223372036854775807L;
                                    int i21 = 0;
                                    String[] strArr = null;
                                    String strSubstring = null;
                                    long jD = -9223372036854775807L;
                                    long jD2 = -9223372036854775807L;
                                    long jD3 = -9223372036854775807L;
                                    String str11 = str;
                                    while (i21 < attributeCount) {
                                        try {
                                            String attributeName = xmlPullParserNewPullParser.getAttributeName(i21);
                                            String attributeValue6 = xmlPullParserNewPullParser.getAttributeValue(i21);
                                            switch (attributeName.hashCode()) {
                                                case -934795532:
                                                    if (!attributeName.equals("region")) {
                                                        c2 = 65535;
                                                        break;
                                                    } else {
                                                        c2 = 4;
                                                        break;
                                                    }
                                                case 99841:
                                                    if (attributeName.equals("dur")) {
                                                        c2 = 2;
                                                        break;
                                                    }
                                                    break;
                                                case 100571:
                                                    if (attributeName.equals(ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_END_TIME)) {
                                                        c2 = 1;
                                                        break;
                                                    }
                                                    break;
                                                case 93616297:
                                                    if (attributeName.equals("begin")) {
                                                        c2 = 0;
                                                        break;
                                                    }
                                                    break;
                                                case 109780401:
                                                    if (attributeName.equals("style")) {
                                                        c2 = 3;
                                                        break;
                                                    }
                                                    break;
                                                case 1292595405:
                                                    if (attributeName.equals("backgroundImage")) {
                                                        c2 = 5;
                                                        break;
                                                    }
                                                    break;
                                            }
                                            if (c2 == 0) {
                                                jD2 = d(attributeValue6, nwyVar5);
                                            } else if (c2 == 1) {
                                                jD = d(attributeValue6, nwyVar5);
                                            } else if (c2 == 2) {
                                                jD3 = d(attributeValue6, nwyVar5);
                                            } else if (c2 == 3) {
                                                String[] strArrH2 = h(attributeValue6);
                                                if (strArrH2.length > 0) {
                                                    strArr = strArrH2;
                                                }
                                            } else if (c2 != 4) {
                                                if (c2 == 5 && attributeValue6.startsWith("#")) {
                                                    i5 = 1;
                                                    try {
                                                        strSubstring = attributeValue6.substring(1);
                                                    } catch (nvc e2) {
                                                        e = e2;
                                                        arrayDeque = arrayDeque4;
                                                        mff.g("TtmlParser", "Suppressing parser error", e);
                                                        nwyVar3 = nwyVar5;
                                                        i10 = i15;
                                                        i9 = i5;
                                                        nwzVar = nwzVar2;
                                                        nxeVar3 = nxeVar2;
                                                        str2 = str9;
                                                        xmlPullParserNewPullParser.next();
                                                        eventType = xmlPullParserNewPullParser.getEventType();
                                                        arrayDeque3 = arrayDeque;
                                                        str6 = str2;
                                                        str5 = str;
                                                        nwyVar2 = nwyVar;
                                                        str7 = str3;
                                                    }
                                                }
                                            } else if (map2.containsKey(attributeValue6)) {
                                                str11 = attributeValue6;
                                            }
                                            i21++;
                                            i5 = 0;
                                        } catch (nvc e3) {
                                            e = e3;
                                            i5 = 1;
                                        }
                                    }
                                    i5 = 1;
                                    if (nwxVar3 != null) {
                                        long j3 = nwxVar3.d;
                                        if (j3 == -9223372036854775807L) {
                                            nwxVar = nwxVar3;
                                        } else {
                                            jD2 = jD2 != -9223372036854775807L ? jD2 + j3 : -9223372036854775807L;
                                            if (jD != -9223372036854775807L) {
                                                jD += j3;
                                                nwxVar = nwxVar3;
                                            } else {
                                                nwxVar = nwxVar3;
                                                jD = -9223372036854775807L;
                                            }
                                        }
                                    } else {
                                        nwxVar = null;
                                    }
                                    if (jD == -9223372036854775807L) {
                                        if (jD3 != -9223372036854775807L) {
                                            j2 = jD2 + jD3;
                                        } else if (nwxVar != null) {
                                            long j4 = nwxVar.e;
                                            if (j4 != -9223372036854775807L) {
                                                j = j4;
                                            }
                                        }
                                        j = j2;
                                    } else {
                                        j = jD;
                                    }
                                    nwxVar2 = new nwx(xmlPullParserNewPullParser.getName(), null, jD2, j, nxdVarG2, strArr, str11, strSubstring, nwxVar);
                                    arrayDeque = arrayDeque4;
                                } catch (nvc e4) {
                                    e = e4;
                                    arrayDeque = arrayDeque4;
                                    i5 = 1;
                                }
                                try {
                                    arrayDeque.push(nwxVar2);
                                    if (nwxVar3 != null) {
                                        nwxVar3.c(nwxVar2);
                                    }
                                } catch (nvc e5) {
                                    e = e5;
                                    mff.g("TtmlParser", "Suppressing parser error", e);
                                    nwyVar3 = nwyVar5;
                                    i10 = i15;
                                    i9 = i5;
                                    nwzVar = nwzVar2;
                                    nxeVar3 = nxeVar2;
                                    str2 = str9;
                                    xmlPullParserNewPullParser.next();
                                    eventType = xmlPullParserNewPullParser.getEventType();
                                    arrayDeque3 = arrayDeque;
                                    str6 = str2;
                                    str5 = str;
                                    nwyVar2 = nwyVar;
                                    str7 = str3;
                                }
                            }
                            nwyVar3 = nwyVar5;
                            i10 = i15;
                            nwzVar = nwzVar2;
                            nxeVar3 = nxeVar2;
                            i9 = i4;
                            str2 = str9;
                        } else {
                            mff.e("TtmlParser", "Ignoring unsupported tag: " + xmlPullParserNewPullParser.getName());
                            nwyVar3 = nwyVar5;
                            i10 = i15;
                            arrayDeque = arrayDeque3;
                            nwzVar = nwzVar2;
                            nxeVar3 = nxeVar2;
                            str2 = str9;
                            i9 = 1;
                        }
                        xmlPullParserNewPullParser.next();
                        eventType = xmlPullParserNewPullParser.getEventType();
                        arrayDeque3 = arrayDeque;
                        str6 = str2;
                        str5 = str;
                        nwyVar2 = nwyVar;
                        str7 = str3;
                    } else {
                        String str12 = str6;
                        str3 = str7;
                        arrayDeque = arrayDeque3;
                        nwyVar = nwyVar2;
                        nxeVar = nxeVar3;
                        i3 = i9;
                        if (eventType == 4) {
                            mee.f(nwxVar3);
                            str2 = str12;
                            nwxVar3.c(new nwx(null, xmlPullParserNewPullParser.getText().replaceAll(VCardBuilder.VCARD_END_OF_LINE, str2).replaceAll(" *\n *", str2).replaceAll(str2, " ").replaceAll("[ \t\\x0B\f\r]+", " "), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null));
                        } else {
                            str2 = str12;
                            if (eventType == 3) {
                                if (xmlPullParserNewPullParser.getName().equals("tt")) {
                                    nwx nwxVar4 = (nwx) arrayDeque.peek();
                                    mee.f(nwxVar4);
                                    nxeVar3 = new nxe(nwxVar4, map, map2, map3);
                                } else {
                                    nxeVar3 = nxeVar;
                                }
                                arrayDeque.pop();
                            }
                        }
                        nxeVar3 = nxeVar;
                    }
                } else {
                    str = str5;
                    str2 = str6;
                    str3 = str7;
                    arrayDeque = arrayDeque3;
                    nwyVar = nwyVar2;
                    nxeVar = nxeVar3;
                    i3 = i9;
                    if (eventType == 2) {
                        i9 = i3 + 1;
                    } else {
                        if (eventType == 3) {
                            i9 = i3 - 1;
                        }
                        nxeVar3 = nxeVar;
                    }
                    nxeVar3 = nxeVar;
                    xmlPullParserNewPullParser.next();
                    eventType = xmlPullParserNewPullParser.getEventType();
                    arrayDeque3 = arrayDeque;
                    str6 = str2;
                    str5 = str;
                    nwyVar2 = nwyVar;
                    str7 = str3;
                }
                i9 = i3;
                xmlPullParserNewPullParser.next();
                eventType = xmlPullParserNewPullParser.getEventType();
                arrayDeque3 = arrayDeque;
                str6 = str2;
                str5 = str;
                nwyVar2 = nwyVar;
                str7 = str3;
            }
            nxe nxeVar4 = nxeVar3;
            mee.f(nxeVar4);
            return nxeVar4;
        } catch (IOException e6) {
            throw new IllegalStateException("Unexpected error when reading input.", e6);
        } catch (XmlPullParserException e7) {
            throw new IllegalStateException("Unable to decode source", e7);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.nvn
    public final void b(byte[] bArr, int i, int i2, nvm nvmVar, meo meoVar) {
        nux.a(a(bArr, i, i2), nvmVar, meoVar);
    }

    @Override // defpackage.nvn
    public final /* synthetic */ void c() {
    }
}
