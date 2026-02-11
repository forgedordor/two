package defpackage;

import android.view.View;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dphu implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dphu(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        dpht dphtVar;
        if (fcxyVar instanceof dpht) {
            dphtVar = (dpht) fcxyVar;
            int i = dphtVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dphtVar.b = i - Integer.MIN_VALUE;
            } else {
                dphtVar = new dpht(this, fcxyVar);
            }
        }
        Object obj2 = dphtVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dphtVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Integer num = new Integer(((View) obj).getWidth());
            dphtVar.b = 1;
            if (fdpmVar.fO(num, dphtVar) == fcylVar) {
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
