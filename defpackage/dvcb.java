package defpackage;

import com.google.android.libraries.mdi.search.g3appsearch.app.G3AttributionInfo;
import j$.util.Objects;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvcb {
    private final G3AttributionInfo a;
    private final ekhx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dvcb(G3AttributionInfo g3AttributionInfo, ekhx ekhxVar) {
        this.a = g3AttributionInfo;
        this.b = ekhxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (obj instanceof dvcb) {
            dvcb dvcbVar = (dvcb) obj;
            if (Objects.equals(this.a, dvcbVar.a) && Objects.equals(this.b, dvcbVar.b)) {
                return true;
            }
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        ekhx ekhxVar = this.b;
        return "{attributionInfo: " + String.valueOf(this.a) + ", parentTypes: " + String.valueOf(ekhxVar) + "}";
    }
}
