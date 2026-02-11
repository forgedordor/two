package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dkrm implements dkrn {
    public final List a;
    public final dkeg b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dkrm(List list, dkeg dkegVar) {
        this.a = list;
        this.b = dkegVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dkrm)) {
            return false;
        }
        dkrm dkrmVar = (dkrm) obj;
        return fdbq.f(this.a, dkrmVar.a) && fdbq.f(this.b, dkrmVar.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "GaiaSellPageSellItemUiData(suggestionList=" + this.a + ", body=" + this.b + ")";
    }
}
