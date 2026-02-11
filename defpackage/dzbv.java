package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.google.android.libraries.onegoogle.popovercontainer.ExpandableDialogView;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzbv extends AnimatorListenerAdapter {
    final /* synthetic */ ExpandableDialogView a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dzbv(ExpandableDialogView expandableDialogView) {
        this.a = expandableDialogView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        ExpandableDialogView expandableDialogView = this.a;
        expandableDialogView.requestLayout();
        expandableDialogView.p(0.0f);
    }
}
