package defpackage;

import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import com.google.android.rcs.client.messaging.data.ContentType;
import com.google.android.rcs.client.messaging.data.LocationInformation;
import j$.time.Instant;
import java.io.IOException;
import java.io.InputStream;
import java.io.StringWriter;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class efnj implements efoe {
    public static final ContentType a = efne.c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02c9, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x01b4, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static LocationInformation c(InputStream inputStream) throws XmlPullParserException, efoc {
        String str;
        String str2;
        String str3;
        String str4;
        int i;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9 = "location-info";
        String str10 = "geopriv";
        String str11 = "rcspushlocation";
        String str12 = "rcsenvelope";
        String str13 = "";
        try {
            XmlPullParser xmlPullParserE = efod.e();
            xmlPullParserE.setInput(inputStream, "UTF-8");
            int iA = efod.a(xmlPullParserE);
            String name = xmlPullParserE.getName();
            if (!"rcsenvelope".equals(name)) {
                throw new efng("Invalid start tag for XML: Geolocation");
            }
            efhv efhvVar = new efhv();
            String attributeValue = xmlPullParserE.getAttributeValue("", "entity");
            if (attributeValue != null) {
                efhvVar.b(attributeValue);
            }
            while (true) {
                if (iA == 3) {
                    if (str12.equals(name)) {
                        return efhvVar.j();
                    }
                    iA = 3;
                }
                if (iA == 1) {
                    throw new efng("Incomplete XML for: Geolocation");
                }
                if (iA == 2 && str11.equals(name)) {
                    String attributeValue2 = xmlPullParserE.getAttributeValue(str13, "id");
                    String attributeValue3 = xmlPullParserE.getAttributeValue(str13, ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LABEL);
                    if (attributeValue2 != null) {
                        efhvVar.d(attributeValue2);
                    }
                    if (attributeValue3 != null) {
                        efhvVar.e(attributeValue3);
                    }
                    int iA2 = efod.a(xmlPullParserE);
                    String name2 = xmlPullParserE.getName();
                    int i2 = 3;
                    while (true) {
                        if (iA2 == i2) {
                            if (!str11.equals(name2)) {
                                iA2 = 3;
                            }
                        }
                        String str14 = str11;
                        if (iA2 == 1) {
                            throw new efng("Incomplete XML for:".concat(String.valueOf(LocationInformation.class.getName())));
                        }
                        if (iA2 != 2) {
                            str = str9;
                            str2 = str10;
                            str3 = str12;
                            str4 = str13;
                            i = 3;
                        } else if (str10.equals(name2)) {
                            int iA3 = efod.a(xmlPullParserE);
                            str3 = str12;
                            String name3 = xmlPullParserE.getName();
                            str4 = str13;
                            int i3 = 3;
                            while (true) {
                                if (iA3 == i3) {
                                    if (str10.equals(name3)) {
                                        str = str9;
                                        str2 = str10;
                                        i = 3;
                                        break;
                                    }
                                    iA3 = 3;
                                }
                                if (iA3 == 1) {
                                    throw new efng("Incomplete XML for:".concat(String.valueOf(LocationInformation.class.getName())));
                                }
                                if (iA3 == 2) {
                                    if (str9.equals(name3)) {
                                        int iA4 = efod.a(xmlPullParserE);
                                        String name4 = xmlPullParserE.getName();
                                        while (true) {
                                            if (iA4 == 3) {
                                                if (str9.equals(name4)) {
                                                    str5 = str9;
                                                    str6 = str10;
                                                    break;
                                                }
                                                iA4 = 3;
                                            }
                                            if (iA4 == 1) {
                                                throw new efng("Incomplete XML for:".concat(String.valueOf(LocationInformation.class.getName())));
                                            }
                                            if (iA4 == 2) {
                                                if ("Circle".equals(name4)) {
                                                    try {
                                                        int iA5 = efod.a(xmlPullParserE);
                                                        str7 = str9;
                                                        String name5 = xmlPullParserE.getName();
                                                        str8 = str10;
                                                        while (true) {
                                                            if (iA5 == 3) {
                                                                if ("Circle".equals(name5)) {
                                                                    break;
                                                                }
                                                                iA5 = 3;
                                                            }
                                                            if (iA5 == 1) {
                                                                throw new efng("Incomplete XML for:" + LocationInformation.class.getName());
                                                            }
                                                            if (iA5 == 2) {
                                                                if ("radius".equals(name5)) {
                                                                    String strD = efod.d(xmlPullParserE);
                                                                    efod.g("radius", strD);
                                                                    efhvVar.h(Double.parseDouble(strD));
                                                                } else if ("pos".equals(name5)) {
                                                                    String strD2 = efod.d(xmlPullParserE);
                                                                    efod.g("pos", strD2);
                                                                    f(efhvVar, strD2);
                                                                }
                                                            }
                                                            iA5 = efod.a(xmlPullParserE);
                                                            name5 = xmlPullParserE.getName();
                                                        }
                                                    } catch (NumberFormatException e) {
                                                        throw new efnh("radius", e);
                                                    }
                                                } else {
                                                    str7 = str9;
                                                    str8 = str10;
                                                }
                                                if ("Point".equals(name4)) {
                                                    int iA6 = efod.a(xmlPullParserE);
                                                    String name6 = xmlPullParserE.getName();
                                                    while (true) {
                                                        if (iA6 == 3) {
                                                            if (!"Point".equals(name6)) {
                                                                iA6 = 3;
                                                            }
                                                        }
                                                        if (iA6 == 1) {
                                                            throw new efng("Incomplete XML for:".concat(String.valueOf(LocationInformation.class.getName())));
                                                        }
                                                        if (iA6 == 2 && "pos".equals(name6)) {
                                                            String strD3 = efod.d(xmlPullParserE);
                                                            efod.g("pos", strD3);
                                                            f(efhvVar, strD3);
                                                        }
                                                        iA6 = efod.a(xmlPullParserE);
                                                        name6 = xmlPullParserE.getName();
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            } else {
                                                str7 = str9;
                                                str8 = str10;
                                            }
                                            iA4 = efod.a(xmlPullParserE);
                                            name4 = xmlPullParserE.getName();
                                            str9 = str7;
                                            str10 = str8;
                                        }
                                    } else {
                                        str5 = str9;
                                        str6 = str10;
                                        if ("usage-rules".equals(name3)) {
                                            int iA7 = efod.a(xmlPullParserE);
                                            String name7 = xmlPullParserE.getName();
                                            i3 = 3;
                                            while (true) {
                                                if (iA7 == 3) {
                                                    if ("usage-rules".equals(name7)) {
                                                        break;
                                                    }
                                                    iA7 = 3;
                                                }
                                                if (iA7 == 1) {
                                                    throw new efng("Incomplete XML for:".concat(String.valueOf(LocationInformation.class.getName())));
                                                }
                                                if (iA7 == 2 && "retention-expiry".equals(name7)) {
                                                    String strD4 = efod.d(xmlPullParserE);
                                                    efod.g("retention-expiry", strD4);
                                                    if (strD4.endsWith("z") || strD4.endsWith("Z")) {
                                                        efhvVar.c(efod.c("retention-expiry", strD4));
                                                    }
                                                }
                                                iA7 = efod.a(xmlPullParserE);
                                                name7 = xmlPullParserE.getName();
                                            }
                                        }
                                    }
                                    i3 = 3;
                                } else {
                                    str5 = str9;
                                    str6 = str10;
                                    i3 = 3;
                                }
                                iA3 = efod.a(xmlPullParserE);
                                name3 = xmlPullParserE.getName();
                                str9 = str5;
                                str10 = str6;
                            }
                        } else {
                            str = str9;
                            str2 = str10;
                            str3 = str12;
                            str4 = str13;
                            i = 3;
                            if ("timestamp".equals(name2)) {
                                String strD5 = efod.d(xmlPullParserE);
                                efod.g("timestamp", strD5);
                                if (strD5.endsWith("z") || strD5.endsWith("Z")) {
                                    efhvVar.i(efod.c("timestamp", strD5));
                                }
                            }
                        }
                        iA2 = efod.a(xmlPullParserE);
                        name2 = xmlPullParserE.getName();
                        i2 = i;
                        str11 = str14;
                        str12 = str3;
                        str13 = str4;
                        str9 = str;
                        str10 = str2;
                    }
                }
                iA = efod.a(xmlPullParserE);
                name = xmlPullParserE.getName();
                str11 = str11;
                str12 = str12;
                str13 = str13;
                str9 = str9;
                str10 = str10;
            }
        } catch (IOException | RuntimeException | XmlPullParserException e2) {
            throw new efoc("Error deserializing LocationInformation", e2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String d(LocationInformation locationInformation) {
        return locationInformation.a() + " " + locationInformation.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String e(LocationInformation locationInformation) throws Throwable {
        StringWriter stringWriter;
        try {
            StringWriter stringWriter2 = new StringWriter();
            try {
                XmlSerializer xmlSerializerNewSerializer = XmlPullParserFactory.newInstance().newSerializer();
                xmlSerializerNewSerializer.setOutput(stringWriter2);
                xmlSerializerNewSerializer.setPrefix("", "urn:gsma:params:xml:ns:rcs:rcs:geolocation");
                stringWriter = stringWriter2;
                try {
                    xmlSerializerNewSerializer.setPrefix("rpid", "urn:ietf:params:xml:ns:pidf:rpid");
                    xmlSerializerNewSerializer.setPrefix("gml", "http://www.opengis.net/gml");
                    xmlSerializerNewSerializer.setPrefix("gp", "urn:ietf:params:xml:ns:pidf:geopriv10");
                    xmlSerializerNewSerializer.setPrefix("gs", "http://www.opengis.net/pidflo/1.0");
                    xmlSerializerNewSerializer.startDocument("UTF-8", true);
                    xmlSerializerNewSerializer.startTag("urn:gsma:params:xml:ns:rcs:rcs:geolocation", "rcsenvelope");
                    if (locationInformation.c().isPresent()) {
                        xmlSerializerNewSerializer.attribute("", "entity", (String) locationInformation.c().get());
                    }
                    xmlSerializerNewSerializer.startTag("", "rcspushlocation");
                    xmlSerializerNewSerializer.attribute("", "id", locationInformation.i());
                    if (locationInformation.e().isPresent()) {
                        xmlSerializerNewSerializer.attribute("", ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LABEL, (String) locationInformation.e().get());
                    }
                    xmlSerializerNewSerializer.startTag("urn:ietf:params:xml:ns:pidf:geopriv10", "geopriv");
                    xmlSerializerNewSerializer.startTag("urn:ietf:params:xml:ns:pidf:geopriv10", "location-info");
                    if (locationInformation.g().isPresent()) {
                        xmlSerializerNewSerializer.startTag("http://www.opengis.net/pidflo/1.0", "Circle");
                        xmlSerializerNewSerializer.attribute("", "srsName", "urn:ogc:def:crs:EPSG::4326");
                        efod.f(xmlSerializerNewSerializer, "http://www.opengis.net/gml", "pos", d(locationInformation));
                        xmlSerializerNewSerializer.startTag("http://www.opengis.net/pidflo/1.0", "radius");
                        xmlSerializerNewSerializer.attribute("", "uom", "urn:ogc:def:uom:EPSG::9001");
                        xmlSerializerNewSerializer.text(locationInformation.g().get().toString());
                        xmlSerializerNewSerializer.endTag("http://www.opengis.net/pidflo/1.0", "radius");
                        xmlSerializerNewSerializer.endTag("http://www.opengis.net/pidflo/1.0", "Circle");
                    } else {
                        xmlSerializerNewSerializer.startTag("http://www.opengis.net/gml", "Point");
                        xmlSerializerNewSerializer.attribute("", "srsName", "urn:ogc:def:crs:EPSG::4326");
                        efod.f(xmlSerializerNewSerializer, "http://www.opengis.net/gml", "pos", d(locationInformation));
                        xmlSerializerNewSerializer.endTag("http://www.opengis.net/gml", "Point");
                    }
                    xmlSerializerNewSerializer.endTag("urn:ietf:params:xml:ns:pidf:geopriv10", "location-info");
                    xmlSerializerNewSerializer.startTag("urn:ietf:params:xml:ns:pidf:geopriv10", "usage-rules");
                    if (locationInformation.d().isPresent()) {
                        efod.f(xmlSerializerNewSerializer, "urn:ietf:params:xml:ns:pidf:geopriv10", "retention-expiry", ((Instant) locationInformation.d().get()).toString());
                    }
                    xmlSerializerNewSerializer.endTag("urn:ietf:params:xml:ns:pidf:geopriv10", "usage-rules");
                    xmlSerializerNewSerializer.endTag("urn:ietf:params:xml:ns:pidf:geopriv10", "geopriv");
                    if (locationInformation.h().isPresent()) {
                        efod.f(xmlSerializerNewSerializer, "", "timestamp", ((Instant) locationInformation.h().get()).toString());
                    }
                    xmlSerializerNewSerializer.endTag("", "rcspushlocation");
                    xmlSerializerNewSerializer.endTag("urn:gsma:params:xml:ns:rcs:rcs:geolocation", "rcsenvelope");
                    xmlSerializerNewSerializer.endDocument();
                    String string = stringWriter.toString();
                    stringWriter.close();
                    return string;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    try {
                        stringWriter.close();
                        throw th2;
                    } catch (Throwable th3) {
                        th2.addSuppressed(th3);
                        throw th2;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                stringWriter = stringWriter2;
            }
        } catch (IOException | XmlPullParserException e) {
            throw new efoc("Error serializing LocationInformation", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void f(efjp efjpVar, String str) throws efnh {
        try {
            String[] strArrSplit = str.contains(",") ? str.split(",") : str.split("\\s");
            if (strArrSplit.length >= 2) {
                efjpVar.f(Double.parseDouble(strArrSplit[0]));
                efjpVar.g(Double.parseDouble(strArrSplit[1]));
            }
        } catch (NumberFormatException e) {
            throw new efnh("pos", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efoe
    public final /* bridge */ /* synthetic */ eflb a(efnd efndVar) throws IOException, efoc {
        ContentType contentType = a;
        if (!contentType.g(efndVar.a())) {
            throw new efog(efndVar.a(), "Supported type for this serializer is: ".concat(String.valueOf(String.valueOf(contentType))));
        }
        try {
            InputStream inputStreamM = efndVar.b().m();
            try {
                LocationInformation locationInformationC = c(inputStreamM);
                inputStreamM.close();
                return locationInformationC;
            } finally {
            }
        } catch (IOException e) {
            throw new efoc("Error deserializing LocationInformation", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efoe
    public final /* bridge */ /* synthetic */ efnd b(eflb eflbVar) throws Throwable {
        String strE = e((LocationInformation) eflbVar);
        efmx efmxVar = new efmx();
        efmxVar.c(a);
        efmxVar.b(evqs.A(strE));
        return efmxVar.a();
    }
}
