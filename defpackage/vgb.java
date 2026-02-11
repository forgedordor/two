package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vgb implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ Context b;
    final /* synthetic */ vgd c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vgb(fdpm fdpmVar, Context context, vgd vgdVar) {
        this.a = fdpmVar;
        this.b = context;
        this.c = vgdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vga vgaVar;
        if (fcxyVar instanceof vga) {
            vgaVar = (vga) fcxyVar;
            int i = vgaVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vgaVar.b = i - Integer.MIN_VALUE;
            } else {
                vgaVar = new vga(this, fcxyVar);
            }
        }
        Object obj2 = vgaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vgaVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            String string = this.b.getString(R.string.debug_action);
            string.getClass();
            dihq dihqVar = new dihq(string, null, false, true, zBooleanValue, false, null, false, null, new vfy(this.c), 998);
            vgaVar.b = 1;
            if (fdpmVar.fO(dihqVar, vgaVar) == fcylVar) {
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
