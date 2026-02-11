package defpackage;

import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class krb {
    final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashMap c = new HashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final float a(Object obj) {
        if (!(obj instanceof kqv)) {
            if (obj instanceof kqr) {
                return ((kqr) obj).t();
            }
            return 0.0f;
        }
        String strV = ((kqv) obj).v();
        HashMap map = this.b;
        if (map.containsKey(strV)) {
            return ((kqz) map.get(strV)).a();
        }
        HashMap map2 = this.a;
        if (map2.containsKey(strV)) {
            return ((Integer) map2.get(strV)).floatValue();
        }
        return 0.0f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(String str, int i) {
        this.a.put(str, Integer.valueOf(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(String str, ArrayList arrayList) {
        this.c.put(str, arrayList);
    }
}
