package defpackage;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vgj implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ vgl b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vgj(fdpm fdpmVar, vgl vglVar) {
        this.a = fdpmVar;
        this.b = vglVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vgi vgiVar;
        dihq dihqVar;
        if (fcxyVar instanceof vgi) {
            vgiVar = (vgi) fcxyVar;
            int i = vgiVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vgiVar.b = i - Integer.MIN_VALUE;
            } else {
                vgiVar = new vgi(this, fcxyVar);
            }
        }
        Object obj2 = vgiVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vgiVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ajlk ajlkVar = (ajlk) obj;
            final ConversationId conversationIdD = ajlkVar.d();
            if (ajlkVar.z()) {
                dihqVar = null;
            } else {
                final vgl vglVar = this.b;
                conversationIdD.getClass();
                String string = vglVar.a.getString(R.string.action_delete);
                string.getClass();
                dihqVar = new dihq(string, null, false, true, true, false, null, false, null, new fdae() { // from class: vgg
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() throws Resources.NotFoundException {
                        final vgl vglVar2 = vglVar;
                        cssw csswVar = vglVar2.e;
                        Context context = vglVar2.a;
                        if (csswVar.b(context)) {
                            final ConversationId conversationId = conversationIdD;
                            ahax ahaxVar = vglVar2.d;
                            String quantityString = context.getResources().getQuantityString(R.plurals.delete_conversations_confirmation_dialog_title, 1, 1);
                            String string2 = context.getString(R.string.delete_message_confirmation_dialog_text);
                            string2.getClass();
                            String string3 = context.getString(R.string.delete_conversation_confirmation_button);
                            string3.getClass();
                            dktq dktqVar = new dktq(string3, new fdae() { // from class: vge
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() throws IOException {
                                    vgl vglVar3 = vglVar2;
                                    eigp eigpVar = vglVar3.h;
                                    ConversationId conversationId2 = conversationId;
                                    eieh eiehVarA = eigpVar.a("DeleteConversationActionPlugin: Delete Conversation");
                                    try {
                                        auvw.k(vglVar3.b, null, null, new vgh(vglVar3, conversationId2, null), 3);
                                        fczl.a(eiehVarA, null);
                                        return fctx.a;
                                    } finally {
                                    }
                                }
                            });
                            String string4 = context.getString(R.string.delete_conversation_decline_button);
                            string4.getClass();
                            ahaxVar.c(new djmj(string2, null, null, quantityString, false, false, dktqVar, new dktq(string4, new fdae() { // from class: vgf
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    return fctx.a;
                                }
                            }), null, 310), true);
                        } else {
                            vglVar2.g.a();
                        }
                        return fctx.a;
                    }
                }, 998);
            }
            vgiVar.b = 1;
            if (fdpmVar.fO(dihqVar, vgiVar) == fcylVar) {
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
