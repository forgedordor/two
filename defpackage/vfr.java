package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vfr implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ Context b;
    final /* synthetic */ vft c;
    final /* synthetic */ zqm d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vfr(fdpm fdpmVar, Context context, vft vftVar, zqm zqmVar) {
        this.a = fdpmVar;
        this.b = context;
        this.c = vftVar;
        this.d = zqmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vfq vfqVar;
        if (fcxyVar instanceof vfq) {
            vfqVar = (vfq) fcxyVar;
            int i = vfqVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vfqVar.b = i - Integer.MIN_VALUE;
            } else {
                vfqVar = new vfq(this, fcxyVar);
            }
        }
        Object obj2 = vfqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vfqVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            zqw zqwVar = (zqw) obj;
            List<ajlt> list = zqwVar.a;
            dihq dihqVar = null;
            if (!list.isEmpty()) {
                if (list.isEmpty()) {
                    Context context = this.b;
                    String string = context.getString(R.string.message_context_menu_copy_text);
                    string.getClass();
                    dihqVar = new dihq(string, djrr.aE, false, false, true, false, null, false, null, new vfp(this.c, zqwVar, context, this.d), 1004);
                } else {
                    for (ajlt ajltVar : list) {
                        if (!(ajltVar.g() instanceof amwf) && !(ajltVar.g() instanceof amwa)) {
                            amvr amvrVarG = ajltVar.g();
                            amwm amwmVar = amvrVarG instanceof amwm ? (amwm) amvrVarG : null;
                            if ((amwmVar != null ? amwmVar.l() : null) == null) {
                                break;
                            }
                        }
                    }
                    Context context2 = this.b;
                    String string2 = context2.getString(R.string.message_context_menu_copy_text);
                    string2.getClass();
                    dihqVar = new dihq(string2, djrr.aE, false, false, true, false, null, false, null, new vfp(this.c, zqwVar, context2, this.d), 1004);
                }
            }
            vfqVar.b = 1;
            if (fdpmVar.fO(dihqVar, vfqVar) == fcylVar) {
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
