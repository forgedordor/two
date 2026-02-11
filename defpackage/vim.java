package defpackage;

import com.google.android.apps.messaging.R;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vim implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ vio b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vim(fdpm fdpmVar, vio vioVar) {
        this.a = fdpmVar;
        this.b = vioVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vil vilVar;
        if (fcxyVar instanceof vil) {
            vilVar = (vil) fcxyVar;
            int i = vilVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vilVar.b = i - Integer.MIN_VALUE;
            } else {
                vilVar = new vil(this, fcxyVar);
            }
        }
        Object obj2 = vilVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vilVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            zqw zqwVar = (zqw) obj;
            List list = zqwVar.a;
            dihq dihqVar = null;
            if (list.size() == 1) {
                amvr amvrVarG = ((ajlt) fcva.X(list)).g();
                if ((amvrVarG instanceof amwk) && ((amwk) amvrVarG).g()) {
                    vio vioVar = this.b;
                    String string = vioVar.a.getString(R.string.action_download);
                    string.getClass();
                    dihqVar = new dihq(string, djrr.aO, false, false, false, false, null, false, null, new vik(vioVar, zqwVar), 1020);
                }
            }
            vilVar.b = 1;
            if (fdpmVar.fO(dihqVar, vilVar) == fcylVar) {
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
