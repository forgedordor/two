package defpackage;

import android.support.v7.widget.ActivityChooserView;
import android.view.ViewTreeObserver;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class qe implements ViewTreeObserver.OnGlobalLayoutListener {
    final /* synthetic */ ActivityChooserView a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public qe(ActivityChooserView activityChooserView) {
        this.a = activityChooserView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        ActivityChooserView activityChooserView = this.a;
        if (activityChooserView.c()) {
            if (!activityChooserView.isShown()) {
                activityChooserView.a().m();
                return;
            }
            activityChooserView.a().v();
            lco lcoVar = activityChooserView.h;
            if (lcoVar != null) {
                lcoVar.subUiVisibilityChanged(true);
            }
        }
    }
}
