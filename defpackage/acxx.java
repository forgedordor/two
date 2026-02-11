package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.airbnb.lottie.LottieAnimationView;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class acxx extends AnimatorListenerAdapter {
    final /* synthetic */ acxy a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public acxx(acxy acxyVar) {
        this.a = acxyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        acxy acxyVar = this.a;
        acxyVar.s.setVisibility(8);
        LottieAnimationView lottieAnimationView = acxyVar.t;
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.l(-1);
        lottieAnimationView.d();
    }
}
