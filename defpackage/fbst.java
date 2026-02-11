package defpackage;

import j$.util.DesugarCollections;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fbst {
    public final fbsy a;
    public final Map b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fbst(fbsy fbsyVar, Map map) {
        this.a = fbsyVar;
        this.b = DesugarCollections.unmodifiableMap(new HashMap(map));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Collection a() {
        return this.b.values();
    }
}
