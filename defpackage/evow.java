package defpackage;

import java.util.EnumMap;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class evow {
    public final String a;
    public final Map b;
    public final Map c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public evow() {
        EnumMap enumMap = new EnumMap(evot.class);
        this.a = "";
        this.b = enumMap;
        this.c = new EnumMap(evot.class);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a(evot evotVar) {
        Map map = this.c;
        if (map.containsKey(evotVar)) {
            Object obj = ((evox) map.get(evotVar)).a;
        } else {
            this.b.containsKey(evotVar);
        }
        Map map2 = this.b;
        Map map3 = this.c;
        if (map3.containsKey(evotVar)) {
            if (((evox) map3.get(evotVar)).a != null) {
                boolean z = ((evox) map3.get(evotVar)).b;
            }
        } else if (map2.containsKey(evotVar)) {
            boolean z2 = ((evou) map2.get(evotVar)).c;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(evot evotVar, Object obj) {
        int i = evotVar.bf;
        int i2 = i - 1;
        if (i == 0) {
            throw null;
        }
        boolean zBooleanValue = false;
        switch (i2) {
            case 0:
            case 6:
            case 7:
                this.c.put(evotVar, new evox(obj));
                return;
            case 1:
                zBooleanValue = ((Boolean) obj).booleanValue();
                if (!zBooleanValue) {
                    this.c.put(evotVar, new evox(null));
                    return;
                }
                this.c.put(evotVar, new evox(obj));
                return;
            case 2:
                zBooleanValue = !((String) obj).isEmpty();
                if (!zBooleanValue) {
                }
                this.c.put(evotVar, new evox(obj));
                return;
            case 3:
                if (((Integer) obj).intValue() >= 0) {
                    zBooleanValue = true;
                }
                if (!zBooleanValue) {
                }
                this.c.put(evotVar, new evox(obj));
                return;
            case 4:
                if (((Long) obj).longValue() >= 0) {
                }
                if (!zBooleanValue) {
                }
                this.c.put(evotVar, new evox(obj));
                return;
            case 5:
                Float f = (Float) obj;
                if (!f.isNaN() && !f.isInfinite()) {
                }
                if (!zBooleanValue) {
                }
                this.c.put(evotVar, new evox(obj));
                return;
            default:
                throw new RuntimeException("Unexpected option type: ".concat(evos.a(i)));
        }
    }
}
