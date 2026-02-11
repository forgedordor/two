package defpackage;

import j$.util.concurrent.ConcurrentHashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fewr {
    private static final Map a = new ConcurrentHashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        a("ical4j.unfolding.relaxed", "true".equals(fews.a("ical4j.unfolding.relaxed")));
        a("ical4j.parsing.relaxed", "true".equals(fews.a("ical4j.parsing.relaxed")));
        a("ical4j.validation.relaxed", "true".equals(fews.a("ical4j.validation.relaxed")));
        a("ical4j.compatibility.outlook", "true".equals(fews.a("ical4j.compatibility.outlook")));
        a("ical4j.compatibility.notes", "true".equals(fews.a("ical4j.compatibility.notes")));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(String str, boolean z) {
        a.put(str, Boolean.valueOf(z));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean b(String str) {
        Map map = a;
        return map.get(str) != null ? ((Boolean) map.get(str)).booleanValue() : "true".equals(fews.a(str));
    }
}
