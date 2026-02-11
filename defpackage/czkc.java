package defpackage;

import android.app.Activity;
import android.content.res.Resources;
import android.graphics.Point;
import android.support.constraint.Guideline;
import android.view.ViewGroup;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes3.dex */
public class czkc {
    protected final Activity a;
    final int b;
    public float c;
    protected final boolean d;
    private final Guideline e;
    private final Guideline f;
    private int g;
    private final int h;
    private final int i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public czkc(Activity activity, ViewGroup viewGroup, Guideline guideline, Guideline guideline2, boolean z) {
        this.a = activity;
        this.e = guideline;
        this.f = guideline2;
        this.b = (int) activity.getResources().getDimension(R.dimen.camera_ui_max_edge_spacing);
        this.g = activity.getWindowManager().getDefaultDisplay().getRotation() * 90;
        this.h = Math.min(viewGroup.getWidth(), viewGroup.getHeight());
        this.i = Math.max(viewGroup.getWidth(), viewGroup.getHeight());
        this.d = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static Point e(float f, int i, int i2) {
        float f2 = i;
        float f3 = i2;
        return f < f2 / f3 ? new Point((int) (f3 * f), i2) : new Point(i, (int) (f2 / f));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(int i) throws Resources.NotFoundException {
        int iB = b(i) / 2;
        Activity activity = this.a;
        int iC = dakl.c(activity);
        int i2 = this.b;
        int iC2 = cqch.c(iB, iC, i2);
        int iC3 = craf.e(activity, this.d) ? 0 : cqch.c(iB, dakl.b(activity), i2);
        int i3 = i % 180;
        int i4 = this.h;
        int i5 = this.i;
        Math.min((i3 != 0 ? i5 - e(this.c, i5, i4).x : i4 - e(this.c, i4, i5).x) / 2, i2);
        if (i == 0) {
            d(iC2, iC3);
        } else if (i == 90) {
            d(iC2, 0);
        } else if (i != 180) {
            if (i != 270) {
                cqaz.c(a.g(i, "Invalid rotation "));
            } else {
                d(iC2, 0);
            }
        }
        this.g = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final int b(int i) {
        int i2 = this.h;
        int i3 = this.i;
        return i % 180 != 0 ? i2 - e(this.c, i3, i2).y : i3 - e(this.c, i2, i3).y;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void c() throws Resources.NotFoundException {
        a(this.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void d(int i, int i2) {
        Guideline guideline = this.e;
        if (guideline != null) {
            dajh.a(guideline, i);
        }
        Guideline guideline2 = this.f;
        if (guideline2 != null) {
            dajh.b(guideline2, i2);
        }
    }
}
