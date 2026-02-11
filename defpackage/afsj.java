package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afsj implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ oxm b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public afsj(fdpm fdpmVar, oxm oxmVar) {
        this.a = fdpmVar;
        this.b = oxmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0075 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        afsi afsiVar;
        boolean z;
        Boolean boolValueOf;
        if (fcxyVar instanceof afsi) {
            afsiVar = (afsi) fcxyVar;
            int i = afsiVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                afsiVar.b = i - Integer.MIN_VALUE;
            } else {
                afsiVar = new afsi(this, fcxyVar);
            }
        }
        Object obj2 = afsiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = afsiVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            List list = (List) obj;
            if (this.b.a() != 0) {
                z = false;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (fdgn.t(((eji) it.next()).d.toString(), "list_")) {
                            z = true;
                            break;
                        }
                    }
                }
                boolValueOf = Boolean.valueOf(z);
                afsiVar.b = 1;
                if (fdpmVar.fO(boolValueOf, afsiVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                z = true;
                boolValueOf = Boolean.valueOf(z);
                afsiVar.b = 1;
                if (fdpmVar.fO(boolValueOf, afsiVar) == fcylVar) {
                }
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
