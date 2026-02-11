package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cucb implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ cucd b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cucb(fdpm fdpmVar, cucd cucdVar) {
        this.a = fdpmVar;
        this.b = cucdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v8, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00a3, code lost:
    
        if (r8.fO(r9, r0) == r1) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cuca cucaVar;
        fdpm fdpmVar;
        if (fcxyVar instanceof cuca) {
            cucaVar = (cuca) fcxyVar;
            int i = cucaVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cucaVar.b = i - Integer.MIN_VALUE;
            } else {
                cucaVar = new cuca(this, fcxyVar);
            }
        }
        Object obj2 = cucaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cucaVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar2 = this.a;
            cucd cucdVar = this.b;
            List list = ((cudx) obj).e;
            cucaVar.c = fdpmVar2;
            cucaVar.b = 1;
            Object objB = cucdVar.i.b(list, cucaVar);
            if (objB != fcylVar) {
                obj2 = objB;
                fdpmVar = fdpmVar2;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
            return fctx.a;
        }
        Object obj3 = cucaVar.c;
        fctl.b(obj2);
        fdpmVar = obj3;
        ArrayList arrayList = new ArrayList();
        for (Object obj4 : (Iterable) obj2) {
            if (((ctva) obj4).b) {
                arrayList.add(obj4);
            }
        }
        ArrayList arrayList2 = new ArrayList(fcva.p(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ctva) it.next()).a.a);
        }
        Set setAv = fcva.av(arrayList2);
        cucaVar.c = null;
        cucaVar.b = 2;
    }
}
