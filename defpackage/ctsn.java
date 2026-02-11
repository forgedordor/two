package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctsn implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ ctsy b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctsn(fdpm fdpmVar, ctsy ctsyVar) {
        this.a = fdpmVar;
        this.b = ctsyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0072, code lost:
    
        if (r2.fO(r7, r0) == r1) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        ctsm ctsmVar;
        Object obj2;
        fdpm fdpmVar;
        if (fcxyVar instanceof ctsm) {
            ctsmVar = (ctsm) fcxyVar;
            int i = ctsmVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctsmVar.b = i - Integer.MIN_VALUE;
            } else {
                ctsmVar = new ctsm(this, fcxyVar);
            }
        }
        Object objL = ctsmVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctsmVar.b;
        if (i2 == 0) {
            fctl.b(objL);
            fdpm fdpmVar2 = this.a;
            ctsy ctsyVar = this.b;
            ctsmVar.c = fdpmVar2;
            Context context = ctsyVar.c;
            ctsmVar.e = context;
            ctsmVar.b = 1;
            objL = ctsy.l(ctsyVar, (cudx) obj, ctsmVar);
            if (objL != fcylVar) {
                obj2 = context;
                fdpmVar = fdpmVar2;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objL);
            return fctx.a;
        }
        obj2 = ctsmVar.e;
        Object obj3 = ctsmVar.c;
        fctl.b(objL);
        fdpmVar = obj3;
        String string = ((Context) obj2).getString(true != ((Boolean) objL).booleanValue() ? R.string.sharing_scope_warning_text_non_rcs : R.string.sharing_scope_warning_text_rcs_global_enabled);
        ctsmVar.c = null;
        ctsmVar.e = null;
        ctsmVar.b = 2;
    }
}
