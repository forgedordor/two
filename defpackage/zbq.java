package defpackage;

import java.util.Collection;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class zbq implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public zbq(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        zbp zbpVar;
        if (fcxyVar instanceof zbp) {
            zbpVar = (zbp) fcxyVar;
            int i = zbpVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                zbpVar.b = i - Integer.MIN_VALUE;
            } else {
                zbpVar = new zbp(this, fcxyVar);
            }
        }
        Object obj2 = zbpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = zbpVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ekgb ekgbVar = (ekgb) obj;
            boolean z = false;
            if (!(ekgbVar instanceof Collection) || !ekgbVar.isEmpty()) {
                Iterator<E> it = ekgbVar.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    String strD = ((aldp) it.next()).d();
                    if (strD != null && fdgn.G(strD, "👍", true)) {
                        z = true;
                        break;
                    }
                }
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            zbpVar.b = 1;
            if (fdpmVar.fO(boolValueOf, zbpVar) == fcylVar) {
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
