package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdii {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object a(Collection collection, fcxy fcxyVar) {
        return collection.isEmpty() ? fcvo.a : new fdig((fdkf[]) collection.toArray(new fdkf[0])).a(fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final Object b(fdkf[] fdkfVarArr, fcxy fcxyVar) {
        return new fdig(fdkfVarArr).a(fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(Collection collection, fcxy fcxyVar) throws Throwable {
        fdih fdihVar;
        Iterator it;
        if (fcxyVar instanceof fdih) {
            fdihVar = (fdih) fcxyVar;
            int i = fdihVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdihVar.c = i - Integer.MIN_VALUE;
            } else {
                fdihVar = new fdih(fcxyVar);
            }
        }
        Object obj = fdihVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = fdihVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            it = collection.iterator();
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = fdihVar.a;
            fctl.b(obj);
            it = obj2;
        }
        while (it.hasNext()) {
            fdlr fdlrVar = (fdlr) it.next();
            fdihVar.a = it;
            fdihVar.c = 1;
            if (fdlrVar.o(fdihVar) == fcylVar) {
                return fcylVar;
            }
        }
        return fctx.a;
    }
}
