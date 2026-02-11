package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.WeakHashMap;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class sb {
    public Typeface b;
    public boolean c;
    private final TextView d;
    private yv e;
    private yv f;
    private yv g;
    private yv h;
    private yv i;
    private yv j;
    private final sj k;
    public int a = 0;
    private int l = -1;
    private String m = null;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public sb(TextView textView) {
        this.d = textView;
        this.k = new sj(textView);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void f(TextView textView, Typeface typeface, int i) {
        cub cubVar = rz.a;
        String fontVariationSettings = textView.getFontVariationSettings();
        if (!TextUtils.isEmpty(fontVariationSettings)) {
            rz.b(textView, null);
        }
        textView.setTypeface(typeface, i);
        if (TextUtils.isEmpty(fontVariationSettings)) {
            return;
        }
        rz.b(textView, fontVariationSettings);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        lhu.a(editorInfo, textView.getText());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static yv s(Context context, qu quVar, int i) {
        ColorStateList colorStateListA = quVar.a(context, i);
        if (colorStateListA == null) {
            return null;
        }
        yv yvVar = new yv();
        yvVar.d = true;
        yvVar.a = colorStateListA;
        return yvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void t(Drawable drawable, yv yvVar) {
        if (drawable == null || yvVar == null) {
            return;
        }
        xa.h(drawable, yvVar, this.d.getDrawableState());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void u(boolean z) {
        Typeface typeface = this.b;
        if (typeface != null) {
            if (this.l == -1) {
                this.d.setTypeface(typeface, this.a);
            } else {
                this.d.setTypeface(typeface);
            }
        } else if (z) {
            this.d.setTypeface(null);
        }
        String str = this.m;
        if (str != null) {
            rz.b(this.d, str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean v(Context context, yx yxVar) {
        String strN;
        int i;
        Typeface typeface;
        Typeface typeface2;
        int[] iArr = kt.a;
        this.a = yxVar.c(2, this.a);
        if (Build.VERSION.SDK_INT >= 28) {
            int iC = yxVar.c(11, -1);
            this.l = iC;
            if (iC != -1) {
                this.a &= 2;
            }
        }
        if (yxVar.q(13)) {
            this.m = yxVar.n(13);
        }
        if (!yxVar.q(10) && !yxVar.q(12)) {
            if (!yxVar.q(1)) {
                if (Build.VERSION.SDK_INT < 28 || (i = this.l) == -1 || (typeface = this.b) == null) {
                    return false;
                }
                this.b = Typeface.create(typeface, i, (2 & this.a) != 0);
                return true;
            }
            this.c = false;
            int iC2 = yxVar.c(1, 1);
            if (iC2 == 1) {
                typeface2 = Typeface.SANS_SERIF;
            } else {
                if (iC2 != 2) {
                    if (iC2 == 3) {
                        typeface2 = Typeface.MONOSPACE;
                    }
                    return true;
                }
                typeface2 = Typeface.SERIF;
            }
            this.b = typeface2;
            return true;
        }
        Typeface typefaceE = null;
        this.b = null;
        int i2 = true == yxVar.q(12) ? 12 : 10;
        int i3 = this.l;
        int i4 = this.a;
        if (!context.isRestricted()) {
            rw rwVar = new rw(this, i3, i4, new WeakReference(this.d));
            try {
                int i5 = this.a;
                int resourceId = yxVar.b.getResourceId(i2, 0);
                if (resourceId != 0) {
                    if (yxVar.c == null) {
                        yxVar.c = new TypedValue();
                    }
                    Context context2 = yxVar.a;
                    TypedValue typedValue = yxVar.c;
                    WeakHashMap weakHashMap = kyy.a;
                    if (!context2.isRestricted()) {
                        typefaceE = kyy.e(context2, resourceId, typedValue, i5, rwVar, true, false);
                    }
                }
                if (typefaceE != null) {
                    if (Build.VERSION.SDK_INT < 28 || this.l == -1) {
                        this.b = typefaceE;
                    } else {
                        this.b = Typeface.create(Typeface.create(typefaceE, 0), this.l, (this.a & 2) != 0);
                    }
                }
                this.c = this.b == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.b == null && (strN = yxVar.n(i2)) != null) {
            if (Build.VERSION.SDK_INT < 28 || this.l == -1) {
                this.b = Typeface.create(strN, this.a);
            } else {
                this.b = Typeface.create(Typeface.create(strN, 0), this.l, (2 & this.a) != 0);
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a() {
        return this.k.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int b() {
        return this.k.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int c() {
        return this.k.c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int d() {
        return this.k.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        if (this.e != null || this.f != null || this.g != null || this.h != null) {
            Drawable[] compoundDrawables = this.d.getCompoundDrawables();
            t(compoundDrawables[0], this.e);
            t(compoundDrawables[1], this.f);
            t(compoundDrawables[2], this.g);
            t(compoundDrawables[3], this.h);
        }
        if (this.i == null && this.j == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.d.getCompoundDrawablesRelative();
        t(compoundDrawablesRelative[0], this.i);
        t(compoundDrawablesRelative[2], this.j);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g() {
        this.k.e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:164:0x02ba  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02f3  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0344  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x034b  */
    /* JADX WARN: Removed duplicated region for block: B:206:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h(AttributeSet attributeSet, int i) {
        boolean zP;
        boolean z;
        String strN;
        int iB;
        int iB2;
        int i2;
        float fB;
        int i3;
        boolean z2;
        int i4;
        int resourceId;
        TextView textView = this.d;
        Context context = textView.getContext();
        qu quVarD = qu.d();
        int[] iArr = kt.i;
        yx yxVarL = yx.l(context, attributeSet, iArr, i, 0);
        ley.o(textView, textView.getContext(), iArr, attributeSet, yxVarL.b, i, 0);
        int iF = yxVarL.f(0, -1);
        if (yxVarL.q(3)) {
            this.e = s(context, quVarD, yxVarL.f(3, 0));
        }
        if (yxVarL.q(1)) {
            this.f = s(context, quVarD, yxVarL.f(1, 0));
        }
        if (yxVarL.q(4)) {
            this.g = s(context, quVarD, yxVarL.f(4, 0));
        }
        if (yxVarL.q(2)) {
            this.h = s(context, quVarD, yxVarL.f(2, 0));
        }
        if (yxVarL.q(5)) {
            this.i = s(context, quVarD, yxVarL.f(5, 0));
        }
        if (yxVarL.q(6)) {
            this.j = s(context, quVarD, yxVarL.f(6, 0));
        }
        yxVarL.o();
        boolean z3 = textView.getTransformationMethod() instanceof PasswordTransformationMethod;
        if (iF != -1) {
            yx yxVarJ = yx.j(context, iF, kt.z);
            if (z3 || !yxVarJ.q(14)) {
                zP = false;
                z = false;
            } else {
                zP = yxVarJ.p(14, false);
                z = true;
            }
            v(context, yxVarJ);
            strN = yxVarJ.q(15) ? yxVarJ.n(15) : null;
            yxVarJ.o();
        } else {
            zP = false;
            z = false;
            strN = null;
        }
        yx yxVarL2 = yx.l(context, attributeSet, kt.z, i, 0);
        if (!z3 && yxVarL2.q(14)) {
            zP = yxVarL2.p(14, false);
            z = true;
        }
        if (yxVarL2.q(15)) {
            strN = yxVarL2.n(15);
        }
        if (Build.VERSION.SDK_INT >= 28 && yxVarL2.q(0) && yxVarL2.b(0, -1) == 0) {
            textView.setTextSize(0, 0.0f);
        }
        v(context, yxVarL2);
        yxVarL2.o();
        if (!z3 && z) {
            j(zP);
        }
        u(false);
        if (strN != null) {
            textView.setTextLocales(LocaleList.forLanguageTags(strN));
        }
        sj sjVar = this.k;
        Context context2 = sjVar.i;
        int[] iArr2 = kt.j;
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr2, i, 0);
        TextView textView2 = sjVar.h;
        ley.o(textView2, textView2.getContext(), iArr2, attributeSet, typedArrayObtainStyledAttributes, i, 0);
        if (typedArrayObtainStyledAttributes.hasValue(5)) {
            sjVar.a = typedArrayObtainStyledAttributes.getInt(5, 0);
        }
        float dimension = typedArrayObtainStyledAttributes.hasValue(4) ? typedArrayObtainStyledAttributes.getDimension(4, -1.0f) : -1.0f;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(2) ? typedArrayObtainStyledAttributes.getDimension(2, -1.0f) : -1.0f;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(1) ? typedArrayObtainStyledAttributes.getDimension(1, -1.0f) : -1.0f;
        if (typedArrayObtainStyledAttributes.hasValue(3) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            int length = typedArrayObtainTypedArray.length();
            int[] iArr3 = new int[length];
            if (length > 0) {
                for (int i5 = 0; i5 < length; i5++) {
                    iArr3[i5] = typedArrayObtainTypedArray.getDimensionPixelSize(i5, -1);
                }
                sjVar.f = sj.l(iArr3);
                sjVar.j();
            }
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!sjVar.k()) {
            sjVar.a = 0;
        } else if (sjVar.a == 1) {
            if (!sjVar.g) {
                DisplayMetrics displayMetrics = context2.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    i4 = 2;
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                } else {
                    i4 = 2;
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(i4, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                sjVar.g(dimension2, dimension3, dimension);
            }
            sjVar.i();
        }
        if (zy.c && sjVar.a != 0) {
            int[] iArr4 = sjVar.f;
            if (iArr4.length > 0) {
                cub cubVar = rz.a;
                if (textView.getAutoSizeStepGranularity() != -1.0f) {
                    textView.setAutoSizeTextTypeUniformWithConfiguration(sjVar.b(), sjVar.a(), sjVar.c(), 0);
                } else {
                    textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr4, 0);
                }
            }
        }
        yx yxVarK = yx.k(context, attributeSet, iArr2);
        int iF2 = yxVarK.f(8, -1);
        Drawable drawableC = iF2 != -1 ? quVarD.c(context, iF2) : null;
        int iF3 = yxVarK.f(13, -1);
        Drawable drawableC2 = iF3 != -1 ? quVarD.c(context, iF3) : null;
        int iF4 = yxVarK.f(9, -1);
        Drawable drawableC3 = iF4 != -1 ? quVarD.c(context, iF4) : null;
        int iF5 = yxVarK.f(6, -1);
        Drawable drawableC4 = iF5 != -1 ? quVarD.c(context, iF5) : null;
        int iF6 = yxVarK.f(10, -1);
        Drawable drawableC5 = iF6 != -1 ? quVarD.c(context, iF6) : null;
        int iF7 = yxVarK.f(7, -1);
        Drawable drawableC6 = iF7 != -1 ? quVarD.c(context, iF7) : null;
        if (drawableC5 == null) {
            if (drawableC6 != null) {
                z2 = drawableC4 == null;
            } else {
                if (drawableC != null || drawableC2 != null || drawableC3 != null || drawableC4 != null) {
                    Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
                    Drawable drawable = compoundDrawablesRelative[0];
                    if (drawable == null && compoundDrawablesRelative[2] == null) {
                        Drawable[] compoundDrawables = textView.getCompoundDrawables();
                        if (drawableC == null) {
                            drawableC = compoundDrawables[0];
                        }
                        if (drawableC2 == null) {
                            drawableC2 = compoundDrawables[1];
                        }
                        if (drawableC3 == null) {
                            drawableC3 = compoundDrawables[2];
                        }
                        if (drawableC4 == null) {
                            drawableC4 = compoundDrawables[3];
                        }
                        textView.setCompoundDrawablesWithIntrinsicBounds(drawableC, drawableC2, drawableC3, drawableC4);
                    } else {
                        if (drawableC2 == null) {
                            drawableC2 = compoundDrawablesRelative[1];
                        }
                        if (drawableC4 == null) {
                            drawableC4 = compoundDrawablesRelative[3];
                        }
                        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawableC2, compoundDrawablesRelative[2], drawableC4);
                    }
                }
                if (yxVarK.q(11)) {
                    textView.setCompoundDrawableTintList(yxVarK.g(11));
                }
                if (yxVarK.q(12)) {
                    textView.setCompoundDrawableTintMode(th.a(yxVarK.c(12, -1), null));
                }
                iB = yxVarK.b(15, -1);
                iB2 = yxVarK.b(18, -1);
                if (yxVarK.q(19)) {
                    i2 = -1;
                    fB = -1.0f;
                } else {
                    TypedValue typedValuePeekValue = yxVarK.b.peekValue(19);
                    if (typedValuePeekValue != null && typedValuePeekValue.type == 5) {
                        int i6 = typedValuePeekValue.data & 15;
                        fB = TypedValue.complexToFloat(typedValuePeekValue.data);
                        i3 = i6;
                        i2 = -1;
                        yxVarK.o();
                        if (iB != i2) {
                            lip.c(textView, iB);
                        }
                        if (iB2 != i2) {
                            lip.d(textView, iB2);
                        }
                        if (fB != -1.0f) {
                            if (i3 == i2) {
                                lip.e(textView, (int) fB);
                                return;
                            } else {
                                lip.f(textView, i3, fB);
                                return;
                            }
                        }
                        return;
                    }
                    i2 = -1;
                    fB = yxVarK.b(19, -1);
                }
                i3 = i2;
                yxVarK.o();
                if (iB != i2) {
                }
                if (iB2 != i2) {
                }
                if (fB != -1.0f) {
                }
            }
        } else if (drawableC4 != null) {
        }
        Drawable[] compoundDrawablesRelative2 = textView.getCompoundDrawablesRelative();
        if (drawableC5 == null) {
            drawableC5 = compoundDrawablesRelative2[0];
        }
        if (drawableC2 == null) {
            drawableC2 = compoundDrawablesRelative2[1];
        }
        if (drawableC6 == null) {
            drawableC6 = compoundDrawablesRelative2[2];
        }
        if (true == z2) {
            drawableC4 = compoundDrawablesRelative2[3];
        }
        textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawableC5, drawableC2, drawableC6, drawableC4);
        if (yxVarK.q(11)) {
        }
        if (yxVarK.q(12)) {
        }
        iB = yxVarK.b(15, -1);
        iB2 = yxVarK.b(18, -1);
        if (yxVarK.q(19)) {
        }
        i3 = i2;
        yxVarK.o();
        if (iB != i2) {
        }
        if (iB2 != i2) {
        }
        if (fB != -1.0f) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(Context context, int i) {
        yx yxVarJ = yx.j(context, i, kt.z);
        if (yxVarJ.q(14)) {
            j(yxVarJ.p(14, false));
        }
        if (yxVarJ.q(0) && yxVarJ.b(0, -1) == 0) {
            this.d.setTextSize(0, 0.0f);
        }
        boolean zV = v(context, yxVarJ);
        yxVarJ.o();
        u(zV);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void j(boolean z) {
        this.d.setAllCaps(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(int i, int i2, int i3, int i4) {
        sj sjVar = this.k;
        if (sjVar.k()) {
            DisplayMetrics displayMetrics = sjVar.i.getResources().getDisplayMetrics();
            sjVar.g(TypedValue.applyDimension(i4, i, displayMetrics), TypedValue.applyDimension(i4, i2, displayMetrics), TypedValue.applyDimension(i4, i3, displayMetrics));
            if (sjVar.i()) {
                sjVar.e();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(int[] iArr, int i) {
        sj sjVar = this.k;
        if (sjVar.k()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = sjVar.i.getResources().getDisplayMetrics();
                    for (int i2 = 0; i2 < length; i2++) {
                        iArrCopyOf[i2] = Math.round(TypedValue.applyDimension(i, iArr[i2], displayMetrics));
                    }
                }
                sjVar.f = sj.l(iArrCopyOf);
                if (!sjVar.j()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: ".concat(String.valueOf(Arrays.toString(iArr))));
                }
            } else {
                sjVar.g = false;
            }
            if (sjVar.i()) {
                sjVar.e();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(int i) {
        sj sjVar = this.k;
        if (sjVar.k()) {
            if (i == 0) {
                sjVar.a = 0;
                sjVar.d = -1.0f;
                sjVar.e = -1.0f;
                sjVar.c = -1.0f;
                sjVar.f = new int[0];
                sjVar.b = false;
                return;
            }
            if (i != 1) {
                throw new IllegalArgumentException(a.g(i, "Unknown auto-size text type: "));
            }
            DisplayMetrics displayMetrics = sjVar.i.getResources().getDisplayMetrics();
            sjVar.g(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (sjVar.i()) {
                sjVar.e();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n(int i, float f) {
        if (zy.c || o()) {
            return;
        }
        this.k.f(i, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean o() {
        return this.k.h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int[] p() {
        return this.k.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void q() {
        if (zy.c) {
            return;
        }
        g();
    }
}
