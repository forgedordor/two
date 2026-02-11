package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class tl implements Runnable {
    final /* synthetic */ tm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tl(tm tmVar) {
        this.a = tmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        tm tmVar = this.a;
        tmVar.b = null;
        tmVar.drawableStateChanged();
    }
}
