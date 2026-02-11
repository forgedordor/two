package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class fcje implements Runnable {
    final /* synthetic */ fcjf a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fcje(fcjf fcjfVar) {
        this.a = fcjfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        fcjf fcjfVar = this.a;
        fcjfVar.b.execute(new fcjd(fcjfVar));
    }
}
