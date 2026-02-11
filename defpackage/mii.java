package defpackage;

import j$.util.DesugarCollections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class mii {
    private final Map a = new HashMap();
    private Map b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized Map a() {
        if (this.b == null) {
            this.b = DesugarCollections.unmodifiableMap(new HashMap(this.a));
        }
        return this.b;
    }
}
