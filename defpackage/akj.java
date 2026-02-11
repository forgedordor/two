package defpackage;

import android.os.Looper;
import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class akj extends akm {
    public static final Executor a = new akh();
    public static final Executor b = new aki();
    private static volatile akj d;
    public final akm c;
    private final akm e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private akj() {
        akl aklVar = new akl();
        this.e = aklVar;
        this.c = aklVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static akj a() {
        if (d == null) {
            synchronized (akj.class) {
                if (d == null) {
                    d = new akj();
                }
            }
        }
        return d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.akm
    public final void b(Runnable runnable) {
        akm akmVar = this.c;
        akl aklVar = (akl) akmVar;
        if (aklVar.c == null) {
            synchronized (aklVar.a) {
                if (((akl) akmVar).c == null) {
                    ((akl) akmVar).c = akl.a(Looper.getMainLooper());
                }
            }
        }
        aklVar.c.post(runnable);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.akm
    public final boolean c() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }
}
