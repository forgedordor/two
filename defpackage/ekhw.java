package defpackage;

import java.io.Serializable;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ekhw implements Serializable {
    private static final long serialVersionUID = 0;
    final Object[] a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekhw(Object[] objArr) {
        this.a = objArr;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    Object readResolve() {
        return ekhx.p(this.a);
    }
}
