package defpackage;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class plw extends pmx {
    private static final String[] v = {"android:changeBounds:bounds", "android:changeBounds:clip", "android:changeBounds:parent", "android:changeBounds:windowX", "android:changeBounds:windowY"};
    private static final Property w = new plo(PointF.class);
    private static final Property x = new plp(PointF.class);
    private static final Property y = new plq(PointF.class);
    private static final Property z = new plr(PointF.class);
    private static final Property A = new pls(PointF.class);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void f(pnh pnhVar) {
        View view = pnhVar.b;
        if (!view.isLaidOut() && view.getWidth() == 0 && view.getHeight() == 0) {
            return;
        }
        Map map = pnhVar.a;
        map.put("android:changeBounds:bounds", new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
        map.put("android:changeBounds:parent", pnhVar.b.getParent());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v9, resolved type: android.animation.AnimatorSet */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    @Override // defpackage.pmx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Animator a(ViewGroup viewGroup, pnh pnhVar, pnh pnhVar2) {
        int i;
        int i2;
        ObjectAnimator objectAnimatorA;
        if (pnhVar == null || pnhVar2 == null) {
            return null;
        }
        Map map = pnhVar.a;
        ViewGroup viewGroup2 = (ViewGroup) map.get("android:changeBounds:parent");
        Map map2 = pnhVar2.a;
        ViewGroup viewGroup3 = (ViewGroup) map2.get("android:changeBounds:parent");
        if (viewGroup2 == null || viewGroup3 == null) {
            return null;
        }
        View view = pnhVar2.b;
        Rect rect = (Rect) map.get("android:changeBounds:bounds");
        Rect rect2 = (Rect) map2.get("android:changeBounds:bounds");
        int i3 = rect.left;
        int i4 = rect2.left;
        int i5 = rect.top;
        int i6 = rect2.top;
        int i7 = rect.right;
        int i8 = rect2.right;
        int i9 = rect.bottom;
        int i10 = rect2.bottom;
        int i11 = i7 - i3;
        int i12 = i9 - i5;
        int i13 = i8 - i4;
        int i14 = i10 - i6;
        Rect rect3 = (Rect) map.get("android:changeBounds:clip");
        Rect rect4 = (Rect) map2.get("android:changeBounds:clip");
        if (i11 != 0) {
            if (i12 == 0) {
                i12 = 0;
                if (i13 != 0) {
                }
            }
            if (i3 == i4) {
                if (i7 == i8) {
                    i2++;
                    i = i14;
                }
            }
        } else if (i13 != 0) {
            i = i14;
            i2 = 0;
        } else if (i14 == 0) {
            i = 0;
            i2 = 0;
        } else {
            i2 = (i3 == i4 || i5 != i6) ? 1 : 0;
            if (i7 == i8 || i9 != i10) {
                i2++;
            }
            i = i14;
        }
        if ((rect3 != null && !rect3.equals(rect4)) || (rect3 == null && rect4 != null)) {
            i2++;
        }
        int i15 = i2;
        if (i15 <= 0) {
            return null;
        }
        pnn.b(view, i3, i5, i7, i9);
        if (i15 == 2) {
            float f = i6;
            float f2 = i4;
            float f3 = i5;
            float f4 = i3;
            if (i11 == i13 && i12 == i) {
                objectAnimatorA = pmf.a(view, A, this.r.a(f4, f3, f2, f));
            } else {
                float f5 = i7;
                plv plvVar = new plv(view);
                ObjectAnimator objectAnimatorA2 = pmf.a(plvVar, w, this.r.a(f4, f3, f2, f));
                ObjectAnimator objectAnimatorA3 = pmf.a(plvVar, x, this.r.a(f5, i9, i8, i10));
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorA2, objectAnimatorA3);
                animatorSet.addListener(new plt(plvVar));
                objectAnimatorA = animatorSet;
            }
        } else if (i3 == i4 && i5 == i6) {
            objectAnimatorA = pmf.a(view, y, this.r.a(i7, i9, i8, i10));
        } else {
            objectAnimatorA = pmf.a(view, z, this.r.a(i3, i5, i4, i6));
        }
        if (view.getParent() instanceof ViewGroup) {
            ViewGroup viewGroup4 = (ViewGroup) view.getParent();
            pnk.a(viewGroup4, true);
            j().F(new plu(viewGroup4));
        }
        return objectAnimatorA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final void b(pnh pnhVar) {
        f(pnhVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final void c(pnh pnhVar) {
        f(pnhVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final boolean d() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmx
    public final String[] e() {
        return v;
    }
}
