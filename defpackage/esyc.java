package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class esyc extends etbn {
    public esyv a = null;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final esyv e() {
        esyv esyvVar = this.a;
        if (esyvVar != null) {
            return esyvVar;
        }
        throw new IllegalStateException("Adapter for type with cyclic dependency has been used before dependency has been resolved");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.esyv
    public final Object a(etdb etdbVar) {
        return e().a(etdbVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.esyv
    public final void b(etdd etddVar, Object obj) {
        e().b(etddVar, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.etbn
    public final esyv c() {
        return e();
    }
}
