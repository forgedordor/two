package defpackage;

import java.util.LinkedHashMap;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class eagk {
    private final LinkedHashMap a = new eagj();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized Object a(Object obj) {
        return this.a.get(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized void b(Object obj, Object obj2) {
        this.a.put(obj, obj2);
    }
}
