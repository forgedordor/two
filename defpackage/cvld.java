package defpackage;

import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cvld extends View.AccessibilityDelegate {
    final /* synthetic */ cvle a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvld(cvle cvleVar) {
        this.a = cvleVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        cvle cvleVar = this.a;
        cvleVar.d.get();
        accessibilityNodeInfo.addAction(new AccessibilityNodeInfo.AccessibilityAction(32, cvleVar.c.getString(R.string.scheduled_send_long_click_accessibility_description)));
    }
}
