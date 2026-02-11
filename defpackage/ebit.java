package defpackage;

import java.util.LinkedHashMap;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ebit {
    public final LinkedHashMap a = new LinkedHashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String a(String str) {
        return (String) this.a.get(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str, String str2) {
        this.a.put(str, str2);
    }
}
