package defpackage;

import java.util.concurrent.Executor;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class egpb implements Runnable {
    public eooy a;
    public Executor b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egpb(eooy eooyVar, Executor executor) {
        this.a = eooyVar;
        executor.getClass();
        this.b = executor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.a = null;
        this.b = null;
    }
}
