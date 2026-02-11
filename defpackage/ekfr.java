package defpackage;

import java.io.Serializable;
import java.util.EnumSet;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ekfr implements Serializable {
    private static final long serialVersionUID = 0;
    final EnumSet a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekfr(EnumSet enumSet) {
        this.a = enumSet;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    Object readResolve() {
        return new ekfs(this.a.clone());
    }
}
