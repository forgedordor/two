package defpackage;

import j$.util.Optional;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class cazs {
    public final Map a;
    public final Map b;
    public final Optional c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cazs(Map map, Map map2, Optional optional) {
        this.a = map;
        this.b = map2;
        this.c = optional;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cazs)) {
            return false;
        }
        cazs cazsVar = (cazs) obj;
        return fdbq.f(this.a, cazsVar.a) && fdbq.f(this.b, cazsVar.b) && fdbq.f(this.c, cazsVar.c);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SchedulingTransactionResult(duplicateRows=" + this.a + ", newRows=" + this.b + ", maybeSchedulingDeferred=" + this.c + ")";
    }
}
