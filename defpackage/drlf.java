package defpackage;

import android.os.Process;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class drlf extends Thread {
    final /* synthetic */ drlg a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public drlf(drlg drlgVar, Runnable runnable, String str) {
        super(runnable, str);
        this.a = drlgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001b A[Catch: all -> 0x0048, DONT_GENERATE, FINALLY_INSNS, TRY_LEAVE, TryCatch #1 {all -> 0x0048, blocks: (B:6:0x0013, B:8:0x0017, B:10:0x001b), top: B:18:0x0013 }] */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws SecurityException, IllegalArgumentException {
        drlg drlgVar = this.a;
        drlgVar.c.b();
        Process.setThreadPriority(drlgVar.b);
        try {
            super.run();
        } finally {
            try {
            } finally {
            }
        }
    }
}
