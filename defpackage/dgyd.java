package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class dgyd {
    public String f;
    protected final LinkedHashMap g = new LinkedHashMap();
    protected final LinkedHashMap h = new LinkedHashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final String d(LinkedHashMap linkedHashMap) {
        Iterator it = linkedHashMap.keySet().iterator();
        return it.hasNext() ? (String) linkedHashMap.get((String) it.next()) : "";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String b() {
        return d(this.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String c() {
        return d(this.h);
    }
}
