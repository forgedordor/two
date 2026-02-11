package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class estn extends fbnl {
    private final Object a = new Object();
    private estl b;
    private final estk c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public estn(estk estkVar) {
        this.c = estkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fbnl
    public final fbnm a() {
        synchronized (this.a) {
            if (this.b != null) {
                return new estm();
            }
            estl estlVar = new estl(this.c);
            this.b = estlVar;
            return estlVar;
        }
    }
}
