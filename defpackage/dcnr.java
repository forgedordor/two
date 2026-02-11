package defpackage;

import android.os.Process;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class dcnr implements Runnable {
    private final Runnable a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dcnr(Runnable runnable) {
        this.a = runnable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(0);
        this.a.run();
    }
}
