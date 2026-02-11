package defpackage;

import j$.util.Objects;
import java.io.Serializable;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ejba implements Serializable {
    public final ejas a;
    public final Map b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private ejba(ejas ejasVar, Map map) {
        this.a = ejasVar;
        this.b = map;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static ejba a(ejas ejasVar, Map map) {
        ekgi ekgiVar = new ekgi();
        ekgiVar.i("Authorization", ekgb.r("Bearer ".concat(String.valueOf(ejasVar.a))));
        ekgiVar.g(map);
        return new ejba(ejasVar, ekgiVar.c());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (!(obj instanceof ejba)) {
            return false;
        }
        ejba ejbaVar = (ejba) obj;
        return Objects.equals(this.b, ejbaVar.b) && Objects.equals(this.a, ejbaVar.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return Objects.hash(this.a, this.b);
    }
}
