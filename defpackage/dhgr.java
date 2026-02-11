package defpackage;

import android.util.Xml;
import j$.util.Optional;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.HashMap;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhgr {
    public static final dfny a = dfod.a(165911131);
    public final Map b = new HashMap();
    public final crmx c;
    public final dhbz d;
    public String e;
    private final dgfu f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhgr(dhbz dhbzVar, crmx crmxVar, dgfu dgfuVar) {
        this.d = dhbzVar;
        this.c = crmxVar;
        this.f = dgfuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Optional a(long j) {
        Optional optionalOfNullable;
        Map map = this.b;
        synchronized (map) {
            optionalOfNullable = Optional.ofNullable((dhgp) map.get(Long.valueOf(j)));
        }
        return optionalOfNullable;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, CONST_STR, INVOKE, NEW_ARRAY, APUT, INVOKE, MOVE_EXCEPTION, THROW, INVOKE, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0073, code lost:
    
        r3.putAll(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0076, code lost:
    
        r4.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x007b, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x007c, code lost:
    
        defpackage.dhja.i(r0, "Error while closing file: %s", r0.getMessage());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b() {
        dhja.c("Loading stored groups", new Object[0]);
        if (this.e == null) {
            dhja.g("Filename was not generated. Cannot load groups.", new Object[0]);
            return;
        }
        Map map = this.b;
        synchronized (map) {
            if (!map.isEmpty()) {
                dhja.c("Groups already loaded.", new Object[0]);
                return;
            }
            InputStream inputStreamA = this.f.a(this.e);
            if (inputStreamA == null) {
                return;
            }
            try {
                try {
                    XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
                    xmlPullParserNewPullParser.setInput(inputStreamA, null);
                    xmlPullParserNewPullParser.setFeature("http://xmlpull.org/v1/doc/features.html#process-namespaces", true);
                    xmlPullParserNewPullParser.nextTag();
                    String name = xmlPullParserNewPullParser.getName();
                    String namespace = xmlPullParserNewPullParser.getNamespace();
                    xmlPullParserNewPullParser.nextTag();
                    String name2 = xmlPullParserNewPullParser.getName();
                    String namespace2 = xmlPullParserNewPullParser.getNamespace();
                    int eventType = xmlPullParserNewPullParser.getEventType();
                    HashMap map2 = new HashMap();
                    while (true) {
                        if (name2.equals(name) && namespace2.equals(namespace)) {
                            break;
                        }
                        if (name2.equals("group") && eventType == 2) {
                            String attributeValue = xmlPullParserNewPullParser.getAttributeValue("", "key");
                            long j = !ejwk.c(attributeValue) ? Long.parseLong(attributeValue) : 0L;
                            String attributeValue2 = xmlPullParserNewPullParser.getAttributeValue("", "contributionId");
                            if (attributeValue2 == null) {
                                throw new XmlPullParserException("GroupId is not found.");
                            }
                            String attributeValue3 = xmlPullParserNewPullParser.getAttributeValue("", "conferenceUri");
                            String attributeValue4 = xmlPullParserNewPullParser.getAttributeValue("", "subject");
                            String attributeValue5 = xmlPullParserNewPullParser.getAttributeValue("", "removed");
                            Optional optionalEmpty = ejwk.c(attributeValue5) ? Optional.empty() : Optional.of(Long.valueOf(attributeValue5));
                            dhgp dhgpVar = new dhgp(j, attributeValue2, attributeValue4, attributeValue3);
                            dhgpVar.g = optionalEmpty;
                            xmlPullParserNewPullParser.nextTag();
                            dhgpVar.a(dezn.a(xmlPullParserNewPullParser));
                            map2.put(Long.valueOf(dhgpVar.a), dhgpVar);
                        }
                        eventType = xmlPullParserNewPullParser.nextTag();
                        name2 = xmlPullParserNewPullParser.getName();
                        namespace2 = xmlPullParserNewPullParser.getNamespace();
                    }
                } finally {
                }
            } catch (Exception e) {
                dhja.i(e, "Error while loading sessions: %s", e.getMessage());
                try {
                    inputStreamA.close();
                } catch (IOException e2) {
                    dhja.i(e2, "Error while closing file: %s", e2.getMessage());
                }
            }
            Map map3 = this.b;
            dhja.c("%d stored groups loaded: %s", Integer.valueOf(map3.size()), map3.values());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(long j) {
        Long lValueOf = Long.valueOf(j);
        dhja.c("Removing group session information for session: %d", lValueOf);
        Map map = this.b;
        synchronized (map) {
            if (map.remove(lValueOf) == null) {
                return;
            }
            try {
                d();
            } catch (IOException unused) {
                dhja.g("Error while storing group data", new Object[0]);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        if (this.e == null) {
            dhja.q("Filename was not generated. Cannot save groups.", new Object[0]);
            return;
        }
        Map map = this.b;
        synchronized (map) {
            OutputStream outputStreamC = null;
            try {
                try {
                    outputStreamC = this.f.c(this.e);
                    XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
                    xmlSerializerNewSerializer.setOutput(outputStreamC, "utf-8");
                    xmlSerializerNewSerializer.startDocument("utf-8", false);
                    xmlSerializerNewSerializer.startTag("urn:groupsinfo.jibemobile.com", "groups");
                    for (dhgp dhgpVar : map.values()) {
                        if (dhgpVar.b.isPresent()) {
                            xmlSerializerNewSerializer.startTag("urn:groupsinfo.jibemobile.com", "group");
                            xmlSerializerNewSerializer.attribute("", "key", String.valueOf(dhgpVar.a));
                            xmlSerializerNewSerializer.attribute("", "contributionId", dhgpVar.d);
                            if (dhgpVar.e.isPresent()) {
                                xmlSerializerNewSerializer.attribute("", "conferenceUri", (String) dhgpVar.e.get());
                            }
                            if (dhgpVar.f.isPresent()) {
                                xmlSerializerNewSerializer.attribute("", "subject", (String) dhgpVar.f.get());
                            }
                            if (dhgpVar.g.isPresent() && ((Long) dhgpVar.g.get()).longValue() > 0) {
                                xmlSerializerNewSerializer.attribute("", "removed", dhgpVar.g.get().toString());
                            }
                            if (dhgpVar.b.isPresent()) {
                                ((dezn) dhgpVar.b.get()).d(xmlSerializerNewSerializer, "conference-info");
                            }
                            xmlSerializerNewSerializer.endTag("urn:groupsinfo.jibemobile.com", "group");
                        }
                    }
                    xmlSerializerNewSerializer.endTag("urn:groupsinfo.jibemobile.com", "groups");
                    xmlSerializerNewSerializer.endDocument();
                    xmlSerializerNewSerializer.flush();
                    if (outputStreamC != null) {
                        try {
                            outputStreamC.close();
                        } catch (IOException e) {
                            dhja.i(e, "Error while closing stream: %s", e.getMessage());
                        }
                    }
                } catch (FileNotFoundException e2) {
                    throw new IOException("File could not be opened", e2);
                }
            } finally {
            }
        }
        dhja.c("Groups saved", new Object[0]);
    }
}
