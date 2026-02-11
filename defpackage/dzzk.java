package defpackage;

import java.util.concurrent.Executor;
import java.util.logging.Level;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dzzk {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void a(final Level level, Executor executor, final Throwable th, final String str, final Object... objArr) {
        executor.execute(eiid.k(new Runnable() { // from class: dzzi
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                ((ekrd) ((ekrd) dzzj.a.a(level).g(th)).h("com/google/android/libraries/phenotype/client/Phlogger", "logInternal", 49, "Phlogger.java")).P(str, objArr);
            }
        }));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final void b(Level level, Executor executor, String str, Object... objArr) {
        a(level, executor, null, str, objArr);
    }
}
