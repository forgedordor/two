package defpackage;

import android.graphics.Rect;
import android.view.View;

/* compiled from: PG */
/* loaded from: classes.dex */
final class kny extends knz {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.knz
    public final void a(View view, int i, int i2) {
        view.setSystemGestureExclusionRects(fcva.i(new Rect(0, 0, i, i2)));
    }
}
