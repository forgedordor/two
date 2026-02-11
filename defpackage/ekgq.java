package defpackage;

import java.io.Serializable;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ekgq implements Serializable {
    private static final long serialVersionUID = 0;
    final ekgp a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekgq(ekgp ekgpVar) {
        this.a = ekgpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    Object readResolve() {
        return this.a.entrySet();
    }
}
