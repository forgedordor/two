package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class eyjr extends eyjl {
    private final eyjl b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eyjr(eyjl eyjlVar) {
        this.b = eyjlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eyjl
    public final eyjm a(Object obj) {
        try {
            return new eyjs(this.b.a(obj));
        } catch (RuntimeException e) {
            eyjt.b(e, this.b, obj);
            return eyjm.a;
        }
    }
}
