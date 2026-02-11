package defpackage;

import com.google.android.apps.messaging.conversation2.viewmodel.ConversationViewModel;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class aaky implements fdpm {
    final /* synthetic */ ConversationViewModel a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aaky(ConversationViewModel conversationViewModel) {
        this.a = conversationViewModel;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        aakx aakxVar;
        if (fcxyVar instanceof aakx) {
            aakxVar = (aakx) fcxyVar;
            int i = aakxVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aakxVar.c = i - Integer.MIN_VALUE;
            } else {
                aakxVar = new aakx(this, fcxyVar);
            }
        }
        Object obj = aakxVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aakxVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            ConversationViewModel conversationViewModel = this.a;
            agff agffVar = new agff(crmc.LOCATION_PERMISSIONS);
            aakxVar.c = 1;
            if (conversationViewModel.k.f(agffVar, aakxVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        ((akez) this.a.i.b()).L();
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdpm
    public final /* bridge */ /* synthetic */ Object fO(Object obj, fcxy fcxyVar) {
        return b(fcxyVar);
    }
}
