package defpackage;

import android.view.ViewTreeObserver;

/* compiled from: PG */
/* loaded from: classes.dex */
final class rk implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ ru a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rk(ru ruVar) {
        this.a = ruVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ru ruVar = this.a;
        if (!ruVar.b.x()) {
            ruVar.b();
        }
        ViewTreeObserver viewTreeObserver = ruVar.getViewTreeObserver();
        if (viewTreeObserver != null) {
            viewTreeObserver.removeOnGlobalLayoutListener(this);
        }
    }
}
