package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.common.MessageCoreData;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccvu implements atnb {
    private final atnb a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccvu(atnb atnbVar, atnb atnbVar2, apwn apwnVar) {
        atnbVar2.getClass();
        apwnVar.getClass();
        this.a = atnbVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.atnb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(MessageCoreData messageCoreData, aucl auclVar, asrg asrgVar, fcxy fcxyVar) throws Throwable {
        ccvt ccvtVar;
        MessageCoreData messageCoreData2;
        if (fcxyVar instanceof ccvt) {
            ccvtVar = (ccvt) fcxyVar;
            int i = ccvtVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccvtVar.d = i - Integer.MIN_VALUE;
            } else {
                ccvtVar = new ccvt(this, fcxyVar);
            }
        }
        Object obj = ccvtVar.b;
        Object obj2 = fcyl.a;
        int i2 = ccvtVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            if (messageCoreData.Q() == null) {
                throw new IllegalStateException("Required value was null.");
            }
            ccvtVar.a = messageCoreData;
            ccvtVar.e = auclVar;
            ccvtVar.f = asrgVar;
            ccvtVar.d = 1;
            obj = this.a;
            messageCoreData2 = messageCoreData;
            if (obj != obj2) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        asrgVar = ccvtVar.f;
        auclVar = ccvtVar.e;
        Object obj3 = ccvtVar.a;
        fctl.b(obj);
        messageCoreData2 = obj3;
        ccvtVar.a = null;
        ccvtVar.e = null;
        ccvtVar.f = null;
        ccvtVar.d = 2;
        Object objA = ((atnb) obj).a(messageCoreData2, auclVar, asrgVar, ccvtVar);
        return objA == obj2 ? obj2 : objA;
    }
}
