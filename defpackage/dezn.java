package defpackage;

import android.text.TextUtils;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import j$.util.Optional;
import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dezn {
    public Optional a = Optional.empty();
    public Optional b = Optional.empty();
    public Optional c = Optional.empty();
    public dfak d;
    public dfah e;
    public dfac f;
    public final String g;
    public final dfae h;
    public int i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dezn(dfae dfaeVar, String str, int i) {
        dfae dfaeVar2 = dfae.NONE;
        this.d = new dfak(dfaeVar2);
        this.e = new dfah(dfaeVar2);
        this.f = new dfac(dfaeVar2);
        this.h = dfaeVar;
        this.g = str;
        this.i = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static dezn a(XmlPullParser xmlPullParser) {
        return b(xmlPullParser, "conference-info");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0170, code lost:
    
        if (r8 != null) goto L89;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0172, code lost:
    
        r0 = "participant";
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x017c, code lost:
    
        throw new java.lang.IllegalStateException("subject-ext is missing ".concat(r0));
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static dezn b(XmlPullParser xmlPullParser, String str) throws XmlPullParserException, IOException, NumberFormatException {
        String str2;
        String str3;
        dfae dfaeVar;
        String str4;
        String str5;
        XmlPullParser xmlPullParser2;
        dezn deznVar;
        String str6;
        dfae dfaeVar2;
        String str7;
        dezn deznVar2;
        String str8;
        String str9;
        String str10;
        String str11;
        dfae dfaeVar3;
        String str12;
        dfaj dfajVar;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        dfaj dfajVar2;
        dezv dezvVar;
        String str18;
        String str19;
        String str20;
        dezv dezvVar2;
        dfaj dfajVar3;
        Object obj;
        dezg dezgVar;
        dezg dezgVar2;
        int i;
        dezu dezuVar;
        dezz dezzVar;
        dezw dezwVar;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        String str26;
        String str27;
        String str28;
        String str29;
        String str30;
        String str31;
        XmlPullParser xmlPullParser3 = xmlPullParser;
        String str32 = "";
        String str33 = "entity";
        String attributeValue = xmlPullParser3.getAttributeValue("", "entity");
        String str34 = "state";
        String attributeValue2 = xmlPullParser3.getAttributeValue("", "state");
        dfae dfaeVarA = attributeValue2 == null ? dfae.FULL : dfae.a(attributeValue2);
        String attributeValue3 = xmlPullParser3.getAttributeValue("", BusinessInfoDatabaseConstants.BusinessInfoMetadataTableConstants.Columns.VERSION);
        int i2 = attributeValue3 != null ? Integer.parseInt(attributeValue3) : 0;
        int iNextTag = xmlPullParser3.nextTag();
        String namespace = xmlPullParser3.getNamespace();
        String name = xmlPullParser3.getName();
        dezn deznVar3 = new dezn(dfaeVarA, attributeValue, i2);
        while (true) {
            if (iNextTag == 3 && name.equals(str)) {
                return deznVar3;
            }
            if ("urn:ietf:params:xml:ns:conference-info".equals(namespace)) {
                boolean zEquals = name.equals("conference-description");
                String str35 = BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE;
                String str36 = ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LABEL;
                String str37 = "entry";
                if (zEquals) {
                    String name2 = xmlPullParser3.getName();
                    int iNextTag2 = xmlPullParser3.nextTag();
                    String namespace2 = xmlPullParser3.getNamespace();
                    String name3 = xmlPullParser3.getName();
                    dezi deziVar = new dezi();
                    dfaeVar = dfaeVarA;
                    String namespace3 = namespace2;
                    String name4 = name3;
                    String str38 = str33;
                    while (true) {
                        if (iNextTag2 == 3 && name4.equals(name2)) {
                            deznVar3.a = Optional.of(deziVar);
                            str4 = str32;
                            str3 = str34;
                            str2 = str38;
                        } else {
                            if ("urn:ietf:params:xml:ns:conference-info".equals(namespace3)) {
                                switch (name4) {
                                    case "display-text":
                                        str23 = name2;
                                        str24 = str32;
                                        str25 = str34;
                                        str26 = str36;
                                        str27 = str37;
                                        deziVar.a = xmlPullParser.nextText();
                                        iNextTag2 = xmlPullParser.nextTag();
                                        namespace3 = xmlPullParser.getNamespace();
                                        name4 = xmlPullParser.getName();
                                        xmlPullParser3 = xmlPullParser;
                                        name2 = str23;
                                        str34 = str25;
                                        str36 = str26;
                                        str37 = str27;
                                        str32 = str24;
                                    case "subject":
                                        str23 = name2;
                                        str24 = str32;
                                        str25 = str34;
                                        str26 = str36;
                                        str27 = str37;
                                        deziVar.b = Optional.of(xmlPullParser.nextText());
                                        iNextTag2 = xmlPullParser.nextTag();
                                        namespace3 = xmlPullParser.getNamespace();
                                        name4 = xmlPullParser.getName();
                                        xmlPullParser3 = xmlPullParser;
                                        name2 = str23;
                                        str34 = str25;
                                        str36 = str26;
                                        str37 = str27;
                                        str32 = str24;
                                    case "free-text":
                                        str23 = name2;
                                        str24 = str32;
                                        str25 = str34;
                                        str26 = str36;
                                        str27 = str37;
                                        deziVar.d = xmlPullParser.nextText();
                                        iNextTag2 = xmlPullParser.nextTag();
                                        namespace3 = xmlPullParser.getNamespace();
                                        name4 = xmlPullParser.getName();
                                        xmlPullParser3 = xmlPullParser;
                                        name2 = str23;
                                        str34 = str25;
                                        str36 = str26;
                                        str37 = str27;
                                        str32 = str24;
                                    case "keywords":
                                        str23 = name2;
                                        str24 = str32;
                                        str25 = str34;
                                        str26 = str36;
                                        str27 = str37;
                                        deziVar.e = xmlPullParser.nextText();
                                        iNextTag2 = xmlPullParser.nextTag();
                                        namespace3 = xmlPullParser.getNamespace();
                                        name4 = xmlPullParser.getName();
                                        xmlPullParser3 = xmlPullParser;
                                        name2 = str23;
                                        str34 = str25;
                                        str36 = str26;
                                        str37 = str27;
                                        str32 = str24;
                                    case "conf-uris":
                                        str23 = name2;
                                        str24 = str32;
                                        str25 = str34;
                                        str26 = str36;
                                        str27 = str37;
                                        deziVar.f = dfah.a(xmlPullParser);
                                        iNextTag2 = xmlPullParser.nextTag();
                                        namespace3 = xmlPullParser.getNamespace();
                                        name4 = xmlPullParser.getName();
                                        xmlPullParser3 = xmlPullParser;
                                        name2 = str23;
                                        str34 = str25;
                                        str36 = str26;
                                        str37 = str27;
                                        str32 = str24;
                                    case "service-uris":
                                        str23 = name2;
                                        str24 = str32;
                                        str25 = str34;
                                        str26 = str36;
                                        str27 = str37;
                                        deziVar.g = dfah.a(xmlPullParser);
                                        iNextTag2 = xmlPullParser.nextTag();
                                        namespace3 = xmlPullParser.getNamespace();
                                        name4 = xmlPullParser.getName();
                                        xmlPullParser3 = xmlPullParser;
                                        name2 = str23;
                                        str34 = str25;
                                        str36 = str26;
                                        str37 = str27;
                                        str32 = str24;
                                    case "maximum-user-count":
                                        str23 = name2;
                                        str24 = str32;
                                        str25 = str34;
                                        str26 = str36;
                                        str27 = str37;
                                        deziVar.h = Integer.valueOf(xmlPullParser.nextText()).intValue();
                                        iNextTag2 = xmlPullParser.nextTag();
                                        namespace3 = xmlPullParser.getNamespace();
                                        name4 = xmlPullParser.getName();
                                        xmlPullParser3 = xmlPullParser;
                                        name2 = str23;
                                        str34 = str25;
                                        str36 = str26;
                                        str37 = str27;
                                        str32 = str24;
                                    case "available-media":
                                        str23 = name2;
                                        str25 = str34;
                                        String name5 = xmlPullParser3.getName();
                                        int iNextTag3 = xmlPullParser3.nextTag();
                                        String namespace4 = xmlPullParser3.getNamespace();
                                        String name6 = xmlPullParser3.getName();
                                        dezp dezpVar = new dezp();
                                        while (true) {
                                            if (iNextTag3 == 3 && name6.equals(name5)) {
                                                deziVar.i = dezpVar;
                                                str24 = str32;
                                                break;
                                            } else {
                                                if ("urn:ietf:params:xml:ns:conference-info".equals(namespace4) && name6.equals(str37)) {
                                                    String name7 = xmlPullParser3.getName();
                                                    String attributeValue4 = xmlPullParser3.getAttributeValue(str32, str36);
                                                    if (attributeValue4 == null) {
                                                        attributeValue4 = str32;
                                                    }
                                                    int iNextTag4 = xmlPullParser3.nextTag();
                                                    String namespace5 = xmlPullParser3.getNamespace();
                                                    str28 = name5;
                                                    String name8 = xmlPullParser3.getName();
                                                    str30 = str36;
                                                    dfab dfabVarA = dfab.NONE;
                                                    String strNextText = str32;
                                                    str29 = strNextText;
                                                    str31 = str37;
                                                    String strNextText2 = str29;
                                                    while (true) {
                                                        if (iNextTag4 == 3 && name8.equals(name7)) {
                                                            dezpVar.add(new dezo(attributeValue4, strNextText2, strNextText, dfabVarA));
                                                        } else {
                                                            if ("urn:ietf:params:xml:ns:conference-info".equals(namespace5)) {
                                                                if (name8.equals("display-text")) {
                                                                    strNextText = xmlPullParser.nextText();
                                                                } else if (name8.equals(BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE)) {
                                                                    strNextText2 = xmlPullParser.nextText();
                                                                } else if (name8.equals("status")) {
                                                                    dfabVarA = dfab.a(xmlPullParser.nextText());
                                                                }
                                                            }
                                                            iNextTag4 = xmlPullParser.nextTag();
                                                            namespace5 = xmlPullParser.getNamespace();
                                                            name8 = xmlPullParser.getName();
                                                        }
                                                    }
                                                } else {
                                                    str28 = name5;
                                                    str29 = str32;
                                                    str30 = str36;
                                                    str31 = str37;
                                                }
                                                iNextTag3 = xmlPullParser.nextTag();
                                                namespace4 = xmlPullParser.getNamespace();
                                                name6 = xmlPullParser.getName();
                                                xmlPullParser3 = xmlPullParser;
                                                name5 = str28;
                                                str36 = str30;
                                                str37 = str31;
                                                str32 = str29;
                                            }
                                        }
                                        break;
                                    case "subject-ext":
                                        int iNextTag5 = xmlPullParser3.nextTag();
                                        str23 = name2;
                                        String strNextText3 = null;
                                        Optional optionalEmpty = null;
                                        while (true) {
                                            String str39 = "timestamp";
                                            Optional optional = optionalEmpty;
                                            str25 = str34;
                                            if (iNextTag5 == 3 && "subject-ext".equals(xmlPullParser3.getName())) {
                                                if (TextUtils.isEmpty(strNextText3)) {
                                                    dhja.q("subject-ext contains empty participant", new Object[0]);
                                                }
                                                if (strNextText3 != null || optional != null) {
                                                    if (strNextText3 != null && optional != null) {
                                                        deziVar.c = Optional.of(optional.isPresent() ? new dfaf(strNextText3, (dhie) optional.get()) : new dfaf(strNextText3));
                                                        str24 = str32;
                                                        break;
                                                    } else {
                                                        break;
                                                    }
                                                } else {
                                                    throw new IllegalStateException("subject-ext is missing participant and timestamp");
                                                }
                                            } else {
                                                String namespace6 = xmlPullParser3.getNamespace();
                                                String name9 = xmlPullParser3.getName();
                                                if ("urn:ietf:params:xml:ns:conference-info".equals(namespace6)) {
                                                    if ("participant".equals(name9)) {
                                                        strNextText3 = xmlPullParser3.nextText();
                                                    } else if ("timestamp".equals(name9)) {
                                                        String strNextText4 = xmlPullParser3.nextText();
                                                        optionalEmpty = Optional.empty();
                                                        if (TextUtils.isEmpty(strNextText4)) {
                                                            dhja.q("subject-ext contains empty timestamp", new Object[0]);
                                                        } else {
                                                            try {
                                                                optionalEmpty = Optional.of(dhie.b(strNextText4));
                                                            } catch (IllegalArgumentException unused) {
                                                                dhja.q("subject-ext contains non-empty timestamp in invalid format", new Object[0]);
                                                            }
                                                        }
                                                    } else if (dezk.a()) {
                                                        dhlf.e(xmlPullParser3);
                                                    }
                                                    optionalEmpty = optional;
                                                } else {
                                                    optionalEmpty = optional;
                                                }
                                                if (xmlPullParser3.getEventType() == 2) {
                                                    dhlf.e(xmlPullParser3);
                                                }
                                                iNextTag5 = xmlPullParser3.nextTag();
                                                str34 = str25;
                                            }
                                        }
                                        break;
                                    default:
                                        str23 = name2;
                                        str24 = str32;
                                        str25 = str34;
                                        str26 = str36;
                                        str27 = str37;
                                        dhlf.e(xmlPullParser);
                                        iNextTag2 = xmlPullParser.nextTag();
                                        namespace3 = xmlPullParser.getNamespace();
                                        name4 = xmlPullParser.getName();
                                        xmlPullParser3 = xmlPullParser;
                                        name2 = str23;
                                        str34 = str25;
                                        str36 = str26;
                                        str37 = str27;
                                        str32 = str24;
                                }
                            } else {
                                str23 = name2;
                                str24 = str32;
                                str25 = str34;
                            }
                            str26 = str36;
                            str27 = str37;
                            iNextTag2 = xmlPullParser.nextTag();
                            namespace3 = xmlPullParser.getNamespace();
                            name4 = xmlPullParser.getName();
                            xmlPullParser3 = xmlPullParser;
                            name2 = str23;
                            str34 = str25;
                            str36 = str26;
                            str37 = str27;
                            str32 = str24;
                        }
                    }
                } else {
                    String str40 = str32;
                    String str41 = str33;
                    String str42 = str34;
                    dfaeVar = dfaeVarA;
                    Object obj2 = ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LABEL;
                    String str43 = "entry";
                    if (name.equals("host-info")) {
                        String name10 = xmlPullParser.getName();
                        int iNextTag6 = xmlPullParser.nextTag();
                        String namespace7 = xmlPullParser.getNamespace();
                        String name11 = xmlPullParser.getName();
                        dfah dfahVar = new dfah(dfae.NONE);
                        String strNextText5 = str40;
                        String strNextText6 = strNextText5;
                        while (true) {
                            if (iNextTag6 == 3 && name11.equals(name10)) {
                                deznVar3.b = Optional.of(new dezy(strNextText5, strNextText6, dfahVar));
                            } else {
                                if ("urn:ietf:params:xml:ns:conference-info".equals(namespace7)) {
                                    if (name11.equals("display-text")) {
                                        strNextText5 = xmlPullParser.nextText();
                                    } else if (name11.equals("web-page")) {
                                        strNextText6 = xmlPullParser.nextText();
                                    } else if (name11.equals("uris")) {
                                        dfahVar = dfah.a(xmlPullParser);
                                    }
                                }
                                iNextTag6 = xmlPullParser.nextTag();
                                namespace7 = xmlPullParser.getNamespace();
                                name11 = xmlPullParser.getName();
                            }
                        }
                    } else if (name.equals("conference-state")) {
                        String name12 = xmlPullParser.getName();
                        int iNextTag7 = xmlPullParser.nextTag();
                        String namespace8 = xmlPullParser.getNamespace();
                        String name13 = xmlPullParser.getName();
                        dezq dezqVar = new dezq();
                        while (true) {
                            if (iNextTag7 == 3 && name13.equals(name12)) {
                                deznVar3.c = Optional.of(dezqVar);
                            } else {
                                if (!"urn:ietf:params:xml:ns:conference-info".equals(namespace8)) {
                                    str22 = str40;
                                } else if (name13.equals("user-count")) {
                                    String strNextText7 = xmlPullParser.nextText();
                                    if (((Boolean) dfog.o().a.Q.a()).booleanValue()) {
                                        str22 = str40;
                                        strNextText7 = strNextText7.replace("\"", str22);
                                    } else {
                                        str22 = str40;
                                    }
                                    dezqVar.a = Integer.parseInt(strNextText7);
                                } else {
                                    str22 = str40;
                                    if (name13.equals("active")) {
                                        dezqVar.b = dezq.b(xmlPullParser.nextText());
                                    } else if (name13.equals("locked")) {
                                        dezqVar.c = dezq.b(xmlPullParser.nextText());
                                    } else if (dezk.a()) {
                                        dhlf.e(xmlPullParser);
                                    }
                                }
                                iNextTag7 = xmlPullParser.nextTag();
                                namespace8 = xmlPullParser.getNamespace();
                                name13 = xmlPullParser.getName();
                                str40 = str22;
                            }
                        }
                    } else {
                        str4 = str40;
                        if (name.equals("users")) {
                            String name14 = xmlPullParser.getName();
                            xmlPullParser2 = xmlPullParser;
                            str3 = str42;
                            String attributeValue5 = xmlPullParser2.getAttributeValue(str4, str3);
                            dfae dfaeVarA2 = attributeValue5 == null ? dfaeVar : dfae.a(attributeValue5);
                            int iNextTag8 = xmlPullParser2.nextTag();
                            String namespace9 = xmlPullParser2.getNamespace();
                            String name15 = xmlPullParser2.getName();
                            dfak dfakVar = new dfak(dfaeVarA2);
                            while (true) {
                                if (iNextTag8 == 3 && name15.equals(name14)) {
                                    deznVar3.d = dfakVar;
                                    deznVar = deznVar3;
                                    str2 = str41;
                                } else {
                                    if (!"urn:ietf:params:xml:ns:conference-info".equals(namespace9)) {
                                        str6 = str3;
                                        dfaeVar2 = dfaeVarA2;
                                        str7 = str35;
                                        deznVar2 = deznVar3;
                                        str8 = str43;
                                        str9 = str41;
                                        str10 = name14;
                                    } else if (name15.equals("user")) {
                                        String name16 = xmlPullParser2.getName();
                                        String str44 = str41;
                                        String attributeValue6 = xmlPullParser2.getAttributeValue(str4, str44);
                                        if (attributeValue6 == null) {
                                            attributeValue6 = str4;
                                        }
                                        String attributeValue7 = xmlPullParser2.getAttributeValue(str4, str3);
                                        str10 = name14;
                                        deznVar2 = deznVar3;
                                        dfaj dfajVar4 = new dfaj(attributeValue7 == null ? dfae.FULL : dfae.a(attributeValue7), attributeValue6, "true".equals(xmlPullParser2.getAttributeValue(str4, "yourown")), "true".equals(xmlPullParser2.getAttributeValue(str4, "joined")));
                                        int iNextTag9 = xmlPullParser2.nextTag();
                                        String namespace10 = xmlPullParser2.getNamespace();
                                        String name17 = xmlPullParser2.getName();
                                        while (true) {
                                            if (iNextTag9 == 3 && name17.equals(name16)) {
                                                dfakVar.add(dfajVar4);
                                                if (dfaeVarA2 == dfae.FULL) {
                                                    dfae dfaeVar4 = dfajVar4.h;
                                                    dfae dfaeVar5 = dfae.PARTIAL;
                                                    if (dfaeVar4 == dfaeVar5) {
                                                        dfaeVar5.getClass();
                                                        dfakVar.a = dfaeVar5;
                                                    }
                                                }
                                                str6 = str3;
                                                dfaeVar2 = dfaeVarA2;
                                                str7 = str35;
                                                str8 = str43;
                                                str9 = str44;
                                            } else {
                                                if ("urn:ietf:params:xml:ns:conference-info".equals(namespace10)) {
                                                    if (name17.equals("display-text")) {
                                                        dfajVar4.a = xmlPullParser2.nextText();
                                                    } else if (name17.equals("associated-aors")) {
                                                        dfah dfahVarA = dfah.a(xmlPullParser2);
                                                        dfah dfahVar2 = dfajVar4.b;
                                                        dfahVar2.clear();
                                                        dfahVar2.addAll(dfahVarA);
                                                    } else if (name17.equals("roles")) {
                                                        String name18 = xmlPullParser2.getName();
                                                        int iNextTag10 = xmlPullParser2.nextTag();
                                                        String namespace11 = xmlPullParser2.getNamespace();
                                                        String name19 = xmlPullParser2.getName();
                                                        dfal dfalVar = new dfal();
                                                        dfaeVar3 = dfaeVarA2;
                                                        String name20 = name19;
                                                        String namespace12 = namespace11;
                                                        int iNextTag11 = iNextTag10;
                                                        str12 = name16;
                                                        while (true) {
                                                            if (iNextTag11 == 3 && name20.equals(name18)) {
                                                                dfajVar4.c = dfalVar;
                                                                str11 = str3;
                                                                str13 = str35;
                                                                dfajVar = dfajVar4;
                                                                str15 = str43;
                                                                str14 = str44;
                                                            } else {
                                                                if ("urn:ietf:params:xml:ns:conference-info".equals(namespace12)) {
                                                                    str21 = str43;
                                                                    if (name20.equals(str21)) {
                                                                        dfalVar.add(xmlPullParser2.nextText());
                                                                    } else if (dezk.a()) {
                                                                        dhlf.e(xmlPullParser2);
                                                                    }
                                                                } else {
                                                                    str21 = str43;
                                                                }
                                                                iNextTag11 = xmlPullParser2.nextTag();
                                                                namespace12 = xmlPullParser2.getNamespace();
                                                                name20 = xmlPullParser2.getName();
                                                                str43 = str21;
                                                            }
                                                        }
                                                    } else {
                                                        dfaeVar3 = dfaeVarA2;
                                                        str12 = name16;
                                                        str15 = str43;
                                                        if (name17.equals("cascaded-focus")) {
                                                            dfajVar4.e = xmlPullParser2.nextText();
                                                        } else if (name17.equals("languages")) {
                                                            dfajVar4.d = xmlPullParser2.nextText();
                                                        } else if (name17.equals("endpoint")) {
                                                            String name21 = xmlPullParser2.getName();
                                                            String attributeValue8 = xmlPullParser2.getAttributeValue(str4, str44);
                                                            String attributeValue9 = xmlPullParser2.getAttributeValue(str4, str3);
                                                            dezv dezvVar3 = new dezv(attributeValue9 == null ? dfae.FULL : dfae.a(attributeValue9), attributeValue8);
                                                            int iNextTag12 = xmlPullParser2.nextTag();
                                                            String namespace13 = xmlPullParser2.getNamespace();
                                                            String name22 = xmlPullParser2.getName();
                                                            str14 = str44;
                                                            while (true) {
                                                                if (iNextTag12 == 3 && name22.equals(name21)) {
                                                                    dfajVar4.f.add(dezvVar3);
                                                                    dfajVar4.e();
                                                                    str11 = str3;
                                                                } else {
                                                                    if ("urn:ietf:params:xml:ns:conference-info".equals(namespace13)) {
                                                                        if (name22.equals("display-text")) {
                                                                            dezvVar3.a = xmlPullParser2.nextText();
                                                                        } else if (name22.equals("referred")) {
                                                                            dezvVar3.b = Optional.of(dezx.a(xmlPullParser2));
                                                                        } else {
                                                                            if (name22.equals("status")) {
                                                                                String strNextText8 = xmlPullParser2.nextText();
                                                                                dezw[] dezwVarArrValues = dezw.values();
                                                                                int length = dezwVarArrValues.length;
                                                                                int i3 = 0;
                                                                                while (true) {
                                                                                    if (i3 < length) {
                                                                                        str16 = name21;
                                                                                        dezwVar = dezwVarArrValues[i3];
                                                                                        dezw[] dezwVarArr = dezwVarArrValues;
                                                                                        if (!dezwVar.k.equals(strNextText8)) {
                                                                                            i3++;
                                                                                            name21 = str16;
                                                                                            dezwVarArrValues = dezwVarArr;
                                                                                        }
                                                                                    } else {
                                                                                        str16 = name21;
                                                                                        dezwVar = dezw.NONE;
                                                                                    }
                                                                                }
                                                                                dezvVar3.c = dezwVar;
                                                                            } else {
                                                                                str16 = name21;
                                                                                if (name22.equals("joining-method")) {
                                                                                    String strNextText9 = xmlPullParser2.nextText();
                                                                                    dezz[] dezzVarArrValues = dezz.values();
                                                                                    int length2 = dezzVarArrValues.length;
                                                                                    int i4 = 0;
                                                                                    while (true) {
                                                                                        if (i4 < length2) {
                                                                                            dezzVar = dezzVarArrValues[i4];
                                                                                            dezz[] dezzVarArr = dezzVarArrValues;
                                                                                            if (!dezzVar.e.equals(strNextText9)) {
                                                                                                i4++;
                                                                                                dezzVarArrValues = dezzVarArr;
                                                                                            }
                                                                                        } else {
                                                                                            dezzVar = dezz.UNKNOWN;
                                                                                        }
                                                                                    }
                                                                                    dezvVar3.d = dezzVar;
                                                                                } else if (name22.equals("joining-info")) {
                                                                                    dezvVar3.e = Optional.of(dezx.a(xmlPullParser2));
                                                                                } else if (name22.equals("disconnection-method")) {
                                                                                    String strNextText10 = xmlPullParser2.nextText();
                                                                                    dezu[] dezuVarArrValues = dezu.values();
                                                                                    int length3 = dezuVarArrValues.length;
                                                                                    int i5 = 0;
                                                                                    while (true) {
                                                                                        if (i5 < length3) {
                                                                                            dezuVar = dezuVarArrValues[i5];
                                                                                            dezu[] dezuVarArr = dezuVarArrValues;
                                                                                            if (!dezuVar.f.equals(strNextText10)) {
                                                                                                i5++;
                                                                                                dezuVarArrValues = dezuVarArr;
                                                                                            }
                                                                                        } else {
                                                                                            dezuVar = dezu.UNKNOWN;
                                                                                        }
                                                                                    }
                                                                                    dezvVar3.f = dezuVar;
                                                                                } else {
                                                                                    if (name22.equals("disconnection-info")) {
                                                                                        ejxk ejxkVar = dezt.a;
                                                                                        dezx dezxVarA = dezx.a(xmlPullParser2);
                                                                                        String str45 = str3;
                                                                                        long j = dezxVarA.b;
                                                                                        String str46 = dezxVarA.c;
                                                                                        String str47 = dezxVarA.d;
                                                                                        str17 = str45;
                                                                                        dezg dezgVar3 = new dezg(0, str4);
                                                                                        if (str46 == null) {
                                                                                            dezgVar = dezgVar3;
                                                                                            str5 = str46;
                                                                                            throw new IllegalStateException("Disconnection reason is null");
                                                                                        }
                                                                                        try {
                                                                                            if (TextUtils.isEmpty(str46)) {
                                                                                                dezgVar2 = new dezg(0, str4);
                                                                                                str5 = str46;
                                                                                            } else {
                                                                                                Iterator it = dezt.a.g(str46.toLowerCase(Locale.US)).iterator();
                                                                                                String strA = str4;
                                                                                                int i6 = 0;
                                                                                                while (it.hasNext()) {
                                                                                                    dezgVar = dezgVar3;
                                                                                                    try {
                                                                                                        String str48 = (String) it.next();
                                                                                                        Iterator it2 = it;
                                                                                                        if (str48.contains("cause")) {
                                                                                                            try {
                                                                                                                i = Integer.parseInt(dezt.a(str48));
                                                                                                                str5 = str46;
                                                                                                            } catch (IllegalStateException e) {
                                                                                                                str5 = str46;
                                                                                                                dhja.q("Unable to parse cause from reason: %s", e.getMessage());
                                                                                                                i = 0;
                                                                                                            }
                                                                                                        } else {
                                                                                                            str5 = str46;
                                                                                                            i = i6;
                                                                                                        }
                                                                                                        if (str48.contains(ConversationSuggestion.SUGGESTION_PROPERTY_TEXT)) {
                                                                                                            try {
                                                                                                                try {
                                                                                                                    strA = dezt.a(str48);
                                                                                                                    i6 = i;
                                                                                                                } catch (IllegalStateException e2) {
                                                                                                                    dhja.q("Unable to parse text from reason: %s", e2.getMessage());
                                                                                                                    i6 = i;
                                                                                                                    strA = str4;
                                                                                                                }
                                                                                                            } catch (Exception e3) {
                                                                                                                e = e3;
                                                                                                            }
                                                                                                        } else {
                                                                                                            i6 = i;
                                                                                                        }
                                                                                                        it = it2;
                                                                                                        dezgVar3 = dezgVar;
                                                                                                        str46 = str5;
                                                                                                    } catch (Exception e4) {
                                                                                                        e = e4;
                                                                                                        str5 = str46;
                                                                                                        dhja.q("Unable to parse reason info: %s, because %s", str5, e.getMessage());
                                                                                                        dezgVar2 = dezgVar;
                                                                                                        String str49 = str5;
                                                                                                        str5 = str47;
                                                                                                        dezvVar3.g = Optional.of(new dezr(j, str49, str5, dezgVar2));
                                                                                                        str18 = str35;
                                                                                                        dezvVar = dezvVar3;
                                                                                                        dfajVar2 = dfajVar4;
                                                                                                        iNextTag12 = xmlPullParser2.nextTag();
                                                                                                        namespace13 = xmlPullParser2.getNamespace();
                                                                                                        name22 = xmlPullParser2.getName();
                                                                                                        name21 = str16;
                                                                                                        str35 = str18;
                                                                                                        dezvVar3 = dezvVar;
                                                                                                        dfajVar4 = dfajVar2;
                                                                                                        str3 = str17;
                                                                                                    }
                                                                                                }
                                                                                                str5 = str46;
                                                                                                dezgVar2 = new dezg(i6, strA);
                                                                                            }
                                                                                        } catch (Exception e5) {
                                                                                            e = e5;
                                                                                            dezgVar = dezgVar3;
                                                                                        }
                                                                                        String str492 = str5;
                                                                                        str5 = str47;
                                                                                        dezvVar3.g = Optional.of(new dezr(j, str492, str5, dezgVar2));
                                                                                        e = e3;
                                                                                        dhja.q("Unable to parse reason info: %s, because %s", str5, e.getMessage());
                                                                                        dezgVar2 = dezgVar;
                                                                                        String str4922 = str5;
                                                                                        str5 = str47;
                                                                                        dezvVar3.g = Optional.of(new dezr(j, str4922, str5, dezgVar2));
                                                                                    } else {
                                                                                        str17 = str3;
                                                                                        if (name22.equals("media")) {
                                                                                            String name23 = xmlPullParser2.getName();
                                                                                            String attributeValue10 = xmlPullParser2.getAttributeValue(str4, "id");
                                                                                            if (attributeValue10 == null) {
                                                                                                throw new XmlPullParserException("ID is null.");
                                                                                            }
                                                                                            dfaa dfaaVar = new dfaa(attributeValue10);
                                                                                            int iNextTag13 = xmlPullParser2.nextTag();
                                                                                            String namespace14 = xmlPullParser2.getNamespace();
                                                                                            String name24 = xmlPullParser2.getName();
                                                                                            while (true) {
                                                                                                if (iNextTag13 == 3 && name24.equals(name23)) {
                                                                                                    dezvVar3.h.add(dfaaVar);
                                                                                                } else {
                                                                                                    if ("urn:ietf:params:xml:ns:conference-info".equals(namespace14)) {
                                                                                                        if (name24.equals("display-text")) {
                                                                                                            dfaaVar.b = xmlPullParser2.nextText();
                                                                                                        } else if (name24.equals(str35)) {
                                                                                                            dfaaVar.c = xmlPullParser2.nextText();
                                                                                                        } else {
                                                                                                            obj = obj2;
                                                                                                            if (name24.equals(obj)) {
                                                                                                                dfaaVar.d = xmlPullParser2.nextText();
                                                                                                            } else if (name24.equals("src-id")) {
                                                                                                                dfaaVar.e = xmlPullParser2.nextText();
                                                                                                            } else if (name24.equals("status")) {
                                                                                                                dfab dfabVarA2 = dfab.a(xmlPullParser2.nextText());
                                                                                                                dfabVarA2.getClass();
                                                                                                                dfaaVar.f = dfabVarA2;
                                                                                                            }
                                                                                                        }
                                                                                                        obj = obj2;
                                                                                                    } else {
                                                                                                        obj = obj2;
                                                                                                    }
                                                                                                    int iNextTag14 = xmlPullParser2.nextTag();
                                                                                                    namespace14 = xmlPullParser2.getNamespace();
                                                                                                    name24 = xmlPullParser2.getName();
                                                                                                    obj2 = obj;
                                                                                                    iNextTag13 = iNextTag14;
                                                                                                }
                                                                                            }
                                                                                        } else {
                                                                                            Object obj3 = obj2;
                                                                                            if (name22.equals("call-info")) {
                                                                                                String name25 = xmlPullParser2.getName();
                                                                                                int iNextTag15 = xmlPullParser2.nextTag();
                                                                                                String namespace15 = xmlPullParser2.getNamespace();
                                                                                                String name26 = xmlPullParser2.getName();
                                                                                                obj2 = obj3;
                                                                                                dfad dfadVar = null;
                                                                                                while (true) {
                                                                                                    if (iNextTag15 != 3 || !name26.equals(name25)) {
                                                                                                        if (!"urn:ietf:params:xml:ns:conference-info".equals(namespace15)) {
                                                                                                            str19 = name25;
                                                                                                            str20 = str35;
                                                                                                            dezvVar2 = dezvVar3;
                                                                                                            dfajVar3 = dfajVar4;
                                                                                                        } else if (name26.equals("sip")) {
                                                                                                            String name27 = xmlPullParser2.getName();
                                                                                                            int iNextTag16 = xmlPullParser2.nextTag();
                                                                                                            String namespace16 = xmlPullParser2.getNamespace();
                                                                                                            String name28 = xmlPullParser2.getName();
                                                                                                            str19 = name25;
                                                                                                            String strNextText11 = str4;
                                                                                                            String strNextText12 = strNextText11;
                                                                                                            str20 = str35;
                                                                                                            dezvVar2 = dezvVar3;
                                                                                                            dfajVar3 = dfajVar4;
                                                                                                            String strNextText13 = strNextText12;
                                                                                                            String strNextText14 = strNextText13;
                                                                                                            while (true) {
                                                                                                                if (iNextTag16 == 3 && name28.equals(name27)) {
                                                                                                                    dfadVar = new dfad(strNextText12, strNextText11, strNextText13, strNextText14);
                                                                                                                } else {
                                                                                                                    if ("urn:ietf:params:xml:ns:conference-info".equals(namespace16)) {
                                                                                                                        if (name28.equals("display-text")) {
                                                                                                                            strNextText14 = xmlPullParser2.nextText();
                                                                                                                        } else if (name28.equals("call-id")) {
                                                                                                                            strNextText12 = xmlPullParser2.nextText();
                                                                                                                        } else if (name28.equals("to-tag")) {
                                                                                                                            strNextText13 = xmlPullParser2.nextText();
                                                                                                                        } else if (name28.equals("from-tag")) {
                                                                                                                            strNextText11 = xmlPullParser2.nextText();
                                                                                                                        } else if (dezk.a()) {
                                                                                                                            dhlf.e(xmlPullParser2);
                                                                                                                        }
                                                                                                                    }
                                                                                                                    iNextTag16 = xmlPullParser2.nextTag();
                                                                                                                    namespace16 = xmlPullParser2.getNamespace();
                                                                                                                    name28 = xmlPullParser2.getName();
                                                                                                                }
                                                                                                            }
                                                                                                        } else {
                                                                                                            str19 = name25;
                                                                                                            str20 = str35;
                                                                                                            dezvVar2 = dezvVar3;
                                                                                                            dfajVar3 = dfajVar4;
                                                                                                            if (dezk.a()) {
                                                                                                                dhlf.e(xmlPullParser2);
                                                                                                            }
                                                                                                        }
                                                                                                        iNextTag15 = xmlPullParser2.nextTag();
                                                                                                        namespace15 = xmlPullParser2.getNamespace();
                                                                                                        name26 = xmlPullParser2.getName();
                                                                                                        name25 = str19;
                                                                                                        str35 = str20;
                                                                                                        dezvVar3 = dezvVar2;
                                                                                                        dfajVar4 = dfajVar3;
                                                                                                    } else {
                                                                                                        if (dfadVar == null) {
                                                                                                            throw new XmlPullParserException("Dialog Id not found in XML");
                                                                                                        }
                                                                                                        dezvVar3.i = Optional.of(new dezh(dfadVar));
                                                                                                    }
                                                                                                }
                                                                                            } else {
                                                                                                obj2 = obj3;
                                                                                                str18 = str35;
                                                                                                dezvVar = dezvVar3;
                                                                                                dfajVar2 = dfajVar4;
                                                                                                if (dezk.a()) {
                                                                                                    dhlf.e(xmlPullParser2);
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                    str18 = str35;
                                                                                    dezvVar = dezvVar3;
                                                                                    dfajVar2 = dfajVar4;
                                                                                }
                                                                            }
                                                                            str17 = str3;
                                                                            str18 = str35;
                                                                            dezvVar = dezvVar3;
                                                                            dfajVar2 = dfajVar4;
                                                                        }
                                                                        str16 = name21;
                                                                        str17 = str3;
                                                                        str18 = str35;
                                                                        dezvVar = dezvVar3;
                                                                        dfajVar2 = dfajVar4;
                                                                    } else {
                                                                        str16 = name21;
                                                                        str17 = str3;
                                                                        str18 = str35;
                                                                        dezvVar = dezvVar3;
                                                                        dfajVar2 = dfajVar4;
                                                                    }
                                                                    iNextTag12 = xmlPullParser2.nextTag();
                                                                    namespace13 = xmlPullParser2.getNamespace();
                                                                    name22 = xmlPullParser2.getName();
                                                                    name21 = str16;
                                                                    str35 = str18;
                                                                    dezvVar3 = dezvVar;
                                                                    dfajVar4 = dfajVar2;
                                                                    str3 = str17;
                                                                }
                                                            }
                                                        } else {
                                                            str11 = str3;
                                                            str14 = str44;
                                                            str13 = str35;
                                                            dfajVar = dfajVar4;
                                                            if (dezk.a()) {
                                                                dhlf.e(xmlPullParser2);
                                                            }
                                                        }
                                                        str11 = str3;
                                                        str14 = str44;
                                                        str13 = str35;
                                                        dfajVar = dfajVar4;
                                                    }
                                                    str11 = str3;
                                                    dfaeVar3 = dfaeVarA2;
                                                    str12 = name16;
                                                    str13 = str35;
                                                    dfajVar = dfajVar4;
                                                    str15 = str43;
                                                    str14 = str44;
                                                } else {
                                                    str11 = str3;
                                                    dfaeVar3 = dfaeVarA2;
                                                    str12 = name16;
                                                    str13 = str35;
                                                    dfajVar = dfajVar4;
                                                    str15 = str43;
                                                    str14 = str44;
                                                }
                                                iNextTag9 = xmlPullParser2.nextTag();
                                                namespace10 = xmlPullParser2.getNamespace();
                                                name17 = xmlPullParser2.getName();
                                                dfaeVarA2 = dfaeVar3;
                                                str44 = str14;
                                                str35 = str13;
                                                dfajVar4 = dfajVar;
                                                str3 = str11;
                                                str43 = str15;
                                                name16 = str12;
                                            }
                                        }
                                    } else {
                                        str6 = str3;
                                        dfaeVar2 = dfaeVarA2;
                                        str7 = str35;
                                        deznVar2 = deznVar3;
                                        str8 = str43;
                                        str9 = str41;
                                        str10 = name14;
                                        if (dezk.a()) {
                                            dhlf.e(xmlPullParser2);
                                        }
                                    }
                                    iNextTag8 = xmlPullParser2.nextTag();
                                    String namespace17 = xmlPullParser2.getNamespace();
                                    name15 = xmlPullParser2.getName();
                                    String str50 = str8;
                                    namespace9 = namespace17;
                                    name14 = str10;
                                    str41 = str9;
                                    str43 = str50;
                                    deznVar3 = deznVar2;
                                    dfaeVarA2 = dfaeVar2;
                                    str35 = str7;
                                    str3 = str6;
                                }
                            }
                        } else {
                            xmlPullParser2 = xmlPullParser;
                            dezn deznVar4 = deznVar3;
                            str2 = str41;
                            if (name.equals("sidebars-by-ref")) {
                                deznVar = deznVar4;
                                deznVar.e = dfah.a(xmlPullParser2);
                                str3 = str42;
                            } else {
                                deznVar = deznVar4;
                                if (name.equals("sidebars-by-val")) {
                                    String name29 = xmlPullParser2.getName();
                                    str3 = str42;
                                    String attributeValue11 = xmlPullParser2.getAttributeValue(str4, str3);
                                    dfae dfaeVarA3 = attributeValue11 == null ? dfae.FULL : dfae.a(attributeValue11);
                                    int iNextTag17 = xmlPullParser2.nextTag();
                                    String namespace18 = xmlPullParser2.getNamespace();
                                    String name30 = xmlPullParser2.getName();
                                    dfac dfacVar = new dfac(dfaeVarA3);
                                    while (true) {
                                        if (iNextTag17 == 3 && name30.equals(name29)) {
                                            deznVar.f = dfacVar;
                                        } else {
                                            if ("urn:ietf:params:xml:ns:conference-info".equals(namespace18)) {
                                                if (name30.equals(str43)) {
                                                    dfacVar.add(b(xmlPullParser2, str43));
                                                } else if (dezk.a()) {
                                                    dhlf.e(xmlPullParser2);
                                                }
                                            }
                                            iNextTag17 = xmlPullParser2.nextTag();
                                            namespace18 = xmlPullParser2.getNamespace();
                                            name30 = xmlPullParser2.getName();
                                        }
                                    }
                                } else {
                                    str3 = str42;
                                    if (dezk.a()) {
                                        dhlf.e(xmlPullParser2);
                                    }
                                }
                            }
                            iNextTag = xmlPullParser2.nextTag();
                            namespace = xmlPullParser2.getNamespace();
                            name = xmlPullParser2.getName();
                            deznVar3 = deznVar;
                            xmlPullParser3 = xmlPullParser2;
                            str34 = str3;
                            str32 = str4;
                            dfaeVarA = dfaeVar;
                            str33 = str2;
                        }
                    }
                    xmlPullParser2 = xmlPullParser;
                    deznVar = deznVar3;
                    str2 = str41;
                    str3 = str42;
                    str4 = str40;
                    iNextTag = xmlPullParser2.nextTag();
                    namespace = xmlPullParser2.getNamespace();
                    name = xmlPullParser2.getName();
                    deznVar3 = deznVar;
                    xmlPullParser3 = xmlPullParser2;
                    str34 = str3;
                    str32 = str4;
                    dfaeVarA = dfaeVar;
                    str33 = str2;
                }
            } else {
                str2 = str33;
                str3 = str34;
                dfaeVar = dfaeVarA;
                str4 = str32;
            }
            xmlPullParser2 = xmlPullParser3;
            deznVar = deznVar3;
            iNextTag = xmlPullParser2.nextTag();
            namespace = xmlPullParser2.getNamespace();
            name = xmlPullParser2.getName();
            deznVar3 = deznVar;
            xmlPullParser3 = xmlPullParser2;
            str34 = str3;
            str32 = str4;
            dfaeVarA = dfaeVar;
            str33 = str2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        dfak dfakVar = this.d;
        if (dfakVar.isEmpty()) {
            return;
        }
        Iterator it = dfakVar.iterator();
        while (it.hasNext()) {
            dfaj dfajVar = (dfaj) it.next();
            if (!dfajVar.g() || !dfajVar.h()) {
                it.remove();
            }
            dezw dezwVar = dezw.PENDING;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r15v0, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r19v1, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r8v14, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d(XmlSerializer xmlSerializer, String str) throws IllegalStateException, IOException, IllegalArgumentException {
        String str2;
        String str3;
        String str4;
        int i;
        xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", str);
        String str5 = this.g;
        if (str5 != null) {
            xmlSerializer.attribute("", "entity", str5);
        }
        dfae dfaeVar = this.h;
        dfae dfaeVar2 = dfae.NONE;
        if (dfaeVar != dfaeVar2) {
            xmlSerializer.attribute("", "state", dfaeVar.e);
        }
        xmlSerializer.attribute("", BusinessInfoDatabaseConstants.BusinessInfoMetadataTableConstants.Columns.VERSION, Integer.toString(this.i));
        if (this.a.isPresent()) {
            Object obj = this.a.get();
            xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "conference-description");
            dezi deziVar = (dezi) obj;
            if (!deziVar.a.isEmpty()) {
                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "display-text");
                xmlSerializer.text(deziVar.a);
                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "display-text");
            }
            if (deziVar.b.isPresent() && !((String) deziVar.b.get()).isEmpty()) {
                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "subject");
                xmlSerializer.text((String) deziVar.b.get());
                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "subject");
            }
            if (deziVar.c.isPresent()) {
                Object obj2 = deziVar.c.get();
                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "subject-ext");
                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "participant");
                str2 = "entity";
                dfaf dfafVar = (dfaf) obj2;
                str3 = "state";
                xmlSerializer.text(dfafVar.a);
                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "participant");
                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "timestamp");
                Optional optional = dfafVar.b;
                if (optional.isPresent()) {
                    xmlSerializer.text(((dhie) optional.get()).toString());
                }
                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "timestamp");
                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "subject-ext");
            } else {
                str2 = "entity";
                str3 = "state";
            }
            if (!deziVar.d.isEmpty()) {
                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "free-text");
                xmlSerializer.text(deziVar.d);
                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "free-text");
            }
            if (!deziVar.e.isEmpty()) {
                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "keywords");
                xmlSerializer.text(deziVar.e);
                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "keywords");
            }
            if (!deziVar.f.isEmpty()) {
                dfah dfahVar = deziVar.f;
                if (dfahVar.a != dfaeVar2) {
                    dfahVar.b(xmlSerializer, "conf-uris");
                }
            }
            if (!deziVar.g.isEmpty()) {
                dfah dfahVar2 = deziVar.g;
                if (dfahVar2.a != dfaeVar2) {
                    dfahVar2.b(xmlSerializer, "service-uris");
                }
            }
            xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "maximum-user-count");
            xmlSerializer.text(Integer.toString(deziVar.h));
            xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "maximum-user-count");
            if (!deziVar.i.isEmpty()) {
                dezp dezpVar = deziVar.i;
                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "available-media");
                int size = dezpVar.size();
                for (int i2 = 0; i2 < size; i2++) {
                    dezo dezoVar = (dezo) dezpVar.get(i2);
                    xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "entry");
                    String str6 = dezoVar.d;
                    if (!str6.isEmpty()) {
                        xmlSerializer.attribute("", ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LABEL, str6);
                    }
                    if (!dezoVar.a.isEmpty()) {
                        xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "display-text");
                        xmlSerializer.text(dezoVar.a);
                        xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "display-text");
                    }
                    if (!dezoVar.b.isEmpty()) {
                        xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE);
                        xmlSerializer.text(dezoVar.b);
                        xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE);
                    }
                    dfab dfabVar = dezoVar.c;
                    if (dfabVar != dfab.NONE) {
                        xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "status");
                        xmlSerializer.text(dfabVar.f);
                        xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "status");
                    }
                    xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "entry");
                }
                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "available-media");
            }
            xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "conference-description");
        } else {
            str2 = "entity";
            str3 = "state";
        }
        if (this.b.isPresent()) {
            Object obj3 = this.b.get();
            xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "host-info");
            dezy dezyVar = (dezy) obj3;
            String str7 = dezyVar.a;
            if (!str7.isEmpty()) {
                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "display-text");
                xmlSerializer.text(str7);
                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "display-text");
            }
            String str8 = dezyVar.b;
            if (!str8.isEmpty()) {
                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "web-page");
                xmlSerializer.text(str8);
                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "web-page");
            }
            dezyVar.c.b(xmlSerializer, "uris");
            xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "host-info");
        }
        if (this.c.isPresent()) {
            Object obj4 = this.c.get();
            xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "conference-state");
            xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "user-count");
            dezq dezqVar = (dezq) obj4;
            xmlSerializer.text(Integer.toString(dezqVar.a));
            xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "user-count");
            xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "active");
            xmlSerializer.text(dezq.a(dezqVar.b));
            xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "active");
            xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "locked");
            xmlSerializer.text(dezq.a(dezqVar.c));
            xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "locked");
            xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "conference-state");
        }
        if (this.d.isEmpty()) {
            str4 = str3;
        } else {
            dfak dfakVar = this.d;
            xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "users");
            dfae dfaeVar3 = dfakVar.a;
            if (dfaeVar3 == dfaeVar2 || dfaeVar3 == dfae.FULL) {
                str4 = str3;
            } else {
                str4 = str3;
                xmlSerializer.attribute("", str4, dfaeVar3.e);
            }
            int size2 = dfakVar.size();
            int i3 = 0;
            while (i3 < size2) {
                dfaj dfajVar = (dfaj) dfakVar.get(i3);
                dfak dfakVar2 = dfakVar;
                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "user");
                String str9 = dfajVar.g;
                int i4 = size2;
                String str10 = str2;
                if (str9 != null) {
                    xmlSerializer.attribute("", str10, str9);
                }
                dfae dfaeVar4 = dfajVar.h;
                if (dfaeVar4 != dfaeVar2) {
                    xmlSerializer.attribute("", str4, dfaeVar4.e);
                }
                if (dfajVar.i) {
                    i = i3;
                    xmlSerializer.attribute("", "yourown", "true");
                } else {
                    i = i3;
                }
                if (dfajVar.j) {
                    xmlSerializer.attribute("", "joined", "true");
                }
                if (dfajVar.a != null) {
                    xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "display-text");
                    xmlSerializer.text(dfajVar.a);
                    xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "display-text");
                }
                dfah dfahVar3 = dfajVar.b;
                if (!dfahVar3.isEmpty()) {
                    dfahVar3.b(xmlSerializer, "associated-aors");
                }
                if (!dfajVar.c.isEmpty()) {
                    dfal dfalVar = dfajVar.c;
                    xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "roles");
                    int size3 = dfalVar.size();
                    int i5 = 0;
                    while (i5 < size3) {
                        int i6 = i5;
                        String str11 = (String) dfalVar.get(i5);
                        xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "entry");
                        xmlSerializer.text(str11);
                        xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "entry");
                        i5 = i6 + 1;
                    }
                    xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "roles");
                }
                if (dfajVar.d != null) {
                    xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "languages");
                    xmlSerializer.text(dfajVar.d);
                    xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "languages");
                }
                if (dfajVar.e != null) {
                    xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "cascaded-focus");
                    xmlSerializer.text(dfajVar.e);
                    xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "cascaded-focus");
                }
                List list = dfajVar.f;
                if (!list.isEmpty()) {
                    int i7 = 0;
                    while (i7 < list.size()) {
                        dezv dezvVar = (dezv) list.get(i7);
                        xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "endpoint");
                        String str12 = dezvVar.j;
                        if (str12 != null) {
                            xmlSerializer.attribute("", str10, str12);
                        }
                        dfae dfaeVar5 = dezvVar.k;
                        List list2 = list;
                        if (dfaeVar5 != dfaeVar2 && dfaeVar5 != dfae.FULL) {
                            xmlSerializer.attribute("", str4, dfaeVar5.e);
                        }
                        String str13 = dezvVar.a;
                        if (str13 != null) {
                            xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "display-text");
                            xmlSerializer.text(str13);
                            xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "display-text");
                        }
                        if (dezvVar.b.isPresent()) {
                            ((dezx) dezvVar.b.get()).b(xmlSerializer, "referred");
                        }
                        if (dezvVar.c != dezw.NONE) {
                            xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "status");
                            xmlSerializer.text(dezvVar.c.k);
                            xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "status");
                        }
                        if (dezvVar.d != dezz.UNKNOWN) {
                            xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "joining-method");
                            xmlSerializer.text(dezvVar.d.e);
                            xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "joining-method");
                        }
                        if (dezvVar.e.isPresent()) {
                            ((dezx) dezvVar.e.get()).b(xmlSerializer, "joining-info");
                        }
                        if (dezvVar.f != dezu.UNKNOWN) {
                            xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "disconnection-method");
                            xmlSerializer.text(dezvVar.f.f);
                            xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "disconnection-method");
                        }
                        if (dezvVar.g.isPresent()) {
                            ((dezx) dezvVar.g.get()).b(xmlSerializer, "disconnection-info");
                        }
                        Iterator it = dezvVar.h.iterator();
                        while (it.hasNext()) {
                            dfaa dfaaVar = (dfaa) it.next();
                            Iterator it2 = it;
                            xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "media");
                            int i8 = i7;
                            xmlSerializer.attribute("", "id", dfaaVar.a);
                            if (dfaaVar.b != null) {
                                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "display-text");
                                xmlSerializer.text(dfaaVar.b);
                                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "display-text");
                            }
                            if (dfaaVar.c != null) {
                                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE);
                                xmlSerializer.text(dfaaVar.c);
                                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE);
                            }
                            if (dfaaVar.d != null) {
                                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LABEL);
                                xmlSerializer.text(dfaaVar.d);
                                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", ConversationSuggestion.SUGGESTION_PROPERTY_MAP_LABEL);
                            }
                            if (dfaaVar.e != null) {
                                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "src-id");
                                xmlSerializer.text(dfaaVar.e);
                                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "src-id");
                            }
                            if (dfaaVar.f != dfab.NONE) {
                                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "status");
                                xmlSerializer.text(dfaaVar.f.f);
                                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "status");
                            }
                            xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "media");
                            it = it2;
                            i7 = i8;
                        }
                        int i9 = i7;
                        if (dezvVar.i.isPresent()) {
                            Object obj5 = dezvVar.i.get();
                            xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "call-info");
                            dfad dfadVar = ((dezh) obj5).a;
                            xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "sip");
                            String str14 = dfadVar.a;
                            if (!str14.isEmpty()) {
                                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "display-text");
                                xmlSerializer.text(str14);
                                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "display-text");
                            }
                            String str15 = dfadVar.b;
                            if (!str15.isEmpty()) {
                                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "call-id");
                                xmlSerializer.text(str15);
                                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "call-id");
                            }
                            String str16 = dfadVar.c;
                            if (!str16.isEmpty()) {
                                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "from-tag");
                                xmlSerializer.text(str16);
                                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "from-tag");
                            }
                            String str17 = dfadVar.d;
                            if (!str17.isEmpty()) {
                                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "to-tag");
                                xmlSerializer.text(str17);
                                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "to-tag");
                            }
                            xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "sip");
                            xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "call-info");
                        }
                        xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "endpoint");
                        i7 = i9 + 1;
                        list = list2;
                    }
                }
                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "user");
                i3 = i + 1;
                str2 = str10;
                dfakVar = dfakVar2;
                size2 = i4;
            }
            xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "users");
        }
        if (!this.e.isEmpty()) {
            this.e.b(xmlSerializer, "sidebars-by-ref");
        }
        if (!this.f.isEmpty()) {
            dfac dfacVar = this.f;
            xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "sidebars-by-val");
            dfae dfaeVar6 = dfacVar.a;
            if (dfaeVar6 != dfaeVar2 && dfaeVar6 != dfae.FULL) {
                xmlSerializer.attribute("", str4, dfaeVar6.toString());
            }
            if (!dfacVar.isEmpty()) {
                int size4 = dfacVar.size();
                for (int i10 = 0; i10 < size4; i10++) {
                    ((dezn) dfacVar.get(i10)).d(xmlSerializer, "entry");
                }
            }
            xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "sidebars-by-val");
        }
        xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    final void e() {
        dfak dfakVar = this.d;
        int size = dfakVar.size();
        for (int i = 0; i < size; i++) {
            ((dfaj) dfakVar.get(i)).f();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof dezn)) {
            return false;
        }
        dezn deznVar = (dezn) obj;
        return TextUtils.equals(this.g, deznVar.g) && this.i == deznVar.i && this.h == deznVar.h && this.a.equals(deznVar.a) && this.c.equals(deznVar.c) && this.b.equals(deznVar.b) && this.e.equals(deznVar.e) && this.f.equals(deznVar.f) && this.d.equals(deznVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: E */
    /* JADX DEBUG: Multi-variable search result rejected for r4v8, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public final void f(dezn deznVar, crmx crmxVar) {
        if (this.d.isEmpty() && this.d.a == dfae.NONE) {
            this.d = deznVar.d;
            e();
            return;
        }
        dfak dfakVar = this.d;
        dfak dfakVar2 = deznVar.d;
        if (dfakVar2.b()) {
            dfae dfaeVar = dfakVar2.a;
            if (dfaeVar != dfae.FULL) {
                if (dfaeVar == dfae.PARTIAL || dfaeVar == dfae.DELETED) {
                    int size = dfakVar2.size();
                    for (int i = 0; i < size; i++) {
                        dfaj dfajVar = (dfaj) dfakVar2.get(i);
                        if (dfajVar.h()) {
                            Optional optionalA = dfakVar.a(dfajVar.g, crmxVar);
                            if (optionalA.isEmpty()) {
                                dfakVar.add(dfajVar);
                                dfajVar.f();
                            } else {
                                ((dfaj) optionalA.get()).d(dfajVar, crmxVar);
                            }
                        } else {
                            dhja.g("Skipping invalid user during partial update: %s", dfajVar);
                        }
                    }
                    return;
                }
                return;
            }
            int size2 = dfakVar.size();
            for (int i2 = 0; i2 < size2; i2++) {
                dfaj dfajVar2 = (dfaj) dfakVar.get(i2);
                Optional optionalA2 = dfakVar2.a(dfajVar2.g, crmxVar);
                if (optionalA2.isPresent()) {
                    dfajVar2.d((dfaj) optionalA2.get(), crmxVar);
                } else {
                    dfajVar2.c();
                }
            }
            int size3 = dfakVar2.size();
            for (int i3 = 0; i3 < size3; i3++) {
                dfaj dfajVar3 = (dfaj) dfakVar2.get(i3);
                if (dfajVar3.h() && dfajVar3.g() && !dfakVar.a(dfajVar3.g, crmxVar).isPresent()) {
                    dfakVar.add(dfajVar3);
                    dfajVar3.f();
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.g, Integer.valueOf(this.i), this.h, this.a, this.c, this.b, this.e, this.d});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Entity: " + dhiz.USER_ID.c(this.g) + ", version: " + this.i + ", state: " + String.valueOf(this.h) + ", host info: " + String.valueOf(this.b) + ", users: " + String.valueOf(this.d) + ", conference state: " + String.valueOf(this.c) + ", conference description: " + String.valueOf(this.a);
    }
}
