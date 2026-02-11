package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.Recipient;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vhz implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ vie b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vhz(fdpm fdpmVar, vie vieVar) {
        this.a = fdpmVar;
        this.b = vieVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00cf, code lost:
    
        if (r4.fO(r1, r2) != r3) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r4v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object] */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vhy vhyVar;
        Object obj2;
        ?? r7;
        fdpm fdpmVar;
        fdpm fdpmVar2;
        if (fcxyVar instanceof vhy) {
            vhyVar = (vhy) fcxyVar;
            int i = vhyVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vhyVar.b = i - Integer.MIN_VALUE;
            } else {
                vhyVar = new vhy(this, fcxyVar);
            }
        }
        Object objC = vhyVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vhyVar.b;
        if (i2 == 0) {
            fctl.b(objC);
            fdpm fdpmVar3 = this.a;
            Recipient recipient = (Recipient) obj;
            fdpmVar = fdpmVar3;
            if (recipient != null) {
                ajln ajlnVar = (ajln) this.b.e.b();
                ekgb ekgbVarR = ekgb.r(recipient);
                ekgbVarR.getClass();
                eiju eijuVarH = ajlnVar.h(new akzk(ekgbVarR, null, null, 3, false, null, false, false, 246));
                eijuVarH.getClass();
                vhyVar.c = fdpmVar3;
                vhyVar.e = recipient;
                vhyVar.b = 1;
                Object objC2 = fdxs.c(eijuVarH, vhyVar);
                if (objC2 != fcylVar) {
                    obj2 = recipient;
                    objC = objC2;
                    r7 = fdpmVar3;
                }
                return fcylVar;
            }
            objC = null;
            fdpmVar2 = fdpmVar;
            vhyVar.c = null;
            vhyVar.e = null;
            vhyVar.b = 3;
        } else if (i2 == 1) {
            obj2 = vhyVar.e;
            r7 = vhyVar.c;
            fctl.b(objC);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objC);
                return fctx.a;
            }
            ?? r4 = vhyVar.c;
            fctl.b(objC);
            fdpmVar2 = r4;
            vhyVar.c = null;
            vhyVar.e = null;
            vhyVar.b = 3;
        }
        objC.getClass();
        if (((ConversationId) fcva.P((List) objC)) != null) {
            eiju eijuVarM = ((ajln) this.b.e.b()).m(ekgb.r(obj2), null);
            eijuVarM.getClass();
            vhyVar.c = r7;
            vhyVar.e = null;
            vhyVar.b = 2;
            objC = fdxs.c(eijuVarM, vhyVar);
            if (objC != fcylVar) {
                fdpmVar2 = r7;
                vhyVar.c = null;
                vhyVar.e = null;
                vhyVar.b = 3;
            }
            return fcylVar;
        }
        fdpmVar = r7;
        objC = null;
        fdpmVar2 = fdpmVar;
        vhyVar.c = null;
        vhyVar.e = null;
        vhyVar.b = 3;
    }
}
