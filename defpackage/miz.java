package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class miz extends Thread {
    final /* synthetic */ mja a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public miz(mja mjaVar) {
        super("ExoPlayer:SimpleDecoder");
        this.a = mjaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        do {
            try {
            } catch (InterruptedException e) {
                throw new IllegalStateException(e);
            }
        } while (this.a.o());
    }
}
