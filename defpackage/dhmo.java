package defpackage;

import j$.util.Objects;
import java.io.IOException;
import java.util.Arrays;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlSerializer;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhmo {
    public Double a;
    private final String b;
    private String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhmo(Double d) {
        this.c = "urn:ogc:def:uom:EPSG::9001";
        this.b = "radius";
        this.a = d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(XmlSerializer xmlSerializer) throws IllegalStateException, IOException, IllegalArgumentException {
        String str = this.b;
        xmlSerializer.startTag("http://www.opengis.net/pidflo/1.0", str);
        xmlSerializer.attribute("", "uom", String.valueOf(this.c));
        Double d = this.a;
        if (d != null) {
            xmlSerializer.text(d.toString());
        }
        xmlSerializer.endTag("http://www.opengis.net/pidflo/1.0", str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(XmlPullParser xmlPullParser) {
        this.c = xmlPullParser.getAttributeValue("", "uom");
        this.a = Double.valueOf(xmlPullParser.nextText());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof dhmo)) {
            return false;
        }
        dhmo dhmoVar = (dhmo) obj;
        return this.b.equals(dhmoVar.b) && eolk.b(this.a.doubleValue(), dhmoVar.a.doubleValue(), 1.0E-5d) && Objects.equals(this.c, dhmoVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.b, this.a, Objects.toString(this.c, "")});
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dhmo(String str) {
        this.c = "urn:ogc:def:uom:EPSG::9001";
        this.b = str;
    }
}
