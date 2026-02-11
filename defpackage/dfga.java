package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dfga extends Thread {
    final /* synthetic */ dfgb a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dfga(dfgb dfgbVar) {
        this.a = dfgbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        this.a.b.abort();
    }
}
