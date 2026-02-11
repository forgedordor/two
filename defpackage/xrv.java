package defpackage;

import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xrv implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xrv(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        xru xruVar;
        if (fcxyVar instanceof xru) {
            xruVar = (xru) fcxyVar;
            int i = xruVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                xruVar.b = i - Integer.MIN_VALUE;
            } else {
                xruVar = new xru(this, fcxyVar);
            }
        }
        Object obj2 = xruVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xruVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Integer num = (Integer) obj;
            ((ekrd) xsc.a.h().h("com/google/android/apps/messaging/conversation2/customthemes/SelectedThemeTracker$special$$inlined$map$2$2", "emit", 79, "SelectedThemeTracker.kt")).t("Selected theme id: %s", num);
            Object obj3 = null;
            if (num != null) {
                int i3 = xsj.a;
                Iterator it = xsj.a().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((xsi) next).a == num.intValue()) {
                        obj3 = next;
                        break;
                    }
                }
                obj3 = (xsi) obj3;
            }
            xruVar.b = 1;
            if (fdpmVar.fO(obj3, xruVar) == fcylVar) {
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
