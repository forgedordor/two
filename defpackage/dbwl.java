package defpackage;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class dbwl implements fcsc {
    private final int a;
    private final dbwk b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dbwl(dbwk dbwkVar, int i) {
        this.b = dbwkVar;
        this.a = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsc
    public final void a(Object obj, fcsf fcsfVar) {
        if (this.a != 0) {
            this.b.i((dbxr) obj, fcsfVar);
        } else {
            this.b.h((dbxa) obj, fcsfVar);
        }
    }
}
