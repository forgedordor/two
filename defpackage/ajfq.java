package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ajfq implements AutoCloseable {
    public final ajfo a;
    public final dzfh b;
    public boolean c = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ajfq(ajfo ajfoVar, dzfh dzfhVar) {
        this.a = ajfoVar;
        this.b = dzfhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.c) {
            return;
        }
        ajfo ajfoVar = this.a;
        ajfoVar.H.b().c(this.b);
    }
}
