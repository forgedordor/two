package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import j$.util.Optional;
import java.io.IOException;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vgt implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ vgv b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vgt(fdpm fdpmVar, vgv vgvVar) {
        this.a = fdpmVar;
        this.b = vgvVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vgs vgsVar;
        dihq dihqVar;
        if (fcxyVar instanceof vgs) {
            vgsVar = (vgs) fcxyVar;
            int i = vgsVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vgsVar.b = i - Integer.MIN_VALUE;
            } else {
                vgsVar = new vgs(this, fcxyVar);
            }
        }
        Object obj2 = vgsVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vgsVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            ajlk ajlkVar = (ajlk) obj;
            final ConversationId conversationIdD = ajlkVar.d();
            if (ajlkVar.z()) {
                dihqVar = null;
            } else {
                final vgv vgvVar = this.b;
                conversationIdD.getClass();
                String string = vgvVar.a.getString(R.string.action_delete);
                string.getClass();
                dihqVar = new dihq(string, null, false, true, true, false, null, false, null, new fdae() { // from class: vgn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        final vgv vgvVar2 = vgvVar;
                        cssw csswVar = vgvVar2.e;
                        Context context = vgvVar2.a;
                        if (csswVar.b(context)) {
                            final ConversationId conversationId = conversationIdD;
                            final cgsa cgsaVar = (cgsa) ((Optional) vgvVar2.j.b()).get();
                            ahax ahaxVar = vgvVar2.d;
                            String strQ = cgsaVar.q();
                            String strP = cgsaVar.p();
                            String string2 = cgsaVar.d().toString();
                            string2.getClass();
                            List listB = fcva.b(new diio(string2, fdgn.O(cgsaVar.p(), cgsaVar.j(), 0, false, 6), fdgn.O(cgsaVar.p(), cgsaVar.j(), 0, false, 6) + cgsaVar.j().length(), new fdap() { // from class: vgo
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdap
                                public final Object invoke(Object obj3) {
                                    vgvVar2.i.h(new agdi(cgsaVar.d()));
                                    return true;
                                }
                            }, 24));
                            String string3 = context.getString(R.string.delete_conversation_confirmation_button);
                            string3.getClass();
                            dktq dktqVar = new dktq(string3, new fdae() { // from class: vgp
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() throws IOException {
                                    vgv vgvVar3 = vgvVar2;
                                    eigp eigpVar = vgvVar3.h;
                                    ConversationId conversationId2 = conversationId;
                                    eieh eiehVarA = eigpVar.a("DeleteConversationActionPlugin: Delete Conversation");
                                    try {
                                        auvw.k(vgvVar3.b, null, null, new vgr(vgvVar3, conversationId2, null), 3);
                                        fczl.a(eiehVarA, null);
                                        return fctx.a;
                                    } finally {
                                    }
                                }
                            });
                            String string4 = context.getString(R.string.delete_conversation_decline_button);
                            string4.getClass();
                            ahaxVar.c(new djmj(strP, listB, null, strQ, false, false, dktqVar, new dktq(string4, new fdae() { // from class: vgq
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.fdae
                                public final Object invoke() {
                                    return fctx.a;
                                }
                            }), null, 308), true);
                        } else {
                            vgvVar2.g.a();
                        }
                        return fctx.a;
                    }
                }, 998);
            }
            vgsVar.b = 1;
            if (fdpmVar.fO(dihqVar, vgsVar) == fcylVar) {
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
