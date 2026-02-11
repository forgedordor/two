package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityManager;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jii implements View.OnAttachStateChangeListener {
    final /* synthetic */ jir a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jii(jir jirVar) {
        this.a = jirVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        jir jirVar = this.a;
        AccessibilityManager accessibilityManager = jirVar.d;
        accessibilityManager.addAccessibilityStateChangeListener(jirVar.e);
        accessibilityManager.addTouchExplorationStateChangeListener(jirVar.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        jir jirVar = this.a;
        jirVar.h.removeCallbacks(jirVar.E);
        AccessibilityManager accessibilityManager = jirVar.d;
        accessibilityManager.removeAccessibilityStateChangeListener(jirVar.e);
        accessibilityManager.removeTouchExplorationStateChangeListener(jirVar.f);
    }
}
