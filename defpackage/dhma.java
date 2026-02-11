package defpackage;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlSerializer;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhma {
    public String a;
    private String b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhma() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(XmlSerializer xmlSerializer, String str) throws IllegalStateException, IOException, IllegalArgumentException {
        xmlSerializer.startTag(str, "note");
        String str2 = this.b;
        if (str2 != null) {
            xmlSerializer.attribute("http://www.w3.org/XML/1998/namespace", "lang", str2);
        }
        xmlSerializer.text(this.a);
        xmlSerializer.endTag(str, "note");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(XmlPullParser xmlPullParser) {
        this.b = xmlPullParser.getAttributeValue("http://www.w3.org/XML/1998/namespace", "lang");
        this.a = xmlPullParser.nextText();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public dhma(String str) {
        if (str == null) {
            throw new IllegalArgumentException("value MUST NOT be null");
        }
        this.a = str;
    }
}
