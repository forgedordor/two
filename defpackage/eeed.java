package defpackage;

import android.view.View;
import com.google.android.material.behavior.SwipeDismissBehavior;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eeed implements lhs {
    final /* synthetic */ SwipeDismissBehavior a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eeed(SwipeDismissBehavior swipeDismissBehavior) {
        this.a = swipeDismissBehavior;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0036  */
    @Override // defpackage.lhs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(View view) {
        int width;
        eeuf eeufVar;
        SwipeDismissBehavior swipeDismissBehavior = this.a;
        boolean z = false;
        if (!swipeDismissBehavior.t(view)) {
            return false;
        }
        boolean z2 = view.getLayoutDirection() == 1;
        int i = swipeDismissBehavior.c;
        if (i == 0) {
            if (z2) {
                width = -view.getWidth();
            }
            int[] iArr = ley.a;
            view.offsetLeftAndRight(width);
            view.setAlpha(0.0f);
            eeufVar = swipeDismissBehavior.f;
            if (eeufVar != null) {
                eeufVar.a(view);
            }
            return true;
        }
        z = z2;
        if (i != 1 || z) {
            width = view.getWidth();
        }
        int[] iArr2 = ley.a;
        view.offsetLeftAndRight(width);
        view.setAlpha(0.0f);
        eeufVar = swipeDismissBehavior.f;
        if (eeufVar != null) {
        }
        return true;
    }
}
