package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
abstract class eknj implements eknh {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof eknh) {
            eknh eknhVar = (eknh) obj;
            if (a() == eknhVar.a() && ejwh.a(b(), eknhVar.b())) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        Object objB = b();
        return (objB == null ? 0 : objB.hashCode()) ^ a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        String strValueOf = String.valueOf(b());
        int iA = a();
        return iA == 1 ? strValueOf : a.f(iA, strValueOf, " x ");
    }
}
