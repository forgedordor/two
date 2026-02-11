package defpackage;

import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rbe {
    private final Map a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rbe(rbd rbdVar) {
        this.a = DesugarCollections.unmodifiableMap(new HashMap(rbdVar.a));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean a(Class cls) {
        return this.a.containsKey(cls);
    }
}
