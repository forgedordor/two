package defpackage;

import android.os.Process;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lbg extends Thread {
    private final int a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lbg(Runnable runnable) {
        super(runnable, "fonts-androidx");
        this.a = 10;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(this.a);
        super.run();
    }
}
