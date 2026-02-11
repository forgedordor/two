package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class yfw implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public yfw(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        yfv yfvVar;
        if (fcxyVar instanceof yfv) {
            yfvVar = (yfv) fcxyVar;
            int i = yfvVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                yfvVar.b = i - Integer.MIN_VALUE;
            } else {
                yfvVar = new yfv(this, fcxyVar);
            }
        }
        Object obj2 = yfvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = yfvVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            List list = (List) obj;
            boolean z = false;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (fdbq.f(((eji) it.next()).e, "message")) {
                        z = true;
                        break;
                    }
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            yfvVar.b = 1;
            if (fdpmVar.fO(boolValueOf, yfvVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
