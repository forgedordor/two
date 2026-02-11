package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.car.app.model.Alert;
import com.google.android.ims.rcsservice.businessinfo.BusinessInfoDatabaseConstants;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kyz {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static float a(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, float f) {
        return !i(xmlPullParser, str) ? f : typedArray.getFloat(i, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int b(Context context, int i, int i2) {
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(i, typedValue, true);
        return typedValue.resourceId != 0 ? i : i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int c(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i, int i2) {
        return !i(xmlPullParser, str) ? i2 : typedArray.getInt(i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int d(TypedArray typedArray, int i, int i2, int i3) {
        return typedArray.getResourceId(i, typedArray.getResourceId(i2, i3));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static TypedArray e(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static CharSequence f(TypedArray typedArray, int i, int i2) {
        CharSequence text = typedArray.getText(i);
        return text == null ? typedArray.getText(i2) : text;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String g(TypedArray typedArray, int i, int i2) {
        String string = typedArray.getString(i);
        return string == null ? typedArray.getString(i2) : string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean h(TypedArray typedArray, int i, int i2, boolean z) {
        return typedArray.getBoolean(i, typedArray.getBoolean(i2, z));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean i(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static CharSequence[] j(TypedArray typedArray, int i, int i2) {
        CharSequence[] textArray = typedArray.getTextArray(i);
        return textArray == null ? typedArray.getTextArray(i2) : textArray;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int k(TypedArray typedArray, int i, int i2) {
        return typedArray.getInt(i, typedArray.getInt(i2, Alert.DURATION_SHOW_INDEFINITELY));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean l(TypedArray typedArray, XmlPullParser xmlPullParser, boolean z) {
        return !i(xmlPullParser, "autoMirrored") ? z : typedArray.getBoolean(5, z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int m(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i) {
        if (i(xmlPullParser, str)) {
            return typedArray.getColor(i, 0);
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ColorStateList n(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme) {
        if (!i(xmlPullParser, "tint")) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        typedArray.getValue(1, typedValue);
        if (typedValue.type == 2) {
            typedValue.toString();
            throw new UnsupportedOperationException("Failed to resolve attribute at index 1: ".concat(typedValue.toString()));
        }
        if (typedValue.type >= 28 && typedValue.type <= 31) {
            return ColorStateList.valueOf(typedValue.data);
        }
        Resources resources = typedArray.getResources();
        int resourceId = typedArray.getResourceId(1, 0);
        int i = kyj.a;
        try {
            return kyj.a(resources, resources.getXml(resourceId), theme);
        } catch (Exception e) {
            Log.e("CSLCompat", "Failed to inflate ColorStateList.", e);
            return null;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0179, code lost:
    
        if (r12.size() <= 0) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x017b, code lost:
    
        r0 = new defpackage.kyp(r12, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x0181, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0182, code lost:
    
        if (r0 == null) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0186, code lost:
    
        if (r18 == false) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0188, code lost:
    
        r0 = new defpackage.kyp(r8, r3, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x018e, code lost:
    
        r0 = new defpackage.kyp(r8, r11);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0194, code lost:
    
        if (r13 == 1) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0197, code lost:
    
        if (r13 == 2) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0199, code lost:
    
        r13 = new android.graphics.LinearGradient(r22, r23, r16, r17, r0.a, r0.b, defpackage.kyq.a(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01af, code lost:
    
        r13 = new android.graphics.SweepGradient(r10, r5, r0.a, r0.b);
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01bd, code lost:
    
        if (r21 <= 0.0f) goto L74;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01bf, code lost:
    
        r13 = new android.graphics.RadialGradient(r10, r5, r21, r0.a, r0.b, defpackage.kyq.a(r9));
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01d6, code lost:
    
        r0 = new defpackage.kyk(r13, null, 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01e5, code lost:
    
        throw new org.xmlpull.v1.XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0222 A[Catch: Exception -> 0x0232, TRY_LEAVE, TryCatch #0 {Exception -> 0x0232, blocks: (B:12:0x0039, B:13:0x0041, B:17:0x004c, B:18:0x0053, B:19:0x0054, B:34:0x0080, B:36:0x008a, B:37:0x0102, B:39:0x010c, B:56:0x0175, B:58:0x017b, B:68:0x0199, B:73:0x01d6, B:69:0x01af, B:72:0x01bf, B:74:0x01de, B:75:0x01e5, B:63:0x0188, B:64:0x018e, B:46:0x011c, B:48:0x0128, B:51:0x013c, B:52:0x0158, B:53:0x016b, B:76:0x01e6, B:77:0x0203, B:78:0x0204, B:79:0x0221, B:80:0x0222), top: B:88:0x0039 }] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x023d A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static kyk o(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i) throws XmlPullParserException, Resources.NotFoundException, IOException {
        kyk kykVar;
        XmlResourceParser xml;
        AttributeSet attributeSetAsAttributeSet;
        int next;
        char c;
        float f;
        if (i(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i, typedValue);
            if (typedValue.type >= 28 && typedValue.type <= 31) {
                return new kyk(null, null, typedValue.data);
            }
            Resources resources = typedArray.getResources();
            try {
                xml = resources.getXml(typedArray.getResourceId(i, 0));
                attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            } catch (Exception e) {
                Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e);
                kykVar = null;
            }
            do {
                next = xml.next();
                if (next == 2) {
                    String name = xml.getName();
                    int iHashCode = name.hashCode();
                    if (iHashCode != 89650992) {
                        c = (iHashCode == 1191572447 && name.equals("selector")) ? (char) 0 : (char) 65535;
                        if (c == 0) {
                            if (c != 1) {
                                throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
                            }
                            String name2 = xml.getName();
                            if (!name2.equals("gradient")) {
                                throw new XmlPullParserException(xml.getPositionDescription() + ": invalid gradient color tag " + name2);
                            }
                            TypedArray typedArrayE = e(resources, theme, attributeSetAsAttributeSet, kui.d);
                            float fA = a(typedArrayE, xml, "startX", 8, 0.0f);
                            float fA2 = a(typedArrayE, xml, "startY", 9, 0.0f);
                            float fA3 = a(typedArrayE, xml, "endX", 10, 0.0f);
                            float fA4 = a(typedArrayE, xml, "endY", 11, 0.0f);
                            float fA5 = a(typedArrayE, xml, "centerX", 3, 0.0f);
                            float fA6 = a(typedArrayE, xml, "centerY", 4, 0.0f);
                            int iC = c(typedArrayE, xml, BusinessInfoDatabaseConstants.BusinessInfoPropertiesTableConstants.Columns.TYPE, 2, 0);
                            int iM = m(typedArrayE, xml, "startColor", 0);
                            boolean zI = i(xml, "centerColor");
                            int iM2 = m(typedArrayE, xml, "centerColor", 7);
                            int iM3 = m(typedArrayE, xml, "endColor", 1);
                            int i2 = 1;
                            int iC2 = c(typedArrayE, xml, "tileMode", 6, 0);
                            float fA7 = a(typedArrayE, xml, "gradientRadius", 5, 0.0f);
                            typedArrayE.recycle();
                            int depth = xml.getDepth() + 1;
                            ArrayList arrayList = new ArrayList(20);
                            ArrayList arrayList2 = new ArrayList(20);
                            while (true) {
                                int next2 = xml.next();
                                float f2 = fA;
                                if (next2 == i2) {
                                    f = fA2;
                                    break;
                                }
                                int depth2 = xml.getDepth();
                                f = fA2;
                                if (depth2 < depth && next2 == 3) {
                                    break;
                                }
                                if (next2 == 2 && depth2 <= depth && xml.getName().equals("item")) {
                                    TypedArray typedArrayE2 = e(resources, theme, attributeSetAsAttributeSet, kui.e);
                                    boolean zHasValue = typedArrayE2.hasValue(0);
                                    boolean zHasValue2 = typedArrayE2.hasValue(1);
                                    if (!zHasValue || !zHasValue2) {
                                        break;
                                    }
                                    int color = typedArrayE2.getColor(0, 0);
                                    float f3 = typedArrayE2.getFloat(1, 0.0f);
                                    typedArrayE2.recycle();
                                    arrayList2.add(Integer.valueOf(color));
                                    arrayList.add(Float.valueOf(f3));
                                }
                                fA = f2;
                                fA2 = f;
                                i2 = 1;
                            }
                            throw new XmlPullParserException(String.valueOf(xml.getPositionDescription()).concat(": <item> tag requires a 'color' attribute and a 'offset' attribute!"));
                        }
                        ColorStateList colorStateListB = kyj.b(resources, xml, attributeSetAsAttributeSet, theme);
                        kykVar = new kyk(null, colorStateListB, colorStateListB.getDefaultColor());
                        if (kykVar != null) {
                            return kykVar;
                        }
                    } else {
                        if (name.equals("gradient")) {
                            c = 1;
                        }
                        if (c == 0) {
                        }
                        if (kykVar != null) {
                        }
                    }
                }
            } while (next != 1);
            throw new XmlPullParserException("No start tag found");
        }
        return new kyk(null, null, 0);
    }
}
