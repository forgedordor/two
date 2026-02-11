package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vli implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ vlk b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vli(fdpm fdpmVar, vlk vlkVar) {
        this.a = fdpmVar;
        this.b = vlkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vlh vlhVar;
        if (fcxyVar instanceof vlh) {
            vlhVar = (vlh) fcxyVar;
            int i = vlhVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vlhVar.b = i - Integer.MIN_VALUE;
            } else {
                vlhVar = new vlh(this, fcxyVar);
            }
        }
        Object obj2 = vlhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vlhVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            zqw zqwVar = (zqw) obj;
            boolean z = false;
            if (this.b.a) {
                List list = zqwVar.a;
                if (!list.isEmpty() && !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        if (((ajlt) it.next()).d().d() == 1) {
                            z = true;
                            break;
                        }
                    }
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            vlhVar.b = 1;
            if (fdpmVar.fO(boolValueOf, vlhVar) == fcylVar) {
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
