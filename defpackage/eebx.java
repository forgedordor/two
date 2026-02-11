package defpackage;

import android.graphics.Rect;
import android.view.View;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eebx {
    public static final Rect a = new Rect();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(View view, View view2, int i, int i2, int i3) {
        if (view2 == null) {
            return;
        }
        view2.post(new eebw(view, view2, i, i2, i3));
    }
}
