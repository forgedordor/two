package defpackage;

import android.media.ImageWriter;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: PG */
/* loaded from: classes.dex */
final class aty {
    public ImageWriter a;
    public final AtomicBoolean b = new AtomicBoolean(true);
    public final Executor c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aty(Executor executor) {
        this.c = executor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        this.b.set(false);
    }
}
