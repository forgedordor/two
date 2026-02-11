package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Parcelable;
import android.support.v7.widget.RecyclerView;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class wb {
    boolean A;
    public final boolean B;
    public final boolean C;
    public int D;
    public boolean E;
    public int F;
    public int G;
    public int H;
    public int I;
    private final zo a;
    private final zo b;
    sm t;
    public RecyclerView u;
    public final zp v;
    public final zp w;
    public wr x;
    public boolean y;
    public boolean z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wb() {
        vy vyVar = new vy(this);
        this.a = vyVar;
        vz vzVar = new vz(this);
        this.b = vzVar;
        this.v = new zp(vyVar);
        this.w = new zp(vzVar);
        this.y = false;
        this.z = false;
        this.A = false;
        this.B = true;
        this.C = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static wa aC(Context context, AttributeSet attributeSet, int i, int i2) {
        wa waVar = new wa();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, ma.a, i, i2);
        waVar.a = typedArrayObtainStyledAttributes.getInt(0, 1);
        waVar.b = typedArrayObtainStyledAttributes.getInt(10, 1);
        waVar.c = typedArrayObtainStyledAttributes.getBoolean(9, false);
        waVar.d = typedArrayObtainStyledAttributes.getBoolean(11, false);
        typedArrayObtainStyledAttributes.recycle();
        return waVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int ar(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i);
        int size = View.MeasureSpec.getSize(i);
        return mode != Integer.MIN_VALUE ? mode != 1073741824 ? Math.max(i2, i3) : size : Math.min(size, Math.max(i2, i3));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int at(int i, int i2, int i3, int i4, boolean z) {
        int iMax = Math.max(0, i - i3);
        if (z) {
            if (i4 < 0) {
                if (i4 != -1 || (i2 != Integer.MIN_VALUE && (i2 == 0 || i2 != 1073741824))) {
                    i2 = 0;
                    i4 = 0;
                } else {
                    i4 = iMax;
                }
            }
            i2 = 1073741824;
        } else if (i4 >= 0) {
            i2 = 1073741824;
        } else if (i4 != -1) {
            if (i4 == -2) {
                if (i2 == Integer.MIN_VALUE || i2 == 1073741824) {
                    i4 = iMax;
                    i2 = Integer.MIN_VALUE;
                } else {
                    i4 = iMax;
                    i2 = 0;
                }
            }
        }
        return View.MeasureSpec.makeMeasureSpec(i4, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean bk(int i, int i2, int i3) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (i3 > 0 && i != i3) {
            return false;
        }
        if (mode == Integer.MIN_VALUE) {
            return size >= i;
        }
        if (mode != 0) {
            return mode == 1073741824 && size == i;
        }
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int bo(View view) {
        return view.getBottom() + ((wc) view.getLayoutParams()).d.bottom;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int bp(View view) {
        return view.getLeft() - ((wc) view.getLayoutParams()).d.left;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int bq(View view) {
        Rect rect = ((wc) view.getLayoutParams()).d;
        return view.getMeasuredHeight() + rect.top + rect.bottom;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int br(View view) {
        Rect rect = ((wc) view.getLayoutParams()).d;
        return view.getMeasuredWidth() + rect.left + rect.right;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int bs(View view) {
        return view.getRight() + ((wc) view.getLayoutParams()).d.right;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int bt(View view) {
        return view.getTop() - ((wc) view.getLayoutParams()).d.top;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final int bu(View view) {
        return ((wc) view.getLayoutParams()).a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void bw(View view, int i, int i2, int i3, int i4) {
        Rect rect = ((wc) view.getLayoutParams()).d;
        view.layout(i + rect.left, i2 + rect.top, i3 - rect.right, i4 - rect.bottom);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void bx(View view, int i, int i2, int i3, int i4) {
        wc wcVar = (wc) view.getLayoutParams();
        Rect rect = wcVar.d;
        view.layout(i + rect.left + wcVar.leftMargin, i2 + rect.top + wcVar.topMargin, (i3 - rect.right) - wcVar.rightMargin, (i4 - rect.bottom) - wcVar.bottomMargin);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void c(View view, int i, boolean z) {
        wv wvVarK = RecyclerView.k(view);
        if (z || wvVarK.v()) {
            this.u.i.b(wvVarK);
        } else {
            this.u.i.g(wvVarK);
        }
        wc wcVar = (wc) view.getLayoutParams();
        if (wvVarK.B() || wvVarK.w()) {
            if (wvVarK.w()) {
                wvVarK.p();
            } else {
                wvVarK.i();
            }
            this.t.g(view, i, view.getLayoutParams(), false);
        } else if (view.getParent() == this.u) {
            int iC = this.t.c(view);
            if (i == -1) {
                i = this.t.a();
            }
            if (iC == -1) {
                throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.u.indexOfChild(view) + this.u.o());
            }
            if (iC != i) {
                wb wbVar = this.u.o;
                View viewAE = wbVar.aE(iC);
                if (viewAE == null) {
                    throw new IllegalArgumentException("Cannot move a child from non-existing index:" + iC + wbVar.u.toString());
                }
                wbVar.aM(iC);
                wc wcVar2 = (wc) viewAE.getLayoutParams();
                wv wvVarK2 = RecyclerView.k(viewAE);
                if (wvVarK2.v()) {
                    wbVar.u.i.b(wvVarK2);
                } else {
                    wbVar.u.i.g(wvVarK2);
                }
                wbVar.t.g(viewAE, i, wcVar2, wvVarK2.v());
            }
        } else {
            this.t.f(view, i, false);
            wcVar.e = true;
            wr wrVar = this.x;
            if (wrVar != null && wrVar.k && wrVar.k(view) == wrVar.g) {
                wrVar.l = view;
            }
        }
        if (wcVar.f) {
            wvVarK.a.invalidate();
            wcVar.f = false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int C(ws wsVar) {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int D(ws wsVar) {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int E(ws wsVar) {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int F(ws wsVar) {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int G(ws wsVar) {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int H(ws wsVar) {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Parcelable Q() {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public View T(int i) {
        int iAs = as();
        for (int i2 = 0; i2 < iAs; i2++) {
            View viewAE = aE(i2);
            wv wvVarK = RecyclerView.k(viewAE);
            if (wvVarK != null && wvVarK.gl() == i && !wvVarK.A() && (this.u.N.g || !wvVarK.v())) {
                return viewAE;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void U(String str) {
        RecyclerView recyclerView = this.u;
        if (recyclerView != null) {
            recyclerView.z(str);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void Y(AccessibilityEvent accessibilityEvent) {
        RecyclerView recyclerView = this.u;
        wj wjVar = recyclerView.e;
        ws wsVar = recyclerView.N;
        if (recyclerView == null || accessibilityEvent == null) {
            return;
        }
        boolean z = true;
        if (!recyclerView.canScrollVertically(1) && !this.u.canScrollVertically(-1) && !this.u.canScrollHorizontally(-1) && !this.u.canScrollHorizontally(1)) {
            z = false;
        }
        accessibilityEvent.setScrollable(z);
        vo voVar = this.u.n;
        if (voVar != null) {
            accessibilityEvent.setItemCount(voVar.a());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int aA() {
        RecyclerView recyclerView = this.u;
        if (recyclerView != null) {
            return recyclerView.getPaddingRight();
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int aB() {
        RecyclerView recyclerView = this.u;
        if (recyclerView != null) {
            return recyclerView.getPaddingTop();
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final View aD(View view) {
        View viewN;
        RecyclerView recyclerView = this.u;
        if (recyclerView == null || (viewN = recyclerView.n(view)) == null || this.t.k(viewN)) {
            return null;
        }
        return viewN;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final View aE(int i) {
        sm smVar = this.t;
        if (smVar != null) {
            return smVar.d(i);
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final View aF() {
        View focusedChild;
        RecyclerView recyclerView = this.u;
        if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.t.k(focusedChild)) {
            return null;
        }
        return focusedChild;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aG(View view) {
        aH(view, -1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aH(View view, int i) {
        c(view, i, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aI(View view) {
        aJ(view, -1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aJ(View view, int i) {
        c(view, i, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aK(View view, Rect rect) {
        RecyclerView recyclerView = this.u;
        if (recyclerView == null) {
            rect.set(0, 0, 0, 0);
        } else {
            rect.set(recyclerView.g(view));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aL(wj wjVar) {
        int iAs = as();
        while (true) {
            iAs--;
            if (iAs < 0) {
                return;
            }
            View viewAE = aE(iAs);
            wv wvVarK = RecyclerView.k(viewAE);
            if (!wvVarK.A()) {
                if (!wvVarK.t() || wvVarK.v() || this.u.n.b) {
                    aM(iAs);
                    wjVar.n(viewAE);
                    this.u.i.g(wvVarK);
                } else {
                    ba(iAs);
                    wjVar.m(wvVarK);
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aM(int i) {
        aE(i);
        this.t.h(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aN(RecyclerView recyclerView) {
        this.z = true;
        aS(recyclerView);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aO(RecyclerView recyclerView, wj wjVar) {
        this.z = false;
        X(recyclerView, wjVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void aP(View view, Rect rect) {
        RecyclerView.P(view, rect);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void aQ(int i) {
        RecyclerView recyclerView = this.u;
        if (recyclerView != null) {
            int iA = recyclerView.h.a();
            for (int i2 = 0; i2 < iA; i2++) {
                recyclerView.h.d(i2).offsetLeftAndRight(i);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void aR(int i) {
        RecyclerView recyclerView = this.u;
        if (recyclerView != null) {
            int iA = recyclerView.h.a();
            for (int i2 = 0; i2 < iA; i2++) {
                recyclerView.h.d(i2).offsetTopAndBottom(i);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aT(View view, lhg lhgVar) {
        wv wvVarK = RecyclerView.k(view);
        if (wvVarK == null || wvVarK.v() || this.t.k(wvVarK.a)) {
            return;
        }
        RecyclerView recyclerView = this.u;
        n(recyclerView.e, recyclerView.N, view, lhgVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aV() {
        int iAs = as();
        while (true) {
            iAs--;
            if (iAs < 0) {
                return;
            } else {
                this.t.j(iAs);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aW(wj wjVar) {
        int iAs = as();
        while (true) {
            iAs--;
            if (iAs < 0) {
                return;
            }
            if (!RecyclerView.k(aE(iAs)).A()) {
                aZ(iAs, wjVar);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aX(wj wjVar) {
        ArrayList arrayList = wjVar.a;
        int size = arrayList.size();
        for (int i = size - 1; i >= 0; i--) {
            View view = ((wv) arrayList.get(i)).a;
            wv wvVarK = RecyclerView.k(view);
            if (!wvVarK.A()) {
                wvVarK.n(false);
                if (wvVarK.x()) {
                    this.u.removeDetachedView(view, false);
                }
                vv vvVar = this.u.E;
                if (vvVar != null) {
                    vvVar.b(wvVarK);
                }
                wvVarK.n(true);
                wjVar.i(view);
            }
        }
        arrayList.clear();
        ArrayList arrayList2 = wjVar.b;
        if (arrayList2 != null) {
            arrayList2.clear();
        }
        if (size > 0) {
            this.u.invalidate();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aY(View view, wj wjVar) {
        sm smVar = this.t;
        int i = smVar.c;
        if (i == 1) {
            throw new IllegalStateException("Cannot call removeView(At) within removeView(At)");
        }
        if (i == 2) {
            throw new IllegalStateException("Cannot call removeView(At) within removeViewIfHidden");
        }
        try {
            smVar.c = 1;
            smVar.d = view;
            vm vmVar = smVar.e;
            int iB = vmVar.b(view);
            if (iB >= 0) {
                if (smVar.a.g(iB)) {
                    smVar.l(view);
                }
                vmVar.e(iB);
            }
            smVar.c = 0;
            smVar.d = null;
            wjVar.l(view);
        } catch (Throwable th) {
            smVar.c = 0;
            smVar.d = null;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void aZ(int i, wj wjVar) {
        View viewAE = aE(i);
        ba(i);
        wjVar.l(viewAE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void aa(int i) {
        int i2 = RecyclerView.aa;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean ae() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean af() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean ag() {
        return this.A;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean ai() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean ak() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void aq(RecyclerView recyclerView, int i) {
        Log.e("RecyclerView", "You must override smoothScrollToPosition to support smooth scrolling");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int as() {
        sm smVar = this.t;
        if (smVar != null) {
            return smVar.a();
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int au() {
        RecyclerView recyclerView = this.u;
        vo voVar = recyclerView != null ? recyclerView.n : null;
        if (voVar != null) {
            return voVar.a();
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int av() {
        return this.u.getLayoutDirection();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int aw() {
        RecyclerView recyclerView = this.u;
        int[] iArr = ley.a;
        return recyclerView.getMinimumHeight();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int ax() {
        RecyclerView recyclerView = this.u;
        int[] iArr = ley.a;
        return recyclerView.getMinimumWidth();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int ay() {
        RecyclerView recyclerView = this.u;
        if (recyclerView != null) {
            return recyclerView.getPaddingBottom();
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int az() {
        RecyclerView recyclerView = this.u;
        if (recyclerView != null) {
            return recyclerView.getPaddingLeft();
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void bA(int i, int i2) {
        this.u.fk(i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void bB(Runnable runnable) {
        RecyclerView recyclerView = this.u;
        if (recyclerView != null) {
            recyclerView.removeCallbacks(runnable);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final void bC() {
        this.A = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int bS(wj wjVar, ws wsVar) {
        RecyclerView recyclerView = this.u;
        if (recyclerView == null || recyclerView.n == null || !ae()) {
            return 1;
        }
        return this.u.n.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int bT(wj wjVar, ws wsVar) {
        RecyclerView recyclerView = this.u;
        if (recyclerView == null || recyclerView.n == null || !af()) {
            return 1;
        }
        return this.u.n.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wc bU(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof wc ? new wc((wc) layoutParams) : layoutParams instanceof ViewGroup.MarginLayoutParams ? new wc((ViewGroup.MarginLayoutParams) layoutParams) : new wc(layoutParams);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void ba(int i) {
        if (aE(i) != null) {
            this.t.j(i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void bb() {
        RecyclerView recyclerView = this.u;
        if (recyclerView != null) {
            recyclerView.requestLayout();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void bc() {
        this.y = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void bd(RecyclerView recyclerView) {
        be(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void be(int i, int i2) {
        this.H = View.MeasureSpec.getSize(i);
        int mode = View.MeasureSpec.getMode(i);
        this.F = mode;
        if (mode == 0 && !RecyclerView.a) {
            this.H = 0;
        }
        this.I = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i2);
        this.G = mode2;
        if (mode2 != 0 || RecyclerView.a) {
            return;
        }
        this.I = 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void bf(int i, int i2) {
        this.u.setMeasuredDimension(i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void bg(int i, int i2) {
        int iAs = as();
        if (iAs == 0) {
            this.u.fk(i, i2);
            return;
        }
        int i3 = Integer.MIN_VALUE;
        int i4 = Integer.MAX_VALUE;
        int i5 = Integer.MAX_VALUE;
        int i6 = Integer.MIN_VALUE;
        for (int i7 = 0; i7 < iAs; i7++) {
            View viewAE = aE(i7);
            Rect rect = this.u.l;
            aP(viewAE, rect);
            if (rect.left < i4) {
                i4 = rect.left;
            }
            if (rect.right > i3) {
                i3 = rect.right;
            }
            if (rect.top < i5) {
                i5 = rect.top;
            }
            if (rect.bottom > i6) {
                i6 = rect.bottom;
            }
        }
        this.u.l.set(i4, i5, i3, i6);
        q(this.u.l, i, i2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void bh(RecyclerView recyclerView) {
        if (recyclerView == null) {
            this.u = null;
            this.t = null;
            this.H = 0;
            this.I = 0;
        } else {
            this.u = recyclerView;
            this.t = recyclerView.h;
            this.H = recyclerView.getWidth();
            this.I = recyclerView.getHeight();
        }
        this.F = 1073741824;
        this.G = 1073741824;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void bi(wr wrVar) {
        wr wrVar2 = this.x;
        if (wrVar2 != null && wrVar != wrVar2 && wrVar2.k) {
            wrVar2.n();
        }
        this.x = wrVar;
        RecyclerView recyclerView = this.u;
        recyclerView.K.d();
        if (wrVar.m) {
            Log.w("RecyclerView", "An instance of " + wrVar.getClass().getSimpleName() + " was started more than once. Each instance of" + wrVar.getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
        }
        wrVar.h = recyclerView;
        wrVar.i = this;
        int i = wrVar.g;
        if (i == -1) {
            throw new IllegalArgumentException("Invalid target position");
        }
        RecyclerView recyclerView2 = wrVar.h;
        recyclerView2.N.a = i;
        wrVar.k = true;
        wrVar.j = true;
        wrVar.l = recyclerView2.o.T(wrVar.g);
        wrVar.h.K.b();
        wrVar.m = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean bj() {
        RecyclerView recyclerView = this.u;
        return recyclerView != null && recyclerView.j;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean bl() {
        wr wrVar = this.x;
        return wrVar != null && wrVar.k;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00ac, code lost:
    
        if (r2 != 0) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean bm(RecyclerView recyclerView, View view, Rect rect, boolean z, boolean z2) {
        int iAz = az();
        int iAB = aB();
        int iAA = this.H - aA();
        int iAy = this.I - ay();
        int left = (view.getLeft() + rect.left) - view.getScrollX();
        int top = (view.getTop() + rect.top) - view.getScrollY();
        int iWidth = rect.width() + left;
        int iHeight = rect.height() + top;
        int i = left - iAz;
        int i2 = top - iAB;
        int i3 = iHeight - iAy;
        int i4 = 0;
        int iMin = Math.min(0, i);
        int i5 = iWidth - iAA;
        int iMin2 = Math.min(0, i2);
        int iMax = Math.max(0, i5);
        int iMax2 = Math.max(0, i3);
        if (av() == 1) {
            iMin = iMax != 0 ? iMax : Math.max(iMin, i5);
        } else if (iMin == 0) {
            iMin = Math.min(i, iMax);
        }
        if (iMin2 == 0) {
            iMin2 = Math.min(i2, iMax2);
        }
        int i6 = new int[]{iMin, iMin2}[0];
        if (!z2) {
            if (i6 != 0) {
                i4 = i6;
            }
            if (z) {
                recyclerView.scrollBy(i4, iMin2);
            } else {
                recyclerView.ar(i4, iMin2);
            }
            return true;
        }
        View focusedChild = recyclerView.getFocusedChild();
        if (focusedChild != null) {
            int iAz2 = az();
            int iAB2 = aB();
            int iAA2 = this.H - aA();
            int iAy2 = this.I - ay();
            Rect rect2 = this.u.l;
            aP(focusedChild, rect2);
            if (rect2.left - i6 < iAA2 && rect2.right - i6 > iAz2 && rect2.top - iMin2 < iAy2 && rect2.bottom - iMin2 > iAB2) {
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean bn(View view, int i, int i2, wc wcVar) {
        return (!view.isLayoutRequested() && this.B && bk(view.getWidth(), i, wcVar.width) && bk(view.getHeight(), i2, wcVar.height)) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void bv(View view, Rect rect) {
        Matrix matrix;
        Rect rect2 = ((wc) view.getLayoutParams()).d;
        rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
        if (this.u != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
            RectF rectF = this.u.m;
            rectF.set(rect);
            matrix.mapRect(rectF);
            rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
        }
        rect.offset(view.getLeft(), view.getTop());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void by(View view) {
        wc wcVar = (wc) view.getLayoutParams();
        Rect rectG = this.u.g(view);
        int i = rectG.left + rectG.right;
        int i2 = rectG.top + rectG.bottom;
        int iAt = at(this.H, this.F, az() + aA() + wcVar.leftMargin + wcVar.rightMargin + i, wcVar.width, ae());
        int iAt2 = at(this.I, this.G, aB() + ay() + wcVar.topMargin + wcVar.bottomMargin + i2, wcVar.height, af());
        if (bn(view, iAt, iAt2, wcVar)) {
            view.measure(iAt, iAt2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int d(int i, wj wjVar, ws wsVar) {
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public int e(int i, wj wjVar, ws wsVar) {
        return 0;
    }

    public abstract wc f();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wc h(Context context, AttributeSet attributeSet) {
        return new wc(context, attributeSet);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public View j(View view, int i, wj wjVar, ws wsVar) {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void m(wj wjVar, ws wsVar, lhg lhgVar) {
        if (this.u.canScrollVertically(-1) || this.u.canScrollHorizontally(-1)) {
            lhgVar.h(8192);
            lhgVar.O(true);
            lhgVar.af();
        }
        if (this.u.canScrollVertically(1) || this.u.canScrollHorizontally(1)) {
            lhgVar.h(4096);
            lhgVar.O(true);
            lhgVar.af();
        }
        lhgVar.u(lhe.a(bT(wjVar, wsVar), bS(wjVar, wsVar), 0));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void n(wj wjVar, ws wsVar, View view, lhg lhgVar) {
        lhgVar.v(lhf.a(af() ? bu(view) : 0, 1, ae() ? bu(view) : 0, 1, false));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void o(wj wjVar, ws wsVar) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void q(Rect rect, int i, int i2) {
        bf(ar(i, rect.width() + az() + aA(), ax()), ar(i2, rect.height() + aB() + ay(), aw()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean t(wc wcVar) {
        return wcVar != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008c A[PHI: r0
      0x008c: PHI (r0v7 int) = (r0v4 int), (r0v17 int) binds: [B:26:0x007f, B:19:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean u(int i, Bundle bundle) {
        int iAB;
        int iAz;
        float f;
        RecyclerView recyclerView = this.u;
        wj wjVar = recyclerView.e;
        ws wsVar = recyclerView.N;
        if (recyclerView == null) {
            return false;
        }
        int iHeight = this.I;
        int iWidth = this.H;
        Rect rect = new Rect();
        if (this.u.getMatrix().isIdentity() && this.u.getGlobalVisibleRect(rect)) {
            iHeight = rect.height();
            iWidth = rect.width();
        }
        if (i == 4096) {
            iAB = this.u.canScrollVertically(1) ? (iHeight - aB()) - ay() : 0;
            if (this.u.canScrollHorizontally(1)) {
                iAz = (iWidth - az()) - aA();
            }
        } else if (i != 8192) {
            iAB = 0;
            iAz = 0;
        } else {
            iAB = this.u.canScrollVertically(-1) ? -((iHeight - aB()) - ay()) : 0;
            iAz = this.u.canScrollHorizontally(-1) ? -((iWidth - az()) - aA()) : 0;
        }
        if (iAB == 0) {
            if (iAz == 0) {
                return false;
            }
            iAB = 0;
        }
        if (bundle != null) {
            f = bundle.getFloat("androidx.core.view.accessibility.action.ARGUMENT_SCROLL_AMOUNT_FLOAT", 1.0f);
            if (f < 0.0f) {
                return false;
            }
        } else {
            f = 1.0f;
        }
        if (Float.compare(f, Float.POSITIVE_INFINITY) != 0) {
            if (Float.compare(1.0f, f) != 0 && Float.compare(0.0f, f) != 0) {
                iAB = (int) (iAB * f);
                iAz = (int) (iAz * f);
            }
            this.u.aM(iAz, iAB, null, true);
            return true;
        }
        RecyclerView recyclerView2 = this.u;
        if (recyclerView2.n == null) {
            return false;
        }
        if (i == 4096) {
            recyclerView2.at(r0.a() - 1);
            return true;
        }
        if (i != 8192) {
            return true;
        }
        recyclerView2.at(0);
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public boolean v() {
        return false;
    }

    public void bz() {
    }

    public void y() {
    }

    public void Z(Parcelable parcelable) {
    }

    public void aS(RecyclerView recyclerView) {
    }

    public void aU(int i) {
    }

    public void p(ws wsVar) {
    }

    public void A(int i, int i2) {
    }

    public void B(int i, int i2) {
    }

    public void X(RecyclerView recyclerView, wj wjVar) {
    }

    public void am(int i, tw twVar) {
    }

    public void x(int i, int i2) {
    }

    public void z(int i, int i2) {
    }

    public void al(int i, int i2, ws wsVar, tw twVar) {
    }
}
