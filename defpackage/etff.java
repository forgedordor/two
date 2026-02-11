package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class etff implements etfh {
    public final etfe a;
    private final ConcurrentMap b = new ConcurrentHashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private etff(etfe etfeVar) {
        this.a = etfeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static etff c() {
        return new etff(new etfd());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static etff d() {
        return new etff(new etfc());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.etfh
    public final void a(etee eteeVar) {
        this.b.put(this.a.a(eteeVar), eteeVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final etee b(Object obj) {
        if (obj != null) {
            return (etee) this.b.get(obj);
        }
        return null;
    }
}
