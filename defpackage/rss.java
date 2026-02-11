package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rss {
    private final List a = new ArrayList();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized red a(Class cls) {
        for (rsr rsrVar : this.a) {
            if (rsrVar.a.isAssignableFrom(cls)) {
                return rsrVar.b;
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void b(Class cls, red redVar) {
        this.a.add(new rsr(cls, redVar));
    }
}
