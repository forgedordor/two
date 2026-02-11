package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vju implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ Context b;
    final /* synthetic */ vjw c;
    final /* synthetic */ afzc d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vju(fdpm fdpmVar, Context context, vjw vjwVar, afzc afzcVar) {
        this.a = fdpmVar;
        this.b = context;
        this.c = vjwVar;
        this.d = afzcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vjt vjtVar;
        if (fcxyVar instanceof vjt) {
            vjtVar = (vjt) fcxyVar;
            int i = vjtVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vjtVar.b = i - Integer.MIN_VALUE;
            } else {
                vjtVar = new vjt(this, fcxyVar);
            }
        }
        Object obj2 = vjtVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vjtVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ConversationId conversationIdD = ((ajlk) obj).d();
            conversationIdD.getClass();
            agfm agfmVar = new agfm(conversationIdD);
            String string = this.b.getString(R.string.images);
            string.getClass();
            dihq dihqVar = new dihq(string, djrr.bR, false, false, false, false, null, false, null, auxh.b(new vjs(this.d, agfmVar), this.c.a), 1020);
            vjtVar.b = 1;
            if (fdpmVar.fO(dihqVar, vjtVar) == fcylVar) {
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
