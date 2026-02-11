package com.google.android.libraries.material.productlockup;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import defpackage.a;
import defpackage.dtls;
import defpackage.dtlt;
import defpackage.dtlu;
import defpackage.ku;
import defpackage.ley;
import java.nio.charset.Charset;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class ProductLockupView extends ViewGroup {
    private static final Pattern d = Pattern.compile(String.format(" %1$s|%1$s ", "Google"));
    private static final int[] e = {1};
    private static final int[] f = {2};
    private static final int[] g = {1, 2};
    private static Typeface h;
    final ImageView a;
    final TextView b;
    dtlt c;
    private final dtlt i;
    private final dtlt j;
    private int k;
    private Drawable l;
    private int m;
    private String n;
    private boolean o;
    private boolean p;
    private boolean q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ProductLockupView(Context context) {
        this(context, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int c() {
        if (this.n.isEmpty()) {
            return 0;
        }
        TextView textView = this.b;
        return Math.max(textView.getPaint().getFontMetricsInt().top + textView.getBaseline(), 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int d(dtlt dtltVar) {
        return Math.round(dtltVar.e * (true != this.p ? 0.15f : 1.0f));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void e(View view, int i, int i2, int i3, int i4) {
        int[] iArr = ley.a;
        boolean z = false;
        if (getLayoutDirection() == 1 && !this.o) {
            z = true;
        }
        int measuredWidth = z ? getMeasuredWidth() - i3 : i;
        if (z) {
            i3 = getMeasuredWidth() - i;
        }
        view.layout(measuredWidth, i2, i3, i4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f() {
        this.a.measure(View.MeasureSpec.makeMeasureSpec(this.c.c, 1073741824), View.MeasureSpec.makeMeasureSpec(this.c.d, 1073741824));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void g() {
        float f2 = this.c.a;
        TextView textView = this.b;
        textView.setTextSize(0, f2);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        textView.measure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void h(int i) {
        dtlt dtltVar;
        if (i == -1) {
            dtltVar = null;
        } else if (i == 0 || i == 1) {
            dtltVar = this.i;
        } else {
            if (i != 2) {
                throw new IllegalStateException(a.g(i, "Unrecognized sizingMode: "));
            }
            dtltVar = this.j;
        }
        this.c = dtltVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean i(int i, boolean z) {
        int iD;
        if (z) {
            dtlt dtltVar = this.c;
            iD = dtltVar.c + d(dtltVar);
        } else {
            iD = 0;
        }
        g();
        return iD + this.b.getMeasuredWidth() <= i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(int i) {
        int i2;
        this.k = i;
        Drawable drawableMutate = this.l.mutate();
        int i3 = this.k;
        if (i3 == 0) {
            drawableMutate.setTintList(null);
        } else {
            if (i3 == 1) {
                i2 = R.color.google_black;
            } else if (i3 == 2) {
                i2 = R.color.google_white;
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException(a.g(i3, "Unrecognized logoColor: "));
                }
                i2 = R.color.google_grey700;
            }
            drawableMutate.setTint(getContext().getColor(i2));
        }
        this.a.setImageDrawable(drawableMutate);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str) {
        String strTrim;
        String strTrim2 = (str == null ? "" : str).trim();
        this.n = strTrim2;
        this.p = d.matcher(strTrim2).find();
        boolean z = true;
        if (!TextUtils.isEmpty(str) && !Charset.forName("ISO-8859-1").newEncoder().canEncode(str)) {
            z = false;
        }
        this.o = z;
        TextView textView = this.b;
        if (this.n.startsWith("Google")) {
            strTrim = this.n.substring(6).trim();
        } else if (this.n.endsWith("Google")) {
            strTrim = this.n.substring(0, r0.length() - 6).trim();
        } else {
            strTrim = this.n;
        }
        textView.setText(strTrim);
        setContentDescription(this.n.isEmpty() ? "Google" : this.n);
        requestLayout();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ImageView imageView = this.a;
        int measuredWidth = 0;
        if (imageView.getVisibility() != 8) {
            TextView textView = this.b;
            int measuredWidth2 = (textView.getVisibility() == 8 || this.q) ? 0 : textView.getMeasuredWidth() + d(this.c);
            int iC = c() + this.c.b;
            e(imageView, measuredWidth2, iC, imageView.getMeasuredWidth() + measuredWidth2, imageView.getMeasuredHeight() + iC);
        }
        TextView textView2 = this.b;
        if (textView2.getVisibility() != 8) {
            if (imageView.getVisibility() != 8 && this.q) {
                measuredWidth = imageView.getMeasuredWidth() + d(this.c);
            }
            int i5 = measuredWidth;
            e(textView2, i5, 0, i5 + textView2.getMeasuredWidth(), textView2.getMeasuredHeight());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007c A[SYNTHETIC] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onMeasure(int i, int i2) {
        int[] iArr;
        int length;
        int i3;
        ImageView imageView = this.a;
        int size = View.MeasureSpec.getSize(i);
        imageView.setVisibility(0);
        TextView textView = this.b;
        textView.setVisibility(0);
        this.q = this.n.startsWith("Google");
        boolean zEndsWith = this.n.endsWith("Google");
        int i4 = this.m;
        if (i4 == -1) {
            iArr = null;
        } else if (i4 == 0) {
            iArr = g;
        } else if (i4 == 1) {
            iArr = e;
        } else {
            if (i4 != 2) {
                throw new IllegalStateException(a.g(i4, "Unrecognized sizingMode: "));
            }
            iArr = f;
        }
        if (this.q || zEndsWith) {
            for (int i5 : iArr) {
                h(i5);
                if (i(size, true)) {
                    f();
                    g();
                    break;
                }
            }
            length = iArr.length;
            i3 = 0;
            while (true) {
                if (i3 < length) {
                    h(1);
                    this.q = true;
                    f();
                    textView.setVisibility(8);
                    break;
                }
                h(iArr[i3]);
                if (i(size, false)) {
                    g();
                    imageView.setVisibility(8);
                    break;
                }
                i3++;
            }
        } else {
            length = iArr.length;
            i3 = 0;
            while (true) {
                if (i3 < length) {
                }
                i3++;
            }
        }
        boolean z = imageView.getVisibility() == 0;
        boolean z2 = textView.getVisibility() == 0;
        int measuredWidth = z ? imageView.getMeasuredWidth() : 0;
        if (z2) {
            measuredWidth += textView.getMeasuredWidth();
        }
        if (z && z2) {
            measuredWidth += d(this.c);
        }
        setMeasuredDimension(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(Math.max(imageView.getMeasuredHeight() + this.c.b + c(), textView.getMeasuredHeight()), 1073741824));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final void onRestoreInstanceState(Parcelable parcelable) {
        dtls dtlsVar = (dtls) parcelable;
        super.onRestoreInstanceState(dtlsVar.getSuperState());
        this.n = dtlsVar.a;
        this.p = dtlsVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final Parcelable onSaveInstanceState() {
        dtls dtlsVar = new dtls(super.onSaveInstanceState());
        dtlsVar.a = this.n;
        dtlsVar.b = this.p;
        return dtlsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ProductLockupView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.productLockupViewStyle);
    }

    public ProductLockupView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (h == null) {
            h = Typeface.createFromAsset(context.getAssets(), "ProductSans-Regular.ttf");
        }
        this.i = new dtlt(getResources(), R.dimen.product_name_text_size, R.dimen.logo_margin_top, R.dimen.logo_width, R.dimen.logo_height, R.dimen.separation_margin);
        this.j = new dtlt(getResources(), R.dimen.product_name_text_size_small, R.dimen.logo_margin_top_small, R.dimen.logo_width_small, R.dimen.logo_height_small, R.dimen.separation_margin_small);
        LayoutInflater.from(context).inflate(R.layout.product_lockup_view, (ViewGroup) this, true);
        ImageView imageView = (ImageView) findViewById(R.id.logo);
        imageView.getClass();
        this.a = imageView;
        TextView textView = (TextView) findViewById(R.id.product_name);
        textView.getClass();
        this.b = textView;
        textView.setTypeface(h);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, dtlu.a, i, R.style.Widget_GoogleMaterial_ProductLockupView);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            this.l = typedArrayObtainStyledAttributes.getDrawable(2);
        } else {
            this.l = ku.a(context, R.drawable.googlelogo_standard_color_74x24);
        }
        int i2 = typedArrayObtainStyledAttributes.getInt(1, 0);
        this.m = i2;
        h(i2);
        textView.setTextColor(typedArrayObtainStyledAttributes.getColor(4, 0));
        b(typedArrayObtainStyledAttributes.getString(0));
        a(typedArrayObtainStyledAttributes.getInt(3, 0));
        typedArrayObtainStyledAttributes.recycle();
    }
}
