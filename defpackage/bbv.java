package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class bbv extends bhr {
    final /* synthetic */ bbw a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bbv(bbw bbwVar) {
        this.a = bbwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bhr
    public final void b(int i, bib bibVar) {
        bbw bbwVar = this.a;
        synchronized (bbwVar.a) {
            if (bbwVar.d) {
                return;
            }
            bbwVar.f.put(bibVar.a(), new bqv(bibVar));
            bbwVar.m();
        }
    }
}
