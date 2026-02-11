package defpackage;

import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

/* compiled from: PG */
/* loaded from: classes.dex */
final class nqj {
    private static final String[] a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    private static final String[] b = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    private static final String[] c = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0089, code lost:
    
        r9 = -9223372036854775807L;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static nqf a(String str) throws XmlPullParserException, IOException, NumberFormatException {
        long j;
        ekgb ekgbVarS;
        try {
            XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
            xmlPullParserNewPullParser.setInput(new StringReader(str));
            xmlPullParserNewPullParser.next();
            if (!mgc.c(xmlPullParserNewPullParser, "x:xmpmeta")) {
                throw new mby("Couldn't find xmp metadata", null, true, 1);
            }
            int i = ekgb.d;
            ekgb ekgbVar = ekoe.a;
            ekgb ekgbVarB = ekgbVar;
            long j2 = -9223372036854775807L;
            do {
                xmlPullParserNewPullParser.next();
                if (mgc.c(xmlPullParserNewPullParser, "rdf:Description")) {
                    String[] strArr = a;
                    int i2 = 0;
                    for (int i3 = 0; i3 < 4; i3++) {
                        String strA = mgc.a(xmlPullParserNewPullParser, strArr[i3]);
                        if (strA != null) {
                            if (Integer.parseInt(strA) != 1) {
                                return null;
                            }
                            String[] strArr2 = b;
                            int i4 = 0;
                            while (true) {
                                if (i4 >= 4) {
                                    break;
                                }
                                String strA2 = mgc.a(xmlPullParserNewPullParser, strArr2[i4]);
                                if (strA2 != null) {
                                    j = Long.parseLong(strA2);
                                    if (j == -1) {
                                    }
                                } else {
                                    i4++;
                                }
                            }
                            String[] strArr3 = c;
                            while (true) {
                                if (i2 >= 2) {
                                    ekgbVarS = ekgbVar;
                                    break;
                                }
                                String strA3 = mgc.a(xmlPullParserNewPullParser, strArr3[i2]);
                                if (strA3 != null) {
                                    ekgbVarS = ekgb.s(new nqe("image/jpeg", 0L, 0L), new nqe("video/mp4", Long.parseLong(strA3), 0L));
                                    break;
                                }
                                i2++;
                            }
                            long j3 = j;
                            ekgbVarB = ekgbVarS;
                            j2 = j3;
                        }
                    }
                    return null;
                }
                if (mgc.c(xmlPullParserNewPullParser, "Container:Directory")) {
                    ekgbVarB = b(xmlPullParserNewPullParser, "Container", "Item");
                } else if (mgc.c(xmlPullParserNewPullParser, "GContainer:Directory")) {
                    ekgbVarB = b(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
                }
            } while (!mgc.b(xmlPullParserNewPullParser, "x:xmpmeta"));
            if (ekgbVarB.isEmpty()) {
                return null;
            }
            return new nqf(j2, ekgbVarB);
        } catch (NumberFormatException | mby | XmlPullParserException unused) {
            mff.f("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static ekgb b(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        int i = ekgb.d;
        ekfw ekfwVar = new ekfw();
        do {
            String strConcat = str.concat(":Item");
            xmlPullParser.next();
            if (mgc.c(xmlPullParser, strConcat)) {
                String strConcat2 = str2.concat(":Mime");
                String strConcat3 = str2.concat(":Semantic");
                String strConcat4 = str2.concat(":Length");
                String strConcat5 = str2.concat(":Padding");
                String strA = mgc.a(xmlPullParser, strConcat2);
                String strA2 = mgc.a(xmlPullParser, strConcat3);
                String strA3 = mgc.a(xmlPullParser, strConcat4);
                String strA4 = mgc.a(xmlPullParser, strConcat5);
                if (strA == null || strA2 == null) {
                    return ekoe.a;
                }
                ekfwVar.h(new nqe(strA, strA3 != null ? Long.parseLong(strA3) : 0L, strA4 != null ? Long.parseLong(strA4) : 0L));
            }
        } while (!mgc.b(xmlPullParser, str.concat(":Directory")));
        return ekfwVar.g();
    }
}
