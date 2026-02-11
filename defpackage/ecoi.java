package defpackage;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecoi {
    public final String a;
    public final Class b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecoi(String str, Class cls) {
        this.a = str;
        this.b = cls;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ecoi) {
            ecoi ecoiVar = (ecoi) obj;
            if (this.b == ecoiVar.b && this.a.equals(ecoiVar.a)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return String.format("(%s, %s)", this.a, this.b);
    }
}
