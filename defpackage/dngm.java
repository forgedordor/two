package defpackage;

import android.util.Size;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dngm {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Size a(Size size, int i) {
        return i % 180 != 0 ? new Size(size.getHeight(), size.getWidth()) : size;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean b(Size size) {
        return size.getWidth() > 0 && size.getHeight() > 0;
    }
}
