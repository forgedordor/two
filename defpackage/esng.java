package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class esng implements Runnable {
    final /* synthetic */ esni a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public esng(esni esniVar) {
        this.a = esniVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.a.a.cancel(false);
    }
}
