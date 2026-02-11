package defpackage;

import android.content.res.Resources;
import android.os.SystemClock;
import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.lang.ref.WeakReference;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eeen extends ljm {
    final /* synthetic */ BottomSheetBehavior a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eeen(BottomSheetBehavior bottomSheetBehavior) {
        this.a = bottomSheetBehavior;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ljm
    public final void c(int i) throws Resources.NotFoundException {
        if (i == 1) {
            BottomSheetBehavior bottomSheetBehavior = this.a;
            if (bottomSheetBehavior.w) {
                bottomSheetBehavior.F(1);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    @Override // defpackage.ljm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(View view, float f, float f2) throws Resources.NotFoundException {
        int i = 6;
        if (f2 < 0.0f) {
            BottomSheetBehavior bottomSheetBehavior = this.a;
            if (bottomSheetBehavior.a) {
                i = 3;
            } else {
                int top = view.getTop();
                SystemClock.uptimeMillis();
                if (top <= bottomSheetBehavior.q) {
                }
            }
        } else {
            BottomSheetBehavior bottomSheetBehavior2 = this.a;
            if (bottomSheetBehavior2.u && bottomSheetBehavior2.K(view, f2)) {
                if ((Math.abs(f) < Math.abs(f2) && f2 > bottomSheetBehavior2.b) || view.getTop() > (bottomSheetBehavior2.A + bottomSheetBehavior2.t()) / 2) {
                    i = 5;
                } else if (bottomSheetBehavior2.a || Math.abs(view.getTop() - bottomSheetBehavior2.t()) < Math.abs(view.getTop() - bottomSheetBehavior2.q)) {
                }
            } else if (f2 == 0.0f || Math.abs(f) > Math.abs(f2)) {
                int top2 = view.getTop();
                if (!bottomSheetBehavior2.a) {
                    int i2 = bottomSheetBehavior2.q;
                    if (top2 < i2) {
                        if (top2 < Math.abs(top2 - bottomSheetBehavior2.s)) {
                        }
                    } else if (Math.abs(top2 - i2) >= Math.abs(top2 - bottomSheetBehavior2.s)) {
                    }
                } else if (Math.abs(top2 - bottomSheetBehavior2.p) >= Math.abs(top2 - bottomSheetBehavior2.s)) {
                    i = 4;
                }
            } else if (!bottomSheetBehavior2.a) {
                int top3 = view.getTop();
                if (Math.abs(top3 - bottomSheetBehavior2.q) >= Math.abs(top3 - bottomSheetBehavior2.s)) {
                }
            }
        }
        this.a.H(view, i, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ljm
    public final boolean e(View view, int i) {
        BottomSheetBehavior bottomSheetBehavior = this.a;
        int i2 = bottomSheetBehavior.x;
        if (i2 == 1 || bottomSheetBehavior.G) {
            return false;
        }
        if (i2 == 3 && bottomSheetBehavior.F == i) {
            WeakReference weakReference = bottomSheetBehavior.C;
            View view2 = weakReference != null ? (View) weakReference.get() : null;
            if (view2 != null && view2.canScrollVertically(-1)) {
                return false;
            }
        }
        SystemClock.uptimeMillis();
        WeakReference weakReference2 = bottomSheetBehavior.B;
        return weakReference2 != null && weakReference2.get() == view;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ljm
    public final int f(View view, int i) {
        return view.getLeft();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ljm
    public final int g(View view, int i) {
        return kzz.b(i, this.a.t(), h());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ljm
    public final int h() {
        BottomSheetBehavior bottomSheetBehavior = this.a;
        return bottomSheetBehavior.J() ? bottomSheetBehavior.A : bottomSheetBehavior.s;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ljm
    public final void i(View view, int i, int i2) {
        this.a.y(i2);
    }
}
