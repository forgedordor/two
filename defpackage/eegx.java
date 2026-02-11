package defpackage;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.car.app.model.Alert;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eegx extends eesc implements Drawable.Callback, eemc {
    private ColorStateList D;
    private ColorStateList E;
    private float F;
    private ColorStateList G;
    private float H;
    private boolean I;
    private Drawable J;
    private ColorStateList K;
    private boolean L;
    private Drawable M;
    private ColorStateList N;
    private float O;
    private boolean P;
    private Drawable Q;
    private ColorStateList R;
    private float S;
    private float T;
    private float U;
    private float V;
    private final Context W;
    private final Paint X;
    private final Paint.FontMetrics Y;
    private final RectF Z;
    private final PointF aa;
    private final Path ab;
    private int ac;
    private int ad;
    private int ae;
    private int af;
    private int ag;
    private boolean ah;
    private int ai;
    private int aj;
    private ColorFilter ak;
    private PorterDuffColorFilter al;
    private ColorStateList am;
    private PorterDuff.Mode an;
    private int[] ao;
    private WeakReference ap;
    private boolean aq;
    public float b;
    public ColorStateList c;
    public CharSequence d;
    public float e;
    public boolean f;
    public Drawable g;
    public boolean h;
    public float i;
    public float j;
    public float k;
    public float l;
    public final eemd m;
    public TextUtils.TruncateAt n;
    public boolean o;
    public int p;
    public static final int[] a = {R.attr.state_enabled};
    private static final ShapeDrawable C = new ShapeDrawable(new OvalShape());

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private eegx(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.F = -1.0f;
        this.X = new Paint(1);
        this.Y = new Paint.FontMetrics();
        this.Z = new RectF();
        this.aa = new PointF();
        this.ab = new Path();
        this.aj = 255;
        this.an = PorterDuff.Mode.SRC_IN;
        this.ap = new WeakReference(null);
        L(context);
        this.W = context;
        eemd eemdVar = new eemd(this);
        this.m = eemdVar;
        this.d = "";
        eemdVar.a.density = context.getResources().getDisplayMetrics().density;
        int[] iArr = a;
        setState(iArr);
        t(iArr);
        this.o = true;
        C.setTint(-1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final float ab() {
        Drawable drawable = this.ah ? this.Q : this.J;
        float f = this.e;
        return (f > 0.0f || drawable == null) ? f : drawable.getIntrinsicWidth();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final ColorFilter ac() {
        ColorFilter colorFilter = this.ak;
        return colorFilter != null ? colorFilter : this.al;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void ad(Drawable drawable) {
        if (drawable == null) {
            return;
        }
        drawable.setCallback(this);
        drawable.setLayoutDirection(getLayoutDirection());
        drawable.setLevel(getLevel());
        drawable.setVisible(isVisible(), false);
        if (drawable == this.g) {
            if (drawable.isStateful()) {
                drawable.setState(this.ao);
            }
            drawable.setTintList(this.N);
            return;
        }
        Drawable drawable2 = this.J;
        if (drawable == drawable2 && this.L) {
            drawable2.setTintList(this.K);
        }
        if (drawable.isStateful()) {
            drawable.setState(getState());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void ae(Rect rect, RectF rectF) {
        rectF.setEmpty();
        if (aj() || ai()) {
            float f = this.i + this.S;
            float fAb = ab();
            if (getLayoutDirection() == 0) {
                rectF.left = rect.left + f;
                rectF.right = rectF.left + fAb;
            } else {
                rectF.right = rect.right - f;
                rectF.left = rectF.right - fAb;
            }
            Drawable drawable = this.ah ? this.Q : this.J;
            float fCeil = this.e;
            if (fCeil <= 0.0f && drawable != null) {
                fCeil = (float) Math.ceil(eemo.a(this.W, 24));
                if (drawable.getIntrinsicHeight() <= fCeil) {
                    fCeil = drawable.getIntrinsicHeight();
                }
            }
            rectF.top = rect.exactCenterY() - (fCeil / 2.0f);
            rectF.bottom = rectF.top + fCeil;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean af() {
        return this.P && this.Q != null && this.h;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean ag(ColorStateList colorStateList) {
        return colorStateList != null && colorStateList.isStateful();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean ah(int[] iArr, int[] iArr2) {
        boolean z;
        boolean z2;
        ColorStateList colorStateList;
        boolean zOnStateChange = super.onStateChange(iArr);
        ColorStateList colorStateList2 = this.D;
        int iA = A(colorStateList2 != null ? colorStateList2.getColorForState(iArr, this.ac) : 0);
        boolean state = true;
        if (this.ac != iA) {
            this.ac = iA;
            zOnStateChange = true;
        }
        ColorStateList colorStateList3 = this.E;
        int iA2 = A(colorStateList3 != null ? colorStateList3.getColorForState(iArr, this.ad) : 0);
        if (this.ad != iA2) {
            this.ad = iA2;
            zOnStateChange = true;
        }
        int iG = kzb.g(iA2, iA);
        if ((this.ae != iG) | (D() == null)) {
            this.ae = iG;
            P(ColorStateList.valueOf(iG));
            zOnStateChange = true;
        }
        ColorStateList colorStateList4 = this.G;
        int colorForState = colorStateList4 != null ? colorStateList4.getColorForState(iArr, this.af) : 0;
        if (this.af != colorForState) {
            this.af = colorForState;
            zOnStateChange = true;
        }
        eeqc eeqcVar = this.m.f;
        int colorForState2 = (eeqcVar == null || (colorStateList = eeqcVar.k) == null) ? 0 : colorStateList.getColorForState(iArr, this.ag);
        if (this.ag != colorForState2) {
            this.ag = colorForState2;
            zOnStateChange = true;
        }
        int[] state2 = getState();
        if (state2 == null) {
            z = false;
        } else {
            int i = 0;
            while (true) {
                if (i >= state2.length) {
                    break;
                }
                if (state2[i] != 16842912) {
                    i++;
                } else if (this.h) {
                    z = true;
                }
            }
        }
        if (this.ah == z || this.Q == null) {
            z2 = false;
        } else {
            float fA = a();
            this.ah = z;
            if (fA != a()) {
                zOnStateChange = true;
                z2 = true;
            } else {
                z2 = false;
                zOnStateChange = true;
            }
        }
        ColorStateList colorStateList5 = this.am;
        int colorForState3 = colorStateList5 != null ? colorStateList5.getColorForState(iArr, this.ai) : 0;
        if (this.ai != colorForState3) {
            this.ai = colorForState3;
            this.al = eejo.b(this, this.am, this.an);
        } else {
            state = zOnStateChange;
        }
        if (s(this.J)) {
            state |= this.J.setState(iArr);
        }
        if (s(this.Q)) {
            state |= this.Q.setState(iArr);
        }
        if (s(this.g)) {
            int length = iArr.length;
            int length2 = iArr2.length;
            int[] iArr3 = new int[length + length2];
            System.arraycopy(iArr, 0, iArr3, 0, length);
            System.arraycopy(iArr2, 0, iArr3, length, length2);
            state |= this.g.setState(iArr3);
        }
        if (s(this.M)) {
            state |= this.M.setState(iArr2);
        }
        if (state) {
            invalidateSelf();
        }
        if (z2) {
            j();
        }
        return state;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean ai() {
        return this.P && this.Q != null && this.ah;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean aj() {
        return this.I && this.J != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean ak() {
        return this.f && this.g != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void al(Drawable drawable) {
        if (drawable != null) {
            drawable.setCallback(null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x021f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static eegx f(Context context, AttributeSet attributeSet, int i, int i2) {
        TextUtils.TruncateAt truncateAt;
        float dimension;
        Drawable drawableE;
        Drawable drawableD;
        ColorStateList colorStateListC;
        float dimension2;
        boolean z;
        Drawable drawableE2;
        float dimension3;
        float dimension4;
        float dimension5;
        float dimension6;
        float dimension7;
        float dimension8;
        float dimension9;
        float dimension10;
        ColorStateList colorStateListC2;
        int resourceId;
        eegx eegxVar = new eegx(context, attributeSet, i, i2);
        Context context2 = eegxVar.W;
        TypedArray typedArrayA = eemh.a(context2, attributeSet, eehb.a, i, i2, new int[0]);
        eegxVar.aq = typedArrayA.hasValue(37);
        ColorStateList colorStateListC3 = eepy.c(context2, typedArrayA, 24);
        if (eegxVar.D != colorStateListC3) {
            eegxVar.D = colorStateListC3;
            eegxVar.onStateChange(eegxVar.getState());
        }
        ColorStateList colorStateListC4 = eepy.c(context2, typedArrayA, 11);
        if (eegxVar.E != colorStateListC4) {
            eegxVar.E = colorStateListC4;
            eegxVar.onStateChange(eegxVar.getState());
        }
        float dimension11 = typedArrayA.getDimension(19, 0.0f);
        if (eegxVar.b != dimension11) {
            eegxVar.b = dimension11;
            eegxVar.invalidateSelf();
            eegxVar.j();
        }
        if (typedArrayA.hasValue(12)) {
            float dimension12 = typedArrayA.getDimension(12, 0.0f);
            if (eegxVar.F != dimension12) {
                eegxVar.F = dimension12;
                eegxVar.fx(eegxVar.H().d(dimension12));
            }
        }
        ColorStateList colorStateListC5 = eepy.c(context2, typedArrayA, 22);
        if (eegxVar.G != colorStateListC5) {
            eegxVar.G = colorStateListC5;
            if (eegxVar.aq) {
                eegxVar.W(colorStateListC5);
            }
            eegxVar.onStateChange(eegxVar.getState());
        }
        float dimension13 = typedArrayA.getDimension(23, 0.0f);
        if (eegxVar.H != dimension13) {
            eegxVar.H = dimension13;
            eegxVar.X.setStrokeWidth(dimension13);
            if (eegxVar.aq) {
                super.X(dimension13);
            }
            eegxVar.invalidateSelf();
        }
        ColorStateList colorStateListC6 = eepy.c(context2, typedArrayA, 36);
        if (eegxVar.c != colorStateListC6) {
            eegxVar.c = colorStateListC6;
            eegxVar.onStateChange(eegxVar.getState());
        }
        eegxVar.p(typedArrayA.getText(5));
        eeqc eeqcVar = (!typedArrayA.hasValue(0) || (resourceId = typedArrayA.getResourceId(0, 0)) == 0) ? null : new eeqc(context2, resourceId);
        eeqcVar.l = typedArrayA.getDimension(1, eeqcVar.l);
        eegxVar.q(eeqcVar);
        int i3 = typedArrayA.getInt(3, 0);
        if (i3 == 1) {
            truncateAt = TextUtils.TruncateAt.START;
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    truncateAt = TextUtils.TruncateAt.END;
                }
                eegxVar.m(typedArrayA.getBoolean(18, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
                    eegxVar.m(typedArrayA.getBoolean(15, false));
                }
                eegxVar.l(eepy.e(context2, typedArrayA, 14));
                if (typedArrayA.hasValue(17)) {
                    ColorStateList colorStateListC7 = eepy.c(context2, typedArrayA, 17);
                    eegxVar.L = true;
                    if (eegxVar.K != colorStateListC7) {
                        eegxVar.K = colorStateListC7;
                        if (eegxVar.aj()) {
                            eegxVar.J.setTintList(colorStateListC7);
                        }
                        eegxVar.onStateChange(eegxVar.getState());
                    }
                }
                dimension = typedArrayA.getDimension(16, -1.0f);
                if (eegxVar.e != dimension) {
                    float fA = eegxVar.a();
                    eegxVar.e = dimension;
                    float fA2 = eegxVar.a();
                    eegxVar.invalidateSelf();
                    if (fA != fA2) {
                        eegxVar.j();
                    }
                }
                eegxVar.n(typedArrayA.getBoolean(31, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
                    eegxVar.n(typedArrayA.getBoolean(26, false));
                }
                drawableE = eepy.e(context2, typedArrayA, 25);
                drawableD = eegxVar.d();
                if (drawableD != drawableE) {
                    float fB = eegxVar.b();
                    eegxVar.g = drawableE != null ? drawableE.mutate() : null;
                    eegxVar.M = new RippleDrawable(eeqf.b(eegxVar.c), eegxVar.g, C);
                    float fB2 = eegxVar.b();
                    al(drawableD);
                    if (eegxVar.ak()) {
                        eegxVar.ad(eegxVar.g);
                    }
                    eegxVar.invalidateSelf();
                    if (fB != fB2) {
                        eegxVar.j();
                    }
                }
                colorStateListC = eepy.c(context2, typedArrayA, 30);
                if (eegxVar.N != colorStateListC) {
                    eegxVar.N = colorStateListC;
                    if (eegxVar.ak()) {
                        eegxVar.g.setTintList(colorStateListC);
                    }
                    eegxVar.onStateChange(eegxVar.getState());
                }
                dimension2 = typedArrayA.getDimension(28, 0.0f);
                if (eegxVar.O != dimension2) {
                    eegxVar.O = dimension2;
                    eegxVar.invalidateSelf();
                    if (eegxVar.ak()) {
                        eegxVar.j();
                    }
                }
                z = typedArrayA.getBoolean(6, false);
                if (eegxVar.h != z) {
                    eegxVar.h = z;
                    float fA3 = eegxVar.a();
                    if (!z && eegxVar.ah) {
                        eegxVar.ah = false;
                    }
                    float fA4 = eegxVar.a();
                    eegxVar.invalidateSelf();
                    if (fA3 != fA4) {
                        eegxVar.j();
                    }
                }
                eegxVar.k(typedArrayA.getBoolean(10, false));
                if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
                    eegxVar.k(typedArrayA.getBoolean(8, false));
                }
                drawableE2 = eepy.e(context2, typedArrayA, 7);
                if (eegxVar.Q != drawableE2) {
                    float fA5 = eegxVar.a();
                    eegxVar.Q = drawableE2;
                    float fA6 = eegxVar.a();
                    al(eegxVar.Q);
                    eegxVar.ad(eegxVar.Q);
                    eegxVar.invalidateSelf();
                    if (fA5 != fA6) {
                        eegxVar.j();
                    }
                }
                if (typedArrayA.hasValue(9) && eegxVar.R != (colorStateListC2 = eepy.c(context2, typedArrayA, 9))) {
                    eegxVar.R = colorStateListC2;
                    if (eegxVar.af()) {
                        eegxVar.Q.setTintList(colorStateListC2);
                    }
                    eegxVar.onStateChange(eegxVar.getState());
                }
                eeci.b(context2, typedArrayA, 39);
                eeci.b(context2, typedArrayA, 33);
                dimension3 = typedArrayA.getDimension(21, 0.0f);
                if (eegxVar.i != dimension3) {
                    eegxVar.i = dimension3;
                    eegxVar.invalidateSelf();
                    eegxVar.j();
                }
                dimension4 = typedArrayA.getDimension(35, 0.0f);
                if (eegxVar.S != dimension4) {
                    float fA7 = eegxVar.a();
                    eegxVar.S = dimension4;
                    float fA8 = eegxVar.a();
                    eegxVar.invalidateSelf();
                    if (fA7 != fA8) {
                        eegxVar.j();
                    }
                }
                dimension5 = typedArrayA.getDimension(34, 0.0f);
                if (eegxVar.T != dimension5) {
                    float fA9 = eegxVar.a();
                    eegxVar.T = dimension5;
                    float fA10 = eegxVar.a();
                    eegxVar.invalidateSelf();
                    if (fA9 != fA10) {
                        eegxVar.j();
                    }
                }
                dimension6 = typedArrayA.getDimension(41, 0.0f);
                if (eegxVar.j != dimension6) {
                    eegxVar.j = dimension6;
                    eegxVar.invalidateSelf();
                    eegxVar.j();
                }
                dimension7 = typedArrayA.getDimension(40, 0.0f);
                if (eegxVar.k != dimension7) {
                    eegxVar.k = dimension7;
                    eegxVar.invalidateSelf();
                    eegxVar.j();
                }
                dimension8 = typedArrayA.getDimension(29, 0.0f);
                if (eegxVar.U != dimension8) {
                    eegxVar.U = dimension8;
                    eegxVar.invalidateSelf();
                    if (eegxVar.ak()) {
                        eegxVar.j();
                    }
                }
                dimension9 = typedArrayA.getDimension(27, 0.0f);
                if (eegxVar.V != dimension9) {
                    eegxVar.V = dimension9;
                    eegxVar.invalidateSelf();
                    if (eegxVar.ak()) {
                        eegxVar.j();
                    }
                }
                dimension10 = typedArrayA.getDimension(13, 0.0f);
                if (eegxVar.l != dimension10) {
                    eegxVar.l = dimension10;
                    eegxVar.invalidateSelf();
                    eegxVar.j();
                }
                eegxVar.p = typedArrayA.getDimensionPixelSize(4, Alert.DURATION_SHOW_INDEFINITELY);
                typedArrayA.recycle();
                return eegxVar;
            }
            truncateAt = TextUtils.TruncateAt.MIDDLE;
        }
        eegxVar.n = truncateAt;
        eegxVar.m(typedArrayA.getBoolean(18, false));
        if (attributeSet != null) {
            eegxVar.m(typedArrayA.getBoolean(15, false));
        }
        eegxVar.l(eepy.e(context2, typedArrayA, 14));
        if (typedArrayA.hasValue(17)) {
        }
        dimension = typedArrayA.getDimension(16, -1.0f);
        if (eegxVar.e != dimension) {
        }
        eegxVar.n(typedArrayA.getBoolean(31, false));
        if (attributeSet != null) {
            eegxVar.n(typedArrayA.getBoolean(26, false));
        }
        drawableE = eepy.e(context2, typedArrayA, 25);
        drawableD = eegxVar.d();
        if (drawableD != drawableE) {
        }
        colorStateListC = eepy.c(context2, typedArrayA, 30);
        if (eegxVar.N != colorStateListC) {
        }
        dimension2 = typedArrayA.getDimension(28, 0.0f);
        if (eegxVar.O != dimension2) {
        }
        z = typedArrayA.getBoolean(6, false);
        if (eegxVar.h != z) {
        }
        eegxVar.k(typedArrayA.getBoolean(10, false));
        if (attributeSet != null) {
            eegxVar.k(typedArrayA.getBoolean(8, false));
        }
        drawableE2 = eepy.e(context2, typedArrayA, 7);
        if (eegxVar.Q != drawableE2) {
        }
        if (typedArrayA.hasValue(9)) {
            eegxVar.R = colorStateListC2;
            if (eegxVar.af()) {
            }
            eegxVar.onStateChange(eegxVar.getState());
        }
        eeci.b(context2, typedArrayA, 39);
        eeci.b(context2, typedArrayA, 33);
        dimension3 = typedArrayA.getDimension(21, 0.0f);
        if (eegxVar.i != dimension3) {
        }
        dimension4 = typedArrayA.getDimension(35, 0.0f);
        if (eegxVar.S != dimension4) {
        }
        dimension5 = typedArrayA.getDimension(34, 0.0f);
        if (eegxVar.T != dimension5) {
        }
        dimension6 = typedArrayA.getDimension(41, 0.0f);
        if (eegxVar.j != dimension6) {
        }
        dimension7 = typedArrayA.getDimension(40, 0.0f);
        if (eegxVar.k != dimension7) {
        }
        dimension8 = typedArrayA.getDimension(29, 0.0f);
        if (eegxVar.U != dimension8) {
        }
        dimension9 = typedArrayA.getDimension(27, 0.0f);
        if (eegxVar.V != dimension9) {
        }
        dimension10 = typedArrayA.getDimension(13, 0.0f);
        if (eegxVar.l != dimension10) {
        }
        eegxVar.p = typedArrayA.getDimensionPixelSize(4, Alert.DURATION_SHOW_INDEFINITELY);
        typedArrayA.recycle();
        return eegxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static eegx h(Context context, int i) throws XmlPullParserException, Resources.NotFoundException, IOException {
        AttributeSet attributeSetD = eejo.d(context, i, "chip");
        int styleAttribute = attributeSetD.getStyleAttribute();
        if (styleAttribute == 0) {
            styleAttribute = com.google.android.apps.messaging.R.style.Widget_MaterialComponents_Chip_Entry;
        }
        return f(context, attributeSetD, com.google.android.apps.messaging.R.attr.chipStandaloneStyle, styleAttribute);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean s(Drawable drawable) {
        return drawable != null && drawable.isStateful();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float a() {
        if (aj() || ai()) {
            return this.S + ab() + this.T;
        }
        return 0.0f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float b() {
        if (ak()) {
            return this.U + this.O + this.V;
        }
        return 0.0f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method eesc.c()Landroid/graphics/RectF; */
    public final float c() {
        return this.aq ? x() : this.F;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Drawable d() {
        Drawable drawable = this.g;
        if (drawable != null) {
            return kzs.a(drawable);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eesc, android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        int i;
        Canvas canvas2;
        int iSaveLayerAlpha;
        float f;
        int i2;
        Rect bounds = getBounds();
        if (bounds.isEmpty() || (i = this.aj) == 0) {
            return;
        }
        if (i < 255) {
            canvas2 = canvas;
            iSaveLayerAlpha = canvas2.saveLayerAlpha(bounds.left, bounds.top, bounds.right, bounds.bottom, this.aj);
        } else {
            canvas2 = canvas;
            iSaveLayerAlpha = 0;
        }
        if (!this.aq) {
            Paint paint = this.X;
            paint.setColor(this.ac);
            paint.setStyle(Paint.Style.FILL);
            RectF rectF = this.Z;
            rectF.set(bounds);
            canvas2.drawRoundRect(rectF, c(), c(), paint);
        }
        if (!this.aq) {
            Paint paint2 = this.X;
            paint2.setColor(this.ad);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setColorFilter(ac());
            RectF rectF2 = this.Z;
            rectF2.set(bounds);
            canvas2.drawRoundRect(rectF2, c(), c(), paint2);
        }
        if (this.aq) {
            super.draw(canvas);
        }
        if (this.H <= 0.0f || this.aq) {
            f = 2.0f;
        } else {
            Paint paint3 = this.X;
            paint3.setColor(this.af);
            paint3.setStyle(Paint.Style.STROKE);
            if (!this.aq) {
                paint3.setColorFilter(ac());
            }
            RectF rectF3 = this.Z;
            f = 2.0f;
            rectF3.set(bounds.left + (this.H / 2.0f), bounds.top + (this.H / 2.0f), bounds.right - (this.H / 2.0f), bounds.bottom - (this.H / 2.0f));
            float f2 = this.F - (this.H / 2.0f);
            canvas2.drawRoundRect(rectF3, f2, f2, paint3);
        }
        Paint paint4 = this.X;
        paint4.setColor(0);
        paint4.setStyle(Paint.Style.FILL);
        RectF rectF4 = this.Z;
        rectF4.set(bounds);
        if (this.aq) {
            RectF rectF5 = new RectF(bounds);
            Path path = this.ab;
            I(rectF5, path);
            super.J(canvas2, paint4, path, this.q.a, this.z, E());
        } else {
            canvas2.drawRoundRect(rectF4, c(), c(), paint4);
        }
        if (aj()) {
            ae(bounds, rectF4);
            float f3 = rectF4.left;
            float f4 = rectF4.top;
            canvas2.translate(f3, f4);
            this.J.setBounds(0, 0, (int) rectF4.width(), (int) rectF4.height());
            this.J.draw(canvas2);
            canvas2.translate(-f3, -f4);
        }
        if (ai()) {
            ae(bounds, rectF4);
            float f5 = rectF4.left;
            float f6 = rectF4.top;
            canvas2.translate(f5, f6);
            this.Q.setBounds(0, 0, (int) rectF4.width(), (int) rectF4.height());
            this.Q.draw(canvas2);
            canvas2.translate(-f5, -f6);
        }
        if (this.o && this.d != null) {
            PointF pointF = this.aa;
            pointF.set(0.0f, 0.0f);
            Paint.Align align = Paint.Align.LEFT;
            if (this.d != null) {
                float fA = this.i + a() + this.j;
                if (getLayoutDirection() == 0) {
                    pointF.x = bounds.left + fA;
                    align = Paint.Align.LEFT;
                } else {
                    pointF.x = bounds.right - fA;
                    align = Paint.Align.RIGHT;
                }
                float fCenterY = bounds.centerY();
                eemd eemdVar = this.m;
                Paint.FontMetrics fontMetrics = this.Y;
                eemdVar.a.getFontMetrics(fontMetrics);
                pointF.y = fCenterY - ((fontMetrics.descent + fontMetrics.ascent) / f);
            }
            rectF4.setEmpty();
            if (this.d != null) {
                float fA2 = this.i + a() + this.j;
                float fB = this.l + b() + this.k;
                if (getLayoutDirection() == 0) {
                    rectF4.left = bounds.left + fA2;
                    rectF4.right = bounds.right - fB;
                } else {
                    rectF4.left = bounds.left + fB;
                    rectF4.right = bounds.right - fA2;
                }
                rectF4.top = bounds.top;
                rectF4.bottom = bounds.bottom;
            }
            eemd eemdVar2 = this.m;
            if (eemdVar2.f != null) {
                TextPaint textPaint = eemdVar2.a;
                textPaint.drawableState = getState();
                eemdVar2.f.c(this.W, textPaint, eemdVar2.b);
            }
            TextPaint textPaint2 = eemdVar2.a;
            textPaint2.setTextAlign(align);
            boolean z = Math.round(eemdVar2.a(this.d.toString())) > Math.round(rectF4.width());
            if (z) {
                int iSave = canvas2.save();
                canvas2.clipRect(rectF4);
                i2 = iSave;
            } else {
                i2 = 0;
            }
            CharSequence charSequenceEllipsize = this.d;
            if (z && this.n != null) {
                charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint2, rectF4.width(), this.n);
            }
            canvas.drawText(charSequenceEllipsize, 0, charSequenceEllipsize.length(), pointF.x, pointF.y, textPaint2);
            canvas2 = canvas;
            if (z) {
                canvas2.restoreToCount(i2);
            }
        }
        if (ak()) {
            rectF4.setEmpty();
            if (ak()) {
                float f7 = this.l + this.V;
                if (getLayoutDirection() == 0) {
                    rectF4.right = bounds.right - f7;
                    rectF4.left = rectF4.right - this.O;
                } else {
                    rectF4.left = bounds.left + f7;
                    rectF4.right = rectF4.left + this.O;
                }
                rectF4.top = bounds.exactCenterY() - (this.O / f);
                rectF4.bottom = rectF4.top + this.O;
            }
            float f8 = rectF4.left;
            float f9 = rectF4.top;
            canvas2.translate(f8, f9);
            this.g.setBounds(0, 0, (int) rectF4.width(), (int) rectF4.height());
            this.M.setBounds(this.g.getBounds());
            this.M.jumpToCurrentState();
            this.M.draw(canvas2);
            canvas2.translate(-f8, -f9);
        }
        if (this.aj < 255) {
            canvas2.restoreToCount(iSaveLayerAlpha);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eemc
    public final void e() {
        j();
        invalidateSelf();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eesc, android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.aj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        return this.ak;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (int) this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return Math.min(Math.round(this.i + a() + this.j + this.m.a(this.d.toString()) + this.k + b() + this.l), this.p);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eesc, android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eesc, android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        Outline outline2;
        if (this.aq) {
            super.getOutline(outline);
            return;
        }
        Rect bounds = getBounds();
        if (bounds.isEmpty()) {
            outline2 = outline;
            outline2.setRoundRect(0, 0, getIntrinsicWidth(), getIntrinsicHeight(), this.F);
        } else {
            outline.setRoundRect(bounds, this.F);
            outline2 = outline;
        }
        outline2.setAlpha(this.aj / 255.0f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method eesc.i()Z */
    public final eeqc i() {
        return this.m.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.graphics.drawable.Drawable.Callback
    public final void invalidateDrawable(Drawable drawable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.invalidateDrawable(this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eesc, android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList;
        if (ag(this.D) || ag(this.E) || ag(this.G)) {
            return true;
        }
        eeqc eeqcVar = this.m.f;
        return !(eeqcVar == null || (colorStateList = eeqcVar.k) == null || !colorStateList.isStateful()) || af() || s(this.J) || s(this.Q) || ag(this.am);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void j() {
        eegw eegwVar = (eegw) this.ap.get();
        if (eegwVar != null) {
            eegwVar.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(boolean z) {
        if (this.P != z) {
            boolean zAi = ai();
            this.P = z;
            boolean zAi2 = ai();
            if (zAi != zAi2) {
                if (zAi2) {
                    ad(this.Q);
                } else {
                    al(this.Q);
                }
                invalidateSelf();
                j();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(Drawable drawable) {
        Drawable drawable2 = this.J;
        Drawable drawableA = drawable2 != null ? kzs.a(drawable2) : null;
        if (drawableA != drawable) {
            float fA = a();
            this.J = drawable != null ? drawable.mutate() : null;
            float fA2 = a();
            al(drawableA);
            if (aj()) {
                ad(this.J);
            }
            invalidateSelf();
            if (fA != fA2) {
                j();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(boolean z) {
        if (this.I != z) {
            boolean zAj = aj();
            this.I = z;
            boolean zAj2 = aj();
            if (zAj != zAj2) {
                if (zAj2) {
                    ad(this.J);
                } else {
                    al(this.J);
                }
                invalidateSelf();
                j();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void n(boolean z) {
        if (this.f != z) {
            boolean zAk = ak();
            this.f = z;
            boolean zAk2 = ak();
            if (zAk != zAk2) {
                if (zAk2) {
                    ad(this.g);
                } else {
                    al(this.g);
                }
                invalidateSelf();
                j();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void o(eegw eegwVar) {
        this.ap = new WeakReference(eegwVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.graphics.drawable.Drawable
    public final boolean onLayoutDirectionChanged(int i) {
        boolean zOnLayoutDirectionChanged = super.onLayoutDirectionChanged(i);
        if (aj()) {
            zOnLayoutDirectionChanged |= this.J.setLayoutDirection(i);
        }
        if (ai()) {
            zOnLayoutDirectionChanged |= this.Q.setLayoutDirection(i);
        }
        if (ak()) {
            zOnLayoutDirectionChanged |= this.g.setLayoutDirection(i);
        }
        if (!zOnLayoutDirectionChanged) {
            return true;
        }
        invalidateSelf();
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.graphics.drawable.Drawable
    protected final boolean onLevelChange(int i) {
        boolean zOnLevelChange = super.onLevelChange(i);
        if (aj()) {
            zOnLevelChange |= this.J.setLevel(i);
        }
        if (ai()) {
            zOnLevelChange |= this.Q.setLevel(i);
        }
        if (ak()) {
            zOnLevelChange |= this.g.setLevel(i);
        }
        if (zOnLevelChange) {
            invalidateSelf();
        }
        return zOnLevelChange;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eesc, android.graphics.drawable.Drawable, defpackage.eemc
    public final boolean onStateChange(int[] iArr) {
        if (this.aq) {
            super.onStateChange(iArr);
        }
        return ah(iArr, this.ao);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void p(CharSequence charSequence) {
        if (charSequence == null) {
            charSequence = "";
        }
        if (TextUtils.equals(this.d, charSequence)) {
            return;
        }
        this.d = charSequence;
        this.m.d = true;
        invalidateSelf();
        j();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void q(eeqc eeqcVar) {
        this.m.c(eeqcVar, this.W);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void r(int i) {
        q(new eeqc(this.W, i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.graphics.drawable.Drawable.Callback
    public final void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.scheduleDrawable(this, runnable, j);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eesc, android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        if (this.aj != i) {
            this.aj = i;
            invalidateSelf();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eesc, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        if (this.ak != colorFilter) {
            this.ak = colorFilter;
            invalidateSelf();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eesc, android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        if (this.am != colorStateList) {
            this.am = colorStateList;
            onStateChange(getState());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eesc, android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        if (this.an != mode) {
            this.an = mode;
            this.al = eejo.b(this, this.am, mode);
            invalidateSelf();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        if (aj()) {
            visible |= this.J.setVisible(z, z2);
        }
        if (ai()) {
            visible |= this.Q.setVisible(z, z2);
        }
        if (ak()) {
            visible |= this.g.setVisible(z, z2);
        }
        if (visible) {
            invalidateSelf();
        }
        return visible;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean t(int[] iArr) {
        if (Arrays.equals(this.ao, iArr)) {
            return false;
        }
        this.ao = iArr;
        if (ak()) {
            return ah(getState(), iArr);
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.graphics.drawable.Drawable.Callback
    public final void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        Drawable.Callback callback = getCallback();
        if (callback != null) {
            callback.unscheduleDrawable(this, runnable);
        }
    }
}
