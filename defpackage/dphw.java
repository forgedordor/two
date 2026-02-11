package defpackage;

import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dphw {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Point a(View view) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        return new Point(iArr[0], iArr[1]);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fdpl b(View view) {
        return new fdpb(new dphp(view, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fdpl c(View view) {
        view.getClass();
        return fdqq.a(new dphs(b(view)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final fdpl d(View view) {
        view.getClass();
        return fdqq.a(new dphv(b(view)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void e(final View view, View view2) {
        view.getClass();
        ldn ldnVar = new ldn() { // from class: dphi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ldn
            public final lgt ez(View view3, lgt lgtVar) {
                view3.getClass();
                int i = lgtVar.f(2).e;
                View view4 = view;
                view4.setPadding(view4.getPaddingLeft(), view4.getPaddingTop(), view4.getPaddingRight(), i);
                return lgtVar;
            }
        };
        int[] iArr = ley.a;
        len.k(view2, ldnVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void f(ViewGroup viewGroup, int i) {
        viewGroup.getClass();
        viewGroup.setAccessibilityTraversalAfter(i);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean g(View view) {
        return view.getResources().getConfiguration().getLayoutDirection() == 1;
    }
}
