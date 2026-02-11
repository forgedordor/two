package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.Conversation;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vic implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vic(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vib vibVar;
        anpj anpjVarH;
        if (fcxyVar instanceof vib) {
            vibVar = (vib) fcxyVar;
            int i = vibVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vibVar.b = i - Integer.MIN_VALUE;
            } else {
                vibVar = new vib(this, fcxyVar);
            }
        }
        Object obj2 = vibVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vibVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Conversation conversation = (Conversation) obj;
            Object fdpuVar = (conversation == null || (anpjVarH = conversation.h()) == null) ? new fdpu(null) : anov.a(anpjVarH);
            vibVar.b = 1;
            if (fdpmVar.fO(fdpuVar, vibVar) == fcylVar) {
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
