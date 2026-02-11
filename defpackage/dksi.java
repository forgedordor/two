package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dksi {
    public final List a;
    public final int b;
    private final int c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dksi(List list, int i, int i2) {
        this.a = list;
        this.c = i;
        this.b = i2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dksi)) {
            return false;
        }
        dksi dksiVar = (dksi) obj;
        return fdbq.f(this.a, dksiVar.a) && this.c == dksiVar.c && this.b == dksiVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.c) * 31) + this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "GaiaSellPageSellSuggestionItem(suggestionList=" + this.a + ", firstVisibleItemIndex=" + this.c + ", firstVisibleItemOffset=" + this.b + ")";
    }
}
