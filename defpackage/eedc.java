package defpackage;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.v7.widget.Toolbar;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import com.google.android.apps.messaging.R;
import com.google.android.material.appbar.AppBarLayout;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class eedc extends FrameLayout {
    private final TimeInterpolator A;
    private int B;
    private eecx C;
    private int D;
    private int E;
    private int F;
    private boolean G;
    private int H;
    private int I;
    private boolean J;
    private int K;
    final eelc a;
    final eelc b;
    final eejp c;
    Drawable d;
    int e;
    lgt f;
    private boolean g;
    private int h;
    private ViewGroup i;
    private View j;
    private View k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private final Rect q;
    private boolean r;
    private boolean s;
    private final int t;
    private Drawable u;
    private int v;
    private boolean w;
    private ValueAnimator x;
    private long y;
    private final TimeInterpolator z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eedc(Context context) {
        this(context, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int a(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            return view.getMeasuredHeight();
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        return view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void c(AppBarLayout appBarLayout) {
        if (p()) {
            appBarLayout.e = false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static eedi f(View view) {
        eedi eediVar = (eedi) view.getTag(R.id.view_offset_helper);
        if (eediVar != null) {
            return eediVar;
        }
        eedi eediVar2 = new eedi(view);
        view.setTag(R.id.view_offset_helper, eediVar2);
        return eediVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:51:0x0028 */
    private final void k() {
        View view;
        if (this.g) {
            ViewGroup viewGroup = null;
            this.i = null;
            this.j = null;
            int i = this.h;
            if (i != -1) {
                ViewGroup viewGroup2 = (ViewGroup) findViewById(i);
                this.i = viewGroup2;
                if (viewGroup2 != null) {
                    ViewParent parent = viewGroup2.getParent();
                    View view2 = viewGroup2;
                    while (parent != this && parent != null) {
                        if (parent instanceof View) {
                            view2 = (View) parent;
                        }
                        parent = parent.getParent();
                        view2 = view2;
                    }
                    this.j = view2;
                }
            }
            if (this.i == null) {
                int childCount = getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = getChildAt(i2);
                    if ((childAt instanceof Toolbar) || (childAt instanceof android.widget.Toolbar)) {
                        viewGroup = (ViewGroup) childAt;
                        break;
                    }
                }
                this.i = viewGroup;
            }
            if (!this.r && (view = this.k) != null) {
                ViewParent parent2 = view.getParent();
                if (parent2 instanceof ViewGroup) {
                    ((ViewGroup) parent2).removeView(this.k);
                }
            }
            if (this.r && this.i != null) {
                if (this.k == null) {
                    this.k = new View(getContext());
                }
                if (this.k.getParent() == null) {
                    this.i.addView(this.k, -1, -1);
                }
            }
            this.g = false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void l(Drawable drawable, int i, int i2) {
        m(drawable, this.i, i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void m(Drawable drawable, View view, int i, int i2) {
        if (p() && view != null && this.r) {
            i2 = view.getBottom();
        }
        drawable.setBounds(0, 0, i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void n(int i, int i2, int i3, int i4, boolean z) {
        View view;
        boolean z2;
        int titleMarginBottom;
        int titleMarginEnd;
        int titleMarginTop;
        if (!this.r || (view = this.k) == null) {
            return;
        }
        int titleMarginStart = 0;
        boolean z3 = view.isAttachedToWindow() && this.k.getVisibility() == 0;
        this.s = z3;
        if (z3) {
            z2 = z;
        } else if (!z) {
            return;
        } else {
            z2 = true;
        }
        int layoutDirection = getLayoutDirection();
        boolean z4 = layoutDirection == 1;
        View view2 = this.j;
        if (view2 == null) {
            view2 = this.i;
        }
        int iD = d(view2);
        View view3 = this.k;
        Rect rect = this.q;
        eeld.a(this, view3, rect);
        ViewGroup viewGroup = this.i;
        if (viewGroup instanceof Toolbar) {
            Toolbar toolbar = (Toolbar) viewGroup;
            titleMarginStart = toolbar.n;
            titleMarginEnd = toolbar.o;
            titleMarginTop = toolbar.p;
            titleMarginBottom = toolbar.q;
        } else if (viewGroup instanceof android.widget.Toolbar) {
            android.widget.Toolbar toolbar2 = (android.widget.Toolbar) viewGroup;
            titleMarginStart = toolbar2.getTitleMarginStart();
            titleMarginEnd = toolbar2.getTitleMarginEnd();
            titleMarginTop = toolbar2.getTitleMarginTop();
            titleMarginBottom = toolbar2.getTitleMarginBottom();
        } else {
            titleMarginBottom = 0;
            titleMarginEnd = 0;
            titleMarginTop = 0;
        }
        int i5 = rect.left;
        int i6 = layoutDirection == 1 ? titleMarginEnd : titleMarginStart;
        int i7 = i5 + i6;
        int i8 = rect.right;
        if (layoutDirection != 1) {
            titleMarginStart = titleMarginEnd;
        }
        int i9 = i8 - titleMarginStart;
        int i10 = rect.top + iD;
        int i11 = rect.bottom + iD;
        eelc eelcVar = this.b;
        int i12 = i11 - titleMarginBottom;
        float fA = i12 - eelcVar.a();
        eelc eelcVar2 = this.a;
        int i13 = i10 + titleMarginTop;
        int iA = (int) (i13 + eelcVar2.a());
        int i14 = (int) fA;
        if (TextUtils.isEmpty(eelcVar.k)) {
            eelcVar2.p(i7, i13, i9, i12);
        } else {
            eelcVar2.p(i7, i13, i9, i14);
            eelcVar.p(i7, iA, i9, i12);
        }
        if (this.t == 0) {
            eeld.a(this, this, rect);
            int i15 = rect.left + i6;
            int i16 = rect.right - titleMarginStart;
            if (TextUtils.isEmpty(eelcVar.k)) {
                eelcVar2.q(i15, i13, i16, i12);
            } else {
                eelcVar2.q(i15, i13, i16, i14);
                eelcVar.q(i15, iA, i16, i12);
            }
        }
        int i17 = z4 ? this.n : this.l;
        int i18 = rect.top + this.m;
        int i19 = (i3 - i) - (z4 ? this.l : this.n);
        int i20 = (i4 - i2) - this.o;
        if (TextUtils.isEmpty(eelcVar.k)) {
            eelcVar2.u(i17, i18, i19, i20);
            eelcVar2.m(z2);
            return;
        }
        int i21 = i17;
        eelcVar2.v(i21, i18, i19, (int) ((i20 - (eelcVar.d() + this.I)) - this.p), false);
        eelcVar.v(i21, (int) (i18 + eelcVar2.d() + this.H + this.p), i19, i20, false);
        eelcVar2.m(z2);
        eelcVar.m(z2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void o() {
        ViewGroup viewGroup = this.i;
        if (viewGroup == null || !this.r) {
            return;
        }
        CharSequence subtitle = null;
        CharSequence title = viewGroup instanceof Toolbar ? ((Toolbar) viewGroup).s : viewGroup instanceof android.widget.Toolbar ? ((android.widget.Toolbar) viewGroup).getTitle() : null;
        if (TextUtils.isEmpty(this.a.k) && !TextUtils.isEmpty(title)) {
            i(title);
        }
        ViewGroup viewGroup2 = this.i;
        if (viewGroup2 instanceof Toolbar) {
            subtitle = ((Toolbar) viewGroup2).t;
        } else if (viewGroup2 instanceof android.widget.Toolbar) {
            subtitle = ((android.widget.Toolbar) viewGroup2).getSubtitle();
        }
        if (!TextUtils.isEmpty(this.b.k) || TextUtils.isEmpty(subtitle)) {
            return;
        }
        fF(subtitle);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean p() {
        return this.E == 1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof eeda;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final int d(View view) {
        return ((getHeight() - f(view).a) - view.getHeight()) - ((eeda) view.getLayoutParams()).bottomMargin;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void draw(Canvas canvas) {
        Drawable drawable;
        super.draw(canvas);
        k();
        if (this.i == null && (drawable = this.u) != null && this.v > 0) {
            drawable.mutate().setAlpha(this.v);
            this.u.draw(canvas);
        }
        if (this.r && this.s) {
            if (this.i == null || this.u == null || this.v <= 0 || !p()) {
                this.a.h(canvas);
                this.b.h(canvas);
            } else {
                eelc eelcVar = this.a;
                if (eelcVar.a < eelcVar.c) {
                    int iSave = canvas.save();
                    canvas.clipRect(this.u.getBounds(), Region.Op.DIFFERENCE);
                    eelcVar.h(canvas);
                    this.b.h(canvas);
                    canvas.restoreToCount(iSave);
                }
            }
        }
        if (this.d == null || this.v <= 0) {
            return;
        }
        lgt lgtVar = this.f;
        int iD = lgtVar != null ? lgtVar.d() : 0;
        if (iD > 0) {
            this.d.setBounds(0, -this.e, getWidth(), iD - this.e);
            this.d.mutate().setAlpha(this.v);
            this.d.draw(canvas);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    protected final boolean drawChild(Canvas canvas, View view, long j) {
        boolean z;
        View view2;
        Drawable drawable = this.u;
        if (drawable == null || this.v <= 0 || ((view2 = this.j) == null || view2 == this ? view != this.i : view != view2)) {
            z = false;
        } else {
            m(drawable, view, getWidth(), getHeight());
            this.u.mutate().setAlpha(this.v);
            this.u.draw(canvas);
            z = true;
        }
        return super.drawChild(canvas, view, j) || z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    protected final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.d;
        boolean zJ = false;
        if (drawable != null && drawable.isStateful()) {
            zJ = drawable.setState(drawableState);
        }
        Drawable drawable2 = this.u;
        if (drawable2 != null && drawable2.isStateful()) {
            zJ |= drawable2.setState(drawableState);
        }
        eelc eelcVar = this.a;
        if (eelcVar != null) {
            zJ |= eelcVar.J(drawableState);
        }
        if (zJ) {
            invalidate();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int e() {
        int i = this.B;
        if (i >= 0) {
            return i + this.F + this.H + this.I + this.K;
        }
        lgt lgtVar = this.f;
        int iD = lgtVar != null ? lgtVar.d() : 0;
        int minimumHeight = getMinimumHeight();
        return minimumHeight > 0 ? Math.min(minimumHeight + minimumHeight + iD, getHeight()) : getHeight() / 3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void fF(CharSequence charSequence) {
        this.b.E(charSequence);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(Drawable drawable) {
        Drawable drawable2 = this.u;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.u = drawableMutate;
            if (drawableMutate != null) {
                l(drawableMutate, getWidth(), getHeight());
                this.u.setCallback(this);
                this.u.setAlpha(this.v);
            }
            postInvalidateOnAnimation();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new eeda();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void h(int i) {
        ViewGroup viewGroup;
        if (i != this.v) {
            if (this.u != null && (viewGroup = this.i) != null) {
                viewGroup.postInvalidateOnAnimation();
            }
            this.v = i;
            postInvalidateOnAnimation();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(CharSequence charSequence) {
        eelc eelcVar = this.a;
        eelcVar.E(charSequence);
        setContentDescription(this.r ? eelcVar.k : null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void j() {
        if (this.u == null && this.d == null) {
            return;
        }
        int height = getHeight() + this.e;
        int iE = e();
        boolean z = height < iE;
        boolean z2 = isLaidOut() && !isInEditMode();
        if (this.w != z) {
            int i = height < iE ? 255 : 0;
            if (z2) {
                k();
                ValueAnimator valueAnimator = this.x;
                if (valueAnimator == null) {
                    ValueAnimator valueAnimator2 = new ValueAnimator();
                    this.x = valueAnimator2;
                    valueAnimator2.setInterpolator(i > this.v ? this.z : this.A);
                    this.x.addUpdateListener(new eecz(this));
                } else if (valueAnimator.isRunning()) {
                    this.x.cancel();
                }
                this.x.setDuration(this.y);
                this.x.setIntValues(this.v, i);
                this.x.start();
            } else {
                h(i);
            }
            this.w = z;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            AppBarLayout appBarLayout = (AppBarLayout) parent;
            c(appBarLayout);
            setFitsSystemWindows(appBarLayout.getFitsSystemWindows());
            if (this.C == null) {
                this.C = new eedb(this);
            }
            appBarLayout.j(this.C);
            requestApplyInsets();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        eelc eelcVar = this.a;
        eelcVar.k(configuration);
        if (this.D != configuration.orientation && this.J && eelcVar.a == 1.0f) {
            ViewParent parent = getParent();
            if (parent instanceof AppBarLayout) {
                AppBarLayout appBarLayout = (AppBarLayout) parent;
                if (appBarLayout.b == 0) {
                    appBarLayout.b = 2;
                }
            }
        }
        this.D = configuration.orientation;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        ViewParent parent = getParent();
        eecx eecxVar = this.C;
        if (eecxVar != null && (parent instanceof AppBarLayout)) {
            ((AppBarLayout) parent).l(eecxVar);
        }
        super.onDetachedFromWindow();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        lgt lgtVar = this.f;
        if (lgtVar != null) {
            int iD = lgtVar.d();
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                View childAt = getChildAt(i5);
                if (!childAt.getFitsSystemWindows() && childAt.getTop() < iD) {
                    int[] iArr = ley.a;
                    childAt.offsetTopAndBottom(iD);
                }
            }
        }
        int childCount2 = getChildCount();
        for (int i6 = 0; i6 < childCount2; i6++) {
            f(getChildAt(i6)).b();
        }
        n(i, i2, i3, i4, false);
        o();
        j();
        int childCount3 = getChildCount();
        for (int i7 = 0; i7 < childCount3; i7++) {
            f(getChildAt(i7)).a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c5  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onMeasure(int i, int i2) {
        eedc eedcVar;
        k();
        super.onMeasure(i, i2);
        int mode = View.MeasureSpec.getMode(i2);
        lgt lgtVar = this.f;
        int iD = lgtVar != null ? lgtVar.d() : 0;
        if ((mode == 0 || this.G) && iD > 0) {
            this.F = iD;
            super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getMeasuredHeight() + iD, 1073741824));
        }
        o();
        if (this.r) {
            eelc eelcVar = this.a;
            if (TextUtils.isEmpty(eelcVar.k)) {
                eedcVar = this;
            } else {
                int measuredHeight = getMeasuredHeight();
                eedcVar = this;
                eedcVar.n(0, 0, getMeasuredWidth(), measuredHeight, true);
                float fD = eedcVar.F + eedcVar.m + eelcVar.d();
                eelc eelcVar2 = eedcVar.b;
                int iD2 = (int) (fD + (TextUtils.isEmpty(eelcVar2.k) ? 0.0f : eedcVar.p + eelcVar2.d()) + eedcVar.o);
                if (iD2 > measuredHeight) {
                    eedcVar.K = iD2 - measuredHeight;
                } else {
                    eedcVar.K = 0;
                }
                if (eedcVar.J) {
                    if (eelcVar.q > 1) {
                        int i3 = eelcVar.i;
                        if (i3 > 1) {
                            eedcVar.H = Math.round(eelcVar.d()) * (i3 - 1);
                        } else {
                            eedcVar.H = 0;
                        }
                    }
                    if (eelcVar2.q > 1) {
                        int i4 = eelcVar2.i;
                        if (i4 > 1) {
                            eedcVar.I = Math.round(eelcVar2.d()) * (i4 - 1);
                        } else {
                            eedcVar.I = 0;
                        }
                    }
                }
                int i5 = eedcVar.K;
                int i6 = eedcVar.H;
                int i7 = eedcVar.I;
                if (i5 + i6 + i7 > 0) {
                    super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(measuredHeight + i5 + i6 + i7, 1073741824));
                }
            }
        }
        ViewGroup viewGroup = eedcVar.i;
        if (viewGroup != null) {
            View view = eedcVar.j;
            if (view == null || view == eedcVar) {
                setMinimumHeight(a(viewGroup));
            } else {
                setMinimumHeight(a(view));
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        Drawable drawable = this.u;
        if (drawable != null) {
            l(drawable, i, i2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void setVisibility(int i) {
        super.setVisibility(i);
        Drawable drawable = this.d;
        boolean z = i == 0;
        if (drawable != null && drawable.isVisible() != z) {
            this.d.setVisible(z, false);
        }
        Drawable drawable2 = this.u;
        if (drawable2 == null || drawable2.isVisible() == z) {
            return;
        }
        this.u.setVisible(z, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.u || drawable == this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public eedc(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.collapsingToolbarLayoutStyle);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected /* synthetic */ FrameLayout.LayoutParams generateDefaultLayoutParams() {
        return new eeda();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    /* JADX DEBUG: Method merged with bridge method: generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams; */
    @Override // android.widget.FrameLayout, android.view.ViewGroup
    public final FrameLayout.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new eeda(getContext(), attributeSet);
    }

    public eedc(Context context, AttributeSet attributeSet, int i) {
        int iB;
        TextUtils.TruncateAt truncateAt;
        super(eexh.a(context, attributeSet, i, R.style.Widget_Design_CollapsingToolbar), attributeSet, i);
        this.g = true;
        this.q = new Rect();
        this.B = -1;
        this.F = 0;
        this.H = 0;
        this.I = 0;
        this.K = 0;
        Context context2 = getContext();
        this.D = getResources().getConfiguration().orientation;
        eelc eelcVar = new eelc(this);
        this.a = eelcVar;
        TimeInterpolator timeInterpolator = eecd.e;
        eelcVar.F(timeInterpolator);
        eelcVar.L();
        eejp eejpVar = new eejp(context2);
        this.c = eejpVar;
        TypedArray typedArrayA = eemh.a(context2, attributeSet, eedg.c, i, R.style.Widget_Design_CollapsingToolbar, new int[0]);
        int i2 = typedArrayA.getInt(9, 8388691);
        int i3 = typedArrayA.getInt(2, 8388627);
        this.t = typedArrayA.getInt(3, 1);
        eelcVar.z(i2);
        eelcVar.t(i3);
        int dimensionPixelSize = typedArrayA.getDimensionPixelSize(10, 0);
        this.o = dimensionPixelSize;
        this.n = dimensionPixelSize;
        this.m = dimensionPixelSize;
        this.l = dimensionPixelSize;
        if (typedArrayA.hasValue(13)) {
            this.l = typedArrayA.getDimensionPixelSize(13, 0);
        }
        if (typedArrayA.hasValue(12)) {
            this.n = typedArrayA.getDimensionPixelSize(12, 0);
        }
        if (typedArrayA.hasValue(14)) {
            this.m = typedArrayA.getDimensionPixelSize(14, 0);
        }
        if (typedArrayA.hasValue(11)) {
            this.o = typedArrayA.getDimensionPixelSize(11, 0);
        }
        if (typedArrayA.hasValue(15)) {
            this.p = typedArrayA.getDimensionPixelSize(15, 0);
        }
        this.r = typedArrayA.getBoolean(28, true);
        i(typedArrayA.getText(26));
        eelcVar.x(R.style.TextAppearance_Design_CollapsingToolbar_Expanded);
        eelcVar.r(R.style.TextAppearance_AppCompat_Widget_ActionBar_Title);
        if (typedArrayA.hasValue(16)) {
            eelcVar.x(typedArrayA.getResourceId(16, 0));
        }
        if (typedArrayA.hasValue(4)) {
            eelcVar.r(typedArrayA.getResourceId(4, 0));
        }
        if (typedArrayA.hasValue(31)) {
            int i4 = typedArrayA.getInt(31, -1);
            if (i4 == 0) {
                truncateAt = TextUtils.TruncateAt.START;
            } else if (i4 != 1) {
                truncateAt = i4 != 3 ? TextUtils.TruncateAt.END : TextUtils.TruncateAt.MARQUEE;
            } else {
                truncateAt = TextUtils.TruncateAt.MIDDLE;
            }
            eelcVar.j = truncateAt;
            eelcVar.l();
        }
        if (typedArrayA.hasValue(17)) {
            eelcVar.y(eepy.c(context2, typedArrayA, 17));
        }
        if (typedArrayA.hasValue(5)) {
            eelcVar.s(eepy.c(context2, typedArrayA, 5));
        }
        this.B = typedArrayA.getDimensionPixelSize(22, -1);
        if (typedArrayA.hasValue(29)) {
            eelcVar.w(typedArrayA.getInt(29, 1));
        } else if (typedArrayA.hasValue(20)) {
            eelcVar.w(typedArrayA.getInt(20, 1));
        }
        if (typedArrayA.hasValue(30)) {
            eelcVar.D(AnimationUtils.loadInterpolator(context2, typedArrayA.getResourceId(30, 0)));
        }
        eelc eelcVar2 = new eelc(this);
        this.b = eelcVar2;
        eelcVar2.F(timeInterpolator);
        eelcVar2.L();
        if (typedArrayA.hasValue(24)) {
            fF(typedArrayA.getText(24));
        }
        eelcVar2.z(i2);
        eelcVar2.t(i3);
        eelcVar2.x(R.style.TextAppearance_AppCompat_Headline);
        eelcVar2.r(R.style.TextAppearance_AppCompat_Widget_ActionBar_Subtitle);
        if (typedArrayA.hasValue(7)) {
            eelcVar2.x(typedArrayA.getResourceId(7, 0));
        }
        if (typedArrayA.hasValue(0)) {
            eelcVar2.r(typedArrayA.getResourceId(0, 0));
        }
        if (typedArrayA.hasValue(8)) {
            eelcVar2.y(eepy.c(context2, typedArrayA, 8));
        }
        if (typedArrayA.hasValue(1)) {
            eelcVar2.s(eepy.c(context2, typedArrayA, 1));
        }
        if (typedArrayA.hasValue(25)) {
            eelcVar2.w(typedArrayA.getInt(25, 1));
        }
        if (typedArrayA.hasValue(30)) {
            eelcVar2.D(AnimationUtils.loadInterpolator(context2, typedArrayA.getResourceId(30, 0)));
        }
        this.y = typedArrayA.getInt(21, 600);
        this.z = eenh.a(context2, R.attr.motionEasingStandardInterpolator, eecd.c);
        this.A = eenh.a(context2, R.attr.motionEasingStandardInterpolator, eecd.d);
        g(typedArrayA.getDrawable(6));
        Drawable drawable = typedArrayA.getDrawable(23);
        Drawable drawable2 = this.d;
        if (drawable2 != drawable) {
            if (drawable2 != null) {
                drawable2.setCallback(null);
            }
            Drawable drawableMutate = drawable != null ? drawable.mutate() : null;
            this.d = drawableMutate;
            if (drawableMutate != null) {
                if (drawableMutate.isStateful()) {
                    this.d.setState(getDrawableState());
                }
                this.d.setLayoutDirection(getLayoutDirection());
                this.d.setVisible(getVisibility() == 0, false);
                this.d.setCallback(this);
                this.d.setAlpha(this.v);
            }
            postInvalidateOnAnimation();
        }
        this.E = typedArrayA.getInt(27, 0);
        boolean zP = p();
        eelcVar.b = zP;
        eelcVar2.b = zP;
        ViewParent parent = getParent();
        if (parent instanceof AppBarLayout) {
            c((AppBarLayout) parent);
        }
        if (zP && this.u == null) {
            ColorStateList colorStateListG = eehg.g(getContext(), R.attr.colorSurfaceContainer);
            if (colorStateListG != null) {
                iB = colorStateListG.getDefaultColor();
            } else {
                iB = eejpVar.b(eejpVar.b, getResources().getDimension(R.dimen.design_appbar_elevation));
            }
            g(new ColorDrawable(iB));
        }
        this.h = typedArrayA.getResourceId(32, -1);
        this.G = typedArrayA.getBoolean(19, false);
        this.J = typedArrayA.getBoolean(18, false);
        typedArrayA.recycle();
        setWillNotDraw(false);
        eecy eecyVar = new eecy(this);
        int[] iArr = ley.a;
        len.k(this, eecyVar);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup
    protected /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new eeda(layoutParams);
    }
}
