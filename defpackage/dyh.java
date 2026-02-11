package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dyh {
    final /* synthetic */ dyk a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dyh(dyk dykVar) {
        this.a = dykVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long a(long j, int i) {
        dyk dykVar = this.a;
        dykVar.i = i;
        dop dopVar = dykVar.b;
        return (dopVar == null || !dykVar.j()) ? dykVar.d(dykVar.j, j, i) : dopVar.a(j, dykVar.i, dykVar.l);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long b(long j) {
        dyk dykVar = this.a;
        return dykVar.d(dykVar.j, j, 1);
    }
}
