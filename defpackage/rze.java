package defpackage;

import android.graphics.Matrix;
import android.util.Log;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import com.sun.jna.Function;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.zip.GZIPInputStream;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.parsers.SAXParserFactory;
import org.xml.sax.Attributes;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;
import org.xml.sax.XMLReader;
import org.xml.sax.ext.DefaultHandler2;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rze extends DefaultHandler2 {
    private int d;
    private ryk a = null;
    private rxo b = null;
    private boolean c = false;
    private boolean e = false;
    private rzc f = null;
    private StringBuilder g = null;
    private boolean h = false;
    private StringBuilder i = null;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void A(rxq rxqVar, Attributes attributes) throws SAXException {
        for (int i = 0; i < attributes.getLength(); i++) {
            String qName = attributes.getQName(i);
            if (qName.equals("id") || qName.equals("xml:id")) {
                rxqVar.o = attributes.getValue(i).trim();
                return;
            }
            if (qName.equals("xml:space")) {
                String strTrim = attributes.getValue(i).trim();
                if ("default".equals(strTrim)) {
                    rxqVar.p = Boolean.FALSE;
                    return;
                } else {
                    if (!"preserve".equals(strTrim)) {
                        throw new SAXException("Invalid value for \"xml:space\" attribute: ".concat(String.valueOf(strTrim)));
                    }
                    rxqVar.p = Boolean.TRUE;
                    return;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void B(rxe rxeVar, Attributes attributes, String str) throws SAXException {
        for (int i = 0; i < attributes.getLength(); i++) {
            if (rzb.a(attributes.getLocalName(i)) == rzb.points) {
                rzd rzdVar = new rzd(attributes.getValue(i));
                ArrayList arrayList = new ArrayList();
                rzdVar.l();
                while (!rzdVar.o()) {
                    float fC = rzdVar.c();
                    if (Float.isNaN(fC)) {
                        throw new SAXException(a.a(str, "Invalid <", "> points attribute. Non-coordinate content found in list."));
                    }
                    rzdVar.q();
                    float fC2 = rzdVar.c();
                    if (Float.isNaN(fC2)) {
                        throw new SAXException(a.a(str, "Invalid <", "> points attribute. There should be an even number of coordinates."));
                    }
                    rzdVar.q();
                    arrayList.add(Float.valueOf(fC));
                    arrayList.add(Float.valueOf(fC2));
                }
                rxeVar.a = new float[arrayList.size()];
                int size = arrayList.size();
                int i2 = 0;
                int i3 = 0;
                while (i2 < size) {
                    rxeVar.a[i3] = ((Float) arrayList.get(i2)).floatValue();
                    i2++;
                    i3++;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void C(rxq rxqVar, Attributes attributes) throws SAXException {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            if (strTrim.length() != 0) {
                int iOrdinal = rzb.a(attributes.getLocalName(i)).ordinal();
                if (iOrdinal == 0) {
                    rvw rvwVar = new rvw(strTrim);
                    ArrayList arrayList = null;
                    while (!rvwVar.o()) {
                        String strA = rvwVar.a();
                        if (strA == null) {
                            throw new SAXException("Invalid value for \"class\" attribute: ".concat(String.valueOf(strTrim)));
                        }
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                        }
                        arrayList.add(strA);
                        rvwVar.l();
                    }
                    rxqVar.s = arrayList;
                } else if (iOrdinal != 72) {
                    if (rxqVar.q == null) {
                        rxqVar.q = new rxj();
                    }
                    c(rxqVar.q, attributes.getLocalName(i), attributes.getValue(i).trim());
                } else {
                    rzd rzdVar = new rzd(strTrim.replaceAll("/\\*.*?\\*/", ""));
                    while (true) {
                        String strK = rzdVar.k(':');
                        rzdVar.l();
                        if (rzdVar.m(':')) {
                            rzdVar.l();
                            String strK2 = rzdVar.k(';');
                            if (strK2 != null) {
                                rzdVar.l();
                                if (rzdVar.o() || rzdVar.m(';')) {
                                    if (rxqVar.r == null) {
                                        rxqVar.r = new rxj();
                                    }
                                    c(rxqVar.r, strK, strK2);
                                    rzdVar.l();
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void D(ryf ryfVar, Attributes attributes) {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iOrdinal = rzb.a(attributes.getLocalName(i)).ordinal();
            if (iOrdinal == 9) {
                ryfVar.d = n(strTrim);
            } else if (iOrdinal == 10) {
                ryfVar.e = n(strTrim);
            } else if (iOrdinal == 82) {
                ryfVar.b = n(strTrim);
            } else if (iOrdinal == 83) {
                ryfVar.c = n(strTrim);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void E(rxw rxwVar, Attributes attributes) throws SAXException {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iOrdinal = rzb.a(attributes.getLocalName(i)).ordinal();
            if (iOrdinal == 48) {
                w(rxwVar, strTrim);
            } else if (iOrdinal != 80) {
                continue;
            } else {
                rzd rzdVar = new rzd(strTrim);
                rzdVar.l();
                float fC = rzdVar.c();
                rzdVar.q();
                float fC2 = rzdVar.c();
                rzdVar.q();
                float fC3 = rzdVar.c();
                rzdVar.q();
                float fC4 = rzdVar.c();
                if (Float.isNaN(fC) || Float.isNaN(fC2) || Float.isNaN(fC3) || Float.isNaN(fC4)) {
                    throw new SAXException("Invalid viewBox definition - should have four numbers");
                }
                if (fC3 < 0.0f) {
                    throw new SAXException("Invalid viewBox. width cannot be negative");
                }
                if (fC4 < 0.0f) {
                    throw new SAXException("Invalid viewBox. height cannot be negative");
                }
                rxwVar.w = new rwh(fC, fC2, fC3, fC4);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static float F(String str, int i) throws SAXException {
        float fA = new rwe().a(str, 0, i);
        if (Float.isNaN(fA)) {
            throw new SAXException("Invalid float value: ".concat(String.valueOf(str)));
        }
        return fA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final Matrix G(String str) throws SAXException {
        Matrix matrix = new Matrix();
        rzd rzdVar = new rzd(str);
        rzdVar.l();
        while (!rzdVar.o()) {
            String strSubstring = null;
            if (!rzdVar.o()) {
                int i = rzdVar.b;
                String str2 = rzdVar.a;
                int iCharAt = str2.charAt(i);
                while (true) {
                    if ((iCharAt < 97 || iCharAt > 122) && (iCharAt < 65 || iCharAt > 90)) {
                        break;
                    }
                    iCharAt = rzdVar.e();
                }
                int i2 = rzdVar.b;
                while (rzd.s(iCharAt)) {
                    iCharAt = rzdVar.e();
                }
                if (iCharAt == 40) {
                    rzdVar.b++;
                    strSubstring = str2.substring(i, i2);
                } else {
                    rzdVar.b = i;
                }
            }
            if (strSubstring == null) {
                throw new SAXException("Bad transform function encountered in transform list: ".concat(String.valueOf(str)));
            }
            if (strSubstring.equals("matrix")) {
                rzdVar.l();
                float fC = rzdVar.c();
                rzdVar.q();
                float fC2 = rzdVar.c();
                rzdVar.q();
                float fC3 = rzdVar.c();
                rzdVar.q();
                float fC4 = rzdVar.c();
                rzdVar.q();
                float fC5 = rzdVar.c();
                rzdVar.q();
                float fC6 = rzdVar.c();
                rzdVar.l();
                if (Float.isNaN(fC6) || !rzdVar.m(')')) {
                    throw new SAXException("Invalid transform list: ".concat(String.valueOf(str)));
                }
                Matrix matrix2 = new Matrix();
                matrix2.setValues(new float[]{fC, fC3, fC5, fC2, fC4, fC6, 0.0f, 0.0f, 1.0f});
                matrix.preConcat(matrix2);
            } else if (strSubstring.equals("translate")) {
                rzdVar.l();
                float fC7 = rzdVar.c();
                float fD = rzdVar.d();
                rzdVar.l();
                if (Float.isNaN(fC7) || !rzdVar.m(')')) {
                    throw new SAXException("Invalid transform list: ".concat(String.valueOf(str)));
                }
                if (Float.isNaN(fD)) {
                    matrix.preTranslate(fC7, 0.0f);
                } else {
                    matrix.preTranslate(fC7, fD);
                }
            } else if (strSubstring.equals("scale")) {
                rzdVar.l();
                float fC8 = rzdVar.c();
                float fD2 = rzdVar.d();
                rzdVar.l();
                if (Float.isNaN(fC8) || !rzdVar.m(')')) {
                    throw new SAXException("Invalid transform list: ".concat(String.valueOf(str)));
                }
                if (Float.isNaN(fD2)) {
                    matrix.preScale(fC8, fC8);
                } else {
                    matrix.preScale(fC8, fD2);
                }
            } else if (strSubstring.equals("rotate")) {
                rzdVar.l();
                float fC9 = rzdVar.c();
                float fD3 = rzdVar.d();
                float fD4 = rzdVar.d();
                rzdVar.l();
                if (Float.isNaN(fC9) || !rzdVar.m(')')) {
                    throw new SAXException("Invalid transform list: ".concat(String.valueOf(str)));
                }
                if (Float.isNaN(fD3)) {
                    matrix.preRotate(fC9);
                } else {
                    if (Float.isNaN(fD4)) {
                        throw new SAXException("Invalid transform list: ".concat(String.valueOf(str)));
                    }
                    matrix.preRotate(fC9, fD3, fD4);
                }
            } else if (strSubstring.equals("skewX")) {
                rzdVar.l();
                float fC10 = rzdVar.c();
                rzdVar.l();
                if (Float.isNaN(fC10) || !rzdVar.m(')')) {
                    throw new SAXException("Invalid transform list: ".concat(String.valueOf(str)));
                }
                matrix.preSkew((float) Math.tan(Math.toRadians(fC10)), 0.0f);
            } else {
                if (!strSubstring.equals("skewY")) {
                    throw new SAXException(a.a(strSubstring, "Invalid transform list fn: ", ")"));
                }
                rzdVar.l();
                float fC11 = rzdVar.c();
                rzdVar.l();
                if (Float.isNaN(fC11) || !rzdVar.m(')')) {
                    throw new SAXException("Invalid transform list: ".concat(String.valueOf(str)));
                }
                matrix.preSkew(0.0f, (float) Math.tan(Math.toRadians(fC11)));
            }
            if (rzdVar.o()) {
                break;
            }
            rzdVar.q();
        }
        return matrix;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void H(rwp rwpVar, Attributes attributes) throws SAXException {
        char c;
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iOrdinal = rzb.a(attributes.getLocalName(i)).ordinal();
            if (iOrdinal != 23) {
                int i2 = 1;
                if (iOrdinal != 24) {
                    if (iOrdinal != 26) {
                        if (iOrdinal != 60) {
                            continue;
                        } else {
                            try {
                                int iHashCode = strTrim.hashCode();
                                if (iHashCode == -934531685) {
                                    if (strTrim.equals("repeat")) {
                                        c = 2;
                                    }
                                    if (c != 0) {
                                    }
                                    rwpVar.e = i2;
                                } else if (iHashCode != 110739) {
                                    c = (iHashCode == 1085265597 && strTrim.equals("reflect")) ? (char) 1 : (char) 65535;
                                    if (c != 0) {
                                        if (c == 1) {
                                            i2 = 2;
                                        } else {
                                            if (c != 2) {
                                                throw new IllegalArgumentException();
                                            }
                                            i2 = 3;
                                        }
                                    }
                                    rwpVar.e = i2;
                                } else {
                                    if (strTrim.equals("pad")) {
                                        c = 0;
                                    }
                                    if (c != 0) {
                                    }
                                    rwpVar.e = i2;
                                }
                            } catch (IllegalArgumentException unused) {
                                throw new SAXException(a.a(strTrim, "Invalid spreadMethod attribute. \"", "\" is not a valid value."));
                            }
                        }
                    } else if ("http://www.w3.org/1999/xlink".equals(attributes.getURI(i))) {
                        rwpVar.d = strTrim;
                    }
                } else if ("objectBoundingBox".equals(strTrim)) {
                    rwpVar.b = false;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new SAXException("Invalid value for attribute gradientUnits");
                    }
                    rwpVar.b = true;
                }
            } else {
                rwpVar.c = G(strTrim);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void I(rws rwsVar, Attributes attributes) {
        for (int i = 0; i < attributes.getLength(); i++) {
            if (rzb.a(attributes.getLocalName(i)) == rzb.transform) {
                rwsVar.a(G(attributes.getValue(i)));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected static rwu a(String str) throws SAXException {
        int i;
        int iA;
        if (str.length() == 0) {
            throw new SAXException("Invalid length value (empty string)");
        }
        int length = str.length();
        int i2 = length - 1;
        char cCharAt = str.charAt(i2);
        try {
            if (cCharAt != '%') {
                i = 1;
                if (length > 2 && Character.isLetter(cCharAt)) {
                    i2 = length - 2;
                    if (Character.isLetter(str.charAt(i2))) {
                        try {
                            iA = ryh.a(str.substring(i2).toLowerCase(Locale.US));
                        } catch (IllegalArgumentException unused) {
                            throw new SAXException("Invalid length unit specifier: ".concat(String.valueOf(str)));
                        }
                    }
                }
                return new rwu(F(str, length), i);
            }
            iA = 9;
            return new rwu(F(str, length), i);
        } catch (NumberFormatException e) {
            throw new SAXException("Invalid length value: ".concat(String.valueOf(str)), e);
        }
        i = iA;
        length = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected static void c(rxj rxjVar, String str, String str2) {
        Boolean bool;
        String strK;
        int i;
        rwu rwuVarF;
        if (str2.length() == 0 || str2.equals("inherit")) {
            return;
        }
        int iOrdinal = rzb.a(str).ordinal();
        int i2 = 5;
        rwi rwiVar = null;
        rwuVarArr = null;
        rwuVarArr = null;
        rwu[] rwuVarArr = null;
        String strSubstring = null;
        if (iOrdinal == 1) {
            if (!"auto".equals(str2)) {
                if (!str2.toLowerCase(Locale.US).startsWith("rect(")) {
                    throw new SAXException("Invalid clip attribute shape. Only rect() is supported.");
                }
                rzd rzdVar = new rzd(str2.substring(5));
                rzdVar.l();
                rwu rwuVarI = i(rzdVar);
                rzdVar.q();
                rwu rwuVarI2 = i(rzdVar);
                rzdVar.q();
                rwu rwuVarI3 = i(rzdVar);
                rzdVar.q();
                rwu rwuVarI4 = i(rzdVar);
                rzdVar.l();
                if (!rzdVar.m(')')) {
                    throw new SAXException("Bad rect() clip definition: ".concat(String.valueOf(str2)));
                }
                rwiVar = new rwi(rwuVarI, rwuVarI2, rwuVarI3, rwuVarI4);
            }
            rxjVar.p = rwiVar;
            rxjVar.a |= 1048576;
            return;
        }
        if (iOrdinal == 2) {
            rxjVar.x = l(str2, str);
            rxjVar.a |= 268435456;
            return;
        }
        if (iOrdinal == 4) {
            rxjVar.K = x(str2);
            rxjVar.a |= 536870912;
            return;
        }
        if (iOrdinal == 5) {
            rxjVar.k = g(str2);
            rxjVar.a |= 4096;
            return;
        }
        if (iOrdinal == 8) {
            if (!"ltr".equals(str2)) {
                if (!"rtl".equals(str2)) {
                    throw new SAXException("Invalid direction property: ".concat(String.valueOf(str2)));
                }
                i = 2;
            }
            rxjVar.I = i;
            rxjVar.a |= 68719476736L;
            return;
        }
        if (iOrdinal == 35) {
            rxjVar.y = l(str2, str);
            rxjVar.a |= 1073741824;
            return;
        }
        if (iOrdinal == 40) {
            rxjVar.j = Float.valueOf(e(str2));
            rxjVar.a |= 2048;
            return;
        }
        if (iOrdinal == 42) {
            if ("visible".equals(str2) || "auto".equals(str2)) {
                bool = Boolean.TRUE;
            } else {
                if (!"hidden".equals(str2) && !"scroll".equals(str2)) {
                    throw new SAXException("Invalid toverflow property: ".concat(String.valueOf(str2)));
                }
                bool = Boolean.FALSE;
            }
            rxjVar.o = bool;
            rxjVar.a |= 524288;
            return;
        }
        if (iOrdinal == 78) {
            if (!"none".equals(str2)) {
                if (!"non-scaling-stroke".equals(str2)) {
                    throw new SAXException("Invalid vector-effect property: ".concat(String.valueOf(str2)));
                }
                i = 2;
            }
            rxjVar.L = i;
            rxjVar.a |= 34359738368L;
            return;
        }
        if (iOrdinal == 58) {
            if (str2.equals("currentColor")) {
                rxjVar.z = rwm.a;
            } else {
                rxjVar.z = g(str2);
            }
            rxjVar.a |= 2147483648L;
            return;
        }
        if (iOrdinal == 59) {
            rxjVar.A = Float.valueOf(e(str2));
            rxjVar.a |= 4294967296L;
            return;
        }
        if (iOrdinal == 74) {
            if (!ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME.equals(str2)) {
                if ("middle".equals(str2)) {
                    i = 2;
                } else {
                    if (!ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_END_TIME.equals(str2)) {
                        throw new SAXException("Invalid text-anchor property: ".concat(String.valueOf(str2)));
                    }
                    i = 3;
                }
            }
            rxjVar.J = i;
            rxjVar.a |= 262144;
            return;
        }
        if (iOrdinal == 75) {
            if ("none".equals(str2)) {
                i2 = 1;
            } else if ("underline".equals(str2)) {
                i2 = 2;
            } else if ("overline".equals(str2)) {
                i2 = 3;
            } else if ("line-through".equals(str2)) {
                i2 = 4;
            } else if (!"blink".equals(str2)) {
                throw new SAXException("Invalid text-decoration property: ".concat(String.valueOf(str2)));
            }
            rxjVar.H = i2;
            rxjVar.a |= 131072;
            return;
        }
        switch (iOrdinal) {
            case 14:
                if (str2.indexOf(124) >= 0 || "|inline|block|list-item|run-in|compact|marker|table|inline-table|table-row-group|table-header-group|table-footer-group|table-row|table-column-group|table-column|table-cell|table-caption|none|".indexOf(a.a(str2, "|", "|")) == -1) {
                    throw new SAXException("Invalid value for \"display\" attribute: ".concat(String.valueOf(str2)));
                }
                rxjVar.t = Boolean.valueOf(!str2.equals("none"));
                rxjVar.a |= 16777216;
                return;
            case 15:
                rxjVar.b = k(str2, "fill");
                rxjVar.a |= 1;
                return;
            case 16:
                rxjVar.D = x(str2);
                rxjVar.a |= 2;
                return;
            case 17:
                rxjVar.c = Float.valueOf(e(str2));
                rxjVar.a |= 4;
                return;
            case 18:
                if ("|caption|icon|menu|message-box|small-caption|status-bar|".indexOf(a.a(str2, "|", "|")) == -1) {
                    rzd rzdVar2 = new rzd(str2);
                    int iY = 0;
                    Integer numA = null;
                    String str3 = null;
                    while (true) {
                        strK = rzdVar2.k('/');
                        rzdVar2.l();
                        if (strK == null) {
                            throw new SAXException("Invalid font style attribute: missing font size and family");
                        }
                        if (numA == null) {
                            i = iY;
                        } else if (iY == 0) {
                            i = 0;
                        }
                        if (!strK.equals("normal") && (numA != null || (numA = rza.a(strK)) == null)) {
                            if (i == 0) {
                                iY = y(strK);
                                if (iY != 0) {
                                    continue;
                                }
                            } else {
                                iY = i;
                            }
                            if (str3 == null && strK.equals("small-caps")) {
                                str3 = strK;
                            }
                        }
                    }
                    rwu rwuVarH = h(strK);
                    if (rzdVar2.m('/')) {
                        rzdVar2.l();
                        String strJ = rzdVar2.j();
                        if (strJ == null) {
                            throw new SAXException("Invalid font style attribute: missing line-height");
                        }
                        a(strJ);
                        rzdVar2.l();
                    }
                    if (!rzdVar2.o()) {
                        int i3 = rzdVar2.b;
                        rzdVar2.b = rzdVar2.c;
                        strSubstring = rzdVar2.a.substring(i3);
                    }
                    rxjVar.l = m(strSubstring);
                    rxjVar.m = rwuVarH;
                    rxjVar.n = Integer.valueOf(numA == null ? 400 : numA.intValue());
                    rxjVar.G = iY != 0 ? iY : 1;
                    rxjVar.a |= 122880;
                    return;
                }
                return;
            case 19:
                rxjVar.l = m(str2);
                rxjVar.a |= 8192;
                return;
            case 20:
                rxjVar.m = h(str2);
                rxjVar.a |= 16384;
                return;
            case 21:
                Integer numA2 = rza.a(str2);
                if (numA2 == null) {
                    throw new SAXException("Invalid font-weight property: ".concat(String.valueOf(str2)));
                }
                rxjVar.n = numA2;
                rxjVar.a |= 32768;
                return;
            case 22:
                int iY2 = y(str2);
                if (iY2 == 0) {
                    throw new SAXException("Invalid font-style property: ".concat(String.valueOf(str2)));
                }
                rxjVar.G = iY2;
                rxjVar.a |= 65536;
                return;
            default:
                switch (iOrdinal) {
                    case 28:
                        rxjVar.q = l(str2, str);
                        String str4 = rxjVar.q;
                        rxjVar.r = str4;
                        rxjVar.s = str4;
                        rxjVar.a |= 14680064;
                        return;
                    case 29:
                        rxjVar.q = l(str2, str);
                        rxjVar.a |= 2097152;
                        return;
                    case 30:
                        rxjVar.r = l(str2, str);
                        rxjVar.a |= 4194304;
                        return;
                    case 31:
                        rxjVar.s = l(str2, str);
                        rxjVar.a |= 8388608;
                        return;
                    default:
                        switch (iOrdinal) {
                            case 62:
                                if (str2.equals("currentColor")) {
                                    rxjVar.v = rwm.a;
                                } else {
                                    rxjVar.v = g(str2);
                                }
                                rxjVar.a |= 67108864;
                                return;
                            case Function.ALT_CONVENTION /* 63 */:
                                rxjVar.w = Float.valueOf(e(str2));
                                rxjVar.a |= 134217728;
                                return;
                            case 64:
                                rxjVar.d = k(str2, "stroke");
                                rxjVar.a |= 8;
                                return;
                            case 65:
                                if ("none".equals(str2)) {
                                    rxjVar.h = null;
                                } else {
                                    rzd rzdVar3 = new rzd(str2);
                                    rzdVar3.l();
                                    if (!rzdVar3.o() && (rwuVarF = rzdVar3.f()) != null) {
                                        if (rwuVarF.e()) {
                                            throw new SAXException("Invalid stroke-dasharray. Dash segemnts cannot be negative: ".concat(String.valueOf(str2)));
                                        }
                                        float f = rwuVarF.a;
                                        ArrayList arrayList = new ArrayList();
                                        arrayList.add(rwuVarF);
                                        while (!rzdVar3.o()) {
                                            rzdVar3.q();
                                            rwu rwuVarF2 = rzdVar3.f();
                                            if (rwuVarF2 == null) {
                                                throw new SAXException("Invalid stroke-dasharray. Non-Length content found: ".concat(String.valueOf(str2)));
                                            }
                                            if (rwuVarF2.e()) {
                                                throw new SAXException("Invalid stroke-dasharray. Dash segemnts cannot be negative: ".concat(String.valueOf(str2)));
                                            }
                                            arrayList.add(rwuVarF2);
                                            f += rwuVarF2.a;
                                        }
                                        if (f != 0.0f) {
                                            rwuVarArr = (rwu[]) arrayList.toArray(new rwu[arrayList.size()]);
                                        }
                                    }
                                    rxjVar.h = rwuVarArr;
                                }
                                rxjVar.a |= 512;
                                return;
                            case 66:
                                rxjVar.i = a(str2);
                                rxjVar.a |= 1024;
                                return;
                            case 67:
                                if (!"butt".equals(str2)) {
                                    if ("round".equals(str2)) {
                                        i = 2;
                                    } else {
                                        if (!"square".equals(str2)) {
                                            throw new SAXException("Invalid stroke-linecap property: ".concat(String.valueOf(str2)));
                                        }
                                        i = 3;
                                    }
                                }
                                rxjVar.E = i;
                                rxjVar.a |= 64;
                                return;
                            case 68:
                                if (!"miter".equals(str2)) {
                                    if ("round".equals(str2)) {
                                        i = 2;
                                    } else {
                                        if (!"bevel".equals(str2)) {
                                            throw new SAXException("Invalid stroke-linejoin property: ".concat(String.valueOf(str2)));
                                        }
                                        i = 3;
                                    }
                                }
                                rxjVar.F = i;
                                rxjVar.a |= 128;
                                return;
                            case 69:
                                rxjVar.g = Float.valueOf(d(str2));
                                rxjVar.a |= 256;
                                return;
                            case 70:
                                rxjVar.e = Float.valueOf(e(str2));
                                rxjVar.a |= 16;
                                return;
                            case 71:
                                rxjVar.f = a(str2);
                                rxjVar.a |= 32;
                                return;
                            default:
                                switch (iOrdinal) {
                                    case 88:
                                        if (str2.equals("currentColor")) {
                                            rxjVar.B = rwm.a;
                                        } else {
                                            rxjVar.B = g(str2);
                                        }
                                        rxjVar.a |= 8589934592L;
                                        return;
                                    case 89:
                                        rxjVar.C = Float.valueOf(e(str2));
                                        rxjVar.a |= 17179869184L;
                                        return;
                                    case 90:
                                        if (str2.indexOf(124) >= 0 || "|visible|hidden|collapse|".indexOf(a.a(str2, "|", "|")) == -1) {
                                            throw new SAXException("Invalid value for \"visibility\" attribute: ".concat(String.valueOf(str2)));
                                        }
                                        rxjVar.u = Boolean.valueOf(str2.equals("visible"));
                                        rxjVar.a |= 33554432;
                                        return;
                                    default:
                                        return;
                                }
                        }
                }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static float d(String str) throws SAXException {
        int length = str.length();
        if (length != 0) {
            return F(str, length);
        }
        throw new SAXException("Invalid float value (empty string)");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static float e(String str) throws SAXException {
        float fD = d(str);
        if (fD < 0.0f) {
            return 0.0f;
        }
        if (fD > 1.0f) {
            return 1.0f;
        }
        return fD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int f(float f) {
        if (f < 0.0f) {
            return 0;
        }
        if (f > 255.0f) {
            return 255;
        }
        return Math.round(f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static rwl g(String str) throws SAXException {
        long j;
        int i;
        if (str.charAt(0) != '#') {
            if (!str.toLowerCase(Locale.US).startsWith("rgb(")) {
                Integer num = (Integer) ryy.a.get(str.toLowerCase(Locale.US));
                if (num != null) {
                    return new rwl(num.intValue());
                }
                throw new SAXException("Invalid colour keyword: ".concat(String.valueOf(str)));
            }
            rzd rzdVar = new rzd(str.substring(4));
            rzdVar.l();
            float fC = rzdVar.c();
            if (!Float.isNaN(fC) && rzdVar.m('%')) {
                fC = (fC * 256.0f) / 100.0f;
            }
            float fB = rzdVar.b(fC);
            if (!Float.isNaN(fB) && rzdVar.m('%')) {
                fB = (fB * 256.0f) / 100.0f;
            }
            float fB2 = rzdVar.b(fB);
            if (!Float.isNaN(fB2) && rzdVar.m('%')) {
                fB2 = (fB2 * 256.0f) / 100.0f;
            }
            rzdVar.l();
            if (Float.isNaN(fB2) || !rzdVar.m(')')) {
                throw new SAXException("Bad rgb() colour value: ".concat(String.valueOf(str)));
            }
            return new rwl((f(fC) << 16) | (f(fB) << 8) | f(fB2));
        }
        int length = str.length();
        rwd rwdVar = null;
        if (length > 1) {
            long j2 = 0;
            int i2 = 1;
            while (i2 < length) {
                char cCharAt = str.charAt(i2);
                if (cCharAt < '0' || cCharAt > '9') {
                    if (cCharAt >= 'A' && cCharAt <= 'F') {
                        j = j2 * 16;
                        i = cCharAt - 'A';
                    } else {
                        if (cCharAt < 'a' || cCharAt > 'f') {
                            break;
                        }
                        j = j2 * 16;
                        i = cCharAt - 'a';
                    }
                    j2 = j + i + 10;
                } else {
                    j2 = (j2 * 16) + (cCharAt - '0');
                }
                if (j2 > 4294967295L) {
                    break;
                }
                i2++;
            }
            if (i2 != 1) {
                rwdVar = new rwd(j2, i2);
            }
        }
        if (rwdVar == null) {
            throw new SAXException("Bad hex colour value: ".concat(String.valueOf(str)));
        }
        int i3 = rwdVar.a;
        if (i3 == 7) {
            return new rwl(rwdVar.a());
        }
        if (i3 != 4) {
            throw new SAXException("Bad hex colour value: ".concat(String.valueOf(str)));
        }
        int iA = rwdVar.a();
        int i4 = iA & 3840;
        int i5 = iA & 240;
        int i6 = iA & 15;
        return new rwl(i6 | (i4 << 8) | (i4 << 12) | (-16777216) | (i5 << 8) | (i5 << 4) | (i6 << 4));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static rwu h(String str) {
        rwu rwuVar = (rwu) ryz.a.get(str);
        return rwuVar == null ? a(str) : rwuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static rwu i(rzd rzdVar) {
        return rzdVar.n("auto") ? new rwu(0.0f) : rzdVar.f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static rxt j(String str) {
        if (str.equals("none")) {
            return null;
        }
        return str.equals("currentColor") ? rwm.a : g(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static rxt k(String str, String str2) throws SAXException {
        if (!str.startsWith("url(")) {
            return j(str);
        }
        int iIndexOf = str.indexOf(")");
        if (iIndexOf == -1) {
            throw new SAXException(a.a(str2, "Bad ", " attribute. Unterminated url() reference"));
        }
        String strTrim = str.substring(4, iIndexOf).trim();
        String strTrim2 = str.substring(iIndexOf + 1).trim();
        return new rwz(strTrim, strTrim2.length() > 0 ? j(strTrim2) : null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String l(String str, String str2) throws SAXException {
        if (str.equals("none")) {
            return null;
        }
        if (str.startsWith("url(") && str.endsWith(")")) {
            return str.substring(4, str.length() - 1).trim();
        }
        throw new SAXException(a.a(str2, "Bad ", " attribute. Expected \"none\" or \"url()\" format"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static List m(String str) {
        rzd rzdVar = new rzd(str);
        ArrayList arrayList = null;
        do {
            String strI = rzdVar.i();
            if (strI == null) {
                strI = rzdVar.k(',');
            }
            if (strI == null) {
                return arrayList;
            }
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            arrayList.add(strI);
            rzdVar.q();
        } while (!rzdVar.o());
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static List n(String str) throws SAXException {
        if (str.length() == 0) {
            throw new SAXException("Invalid length list (empty string)");
        }
        ArrayList arrayList = new ArrayList(1);
        rzd rzdVar = new rzd(str);
        rzdVar.l();
        while (!rzdVar.o()) {
            float fC = rzdVar.c();
            if (Float.isNaN(fC)) {
                int i = rzdVar.b;
                while (!rzdVar.o() && !rzd.s(rzdVar.a.charAt(rzdVar.b))) {
                    rzdVar.b++;
                }
                String strSubstring = rzdVar.a.substring(i, rzdVar.b);
                rzdVar.b = i;
                throw new SAXException("Invalid length list value: ".concat(String.valueOf(strSubstring)));
            }
            int iR = rzdVar.r();
            if (iR == 0) {
                iR = 1;
            }
            arrayList.add(new rwu(fC, iR));
            rzdVar.q();
        }
        return arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void o(Attributes attributes) throws SAXException {
        rxo rxoVar = this.b;
        if (rxoVar == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        rwj rwjVar = new rwj();
        rwjVar.t = this.a;
        rwjVar.u = rxoVar;
        A(rwjVar, attributes);
        C(rwjVar, attributes);
        I(rwjVar, attributes);
        z(rwjVar, attributes);
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iOrdinal = rzb.a(attributes.getLocalName(i)).ordinal();
            if (iOrdinal == 6) {
                rwjVar.a = a(strTrim);
            } else if (iOrdinal == 7) {
                rwjVar.b = a(strTrim);
            } else if (iOrdinal != 49) {
                continue;
            } else {
                rwjVar.c = a(strTrim);
                if (rwjVar.c.e()) {
                    throw new SAXException("Invalid <circle> element. r cannot be negative");
                }
            }
        }
        this.b.b(rwjVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void p(Attributes attributes) throws SAXException {
        if (this.b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        rwk rwkVar = new rwk();
        rwkVar.t = this.a;
        rwkVar.u = this.b;
        A(rwkVar, attributes);
        C(rwkVar, attributes);
        I(rwkVar, attributes);
        z(rwkVar, attributes);
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            if (rzb.a(attributes.getLocalName(i)).ordinal() == 3) {
                if ("objectBoundingBox".equals(strTrim)) {
                    rwkVar.a = false;
                } else {
                    if (!"userSpaceOnUse".equals(strTrim)) {
                        throw new SAXException("Invalid value for attribute clipPathUnits");
                    }
                    rwkVar.a = true;
                }
            }
        }
        this.b.b(rwkVar);
        this.b = rwkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void q(Attributes attributes) throws SAXException {
        if (this.b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        rwn rwnVar = new rwn();
        rwnVar.t = this.a;
        rwnVar.u = this.b;
        A(rwnVar, attributes);
        C(rwnVar, attributes);
        I(rwnVar, attributes);
        this.b.b(rwnVar);
        this.b = rwnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void r(Attributes attributes) throws SAXException {
        rxo rxoVar = this.b;
        if (rxoVar == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        rwo rwoVar = new rwo();
        rwoVar.t = this.a;
        rwoVar.u = rxoVar;
        A(rwoVar, attributes);
        C(rwoVar, attributes);
        I(rwoVar, attributes);
        z(rwoVar, attributes);
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iOrdinal = rzb.a(attributes.getLocalName(i)).ordinal();
            if (iOrdinal == 6) {
                rwoVar.a = a(strTrim);
            } else if (iOrdinal == 7) {
                rwoVar.b = a(strTrim);
            } else if (iOrdinal == 56) {
                rwoVar.c = a(strTrim);
                if (rwoVar.c.e()) {
                    throw new SAXException("Invalid <ellipse> element. rx cannot be negative");
                }
            } else if (iOrdinal != 57) {
                continue;
            } else {
                rwoVar.d = a(strTrim);
                if (rwoVar.d.e()) {
                    throw new SAXException("Invalid <ellipse> element. ry cannot be negative");
                }
            }
        }
        this.b.b(rwoVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void s(Attributes attributes) throws SAXException {
        if (this.b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        rwr rwrVar = new rwr();
        rwrVar.t = this.a;
        rwrVar.u = this.b;
        A(rwrVar, attributes);
        C(rwrVar, attributes);
        I(rwrVar, attributes);
        z(rwrVar, attributes);
        this.b.b(rwrVar);
        this.b = rwrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x008e, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void t(Attributes attributes) throws SAXException {
        if (this.b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        rwt rwtVar = new rwt();
        rwtVar.t = this.a;
        rwtVar.u = this.b;
        A(rwtVar, attributes);
        C(rwtVar, attributes);
        I(rwtVar, attributes);
        z(rwtVar, attributes);
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iOrdinal = rzb.a(attributes.getLocalName(i)).ordinal();
            if (iOrdinal == 25) {
                rwtVar.e = a(strTrim);
                if (rwtVar.e.e()) {
                    throw new SAXException("Invalid <use> element. height cannot be negative");
                }
            } else if (iOrdinal != 26) {
                if (iOrdinal != 48) {
                    switch (iOrdinal) {
                        case 81:
                            rwtVar.d = a(strTrim);
                            if (rwtVar.d.e()) {
                                throw new SAXException("Invalid <use> element. width cannot be negative");
                            }
                            break;
                        case 82:
                            rwtVar.b = a(strTrim);
                            break;
                        case 83:
                            rwtVar.c = a(strTrim);
                            break;
                    }
                } else {
                    w(rwtVar, strTrim);
                }
            } else if ("http://www.w3.org/1999/xlink".equals(attributes.getURI(i))) {
                rwtVar.a = strTrim;
            }
        }
        this.b.b(rwtVar);
        this.b = rwtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00c0, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void u(Attributes attributes) throws SAXException {
        if (this.b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        rww rwwVar = new rww();
        rwwVar.t = this.a;
        rwwVar.u = this.b;
        A(rwwVar, attributes);
        C(rwwVar, attributes);
        z(rwwVar, attributes);
        E(rwwVar, attributes);
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iOrdinal = rzb.a(attributes.getLocalName(i)).ordinal();
            if (iOrdinal != 41) {
                if (iOrdinal == 50) {
                    rwwVar.b = a(strTrim);
                } else if (iOrdinal != 51) {
                    switch (iOrdinal) {
                        case 32:
                            rwwVar.e = a(strTrim);
                            if (rwwVar.e.e()) {
                                throw new SAXException("Invalid <marker> element. markerHeight cannot be negative");
                            }
                            break;
                        case 33:
                            if (!"strokeWidth".equals(strTrim)) {
                                if (!"userSpaceOnUse".equals(strTrim)) {
                                    throw new SAXException("Invalid value for attribute markerUnits");
                                }
                                rwwVar.a = true;
                                break;
                            } else {
                                rwwVar.a = false;
                                break;
                            }
                        case 34:
                            rwwVar.d = a(strTrim);
                            if (rwwVar.d.e()) {
                                throw new SAXException("Invalid <marker> element. markerWidth cannot be negative");
                            }
                            break;
                    }
                } else {
                    rwwVar.c = a(strTrim);
                }
            } else if ("auto".equals(strTrim)) {
                rwwVar.f = Float.valueOf(Float.NaN);
            } else {
                rwwVar.f = Float.valueOf(d(strTrim));
            }
        }
        this.b.b(rwwVar);
        this.b = rwwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00a0, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void v(Attributes attributes) throws SAXException {
        if (this.b == null) {
            throw new SAXException("Invalid document. Root element must be <svg>");
        }
        rwx rwxVar = new rwx();
        rwxVar.t = this.a;
        rwxVar.u = this.b;
        A(rwxVar, attributes);
        C(rwxVar, attributes);
        z(rwxVar, attributes);
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iOrdinal = rzb.a(attributes.getLocalName(i)).ordinal();
            if (iOrdinal == 25) {
                rwxVar.b = a(strTrim);
                if (rwxVar.b.e()) {
                    throw new SAXException("Invalid <mask> element. height cannot be negative");
                }
            } else if (iOrdinal == 36) {
                if (!"objectBoundingBox".equals(strTrim) && !"userSpaceOnUse".equals(strTrim)) {
                    throw new SAXException("Invalid value for attribute maskContentUnits");
                }
            } else if (iOrdinal != 37) {
                switch (iOrdinal) {
                    case 81:
                        rwxVar.a = a(strTrim);
                        if (rwxVar.a.e()) {
                            throw new SAXException("Invalid <mask> element. width cannot be negative");
                        }
                        break;
                    case 82:
                        a(strTrim);
                        break;
                    case 83:
                        a(strTrim);
                        break;
                }
            } else if (!"objectBoundingBox".equals(strTrim) && !"userSpaceOnUse".equals(strTrim)) {
                throw new SAXException("Invalid value for attribute maskUnits");
            }
        }
        this.b.b(rwxVar);
        this.b = rwxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void w(rxu rxuVar, String str) throws SAXException {
        int i;
        rzd rzdVar = new rzd(str);
        rzdVar.l();
        String strJ = rzdVar.j();
        if ("defer".equals(strJ)) {
            rzdVar.l();
            strJ = rzdVar.j();
        }
        rwf rwfVar = (rwf) ryx.a.get(strJ);
        rzdVar.l();
        if (rzdVar.o()) {
            i = 0;
        } else {
            String strJ2 = rzdVar.j();
            if (strJ2.equals("meet")) {
                i = 1;
            } else {
                if (!strJ2.equals("slice")) {
                    throw new SAXException("Invalid preserveAspectRatio definition: ".concat(String.valueOf(str)));
                }
                i = 2;
            }
        }
        rxuVar.v = new rwg(rwfVar, i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int x(String str) throws SAXException {
        if ("nonzero".equals(str)) {
            return 1;
        }
        if ("evenodd".equals(str)) {
            return 2;
        }
        throw new SAXException("Invalid fill-rule property: ".concat(String.valueOf(str)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int y(String str) {
        if ("italic".equals(str)) {
            return 2;
        }
        if ("normal".equals(str)) {
            return 1;
        }
        return "oblique".equals(str) ? 3 : 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void z(rxl rxlVar, Attributes attributes) {
        for (int i = 0; i < attributes.getLength(); i++) {
            String strTrim = attributes.getValue(i).trim();
            int iOrdinal = rzb.a(attributes.getLocalName(i)).ordinal();
            if (iOrdinal != 73) {
                switch (iOrdinal) {
                    case 52:
                        rzd rzdVar = new rzd(strTrim);
                        HashSet hashSet = new HashSet();
                        while (!rzdVar.o()) {
                            String strJ = rzdVar.j();
                            if (strJ.startsWith("http://www.w3.org/TR/SVG11/feature#")) {
                                hashSet.add(strJ.substring(35));
                            } else {
                                hashSet.add("UNSUPPORTED");
                            }
                            rzdVar.l();
                        }
                        rxlVar.i(hashSet);
                        break;
                    case 53:
                        rxlVar.h(strTrim);
                        break;
                    case 54:
                        rzd rzdVar2 = new rzd(strTrim);
                        HashSet hashSet2 = new HashSet();
                        while (!rzdVar2.o()) {
                            hashSet2.add(rzdVar2.j());
                            rzdVar2.l();
                        }
                        rxlVar.k(hashSet2);
                        break;
                    case 55:
                        List listM = m(strTrim);
                        rxlVar.j(listM != null ? new HashSet(listM) : new HashSet(0));
                        break;
                }
            } else {
                rzd rzdVar3 = new rzd(strTrim);
                HashSet hashSet3 = new HashSet();
                while (!rzdVar3.o()) {
                    String strJ2 = rzdVar3.j();
                    int iIndexOf = strJ2.indexOf(45);
                    if (iIndexOf != -1) {
                        strJ2 = strJ2.substring(0, iIndexOf);
                    }
                    hashSet3.add(new Locale(strJ2, "", "").getLanguage());
                    rzdVar3.l();
                }
                rxlVar.l(hashSet3);
            }
        }
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[INVOKE, INVOKE, INVOKE] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ryk b(InputStream inputStream) throws IOException {
        if (!inputStream.markSupported()) {
            inputStream = new BufferedInputStream(inputStream);
        }
        try {
            inputStream.mark(3);
            int i = inputStream.read() + (inputStream.read() << 8);
            inputStream.reset();
            if (i == 35615) {
                inputStream = new GZIPInputStream(inputStream);
            }
        } catch (IOException unused) {
        }
        SAXParserFactory sAXParserFactoryNewInstance = SAXParserFactory.newInstance();
        sAXParserFactoryNewInstance.setNamespaceAware(true);
        try {
            try {
                try {
                    try {
                        XMLReader xMLReader = sAXParserFactoryNewInstance.newSAXParser().getXMLReader();
                        xMLReader.setContentHandler(this);
                        xMLReader.setProperty("http://xml.org/sax/properties/lexical-handler", this);
                        xMLReader.parse(new InputSource(inputStream));
                        return this.a;
                    } catch (SAXException e) {
                        throw new ryw("SVG parse error: " + e.getMessage(), e);
                    }
                } catch (ParserConfigurationException e2) {
                    throw new ryw("XML Parser problem", e2);
                }
            } catch (IOException e3) {
                throw new ryw("File error", e3);
            }
        } finally {
            try {
                inputStream.close();
            } catch (IOException unused2) {
                Log.e("SVGParser", "Exception thrown closing input stream");
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void characters(char[] cArr, int i, int i2) {
        if (this.c) {
            return;
        }
        if (this.e) {
            if (this.g == null) {
                this.g = new StringBuilder(i2);
            }
            this.g.append(cArr, i, i2);
            return;
        }
        if (this.h) {
            if (this.i == null) {
                this.i = new StringBuilder(i2);
            }
            this.i.append(cArr, i, i2);
            return;
        }
        rxo rxoVar = this.b;
        if (rxoVar instanceof ryd) {
            rxm rxmVar = (rxm) rxoVar;
            int size = rxmVar.i.size();
            rxs rxsVar = size == 0 ? null : (rxs) rxmVar.i.get(size - 1);
            if (!(rxsVar instanceof ryg)) {
                ((rxm) this.b).b(new ryg(new String(cArr, i, i2)));
                return;
            }
            ryg rygVar = (ryg) rxsVar;
            rygVar.a = String.valueOf(rygVar.a).concat(new String(cArr, i, i2));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.xml.sax.ext.DefaultHandler2, org.xml.sax.ext.LexicalHandler
    public final void comment(char[] cArr, int i, int i2) {
        if (!this.c && this.h) {
            if (this.i == null) {
                this.i = new StringBuilder(i2);
            }
            this.i.append(cArr, i, i2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void endElement(String str, String str2, String str3) throws SAXException {
        if (this.c) {
            int i = this.d - 1;
            this.d = i;
            if (i == 0) {
                this.c = false;
            }
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            switch (rzc.a(str2).ordinal()) {
                case 0:
                case 3:
                case 4:
                case 7:
                case 8:
                case 10:
                case 11:
                case 12:
                case 14:
                case 17:
                case 19:
                case 20:
                case 22:
                case 23:
                case 24:
                case 25:
                case 28:
                case 29:
                case 30:
                    this.b = ((rxs) this.b).u;
                    break;
                case 5:
                case 26:
                    this.e = false;
                    rzc rzcVar = this.f;
                    if (rzcVar == rzc.title || rzcVar == rzc.desc) {
                        this.g.toString();
                    }
                    this.g.setLength(0);
                    break;
                case 21:
                    StringBuilder sb = this.i;
                    if (sb != null) {
                        this.h = false;
                        String string = sb.toString();
                        rwc rwcVar = new rwc(rvx.screen);
                        ryk rykVar = this.a;
                        rvw rvwVar = new rvw(string);
                        rvwVar.l();
                        rykVar.c.a(rwcVar.a(rvwVar));
                        this.i.setLength(0);
                        break;
                    }
                    break;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void startDocument() {
        this.a = new ryk();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:448:0x0935, code lost:
    
        android.util.Log.e("SVGParser", defpackage.a.K(r14, "Bad path coords for ", " path segment"));
     */
    /* JADX WARN: Code restructure failed: missing block: B:542:0x00ea, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:569:0x0483, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:596:0x064a, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:635:0x0aaa, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:347:0x06d2  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x091f  */
    /* JADX WARN: Removed duplicated region for block: B:609:0x093c A[SYNTHETIC] */
    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void startElement(String str, String str2, String str3, Attributes attributes) throws SAXException {
        float f;
        char c;
        float f2;
        float fD;
        float fB;
        float f3;
        float f4;
        char c2;
        float f5;
        boolean z;
        if (this.c) {
            this.d++;
            return;
        }
        if ("http://www.w3.org/2000/svg".equals(str) || "".equals(str)) {
            rzc rzcVarA = rzc.a(str2);
            int i = 77;
            int i2 = 0;
            float f6 = 0.0f;
            switch (rzcVarA.ordinal()) {
                case 0:
                    rxk rxkVar = new rxk();
                    rxkVar.t = this.a;
                    rxkVar.u = this.b;
                    A(rxkVar, attributes);
                    C(rxkVar, attributes);
                    z(rxkVar, attributes);
                    E(rxkVar, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim = attributes.getValue(i2).trim();
                        int iOrdinal = rzb.a(attributes.getLocalName(i2)).ordinal();
                        if (iOrdinal != 25) {
                            switch (iOrdinal) {
                                case 81:
                                    rxkVar.c = a(strTrim);
                                    if (rxkVar.c.e()) {
                                        throw new SAXException("Invalid <svg> element. width cannot be negative");
                                    }
                                    break;
                                case 82:
                                    rxkVar.a = a(strTrim);
                                    break;
                                case 83:
                                    rxkVar.b = a(strTrim);
                                    break;
                            }
                        } else {
                            rxkVar.d = a(strTrim);
                            if (rxkVar.d.e()) {
                                throw new SAXException("Invalid <svg> element. height cannot be negative");
                            }
                        }
                        i2++;
                    }
                    rxo rxoVar = this.b;
                    if (rxoVar == null) {
                        this.a.a = rxkVar;
                    } else {
                        rxoVar.b(rxkVar);
                    }
                    this.b = rxkVar;
                    return;
                case 1:
                case 7:
                    s(attributes);
                    return;
                case 2:
                    o(attributes);
                    return;
                case 3:
                    p(attributes);
                    return;
                case 4:
                    q(attributes);
                    return;
                case 5:
                case 26:
                    this.e = true;
                    this.f = rzcVarA;
                    return;
                case 6:
                    r(attributes);
                    return;
                case 8:
                    t(attributes);
                    return;
                case 9:
                    rxo rxoVar2 = this.b;
                    if (rxoVar2 == null) {
                        throw new SAXException("Invalid document. Root element must be <svg>");
                    }
                    rwv rwvVar = new rwv();
                    rwvVar.t = this.a;
                    rwvVar.u = rxoVar2;
                    A(rwvVar, attributes);
                    C(rwvVar, attributes);
                    I(rwvVar, attributes);
                    z(rwvVar, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim2 = attributes.getValue(i2).trim();
                        switch (rzb.a(attributes.getLocalName(i2)).ordinal()) {
                            case 84:
                                rwvVar.a = a(strTrim2);
                                break;
                            case 85:
                                rwvVar.b = a(strTrim2);
                                break;
                            case 86:
                                rwvVar.c = a(strTrim2);
                                break;
                            case 87:
                                rwvVar.d = a(strTrim2);
                                break;
                        }
                        i2++;
                    }
                    this.b.b(rwvVar);
                    return;
                case 10:
                    if (this.b == null) {
                        throw new SAXException("Invalid document. Root element must be <svg>");
                    }
                    rxr rxrVar = new rxr();
                    rxrVar.t = this.a;
                    rxrVar.u = this.b;
                    A(rxrVar, attributes);
                    C(rxrVar, attributes);
                    H(rxrVar, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim3 = attributes.getValue(i2).trim();
                        switch (rzb.a(attributes.getLocalName(i2)).ordinal()) {
                            case 84:
                                rxrVar.f = a(strTrim3);
                                break;
                            case 85:
                                rxrVar.g = a(strTrim3);
                                break;
                            case 86:
                                rxrVar.h = a(strTrim3);
                                break;
                            case 87:
                                rxrVar.i = a(strTrim3);
                                break;
                        }
                        i2++;
                    }
                    this.b.b(rxrVar);
                    this.b = rxrVar;
                    return;
                case 11:
                    u(attributes);
                    return;
                case 12:
                    v(attributes);
                    return;
                case 13:
                    rxo rxoVar3 = this.b;
                    if (rxoVar3 == null) {
                        throw new SAXException("Invalid document. Root element must be <svg>");
                    }
                    rxa rxaVar = new rxa();
                    rxaVar.t = this.a;
                    rxaVar.u = rxoVar3;
                    A(rxaVar, attributes);
                    C(rxaVar, attributes);
                    I(rxaVar, attributes);
                    z(rxaVar, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim4 = attributes.getValue(i2).trim();
                        int iOrdinal2 = rzb.a(attributes.getLocalName(i2)).ordinal();
                        if (iOrdinal2 != 13) {
                            if (iOrdinal2 == 43) {
                                rxaVar.b = Float.valueOf(d(strTrim4));
                                if (rxaVar.b.floatValue() < f6) {
                                    throw new SAXException("Invalid <path> element. pathLength cannot be negative");
                                }
                            }
                            f = f6;
                        } else {
                            rzd rzdVar = new rzd(strTrim4);
                            rxb rxbVar = new rxb();
                            if (rzdVar.o()) {
                                f = f6;
                                rxaVar.a = rxbVar;
                            } else {
                                int iIntValue = rzdVar.h().intValue();
                                char c3 = 'm';
                                if (iIntValue == i || iIntValue == 109) {
                                    float f7 = f6;
                                    float f8 = f7;
                                    float fB2 = f8;
                                    float f9 = fB2;
                                    float f10 = f9;
                                    float f11 = f10;
                                    while (true) {
                                        rzdVar.l();
                                        char c4 = (char) iIntValue;
                                        f = f6;
                                        switch (iIntValue) {
                                            case 65:
                                            case 97:
                                                c = c3;
                                                float f12 = f7;
                                                float fC = rzdVar.c();
                                                float fB3 = rzdVar.b(fC);
                                                float fB4 = rzdVar.b(fB3);
                                                Boolean boolG = rzdVar.g(Float.valueOf(fB4));
                                                Boolean boolG2 = rzdVar.g(boolG);
                                                if (boolG2 == null) {
                                                    fB = Float.NaN;
                                                    f2 = f8;
                                                    fD = Float.NaN;
                                                } else {
                                                    f2 = f8;
                                                    fD = rzdVar.d();
                                                    fB = rzdVar.b(fD);
                                                }
                                                if (Float.isNaN(fB) || fC < f || fB3 < f) {
                                                    break;
                                                } else {
                                                    if (iIntValue == 97) {
                                                        fD += f12;
                                                        fB += f2;
                                                        iIntValue = 97;
                                                    }
                                                    float f13 = fB;
                                                    float f14 = fD;
                                                    rxbVar.a(fC, fB3, fB4, boolG.booleanValue(), boolG2.booleanValue(), f14, f13);
                                                    f7 = f14;
                                                    f9 = f7;
                                                    f8 = f13;
                                                    fB2 = f8;
                                                    rzdVar.q();
                                                    if (!rzdVar.o()) {
                                                        break;
                                                    } else {
                                                        if (rzdVar.p()) {
                                                            iIntValue = rzdVar.h().intValue();
                                                        }
                                                        f6 = f;
                                                        c3 = c;
                                                    }
                                                }
                                                break;
                                            case 67:
                                            case 99:
                                                float fC2 = rzdVar.c();
                                                float fB5 = rzdVar.b(fC2);
                                                float fB6 = rzdVar.b(fB5);
                                                float fB7 = rzdVar.b(fB6);
                                                float f15 = f7;
                                                float fB8 = rzdVar.b(fB7);
                                                float fB9 = rzdVar.b(fB8);
                                                if (Float.isNaN(fB9)) {
                                                    Log.e("SVGParser", a.K(c4, "Bad path coords for ", " path segment"));
                                                    break;
                                                } else {
                                                    if (iIntValue == 99) {
                                                        fB8 += f15;
                                                        fB9 += f8;
                                                        float f16 = fC2 + f15;
                                                        fB5 += f8;
                                                        fB7 += f8;
                                                        f3 = fB6 + f15;
                                                        f4 = f16;
                                                        iIntValue = 99;
                                                    } else {
                                                        f3 = fB6;
                                                        f4 = fC2;
                                                    }
                                                    float f17 = fB7;
                                                    float f18 = fB9;
                                                    c = 'm';
                                                    float f19 = fB8;
                                                    rxbVar.c(f4, fB5, f3, f17, f19, f18);
                                                    f9 = f3;
                                                    fB2 = f17;
                                                    f7 = f19;
                                                    f8 = f18;
                                                    rzdVar.q();
                                                    if (!rzdVar.o()) {
                                                    }
                                                }
                                                break;
                                            case 72:
                                            case 104:
                                                c2 = c3;
                                                float fC3 = rzdVar.c();
                                                if (Float.isNaN(fC3)) {
                                                    Log.e("SVGParser", a.K(c4, "Bad path coords for ", " path segment"));
                                                    break;
                                                } else {
                                                    if (iIntValue == 104) {
                                                        fC3 += f7;
                                                        iIntValue = 104;
                                                    }
                                                    f7 = fC3;
                                                    rxbVar.e(f7, f8);
                                                    c = c2;
                                                    f9 = f7;
                                                    rzdVar.q();
                                                    if (!rzdVar.o()) {
                                                    }
                                                }
                                                break;
                                            case 76:
                                            case 108:
                                                c2 = c3;
                                                float fC4 = rzdVar.c();
                                                float fB10 = rzdVar.b(fC4);
                                                if (Float.isNaN(fB10)) {
                                                    Log.e("SVGParser", a.K(c4, "Bad path coords for ", " path segment"));
                                                    break;
                                                } else {
                                                    if (iIntValue == 108) {
                                                        fC4 += f7;
                                                        fB10 += f8;
                                                        iIntValue = 108;
                                                    }
                                                    f7 = fC4;
                                                    f8 = fB10;
                                                    rxbVar.e(f7, f8);
                                                    fB2 = f8;
                                                    c = c2;
                                                    f9 = f7;
                                                    rzdVar.q();
                                                    if (!rzdVar.o()) {
                                                    }
                                                }
                                                break;
                                            case 77:
                                            case 109:
                                                float fC5 = rzdVar.c();
                                                float fB11 = rzdVar.b(fC5);
                                                if (Float.isNaN(fB11)) {
                                                    Log.e("SVGParser", a.K(c4, "Bad path coords for ", " path segment"));
                                                    break;
                                                } else {
                                                    if (iIntValue == 109) {
                                                        if (rxbVar.a != 0) {
                                                            fC5 += f7;
                                                            fB11 += f8;
                                                        }
                                                        f7 = fC5;
                                                        f8 = fB11;
                                                        iIntValue = 109;
                                                    } else {
                                                        f7 = fC5;
                                                        f8 = fB11;
                                                    }
                                                    rxbVar.f(f7, f8);
                                                    f11 = f7;
                                                    fB2 = f8;
                                                    f10 = fB2;
                                                    c = 'm';
                                                    iIntValue = iIntValue == 109 ? 108 : 76;
                                                    f9 = f11;
                                                    rzdVar.q();
                                                    if (!rzdVar.o()) {
                                                    }
                                                }
                                                break;
                                            case 81:
                                            case 113:
                                                float fC6 = rzdVar.c();
                                                fB2 = rzdVar.b(fC6);
                                                float fB12 = rzdVar.b(fB2);
                                                float fB13 = rzdVar.b(fB12);
                                                if (Float.isNaN(fB13)) {
                                                    Log.e("SVGParser", a.K(c4, "Bad path coords for ", " path segment"));
                                                    break;
                                                } else {
                                                    if (iIntValue == 113) {
                                                        fB12 += f7;
                                                        fB13 += f8;
                                                        fC6 += f7;
                                                        fB2 += f8;
                                                        iIntValue = 113;
                                                    }
                                                    f7 = fB12;
                                                    f8 = fB13;
                                                    f9 = fC6;
                                                    rxbVar.g(f9, fB2, f7, f8);
                                                    c = 'm';
                                                    rzdVar.q();
                                                    if (!rzdVar.o()) {
                                                    }
                                                }
                                                break;
                                            case 83:
                                            case 115:
                                                float f20 = (f8 + f8) - fB2;
                                                float f21 = (f7 + f7) - f9;
                                                float fC7 = rzdVar.c();
                                                float fB14 = rzdVar.b(fC7);
                                                float fB15 = rzdVar.b(fB14);
                                                float fB16 = rzdVar.b(fB15);
                                                if (Float.isNaN(fB16)) {
                                                    Log.e("SVGParser", a.K(c4, "Bad path coords for ", " path segment"));
                                                    break;
                                                } else {
                                                    if (iIntValue == 115) {
                                                        fB15 += f7;
                                                        fB16 += f8;
                                                        fB14 += f8;
                                                        f5 = fC7 + f7;
                                                        iIntValue = 115;
                                                    } else {
                                                        f5 = fC7;
                                                    }
                                                    float f22 = fB16;
                                                    float f23 = fB15;
                                                    float f24 = fB14;
                                                    rxbVar.c(f21, f20, f5, f24, f23, f22);
                                                    f9 = f5;
                                                    fB2 = f24;
                                                    f7 = f23;
                                                    f8 = f22;
                                                    c = 'm';
                                                    rzdVar.q();
                                                    if (!rzdVar.o()) {
                                                    }
                                                }
                                                break;
                                            case 84:
                                            case 116:
                                                fB2 = (f8 + f8) - fB2;
                                                f9 = (f7 + f7) - f9;
                                                float fC8 = rzdVar.c();
                                                float fB17 = rzdVar.b(fC8);
                                                if (Float.isNaN(fB17)) {
                                                    Log.e("SVGParser", a.K(c4, "Bad path coords for ", " path segment"));
                                                    break;
                                                } else {
                                                    if (iIntValue == 116) {
                                                        fC8 += f7;
                                                        fB17 += f8;
                                                        iIntValue = 116;
                                                    }
                                                    f7 = fC8;
                                                    f8 = fB17;
                                                    rxbVar.g(f9, fB2, f7, f8);
                                                    c = 'm';
                                                    rzdVar.q();
                                                    if (!rzdVar.o()) {
                                                    }
                                                }
                                                break;
                                            case 86:
                                            case 118:
                                                float fC9 = rzdVar.c();
                                                if (Float.isNaN(fC9)) {
                                                    Log.e("SVGParser", a.K(c4, "Bad path coords for ", " path segment"));
                                                    break;
                                                } else {
                                                    if (iIntValue == 118) {
                                                        fC9 += f8;
                                                        iIntValue = 118;
                                                    }
                                                    f8 = fC9;
                                                    rxbVar.e(f7, f8);
                                                    c = c3;
                                                    fB2 = f8;
                                                    rzdVar.q();
                                                    if (!rzdVar.o()) {
                                                    }
                                                }
                                                break;
                                            case 90:
                                            case 122:
                                                rxbVar.b();
                                                c = c3;
                                                f8 = f10;
                                                fB2 = f8;
                                                f7 = f11;
                                                f9 = f7;
                                                rzdVar.q();
                                                if (!rzdVar.o()) {
                                                }
                                                break;
                                        }
                                    }
                                }
                                rxaVar.a = rxbVar;
                            }
                        }
                        i2++;
                        f6 = f;
                        i = 77;
                    }
                    this.b.b(rxaVar);
                    return;
                case 14:
                    if (this.b == null) {
                        throw new SAXException("Invalid document. Root element must be <svg>");
                    }
                    rxd rxdVar = new rxd();
                    rxdVar.t = this.a;
                    rxdVar.u = this.b;
                    A(rxdVar, attributes);
                    C(rxdVar, attributes);
                    z(rxdVar, attributes);
                    E(rxdVar, attributes);
                    for (int i3 = 0; i3 < attributes.getLength(); i3++) {
                        String strTrim5 = attributes.getValue(i3).trim();
                        int iOrdinal3 = rzb.a(attributes.getLocalName(i3)).ordinal();
                        if (iOrdinal3 == 25) {
                            rxdVar.g = a(strTrim5);
                            if (rxdVar.g.e()) {
                                throw new SAXException("Invalid <pattern> element. height cannot be negative");
                            }
                        } else if (iOrdinal3 != 26) {
                            switch (iOrdinal3) {
                                case 44:
                                    if (!"objectBoundingBox".equals(strTrim5)) {
                                        if (!"userSpaceOnUse".equals(strTrim5)) {
                                            throw new SAXException("Invalid value for attribute patternContentUnits");
                                        }
                                        rxdVar.b = true;
                                        break;
                                    } else {
                                        rxdVar.b = false;
                                        break;
                                    }
                                case 45:
                                    rxdVar.c = G(strTrim5);
                                    break;
                                case 46:
                                    if (!"objectBoundingBox".equals(strTrim5)) {
                                        if (!"userSpaceOnUse".equals(strTrim5)) {
                                            throw new SAXException("Invalid value for attribute patternUnits");
                                        }
                                        rxdVar.a = true;
                                        break;
                                    } else {
                                        rxdVar.a = false;
                                        break;
                                    }
                                default:
                                    switch (iOrdinal3) {
                                        case 81:
                                            rxdVar.f = a(strTrim5);
                                            if (rxdVar.f.e()) {
                                                throw new SAXException("Invalid <pattern> element. width cannot be negative");
                                            }
                                            break;
                                        case 82:
                                            rxdVar.d = a(strTrim5);
                                            break;
                                        case 83:
                                            rxdVar.e = a(strTrim5);
                                            break;
                                    }
                            }
                        } else if ("http://www.w3.org/1999/xlink".equals(attributes.getURI(i3))) {
                            rxdVar.h = strTrim5;
                        }
                    }
                    this.b.b(rxdVar);
                    this.b = rxdVar;
                    return;
                case 15:
                    rxo rxoVar4 = this.b;
                    if (rxoVar4 == null) {
                        throw new SAXException("Invalid document. Root element must be <svg>");
                    }
                    rxf rxfVar = new rxf();
                    rxfVar.t = this.a;
                    rxfVar.u = rxoVar4;
                    A(rxfVar, attributes);
                    C(rxfVar, attributes);
                    I(rxfVar, attributes);
                    z(rxfVar, attributes);
                    B(rxfVar, attributes, "polygon");
                    this.b.b(rxfVar);
                    return;
                case 16:
                    rxo rxoVar5 = this.b;
                    if (rxoVar5 == null) {
                        throw new SAXException("Invalid document. Root element must be <svg>");
                    }
                    rxe rxeVar = new rxe();
                    rxeVar.t = this.a;
                    rxeVar.u = rxoVar5;
                    A(rxeVar, attributes);
                    C(rxeVar, attributes);
                    I(rxeVar, attributes);
                    z(rxeVar, attributes);
                    B(rxeVar, attributes, "polyline");
                    this.b.b(rxeVar);
                    return;
                case 17:
                    if (this.b == null) {
                        throw new SAXException("Invalid document. Root element must be <svg>");
                    }
                    rxv rxvVar = new rxv();
                    rxvVar.t = this.a;
                    rxvVar.u = this.b;
                    A(rxvVar, attributes);
                    C(rxvVar, attributes);
                    H(rxvVar, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim6 = attributes.getValue(i2).trim();
                        int iOrdinal4 = rzb.a(attributes.getLocalName(i2)).ordinal();
                        if (iOrdinal4 == 6) {
                            rxvVar.f = a(strTrim6);
                        } else if (iOrdinal4 == 7) {
                            rxvVar.g = a(strTrim6);
                        } else if (iOrdinal4 == 11) {
                            rxvVar.i = a(strTrim6);
                        } else if (iOrdinal4 == 12) {
                            rxvVar.j = a(strTrim6);
                        } else if (iOrdinal4 != 49) {
                            continue;
                        } else {
                            rxvVar.h = a(strTrim6);
                            if (rxvVar.h.e()) {
                                throw new SAXException("Invalid <radialGradient> element. r cannot be negative");
                            }
                        }
                        i2++;
                    }
                    this.b.b(rxvVar);
                    this.b = rxvVar;
                    return;
                case 18:
                    rxo rxoVar6 = this.b;
                    if (rxoVar6 == null) {
                        throw new SAXException("Invalid document. Root element must be <svg>");
                    }
                    rxg rxgVar = new rxg();
                    rxgVar.t = this.a;
                    rxgVar.u = rxoVar6;
                    A(rxgVar, attributes);
                    C(rxgVar, attributes);
                    I(rxgVar, attributes);
                    z(rxgVar, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim7 = attributes.getValue(i2).trim();
                        int iOrdinal5 = rzb.a(attributes.getLocalName(i2)).ordinal();
                        if (iOrdinal5 == 25) {
                            rxgVar.d = a(strTrim7);
                            if (rxgVar.d.e()) {
                                throw new SAXException("Invalid <rect> element. height cannot be negative");
                            }
                        } else if (iOrdinal5 == 56) {
                            rxgVar.f = a(strTrim7);
                            if (rxgVar.f.e()) {
                                throw new SAXException("Invalid <rect> element. rx cannot be negative");
                            }
                        } else if (iOrdinal5 != 57) {
                            switch (iOrdinal5) {
                                case 81:
                                    rxgVar.c = a(strTrim7);
                                    if (rxgVar.c.e()) {
                                        throw new SAXException("Invalid <rect> element. width cannot be negative");
                                    }
                                    break;
                                case 82:
                                    rxgVar.a = a(strTrim7);
                                    break;
                                case 83:
                                    rxgVar.b = a(strTrim7);
                                    break;
                            }
                        } else {
                            rxgVar.g = a(strTrim7);
                            if (rxgVar.g.e()) {
                                throw new SAXException("Invalid <rect> element. ry cannot be negative");
                            }
                        }
                        i2++;
                    }
                    this.b.b(rxgVar);
                    return;
                case 19:
                    rxo rxoVar7 = this.b;
                    if (rxoVar7 == null) {
                        throw new SAXException("Invalid document. Root element must be <svg>");
                    }
                    rxh rxhVar = new rxh();
                    rxhVar.t = this.a;
                    rxhVar.u = rxoVar7;
                    A(rxhVar, attributes);
                    C(rxhVar, attributes);
                    this.b.b(rxhVar);
                    this.b = rxhVar;
                    return;
                case 20:
                    rxo rxoVar8 = this.b;
                    if (rxoVar8 == null) {
                        throw new SAXException("Invalid document. Root element must be <svg>");
                    }
                    if (!(rxoVar8 instanceof rwp)) {
                        throw new SAXException("Invalid document. <stop> elements are only valid inside <linearGradiant> or <radialGradient> elements.");
                    }
                    rxi rxiVar = new rxi();
                    rxiVar.t = this.a;
                    rxiVar.u = rxoVar8;
                    A(rxiVar, attributes);
                    C(rxiVar, attributes);
                    for (int i4 = 0; i4 < attributes.getLength(); i4++) {
                        String strTrim8 = attributes.getValue(i4).trim();
                        if (rzb.a(attributes.getLocalName(i4)).ordinal() == 39) {
                            if (strTrim8.length() == 0) {
                                throw new SAXException("Invalid offset value in <stop> (empty string)");
                            }
                            int length = strTrim8.length();
                            if (strTrim8.charAt(strTrim8.length() - 1) == '%') {
                                length--;
                                z = true;
                            } else {
                                z = false;
                            }
                            try {
                                float F = F(strTrim8, length);
                                float f25 = 100.0f;
                                if (z) {
                                    F /= 100.0f;
                                }
                                if (F < 0.0f) {
                                    f25 = 0.0f;
                                } else if (F <= 100.0f) {
                                    f25 = F;
                                }
                                rxiVar.a = Float.valueOf(f25);
                            } catch (NumberFormatException e) {
                                throw new SAXException("Invalid offset value in <stop>: ".concat(String.valueOf(strTrim8)), e);
                            }
                        }
                    }
                    this.b.b(rxiVar);
                    this.b = rxiVar;
                    return;
                case 21:
                    if (this.b == null) {
                        throw new SAXException("Invalid document. Root element must be <svg>");
                    }
                    String str4 = "all";
                    boolean zEquals = true;
                    while (i2 < attributes.getLength()) {
                        String strTrim9 = attributes.getValue(i2).trim();
                        int iOrdinal6 = rzb.a(attributes.getLocalName(i2)).ordinal();
                        if (iOrdinal6 == 38) {
                            str4 = strTrim9;
                        } else if (iOrdinal6 == 77) {
                            zEquals = strTrim9.equals("text/css");
                        }
                        i2++;
                    }
                    if (zEquals) {
                        rvx rvxVar = rvx.screen;
                        rvw rvwVar = new rvw(str4);
                        rvwVar.l();
                        List listB = rwc.b(rvwVar);
                        if (!rvwVar.o()) {
                            throw new SAXException("Invalid @media type list");
                        }
                        if (rwc.c(listB, rvxVar)) {
                            this.h = true;
                            return;
                        }
                    }
                    this.c = true;
                    this.d = 1;
                    return;
                case 22:
                    if (this.b == null) {
                        throw new SAXException("Invalid document. Root element must be <svg>");
                    }
                    rxx rxxVar = new rxx();
                    rxxVar.t = this.a;
                    rxxVar.u = this.b;
                    A(rxxVar, attributes);
                    C(rxxVar, attributes);
                    I(rxxVar, attributes);
                    z(rxxVar, attributes);
                    this.b.b(rxxVar);
                    this.b = rxxVar;
                    return;
                case 23:
                    if (this.b == null) {
                        throw new SAXException("Invalid document. Root element must be <svg>");
                    }
                    rxy rxyVar = new rxy();
                    rxyVar.t = this.a;
                    rxyVar.u = this.b;
                    A(rxyVar, attributes);
                    C(rxyVar, attributes);
                    z(rxyVar, attributes);
                    E(rxyVar, attributes);
                    this.b.b(rxyVar);
                    this.b = rxyVar;
                    return;
                case 24:
                    if (this.b == null) {
                        throw new SAXException("Invalid document. Root element must be <svg>");
                    }
                    ryb rybVar = new ryb();
                    rybVar.t = this.a;
                    rybVar.u = this.b;
                    A(rybVar, attributes);
                    C(rybVar, attributes);
                    I(rybVar, attributes);
                    z(rybVar, attributes);
                    D(rybVar, attributes);
                    this.b.b(rybVar);
                    this.b = rybVar;
                    return;
                case 25:
                    if (this.b == null) {
                        throw new SAXException("Invalid document. Root element must be <svg>");
                    }
                    rye ryeVar = new rye();
                    ryeVar.t = this.a;
                    ryeVar.u = this.b;
                    A(ryeVar, attributes);
                    C(ryeVar, attributes);
                    z(ryeVar, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim10 = attributes.getValue(i2).trim();
                        int iOrdinal7 = rzb.a(attributes.getLocalName(i2)).ordinal();
                        if (iOrdinal7 != 26) {
                            if (iOrdinal7 == 61) {
                                ryeVar.b = a(strTrim10);
                            }
                        } else if ("http://www.w3.org/1999/xlink".equals(attributes.getURI(i2))) {
                            ryeVar.a = strTrim10;
                        }
                        i2++;
                    }
                    this.b.b(ryeVar);
                    this.b = ryeVar;
                    rxo rxoVar9 = ryeVar.u;
                    if (rxoVar9 instanceof ryb) {
                        ryeVar.c = (ryb) rxoVar9;
                        return;
                    } else {
                        ryeVar.c = ((ryc) rxoVar9).m();
                        return;
                    }
                case 27:
                    rxo rxoVar10 = this.b;
                    if (rxoVar10 == null) {
                        throw new SAXException("Invalid document. Root element must be <svg>");
                    }
                    if (!(rxoVar10 instanceof ryd)) {
                        throw new SAXException("Invalid document. <tref> elements are only valid inside <text> or <tspan> elements.");
                    }
                    rxz rxzVar = new rxz();
                    rxzVar.t = this.a;
                    rxzVar.u = this.b;
                    A(rxzVar, attributes);
                    C(rxzVar, attributes);
                    z(rxzVar, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim11 = attributes.getValue(i2).trim();
                        if (rzb.a(attributes.getLocalName(i2)).ordinal() == 26 && "http://www.w3.org/1999/xlink".equals(attributes.getURI(i2))) {
                            rxzVar.a = strTrim11;
                        }
                        i2++;
                    }
                    this.b.b(rxzVar);
                    rxo rxoVar11 = rxzVar.u;
                    if (rxoVar11 instanceof ryb) {
                        rxzVar.b = (ryb) rxoVar11;
                        return;
                    } else {
                        rxzVar.b = ((ryc) rxoVar11).m();
                        return;
                    }
                case 28:
                    rxo rxoVar12 = this.b;
                    if (rxoVar12 == null) {
                        throw new SAXException("Invalid document. Root element must be <svg>");
                    }
                    if (!(rxoVar12 instanceof ryd)) {
                        throw new SAXException("Invalid document. <tspan> elements are only valid inside <text> or other <tspan> elements.");
                    }
                    rya ryaVar = new rya();
                    ryaVar.t = this.a;
                    ryaVar.u = this.b;
                    A(ryaVar, attributes);
                    C(ryaVar, attributes);
                    z(ryaVar, attributes);
                    D(ryaVar, attributes);
                    this.b.b(ryaVar);
                    this.b = ryaVar;
                    rxo rxoVar13 = ryaVar.u;
                    if (rxoVar13 instanceof ryb) {
                        ryaVar.a = (ryb) rxoVar13;
                        return;
                    } else {
                        ryaVar.a = ((ryc) rxoVar13).m();
                        return;
                    }
                case 29:
                    if (this.b == null) {
                        throw new SAXException("Invalid document. Root element must be <svg>");
                    }
                    ryi ryiVar = new ryi();
                    ryiVar.t = this.a;
                    ryiVar.u = this.b;
                    A(ryiVar, attributes);
                    C(ryiVar, attributes);
                    I(ryiVar, attributes);
                    z(ryiVar, attributes);
                    while (i2 < attributes.getLength()) {
                        String strTrim12 = attributes.getValue(i2).trim();
                        int iOrdinal8 = rzb.a(attributes.getLocalName(i2)).ordinal();
                        if (iOrdinal8 == 25) {
                            ryiVar.f = a(strTrim12);
                            if (ryiVar.f.e()) {
                                throw new SAXException("Invalid <use> element. height cannot be negative");
                            }
                        } else if (iOrdinal8 != 26) {
                            switch (iOrdinal8) {
                                case 81:
                                    ryiVar.e = a(strTrim12);
                                    if (ryiVar.e.e()) {
                                        throw new SAXException("Invalid <use> element. width cannot be negative");
                                    }
                                    break;
                                case 82:
                                    ryiVar.c = a(strTrim12);
                                    break;
                                case 83:
                                    ryiVar.d = a(strTrim12);
                                    break;
                            }
                        } else if ("http://www.w3.org/1999/xlink".equals(attributes.getURI(i2))) {
                            ryiVar.a = strTrim12;
                        }
                        i2++;
                    }
                    this.b.b(ryiVar);
                    this.b = ryiVar;
                    return;
                case 30:
                    if (this.b == null) {
                        throw new SAXException("Invalid document. Root element must be <svg>");
                    }
                    ryj ryjVar = new ryj();
                    ryjVar.t = this.a;
                    ryjVar.u = this.b;
                    A(ryjVar, attributes);
                    z(ryjVar, attributes);
                    E(ryjVar, attributes);
                    this.b.b(ryjVar);
                    this.b = ryjVar;
                    return;
                default:
                    this.c = true;
                    this.d = 1;
                    return;
            }
        }
    }

    @Override // org.xml.sax.helpers.DefaultHandler, org.xml.sax.ContentHandler
    public final void endDocument() {
    }
}
