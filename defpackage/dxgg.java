package defpackage;

import java.util.HashMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public class dxgg {
    private final Map a = new HashMap();
    private final dxgf b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dxgg(dxgf dxgfVar) {
        this.b = dxgfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized Object a(String str) {
        return b(dxvj.a(str));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final synchronized Object b(dxvi dxviVar) {
        Map map = this.a;
        Object obj = map.get(dxviVar);
        if (obj != null) {
            return obj;
        }
        Object objA = this.b.a(dxviVar);
        map.put(dxviVar, objA);
        return objA;
    }
}
