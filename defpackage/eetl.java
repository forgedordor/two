package defpackage;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.sidesheet.SideSheetBehavior;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eetl extends ljm {
    final /* synthetic */ SideSheetBehavior a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eetl(SideSheetBehavior sideSheetBehavior) {
        this.a = sideSheetBehavior;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ljm
    public final int a(View view) {
        SideSheetBehavior sideSheetBehavior = this.a;
        return sideSheetBehavior.f + sideSheetBehavior.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ljm
    public final void c(int i) {
        if (i == 1) {
            SideSheetBehavior sideSheetBehavior = this.a;
            if (sideSheetBehavior.b) {
                sideSheetBehavior.w(1);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0025  */
    @Override // defpackage.ljm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(View view, float f, float f2) {
        SideSheetBehavior sideSheetBehavior = this.a;
        int i = 3;
        if (!sideSheetBehavior.a.l(f)) {
            if (sideSheetBehavior.a.o(view, f)) {
                if (sideSheetBehavior.a.n(f, f2) || sideSheetBehavior.a.m(view)) {
                    i = 5;
                }
            } else if (f == 0.0f || !eeth.a(f, f2)) {
                int left = view.getLeft();
                if (Math.abs(left - sideSheetBehavior.t()) >= Math.abs(left - sideSheetBehavior.a.d())) {
                }
            }
        }
        sideSheetBehavior.y(view, i, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ljm
    public final boolean e(View view, int i) {
        WeakReference weakReference;
        SideSheetBehavior sideSheetBehavior = this.a;
        return (sideSheetBehavior.c == 1 || (weakReference = sideSheetBehavior.j) == null || weakReference.get() != view) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ljm
    public final int f(View view, int i) {
        SideSheetBehavior sideSheetBehavior = this.a;
        return kzz.b(i, sideSheetBehavior.a.f(), sideSheetBehavior.a.e());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ljm
    public final int g(View view, int i) {
        return view.getTop();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ljm
    public final void i(View view, int i, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        SideSheetBehavior sideSheetBehavior = this.a;
        View viewU = sideSheetBehavior.u();
        if (viewU != null && (marginLayoutParams = (ViewGroup.MarginLayoutParams) viewU.getLayoutParams()) != null) {
            sideSheetBehavior.a.k(marginLayoutParams, view.getLeft(), view.getRight());
            viewU.setLayoutParams(marginLayoutParams);
        }
        Set set = sideSheetBehavior.k;
        if (set.isEmpty()) {
            return;
        }
        sideSheetBehavior.a.p();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            ((eetf) it.next()).a();
        }
    }
}
