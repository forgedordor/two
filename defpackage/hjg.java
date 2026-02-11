package defpackage;

import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityManager$AccessibilityServicesStateChangeListener;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hjg implements AccessibilityManager$AccessibilityServicesStateChangeListener {
    public final hox a;
    public final hox b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hjg() {
        hsi hsiVar = hsi.a;
        this.a = new hpl(false, hsiVar);
        this.b = new hpl(false, hsiVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(boolean z) {
        this.a.b(Boolean.valueOf(z));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(boolean z) {
        this.b.b(Boolean.valueOf(z));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void onAccessibilityServicesStateChanged(AccessibilityManager accessibilityManager) {
        a(hji.c(accessibilityManager));
        b(hji.d(accessibilityManager));
    }
}
