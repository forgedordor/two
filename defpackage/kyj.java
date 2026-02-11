package defpackage;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import com.google.android.apps.messaging.R;
import java.io.IOException;
import java.lang.reflect.Array;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class kyj {
    public static final /* synthetic */ int a = 0;
    private static final ThreadLocal b = new ThreadLocal();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ColorStateList a(Resources resources, XmlPullParser xmlPullParser, Resources.Theme theme) {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                return b(resources, xmlPullParser, attributeSetAsAttributeSet, theme);
            }
        } while (next != 1);
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:156:0x0020 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:157:0x0020 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0138  */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v2, types: [android.content.res.Resources] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v32, types: [java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v25 */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v5, types: [android.content.res.TypedArray] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ColorStateList b(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int depth;
        int color;
        int[] iArr;
        int i;
        int[] iArr2;
        float f;
        float f2;
        float f3;
        int i2;
        int i3;
        TypedValue typedValue;
        ?? r0 = resources;
        AttributeSet attributeSet2 = attributeSet;
        Resources.Theme theme2 = theme;
        String name = xmlPullParser.getName();
        if (!name.equals("selector")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
        }
        boolean z = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr3 = new int[20][];
        int[] iArr4 = new int[20];
        int i4 = 0;
        int i5 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == z || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals("item")) {
                int[] iArr5 = kui.a;
                ?? ObtainAttributes = theme2 == null ? r0.obtainAttributes(attributeSet2, iArr5) : theme2.obtainStyledAttributes(attributeSet2, iArr5, i4, i4);
                int resourceId = ObtainAttributes.getResourceId(i4, -1);
                if (resourceId != -1) {
                    ThreadLocal threadLocal = b;
                    TypedValue typedValue2 = (TypedValue) threadLocal.get();
                    if (typedValue2 == null) {
                        typedValue = new TypedValue();
                        threadLocal.set(typedValue);
                    } else {
                        typedValue = typedValue2;
                    }
                    r0.getValue(resourceId, typedValue, z);
                    if (typedValue.type < 28 || typedValue.type > 31) {
                        try {
                            color = a(r0, r0.getXml(resourceId), theme2).getDefaultColor();
                        } catch (Exception unused) {
                            color = ObtainAttributes.getColor(i4, -65281);
                        }
                    } else {
                        color = ObtainAttributes.getColor(i4, -65281);
                    }
                    float f4 = 1.0f;
                    float f5 = ObtainAttributes.hasValue(z) ? ObtainAttributes.getFloat(z, 1.0f) : ObtainAttributes.hasValue(3) ? ObtainAttributes.getFloat(3, 1.0f) : 1.0f;
                    float f6 = (Build.VERSION.SDK_INT < 31 || !ObtainAttributes.hasValue(2)) ? ObtainAttributes.getFloat(4, -1.0f) : ObtainAttributes.getFloat(2, -1.0f);
                    ObtainAttributes.recycle();
                    int attributeCount = attributeSet2.getAttributeCount();
                    int[] iArr6 = new int[attributeCount];
                    char c = z;
                    int i6 = i4;
                    int i7 = i6;
                    while (i7 < attributeCount) {
                        float f7 = f4;
                        int attributeNameResource = attributeSet2.getAttributeNameResource(i7);
                        if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != R.attr.alpha && attributeNameResource != R.attr.lStar) {
                            int i8 = i6 + 1;
                            if (!attributeSet2.getAttributeBooleanValue(i7, false)) {
                                attributeNameResource = -attributeNameResource;
                            }
                            iArr6[i6] = attributeNameResource;
                            i6 = i8;
                        }
                        i7++;
                        f4 = f7;
                    }
                    float f8 = f4;
                    int[] iArrTrimStateSet = StateSet.trimStateSet(iArr6, i6);
                    float f9 = 100.0f;
                    char c2 = (f6 < 0.0f || f6 > 100.0f) ? (char) 0 : c;
                    if (f5 != f8) {
                        int iB = kzz.b((int) ((Color.alpha(color) * f5) + 0.5f), 0, 255);
                        if (c2 == 0) {
                            kyh kyhVarB = kyh.b(color);
                            float f10 = kyhVarB.a;
                            float f11 = kyhVarB.b;
                            double d = f11;
                            kza kzaVar = kza.a;
                            if (d >= 1.0d) {
                                iArr2 = iArr4;
                                if (Math.round(f6) <= 0.0d || Math.round(f6) >= 100.0d) {
                                    iArr = iArrTrimStateSet;
                                    i = depth2;
                                } else {
                                    float fMin = f10 < 0.0f ? 0.0f : Math.min(360.0f, f10);
                                    float f12 = f11;
                                    char c3 = c;
                                    float f13 = 0.0f;
                                    kyh kyhVar = null;
                                    while (true) {
                                        if (Math.abs(f13 - f11) >= 0.4f) {
                                            float f14 = 1000.0f;
                                            float f15 = f9;
                                            float f16 = 0.0f;
                                            float f17 = 1000.0f;
                                            kyh kyhVar2 = null;
                                            while (true) {
                                                if (Math.abs(f16 - f15) <= 0.01f) {
                                                    iArr = iArrTrimStateSet;
                                                    i = depth2;
                                                    f = fMin;
                                                    f2 = f9;
                                                    break;
                                                }
                                                f2 = f9;
                                                float f18 = f16 + ((f15 - f16) / 2.0f);
                                                iArr = iArrTrimStateSet;
                                                int iA = kyh.c(f18, f12, fMin).a(kzaVar);
                                                int i9 = kyi.e;
                                                float fA = kyi.a(Color.red(iA));
                                                float fA2 = kyi.a(Color.green(iA));
                                                float fA3 = kyi.a(Color.blue(iA));
                                                float[] fArr = kyi.d[c];
                                                float f19 = (((fA * fArr[0]) + (fA2 * fArr[c])) + (fA3 * fArr[2])) / f2;
                                                float fCbrt = f19 <= 0.008856452f ? f19 * 903.2963f : (((float) Math.cbrt(f19)) * 116.0f) - 16.0f;
                                                float fAbs = Math.abs(f6 - fCbrt);
                                                if (fAbs < 0.2f) {
                                                    f3 = fCbrt;
                                                    kyh kyhVarB2 = kyh.b(iA);
                                                    kyh kyhVarC = kyh.c(kyhVarB2.c, kyhVarB2.b, fMin);
                                                    float f20 = kyhVarB2.d;
                                                    float f21 = kyhVarC.d;
                                                    float f22 = kyhVarB2.e;
                                                    float f23 = kyhVarC.e;
                                                    float f24 = kyhVarB2.f - kyhVarC.f;
                                                    float f25 = f22 - f23;
                                                    float f26 = f20 - f21;
                                                    double dSqrt = Math.sqrt((f26 * f26) + (f25 * f25) + (f24 * f24));
                                                    i = depth2;
                                                    f = fMin;
                                                    float fPow = (float) (Math.pow(dSqrt, 0.63d) * 1.41d);
                                                    if (fPow <= f8) {
                                                        kyhVar2 = kyhVarB2;
                                                        f17 = fPow;
                                                        f14 = fAbs;
                                                    }
                                                } else {
                                                    f3 = fCbrt;
                                                    i = depth2;
                                                    f = fMin;
                                                }
                                                if (f14 == 0.0f && f17 == 0.0f) {
                                                    break;
                                                }
                                                if (f3 >= f6) {
                                                    f15 = f18;
                                                }
                                                if (f3 < f6) {
                                                    f16 = f18;
                                                }
                                                iArrTrimStateSet = iArr;
                                                f9 = f2;
                                                depth2 = i;
                                                fMin = f;
                                            }
                                            kyh kyhVar3 = kyhVar2;
                                            if (c3 == 0) {
                                                if (kyhVar3 != null) {
                                                    kyhVar = kyhVar3;
                                                }
                                                if (kyhVar3 != null) {
                                                    f13 = f12;
                                                }
                                                if (kyhVar3 == null) {
                                                    f11 = f12;
                                                }
                                                f12 = f13 + ((f11 - f13) / 2.0f);
                                                iArrTrimStateSet = iArr;
                                                f9 = f2;
                                                depth2 = i;
                                                fMin = f;
                                            } else {
                                                if (kyhVar3 != null) {
                                                    color = kyhVar3.a(kzaVar);
                                                    break;
                                                }
                                                f12 = f13 + ((f11 - f13) / 2.0f);
                                                iArrTrimStateSet = iArr;
                                                f9 = f2;
                                                depth2 = i;
                                                fMin = f;
                                                c3 = 0;
                                            }
                                        } else {
                                            iArr = iArrTrimStateSet;
                                            i = depth2;
                                            color = kyhVar == null ? kyi.b(f6) : kyhVar.a(kzaVar);
                                        }
                                    }
                                }
                            } else {
                                iArr = iArrTrimStateSet;
                                i = depth2;
                                iArr2 = iArr4;
                            }
                            color = kyi.b(f6);
                        } else {
                            iArr = iArrTrimStateSet;
                            i = depth2;
                            iArr2 = iArr4;
                        }
                        color = (16777215 & color) | (iB << 24);
                        i2 = i5 + 1;
                        if (i2 > iArr2.length) {
                            int[] iArr7 = new int[kyr.a(i5)];
                            i3 = 0;
                            System.arraycopy(iArr2, 0, iArr7, 0, i5);
                            iArr4 = iArr7;
                        } else {
                            i3 = 0;
                            iArr4 = iArr2;
                        }
                        iArr4[i5] = color;
                        if (i2 > iArr3.length) {
                            ?? r1 = (Object[]) Array.newInstance(iArr3.getClass().getComponentType(), kyr.a(i5));
                            System.arraycopy(iArr3, i3, r1, i3, i5);
                            iArr3 = r1;
                        }
                        iArr3[i5] = iArr;
                        iArr3 = iArr3;
                        attributeSet2 = attributeSet;
                        theme2 = theme;
                        i5 = i2;
                        z = c;
                        depth2 = i;
                        i4 = 0;
                        r0 = resources;
                    } else if (c2 == 0) {
                        iArr = iArrTrimStateSet;
                        i = depth2;
                        iArr2 = iArr4;
                        i2 = i5 + 1;
                        if (i2 > iArr2.length) {
                        }
                        iArr4[i5] = color;
                        if (i2 > iArr3.length) {
                        }
                        iArr3[i5] = iArr;
                        iArr3 = iArr3;
                        attributeSet2 = attributeSet;
                        theme2 = theme;
                        i5 = i2;
                        z = c;
                        depth2 = i;
                        i4 = 0;
                        r0 = resources;
                    } else {
                        c2 = c;
                        int iB2 = kzz.b((int) ((Color.alpha(color) * f5) + 0.5f), 0, 255);
                        if (c2 == 0) {
                        }
                        color = (16777215 & color) | (iB2 << 24);
                        i2 = i5 + 1;
                        if (i2 > iArr2.length) {
                        }
                        iArr4[i5] = color;
                        if (i2 > iArr3.length) {
                        }
                        iArr3[i5] = iArr;
                        iArr3 = iArr3;
                        attributeSet2 = attributeSet;
                        theme2 = theme;
                        i5 = i2;
                        z = c;
                        depth2 = i;
                        i4 = 0;
                        r0 = resources;
                    }
                }
            } else {
                r0 = resources;
                attributeSet2 = attributeSet;
                theme2 = theme;
                iArr4 = iArr4;
                z = z;
                depth2 = depth2;
                i4 = 0;
            }
        }
        int[] iArr8 = new int[i5];
        int[][] iArr9 = new int[i5][];
        System.arraycopy(iArr4, 0, iArr8, 0, i5);
        System.arraycopy(iArr3, 0, iArr9, 0, i5);
        return new ColorStateList(iArr9, iArr8);
    }
}
