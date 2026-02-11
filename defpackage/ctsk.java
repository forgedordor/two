package defpackage;

import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctsk implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ ctsy b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctsk(fdpm fdpmVar, ctsy ctsyVar) {
        this.a = fdpmVar;
        this.b = ctsyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ctsj ctsjVar;
        if (fcxyVar instanceof ctsj) {
            ctsjVar = (ctsj) fcxyVar;
            int i = ctsjVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctsjVar.b = i - Integer.MIN_VALUE;
            } else {
                ctsjVar = new ctsj(this, fcxyVar);
            }
        }
        Object obj2 = ctsjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctsjVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            ctsy ctsyVar = this.b;
            String string = ctsyVar.c.getString(zBooleanValue ? ctsyVar.d.b ? R.string.sharing_scope_warning_text_rcs_global_enabled_v2 : R.string.sharing_scope_warning_text_rcs_with_icon_global_enabled : R.string.sharing_scope_warning_text_non_rcs);
            ctsjVar.b = 1;
            if (fdpmVar.fO(string, ctsjVar) == fcylVar) {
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
