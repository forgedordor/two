package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eemz extends AnimatorListenerAdapter {
    final /* synthetic */ eena a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eemz(eena eenaVar) {
        this.a = eenaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        eena eenaVar = this.a;
        eenaVar.a.setTranslationY(0.0f);
        eenaVar.g(0.0f);
    }
}
