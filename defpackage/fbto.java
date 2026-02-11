package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fbto implements Runnable {
    final /* synthetic */ fbtq a;
    final /* synthetic */ fbts b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbto(fbts fbtsVar, fbtq fbtqVar) {
        this.a = fbtqVar;
        this.b = fbtsVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.c.unregisterNetworkCallback(this.a);
    }
}
