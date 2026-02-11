package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class bdk implements bpu {
    final /* synthetic */ Runnable a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bdk(Runnable runnable) {
        this.a = runnable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bpu
    public final /* bridge */ /* synthetic */ void b(Object obj) {
        this.a.run();
    }

    @Override // defpackage.bpu
    public final void a(Throwable th) {
    }
}
