package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eumo extends AnimatorListenerAdapter {
    final /* synthetic */ eumy a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eumo(eumy eumyVar) {
        this.a = eumyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        eumy eumyVar = this.a;
        eumyVar.c.dismiss();
        eumyVar.f.removeAllViews();
    }
}
