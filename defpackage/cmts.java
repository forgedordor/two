package defpackage;

import android.content.ContentValues;
import android.util.ArrayMap;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import java.io.IOException;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmts {
    public static final /* synthetic */ int a = 0;
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/sms/common/ApnsXmlProcessor");
    private static final Map c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        ArrayMap arrayMap = new ArrayMap();
        c = arrayMap;
        arrayMap.put("mcc", "mcc");
        arrayMap.put("mnc", "mnc");
        arrayMap.put("carrier", "name");
        arrayMap.put("apn", "apn");
        arrayMap.put("mmsc", "mmsc");
        arrayMap.put("mmsproxy", "mmsproxy");
        arrayMap.put("mmsport", "mmsport");
        arrayMap.put(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE);
        arrayMap.put("user", "user");
        arrayMap.put("password", "password");
        arrayMap.put("authtype", "authtype");
        arrayMap.put("mvno_match_data", "mvno_match_data");
        arrayMap.put("mvno_type", "mvno_type");
        arrayMap.put("protocol", "protocol");
        arrayMap.put("bearer", "bearer");
        arrayMap.put("server", "server");
        arrayMap.put("roaming_protocol", "roaming_protocol");
        arrayMap.put("proxy", "proxy");
        arrayMap.put("port", "port");
        arrayMap.put("carrier_enabled", "carrier_enabled");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(crmx crmxVar, StringBuilder sb, XmlPullParser xmlPullParser, cmur cmurVar) throws XmlPullParserException {
        String str;
        int i;
        Boolean boolValueOf;
        String str2 = "authtype";
        try {
            if (c(xmlPullParser) != 2) {
                throw new XmlPullParserException("ApnsXmlProcessor: expecting start tag @" + d(sb, xmlPullParser));
            }
            ContentValues contentValues = new ContentValues();
            String name = xmlPullParser.getName();
            if (!"apns".equals(name)) {
                if (!"mms_config".equals(name) && !"motorola_config_override".equals(name) && !"huawei_config_override".equals(name) && !"lge_config_override".equals(name)) {
                    return;
                }
                b(crmxVar, sb, xmlPullParser, cmurVar);
                return;
            }
            for (int i2 = 2; c(xmlPullParser) == i2; i2 = 2) {
                String name2 = xmlPullParser.getName();
                if ("apn".equals(name2)) {
                    cqaz.l(contentValues);
                    contentValues.clear();
                    for (int i3 = 0; i3 < xmlPullParser.getAttributeCount(); i3++) {
                        String str3 = (String) c.get(xmlPullParser.getAttributeName(i3));
                        if (str3 != null) {
                            contentValues.put(str3, xmlPullParser.getAttributeValue(i3));
                        }
                    }
                    contentValues.put("numeric", crmxVar.l(contentValues.getAsString("mcc"), contentValues.getAsString("mnc")));
                    String asString = contentValues.getAsString(str2);
                    if (asString != null) {
                        i = 0;
                        contentValues.put(str2, e(asString, -1, "apn authtype", sb, xmlPullParser));
                    } else {
                        i = 0;
                    }
                    String asString2 = contentValues.getAsString("carrier_enabled");
                    if (asString2 != null) {
                        try {
                            boolValueOf = Boolean.valueOf(Boolean.parseBoolean(asString2));
                            str = str2;
                        } catch (Exception unused) {
                            ekrw ekrwVarI = b.i();
                            ekrwVarI.X(eksq.a, "Bugle");
                            str = str2;
                            ((ekrd) ((ekrd) ekrwVarI).h("com/google/android/apps/messaging/shared/sms/common/ApnsXmlProcessor", "parseBoolean", 188, "ApnsXmlProcessor.java")).I("Invalid value %sfor%s @%s", asString2, "apn carrierEnabled", d(sb, xmlPullParser));
                            boolValueOf = null;
                        }
                        contentValues.put("carrier_enabled", boolValueOf);
                    } else {
                        str = str2;
                    }
                    String asString3 = contentValues.getAsString("bearer");
                    if (asString3 != null) {
                        contentValues.put("bearer", e(asString3, Integer.valueOf(i), "apn bearer", sb, xmlPullParser));
                    }
                    if (xmlPullParser.next() != 3) {
                        throw new XmlPullParserException("Apn: expecting end tag @".concat(d(sb, xmlPullParser)));
                    }
                } else {
                    str = str2;
                    if ("mms_config".equals(name2)) {
                        b(crmxVar, sb, xmlPullParser, cmurVar);
                    }
                }
                str2 = str;
            }
        } catch (IOException e) {
            ekrw ekrwVarI2 = b.i();
            ekrwVarI2.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ((ekrd) ekrwVarI2).g(e)).h("com/google/android/apps/messaging/shared/sms/common/ApnsXmlProcessor", "process", 166, "ApnsXmlProcessor.java")).t("ApnsXmlProcessor: I/O failure %s", e);
        } catch (XmlPullParserException e2) {
            ekrw ekrwVarI3 = b.i();
            ekrwVarI3.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ((ekrd) ekrwVarI3).g(e2)).h("com/google/android/apps/messaging/shared/sms/common/ApnsXmlProcessor", "process", 168, "ApnsXmlProcessor.java")).t("ApnsXmlProcessor: parsing failure %s", e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void b(crmx crmxVar, StringBuilder sb, XmlPullParser xmlPullParser, cmur cmurVar) throws XmlPullParserException, IOException {
        String text;
        char c2;
        String strL = crmxVar == null ? null : crmxVar.l(xmlPullParser.getAttributeValue(null, "mcc"), xmlPullParser.getAttributeValue(null, "mnc"));
        while (true) {
            int next = xmlPullParser.next();
            int i = 4;
            if (next != 4) {
                if (next != 2) {
                    if (next != 3) {
                        throw new XmlPullParserException("MmsConfig: expecting start or end tag @".concat(d(sb, xmlPullParser)));
                    }
                    return;
                }
                String attributeValue = xmlPullParser.getAttributeValue(null, "name");
                String name = xmlPullParser.getName();
                int next2 = xmlPullParser.next();
                if (next2 == 4) {
                    text = xmlPullParser.getText();
                    next2 = xmlPullParser.next();
                } else {
                    text = null;
                }
                if (next2 != 3) {
                    throw new XmlPullParserException("ApnsXmlProcessor: expecting end tag @".concat(d(sb, xmlPullParser)));
                }
                if (strL != null && attributeValue != null && text != null) {
                    int iHashCode = name.hashCode();
                    if (iHashCode == -891985903) {
                        if (name.equals("string")) {
                            c2 = 2;
                        }
                        if (c2 == 0) {
                        }
                        cmuh.x(cmurVar.a, i, attributeValue, text);
                    } else if (iHashCode != 104431) {
                        c2 = (iHashCode == 3029738 && name.equals("bool")) ? (char) 1 : (char) 65535;
                        if (c2 == 0) {
                            i = 1;
                        } else if (c2 == 1) {
                            i = 2;
                        } else if (c2 != 2) {
                            i = 7;
                        }
                        cmuh.x(cmurVar.a, i, attributeValue, text);
                    } else {
                        if (name.equals("int")) {
                            c2 = 0;
                        }
                        if (c2 == 0) {
                        }
                        cmuh.x(cmurVar.a, i, attributeValue, text);
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final int c(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                return next;
            }
        } while (next != 1);
        return 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final String d(StringBuilder sb, XmlPullParser xmlPullParser) throws XmlPullParserException {
        sb.setLength(0);
        if (xmlPullParser == null) {
            return "Unknown";
        }
        try {
            int eventType = xmlPullParser.getEventType();
            sb.append(eventType != 0 ? eventType != 1 ? eventType != 2 ? eventType != 3 ? eventType != 4 ? Integer.toString(eventType) : "TEXT" : "END_TAG" : "START_TAG" : "END_DOCUMENT" : "START_DOCUMENT");
            if (eventType == 2 || eventType == 3 || eventType == 4) {
                sb.append('<');
                sb.append(xmlPullParser.getName());
                for (int i = 0; i < xmlPullParser.getAttributeCount(); i++) {
                    sb.append(' ');
                    sb.append(xmlPullParser.getAttributeName(i));
                    sb.append('=');
                    sb.append(xmlPullParser.getAttributeValue(i));
                }
                sb.append("/>");
            }
            return sb.toString();
        } catch (XmlPullParserException e) {
            ekrw ekrwVarI = b.i();
            ekrwVarI.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ((ekrd) ekrwVarI).g(e)).h("com/google/android/apps/messaging/shared/sms/common/ApnsXmlProcessor", "xmlParserDebugContext", 232, "ApnsXmlProcessor.java")).t("xmlParserDebugContext: %s", e);
            return "Unknown";
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final Integer e(String str, Integer num, String str2, StringBuilder sb, XmlPullParser xmlPullParser) {
        try {
            return Integer.valueOf(Integer.parseInt(str));
        } catch (Exception unused) {
            ekrw ekrwVarI = b.i();
            ekrwVarI.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ekrwVarI).h("com/google/android/apps/messaging/shared/sms/common/ApnsXmlProcessor", "parseInt", 177, "ApnsXmlProcessor.java")).I("Invalid value %sfor%s @%s", str, str2, d(sb, xmlPullParser));
            return num;
        }
    }
}
