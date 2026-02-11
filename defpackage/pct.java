package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pct implements Runnable {
    final /* synthetic */ pcu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pct(pcu pcuVar) {
        this.a = pcuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.a.a.performHapticFeedback(0);
    }
}
