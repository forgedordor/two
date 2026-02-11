package defpackage;

import java.io.Serializable;
import java.util.EnumMap;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ekfp implements Serializable {
    private static final long serialVersionUID = 0;
    final EnumMap a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekfp(EnumMap enumMap) {
        this.a = enumMap;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    Object readResolve() {
        return new ekfq(this.a);
    }
}
