package defpackage;

import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class ajm {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int a(afo afoVar, Map map, Map map2, Set set) {
        String str = afoVar.a;
        if (set.contains(str)) {
            throw new ahz(a.a(str, "Invalid cycle detected in schema type configs. '", "' references itself."));
        }
        if (map2.containsKey(str)) {
            return ((Integer) map2.get(str)).intValue();
        }
        set.add(str);
        int size = 0;
        for (afl aflVar : afoVar.b()) {
            if (aflVar.e() == 6) {
                aff affVar = (aff) aflVar;
                String strA = affVar.a();
                if (!map.containsKey(strA)) {
                    throw new ahz("Undefined schema type: ".concat(strA));
                }
                size += !affVar.c() ? affVar.b().size() : a((afo) map.get(strA), map, map2, set);
            } else {
                int iE = aflVar.e();
                int i = 1;
                if (iE == 1) {
                    if (((afn) aflVar).a() == 0) {
                    }
                    size += i;
                } else if (iE == 2) {
                    if (((afk) aflVar).a() == 0) {
                    }
                    size += i;
                } else if (iE != 6) {
                    i = 0;
                    size += i;
                } else {
                    aff affVar2 = (aff) aflVar;
                    if (!affVar2.c() && affVar2.b().isEmpty()) {
                    }
                    size += i;
                }
            }
        }
        set.remove(str);
        map2.put(str, Integer.valueOf(size));
        return size;
    }
}
