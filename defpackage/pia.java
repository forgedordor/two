package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class pia {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:17:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0050 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final List a(pew pewVar, int i, int i2) {
        fcti fctiVar;
        boolean z;
        if (i == i2) {
            return fcvo.a;
        }
        boolean z2 = i2 > i;
        ArrayList arrayList = new ArrayList();
        do {
            if (z2) {
                if (i >= i2) {
                    return arrayList;
                }
                if (z2) {
                    TreeMap treeMap = (TreeMap) pewVar.a.get(Integer.valueOf(i));
                    if (treeMap != null) {
                        fctiVar = new fcti(treeMap, treeMap.keySet());
                    }
                } else {
                    TreeMap treeMap2 = (TreeMap) pewVar.a.get(Integer.valueOf(i));
                    fctiVar = treeMap2 == null ? null : new fcti(treeMap2, treeMap2.descendingKeySet());
                }
                if (fctiVar != null) {
                    return null;
                }
                Map map = (Map) fctiVar.a;
                Iterator it = ((Iterable) fctiVar.b).iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    if (!z2) {
                        if (i2 <= iIntValue && iIntValue < i) {
                            Object obj = map.get(Integer.valueOf(iIntValue));
                            obj.getClass();
                            arrayList.add(obj);
                            z = true;
                            i = iIntValue;
                            break;
                            break;
                        }
                    } else if (i + 1 <= iIntValue && iIntValue <= i2) {
                        Object obj2 = map.get(Integer.valueOf(iIntValue));
                        obj2.getClass();
                        arrayList.add(obj2);
                        z = true;
                        i = iIntValue;
                        break;
                    }
                }
                z = false;
            } else {
                if (i <= i2) {
                    return arrayList;
                }
                if (z2) {
                }
                if (fctiVar != null) {
                }
            }
        } while (z);
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean b(pdi pdiVar, int i, int i2) {
        if (i <= i2 || !pdiVar.j) {
            return pdiVar.i && !pdiVar.k.contains(Integer.valueOf(i));
        }
        return false;
    }
}
