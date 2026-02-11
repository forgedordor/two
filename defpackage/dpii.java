package defpackage;

import android.view.View;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dpii implements Runnable {
    final /* synthetic */ dpil a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dpii(dpil dpilVar) {
        this.a = dpilVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        View view;
        dpil dpilVar = this.a;
        if (!dpilVar.aF() || (view = dpilVar.Q) == null) {
            return;
        }
        view.requestLayout();
    }
}
