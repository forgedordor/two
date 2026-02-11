package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class vki implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ vkk b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public vki(fdpm fdpmVar, vkk vkkVar) {
        this.a = fdpmVar;
        this.b = vkkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v5, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v4, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a0, code lost:
    
        if (r6.fO(r10, r2) == r3) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        vkh vkhVar;
        fdpm fdpmVar;
        ajlk ajlkVar;
        dihq dihqVar;
        if (fcxyVar instanceof vkh) {
            vkhVar = (vkh) fcxyVar;
            int i = vkhVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                vkhVar.b = i - Integer.MIN_VALUE;
            } else {
                vkhVar = new vkh(this, fcxyVar);
            }
        }
        Object obj2 = vkhVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = vkhVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar2 = this.a;
            ajlk ajlkVar2 = (ajlk) obj;
            vkk vkkVar = this.b;
            vkhVar.c = fdpmVar2;
            vkhVar.e = ajlkVar2;
            vkhVar.b = 1;
            Object objC = vkkVar.c(ajlkVar2, vkhVar);
            if (objC != fcylVar) {
                fdpmVar = fdpmVar2;
                obj2 = objC;
                ajlkVar = ajlkVar2;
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
        Object obj3 = vkhVar.e;
        Object obj4 = vkhVar.c;
        fctl.b(obj2);
        ajlkVar = obj3;
        fdpmVar = obj4;
        if (((Boolean) obj2).booleanValue()) {
            final vkk vkkVar2 = this.b;
            final ConversationId conversationIdD = ajlkVar.d();
            conversationIdD.getClass();
            String string = vkkVar2.a.getString(R.string.leave_group);
            string.getClass();
            dihqVar = new dihq(string, djrr.cn, false, false, false, false, null, false, null, new fdae() { // from class: vkc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    final vkk vkkVar3 = vkkVar2;
                    cssw csswVar = vkkVar3.d;
                    Context context = vkkVar3.a;
                    if (csswVar.b(context)) {
                        final ConversationId conversationId = conversationIdD;
                        ahax ahaxVar = vkkVar3.c;
                        String string2 = context.getString(R.string.leave_confirmation_title);
                        String string3 = context.getString(R.string.leave_confirmation_text);
                        string3.getClass();
                        String string4 = context.getString(android.R.string.ok);
                        string4.getClass();
                        dktq dktqVar = new dktq(string4, new fdae() { // from class: vkd
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() throws IOException {
                                vkk vkkVar4 = vkkVar3;
                                eigp eigpVar = vkkVar4.h;
                                ConversationId conversationId2 = conversationId;
                                eieh eiehVarA = eigpVar.a("LeaveGroupConversationActionPlugin: Leave group Conversation");
                                try {
                                    vkkVar4.e(conversationId2);
                                    if (vkkVar4.j.a()) {
                                        ((aghz) vkkVar4.k.b()).a(1);
                                    }
                                    fczl.a(eiehVarA, null);
                                    return fctx.a;
                                } finally {
                                }
                            }
                        });
                        String string5 = context.getString(android.R.string.cancel);
                        string5.getClass();
                        ahaxVar.c(new djmj(string3, null, null, string2, false, false, dktqVar, new dktq(string5, new fdae() { // from class: vke
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdae
                            public final Object invoke() {
                                return fctx.a;
                            }
                        }), null, 310), false);
                    } else {
                        vkkVar3.g.a();
                    }
                    return fctx.a;
                }
            }, 996);
        } else {
            dihqVar = null;
        }
        vkhVar.c = null;
        vkhVar.e = null;
        vkhVar.b = 2;
    }
}
