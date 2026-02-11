package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dmyp extends dmyq {
    public final dmyg a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dmyp(dmyg dmygVar) {
        this.a = dmygVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dmyp) && fdbq.f(this.a, ((dmyp) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Spanned(gridSizeLookup=" + this.a + ")";
    }
}
