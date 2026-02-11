package defpackage;

import android.net.Uri;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class sxt implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ Uri b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public sxt(fdpm fdpmVar, Uri uri) {
        this.a = fdpmVar;
        this.b = uri;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        sxs sxsVar;
        if (fcxyVar instanceof sxs) {
            sxsVar = (sxs) fcxyVar;
            int i = sxsVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                sxsVar.b = i - Integer.MIN_VALUE;
            } else {
                sxsVar = new sxs(this, fcxyVar);
            }
        }
        Object obj2 = sxsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = sxsVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            if (fdbq.f(((swe) obj).a, this.b)) {
                sxsVar.b = 1;
                if (fdpmVar.fO(obj, sxsVar) == fcylVar) {
                    return fcylVar;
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
