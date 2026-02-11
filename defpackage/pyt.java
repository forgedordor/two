package defpackage;

import android.graphics.Point;
import android.view.Display;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pyt {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Point a(Display display) {
        Point point = new Point();
        display.getRealSize(point);
        return point;
    }
}
