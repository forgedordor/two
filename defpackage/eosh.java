package defpackage;

import defpackage.eooi;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eosh extends eooi.f implements Runnable {
    private final Runnable a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eosh(Runnable runnable) {
        runnable.getClass();
        this.a = runnable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eooi
    protected final String gu() {
        return "task=[" + this.a.toString() + "]";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.run();
        } catch (Throwable th) {
            setException(th);
            throw th;
        }
    }
}
