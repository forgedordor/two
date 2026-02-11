package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class dky {
    public final float a;
    public final iiy b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dky(float f, iiy iiyVar) {
        this.a = f;
        this.b = iiyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dky)) {
            return false;
        }
        dky dkyVar = (dky) obj;
        return kir.b(this.a, dkyVar.a) && fdbq.f(this.b, dkyVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (Float.floatToIntBits(this.a) * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "BorderStroke(width=" + ((Object) kir.a(this.a)) + ", brush=" + this.b + ')';
    }
}
