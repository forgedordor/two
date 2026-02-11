package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fdpr implements fdpl {
    final /* synthetic */ Iterable a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fdpr(Iterable iterable) {
        this.a = iterable;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdpm fdpmVar, fcxy fcxyVar) throws Throwable {
        fdpq fdpqVar;
        fdpm fdpmVar2;
        Iterator it;
        if (fcxyVar instanceof fdpq) {
            fdpqVar = (fdpq) fcxyVar;
            int i = fdpqVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdpqVar.b = i - Integer.MIN_VALUE;
            } else {
                fdpqVar = new fdpq(this, fcxyVar);
            }
        }
        Object obj = fdpqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = fdpqVar.b;
        if (i2 == 0) {
            fctl.b(obj);
            fdpmVar2 = fdpmVar;
            it = this.a.iterator();
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = fdpqVar.e;
            Object obj3 = fdpqVar.d;
            fctl.b(obj);
            fdpmVar2 = obj3;
            it = obj2;
        }
        while (it.hasNext()) {
            Object next = it.next();
            fdpqVar.d = fdpmVar2;
            fdpqVar.e = it;
            fdpqVar.b = 1;
            if (fdpmVar2.fO(next, fdpqVar) == fcylVar) {
                return fcylVar;
            }
        }
        return fctx.a;
    }
}
