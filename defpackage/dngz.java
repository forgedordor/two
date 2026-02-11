package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final /* synthetic */ class dngz {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(dnhb dnhbVar, dngy dngyVar, boolean z, fcxy fcxyVar) throws Throwable {
        dnha dnhaVar;
        if (fcxyVar instanceof dnha) {
            dnhaVar = (dnha) fcxyVar;
            int i = dnhaVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnhaVar.b = i - Integer.MIN_VALUE;
            } else {
                dnhaVar = new dnha(dnhbVar, fcxyVar);
            }
        }
        Object objB = dnhaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dnhaVar.b;
        if (i2 == 0) {
            fctl.b(objB);
            List listB = fcva.b(dngyVar);
            dnhaVar.b = 1;
            objB = b(dnhbVar, listB, z, dnhaVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        return Boolean.valueOf(((Map) objB).containsValue(true));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ Object b(dnhb dnhbVar, List list, boolean z, fcxy fcxyVar) {
        if (!z || !c(dnhbVar, list)) {
            dnhi dnhiVar = (dnhi) dnhbVar;
            return dnhiVar.a.c("PermissionsManager#showPermissionsRequestDialog", new dnhh(list, dnhiVar, null), fcxyVar);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(list, 10)), 16));
        for (Object obj : list) {
            linkedHashMap.put(obj, true);
        }
        return linkedHashMap;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean c(dnhb dnhbVar, List list) {
        list.getClass();
        if (list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!dnhbVar.d((dngy) it.next())) {
                return false;
            }
        }
        return true;
    }
}
