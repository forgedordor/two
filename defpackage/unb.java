package defpackage;

import android.view.View;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class unb implements View.OnAttachStateChangeListener {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        if ((view instanceof cukz) && view.getVisibility() == 0) {
            ((cukz) view).e();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
