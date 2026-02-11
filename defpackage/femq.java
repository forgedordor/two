package defpackage;

import java.util.HashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes6.dex */
public class femq {
    private final Map a = new HashMap();
    private final Map b = new HashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected static final boolean c() {
        return fewr.b("ical4j.parsing.relaxed");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final void b(String str, Object obj) {
        this.a.put(str, obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected final Object hN(String str) {
        Object obj = this.a.get(str);
        return obj == null ? this.b.get(str) : obj;
    }
}
