package defpackage;

import android.view.View;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class acqt implements View.OnAttachStateChangeListener {
    final /* synthetic */ acrt a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public acqt(acrt acrtVar) {
        this.a = acrtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        acrt acrtVar = this.a;
        acrt.e(acrtVar.b).getViewTreeObserver().removeOnGlobalLayoutListener(acrtVar.ba);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }
}
