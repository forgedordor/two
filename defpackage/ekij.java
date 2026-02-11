package defpackage;

import java.io.Serializable;
import java.util.Comparator;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ekij implements Serializable {
    private static final long serialVersionUID = 0;
    final Comparator a;
    final Object[] b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekij(Comparator comparator, Object[] objArr) {
        this.a = comparator;
        this.b = objArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    Object readResolve() {
        ekii ekiiVar = new ekii(this.a);
        ekiiVar.n(this.b);
        return ekiiVar.g();
    }
}
