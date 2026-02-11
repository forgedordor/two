package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class cvmh implements Runnable {
    final /* synthetic */ cvmj a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvmh(cvmj cvmjVar) {
        this.a = cvmjVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.a.n.sendAccessibilityEvent(8);
        } catch (Exception unused) {
        }
    }
}
