package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kyy {
    private static final ThreadLocal c = new ThreadLocal();
    public static final WeakHashMap a = new WeakHashMap(0);
    public static final Object b = new Object();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static float a(Resources resources, int i) throws Resources.NotFoundException {
        if (Build.VERSION.SDK_INT >= 29) {
            return resources.getFloat(i);
        }
        TypedValue typedValueC = c();
        resources.getValue(i, typedValueC, true);
        if (typedValueC.type == 4) {
            return typedValueC.getFloat();
        }
        throw new Resources.NotFoundException("Resource ID #0x" + Integer.toHexString(i) + " type #0x" + Integer.toHexString(typedValueC.type) + " is not valid");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Typeface b(Context context, int i) {
        if (context.isRestricted()) {
            return null;
        }
        return e(context, i, new TypedValue(), 0, null, false, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static TypedValue c() {
        ThreadLocal threadLocal = c;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(Context context, int i, kyw kywVar) {
        if (context.isRestricted()) {
            kywVar.c(-4);
        } else {
            e(context, i, new TypedValue(), 0, kywVar, false, false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Typeface e(Context context, int i, TypedValue typedValue, int i2, kyw kywVar, boolean z, boolean z2) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        Typeface typefaceF = f(context, resources, typedValue, i, i2, kywVar, z, z2);
        if (typefaceF != null || kywVar != null || z2) {
            return typefaceF;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }

    /* JADX DEBUG: Class process forced to load method for inline: kzg.a(java.lang.Object[]):java.util.List */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:101:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x019a A[Catch: IOException -> 0x0262, XmlPullParserException -> 0x0265, TryCatch #6 {IOException -> 0x0262, XmlPullParserException -> 0x0265, blocks: (B:30:0x0083, B:34:0x00b1, B:36:0x00b8, B:37:0x00bc, B:39:0x00c2, B:41:0x00cc, B:84:0x019a, B:86:0x01a1, B:88:0x01a6, B:90:0x01ac, B:92:0x01b2, B:95:0x01b9, B:97:0x01c6, B:102:0x01d2, B:105:0x01d8, B:112:0x01e4, B:114:0x01e8, B:116:0x01f6, B:118:0x0215, B:125:0x0235, B:117:0x0208, B:119:0x021d, B:122:0x022b, B:123:0x022f, B:42:0x00dc, B:43:0x00e1, B:45:0x00e8, B:47:0x00ef, B:49:0x00fb, B:52:0x010f, B:56:0x011f, B:60:0x012b, B:63:0x0134, B:67:0x013d, B:71:0x0150, B:72:0x015b, B:74:0x0162, B:75:0x0166, B:76:0x0172, B:77:0x0179, B:80:0x0180, B:81:0x018f, B:131:0x0245), top: B:162:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01a6 A[Catch: IOException -> 0x0262, XmlPullParserException -> 0x0265, TryCatch #6 {IOException -> 0x0262, XmlPullParserException -> 0x0265, blocks: (B:30:0x0083, B:34:0x00b1, B:36:0x00b8, B:37:0x00bc, B:39:0x00c2, B:41:0x00cc, B:84:0x019a, B:86:0x01a1, B:88:0x01a6, B:90:0x01ac, B:92:0x01b2, B:95:0x01b9, B:97:0x01c6, B:102:0x01d2, B:105:0x01d8, B:112:0x01e4, B:114:0x01e8, B:116:0x01f6, B:118:0x0215, B:125:0x0235, B:117:0x0208, B:119:0x021d, B:122:0x022b, B:123:0x022f, B:42:0x00dc, B:43:0x00e1, B:45:0x00e8, B:47:0x00ef, B:49:0x00fb, B:52:0x010f, B:56:0x011f, B:60:0x012b, B:63:0x0134, B:67:0x013d, B:71:0x0150, B:72:0x015b, B:74:0x0162, B:75:0x0166, B:76:0x0172, B:77:0x0179, B:80:0x0180, B:81:0x018f, B:131:0x0245), top: B:162:0x004b }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Typeface f(Context context, Resources resources, TypedValue typedValue, int i, int i2, kyw kywVar, boolean z, boolean z2) throws XmlPullParserException, NoSuchFieldException, Resources.NotFoundException, IOException {
        String str;
        Typeface typeface;
        int next;
        Typeface typeface2;
        Object kylVar;
        Typeface typefaceA;
        Typeface typefaceCreate;
        boolean z3;
        if (typedValue.string == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String string = typedValue.string.toString();
        if (!string.startsWith("res/")) {
            if (kywVar != null) {
                kywVar.c(-3);
            }
            return null;
        }
        int i3 = typedValue.assetCookie;
        cub cubVar = kzi.b;
        Typeface typeface3 = (Typeface) cubVar.c(kzi.b(resources, i, string, i3, i2));
        if (typeface3 != null) {
            if (kywVar != null) {
                kywVar.d(typeface3);
            }
            return typeface3;
        }
        if (z2) {
            return null;
        }
        try {
            try {
                if (!string.toLowerCase().endsWith(".xml")) {
                    typeface = null;
                    str = string;
                    try {
                        Typeface typefaceA2 = kzi.a(context, resources, i, str, typedValue.assetCookie, i2);
                        if (kywVar != null) {
                            if (typefaceA2 != null) {
                                kywVar.d(typefaceA2);
                                return typefaceA2;
                            }
                            kywVar.c(-3);
                        }
                        return typefaceA2;
                    } catch (IOException e) {
                        e = e;
                        Log.e("ResourcesCompat", "Failed to read xml resource ".concat(String.valueOf(str)), e);
                        if (kywVar != null) {
                            kywVar.c(-3);
                        }
                        return typeface;
                    } catch (XmlPullParserException e2) {
                        e = e2;
                        Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(String.valueOf(str)), e);
                        if (kywVar != null) {
                        }
                        return typeface;
                    }
                }
                try {
                    XmlResourceParser xml = resources.getXml(i);
                    do {
                        next = xml.next();
                        if (next == 2) {
                            xml.require(2, null, "font-family");
                            if (xml.getName().equals("font-family")) {
                                TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xml), kui.b);
                                String string2 = typedArrayObtainAttributes.getString(0);
                                typeface2 = null;
                                String string3 = typedArrayObtainAttributes.getString(5);
                                String string4 = typedArrayObtainAttributes.getString(6);
                                String string5 = typedArrayObtainAttributes.getString(2);
                                int resourceId = typedArrayObtainAttributes.getResourceId(1, 0);
                                int integer = typedArrayObtainAttributes.getInteger(3, 1);
                                int integer2 = typedArrayObtainAttributes.getInteger(4, 500);
                                String string6 = typedArrayObtainAttributes.getString(7);
                                typedArrayObtainAttributes.recycle();
                                if (string2 == null || string3 == null || string4 == null) {
                                    ArrayList arrayList = new ArrayList();
                                    while (xml.next() != 3) {
                                        if (xml.getEventType() == 2) {
                                            if (xml.getName().equals("font")) {
                                                TypedArray typedArrayObtainAttributes2 = resources.obtainAttributes(Xml.asAttributeSet(xml), kui.c);
                                                int i4 = typedArrayObtainAttributes2.getInt(true != typedArrayObtainAttributes2.hasValue(8) ? 1 : 8, 400);
                                                boolean z4 = typedArrayObtainAttributes2.getInt(true != typedArrayObtainAttributes2.hasValue(6) ? 2 : 6, 0) == 1;
                                                int i5 = true != typedArrayObtainAttributes2.hasValue(9) ? 3 : 9;
                                                String string7 = typedArrayObtainAttributes2.getString(true != typedArrayObtainAttributes2.hasValue(7) ? 4 : 7);
                                                int i6 = typedArrayObtainAttributes2.getInt(i5, 0);
                                                int i7 = true != typedArrayObtainAttributes2.hasValue(5) ? 0 : 5;
                                                int resourceId2 = typedArrayObtainAttributes2.getResourceId(i7, 0);
                                                String string8 = typedArrayObtainAttributes2.getString(i7);
                                                typedArrayObtainAttributes2.recycle();
                                                while (xml.next() != 3) {
                                                    kyo.b(xml);
                                                }
                                                arrayList.add(new kym(string8, i4, z4, string7, i6, resourceId2));
                                            } else {
                                                kyo.b(xml);
                                            }
                                        }
                                    }
                                    if (!arrayList.isEmpty()) {
                                        kylVar = new kyl((kym[]) arrayList.toArray(new kym[0]));
                                    }
                                } else {
                                    while (xml.next() != 3) {
                                        kyo.b(xml);
                                    }
                                    List listA = kyo.a(resources, resourceId);
                                    kylVar = new kyn(new lat(string2, string3, string4, listA), string5 != null ? new lat(string2, string3, string5, listA) : null, integer, integer2, string6);
                                }
                                if (kylVar != null) {
                                    Log.e("ResourcesCompat", "Failed to find font-family tag");
                                    if (kywVar != null) {
                                        kywVar.c(-3);
                                    }
                                    return typeface2;
                                }
                                int i8 = typedValue.assetCookie;
                                if (kylVar instanceof kyn) {
                                    kyn kynVar = (kyn) kylVar;
                                    String str2 = kynVar.e;
                                    if (str2 == null || str2.isEmpty()) {
                                        typefaceCreate = typeface2;
                                        if (typefaceCreate == null) {
                                            if (kywVar != null) {
                                                kywVar.d(typefaceCreate);
                                            }
                                            return typefaceCreate;
                                        }
                                        if (z) {
                                            z3 = kynVar.d == 0;
                                        } else if (kywVar == null) {
                                        }
                                        int i9 = z ? kynVar.c : -1;
                                        Handler handlerE = kyw.e();
                                        kzh kzhVar = new kzh(kywVar);
                                        lat latVar = kynVar.b;
                                        typefaceA = lbf.a(context, latVar != null ? kzg.a(new Object[]{kynVar.a, latVar}) : kzg.a(new Object[]{kynVar.a}), i2, z3, i9, handlerE, kzhVar);
                                    } else {
                                        typefaceCreate = Typeface.create(str2, 0);
                                        Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                                        if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                                        }
                                        if (typefaceCreate == null) {
                                        }
                                    }
                                } else {
                                    typefaceA = kzi.a.a(context, (kyl) kylVar, resources, i2);
                                    if (kywVar != null) {
                                        if (typefaceA != null) {
                                            kywVar.d(typefaceA);
                                        } else {
                                            kywVar.c(-3);
                                        }
                                    }
                                }
                                if (typefaceA != null) {
                                    cubVar.d(kzi.b(resources, i, string, i8, i2), typefaceA);
                                }
                                return typefaceA;
                            }
                            typeface2 = null;
                            kyo.b(xml);
                            kylVar = typeface2;
                            if (kylVar != null) {
                            }
                        }
                    } while (next != 1);
                    throw new XmlPullParserException("No start tag found");
                } catch (IOException e3) {
                    e = e3;
                    typeface = null;
                    str = string;
                    Log.e("ResourcesCompat", "Failed to read xml resource ".concat(String.valueOf(str)), e);
                    if (kywVar != null) {
                    }
                    return typeface;
                } catch (XmlPullParserException e4) {
                    e = e4;
                    typeface = null;
                    str = string;
                    Log.e("ResourcesCompat", "Failed to parse xml resource ".concat(String.valueOf(str)), e);
                    if (kywVar != null) {
                    }
                    return typeface;
                }
            } catch (IOException e5) {
                e = e5;
            } catch (XmlPullParserException e6) {
                e = e6;
            }
        } catch (IOException e7) {
            e = e7;
            str = string;
            typeface = null;
        } catch (XmlPullParserException e8) {
            e = e8;
            str = string;
            typeface = null;
        }
    }
}
