package defpackage;

import com.google.android.apps.messaging.R;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vme implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ vmg b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vme(fdpm fdpmVar, vmg vmgVar) {
        this.a = fdpmVar;
        this.b = vmgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vmd vmdVar;
        if (fcxyVar instanceof vmd) {
            vmdVar = (vmd) fcxyVar;
            int i = vmdVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vmdVar.b = i - Integer.MIN_VALUE;
            } else {
                vmdVar = new vmd(this, fcxyVar);
            }
        }
        Object obj2 = vmdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vmdVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            zqw zqwVar = (zqw) obj;
            List list = zqwVar.a;
            dihq dihqVar = null;
            if (!list.isEmpty()) {
                if (list.isEmpty()) {
                    vmg vmgVar = this.b;
                    String string = vmgVar.a.getString(R.string.save);
                    string.getClass();
                    dihqVar = new dihq(string, djrr.aO, false, false, false, false, null, false, null, new vlz(vmgVar, zqwVar), 1012);
                } else {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (!(((ajlt) it.next()).g() instanceof amsv)) {
                            break;
                        }
                    }
                    vmg vmgVar2 = this.b;
                    String string2 = vmgVar2.a.getString(R.string.save);
                    string2.getClass();
                    dihqVar = new dihq(string2, djrr.aO, false, false, false, false, null, false, null, new vlz(vmgVar2, zqwVar), 1012);
                }
            }
            vmdVar.b = 1;
            if (fdpmVar.fO(dihqVar, vmdVar) == fcylVar) {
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
