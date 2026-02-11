package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eeom extends AnimatorListenerAdapter {
    final /* synthetic */ eeoq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eeom(eeoq eeoqVar) {
        this.a = eeoqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        eeoq eeoqVar = this.a;
        eeoqVar.f = (eeoqVar.f + 4) % eeoqVar.e.e.length;
    }
}
