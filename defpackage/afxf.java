package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afxf implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ afvt b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afxf(fdpm fdpmVar, afvt afvtVar) {
        this.a = fdpmVar;
        this.b = afvtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        afxe afxeVar;
        if (fcxyVar instanceof afxe) {
            afxeVar = (afxe) fcxyVar;
            int i = afxeVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                afxeVar.b = i - Integer.MIN_VALUE;
            } else {
                afxeVar = new afxe(this, fcxyVar);
            }
        }
        Object obj2 = afxeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = afxeVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            List list = (List) obj;
            afvt afvtVar = this.b;
            boolean z = false;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (fdbq.f(((eji) it.next()).d.toString(), afvtVar.a)) {
                        z = true;
                        break;
                    }
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            afxeVar.b = 1;
            if (fdpmVar.fO(boolValueOf, afxeVar) == fcylVar) {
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
