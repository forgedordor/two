package defpackage;

import java.util.HashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class rhu {
    public final Map a = new HashMap();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public rhu() {
        new HashMap();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final void a(res resVar, rhm rhmVar) {
        Map map = this.a;
        if (rhmVar.equals(map.get(resVar))) {
            map.remove(resVar);
        }
    }
}
