package androidx.coordinatorlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.google.android.apps.messaging.R;
import defpackage.a;
import defpackage.cvw;
import defpackage.ktv;
import defpackage.ktw;
import defpackage.ktx;
import defpackage.kty;
import defpackage.ktz;
import defpackage.kua;
import defpackage.kub;
import defpackage.kuc;
import defpackage.kue;
import defpackage.kuf;
import defpackage.kug;
import defpackage.kuh;
import defpackage.lcd;
import defpackage.lcf;
import defpackage.ldk;
import defpackage.ldl;
import defpackage.ldm;
import defpackage.ldn;
import defpackage.lel;
import defpackage.len;
import defpackage.ley;
import defpackage.lgt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public class CoordinatorLayout extends ViewGroup implements ldk, ldl {
    public static final String a;
    public static final Class[] b;
    public static final ThreadLocal c;
    static final Comparator d;
    public static final /* synthetic */ int i = 0;
    private static final lcd j;
    public final kug e;
    public lgt f;
    public boolean g;
    public ViewGroup.OnHierarchyChangeListener h;
    private final List k;
    private final List l;
    private final int[] m;
    private final int[] n;
    private final int[] o;
    private boolean p;
    private boolean q;
    private int[] r;
    private View s;
    private View t;
    private kuc u;
    private boolean v;
    private Drawable w;
    private ldn x;
    private final ldm y;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        Package r0 = CoordinatorLayout.class.getPackage();
        a = r0 != null ? r0.getName() : null;
        d = new kuf();
        b = new Class[]{Context.class, AttributeSet.class};
        c = new ThreadLocal();
        j = new lcf(12);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CoordinatorLayout(Context context) {
        this(context, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean A(int i2) {
        View view;
        View focusedChild = this;
        while (true) {
            if (focusedChild == null) {
                view = null;
                break;
            }
            if (focusedChild.isFocused()) {
                view = focusedChild;
                break;
            }
            focusedChild = focusedChild instanceof ViewGroup ? ((ViewGroup) focusedChild).getFocusedChild() : null;
        }
        t(this, view, 2, 1);
        int[] iArr = this.o;
        d(view, 0, i2, iArr, 1);
        int i3 = iArr[1];
        iArr[0] = 0;
        iArr[1] = 0;
        f(view, 0, i3, 0, i2, 1, iArr);
        h(view, 1);
        return iArr[1] > 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean B(kty ktyVar, View view, MotionEvent motionEvent, int i2) {
        return i2 != 0 ? ktyVar.j(this, view, motionEvent) : ktyVar.f(this, view, motionEvent);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean C(MotionEvent motionEvent, int i2) {
        int actionMasked = motionEvent.getActionMasked();
        List list = this.l;
        list.clear();
        boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
        int childCount = getChildCount();
        for (int i3 = childCount - 1; i3 >= 0; i3--) {
            list.add(getChildAt(zIsChildrenDrawingOrderEnabled ? getChildDrawingOrder(childCount, i3) : i3));
        }
        Comparator comparator = d;
        if (comparator != null) {
            Collections.sort(list, comparator);
        }
        int size = list.size();
        MotionEvent motionEventE = null;
        boolean zB = false;
        for (int i4 = 0; i4 < size; i4++) {
            View view = (View) list.get(i4);
            kub kubVar = (kub) view.getLayoutParams();
            kty ktyVar = kubVar.a;
            if (!zB || actionMasked == 0) {
                if (!zB && ktyVar != null && (zB = B(ktyVar, view, motionEvent, i2))) {
                    this.s = view;
                    if (actionMasked != 3 && actionMasked != 1) {
                        for (int i5 = 0; i5 < i4; i5++) {
                            View view2 = (View) list.get(i5);
                            kty ktyVar2 = ((kub) view2.getLayoutParams()).a;
                            if (ktyVar2 != null) {
                                if (motionEventE == null) {
                                    motionEventE = E(motionEvent);
                                }
                                B(ktyVar2, view2, motionEventE, i2);
                            }
                        }
                    }
                }
                if (kubVar.a == null) {
                    kubVar.m = false;
                }
                boolean z = kubVar.m;
            } else if (ktyVar != null) {
                if (motionEventE == null) {
                    motionEventE = E(motionEvent);
                }
                B(ktyVar, view, motionEventE, i2);
            }
        }
        list.clear();
        if (motionEventE != null) {
            motionEventE.recycle();
        }
        return zB;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void D(int i2, Rect rect, Rect rect2, kub kubVar, int i3, int i4) {
        int i5 = kubVar.c;
        if (i5 == 0) {
            i5 = 17;
        }
        int absoluteGravity = Gravity.getAbsoluteGravity(i5, i2);
        int i6 = absoluteGravity & 7;
        int i7 = absoluteGravity & 112;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(s(kubVar.d), i2);
        int i8 = absoluteGravity2 & 7;
        int i9 = absoluteGravity2 & 112;
        int iWidth = i8 != 1 ? i8 != 5 ? rect.left : rect.right : rect.left + (rect.width() / 2);
        int iHeight = i9 != 16 ? i9 != 80 ? rect.top : rect.bottom : rect.top + (rect.height() / 2);
        if (i6 == 1) {
            iWidth -= i3 / 2;
        } else if (i6 != 5) {
            iWidth -= i3;
        }
        if (i7 == 16) {
            iHeight -= i4 / 2;
        } else if (i7 != 80) {
            iHeight -= i4;
        }
        rect2.set(iWidth, iHeight, i3 + iWidth, i4 + iHeight);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final MotionEvent E(MotionEvent motionEvent) {
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.setAction(3);
        return motionEventObtain;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void F(View view, int i2) {
        kub kubVar = (kub) view.getLayoutParams();
        int i3 = kubVar.i;
        if (i3 != i2) {
            int[] iArr = ley.a;
            view.offsetLeftAndRight(i2 - i3);
            kubVar.i = i2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void G(View view, int i2) {
        kub kubVar = (kub) view.getLayoutParams();
        int i3 = kubVar.j;
        if (i3 != i2) {
            int[] iArr = ley.a;
            view.offsetTopAndBottom(i2 - i3);
            kubVar.j = i2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: android.view.View */
    /* JADX WARN: Multi-variable type inference failed */
    static final kub l(View view) {
        kub kubVar = (kub) view.getLayoutParams();
        if (!kubVar.b) {
            if (view instanceof ktx) {
                kty ktyVarA = ((ktx) view).a();
                if (ktyVarA == null) {
                    Log.e("CoordinatorLayout", "Attached behavior class is null");
                }
                kubVar.b(ktyVarA);
                kubVar.b = true;
                return kubVar;
            }
            ktz ktzVar = null;
            for (Class<?> superclass = view.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                ktzVar = (ktz) superclass.getAnnotation(ktz.class);
                if (ktzVar != null) {
                    break;
                }
            }
            if (ktzVar != null) {
                try {
                    kubVar.b((kty) ktzVar.a().getDeclaredConstructor(null).newInstance(null));
                } catch (Exception e) {
                    Log.e("CoordinatorLayout", "Default behavior class " + ktzVar.a().getName() + " could not be instantiated. Did you forget a default constructor?", e);
                }
            }
            kubVar.b = true;
        }
        return kubVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int n() {
        return p() - getHeight();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int o() {
        return -p();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int p() {
        int height = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            kub kubVar = (kub) childAt.getLayoutParams();
            height += childAt.getHeight() + kubVar.topMargin + kubVar.bottomMargin;
        }
        return height;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int q(int i2) {
        int[] iArr = this.r;
        if (iArr != null) {
            if (i2 >= 0 && i2 < iArr.length) {
                return iArr[i2];
            }
            Log.e("CoordinatorLayout", a.y(this, i2, "Keyline index ", " out of range for "));
            return 0;
        }
        Log.e("CoordinatorLayout", "No keylines defined for " + this + " - attempted index lookup " + i2);
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int r() {
        return (int) (getHeight() * 0.2f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int s(int i2) {
        if ((i2 & 7) == 0) {
            i2 |= 8388611;
        }
        return (i2 & 112) == 0 ? i2 | 48 : i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static int u(int i2) {
        if (i2 == 0) {
            return 8388661;
        }
        return i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Rect v() {
        Rect rect = (Rect) j.a();
        return rect == null ? new Rect() : rect;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void w(kub kubVar, Rect rect, int i2, int i3) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(getPaddingLeft() + kubVar.leftMargin, Math.min(rect.left, ((width - getPaddingRight()) - i2) - kubVar.rightMargin));
        int iMax2 = Math.max(getPaddingTop() + kubVar.topMargin, Math.min(rect.top, ((height - getPaddingBottom()) - i3) - kubVar.bottomMargin));
        rect.set(iMax, iMax2, i2 + iMax, i3 + iMax2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void x(Rect rect) {
        rect.setEmpty();
        j.b(rect);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void y() {
        View view = this.s;
        if (view != null) {
            kty ktyVar = ((kub) view.getLayoutParams()).a;
            if (ktyVar != null) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                ktyVar.j(this, this.s, motionEventObtain);
                motionEventObtain.recycle();
            }
            this.s = null;
        }
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            ((kub) getChildAt(i2).getLayoutParams()).m = false;
        }
        this.p = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void z() {
        int[] iArr = ley.a;
        if (!getFitsSystemWindows()) {
            len.k(this, null);
            return;
        }
        if (this.x == null) {
            this.x = new ktw(this);
        }
        len.k(this, this.x);
        setSystemUiVisibility(1280);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final List a(View view) {
        cvw cvwVar = this.e.b;
        int i2 = cvwVar.d;
        ArrayList arrayList = null;
        for (int i3 = 0; i3 < i2; i3++) {
            ArrayList arrayList2 = (ArrayList) cvwVar.g(i3);
            if (arrayList2 != null && arrayList2.contains(view)) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add(cvwVar.d(i3));
            }
        }
        return arrayList == null ? Collections.EMPTY_LIST : arrayList;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(View view) {
        ArrayList arrayListA = this.e.a(view);
        if (arrayListA == null || arrayListA.isEmpty()) {
            return;
        }
        for (int i2 = 0; i2 < arrayListA.size(); i2++) {
            View view2 = (View) arrayListA.get(i2);
            kty ktyVar = ((kub) view2.getLayoutParams()).a;
            if (ktyVar != null) {
                ktyVar.l(this, view2, view);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void c(View view, boolean z, Rect rect) {
        if (view.isLayoutRequested() || view.getVisibility() == 8) {
            rect.setEmpty();
        } else if (z) {
            kuh.a(this, view, rect);
        } else {
            rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    protected final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof kub) && super.checkLayoutParams(layoutParams);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ldk
    public final void d(View view, int i2, int i3, int[] iArr, int i4) {
        kty ktyVar;
        int childCount = getChildCount();
        boolean z = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                kub kubVar = (kub) childAt.getLayoutParams();
                if (kubVar.d(i4) && (ktyVar = kubVar.a) != null) {
                    int[] iArr2 = this.m;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    ktyVar.c(this, childAt, view, i2, i3, iArr2, i4);
                    iMax = i2 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i3 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iMax;
        iArr[1] = iMax2;
        if (z) {
            i(1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean zDispatchKeyEvent = super.dispatchKeyEvent(keyEvent);
        if (!zDispatchKeyEvent && keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 19) {
                return keyEvent.isAltPressed() ? A(-getHeight()) : A(-r());
            }
            if (keyCode == 20) {
                return keyEvent.isAltPressed() ? A(getHeight()) : A(r());
            }
            if (keyCode == 62) {
                return keyEvent.isShiftPressed() ? A(o()) : A(n());
            }
            if (keyCode == 92) {
                return A(-getHeight());
            }
            if (keyCode == 93) {
                return A(getHeight());
            }
            if (keyCode == 122) {
                return A(o());
            }
            if (keyCode == 123) {
                return A(n());
            }
        }
        return zDispatchKeyEvent;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    protected final boolean drawChild(Canvas canvas, View view, long j2) {
        kty ktyVar = ((kub) view.getLayoutParams()).a;
        return super.drawChild(canvas, view, j2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    protected final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.w;
        if (drawable != null && drawable.isStateful() && drawable.setState(drawableState)) {
            invalidate();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ldk
    public final void e(View view, int i2, int i3, int i4, int i5, int i6) {
        f(view, i2, i3, i4, i5, 0, this.n);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ldl
    public final void f(View view, int i2, int i3, int i4, int i5, int i6, int[] iArr) {
        kty ktyVar;
        int childCount = getChildCount();
        boolean z = false;
        int iMax = 0;
        int iMax2 = 0;
        for (int i7 = 0; i7 < childCount; i7++) {
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                kub kubVar = (kub) childAt.getLayoutParams();
                if (kubVar.d(i6) && (ktyVar = kubVar.a) != null) {
                    int[] iArr2 = this.m;
                    iArr2[0] = 0;
                    iArr2[1] = 0;
                    ktyVar.d(this, childAt, view, i2, i3, i4, i5, i6, iArr2);
                    iMax = i4 > 0 ? Math.max(iMax, iArr2[0]) : Math.min(iMax, iArr2[0]);
                    iMax2 = i5 > 0 ? Math.max(iMax2, iArr2[1]) : Math.min(iMax2, iArr2[1]);
                    z = true;
                }
            }
        }
        iArr[0] = iArr[0] + iMax;
        iArr[1] = iArr[1] + iMax2;
        if (z) {
            i(1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ldk
    public final void g(View view, View view2, int i2, int i3) {
        this.y.b(i2, i3);
        this.t = view2;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            kub kubVar = (kub) getChildAt(i4).getLayoutParams();
            if (kubVar.d(i3)) {
                kty ktyVar = kubVar.a;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    protected final /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new kub(-2, -2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new kub(getContext(), attributeSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final int getNestedScrollAxes() {
        return this.y.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final int getSuggestedMinimumHeight() {
        return Math.max(super.getSuggestedMinimumHeight(), getPaddingTop() + getPaddingBottom());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final int getSuggestedMinimumWidth() {
        return Math.max(super.getSuggestedMinimumWidth(), getPaddingLeft() + getPaddingRight());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ldk
    public final void h(View view, int i2) {
        this.y.c(i2);
        int childCount = getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            kub kubVar = (kub) childAt.getLayoutParams();
            if (kubVar.d(i2)) {
                kty ktyVar = kubVar.a;
                if (ktyVar != null) {
                    ktyVar.e(this, childAt, view, i2);
                }
                kubVar.c(i2, false);
                kubVar.a();
            }
        }
        this.t = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0244  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i(int i2) {
        int i3;
        boolean z;
        boolean z2;
        CoordinatorLayout coordinatorLayout;
        boolean z3;
        boolean z4;
        int width;
        int i4;
        int height;
        int i5;
        kub kubVar;
        int i6;
        int i7;
        kty ktyVar;
        CoordinatorLayout coordinatorLayout2 = this;
        int layoutDirection = coordinatorLayout2.getLayoutDirection();
        List list = coordinatorLayout2.k;
        int size = list.size();
        Rect rectV = v();
        Rect rectV2 = v();
        Rect rectV3 = v();
        int i8 = 0;
        while (i8 < size) {
            View view = (View) list.get(i8);
            kub kubVar2 = (kub) view.getLayoutParams();
            if (i2 == 0 && view.getVisibility() == 8) {
                coordinatorLayout = coordinatorLayout2;
                i3 = i8;
            } else {
                int i9 = 0;
                while (i9 < i8) {
                    if (kubVar2.l == ((View) list.get(i9))) {
                        kub kubVar3 = (kub) view.getLayoutParams();
                        if (kubVar3.k != null) {
                            kub kubVar4 = kubVar2;
                            Rect rectV4 = v();
                            Rect rectV5 = v();
                            i6 = i9;
                            Rect rectV6 = v();
                            kuh.a(coordinatorLayout2, kubVar3.k, rectV4);
                            coordinatorLayout2.c(view, false, rectV5);
                            int measuredWidth = view.getMeasuredWidth();
                            int measuredHeight = view.getMeasuredHeight();
                            i7 = i8;
                            kubVar = kubVar4;
                            D(layoutDirection, rectV4, rectV6, kubVar3, measuredWidth, measuredHeight);
                            boolean z5 = (rectV6.left == rectV5.left && rectV6.top == rectV5.top) ? false : true;
                            coordinatorLayout2.w(kubVar3, rectV6, measuredWidth, measuredHeight);
                            int i10 = rectV6.left - rectV5.left;
                            int i11 = rectV6.top - rectV5.top;
                            if (i10 != 0) {
                                int[] iArr = ley.a;
                                view.offsetLeftAndRight(i10);
                            }
                            if (i11 != 0) {
                                int[] iArr2 = ley.a;
                                view.offsetTopAndBottom(i11);
                            }
                            if (z5 && (ktyVar = kubVar3.a) != null) {
                                ktyVar.l(coordinatorLayout2, view, kubVar3.k);
                            }
                            x(rectV4);
                            x(rectV5);
                            x(rectV6);
                        } else {
                            kubVar = kubVar2;
                            i6 = i9;
                            i7 = i8;
                        }
                    }
                    i9 = i6 + 1;
                    i8 = i7;
                    kubVar2 = kubVar;
                }
                kub kubVar5 = kubVar2;
                i3 = i8;
                coordinatorLayout2.c(view, true, rectV2);
                if (kubVar5.g != 0 && !rectV2.isEmpty()) {
                    int absoluteGravity = Gravity.getAbsoluteGravity(kubVar5.g, layoutDirection);
                    int i12 = absoluteGravity & 112;
                    if (i12 == 48) {
                        rectV.top = Math.max(rectV.top, rectV2.bottom);
                    } else if (i12 == 80) {
                        rectV.bottom = Math.max(rectV.bottom, coordinatorLayout2.getHeight() - rectV2.top);
                    }
                    int i13 = absoluteGravity & 7;
                    if (i13 == 3) {
                        rectV.left = Math.max(rectV.left, rectV2.right);
                    } else if (i13 == 5) {
                        rectV.right = Math.max(rectV.right, coordinatorLayout2.getWidth() - rectV2.left);
                    }
                }
                if (kubVar5.h == 0 || view.getVisibility() != 0 || !view.isLaidOut() || view.getWidth() <= 0 || view.getHeight() <= 0) {
                    z = false;
                    if (i2 == 2) {
                        rectV3.set(((kub) view.getLayoutParams()).p);
                        if (!rectV3.equals(rectV2)) {
                            ((kub) view.getLayoutParams()).p.set(rectV2);
                            for (int i14 = i3 + 1; i14 < size; i14++) {
                                View view2 = (View) list.get(i14);
                                kub kubVar6 = (kub) view2.getLayoutParams();
                                kty ktyVar2 = kubVar6.a;
                                if (ktyVar2 != null && ktyVar2.k(view2, view)) {
                                    if (i2 == 0 && kubVar6.o) {
                                        kubVar6.a();
                                    } else {
                                        if (i2 != 2) {
                                            ktyVar2.l(this, view2, view);
                                            z2 = z;
                                        } else {
                                            ktyVar2.m(this, view);
                                            z2 = true;
                                        }
                                        if (i2 == 1) {
                                            kubVar6.o = z2;
                                        }
                                    }
                                }
                            }
                        }
                        coordinatorLayout = this;
                    } else {
                        while (i14 < size) {
                        }
                        coordinatorLayout = this;
                    }
                } else {
                    kub kubVar7 = (kub) view.getLayoutParams();
                    kty ktyVar3 = kubVar7.a;
                    Rect rectV7 = v();
                    Rect rectV8 = v();
                    rectV8.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
                    if (ktyVar3 == null || !ktyVar3.s(view, rectV7)) {
                        rectV7.set(rectV8);
                    } else if (!rectV8.contains(rectV7)) {
                        throw new IllegalArgumentException("Rect should be within the child's bounds. Rect:" + rectV7.toShortString() + " | Bounds:" + rectV8.toShortString());
                    }
                    x(rectV8);
                    if (rectV7.isEmpty()) {
                        x(rectV7);
                        z = false;
                        if (i2 == 2) {
                        }
                    } else {
                        int absoluteGravity2 = Gravity.getAbsoluteGravity(kubVar7.h, layoutDirection);
                        if ((absoluteGravity2 & 48) != 48 || (i5 = (rectV7.top - kubVar7.topMargin) - kubVar7.j) >= rectV.top) {
                            z3 = false;
                        } else {
                            G(view, rectV.top - i5);
                            z3 = true;
                        }
                        if ((absoluteGravity2 & 80) == 80 && (height = ((getHeight() - rectV7.bottom) - kubVar7.bottomMargin) + kubVar7.j) < rectV.bottom) {
                            G(view, height - rectV.bottom);
                        } else if (!z3) {
                            G(view, 0);
                        }
                        if ((absoluteGravity2 & 3) != 3 || (i4 = (rectV7.left - kubVar7.leftMargin) - kubVar7.i) >= rectV.left) {
                            z4 = false;
                        } else {
                            F(view, rectV.left - i4);
                            z4 = true;
                        }
                        if ((absoluteGravity2 & 5) != 5 || (width = ((getWidth() - rectV7.right) - kubVar7.rightMargin) + kubVar7.i) >= rectV.right) {
                            if (!z4) {
                                z = false;
                                F(view, 0);
                            }
                            x(rectV7);
                            if (i2 == 2) {
                            }
                        } else {
                            F(view, width - rectV.right);
                        }
                        z = false;
                        x(rectV7);
                        if (i2 == 2) {
                        }
                    }
                }
            }
            i8 = i3 + 1;
            coordinatorLayout2 = coordinatorLayout;
        }
        x(rectV);
        x(rectV2);
        x(rectV3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(View view, int i2) {
        Rect rectV;
        Rect rectV2;
        kub kubVar = (kub) view.getLayoutParams();
        View view2 = kubVar.k;
        if (view2 == null && kubVar.f != -1) {
            throw new IllegalStateException("An anchor may not be changed after CoordinatorLayout measurement begins before layout is complete.");
        }
        if (view2 != null) {
            rectV = v();
            rectV2 = v();
            try {
                kuh.a(this, view2, rectV);
                kub kubVar2 = (kub) view.getLayoutParams();
                int measuredWidth = view.getMeasuredWidth();
                int measuredHeight = view.getMeasuredHeight();
                D(i2, rectV, rectV2, kubVar2, measuredWidth, measuredHeight);
                w(kubVar2, rectV2, measuredWidth, measuredHeight);
                view.layout(rectV2.left, rectV2.top, rectV2.right, rectV2.bottom);
                return;
            } finally {
                x(rectV);
                x(rectV2);
            }
        }
        int i3 = kubVar.e;
        if (i3 < 0) {
            kub kubVar3 = (kub) view.getLayoutParams();
            rectV = v();
            rectV.set(getPaddingLeft() + kubVar3.leftMargin, getPaddingTop() + kubVar3.topMargin, (getWidth() - getPaddingRight()) - kubVar3.rightMargin, (getHeight() - getPaddingBottom()) - kubVar3.bottomMargin);
            if (this.f != null) {
                int[] iArr = ley.a;
                if (getFitsSystemWindows() && !view.getFitsSystemWindows()) {
                    rectV.left += this.f.b();
                    rectV.top += this.f.d();
                    rectV.right -= this.f.c();
                    rectV.bottom -= this.f.a();
                }
            }
            rectV2 = v();
            Gravity.apply(s(kubVar3.c), view.getMeasuredWidth(), view.getMeasuredHeight(), rectV, rectV2, i2);
            view.layout(rectV2.left, rectV2.top, rectV2.right, rectV2.bottom);
            return;
        }
        kub kubVar4 = (kub) view.getLayoutParams();
        int absoluteGravity = Gravity.getAbsoluteGravity(u(kubVar4.c), i2);
        int i4 = absoluteGravity & 7;
        int i5 = absoluteGravity & 112;
        int width = getWidth();
        int height = getHeight();
        int measuredWidth2 = view.getMeasuredWidth();
        int measuredHeight2 = view.getMeasuredHeight();
        if (i2 == 1) {
            i3 = width - i3;
        }
        int iQ = q(i3) - measuredWidth2;
        if (i4 == 1) {
            iQ += measuredWidth2 / 2;
        } else if (i4 == 5) {
            iQ += measuredWidth2;
        }
        int i6 = i5 != 16 ? i5 != 80 ? 0 : measuredHeight2 : measuredHeight2 / 2;
        int iMax = Math.max(getPaddingLeft() + kubVar4.leftMargin, Math.min(iQ, ((width - getPaddingRight()) - measuredWidth2) - kubVar4.rightMargin));
        int iMax2 = Math.max(getPaddingTop() + kubVar4.topMargin, Math.min(i6, ((height - getPaddingBottom()) - measuredHeight2) - kubVar4.bottomMargin));
        view.layout(iMax, iMax2, measuredWidth2 + iMax, measuredHeight2 + iMax2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean k(View view, int i2, int i3) {
        Rect rectV = v();
        kuh.a(this, view, rectV);
        try {
            return rectV.contains(i2, i3);
        } finally {
            x(rectV);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void m(View view, int i2, int i3, int i4) {
        measureChildWithMargins(view, i2, i3, i4, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        y();
        if (this.v) {
            if (this.u == null) {
                this.u = new kuc(this);
            }
            getViewTreeObserver().addOnPreDrawListener(this.u);
        }
        if (this.f == null) {
            int[] iArr = ley.a;
            if (getFitsSystemWindows()) {
                lel.c(this);
            }
        }
        this.q = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        y();
        if (this.v && this.u != null) {
            getViewTreeObserver().removeOnPreDrawListener(this.u);
        }
        View view = this.t;
        if (view != null) {
            onStopNestedScroll(view);
        }
        this.q = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (!this.g || this.w == null) {
            return;
        }
        lgt lgtVar = this.f;
        int iD = lgtVar != null ? lgtVar.d() : 0;
        if (iD > 0) {
            this.w.setBounds(0, 0, getWidth(), iD);
            this.w.draw(canvas);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            y();
            actionMasked = 0;
        }
        boolean zC = C(motionEvent, 0);
        if (actionMasked != 1 && actionMasked != 3) {
            return zC;
        }
        this.s = null;
        y();
        return zC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        kty ktyVar;
        int layoutDirection = getLayoutDirection();
        List list = this.k;
        int size = list.size();
        for (int i6 = 0; i6 < size; i6++) {
            View view = (View) list.get(i6);
            if (view.getVisibility() != 8 && ((ktyVar = ((kub) view.getLayoutParams()).a) == null || !ktyVar.g(this, view, layoutDirection))) {
                j(view, layoutDirection);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00bd  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onMeasure(int i2, int i3) {
        boolean z;
        boolean z2;
        int i4;
        int i5;
        List list;
        int i6;
        boolean z3;
        int i7;
        int i8;
        int iMax;
        int iMakeMeasureSpec;
        int iMakeMeasureSpec2;
        boolean z4;
        View view;
        View childAt;
        int layoutDirection;
        int absoluteGravity;
        kty ktyVar;
        List list2 = this.k;
        list2.clear();
        kug kugVar = this.e;
        cvw cvwVar = kugVar.b;
        int i9 = cvwVar.d;
        for (int i10 = 0; i10 < i9; i10++) {
            ArrayList arrayList = (ArrayList) cvwVar.g(i10);
            if (arrayList != null) {
                arrayList.clear();
                kugVar.a.b(arrayList);
            }
        }
        cvwVar.clear();
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt2 = getChildAt(i11);
            kub kubVarL = l(childAt2);
            if (kubVarL.f == -1) {
                kubVarL.l = null;
                kubVarL.k = null;
            } else {
                View view2 = kubVarL.k;
                if (view2 == null || view2.getId() != kubVarL.f) {
                    kubVarL.k = findViewById(kubVarL.f);
                    view = kubVarL.k;
                    if (view != null) {
                        if (!isInEditMode()) {
                            throw new IllegalStateException("Could not find CoordinatorLayout descendant view with id " + getResources().getResourceName(kubVarL.f) + " to anchor view " + childAt2);
                        }
                        kubVarL.l = null;
                        kubVarL.k = null;
                    } else if (view != this) {
                        for (ViewParent parent = view.getParent(); parent != this && parent != null; parent = parent.getParent()) {
                            if (parent != childAt2) {
                                if (parent instanceof View) {
                                    view = parent;
                                }
                            } else {
                                if (!isInEditMode()) {
                                    throw new IllegalStateException("Anchor must not be a descendant of the anchored view");
                                }
                                kubVarL.l = null;
                                kubVarL.k = null;
                            }
                        }
                        kubVarL.l = view;
                    } else {
                        if (!isInEditMode()) {
                            throw new IllegalStateException("View can not be anchored to the the parent CoordinatorLayout");
                        }
                        kubVarL.l = null;
                        kubVarL.k = null;
                    }
                    View view3 = kubVarL.k;
                } else {
                    View view4 = kubVarL.k;
                    for (ViewParent parent2 = view4.getParent(); parent2 != this; parent2 = parent2.getParent()) {
                        if (parent2 == null || parent2 == childAt2) {
                            kubVarL.l = null;
                            kubVarL.k = null;
                            kubVarL.k = findViewById(kubVarL.f);
                            view = kubVarL.k;
                            if (view != null) {
                            }
                            View view32 = kubVarL.k;
                        } else {
                            if (parent2 instanceof View) {
                                view4 = parent2;
                            }
                        }
                    }
                    kubVarL.l = view4;
                    View view322 = kubVarL.k;
                }
            }
            kugVar.b(childAt2);
            for (int i12 = 0; i12 < childCount; i12++) {
                if (i12 != i11 && ((childAt = getChildAt(i12)) == kubVarL.l || (((absoluteGravity = Gravity.getAbsoluteGravity(((kub) childAt.getLayoutParams()).g, (layoutDirection = getLayoutDirection()))) != 0 && (Gravity.getAbsoluteGravity(kubVarL.h, layoutDirection) & absoluteGravity) == absoluteGravity) || ((ktyVar = kubVarL.a) != null && ktyVar.k(childAt2, childAt))))) {
                    if (!cvwVar.containsKey(childAt)) {
                        kugVar.b(childAt);
                    }
                    if (!cvwVar.containsKey(childAt) || !cvwVar.containsKey(childAt2)) {
                        throw new IllegalArgumentException("All nodes must be present in the graph before being added as an edge");
                    }
                    ArrayList arrayList2 = (ArrayList) cvwVar.get(childAt);
                    if (arrayList2 == null) {
                        arrayList2 = (ArrayList) kugVar.a.a();
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        cvwVar.put(childAt, arrayList2);
                    }
                    arrayList2.add(childAt2);
                }
            }
        }
        ArrayList arrayList3 = kugVar.c;
        arrayList3.clear();
        HashSet hashSet = kugVar.d;
        hashSet.clear();
        int i13 = cvwVar.d;
        for (int i14 = 0; i14 < i13; i14++) {
            kugVar.c(cvwVar.d(i14), arrayList3, hashSet);
        }
        list2.addAll(arrayList3);
        Collections.reverse(list2);
        int childCount2 = getChildCount();
        int i15 = 0;
        loop6: while (true) {
            if (i15 >= childCount2) {
                z = false;
                break;
            }
            View childAt3 = getChildAt(i15);
            int i16 = cvwVar.d;
            for (int i17 = 0; i17 < i16; i17++) {
                ArrayList arrayList4 = (ArrayList) cvwVar.g(i17);
                if (arrayList4 != null && arrayList4.contains(childAt3)) {
                    z = true;
                    break loop6;
                }
            }
            i15++;
        }
        if (z != this.v) {
            if (z) {
                if (this.q) {
                    if (this.u == null) {
                        this.u = new kuc(this);
                    }
                    getViewTreeObserver().addOnPreDrawListener(this.u);
                }
                this.v = true;
            } else {
                if (this.q && this.u != null) {
                    getViewTreeObserver().removeOnPreDrawListener(this.u);
                }
                this.v = false;
            }
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int layoutDirection2 = getLayoutDirection();
        boolean z5 = layoutDirection2 == 1;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        int i18 = paddingLeft + paddingRight;
        int i19 = paddingTop + paddingBottom;
        int suggestedMinimumWidth = getSuggestedMinimumWidth();
        int suggestedMinimumHeight = getSuggestedMinimumHeight();
        if (this.f != null) {
            int[] iArr = ley.a;
            z2 = getFitsSystemWindows();
        }
        int size3 = list2.size();
        int i20 = 0;
        int iCombineMeasuredStates = 0;
        while (i20 < size3) {
            View view5 = (View) list2.get(i20);
            if (view5.getVisibility() != 8) {
                kub kubVar = (kub) view5.getLayoutParams();
                int i21 = kubVar.e;
                if (i21 < 0 || mode == 0) {
                    i7 = suggestedMinimumWidth;
                    i8 = suggestedMinimumHeight;
                } else {
                    int iQ = q(i21);
                    i7 = suggestedMinimumWidth;
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(u(kubVar.c), layoutDirection2) & 7;
                    i8 = suggestedMinimumHeight;
                    if (absoluteGravity2 == 3) {
                        if (z5) {
                            absoluteGravity2 = 3;
                            z4 = true;
                        }
                        iMax = Math.max(0, (size - paddingRight) - iQ);
                        if (!z2) {
                            int[] iArr2 = ley.a;
                            if (view5.getFitsSystemWindows()) {
                                iMakeMeasureSpec = i2;
                                iMakeMeasureSpec2 = i3;
                            } else {
                                int iB = this.f.b() + this.f.c();
                                int iD = this.f.d() + this.f.a();
                                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size - iB, mode);
                                iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size2 - iD, mode2);
                            }
                            kty ktyVar2 = kubVar.a;
                            int i22 = i7;
                            list = list2;
                            int i23 = i8;
                            i6 = paddingLeft;
                            i5 = i20;
                            int i24 = iMax;
                            i4 = size3;
                            int i25 = iMakeMeasureSpec;
                            int i26 = iCombineMeasuredStates;
                            int i27 = iMakeMeasureSpec2;
                            z3 = false;
                            if (ktyVar2 == null || !ktyVar2.n(this, view5, i25, i24, i27)) {
                                m(view5, i25, i24, i27);
                            }
                            suggestedMinimumWidth = Math.max(i22, i18 + view5.getMeasuredWidth() + kubVar.leftMargin + kubVar.rightMargin);
                            int iMax2 = Math.max(i23, i19 + view5.getMeasuredHeight() + kubVar.topMargin + kubVar.bottomMargin);
                            iCombineMeasuredStates = View.combineMeasuredStates(i26, view5.getMeasuredState());
                            suggestedMinimumHeight = iMax2;
                        }
                    } else {
                        z4 = z5;
                    }
                    if (absoluteGravity2 == 5) {
                        if (!z4) {
                            absoluteGravity2 = 5;
                            z4 = false;
                        }
                        iMax = Math.max(0, (size - paddingRight) - iQ);
                        if (!z2) {
                        }
                    }
                    if ((absoluteGravity2 == 5 && !z4) || (absoluteGravity2 == 3 && z4)) {
                        iMax = Math.max(0, iQ - paddingLeft);
                    }
                    if (!z2) {
                    }
                }
                iMax = 0;
                if (!z2) {
                }
            } else {
                i4 = size3;
                i5 = i20;
                list = list2;
                i6 = paddingLeft;
                z3 = false;
            }
            i20 = i5 + 1;
            size3 = i4;
            list2 = list;
            paddingLeft = i6;
        }
        int i28 = iCombineMeasuredStates;
        setMeasuredDimension(View.resolveSizeAndState(suggestedMinimumWidth, i2, (-16777216) & i28), View.resolveSizeAndState(suggestedMinimumHeight, i3, i28 << 16));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                kub kubVar = (kub) childAt.getLayoutParams();
                if (kubVar.n) {
                    kty ktyVar = kubVar.a;
                }
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        kty ktyVar;
        int childCount = getChildCount();
        boolean zO = false;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                kub kubVar = (kub) childAt.getLayoutParams();
                if (kubVar.n && (ktyVar = kubVar.a) != null) {
                    zO |= ktyVar.o(childAt, view, f2);
                }
            }
        }
        return zO;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i2, int i3, int[] iArr) {
        d(view, i2, i3, iArr, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i2, int i3, int i4, int i5) {
        e(view, i2, i3, i4, i5, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i2) {
        g(view, view2, i2, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final void onRestoreInstanceState(Parcelable parcelable) {
        Parcelable parcelable2;
        if (!(parcelable instanceof kue)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        kue kueVar = (kue) parcelable;
        super.onRestoreInstanceState(kueVar.d);
        SparseArray sparseArray = kueVar.a;
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            kty ktyVar = l(childAt).a;
            if (id != -1 && ktyVar != null && (parcelable2 = (Parcelable) sparseArray.get(id)) != null) {
                ktyVar.q(childAt, parcelable2);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final Parcelable onSaveInstanceState() {
        Parcelable parcelableR;
        kue kueVar = new kue(super.onSaveInstanceState());
        SparseArray sparseArray = new SparseArray();
        int childCount = getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            int id = childAt.getId();
            kty ktyVar = ((kub) childAt.getLayoutParams()).a;
            if (id != -1 && ktyVar != null && (parcelableR = ktyVar.r(childAt)) != null) {
                sparseArray.append(id, parcelableR);
            }
        }
        kueVar.a = sparseArray;
        return kueVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i2) {
        return t(view, view2, i2, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        h(view, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zC;
        int actionMasked = motionEvent.getActionMasked();
        View view = this.s;
        boolean z = false;
        if (view != null) {
            kty ktyVar = ((kub) view.getLayoutParams()).a;
            zC = ktyVar != null ? ktyVar.j(this, this.s, motionEvent) : false;
        } else {
            zC = C(motionEvent, 1);
            if (actionMasked != 0 && zC) {
                z = true;
            }
        }
        if (this.s == null || actionMasked == 3) {
            zC |= super.onTouchEvent(motionEvent);
        } else if (z) {
            MotionEvent motionEventE = E(motionEvent);
            super.onTouchEvent(motionEventE);
            motionEventE.recycle();
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return zC;
        }
        this.s = null;
        y();
        return zC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        kty ktyVar = ((kub) view.getLayoutParams()).a;
        if (ktyVar == null || !ktyVar.h(this, view, rect, z)) {
            return super.requestChildRectangleOnScreen(view, rect, z);
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        super.requestDisallowInterceptTouchEvent(z);
        if (!z || this.p) {
            return;
        }
        if (this.s == null) {
            int childCount = getChildCount();
            MotionEvent motionEventObtain = null;
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                kty ktyVar = ((kub) childAt.getLayoutParams()).a;
                if (ktyVar != null) {
                    if (motionEventObtain == null) {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                    }
                    ktyVar.f(this, childAt, motionEventObtain);
                }
            }
            if (motionEventObtain != null) {
                motionEventObtain.recycle();
            }
        }
        y();
        this.p = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void setFitsSystemWindows(boolean z) {
        super.setFitsSystemWindows(z);
        z();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final void setOnHierarchyChangeListener(ViewGroup.OnHierarchyChangeListener onHierarchyChangeListener) {
        this.h = onHierarchyChangeListener;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void setVisibility(int i2) {
        super.setVisibility(i2);
        Drawable drawable = this.w;
        if (drawable != null) {
            boolean z = i2 == 0;
            if (drawable.isVisible() != z) {
                this.w.setVisible(z, false);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ldk
    public final boolean t(View view, View view2, int i2, int i3) {
        int childCount = getChildCount();
        boolean z = false;
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                kub kubVar = (kub) childAt.getLayoutParams();
                kty ktyVar = kubVar.a;
                if (ktyVar != null) {
                    boolean zI = ktyVar.i(this, childAt, view, view2, i2, i3);
                    z |= zI;
                    kubVar.c(i3, zI);
                } else {
                    kubVar.c(i3, false);
                }
            }
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.w;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public CoordinatorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.coordinatorLayoutStyle);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.ViewGroup
    protected final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof kub ? new kub((kub) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new kub((ViewGroup.MarginLayoutParams) layoutParams) : new kub(layoutParams);
    }

    public CoordinatorLayout(Context context, AttributeSet attributeSet, int i2) {
        TypedArray typedArrayObtainStyledAttributes;
        Context context2;
        CoordinatorLayout coordinatorLayout;
        super(context, attributeSet, i2);
        this.k = new ArrayList();
        this.e = new kug();
        this.l = new ArrayList();
        this.m = new int[2];
        this.n = new int[2];
        this.o = new int[2];
        this.y = new ldm();
        if (i2 == 0) {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ktv.a, 0, 2132151726);
        } else {
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ktv.a, i2, 0);
        }
        TypedArray typedArray = typedArrayObtainStyledAttributes;
        if (i2 == 0) {
            coordinatorLayout = this;
            context2 = context;
            ley.o(coordinatorLayout, context2, ktv.a, attributeSet, typedArray, 0, 2132151726);
        } else {
            context2 = context;
            coordinatorLayout = this;
            ley.o(coordinatorLayout, context2, ktv.a, attributeSet, typedArray, i2, 0);
        }
        int resourceId = typedArray.getResourceId(0, 0);
        if (resourceId != 0) {
            Resources resources = context2.getResources();
            coordinatorLayout.r = resources.getIntArray(resourceId);
            float f = resources.getDisplayMetrics().density;
            int length = coordinatorLayout.r.length;
            for (int i3 = 0; i3 < length; i3++) {
                coordinatorLayout.r[i3] = (int) (r12[i3] * f);
            }
        }
        coordinatorLayout.w = typedArray.getDrawable(1);
        typedArray.recycle();
        z();
        super.setOnHierarchyChangeListener(new kua(this));
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
    }
}
