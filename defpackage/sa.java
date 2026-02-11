package defpackage;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.os.Build;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.widget.TextView;
import j$.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class sa {
    public Typeface a;
    public String b;
    private final TextView c;
    private final lbz d;
    private Typeface e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public sa(TextView textView, lbz lbzVar) {
        this.c = textView;
        this.d = lbzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void c(Typeface typeface) {
        this.e = typeface;
        this.d.accept(typeface);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(Typeface typeface) {
        this.a = typeface;
        c(typeface);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean b(String str) {
        int i;
        String fontVariationSettings;
        FontVariationAxis[] fontVariationAxisArrFromFontVariationSettings;
        int length;
        TextView textView = this.c;
        Typeface typeface = this.a;
        TextPaint paint = textView.getPaint();
        if (this.e != paint.getTypeface()) {
            Log.w("FontVarSettings", "getPaint().getTypeface() changed unexpectedly. App code should not modify the result of getPaint().");
            typeface = paint.getTypeface();
        }
        if (Build.VERSION.SDK_INT < 31 || (i = textView.getContext().getResources().getConfiguration().fontWeightAdjustment) == Integer.MAX_VALUE) {
            i = 0;
        }
        cub cubVar = rz.a;
        ry ryVar = new ry(typeface, str, i);
        cub cubVar2 = rz.a;
        Typeface typeface2 = (Typeface) cubVar2.c(ryVar);
        if (typeface2 == null) {
            Paint paint2 = rz.b;
            if (paint2 == null) {
                paint2 = new Paint();
                rz.b = paint2;
            }
            if (i != 0) {
                if (TextUtils.isEmpty(str)) {
                    fontVariationAxisArrFromFontVariationSettings = new FontVariationAxis[0];
                } else {
                    fontVariationAxisArrFromFontVariationSettings = FontVariationAxis.fromFontVariationSettings(str);
                    if (fontVariationAxisArrFromFontVariationSettings == null) {
                        fontVariationSettings = str;
                    }
                    if (Objects.equals(paint2.getFontVariationSettings(), fontVariationSettings)) {
                        paint2.setFontVariationSettings(null);
                    }
                    paint2.setTypeface(typeface);
                    if (paint2.setFontVariationSettings(fontVariationSettings)) {
                        typeface2 = null;
                    } else {
                        typeface2 = paint2.getTypeface();
                        cubVar2.d(ryVar, typeface2);
                    }
                }
                int i2 = 0;
                boolean z = false;
                while (true) {
                    length = fontVariationAxisArrFromFontVariationSettings.length;
                    if (i2 >= length) {
                        break;
                    }
                    FontVariationAxis fontVariationAxis = fontVariationAxisArrFromFontVariationSettings[i2];
                    if ("wght".equals(fontVariationAxis.getTag())) {
                        fontVariationAxisArrFromFontVariationSettings[i2] = new FontVariationAxis("wght", rz.a(fontVariationAxis.getStyleValue() + i));
                        z = true;
                    }
                    i2++;
                }
                if (!z) {
                    FontVariationAxis[] fontVariationAxisArr = new FontVariationAxis[length + 1];
                    System.arraycopy(fontVariationAxisArrFromFontVariationSettings, 0, fontVariationAxisArr, 0, length);
                    fontVariationAxisArr[length] = new FontVariationAxis("wght", rz.a(i + 400));
                    fontVariationAxisArrFromFontVariationSettings = fontVariationAxisArr;
                }
                fontVariationSettings = FontVariationAxis.toFontVariationSettings(fontVariationAxisArrFromFontVariationSettings);
                if (Objects.equals(paint2.getFontVariationSettings(), fontVariationSettings)) {
                }
                paint2.setTypeface(typeface);
                if (paint2.setFontVariationSettings(fontVariationSettings)) {
                }
            }
        }
        if (typeface2 == null) {
            return false;
        }
        c(typeface2);
        this.b = str;
        return true;
    }
}
