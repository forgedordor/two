package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eepl extends AnimatorListenerAdapter {
    final /* synthetic */ eepn a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eepl(eepn eepnVar) {
        this.a = eepnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
        super.onAnimationRepeat(animator);
        eepn eepnVar = this.a;
        eepnVar.c = (eepnVar.c + 1) % eepnVar.b.e.length;
        eepnVar.d = true;
    }
}
