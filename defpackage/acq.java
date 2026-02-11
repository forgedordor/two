package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class acq implements hnx {
    final /* synthetic */ acm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public acq(acm acmVar) {
        this.a = acmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hnx
    public final void a() {
        adj adjVar = this.a.a;
        if (adjVar == null) {
            throw new IllegalStateException("Launcher has not been initialized");
        }
        adjVar.b();
    }
}
