package defpackage;

import android.view.accessibility.AccessibilityManager;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dihb implements hnx {
    final /* synthetic */ AccessibilityManager a;
    final /* synthetic */ fdap b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dihb(AccessibilityManager accessibilityManager, fdap fdapVar) {
        this.a = accessibilityManager;
        this.b = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnx
    public final void a() {
        AccessibilityManager accessibilityManager = this.a;
        if (accessibilityManager != null) {
            final fdap fdapVar = this.b;
            accessibilityManager.removeAccessibilityStateChangeListener(new AccessibilityManager.AccessibilityStateChangeListener() { // from class: dihc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                public final /* synthetic */ void onAccessibilityStateChanged(boolean z) {
                    fdapVar.invoke(Boolean.valueOf(z));
                }
            });
        }
    }
}
