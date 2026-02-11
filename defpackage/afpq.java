package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afpq implements afpr {
    public final vvw a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afpq(vvw vvwVar) {
        vvwVar.getClass();
        this.a = vvwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof afpq) && fdbq.f(this.a, ((afpq) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Enabled(draft=" + this.a + ")";
    }
}
