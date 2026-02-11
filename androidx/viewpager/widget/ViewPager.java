package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.FocusFinder;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.SoundEffectConstants;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import com.google.android.material.tabs.TabLayout;
import defpackage.eeuy;
import defpackage.len;
import defpackage.ley;
import defpackage.lih;
import defpackage.pou;
import defpackage.pov;
import defpackage.pow;
import defpackage.pox;
import defpackage.poy;
import defpackage.poz;
import defpackage.ppa;
import defpackage.ppb;
import defpackage.ppc;
import defpackage.ppd;
import defpackage.ppe;
import defpackage.ppg;
import defpackage.ppi;
import defpackage.qxg;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public class ViewPager extends ViewGroup {
    public static final int[] a = {R.attr.layout_gravity};
    private static final Comparator l = new pov();
    private static final Interpolator m = new pow();
    private static final ppi n = new ppi();
    private boolean A;
    private boolean B;
    private boolean C;
    private boolean D;
    private boolean E;
    private int F;
    private int G;
    private int H;
    private final boolean I;
    private float J;
    private float K;
    private float L;
    private float M;
    private int N;
    private VelocityTracker O;
    private int P;
    private int Q;
    private int R;
    private int S;
    private boolean T;
    private boolean U;
    private int V;
    private List W;
    private ArrayList aa;
    private final Runnable ab;
    private int ac;
    public pou b;
    public int c;
    public int d;
    public int e;
    public EdgeEffect f;
    public EdgeEffect g;
    public List h;
    public int i;
    public int j;
    public qxg k;
    private int o;
    private final ArrayList p;
    private final ppa q;
    private final Rect r;
    private int s;
    private Parcelable t;
    private ClassLoader u;
    private Scroller v;
    private boolean w;
    private ppe x;
    private float y;
    private float z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ViewPager(Context context) {
        super(context);
        this.p = new ArrayList();
        this.q = new ppa();
        this.r = new Rect();
        this.s = -1;
        this.t = null;
        this.u = null;
        this.y = -3.4028235E38f;
        this.z = Float.MAX_VALUE;
        this.e = 1;
        this.I = true;
        this.N = -1;
        this.T = true;
        this.ab = new pox(this);
        this.ac = 0;
        t(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void A(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.N) {
            int i = actionIndex == 0 ? 1 : 0;
            this.J = motionEvent.getX(i);
            this.N = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.O;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void B(int i, boolean z, int i2, boolean z2) throws Resources.NotFoundException {
        int scrollX;
        int i3;
        int iAbs;
        ppa ppaVarC = c(i);
        int iV = ppaVarC != null ? (int) (v() * Math.max(this.y, Math.min(ppaVarC.e, this.z))) : 0;
        if (!z) {
            if (z2) {
                z(i);
            }
            y(false);
            scrollTo(iV, 0);
            E(iV);
            return;
        }
        if (getChildCount() == 0) {
            C(false);
        } else {
            Scroller scroller = this.v;
            if (scroller == null || scroller.isFinished()) {
                scrollX = getScrollX();
            } else {
                scrollX = this.w ? this.v.getCurrX() : this.v.getStartX();
                this.v.abortAnimation();
                C(false);
            }
            int i4 = scrollX;
            int scrollY = getScrollY();
            int i5 = iV - i4;
            int i6 = -scrollY;
            if (i5 != 0) {
                i3 = i5;
            } else if (i6 == 0) {
                y(false);
                f();
                o(0);
            } else {
                i3 = 0;
            }
            C(true);
            o(2);
            int iV2 = v();
            int i7 = iV2 / 2;
            float f = iV2;
            float fSin = (float) Math.sin((Math.min(1.0f, Math.abs(i3) / f) - 0.5f) * 0.47123894f);
            int iAbs2 = Math.abs(i2);
            if (iAbs2 > 0) {
                float f2 = i7;
                iAbs = Math.round(Math.abs((f2 + (fSin * f2)) / iAbs2) * 1000.0f) * 4;
            } else {
                iAbs = (int) (((Math.abs(i3) / (f + this.d)) + 1.0f) * 100.0f);
            }
            int iMin = Math.min(iAbs, 600);
            this.w = false;
            this.v.startScroll(i4, scrollY, i3, i6, iMin);
            postInvalidateOnAnimation();
        }
        if (z2) {
            z(i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void C(boolean z) {
        if (this.B != z) {
            this.B = z;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void D() {
        if (this.j != 0) {
            ArrayList arrayList = this.aa;
            if (arrayList == null) {
                this.aa = new ArrayList();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.aa.add(getChildAt(i));
            }
            Collections.sort(this.aa, n);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean E(int i) {
        if (this.p.size() == 0) {
            if (this.T) {
                return false;
            }
            this.U = false;
            u(0, 0.0f);
            if (this.U) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        ppa ppaVarX = x();
        int iV = v();
        float f = this.d;
        float f2 = iV;
        int i2 = ppaVarX.b;
        float f3 = (i / f2) - ppaVarX.e;
        float f4 = ppaVarX.d + (f / f2);
        this.U = false;
        u(i2, f3 / f4);
        if (this.U) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean F(float f, float f2) {
        boolean z;
        float f3 = this.J - f;
        this.J = f;
        float width = f3 / getWidth();
        float height = f2 / getHeight();
        float fB = (lih.a(this.f) != 0.0f ? -lih.b(this.f, -width, 1.0f - height) : lih.a(this.g) != 0.0f ? lih.b(this.g, width, height) : 0.0f) * getWidth();
        float f4 = f3 - fB;
        boolean z2 = false;
        boolean z3 = true;
        boolean z4 = fB != 0.0f;
        if (Math.abs(f4) < 1.0E-4f) {
            return z4;
        }
        float scrollX = getScrollX() + f4;
        float fV = v();
        float f5 = this.y * fV;
        float f6 = this.z * fV;
        ArrayList arrayList = this.p;
        ppa ppaVar = (ppa) arrayList.get(0);
        ppa ppaVar2 = (ppa) arrayList.get(arrayList.size() - 1);
        if (ppaVar.b != 0) {
            f5 = ppaVar.e * fV;
            z = false;
        } else {
            z = true;
        }
        if (ppaVar2.b != this.b.j() - 1) {
            f6 = ppaVar2.e * fV;
        } else {
            z2 = true;
        }
        if (scrollX < f5) {
            if (z) {
                lih.b(this.f, (f5 - scrollX) / fV, 1.0f - (f2 / getHeight()));
            } else {
                z3 = z4;
            }
            scrollX = f5;
        } else if (scrollX > f6) {
            if (z2) {
                lih.b(this.g, (scrollX - f6) / fV, f2 / getHeight());
            } else {
                z3 = z4;
            }
            scrollX = f6;
        } else {
            z3 = z4;
        }
        int i = (int) scrollX;
        this.J += scrollX - i;
        scrollTo(i, getScrollY());
        E(i);
        return z3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean G() {
        this.N = -1;
        this.D = false;
        this.E = false;
        VelocityTracker velocityTracker = this.O;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.O = null;
        }
        this.f.onRelease();
        this.g.onRelease();
        return (this.f.isFinished() && this.g.isFinished()) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void H() {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int v() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Rect w(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        return r7;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ppa x() {
        ppa ppaVar;
        int i;
        int iV = v();
        float f = 0.0f;
        float scrollX = iV > 0 ? getScrollX() / iV : 0.0f;
        float f2 = iV > 0 ? this.d / iV : 0.0f;
        int i2 = 0;
        int i3 = -1;
        boolean z = true;
        ppa ppaVar2 = null;
        float f3 = 0.0f;
        while (true) {
            ArrayList arrayList = this.p;
            if (i2 >= arrayList.size()) {
                break;
            }
            ppa ppaVar3 = (ppa) arrayList.get(i2);
            if (!z && ppaVar3.b != (i = i3 + 1)) {
                ppaVar3 = this.q;
                ppaVar3.e = f + f3 + f2;
                ppaVar3.b = i;
                ppaVar3.d = 1.0f;
                i2--;
            }
            ppaVar = ppaVar3;
            f = ppaVar.e;
            float f4 = ppaVar.d + f + f2;
            if (!z && scrollX < f) {
                break;
            }
            if (scrollX < f4 || i2 == arrayList.size() - 1) {
                break;
            }
            i3 = ppaVar.b;
            i2++;
            ppaVar2 = ppaVar;
            f3 = ppaVar.d;
            z = false;
        }
        return ppaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void y(boolean z) {
        boolean z2 = this.ac == 2;
        if (z2) {
            C(false);
            if (!this.v.isFinished()) {
                this.v.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.v.getCurrX();
                int currY = this.v.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        E(currX);
                    }
                }
            }
        }
        this.C = false;
        int i = 0;
        while (true) {
            ArrayList arrayList = this.p;
            if (i >= arrayList.size()) {
                break;
            }
            ppa ppaVar = (ppa) arrayList.get(i);
            if (ppaVar.c) {
                ppaVar.c = false;
                z2 = true;
            }
            i++;
        }
        if (z2) {
            if (!z) {
                this.ab.run();
                return;
            }
            Runnable runnable = this.ab;
            int[] iArr = ley.a;
            postOnAnimation(runnable);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void z(int i) {
        List list = this.W;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                ppd ppdVar = (ppd) this.W.get(i2);
                if (ppdVar != null) {
                    ppdVar.b(i);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ppa a(int i, int i2) {
        ppa ppaVar = new ppa();
        ppaVar.b = i;
        ppaVar.a = this.b.c(this, i);
        ppaVar.d = 1.0f;
        if (i2 >= 0) {
            ArrayList arrayList = this.p;
            if (i2 < arrayList.size()) {
                arrayList.add(i2, ppaVar);
                return ppaVar;
            }
        }
        this.p.add(ppaVar);
        return ppaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final void addFocusables(ArrayList arrayList, int i, int i2) {
        ppa ppaVarB;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (ppaVarB = b(childAt)) != null && ppaVarB.b == this.c) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
            if (descendantFocusability == 262144 && size != arrayList.size()) {
                return;
            }
        }
        if (isFocusable()) {
            if (((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) || arrayList == null) {
                return;
            }
            arrayList.add(this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    public final void addTouchables(ArrayList arrayList) {
        ppa ppaVarB;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (ppaVarB = b(childAt)) != null && ppaVarB.b == this.c) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = new ppb();
        }
        ppb ppbVar = (ppb) layoutParams;
        boolean z = ppbVar.a | (view.getClass().getAnnotation(poz.class) != null);
        ppbVar.a = z;
        if (!this.A) {
            super.addView(view, i, layoutParams);
        } else {
            if (ppbVar != null && z) {
                throw new IllegalStateException("Cannot add pager decor view during layout");
            }
            ppbVar.d = true;
            addViewInLayout(view, i, layoutParams);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ppa b(View view) {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.p;
            if (i >= arrayList.size()) {
                return null;
            }
            ppa ppaVar = (ppa) arrayList.get(i);
            if (this.b.h(view, ppaVar.a)) {
                return ppaVar;
            }
            i++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ppa c(int i) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList = this.p;
            if (i2 >= arrayList.size()) {
                return null;
            }
            ppa ppaVar = (ppa) arrayList.get(i2);
            if (ppaVar.b == i) {
                return ppaVar;
            }
            i2++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final boolean canScrollHorizontally(int i) {
        if (this.b == null) {
            return false;
        }
        int iV = v();
        int scrollX = getScrollX();
        return i < 0 ? scrollX > ((int) (((float) iV) * this.y)) : i > 0 && scrollX < ((int) (((float) iV) * this.z));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    protected final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof ppb) && super.checkLayoutParams(layoutParams);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void computeScroll() {
        this.w = true;
        if (this.v.isFinished() || !this.v.computeScrollOffset()) {
            y(true);
            return;
        }
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        int currX = this.v.getCurrX();
        int currY = this.v.getCurrY();
        if (scrollX != currX || scrollY != currY) {
            scrollTo(currX, currY);
            if (!E(currX)) {
                this.v.abortAnimation();
                scrollTo(0, currY);
            }
        }
        postInvalidateOnAnimation();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(ppd ppdVar) {
        if (this.W == null) {
            this.W = new ArrayList();
        }
        this.W.add(ppdVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e A[RETURN] */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean dispatchKeyEvent(KeyEvent keyEvent) throws Resources.NotFoundException {
        boolean zR;
        if (!super.dispatchKeyEvent(keyEvent)) {
            if (keyEvent.getAction() != 0) {
                zR = false;
                if (zR) {
                    return false;
                }
            } else {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 21) {
                    zR = keyEvent.hasModifiers(2) ? r() : p(17);
                } else if (keyCode == 22) {
                    zR = keyEvent.hasModifiers(2) ? s() : p(66);
                } else if (keyCode == 61) {
                    if (keyEvent.hasNoModifiers()) {
                        zR = p(2);
                    } else if (keyEvent.hasModifiers(1)) {
                        zR = p(1);
                    }
                }
                if (zR) {
                }
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        ppa ppaVarB;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (ppaVarB = b(childAt)) != null && ppaVarB.b == this.c && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void draw(Canvas canvas) {
        boolean zDraw;
        pou pouVar;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        if (overScrollMode != 0 && (overScrollMode != 1 || (pouVar = this.b) == null || pouVar.j() <= 1)) {
            this.f.finish();
            this.g.finish();
            return;
        }
        if (this.f.isFinished()) {
            zDraw = false;
        } else {
            int iSave = canvas.save();
            int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            int width = getWidth();
            canvas.rotate(270.0f);
            canvas.translate((-height) + getPaddingTop(), this.y * width);
            this.f.setSize(height, width);
            zDraw = this.f.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        if (!this.g.isFinished()) {
            int iSave2 = canvas.save();
            int width2 = getWidth();
            int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
            canvas.rotate(90.0f);
            canvas.translate(-getPaddingTop(), (-(this.z + 1.0f)) * width2);
            this.g.setSize(height2, width2);
            zDraw |= this.g.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        if (zDraw) {
            postInvalidateOnAnimation();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e() throws Resources.NotFoundException {
        int iJ = this.b.j();
        this.o = iJ;
        ArrayList arrayList = this.p;
        int size = arrayList.size();
        int i = this.e;
        boolean z = size < (i + i) + 1 && arrayList.size() < iJ;
        int i2 = this.c;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            Object obj = ((ppa) arrayList.get(i3)).a;
        }
        Collections.sort(arrayList, l);
        if (z) {
            int childCount = getChildCount();
            for (int i4 = 0; i4 < childCount; i4++) {
                ppb ppbVar = (ppb) getChildAt(i4).getLayoutParams();
                if (!ppbVar.a) {
                    ppbVar.c = 0.0f;
                }
            }
            m(i2, false, true);
            requestLayout();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f() throws Resources.NotFoundException {
        g(this.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:120:0x01b8 */
    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:135:0x01f8 */
    /* JADX WARN: Removed duplicated region for block: B:103:0x017c A[PHI: r4
      0x017c: PHI (r4v15 float) = (r4v14 float), (r4v17 float) binds: [B:101:0x0173, B:98:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    final void g(int i) throws Resources.NotFoundException {
        ppa ppaVarC;
        String hexString;
        ArrayList arrayList;
        ppa ppaVarA;
        float f;
        ppa ppaVarB;
        ppa ppaVarB2;
        int i2;
        int i3;
        ppa ppaVar;
        ppa ppaVar2;
        ppa ppaVar3;
        int i4 = this.c;
        if (i4 != i) {
            ppaVarC = c(i4);
            this.c = i;
        } else {
            ppaVarC = null;
        }
        if (this.b == null) {
            D();
            return;
        }
        if (this.C) {
            D();
            return;
        }
        if (getWindowToken() == null) {
            return;
        }
        this.b.g(this);
        int i5 = this.e;
        int iMax = Math.max(0, this.c - i5);
        int iJ = this.b.j();
        int iMin = Math.min(iJ - 1, this.c + i5);
        if (iJ != this.o) {
            try {
                hexString = getResources().getResourceName(getId());
            } catch (Resources.NotFoundException unused) {
                hexString = Integer.toHexString(getId());
            }
            throw new IllegalStateException("The application's PagerAdapter changed the adapter's contents without calling PagerAdapter#notifyDataSetChanged! Expected adapter item count: " + this.o + ", found: " + iJ + " Pager id: " + hexString + " Pager class: " + getClass() + " Problematic adapter: " + this.b.getClass());
        }
        int i6 = 0;
        while (true) {
            arrayList = this.p;
            if (i6 >= arrayList.size()) {
                break;
            }
            ppaVarA = (ppa) arrayList.get(i6);
            int i7 = ppaVarA.b;
            int i8 = this.c;
            if (i7 >= i8) {
                if (i7 != i8) {
                    break;
                }
            } else {
                i6++;
            }
        }
        ppaVarA = null;
        if (ppaVarA == null && iJ > 0) {
            ppaVarA = a(this.c, i6);
        }
        if (ppaVarA != null) {
            int i9 = i6 - 1;
            ppa ppaVar4 = i9 >= 0 ? (ppa) arrayList.get(i9) : null;
            int iV = v();
            float paddingLeft = iV <= 0 ? 0.0f : (2.0f - ppaVarA.d) + (getPaddingLeft() / iV);
            float f2 = 0.0f;
            for (int i10 = this.c - 1; i10 >= 0; i10--) {
                if (f2 >= paddingLeft && i10 < iMax) {
                    if (ppaVar4 == null) {
                        break;
                    }
                    if (i10 == ppaVar4.b && !ppaVar4.c) {
                        i6--;
                        int i11 = i9 - 1;
                        arrayList.remove(i9);
                        this.b.d(this, i10, ppaVar4.a);
                        ppaVar4 = i11 >= 0 ? (ppa) arrayList.get(i11) : null;
                        i9 = i11;
                    }
                } else if (ppaVar4 == null || i10 != ppaVar4.b) {
                    i6++;
                    f2 += a(i10, i9 + 1).d;
                    if (i9 >= 0) {
                        ppaVar3 = (ppa) arrayList.get(i9);
                        ppaVar4 = ppaVar3;
                    }
                    ppaVar4 = null;
                } else {
                    i9--;
                    f2 += ppaVar4.d;
                    if (i9 >= 0) {
                        ppaVar3 = (ppa) arrayList.get(i9);
                        ppaVar4 = ppaVar3;
                    }
                    ppaVar4 = null;
                }
            }
            f = 0.0f;
            int i12 = i6 + 1;
            float f3 = ppaVarA.d;
            if (f3 < 2.0f) {
                ppa ppaVar5 = i12 < arrayList.size() ? (ppa) arrayList.get(i12) : null;
                float paddingRight = iV <= 0 ? 0.0f : (getPaddingRight() / iV) + 2.0f;
                int i13 = i12;
                for (int i14 = this.c + 1; i14 < iJ; i14++) {
                    if (f3 < paddingRight || i14 <= iMin) {
                        int i15 = i13 + 1;
                        if (ppaVar5 == null || i14 != ppaVar5.b) {
                            f3 += a(i14, i13).d;
                            ppaVar5 = i15 < arrayList.size() ? (ppa) arrayList.get(i15) : null;
                            i13 = i15;
                        } else {
                            f3 += ppaVar5.d;
                            if (i15 < arrayList.size()) {
                                ppaVar5 = (ppa) arrayList.get(i15);
                            }
                            i13 = i15;
                        }
                    } else {
                        if (ppaVar5 == null) {
                            break;
                        }
                        if (i14 == ppaVar5.b && !ppaVar5.c) {
                            arrayList.remove(i13);
                            this.b.d(this, i14, ppaVar5.a);
                            ppaVar5 = i13 < arrayList.size() ? (ppa) arrayList.get(i13) : null;
                        }
                    }
                }
            }
            int iJ2 = this.b.j();
            int iV2 = v();
            float f4 = iV2 > 0 ? this.d / iV2 : 0.0f;
            if (ppaVarC != null) {
                int i16 = ppaVarC.b;
                int i17 = ppaVarA.b;
                if (i16 < i17) {
                    float f5 = ppaVarC.e + ppaVarC.d + f4;
                    int i18 = i16 + 1;
                    int i19 = 0;
                    while (i18 <= ppaVarA.b && i19 < arrayList.size()) {
                        Object obj = arrayList.get(i19);
                        while (true) {
                            ppaVar2 = (ppa) obj;
                            if (i18 <= ppaVar2.b || i19 >= arrayList.size() - 1) {
                                break;
                            }
                            i19++;
                            obj = arrayList.get(i19);
                        }
                        while (i18 < ppaVar2.b) {
                            f5 += f4 + 1.0f;
                            i18++;
                        }
                        ppaVar2.e = f5;
                        f5 += ppaVar2.d + f4;
                        i18++;
                    }
                } else if (i16 > i17) {
                    int size = arrayList.size() - 1;
                    float f6 = ppaVarC.e;
                    while (true) {
                        i16--;
                        if (i16 < ppaVarA.b || size < 0) {
                            break;
                        }
                        Object obj2 = arrayList.get(size);
                        while (true) {
                            ppaVar = (ppa) obj2;
                            if (i16 >= ppaVar.b || size <= 0) {
                                break;
                            }
                            size--;
                            obj2 = arrayList.get(size);
                        }
                        while (i16 > ppaVar.b) {
                            f6 -= f4 + 1.0f;
                            i16--;
                        }
                        f6 -= ppaVar.d + f4;
                        ppaVar.e = f6;
                    }
                }
            }
            int size2 = arrayList.size();
            float f7 = ppaVarA.e;
            int i20 = ppaVarA.b;
            int i21 = i20 - 1;
            this.y = i20 == 0 ? f7 : -3.4028235E38f;
            int i22 = iJ2 - 1;
            this.z = i20 == i22 ? (ppaVarA.d + f7) - 1.0f : Float.MAX_VALUE;
            for (int i23 = i6 - 1; i23 >= 0; i23--) {
                ppa ppaVar6 = (ppa) arrayList.get(i23);
                while (true) {
                    i3 = ppaVar6.b;
                    if (i21 <= i3) {
                        break;
                    }
                    f7 -= f4 + 1.0f;
                    i21--;
                }
                f7 -= ppaVar6.d + f4;
                ppaVar6.e = f7;
                if (i3 == 0) {
                    this.y = f7;
                }
                i21--;
            }
            float f8 = ppaVarA.e + ppaVarA.d + f4;
            int i24 = ppaVarA.b + 1;
            while (i12 < size2) {
                ppa ppaVar7 = (ppa) arrayList.get(i12);
                while (true) {
                    i2 = ppaVar7.b;
                    if (i24 >= i2) {
                        break;
                    }
                    f8 += f4 + 1.0f;
                    i24++;
                }
                if (i2 == i22) {
                    this.z = (ppaVar7.d + f8) - 1.0f;
                }
                ppaVar7.e = f8;
                f8 += ppaVar7.d + f4;
                i24++;
                i12++;
            }
            this.b.f(this, this.c, ppaVarA.a);
        } else {
            f = 0.0f;
        }
        this.b.i();
        int childCount = getChildCount();
        for (int i25 = 0; i25 < childCount; i25++) {
            View childAt = getChildAt(i25);
            ppb ppbVar = (ppb) childAt.getLayoutParams();
            ppbVar.f = i25;
            if (!ppbVar.a && ppbVar.c == f && (ppaVarB2 = b(childAt)) != null) {
                ppbVar.c = ppaVarB2.d;
                ppbVar.e = ppaVarB2.b;
            }
        }
        D();
        if (hasFocus()) {
            View viewFindFocus = findFocus();
            if (viewFindFocus != null) {
                while (true) {
                    Object parent = viewFindFocus.getParent();
                    if (parent == this) {
                        ppaVarB = b(viewFindFocus);
                        break;
                    } else if (!(parent instanceof View)) {
                        break;
                    } else {
                        viewFindFocus = (View) parent;
                    }
                }
                ppaVarB = null;
            } else {
                ppaVarB = null;
            }
            if (ppaVarB == null || ppaVarB.b != this.c) {
                for (int i26 = 0; i26 < getChildCount(); i26++) {
                    View childAt2 = getChildAt(i26);
                    ppa ppaVarB3 = b(childAt2);
                    if (ppaVarB3 != null && ppaVarB3.b == this.c && childAt2.requestFocus(2)) {
                        return;
                    }
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    protected final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ppb();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ppb(getContext(), attributeSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    protected final int getChildDrawingOrder(int i, int i2) {
        if (this.j == 2) {
            i2 = (i - 1) - i2;
        }
        return ((ppb) ((View) this.aa.get(i2)).getLayoutParams()).f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(int i, int i2, int i3, int i4) {
        if (i2 > 0 && !this.p.isEmpty()) {
            if (!this.v.isFinished()) {
                this.v.setFinalX(this.c * v());
                return;
            }
            scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
            return;
        }
        ppa ppaVarC = c(this.c);
        int iMin = (int) ((ppaVarC != null ? Math.min(ppaVarC.e, this.z) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
        if (iMin != getScrollX()) {
            y(false);
            scrollTo(iMin, getScrollY());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void i(ppd ppdVar) {
        List list = this.W;
        if (list != null) {
            list.remove(ppdVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void j(pou pouVar) throws Resources.NotFoundException {
        ArrayList arrayList;
        pou pouVar2 = this.b;
        if (pouVar2 != null) {
            pouVar2.l(null);
            this.b.g(this);
            int i = 0;
            while (true) {
                arrayList = this.p;
                if (i >= arrayList.size()) {
                    break;
                }
                ppa ppaVar = (ppa) arrayList.get(i);
                this.b.d(this, ppaVar.b, ppaVar.a);
                i++;
            }
            this.b.i();
            arrayList.clear();
            int i2 = 0;
            while (i2 < getChildCount()) {
                if (!((ppb) getChildAt(i2).getLayoutParams()).a) {
                    removeViewAt(i2);
                    i2--;
                }
                i2++;
            }
            this.c = 0;
            scrollTo(0, 0);
        }
        this.b = pouVar;
        this.o = 0;
        if (pouVar != null) {
            if (this.x == null) {
                this.x = new ppe(this);
            }
            this.b.l(this.x);
            this.C = false;
            boolean z = this.T;
            this.T = true;
            this.o = this.b.j();
            if (this.s >= 0) {
                this.b.e(this.t, this.u);
                m(this.s, false, true);
                this.s = -1;
                this.t = null;
                this.u = null;
            } else if (z) {
                requestLayout();
            } else {
                f();
            }
        }
        List list = this.h;
        if (list == null || list.isEmpty()) {
            return;
        }
        int size = this.h.size();
        for (int i3 = 0; i3 < size; i3++) {
            eeuy eeuyVar = (eeuy) this.h.get(i3);
            TabLayout tabLayout = eeuyVar.b;
            if (tabLayout.F == this) {
                tabLayout.n(pouVar, eeuyVar.a);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(int i) throws Resources.NotFoundException {
        this.C = false;
        m(i, !this.T, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void l(int i, boolean z) throws Resources.NotFoundException {
        this.C = false;
        m(i, z, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void m(int i, boolean z, boolean z2) throws Resources.NotFoundException {
        n(i, z, z2, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void n(int i, boolean z, boolean z2, int i2) throws Resources.NotFoundException {
        pou pouVar = this.b;
        if (pouVar == null || pouVar.j() <= 0) {
            C(false);
            return;
        }
        if (!z2 && this.c == i && this.p.size() != 0) {
            C(false);
            return;
        }
        if (i < 0) {
            i = 0;
        } else if (i >= this.b.j()) {
            i = this.b.j() - 1;
        }
        int i3 = this.e;
        int i4 = this.c;
        if (i > i4 + i3 || i < i4 - i3) {
            int i5 = 0;
            while (true) {
                ArrayList arrayList = this.p;
                if (i5 >= arrayList.size()) {
                    break;
                }
                ((ppa) arrayList.get(i5)).c = true;
                i5++;
            }
        }
        boolean z3 = this.c != i;
        if (!this.T) {
            g(i);
            B(i, z, i2, z3);
        } else {
            this.c = i;
            if (z3) {
                z(i);
            }
            requestLayout();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void o(int i) {
        if (this.ac == i) {
            return;
        }
        this.ac = i;
        if (this.k != null) {
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                getChildAt(i2).setLayerType(i != 0 ? this.i : 0, null);
            }
        }
        List list = this.W;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                ppd ppdVar = (ppd) this.W.get(i3);
                if (ppdVar != null) {
                    ppdVar.a(i);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.T = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        removeCallbacks(this.ab);
        Scroller scroller = this.v;
        if (scroller != null && !scroller.isFinished()) {
            this.v.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        int action = motionEvent.getAction() & 255;
        if (action == 3 || action == 1) {
            G();
            return false;
        }
        if (action == 0) {
            float x = motionEvent.getX();
            this.L = x;
            this.J = x;
            float y = motionEvent.getY();
            this.M = y;
            this.K = y;
            this.N = motionEvent.getPointerId(0);
            this.E = false;
            this.w = true;
            this.v.computeScrollOffset();
            if (this.ac == 2 && Math.abs(this.v.getFinalX() - this.v.getCurrX()) > this.S) {
                this.v.abortAnimation();
                this.C = false;
                f();
                this.D = true;
                H();
                o(1);
            } else if (lih.a(this.f) == 0.0f && lih.a(this.g) == 0.0f) {
                y(false);
                this.D = false;
            } else {
                this.D = true;
                o(1);
                if (lih.a(this.f) != 0.0f) {
                    lih.b(this.f, 0.0f, 1.0f - (this.K / getHeight()));
                }
                if (lih.a(this.g) != 0.0f) {
                    lih.b(this.g, 0.0f, this.K / getHeight());
                }
            }
        } else {
            if (this.D) {
                return true;
            }
            if (this.E) {
                return false;
            }
            if (action == 2) {
                int i = this.N;
                if (i != -1) {
                    int iFindPointerIndex = motionEvent.findPointerIndex(i);
                    float x2 = motionEvent.getX(iFindPointerIndex);
                    float f = x2 - this.J;
                    float fAbs = Math.abs(f);
                    float y2 = motionEvent.getY(iFindPointerIndex);
                    float fAbs2 = Math.abs(y2 - this.M);
                    if (f != 0.0f) {
                        float f2 = this.J;
                        if ((this.I || ((f2 >= this.G || f <= 0.0f) && (f2 <= getWidth() - this.G || f >= 0.0f))) && q(this, false, (int) f, (int) x2, (int) y2)) {
                            this.J = x2;
                            this.K = y2;
                            this.E = true;
                            return false;
                        }
                    }
                    float f3 = this.H;
                    if (fAbs > f3 && fAbs * 0.5f > fAbs2) {
                        this.D = true;
                        H();
                        o(1);
                        this.J = f > 0.0f ? this.L + this.H : this.L - this.H;
                        this.K = y2;
                        C(true);
                    } else if (fAbs2 > f3) {
                        this.E = true;
                    }
                    if (this.D && F(x2, y2)) {
                        postInvalidateOnAnimation();
                    }
                }
            } else if (action == 6) {
                A(motionEvent);
            }
        }
        if (this.O == null) {
            this.O = VelocityTracker.obtain();
        }
        this.O.addMovement(motionEvent);
        return this.D;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008c  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void onLayout(boolean z, int i, int i2, int i3, int i4) throws Resources.NotFoundException {
        int i5;
        int i6;
        ppa ppaVarB;
        int iMax;
        int measuredWidth;
        int iMax2;
        int measuredHeight;
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        int scrollX = getScrollX();
        int i7 = 0;
        int i8 = 0;
        while (true) {
            i5 = i4 - i2;
            i6 = i3 - i;
            if (i7 >= childCount) {
                break;
            }
            View childAt = getChildAt(i7);
            if (childAt.getVisibility() != 8) {
                ppb ppbVar = (ppb) childAt.getLayoutParams();
                if (ppbVar.a) {
                    int i9 = ppbVar.b;
                    int i10 = i9 & 7;
                    int i11 = i9 & 112;
                    if (i10 != 1) {
                        if (i10 == 3) {
                            measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                        } else if (i10 != 5) {
                            measuredWidth = paddingLeft;
                        } else {
                            iMax = (i6 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        if (i11 == 16) {
                            if (i11 == 48) {
                                measuredHeight = childAt.getMeasuredHeight() + paddingTop;
                            } else if (i11 != 80) {
                                measuredHeight = paddingTop;
                            } else {
                                iMax2 = (i5 - paddingBottom) - childAt.getMeasuredHeight();
                                paddingBottom += childAt.getMeasuredHeight();
                            }
                            int i12 = paddingLeft + scrollX;
                            childAt.layout(i12, paddingTop, childAt.getMeasuredWidth() + i12, childAt.getMeasuredHeight() + paddingTop);
                            i8++;
                            paddingTop = measuredHeight;
                            paddingLeft = measuredWidth;
                        } else {
                            iMax2 = Math.max((i5 - childAt.getMeasuredHeight()) / 2, paddingTop);
                        }
                        int i13 = iMax2;
                        measuredHeight = paddingTop;
                        paddingTop = i13;
                        int i122 = paddingLeft + scrollX;
                        childAt.layout(i122, paddingTop, childAt.getMeasuredWidth() + i122, childAt.getMeasuredHeight() + paddingTop);
                        i8++;
                        paddingTop = measuredHeight;
                        paddingLeft = measuredWidth;
                    } else {
                        iMax = Math.max((i6 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i14 = iMax;
                    measuredWidth = paddingLeft;
                    paddingLeft = i14;
                    if (i11 == 16) {
                    }
                    int i132 = iMax2;
                    measuredHeight = paddingTop;
                    paddingTop = i132;
                    int i1222 = paddingLeft + scrollX;
                    childAt.layout(i1222, paddingTop, childAt.getMeasuredWidth() + i1222, childAt.getMeasuredHeight() + paddingTop);
                    i8++;
                    paddingTop = measuredHeight;
                    paddingLeft = measuredWidth;
                }
            }
            i7++;
        }
        int i15 = (i6 - paddingLeft) - paddingRight;
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt2 = getChildAt(i16);
            if (childAt2.getVisibility() != 8) {
                ppb ppbVar2 = (ppb) childAt2.getLayoutParams();
                if (!ppbVar2.a && (ppaVarB = b(childAt2)) != null) {
                    float f = i15;
                    int i17 = ((int) (ppaVarB.e * f)) + paddingLeft;
                    if (ppbVar2.d) {
                        ppbVar2.d = false;
                        childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (f * ppbVar2.c), 1073741824), View.MeasureSpec.makeMeasureSpec((i5 - paddingTop) - paddingBottom, 1073741824));
                    }
                    childAt2.layout(i17, paddingTop, childAt2.getMeasuredWidth() + i17, childAt2.getMeasuredHeight() + paddingTop);
                }
            }
        }
        this.V = i8;
        if (this.T) {
            B(this.c, false, 0, false);
        }
        this.T = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected void onMeasure(int i, int i2) throws Resources.NotFoundException {
        ppb ppbVar;
        ppb ppbVar2;
        int i3;
        int i4;
        int i5;
        boolean z = false;
        setMeasuredDimension(getDefaultSize(0, i), getDefaultSize(0, i2));
        int measuredWidth = getMeasuredWidth();
        this.G = Math.min(measuredWidth / 10, this.F);
        int paddingLeft = (measuredWidth - getPaddingLeft()) - getPaddingRight();
        int measuredHeight = (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom();
        int childCount = getChildCount();
        int i6 = 0;
        while (true) {
            boolean z2 = true;
            int i7 = 1073741824;
            if (i6 >= childCount) {
                break;
            }
            View childAt = getChildAt(i6);
            if (childAt.getVisibility() != 8 && (ppbVar2 = (ppb) childAt.getLayoutParams()) != null && ppbVar2.a) {
                int i8 = ppbVar2.b;
                int i9 = i8 & 7;
                int i10 = i8 & 112;
                boolean z3 = (i10 == 48 || i10 == 80) ? true : z;
                if (i9 != 3 && i9 != 5) {
                    z2 = z;
                }
                int i11 = Integer.MIN_VALUE;
                if (z3) {
                    i3 = Integer.MIN_VALUE;
                    i11 = 1073741824;
                } else {
                    i3 = z2 ? 1073741824 : Integer.MIN_VALUE;
                }
                if (ppbVar2.width != -2) {
                    i4 = ppbVar2.width != -1 ? ppbVar2.width : paddingLeft;
                    i11 = 1073741824;
                } else {
                    i4 = paddingLeft;
                }
                if (ppbVar2.height != -2) {
                    i5 = ppbVar2.height != -1 ? ppbVar2.height : measuredHeight;
                } else {
                    i5 = measuredHeight;
                    i7 = i3;
                }
                childAt.measure(View.MeasureSpec.makeMeasureSpec(i4, i11), View.MeasureSpec.makeMeasureSpec(i5, i7));
                if (z3) {
                    measuredHeight -= childAt.getMeasuredHeight();
                } else if (z2) {
                    paddingLeft -= childAt.getMeasuredWidth();
                }
            }
            i6++;
            z = false;
        }
        View.MeasureSpec.makeMeasureSpec(paddingLeft, 1073741824);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824);
        this.A = true;
        f();
        this.A = false;
        int childCount2 = getChildCount();
        for (int i12 = 0; i12 < childCount2; i12++) {
            View childAt2 = getChildAt(i12);
            if (childAt2.getVisibility() != 8 && ((ppbVar = (ppb) childAt2.getLayoutParams()) == null || !ppbVar.a)) {
                childAt2.measure(View.MeasureSpec.makeMeasureSpec((int) (paddingLeft * ppbVar.c), 1073741824), iMakeMeasureSpec);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup
    protected final boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        ppa ppaVarB;
        int i5 = i & 2;
        int childCount = getChildCount();
        if (i5 != 0) {
            i4 = childCount;
            i2 = 0;
            i3 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i4) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (ppaVarB = b(childAt)) != null && ppaVarB.b == this.c && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i3;
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) throws Resources.NotFoundException {
        if (!(parcelable instanceof ppg)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        ppg ppgVar = (ppg) parcelable;
        super.onRestoreInstanceState(ppgVar.d);
        pou pouVar = this.b;
        if (pouVar != null) {
            pouVar.e(ppgVar.b, ppgVar.e);
            m(ppgVar.a, false, true);
        } else {
            this.s = ppgVar.a;
            this.t = ppgVar.b;
            this.u = ppgVar.e;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        ppg ppgVar = new ppg(super.onSaveInstanceState());
        ppgVar.a = this.c;
        pou pouVar = this.b;
        if (pouVar != null) {
            ppgVar.b = pouVar.a();
        }
        return ppgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.d;
            h(i, i3, i5, i5);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b9  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onTouchEvent(MotionEvent motionEvent) throws Resources.NotFoundException {
        pou pouVar;
        int iMax;
        boolean zF;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (pouVar = this.b) == null || pouVar.j() == 0) {
            return false;
        }
        if (this.O == null) {
            this.O = VelocityTracker.obtain();
        }
        this.O.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action == 0) {
            this.v.abortAnimation();
            this.C = false;
            f();
            float x = motionEvent.getX();
            this.L = x;
            this.J = x;
            float y = motionEvent.getY();
            this.M = y;
            this.K = y;
            this.N = motionEvent.getPointerId(0);
        } else if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    if (action == 5) {
                        int actionIndex = motionEvent.getActionIndex();
                        this.J = motionEvent.getX(actionIndex);
                        this.N = motionEvent.getPointerId(actionIndex);
                    } else if (action == 6) {
                        A(motionEvent);
                        this.J = motionEvent.getX(motionEvent.findPointerIndex(this.N));
                    }
                } else if (this.D) {
                    B(this.c, true, 0, false);
                    zF = G();
                    if (zF) {
                        postInvalidateOnAnimation();
                    }
                }
            } else if (!this.D) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.N);
                if (iFindPointerIndex == -1) {
                    zF = G();
                    if (zF) {
                    }
                } else {
                    float x2 = motionEvent.getX(iFindPointerIndex);
                    float fAbs = Math.abs(x2 - this.J);
                    float y2 = motionEvent.getY(iFindPointerIndex);
                    float fAbs2 = Math.abs(y2 - this.K);
                    if (fAbs > this.H && fAbs > fAbs2) {
                        this.D = true;
                        H();
                        float f = this.L;
                        this.J = x2 - f > 0.0f ? f + this.H : f - this.H;
                        this.K = y2;
                        o(1);
                        C(true);
                        ViewParent parent = getParent();
                        if (parent != null) {
                            parent.requestDisallowInterceptTouchEvent(true);
                        }
                    }
                    if (this.D) {
                    }
                }
            } else if (this.D) {
                int iFindPointerIndex2 = motionEvent.findPointerIndex(this.N);
                zF = F(motionEvent.getX(iFindPointerIndex2), motionEvent.getY(iFindPointerIndex2));
                if (zF) {
                }
            }
        } else if (this.D) {
            VelocityTracker velocityTracker = this.O;
            velocityTracker.computeCurrentVelocity(1000, this.Q);
            int xVelocity = (int) velocityTracker.getXVelocity(this.N);
            this.C = true;
            int iV = v();
            int scrollX = getScrollX();
            ppa ppaVarX = x();
            float f2 = this.d;
            float f3 = iV;
            int i = ppaVarX.b;
            float f4 = (scrollX / f3) - ppaVarX.e;
            float f5 = ppaVarX.d + (f2 / f3);
            if (Math.abs((int) (motionEvent.getX(motionEvent.findPointerIndex(this.N)) - this.L)) <= this.R || Math.abs(xVelocity) <= this.P || lih.a(this.f) != 0.0f || lih.a(this.g) != 0.0f) {
                iMax = ((int) ((f4 / f5) + (i >= this.c ? 0.4f : 0.6f))) + i;
            } else {
                iMax = xVelocity > 0 ? i : i + 1;
            }
            ArrayList arrayList = this.p;
            if (arrayList.size() > 0) {
                iMax = Math.max(((ppa) arrayList.get(0)).b, Math.min(iMax, ((ppa) arrayList.get(arrayList.size() - 1)).b));
            }
            n(iMax, true, true, xVelocity);
            boolean zG = G();
            if (iMax == i && zG) {
                if (lih.a(this.g) != 0.0f) {
                    this.g.onAbsorb(-xVelocity);
                } else if (lih.a(this.f) != 0.0f) {
                    this.f.onAbsorb(xVelocity);
                }
            }
            zF = zG;
            if (zF) {
            }
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean p(int i) throws Resources.NotFoundException {
        View viewFindFocus = findFocus();
        if (viewFindFocus == this) {
            viewFindFocus = null;
        } else if (viewFindFocus != null) {
            for (ViewParent parent = viewFindFocus.getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
                if (parent == this) {
                    break;
                }
            }
            StringBuilder sb = new StringBuilder();
            sb.append(viewFindFocus.getClass().getSimpleName());
            for (ViewParent parent2 = viewFindFocus.getParent(); parent2 instanceof ViewGroup; parent2 = parent2.getParent()) {
                sb.append(" => ");
                sb.append(parent2.getClass().getSimpleName());
            }
            Log.e("ViewPager", "arrowScroll tried to find focus based on non-child current focused view ".concat(sb.toString()));
            viewFindFocus = null;
        }
        View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(this, viewFindFocus, i);
        boolean zR = false;
        if (viewFindNextFocus == null || viewFindNextFocus == viewFindFocus) {
            if (i == 17 || i == 1) {
                zR = r();
            } else if (i == 66 || i == 2) {
                zR = s();
            }
        } else if (i == 17) {
            Rect rect = this.r;
            zR = (viewFindFocus == null || w(rect, viewFindNextFocus).left < w(rect, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : r();
        } else if (i == 66) {
            Rect rect2 = this.r;
            zR = (viewFindFocus == null || w(rect2, viewFindNextFocus).left > w(rect2, viewFindFocus).left) ? viewFindNextFocus.requestFocus() : s();
        }
        if (zR) {
            playSoundEffect(SoundEffectConstants.getContantForFocusDirection(i));
        }
        return zR;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected boolean q(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            int childCount = viewGroup.getChildCount();
            while (true) {
                childCount--;
                if (childCount < 0) {
                    break;
                }
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && q(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean r() throws Resources.NotFoundException {
        int i = this.c;
        if (i <= 0) {
            return false;
        }
        l(i - 1, true);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewGroup, android.view.ViewManager
    public final void removeView(View view) {
        if (this.A) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean s() throws Resources.NotFoundException {
        if (this.b == null || this.c >= r0.j() - 1) {
            return false;
        }
        l(this.c + 1, true);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void t(Context context) {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        this.v = new Scroller(context, m);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.H = viewConfiguration.getScaledPagingTouchSlop();
        this.P = (int) (400.0f * f);
        this.Q = viewConfiguration.getScaledMaximumFlingVelocity();
        this.f = new EdgeEffect(context);
        this.g = new EdgeEffect(context);
        this.R = (int) (25.0f * f);
        this.S = (int) (f + f);
        this.F = (int) (f * 16.0f);
        ley.p(this, new ppc(this));
        if (getImportantForAccessibility() == 0) {
            setImportantForAccessibility(1);
        }
        len.k(this, new poy(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void u(int i, float f) {
        int iMax;
        int width;
        int left;
        if (this.V > 0) {
            int scrollX = getScrollX();
            int paddingLeft = getPaddingLeft();
            int paddingRight = getPaddingRight();
            int width2 = getWidth();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                ppb ppbVar = (ppb) childAt.getLayoutParams();
                if (ppbVar.a) {
                    int i3 = ppbVar.b & 7;
                    if (i3 != 1) {
                        if (i3 == 3) {
                            width = childAt.getWidth() + paddingLeft;
                        } else if (i3 != 5) {
                            width = paddingLeft;
                        } else {
                            iMax = (width2 - paddingRight) - childAt.getMeasuredWidth();
                            paddingRight += childAt.getMeasuredWidth();
                        }
                        left = (paddingLeft + scrollX) - childAt.getLeft();
                        if (left != 0) {
                            childAt.offsetLeftAndRight(left);
                        }
                        paddingLeft = width;
                    } else {
                        iMax = Math.max((width2 - childAt.getMeasuredWidth()) / 2, paddingLeft);
                    }
                    int i4 = iMax;
                    width = paddingLeft;
                    paddingLeft = i4;
                    left = (paddingLeft + scrollX) - childAt.getLeft();
                    if (left != 0) {
                    }
                    paddingLeft = width;
                }
            }
        }
        List list = this.W;
        if (list != null) {
            int size = list.size();
            for (int i5 = 0; i5 < size; i5++) {
                ppd ppdVar = (ppd) this.W.get(i5);
                if (ppdVar != null) {
                    ppdVar.c(i, f);
                }
            }
        }
        if (this.k != null) {
            int scrollX2 = getScrollX();
            int childCount2 = getChildCount();
            for (int i6 = 0; i6 < childCount2; i6++) {
                View childAt2 = getChildAt(i6);
                if (!((ppb) childAt2.getLayoutParams()).a) {
                    float left2 = (childAt2.getLeft() - scrollX2) / v();
                    if (left2 < 0.0f || left2 >= 1.0f) {
                        childAt2.setTranslationX(0.0f);
                        childAt2.setAlpha(1.0f);
                        childAt2.setScaleX(1.0f);
                        childAt2.setScaleY(1.0f);
                    } else {
                        childAt2.setTranslationX((-left2) * childAt2.getWidth());
                        childAt2.setAlpha(Math.max(0.0f, 1.0f - left2));
                        float fMax = Math.max(0.0f, 1.0f - (left2 * 0.3f));
                        childAt2.setScaleX(fMax);
                        childAt2.setScaleY(fMax);
                    }
                }
            }
        }
        this.U = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    @Override // android.view.ViewGroup
    protected final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ppb();
    }

    public ViewPager(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.p = new ArrayList();
        this.q = new ppa();
        this.r = new Rect();
        this.s = -1;
        this.t = null;
        this.u = null;
        this.y = -3.4028235E38f;
        this.z = Float.MAX_VALUE;
        this.e = 1;
        this.I = true;
        this.N = -1;
        this.T = true;
        this.ab = new pox(this);
        this.ac = 0;
        t(context);
    }
}
