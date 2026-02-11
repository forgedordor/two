package defpackage;

/* compiled from: PG */
@fcsv
/* loaded from: classes4.dex */
public final class dlcn {
    public final dlco a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlcn(dlco dlcoVar) {
        this.a = dlcoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof dlcn) && fdbq.f(this.a, ((dlcn) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SimBarUiData(simChipUiData=" + this.a + ")";
    }
}
