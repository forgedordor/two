package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cbtd extends cbtf {
    public final epwc a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cbtd(epwc epwcVar) {
        epwcVar.getClass();
        this.a = epwcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof cbtd) && fdbq.f(this.a, ((cbtd) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "Mls(fileMetadata=" + this.a + ")";
    }
}
