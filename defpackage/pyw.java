package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.WindowManager;
import android.view.WindowMetrics;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pyw implements pyv {
    public static final pyw a = new pyw();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private pyw() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pyv
    public final pxd a(Activity activity, pyq pyqVar) {
        return new pxd(new prj(pyj.a.a().a(activity)), pyqVar.a(activity));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pyv
    public final pxd b(Context context, pyq pyqVar) {
        WindowManager windowManager = (WindowManager) context.getSystemService(WindowManager.class);
        float f = context.getResources().getDisplayMetrics().density;
        Rect bounds = windowManager.getCurrentWindowMetrics().getBounds();
        bounds.getClass();
        return new pxd(bounds, f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pyv
    public final pxd c(WindowMetrics windowMetrics, float f) {
        Rect bounds = windowMetrics.getBounds();
        bounds.getClass();
        return new pxd(bounds, f);
    }
}
