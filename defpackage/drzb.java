package defpackage;

import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.view.View;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class drzb {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        eksp ekspVar = drua.a;
        new RectF();
        new Matrix();
        new Matrix();
        new Matrix();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(View view, boolean z) {
        if (Build.VERSION.SDK_INT >= 35) {
            view.setRequestedFrameRate(true != z ? Float.NaN : -4.0f);
        }
    }
}
