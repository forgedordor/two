package defpackage;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class diys {
    public final String a;
    public final fdae b;
    private final djrr c = null;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public diys(String str, fdae fdaeVar) {
        this.a = str;
        this.b = fdaeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof diys)) {
            return false;
        }
        diys diysVar = (diys) obj;
        if (!fdbq.f(this.a, diysVar.a)) {
            return false;
        }
        djrr djrrVar = diysVar.c;
        return fdbq.f(this.b, diysVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 961) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "CardstoneButtonUiData(text=" + this.a + ", icon=null, onClick=" + this.b + ")";
    }
}
