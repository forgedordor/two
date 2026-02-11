package defpackage;

import android.util.Size;
import android.view.View;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dphr implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dphr(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        dphq dphqVar;
        if (fcxyVar instanceof dphq) {
            dphqVar = (dphq) fcxyVar;
            int i = dphqVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                dphqVar.b = i - Integer.MIN_VALUE;
            } else {
                dphqVar = new dphq(this, fcxyVar);
            }
        }
        Object obj2 = dphqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dphqVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            View view = (View) obj;
            Size size = new Size(view.getWidth(), view.getHeight());
            dphqVar.b = 1;
            if (fdpmVar.fO(size, dphqVar) == fcylVar) {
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
