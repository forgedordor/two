package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
final class anf {
    public ane a = null;
    final /* synthetic */ anm b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public anf(anm anmVar) {
        this.b = anmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        ane aneVar = this.a;
        if (aneVar != null) {
            aneVar.b.set(true);
            aneVar.a.cancel(true);
        }
        this.a = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean b() {
        ane aneVar = this.a;
        return (aneVar == null || aneVar.b.get()) ? false : true;
    }
}
