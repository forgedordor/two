package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cgxt {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj, List list, fcxy fcxyVar) throws Throwable {
        cgxs cgxsVar;
        Iterator it;
        if (fcxyVar instanceof cgxs) {
            cgxsVar = (cgxs) fcxyVar;
            int i = cgxsVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cgxsVar.d = i - Integer.MIN_VALUE;
            } else {
                cgxsVar = new cgxs(this, fcxyVar);
            }
        }
        Object objC = cgxsVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cgxsVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            objC = obj;
            it = list.iterator();
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = cgxsVar.a;
            fctl.b(objC);
            it = obj2;
        }
        while (it.hasNext()) {
            cgxk cgxkVar = (cgxk) it.next();
            cgxsVar.a = it;
            cgxsVar.d = 1;
            objC = cgxkVar.c(objC, cgxsVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        }
        return objC;
    }
}
