package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class egpu implements Runnable {
    final List a = new ArrayList();
    Runnable b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        ecem.c();
        Runnable runnable = this.b;
        if (runnable != null) {
            runnable.run();
        }
    }
}
