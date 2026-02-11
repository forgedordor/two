package defpackage;

import com.google.android.apps.messaging.ui.debug.LoadMessagesReceiver;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cxtq implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ LoadMessagesReceiver b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cxtq(fdpm fdpmVar, LoadMessagesReceiver loadMessagesReceiver) {
        this.b = loadMessagesReceiver;
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v11, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0074, code lost:
    
        if (r8.fO(r9, r0) == r1) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        cxtp cxtpVar;
        fdpm fdpmVar;
        if (fcxyVar instanceof cxtp) {
            cxtpVar = (cxtp) fcxyVar;
            int i = cxtpVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                cxtpVar.b = i - Integer.MIN_VALUE;
            } else {
                cxtpVar = new cxtp(this, fcxyVar);
            }
        }
        Object obj2 = cxtpVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cxtpVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar2 = this.a;
            List listS = fdgn.S((String) obj, new String[]{","}, 2, 2);
            if (listS.size() != 2) {
                throw new IllegalStateException("Check failed.");
            }
            LoadMessagesReceiver loadMessagesReceiver = this.b;
            String str = (String) listS.get(0);
            String str2 = (String) listS.get(1);
            cxtpVar.d = fdpmVar2;
            cxtpVar.b = 1;
            Object objJ = loadMessagesReceiver.j(str, str2, cxtpVar);
            if (objJ != fcylVar) {
                obj2 = objJ;
                fdpmVar = fdpmVar2;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
            return fctx.a;
        }
        Object obj3 = cxtpVar.d;
        fctl.b(obj2);
        fdpmVar = obj3;
        cxtpVar.d = null;
        cxtpVar.b = 2;
    }
}
