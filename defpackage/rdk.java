package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class rdk implements Runnable {
    final /* synthetic */ rtd a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rdk(rtd rtdVar) {
        this.a = rtdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.a.cancel(true);
    }
}
