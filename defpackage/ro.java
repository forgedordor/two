package defpackage;

import android.view.ViewTreeObserver;

/* compiled from: PG */
/* loaded from: classes.dex */
final class ro implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ rq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ro(rq rqVar) {
        this.a = rqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        rq rqVar = this.a;
        ru ruVar = rqVar.d;
        if (!ruVar.isAttachedToWindow() || !ruVar.getGlobalVisibleRect(rqVar.c)) {
            rqVar.m();
        } else {
            rqVar.n();
            super/*us*/.v();
        }
    }
}
