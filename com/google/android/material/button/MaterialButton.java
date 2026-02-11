package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Parcelable;
import android.text.Layout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import com.google.android.material.button.MaterialButton;
import defpackage.eefe;
import defpackage.eefg;
import defpackage.eefi;
import defpackage.eefj;
import defpackage.eefk;
import defpackage.eefl;
import defpackage.eefm;
import defpackage.eemh;
import defpackage.eemo;
import defpackage.eeni;
import defpackage.eepx;
import defpackage.eepy;
import defpackage.eeqf;
import defpackage.eesc;
import defpackage.eesd;
import defpackage.eesj;
import defpackage.eesu;
import defpackage.eeta;
import defpackage.eetb;
import defpackage.eexh;
import defpackage.ku;
import defpackage.loa;
import defpackage.qn;
import defpackage.qp;
import defpackage.yv;
import j$.util.Objects;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class MaterialButton extends qp implements Checkable, eesu {
    private static final int[] k = {R.attr.state_checkable};
    private static final int[] l = {R.attr.state_checked};
    public final eefk b;
    public ColorStateList c;
    public Drawable d;
    public int e;
    public int f;
    public boolean g;
    public int h;
    public boolean i;
    int j;
    private final LinkedHashSet m;
    private PorterDuff.Mode n;
    private int o;
    private int p;
    private int q;
    private boolean r;
    private boolean s;
    private int t;
    private float u;
    private int v;
    private int w;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public MaterialButton(Context context) {
        this(context, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int p() {
        int lineCount = getLineCount();
        float fMax = 0.0f;
        for (int i = 0; i < lineCount; i++) {
            fMax = Math.max(fMax, getLayout().getLineWidth(i));
        }
        return (int) Math.ceil(fMax);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void q() {
        if (t()) {
            setCompoundDrawablesRelative(this.d, null, null, null);
        } else if (s()) {
            setCompoundDrawablesRelative(null, null, this.d, null);
        } else if (u()) {
            setCompoundDrawablesRelative(null, this.d, null, null);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void r(boolean z) {
        if (!n() || this.r == z) {
            return;
        }
        this.r = z;
        refreshDrawableState();
        if (getParent() instanceof eefl) {
            throw null;
        }
        if (this.s) {
            return;
        }
        this.s = true;
        Iterator it = this.m.iterator();
        while (it.hasNext()) {
            ((eefg) it.next()).a();
        }
        this.s = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean s() {
        int i = this.f;
        return i == 3 || i == 4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean t() {
        int i = this.f;
        return i == 1 || i == 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean u() {
        int i = this.f;
        return i == 16 || i == 32;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Possible override for method qp.c()Lqz; */
    final String c() {
        if (TextUtils.isEmpty(null)) {
            return (true != n() ? Button.class : CompoundButton.class).getName();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(Drawable drawable) {
        if (this.d != drawable) {
            this.d = drawable;
            k(true);
            l(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(int i) {
        d(i != 0 ? ku.a(getContext(), i) : null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(ColorStateList colorStateList) {
        if (o()) {
            eefk eefkVar = this.b;
            if (eefkVar.n != colorStateList) {
                eefkVar.n = colorStateList;
                MaterialButton materialButton = eefkVar.a;
                if (materialButton.getBackground() instanceof RippleDrawable) {
                    ((RippleDrawable) materialButton.getBackground()).setColor(eeqf.b(colorStateList));
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eesu
    public final void fx(eesj eesjVar) {
        if (!o()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.b.d(eesjVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final ColorStateList getBackgroundTintList() {
        yv yvVar;
        if (o()) {
            return this.b.l;
        }
        qn qnVar = this.a;
        if (qnVar == null || (yvVar = qnVar.a) == null) {
            return null;
        }
        return yvVar.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final PorterDuff.Mode getBackgroundTintMode() {
        yv yvVar;
        if (o()) {
            return this.b.k;
        }
        qn qnVar = this.a;
        if (qnVar == null || (yvVar = qnVar.a) == null) {
            return null;
        }
        return yvVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(ColorStateList colorStateList) {
        if (o()) {
            eefk eefkVar = this.b;
            if (eefkVar.m != colorStateList) {
                eefkVar.m = colorStateList;
                eesc eescVarA = eefkVar.a();
                eesc eescVarB = eefkVar.b();
                if (eescVarA != null) {
                    eescVarA.V(eefkVar.j, eefkVar.m);
                    if (eescVarB != null) {
                        eescVarB.U(eefkVar.j, 0);
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(ColorStateList colorStateList) {
        if (o()) {
            eefk eefkVar = this.b;
            if (eefkVar.l != colorStateList) {
                eefkVar.l = colorStateList;
                if (eefkVar.a() != null) {
                    eefkVar.a().setTintList(eefkVar.l);
                    return;
                }
                return;
            }
            return;
        }
        qn qnVar = this.a;
        if (qnVar != null) {
            if (qnVar.a == null) {
                qnVar.a = new yv();
            }
            yv yvVar = qnVar.a;
            yvVar.a = colorStateList;
            yvVar.d = true;
            qnVar.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.Checkable
    public final boolean isChecked() {
        return this.r;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(PorterDuff.Mode mode) {
        if (o()) {
            eefk eefkVar = this.b;
            if (eefkVar.k != mode) {
                eefkVar.k = mode;
                if (eefkVar.a() == null || eefkVar.k == null) {
                    return;
                }
                eefkVar.a().setTintMode(eefkVar.k);
                return;
            }
            return;
        }
        qn qnVar = this.a;
        if (qnVar != null) {
            if (qnVar.a == null) {
                qnVar.a = new yv();
            }
            yv yvVar = qnVar.a;
            yvVar.b = mode;
            yvVar.c = true;
            qnVar.a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(boolean z) {
        Drawable drawable = this.d;
        if (drawable != null) {
            Drawable drawableMutate = drawable.mutate();
            this.d = drawableMutate;
            drawableMutate.setTintList(this.c);
            PorterDuff.Mode mode = this.n;
            if (mode != null) {
                this.d.setTintMode(mode);
            }
            int intrinsicWidth = this.e;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.d.getIntrinsicWidth();
            }
            int intrinsicHeight = this.e;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.d.getIntrinsicHeight();
            }
            Drawable drawable2 = this.d;
            int i = this.o;
            int i2 = this.p;
            drawable2.setBounds(i, i2, intrinsicWidth + i, intrinsicHeight + i2);
            this.d.setVisible(true, z);
        }
        if (z) {
            q();
            return;
        }
        Drawable[] compoundDrawablesRelative = getCompoundDrawablesRelative();
        Drawable drawable3 = compoundDrawablesRelative[0];
        Drawable drawable4 = compoundDrawablesRelative[1];
        Drawable drawable5 = compoundDrawablesRelative[2];
        if ((!t() || drawable3 == this.d) && ((!s() || drawable5 == this.d) && (!u() || drawable4 == this.d))) {
            return;
        }
        q();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l(int i, int i2) {
        Layout.Alignment alignment;
        int iMin;
        if (this.d == null || getLayout() == null) {
            return;
        }
        if (!t() && !s()) {
            if (u()) {
                this.o = 0;
                if (this.f == 16) {
                    this.p = 0;
                    k(false);
                    return;
                }
                int intrinsicHeight = this.e;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.d.getIntrinsicHeight();
                }
                if (getLineCount() > 1) {
                    iMin = getLayout().getHeight();
                } else {
                    TextPaint paint = getPaint();
                    String string = getText().toString();
                    if (getTransformationMethod() != null) {
                        string = getTransformationMethod().getTransformation(string, this).toString();
                    }
                    Rect rect = new Rect();
                    paint.getTextBounds(string, 0, string.length(), rect);
                    iMin = Math.min(rect.height(), getLayout().getHeight());
                }
                int iMax = Math.max(0, (((((i2 - iMin) - getPaddingTop()) - intrinsicHeight) - this.q) - getPaddingBottom()) / 2);
                if (this.p != iMax) {
                    this.p = iMax;
                    k(false);
                    return;
                }
                return;
            }
            return;
        }
        this.p = 0;
        int textAlignment = getTextAlignment();
        if (textAlignment != 1) {
            alignment = (textAlignment == 6 || textAlignment == 3) ? Layout.Alignment.ALIGN_OPPOSITE : textAlignment != 4 ? Layout.Alignment.ALIGN_NORMAL : Layout.Alignment.ALIGN_CENTER;
        } else {
            int gravity = getGravity() & 8388615;
            if (gravity != 1) {
                if (gravity != 5 && gravity != 8388613) {
                    alignment = Layout.Alignment.ALIGN_NORMAL;
                }
            }
        }
        int i3 = this.f;
        if (i3 == 1 || i3 == 3 || ((i3 == 2 && alignment == Layout.Alignment.ALIGN_NORMAL) || (this.f == 4 && alignment == Layout.Alignment.ALIGN_OPPOSITE))) {
            this.o = 0;
            k(false);
            return;
        }
        int intrinsicWidth = this.e;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.d.getIntrinsicWidth();
        }
        int iP = ((((i - p()) - getPaddingEnd()) - intrinsicWidth) - this.q) - getPaddingStart();
        if (alignment == Layout.Alignment.ALIGN_CENTER) {
            iP /= 2;
        }
        if ((getLayoutDirection() == 1) != (this.f == 4)) {
            iP = -iP;
        }
        if (this.o != iP) {
            this.o = iP;
            k(false);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m() {
        int i = this.h;
        getLayoutParams().width = (int) (this.u + 0.0f);
        setPaddingRelative(this.v + i, getPaddingTop(), this.w - i, getPaddingBottom());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean n() {
        eefk eefkVar = this.b;
        return eefkVar != null && eefkVar.r;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean o() {
        eefk eefkVar = this.b;
        return (eefkVar == null || eefkVar.p) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (o()) {
            eesd.d(this, this.b.a());
        }
        boolean z = false;
        if ((getParent() instanceof eefj) && ((eefj) getParent()).getOrientation() == 0) {
            z = true;
        }
        this.i = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.TextView, android.view.View
    protected final int[] onCreateDrawableState(int i) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i + 2);
        if (n()) {
            mergeDrawableStates(iArrOnCreateDrawableState, k);
        }
        if (this.r) {
            mergeDrawableStates(iArrOnCreateDrawableState, l);
        }
        return iArrOnCreateDrawableState;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qp, android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(c());
        accessibilityEvent.setChecked(this.r);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qp, android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(c());
        accessibilityNodeInfo.setCheckable(n());
        accessibilityNodeInfo.setChecked(this.r);
        accessibilityNodeInfo.setClickable(isClickable());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qp, android.widget.TextView, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z, i, i2, i3, i4);
        l(getMeasuredWidth(), getMeasuredHeight());
        int i6 = getResources().getConfiguration().orientation;
        if (this.t != i6) {
            this.t = i6;
            this.u = -1.0f;
        }
        if (this.u == -1.0f) {
            this.u = getMeasuredWidth();
            if (getParent() instanceof eefj) {
                throw null;
            }
        }
        if (this.j == -1) {
            Drawable drawable = this.d;
            if (drawable == null) {
                i5 = 0;
            } else {
                int i7 = this.q;
                int intrinsicWidth = this.e;
                if (intrinsicWidth == 0) {
                    intrinsicWidth = drawable.getIntrinsicWidth();
                }
                i5 = i7 + intrinsicWidth;
            }
            this.j = (getMeasuredWidth() - p()) - i5;
        }
        if (this.v == -1) {
            this.v = getPaddingStart();
        }
        if (this.w == -1) {
            this.w = getPaddingEnd();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof eefi)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        eefi eefiVar = (eefi) parcelable;
        super.onRestoreInstanceState(eefiVar.d);
        r(eefiVar.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.TextView, android.view.View
    public final Parcelable onSaveInstanceState() {
        eefi eefiVar = new eefi(super.onSaveInstanceState());
        eefiVar.a = this.r;
        return eefiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qp, android.widget.TextView
    protected final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        super.onTextChanged(charSequence, i, i2, i3);
        l(getMeasuredWidth(), getMeasuredHeight());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final boolean performClick() {
        if (isEnabled() && this.b.s) {
            toggle();
        }
        return super.performClick();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void refreshDrawableState() {
        super.refreshDrawableState();
        if (this.d != null) {
            if (this.d.setState(getDrawableState())) {
                invalidate();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void setBackgroundColor(int i) {
        if (!o()) {
            super.setBackgroundColor(i);
            return;
        }
        eefk eefkVar = this.b;
        if (eefkVar.a() != null) {
            eefkVar.a().setTint(i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qp, android.view.View
    public final void setBackgroundDrawable(Drawable drawable) {
        if (!o()) {
            super.setBackgroundDrawable(drawable);
        } else {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            }
            Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
            this.b.c();
            super.setBackgroundDrawable(drawable);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.qp, android.view.View
    public final void setBackgroundResource(int i) {
        setBackgroundDrawable(i != 0 ? ku.a(getContext(), i) : null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void setBackgroundTintList(ColorStateList colorStateList) {
        i(colorStateList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void setBackgroundTintMode(PorterDuff.Mode mode) {
        j(mode);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.Checkable
    public final void setChecked(boolean z) {
        r(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void setElevation(float f) {
        super.setElevation(f);
        if (o()) {
            this.b.a().O(f);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void setTextAlignment(int i) {
        super.setTextAlignment(i);
        l(getMeasuredWidth(), getMeasuredHeight());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.TextView
    public final void setWidth(int i) {
        this.u = -1.0f;
        super.setWidth(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.Checkable
    public final void toggle() {
        r(!this.r);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.google.android.apps.messaging.R.attr.materialButtonStyle);
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public MaterialButton(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        eetb eetbVar;
        eesj eesjVar;
        int i2;
        boolean z;
        boolean z2;
        boolean z3;
        TypedArray typedArrayObtainStyledAttributes;
        super(eexh.b(context, attributeSet, i, com.google.android.apps.messaging.R.style.Widget_MaterialComponents_Button, new int[]{com.google.android.apps.messaging.R.attr.materialSizeOverlay}), attributeSet, i);
        this.m = new LinkedHashSet();
        this.r = false;
        this.s = false;
        this.t = -1;
        this.u = -1.0f;
        this.v = -1;
        this.w = -1;
        this.j = -1;
        Context context2 = getContext();
        TypedArray typedArrayA = eemh.a(context2, attributeSet, eefm.a, i, com.google.android.apps.messaging.R.style.Widget_MaterialComponents_Button, new int[0]);
        this.q = typedArrayA.getDimensionPixelSize(13, 0);
        this.n = eemo.c(typedArrayA.getInt(16, -1), PorterDuff.Mode.SRC_IN);
        this.c = eepy.c(getContext(), typedArrayA, 15);
        this.d = eepy.e(getContext(), typedArrayA, 11);
        this.f = typedArrayA.getInteger(12, 1);
        this.e = typedArrayA.getDimensionPixelSize(14, 0);
        int resourceId = typedArrayA.getResourceId(19, 0);
        if (resourceId != 0 && Objects.equals(context2.getResources().getResourceTypeName(resourceId), "xml")) {
            eeta eetaVar = new eeta(context2, resourceId);
            eetbVar = eetaVar.a == 0 ? null : new eetb(eetaVar);
        }
        if (eetbVar != null) {
            eesjVar = eetbVar.b;
        } else {
            eesjVar = new eesj(eesj.h(context2, attributeSet, i, com.google.android.apps.messaging.R.style.Widget_MaterialComponents_Button));
        }
        boolean z4 = typedArrayA.getBoolean(17, false);
        eefk eefkVar = new eefk(this, eesjVar);
        this.b = eefkVar;
        eefkVar.e = typedArrayA.getDimensionPixelOffset(2, 0);
        eefkVar.f = typedArrayA.getDimensionPixelOffset(3, 0);
        eefkVar.g = typedArrayA.getDimensionPixelOffset(4, 0);
        eefkVar.h = typedArrayA.getDimensionPixelOffset(5, 0);
        if (typedArrayA.hasValue(9)) {
            int dimensionPixelSize = typedArrayA.getDimensionPixelSize(9, -1);
            eefkVar.i = dimensionPixelSize;
            eefkVar.d(eefkVar.b.d(dimensionPixelSize));
            eefkVar.q = true;
        }
        eefkVar.j = typedArrayA.getDimensionPixelSize(22, 0);
        eefkVar.k = eemo.c(typedArrayA.getInt(8, -1), PorterDuff.Mode.SRC_IN);
        eefkVar.l = eepy.c(eefkVar.a.getContext(), typedArrayA, 7);
        eefkVar.m = eepy.c(eefkVar.a.getContext(), typedArrayA, 21);
        eefkVar.n = eepy.c(eefkVar.a.getContext(), typedArrayA, 18);
        eefkVar.r = typedArrayA.getBoolean(6, false);
        eefkVar.u = typedArrayA.getDimensionPixelSize(10, 0);
        eefkVar.s = typedArrayA.getBoolean(23, true);
        int paddingStart = eefkVar.a.getPaddingStart();
        int paddingTop = eefkVar.a.getPaddingTop();
        int paddingEnd = eefkVar.a.getPaddingEnd();
        int paddingBottom = eefkVar.a.getPaddingBottom();
        if (typedArrayA.hasValue(0)) {
            eefkVar.c();
            z = false;
            i2 = 1;
        } else {
            MaterialButton materialButton = eefkVar.a;
            eesc eescVar = new eesc(eefkVar.b);
            eetb eetbVar2 = eefkVar.c;
            if (eetbVar2 != null) {
                eescVar.T(eetbVar2);
            }
            loa loaVar = eefkVar.d;
            if (loaVar != null) {
                eescVar.N(loaVar);
            }
            eefe eefeVar = eefkVar.v;
            if (eefeVar != null) {
                eescVar.A = eefeVar;
            }
            eescVar.L(eefkVar.a.getContext());
            eescVar.setTintList(eefkVar.l);
            PorterDuff.Mode mode = eefkVar.k;
            if (mode != null) {
                eescVar.setTintMode(mode);
            }
            i2 = 1;
            eescVar.V(eefkVar.j, eefkVar.m);
            eesc eescVar2 = new eesc(eefkVar.b);
            eetb eetbVar3 = eefkVar.c;
            if (eetbVar3 != null) {
                eescVar2.T(eetbVar3);
            }
            loa loaVar2 = eefkVar.d;
            if (loaVar2 != null) {
                eescVar2.N(loaVar2);
            }
            eescVar2.setTint(0);
            eescVar2.U(eefkVar.j, 0);
            z = false;
            eefkVar.o = new eesc(eefkVar.b);
            eetb eetbVar4 = eefkVar.c;
            if (eetbVar4 != null) {
                ((eesc) eefkVar.o).T(eetbVar4);
            }
            loa loaVar3 = eefkVar.d;
            if (loaVar3 != null) {
                ((eesc) eefkVar.o).N(loaVar3);
            }
            eefkVar.o.setTint(-1);
            eefkVar.t = new RippleDrawable(eeqf.b(eefkVar.n), new InsetDrawable((Drawable) new LayerDrawable(new Drawable[]{eescVar2, eescVar}), eefkVar.e, eefkVar.g, eefkVar.f, eefkVar.h), eefkVar.o);
            super.setBackgroundDrawable(eefkVar.t);
            eesc eescVarA = eefkVar.a();
            if (eescVarA != null) {
                eescVarA.O(eefkVar.u);
                eescVarA.setState(eefkVar.a.getDrawableState());
            }
        }
        eefkVar.a.setPaddingRelative(paddingStart + eefkVar.e, paddingTop + eefkVar.g, paddingEnd + eefkVar.f, paddingBottom + eefkVar.h);
        boolean z5 = z;
        r(typedArrayA.getBoolean(i2, z5));
        if (eetbVar != null) {
            Context context3 = getContext();
            TypedValue typedValueB = eepx.b(context3, com.google.android.apps.messaging.R.attr.motionSpringFastSpatial);
            if (typedValueB == null) {
                typedArrayObtainStyledAttributes = context3.obtainStyledAttributes(null, eeni.a, z5 ? 1 : 0, com.google.android.apps.messaging.R.style.Motion_Material3_Spring_Standard_Fast_Spatial);
            } else {
                typedArrayObtainStyledAttributes = context3.obtainStyledAttributes(typedValueB.resourceId, eeni.a);
            }
            loa loaVar4 = new loa();
            z3 = true;
            try {
                float f = typedArrayObtainStyledAttributes.getFloat(1, Float.MIN_VALUE);
                if (f != Float.MIN_VALUE) {
                    z2 = false;
                    float f2 = typedArrayObtainStyledAttributes.getFloat(0, Float.MIN_VALUE);
                    if (f2 != Float.MIN_VALUE) {
                        loaVar4.e(f);
                        loaVar4.c(f2);
                        typedArrayObtainStyledAttributes.recycle();
                        eefkVar.d = loaVar4;
                        if (eefkVar.c != null) {
                            eefkVar.e();
                        }
                        eefkVar.c = eetbVar;
                        eefkVar.e();
                    } else {
                        throw new IllegalArgumentException("A MaterialSpring style must have a damping value.");
                    }
                } else {
                    throw new IllegalArgumentException("A MaterialSpring style must have stiffness value.");
                }
            } catch (Throwable th) {
                typedArrayObtainStyledAttributes.recycle();
                throw th;
            }
        } else {
            z2 = z5 ? 1 : 0;
            z3 = true;
        }
        if (this.g != z4) {
            this.g = z4;
            if (z4) {
                eefkVar.f(new eefe(this));
            } else {
                eefkVar.f(null);
            }
            post(new Runnable() { // from class: eeff
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.lang.Runnable
                public final void run() {
                    eesc eescVarA2;
                    MaterialButton materialButton2 = this.a;
                    int iU = 0;
                    if (materialButton2.g && materialButton2.i && (eescVarA2 = materialButton2.b.a()) != null) {
                        iU = (int) (eescVarA2.u() * 0.11f);
                    }
                    materialButton2.h = iU;
                    materialButton2.m();
                    materialButton2.invalidate();
                }
            });
        }
        typedArrayA.recycle();
        setCompoundDrawablePadding(this.q);
        k(this.d != null ? z3 : z2);
    }
}
