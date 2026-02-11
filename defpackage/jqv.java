package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.util.Xml;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import java.io.IOException;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jqv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x023f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final jqn a(Resources.Theme theme, Resources resources, XmlResourceParser xmlResourceParser, int i) throws XmlPullParserException, Resources.NotFoundException, IOException {
        long jC;
        int i2;
        int i3;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlResourceParser);
        ipx ipxVar = new ipx(xmlResourceParser);
        int[] iArr = ipy.a;
        TypedArray typedArrayC = ipxVar.c(resources, theme, attributeSetAsAttributeSet, ipy.a);
        XmlPullParser xmlPullParser = ipxVar.a;
        boolean zL = kyz.l(typedArrayC, xmlPullParser, false);
        ipxVar.e(typedArrayC.getChangingConfigurations());
        float fA = ipxVar.a(typedArrayC, "viewportWidth", 7, 0.0f);
        float fA2 = ipxVar.a(typedArrayC, "viewportHeight", 8, 0.0f);
        if (fA <= 0.0f) {
            throw new XmlPullParserException(String.valueOf(typedArrayC.getPositionDescription()).concat("<VectorGraphic> tag requires viewportWidth > 0"));
        }
        if (fA2 <= 0.0f) {
            throw new XmlPullParserException(String.valueOf(typedArrayC.getPositionDescription()).concat("<VectorGraphic> tag requires viewportHeight > 0"));
        }
        float f = ipxVar.f(typedArrayC, 3);
        float f2 = ipxVar.f(typedArrayC, 2);
        if (typedArrayC.hasValue(1)) {
            TypedValue typedValue = new TypedValue();
            typedArrayC.getValue(1, typedValue);
            if (typedValue.type == 2) {
                jC = ije.h;
            } else {
                ColorStateList colorStateListN = kyz.n(typedArrayC, xmlPullParser, theme);
                ipxVar.e(typedArrayC.getChangingConfigurations());
                jC = colorStateListN != null ? ijg.c(colorStateListN.getDefaultColor()) : ije.h;
            }
        } else {
            jC = ije.h;
        }
        long j = jC;
        int i4 = typedArrayC.getInt(6, -1);
        ipxVar.e(typedArrayC.getChangingConfigurations());
        if (i4 == -1) {
            i2 = 5;
        } else if (i4 == 3) {
            i2 = 3;
        } else if (i4 != 5) {
            if (i4 != 9) {
                switch (i4) {
                    case 14:
                        i2 = 13;
                        break;
                    case 15:
                        i2 = 14;
                        break;
                    case 16:
                        i2 = 12;
                        break;
                }
            } else {
                i2 = 9;
            }
        }
        float f3 = f / resources.getDisplayMetrics().density;
        float f4 = f2 / resources.getDisplayMetrics().density;
        typedArrayC.recycle();
        int i5 = 2;
        iog iogVar = new iog(null, f3, f4, fA, fA2, j, i2, zL, 1);
        int i6 = 0;
        for (int i7 = 3; xmlResourceParser.getEventType() != 1 && (xmlResourceParser.getDepth() > 0 || xmlResourceParser.getEventType() != i7); i7 = 3) {
            int eventType = xmlPullParser.getEventType();
            if (eventType != i5) {
                if (eventType == i7 && fdbq.f("group", xmlPullParser.getName())) {
                    int i8 = i6 + 1;
                    for (int i9 = 0; i9 < i8; i9++) {
                        iogVar.d();
                    }
                    i6 = 0;
                }
                xmlResourceParser.next();
                i5 = 2;
            } else {
                String name = xmlPullParser.getName();
                if (name != null) {
                    int iHashCode = name.hashCode();
                    if (iHashCode != -1649314686) {
                        if (iHashCode != 3433509) {
                            if (iHashCode == 98629247 && name.equals("group")) {
                                TypedArray typedArrayC2 = ipxVar.c(resources, theme, attributeSetAsAttributeSet, ipy.b);
                                float fA3 = ipxVar.a(typedArrayC2, "rotation", 5, 0.0f);
                                float fG = ipxVar.g(typedArrayC2, 1);
                                float fG2 = ipxVar.g(typedArrayC2, i5);
                                float fA4 = ipxVar.a(typedArrayC2, "scaleX", i7, 1.0f);
                                float fA5 = ipxVar.a(typedArrayC2, "scaleY", 4, 1.0f);
                                float fA6 = ipxVar.a(typedArrayC2, "translateX", 6, 0.0f);
                                float fA7 = ipxVar.a(typedArrayC2, "translateY", 7, 0.0f);
                                String strD = ipxVar.d(typedArrayC2, 0);
                                String str = strD == null ? "" : strD;
                                typedArrayC2.recycle();
                                iogVar.b(str, fA3, fG, fG2, fA4, fA5, fA6, fA7, ipr.a);
                            }
                        } else if (name.equals("path")) {
                            TypedArray typedArrayC3 = ipxVar.c(resources, theme, attributeSetAsAttributeSet, ipy.c);
                            if (!kyz.i(xmlPullParser, "pathData")) {
                                throw new IllegalArgumentException("No path data available");
                            }
                            String strD2 = ipxVar.d(typedArrayC3, 0);
                            String str2 = strD2 == null ? "" : strD2;
                            String strD3 = ipxVar.d(typedArrayC3, i5);
                            List listA = strD3 == null ? ipr.a : ipi.a(ipxVar.b, strD3);
                            kyk kykVarH = ipxVar.h(typedArrayC3, theme, "fillColor", 1);
                            float fA8 = ipxVar.a(typedArrayC3, "fillAlpha", 12, 1.0f);
                            int iB = ipxVar.b(typedArrayC3, "strokeLineCap", 8, -1);
                            if (iB == 0) {
                                i3 = 0;
                                int iB2 = ipxVar.b(typedArrayC3, "strokeLineJoin", 9, -1);
                                int i10 = iB2 == 0 ? iB2 != 1 ? 2 : 1 : 0;
                                float fA9 = ipxVar.a(typedArrayC3, "strokeMiterLimit", 10, 1.0f);
                                kyk kykVarH2 = ipxVar.h(typedArrayC3, theme, "strokeColor", i7);
                                float fA10 = ipxVar.a(typedArrayC3, "strokeAlpha", 11, 1.0f);
                                float fA11 = ipxVar.a(typedArrayC3, "strokeWidth", 4, 1.0f);
                                float fA12 = ipxVar.a(typedArrayC3, "trimPathEnd", 6, 1.0f);
                                float fA13 = ipxVar.a(typedArrayC3, "trimPathOffset", 7, 0.0f);
                                float fA14 = ipxVar.a(typedArrayC3, "trimPathStart", 5, 0.0f);
                                int iB3 = ipxVar.b(typedArrayC3, "fillType", 13, 0);
                                typedArrayC3.recycle();
                                iogVar.c(listA, iB3 != 0 ? 0 : 1, str2, ipz.a(kykVarH), fA8, ipz.a(kykVarH2), fA10, fA11, i3, i10, fA9, fA14, fA12, fA13);
                            } else {
                                if (iB == 1) {
                                    i3 = 1;
                                } else if (iB == i5) {
                                    i3 = i5;
                                }
                                int iB22 = ipxVar.b(typedArrayC3, "strokeLineJoin", 9, -1);
                                if (iB22 == 0) {
                                }
                                float fA92 = ipxVar.a(typedArrayC3, "strokeMiterLimit", 10, 1.0f);
                                kyk kykVarH22 = ipxVar.h(typedArrayC3, theme, "strokeColor", i7);
                                float fA102 = ipxVar.a(typedArrayC3, "strokeAlpha", 11, 1.0f);
                                float fA112 = ipxVar.a(typedArrayC3, "strokeWidth", 4, 1.0f);
                                float fA122 = ipxVar.a(typedArrayC3, "trimPathEnd", 6, 1.0f);
                                float fA132 = ipxVar.a(typedArrayC3, "trimPathOffset", 7, 0.0f);
                                float fA142 = ipxVar.a(typedArrayC3, "trimPathStart", 5, 0.0f);
                                int iB32 = ipxVar.b(typedArrayC3, "fillType", 13, 0);
                                typedArrayC3.recycle();
                                iogVar.c(listA, iB32 != 0 ? 0 : 1, str2, ipz.a(kykVarH), fA8, ipz.a(kykVarH22), fA102, fA112, i3, i10, fA92, fA142, fA122, fA132);
                            }
                            xmlResourceParser.next();
                            i5 = 2;
                        }
                        xmlResourceParser.next();
                        i5 = 2;
                    } else {
                        if (name.equals("clip-path")) {
                            i6++;
                            TypedArray typedArrayC4 = ipxVar.c(resources, theme, attributeSetAsAttributeSet, ipy.d);
                            String strD4 = ipxVar.d(typedArrayC4, 0);
                            String str3 = strD4 == null ? "" : strD4;
                            String strD5 = ipxVar.d(typedArrayC4, 1);
                            List listA2 = strD5 == null ? ipr.a : ipi.a(ipxVar.b, strD5);
                            typedArrayC4.recycle();
                            iogVar.b(str3, 0.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, listA2);
                        }
                        xmlResourceParser.next();
                        i5 = 2;
                    }
                    xmlResourceParser.next();
                    i5 = 2;
                }
            }
            xmlResourceParser.next();
            i5 = 2;
        }
        return new jqn(iogVar.a(), i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final ioi b(int i, hml hmlVar) {
        Context context = (Context) hmlVar.e(AndroidCompositionLocals_androidKt.b);
        Resources resources = (Resources) hmlVar.e(AndroidCompositionLocals_androidKt.c);
        Resources.Theme theme = context.getTheme();
        Object configuration = resources.getConfiguration();
        boolean zD = hmlVar.D(configuration) | hmlVar.B(i) | hmlVar.D(resources) | hmlVar.D(theme);
        Object objF = hmlVar.f();
        if (zD || objF == hmk.a) {
            TypedValue typedValue = new TypedValue();
            resources.getValue(i, typedValue, true);
            XmlResourceParser xml = resources.getXml(i);
            ipz.b(xml);
            objF = a(theme, resources, xml, typedValue.changingConfigurations).a;
            hmlVar.y(objF);
        }
        return (ioi) objF;
    }
}
