package defpackage;

import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dfah extends ArrayList {
    private static final long serialVersionUID = 5193682565287307651L;
    public final dfae a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfah(dfae dfaeVar) {
        dfaeVar.getClass();
        this.a = dfaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static dfah a(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        char c;
        String name = xmlPullParser.getName();
        String attributeValue = xmlPullParser.getAttributeValue("", "state");
        dfah dfahVar = new dfah(attributeValue == null ? dfae.FULL : dfae.a(attributeValue));
        int iNextTag = xmlPullParser.nextTag();
        String namespace = xmlPullParser.getNamespace();
        String name2 = xmlPullParser.getName();
        while (true) {
            if (iNextTag == 3 && name2.equals(name)) {
                return dfahVar;
            }
            if ("urn:ietf:params:xml:ns:conference-info".equals(namespace)) {
                if (name2.equals("entry")) {
                    String name3 = xmlPullParser.getName();
                    int iNextTag2 = xmlPullParser.nextTag();
                    String namespace2 = xmlPullParser.getNamespace();
                    String name4 = xmlPullParser.getName();
                    dezx dezxVarA = null;
                    String strNextText = "";
                    String strNextText2 = strNextText;
                    String strNextText3 = strNextText2;
                    while (true) {
                        if (iNextTag2 == 3 && name4.equals(name3)) {
                            dfahVar.add(new dfag(strNextText, strNextText2, strNextText3, dezxVarA));
                        } else {
                            if ("urn:ietf:params:xml:ns:conference-info".equals(namespace2)) {
                                switch (name4.hashCode()) {
                                    case -615513399:
                                        if (!name4.equals("modified")) {
                                            c = 65535;
                                            break;
                                        } else {
                                            c = 3;
                                            break;
                                        }
                                    case -220463842:
                                        if (name4.equals("purpose")) {
                                            c = 2;
                                            break;
                                        }
                                        break;
                                    case 116076:
                                        if (name4.equals(ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI)) {
                                            c = 0;
                                            break;
                                        }
                                        break;
                                    case 1569093464:
                                        if (name4.equals("display-text")) {
                                            c = 1;
                                            break;
                                        }
                                        break;
                                }
                                if (c == 0) {
                                    strNextText = xmlPullParser.nextText();
                                } else if (c == 1) {
                                    strNextText2 = xmlPullParser.nextText();
                                } else if (c == 2) {
                                    strNextText3 = xmlPullParser.nextText();
                                } else if (c == 3) {
                                    dezxVarA = dezx.a(xmlPullParser);
                                }
                            }
                            iNextTag2 = xmlPullParser.nextTag();
                            namespace2 = xmlPullParser.getNamespace();
                            name4 = xmlPullParser.getName();
                        }
                    }
                } else if (dezk.a()) {
                    dhlf.e(xmlPullParser);
                }
            }
            iNextTag = xmlPullParser.nextTag();
            namespace = xmlPullParser.getNamespace();
            name2 = xmlPullParser.getName();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public final void b(XmlSerializer xmlSerializer, String str) throws IllegalStateException, IOException, IllegalArgumentException {
        xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", str);
        dfae dfaeVar = this.a;
        if (dfaeVar != dfae.NONE && dfaeVar != dfae.FULL) {
            xmlSerializer.attribute("", "state", dfaeVar.e);
        }
        int size = size();
        for (int i = 0; i < size; i++) {
            dfag dfagVar = (dfag) get(i);
            xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "entry");
            String str2 = dfagVar.a;
            if (!str2.isEmpty()) {
                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI);
                xmlSerializer.text(str2);
                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", ConversationSuggestion.SUGGESTION_PROPERTY_WEB_URI);
            }
            String str3 = dfagVar.b;
            if (!str3.isEmpty()) {
                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "display-text");
                xmlSerializer.text(str3);
                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "display-text");
            }
            String str4 = dfagVar.c;
            if (!str4.isEmpty()) {
                xmlSerializer.startTag("urn:ietf:params:xml:ns:conference-info", "purpose");
                xmlSerializer.text(str4);
                xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "purpose");
            }
            dezx dezxVar = dfagVar.d;
            if (dezxVar != null) {
                dezxVar.b(xmlSerializer, "modified");
            }
            xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", "entry");
        }
        xmlSerializer.endTag("urn:ietf:params:xml:ns:conference-info", str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof dfah)) {
            return false;
        }
        dfah dfahVar = (dfah) obj;
        if (this.a == dfahVar.a) {
            return super.equals(dfahVar);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.util.AbstractCollection
    public final String toString() {
        return "State: " + String.valueOf(this.a) + " " + Arrays.toString(toArray());
    }
}
