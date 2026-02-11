package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhmz extends dhmw implements dhmq, dhmj {
    private dhmx a;
    private String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhmj
    public final void a(XmlSerializer xmlSerializer) throws IllegalStateException, IOException, IllegalArgumentException {
        xmlSerializer.startTag("http://www.opengis.net/pidflo/1.0", "base");
        c(xmlSerializer);
        xmlSerializer.endTag("http://www.opengis.net/pidflo/1.0", "base");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhmj
    public final void b(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        this.b = xmlPullParser.getAttributeValue("", "srsName");
        int iNextTag = xmlPullParser.nextTag();
        String name = xmlPullParser.getName();
        String namespace = xmlPullParser.getNamespace();
        while (true) {
            if ((iNextTag == 3) && name.equalsIgnoreCase("Polygon")) {
                return;
            }
            if ("http://www.opengis.net/gml".equals(namespace) && name.equalsIgnoreCase("exterior")) {
                int iNextTag2 = xmlPullParser.nextTag();
                String name2 = xmlPullParser.getName();
                xmlPullParser.getNamespace();
                while (true) {
                    if (!((iNextTag2 == 3) & name2.equalsIgnoreCase("exterior"))) {
                        dhmx dhmxVar = new dhmx();
                        this.a = dhmxVar;
                        int iNextTag3 = xmlPullParser.nextTag();
                        String name3 = xmlPullParser.getName();
                        String namespace2 = xmlPullParser.getNamespace();
                        while (true) {
                            if (!((iNextTag3 == 3) & name3.equalsIgnoreCase("LinearRing"))) {
                                if ("http://www.opengis.net/gml".equals(namespace2)) {
                                    if (name3.equalsIgnoreCase("pos")) {
                                        dhna dhnaVar = new dhna();
                                        dhnaVar.d(xmlPullParser);
                                        dhmxVar.a().add(dhnaVar);
                                    }
                                    if (name3.equalsIgnoreCase("posList")) {
                                        dhmxVar.b = new dhnb();
                                        dhnb dhnbVar = dhmxVar.b;
                                        String[] strArrSplit = xmlPullParser.nextText().trim().split("\r\n|\n");
                                        for (int i = 0; i < strArrSplit.length; i++) {
                                            if (strArrSplit[i].length() != 0) {
                                                String[] strArrSplit2 = strArrSplit[i].contains(",") ? strArrSplit[i].split(",") : strArrSplit[i].split("\\s");
                                                dhna dhnaVar2 = new dhna(Double.valueOf(strArrSplit2[0]), Double.valueOf(strArrSplit2[1]));
                                                if (strArrSplit2.length == 3) {
                                                    dhnaVar2.a = Double.valueOf(strArrSplit2[2]);
                                                }
                                                dhnbVar.a().add(dhnaVar2);
                                            }
                                        }
                                    }
                                }
                                iNextTag3 = xmlPullParser.nextTag();
                                name3 = xmlPullParser.getName();
                                namespace2 = xmlPullParser.getNamespace();
                            }
                        }
                        iNextTag2 = xmlPullParser.nextTag();
                        name2 = xmlPullParser.getName();
                        xmlPullParser.getNamespace();
                    }
                }
            }
            iNextTag = xmlPullParser.nextTag();
            name = xmlPullParser.getName();
            namespace = xmlPullParser.getNamespace();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhmq, defpackage.dhle
    public final void c(XmlSerializer xmlSerializer) throws IllegalStateException, IOException, IllegalArgumentException {
        xmlSerializer.startTag("http://www.opengis.net/gml", "Polygon");
        String str = this.b;
        if (str != null) {
            xmlSerializer.attribute("", "srsName", str);
        }
        if (this.a != null) {
            xmlSerializer.startTag("http://www.opengis.net/gml", "exterior");
            this.a.c(xmlSerializer);
            xmlSerializer.endTag("http://www.opengis.net/gml", "exterior");
        }
        xmlSerializer.endTag("http://www.opengis.net/gml", "Polygon");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    @Override // defpackage.dhmj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean equals(Object obj) {
        List list;
        dhnb dhnbVar;
        if (!(obj instanceof dhmz)) {
            return false;
        }
        dhmz dhmzVar = (dhmz) obj;
        dhmx dhmxVar = this.a;
        dhmx dhmxVar2 = dhmzVar.a;
        dhnb dhnbVar2 = dhmxVar.b;
        if (dhnbVar2 == null || ((dhnbVar = dhmxVar2.b) != null && dhnbVar.equals(dhnbVar2))) {
            if (dhmxVar.a == null || dhmxVar2.a() == null) {
                list = dhmxVar.a;
                if ((list != null || dhmxVar2.a != null) && (list != null || dhmxVar2.a == null)) {
                    String str = this.b;
                    return str != null ? str.equals(dhmzVar.b) : dhmzVar.b == null;
                }
            } else if (dhmxVar.a.size() == dhmxVar2.a.size()) {
                for (int i = 0; i < dhmxVar.a.size(); i++) {
                    if (!((dhna) dhmxVar.a.get(i)).equals(dhmxVar2.a.get(i))) {
                        break;
                    }
                }
                list = dhmxVar.a;
                if (list != null) {
                    String str2 = this.b;
                    if (str2 != null) {
                    }
                } else {
                    String str22 = this.b;
                    if (str22 != null) {
                    }
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Objects.hashCode(this.a);
    }
}
