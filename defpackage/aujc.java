package defpackage;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aujc extends aujk {
    public final aubq a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aujc(aubq aubqVar) {
        aubqVar.getClass();
        this.a = aubqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof aujc) && fdbq.f(this.a, ((aujc) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "InvalidateCapabilitiesCacheData(destination=" + this.a + ")";
    }
}
