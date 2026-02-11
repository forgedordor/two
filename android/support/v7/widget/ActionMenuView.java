package android.support.v7.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.support.v7.view.menu.ActionMenuItemView;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.car.app.model.Alert;
import defpackage.oa;
import defpackage.ob;
import defpackage.oc;
import defpackage.of;
import defpackage.oo;
import defpackage.or;
import defpackage.ps;
import defpackage.pt;
import defpackage.pu;
import defpackage.pv;
import defpackage.pw;
import defpackage.ud;
import defpackage.ue;
import defpackage.za;
import defpackage.zy;

/* compiled from: PG */
/* loaded from: classes.dex */
public class ActionMenuView extends ue implements ob, or {
    public oc a;
    public boolean b;
    public ps c;
    public oa d;
    public za e;
    private Context f;
    private int g;
    private oo h;
    private boolean i;
    private int j;
    private int k;
    private int l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ActionMenuView(Context context) {
        this(context, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final pv k() {
        pv pvVar = new pv();
        pvVar.gravity = 16;
        return pvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final pv l(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return k();
        }
        pv pvVar = layoutParams instanceof pv ? new pv((pv) layoutParams) : new pv(layoutParams);
        if (pvVar.gravity <= 0) {
            pvVar.gravity = 16;
        }
        return pvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.or
    public final void a(oc ocVar) {
        this.a = ocVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ob
    public final boolean b(of ofVar) {
        return this.a.z(ofVar, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: generateLayoutParams(Landroid/util/AttributeSet;)Landroid/view/ViewGroup$LayoutParams; */
    /* JADX DEBUG: Method merged with bridge method: generateLayoutParams(Landroid/util/AttributeSet;)Lud; */
    @Override // defpackage.ue, android.view.ViewGroup
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final pv generateLayoutParams(AttributeSet attributeSet) {
        return new pv(getContext(), attributeSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ue, android.view.ViewGroup
    protected final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof pv;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Menu d() {
        if (this.a == null) {
            Context context = getContext();
            oc ocVar = new oc(context);
            this.a = ocVar;
            ocVar.p(new pw(this));
            ps psVar = new ps(context);
            this.c = psVar;
            psVar.s();
            ps psVar2 = this.c;
            oo puVar = this.h;
            if (puVar == null) {
                puVar = new pu();
            }
            psVar2.e = puVar;
            this.a.h(this.c, this.f);
            this.c.l(this);
        }
        return this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() {
        ps psVar = this.c;
        if (psVar != null) {
            psVar.q();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(oo ooVar, oa oaVar) {
        this.h = ooVar;
        this.d = oaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(int i) {
        if (this.g != i) {
            this.g = i;
            if (i == 0) {
                this.f = getContext();
            } else {
                this.f = new ContextThemeWrapper(getContext(), i);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ue, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ud generateDefaultLayoutParams() {
        return k();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(ps psVar) {
        this.c = psVar;
        psVar.l(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final boolean i(int i) {
        boolean zC = false;
        if (i == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i - 1);
        KeyEvent.Callback childAt2 = getChildAt(i);
        if (i < getChildCount() && (childAt instanceof pt)) {
            zC = ((pt) childAt).c();
        }
        return (i <= 0 || !(childAt2 instanceof pt)) ? zC : ((pt) childAt2).d() | zC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean j() {
        ps psVar = this.c;
        return psVar != null && psVar.o();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ps psVar = this.c;
        if (psVar != null) {
            psVar.f(false);
            if (this.c.o()) {
                this.c.m();
                this.c.p();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ue, android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int width;
        int paddingLeft;
        if (!this.i) {
            super.onLayout(z, i, i2, i3, i4);
            return;
        }
        int childCount = getChildCount();
        int i6 = i4 - i2;
        int dividerWidth = getDividerWidth();
        int i7 = i3 - i;
        int paddingRight = (i7 - getPaddingRight()) - getPaddingLeft();
        boolean zA = zy.a(this);
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        while (true) {
            i5 = i6 / 2;
            if (i8 >= childCount) {
                break;
            }
            View childAt = getChildAt(i8);
            if (childAt.getVisibility() != 8) {
                pv pvVar = (pv) childAt.getLayoutParams();
                if (pvVar.a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (i(i8)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zA) {
                        paddingLeft = getPaddingLeft() + pvVar.leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - pvVar.rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i11 = i5 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i11, width, measuredHeight + i11);
                    paddingRight -= measuredWidth;
                    i9 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + pvVar.leftMargin) + pvVar.rightMargin;
                    i(i8);
                    i10++;
                }
            }
            i8++;
        }
        if (childCount == 1) {
            if (i9 == 0) {
                View childAt2 = getChildAt(0);
                int measuredWidth2 = childAt2.getMeasuredWidth();
                int measuredHeight2 = childAt2.getMeasuredHeight();
                int i12 = i5 - (measuredHeight2 / 2);
                int i13 = (i7 / 2) - (measuredWidth2 / 2);
                childAt2.layout(i13, i12, measuredWidth2 + i13, measuredHeight2 + i12);
                return;
            }
            childCount = 1;
        }
        int i14 = i10 - (i9 ^ 1);
        int iMax = Math.max(0, i14 > 0 ? paddingRight / i14 : 0);
        if (zA) {
            int width2 = getWidth() - getPaddingRight();
            for (int i15 = 0; i15 < childCount; i15++) {
                View childAt3 = getChildAt(i15);
                pv pvVar2 = (pv) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !pvVar2.a) {
                    int i16 = width2 - pvVar2.rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i17 = i5 - (measuredHeight3 / 2);
                    childAt3.layout(i16 - measuredWidth3, i17, i16, measuredHeight3 + i17);
                    width2 = i16 - ((measuredWidth3 + pvVar2.leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i18 = 0; i18 < childCount; i18++) {
            View childAt4 = getChildAt(i18);
            pv pvVar3 = (pv) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !pvVar3.a) {
                int i19 = paddingLeft2 + pvVar3.leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i20 = i5 - (measuredHeight4 / 2);
                childAt4.layout(i19, i20, i19 + measuredWidth4, measuredHeight4 + i20);
                paddingLeft2 = i19 + measuredWidth4 + pvVar3.rightMargin + iMax;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015d  */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v46 */
    @Override // defpackage.ue, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onMeasure(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        long j;
        int i5;
        int i6;
        boolean z2;
        boolean z3;
        ?? r3;
        boolean z4;
        int i7;
        int i8;
        int i9;
        boolean z5;
        int i10;
        oc ocVar;
        boolean z6 = this.i;
        boolean z7 = View.MeasureSpec.getMode(i) == 1073741824;
        this.i = z7;
        if (z6 != z7) {
            this.j = 0;
        }
        int size = View.MeasureSpec.getSize(i);
        if (this.i && (ocVar = this.a) != null && size != this.j) {
            this.j = size;
            ocVar.l(true);
        }
        int childCount = getChildCount();
        if (!this.i || childCount <= 0) {
            for (int i11 = 0; i11 < childCount; i11++) {
                pv pvVar = (pv) getChildAt(i11).getLayoutParams();
                pvVar.rightMargin = 0;
                pvVar.leftMargin = 0;
            }
            super.onMeasure(i, i2);
            return;
        }
        int mode = View.MeasureSpec.getMode(i2);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(i2);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = getChildMeasureSpec(i2, paddingTop, -2);
        int i12 = size2 - paddingLeft;
        int i13 = this.k;
        int i14 = i12 / i13;
        int i15 = i12 % i13;
        if (i14 == 0) {
            setMeasuredDimension(i12, 0);
            return;
        }
        int i16 = i13 + (i15 / i14);
        int childCount2 = getChildCount();
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        boolean z8 = false;
        int iMax = 0;
        int iMax2 = 0;
        long j2 = 0;
        while (i19 < childCount2) {
            View childAt = getChildAt(i19);
            if (childAt.getVisibility() == 8) {
                i7 = size3;
                i8 = i16;
                i9 = paddingTop;
            } else {
                boolean z9 = childAt instanceof ActionMenuItemView;
                i17++;
                if (z9) {
                    int i20 = this.l;
                    z3 = z9;
                    r3 = 0;
                    childAt.setPadding(i20, 0, i20, 0);
                    z4 = true;
                } else {
                    z3 = z9;
                    r3 = 0;
                    z4 = false;
                }
                boolean z10 = z4;
                pv pvVar2 = (pv) childAt.getLayoutParams();
                pvVar2.f = r3;
                pvVar2.c = r3;
                pvVar2.b = r3;
                pvVar2.d = r3;
                pvVar2.leftMargin = r3;
                pvVar2.rightMargin = r3;
                pvVar2.e = z10 && ((ActionMenuItemView) childAt).b();
                i7 = size3;
                int i21 = true != pvVar2.a ? i14 : 1;
                pv pvVar3 = (pv) childAt.getLayoutParams();
                i8 = i16;
                i9 = paddingTop;
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(childMeasureSpec) - paddingTop, View.MeasureSpec.getMode(childMeasureSpec));
                ActionMenuItemView actionMenuItemView = z3 ? (ActionMenuItemView) childAt : null;
                boolean z11 = actionMenuItemView != null && actionMenuItemView.b();
                if (i21 > 0) {
                    z5 = z11;
                    if (!z11 || i21 >= 2) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i21 * i8, Integer.MIN_VALUE), iMakeMeasureSpec);
                        int measuredWidth = childAt.getMeasuredWidth();
                        i10 = measuredWidth / i8;
                        if (measuredWidth % i8 != 0) {
                            i10++;
                        }
                        if (z5 && i10 < 2) {
                            i10 = 2;
                        }
                    }
                    pvVar3.d = pvVar3.a && z5;
                    pvVar3.b = i10;
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i10 * i8, 1073741824), iMakeMeasureSpec);
                    iMax = Math.max(iMax, i10);
                    if (pvVar2.d) {
                        i18++;
                    }
                    z8 |= pvVar2.a;
                    i14 -= i10;
                    iMax2 = Math.max(iMax2, childAt.getMeasuredHeight());
                    if (i10 != 1) {
                        j2 |= 1 << i19;
                    }
                } else {
                    z5 = z11;
                }
                i10 = 0;
                if (pvVar3.a) {
                    pvVar3.d = pvVar3.a && z5;
                    pvVar3.b = i10;
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i10 * i8, 1073741824), iMakeMeasureSpec);
                    iMax = Math.max(iMax, i10);
                    if (pvVar2.d) {
                    }
                    z8 |= pvVar2.a;
                    i14 -= i10;
                    iMax2 = Math.max(iMax2, childAt.getMeasuredHeight());
                    if (i10 != 1) {
                    }
                }
            }
            i19++;
            size3 = i7;
            paddingTop = i9;
            i16 = i8;
        }
        int i22 = size3;
        int i23 = i16;
        int i24 = iMax;
        int i25 = iMax2;
        if (z8 && i17 == 2) {
            z = true;
            i17 = 2;
        } else {
            z = false;
        }
        boolean z12 = false;
        while (i18 > 0 && i14 > 0) {
            int i26 = Alert.DURATION_SHOW_INDEFINITELY;
            long j3 = 0;
            int i27 = 0;
            int i28 = 0;
            j = 1;
            while (i28 < childCount2) {
                int i29 = i25;
                pv pvVar4 = (pv) getChildAt(i28).getLayoutParams();
                boolean z13 = z;
                if (pvVar4.d) {
                    int i30 = pvVar4.b;
                    if (i30 < i26) {
                        j3 = 1 << i28;
                        i26 = i30;
                        i27 = 1;
                    } else if (i30 == i26) {
                        j3 |= 1 << i28;
                        i27++;
                    }
                }
                i28++;
                z = z13;
                i25 = i29;
            }
            i3 = i25;
            boolean z14 = z;
            j2 |= j3;
            if (i27 > i14) {
                i4 = 1;
                break;
            }
            int i31 = i26 + 1;
            for (int i32 = 0; i32 < childCount2; i32++) {
                View childAt2 = getChildAt(i32);
                pv pvVar5 = (pv) childAt2.getLayoutParams();
                long j4 = 1 << i32;
                if ((j3 & j4) != 0) {
                    if (!z14 || !pvVar5.e) {
                        z2 = true;
                    } else if (i14 == 1) {
                        int i33 = this.l;
                        z2 = true;
                        childAt2.setPadding(i33 + i23, 0, i33, 0);
                        i14 = 1;
                    } else {
                        z2 = true;
                    }
                    pvVar5.b++;
                    pvVar5.f = z2;
                    i14--;
                } else if (pvVar5.b == i31) {
                    j2 |= j4;
                }
            }
            z12 = true;
            z = z14;
            i25 = i3;
        }
        i3 = i25;
        i4 = 1;
        j = 1;
        if (z8 || i17 != i4) {
            i5 = i17;
            i6 = 0;
        } else {
            i6 = i4;
            i5 = i6;
        }
        if (i14 > 0 && j2 != 0 && (i14 < i5 - 1 || i6 != 0 || i24 > i4)) {
            float fBitCount = Long.bitCount(j2);
            if (i6 == 0) {
                int i34 = childCount2 - 1;
                if ((j2 & j) != 0 && !((pv) getChildAt(0).getLayoutParams()).e) {
                    fBitCount -= 0.5f;
                }
                if ((j2 & (1 << i34)) != 0 && !((pv) getChildAt(i34).getLayoutParams()).e) {
                    fBitCount -= 0.5f;
                }
            }
            int i35 = fBitCount > 0.0f ? (int) ((i14 * i23) / fBitCount) : 0;
            int i36 = 0;
            while (i36 < childCount2) {
                if ((j2 & (1 << i36)) != 0) {
                    View childAt3 = getChildAt(i36);
                    pv pvVar6 = (pv) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        pvVar6.c = i35;
                        pvVar6.f = true;
                        if (i36 == 0) {
                            if (!pvVar6.e) {
                                pvVar6.leftMargin = (-i35) / 2;
                            }
                            i36 = 0;
                        }
                    } else if (pvVar6.a) {
                        pvVar6.c = i35;
                        pvVar6.f = true;
                        pvVar6.rightMargin = (-i35) / 2;
                    } else {
                        int i37 = childCount2 - 1;
                        if (i36 != 0) {
                            pvVar6.leftMargin = i35 / 2;
                        }
                        if (i36 != i37) {
                            pvVar6.rightMargin = i35 / 2;
                        }
                    }
                    z12 = true;
                }
                i36++;
            }
        }
        if (z12) {
            for (int i38 = 0; i38 < childCount2; i38++) {
                View childAt4 = getChildAt(i38);
                pv pvVar7 = (pv) childAt4.getLayoutParams();
                if (pvVar7.f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((pvVar7.b * i23) + pvVar7.c, 1073741824), childMeasureSpec);
                }
            }
        }
        setMeasuredDimension(i12, mode == 1073741824 ? i22 : i3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ActionMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f = context.getResources().getDisplayMetrics().density;
        this.k = (int) (56.0f * f);
        this.l = (int) (f * 4.0f);
        this.f = context;
        this.g = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // defpackage.ue, android.view.ViewGroup
    protected final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return k();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.ue, android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ud generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return l(layoutParams);
    }

    @Override // defpackage.ue, android.view.ViewGroup
    protected final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return l(layoutParams);
    }
}
