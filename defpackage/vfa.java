package defpackage;

import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vfa implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ vfd b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vfa(fdpm fdpmVar, vfd vfdVar) {
        this.a = fdpmVar;
        this.b = vfdVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vez vezVar;
        dihq dihqVar;
        if (fcxyVar instanceof vez) {
            vezVar = (vez) fcxyVar;
            int i = vezVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vezVar.b = i - Integer.MIN_VALUE;
            } else {
                vezVar = new vez(this, fcxyVar);
            }
        }
        Object obj2 = vezVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vezVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ajlk ajlkVar = (ajlk) obj;
            bvdk bvdkVarI = ajlkVar.i();
            boolean zD = bvdkVarI.d();
            boolean zG = bvdkVarI.g();
            final ConversationId conversationIdD = ajlkVar.d();
            if (!zD) {
                final vfd vfdVar = this.b;
                conversationIdD.getClass();
                String string = vfdVar.a.getString(R.string.action_archive);
                string.getClass();
                dihqVar = new dihq(string, null, false, true, false, false, null, false, null, new fdae() { // from class: vew
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        vfd vfdVar2 = vfdVar;
                        auvw.k(vfdVar2.b, null, null, new vey(vfdVar2, conversationIdD, null), 3);
                        return fctx.a;
                    }
                }, 1014);
            } else if (zG) {
                dihqVar = null;
            } else {
                final vfd vfdVar2 = this.b;
                conversationIdD.getClass();
                String string2 = vfdVar2.a.getString(R.string.action_unarchive);
                string2.getClass();
                dihqVar = new dihq(string2, null, false, true, false, false, null, false, null, new fdae() { // from class: vex
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        vfd vfdVar3 = vfdVar2;
                        auvw.k(vfdVar3.b, null, null, new vfc(vfdVar3, conversationIdD, null), 3);
                        return fctx.a;
                    }
                }, 1014);
            }
            vezVar.b = 1;
            if (fdpmVar.fO(dihqVar, vezVar) == fcylVar) {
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
