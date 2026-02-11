package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ctrz extends fcyz implements fdat {
    int a;
    final /* synthetic */ ctsy b;
    final /* synthetic */ String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ctrz(ctsy ctsyVar, String str, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = ctsyVar;
        this.c = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ctrz) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x006a, code lost:
    
        if (r14 != r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00e4, code lost:
    
        if (r0.a(r6, r13) == r1) goto L35;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Boolean bool;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            try {
            } catch (Exception e) {
                ekrw ekrwVarJ = ctsy.a.j();
                ekrwVarJ.X(eksq.a, "BugleContacts");
                ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/startchat/groupname/GroupNameUiAdapterImpl$saveNewName$1", "invokeSuspend", 355, "GroupNameUiAdapterImpl.kt")).q("Failed to rename conversation");
                bool = false;
            }
            if (i == 0) {
                fctl.b(obj);
                ctsy ctsyVar = this.b;
                cudx cudxVarE = ctsyVar.i.e();
                String str = this.c;
                this.a = 1;
                obj = ctsyVar.j(cudxVarE, str, this);
                if (obj == fcylVar) {
                }
                return fcylVar;
            }
            if (i != 1) {
                if (i != 2) {
                    fctl.b(obj);
                    this.b.x.set(false);
                    return fctx.a;
                }
                fctl.b(obj);
                bool = (Boolean) obj;
                if (bool.booleanValue()) {
                    ((afzc) this.b.h.b()).j(new agcs(this.c, true));
                } else {
                    ctsy ctsyVar2 = this.b;
                    aaft aaftVar = (aaft) ctsyVar2.f.b();
                    Context context = ctsyVar2.c;
                    String string = context.getString(R.string.edit_group_info_rcs_failure_message);
                    string.getClass();
                    aafw aafwVar = new aafw(string, context.getString(R.string.edit_group_info_rcs_failure_try_again_button), false, 2, new ctry(ctsyVar2), 41);
                    this.a = 3;
                }
                this.b.x.set(false);
                return fctx.a;
            }
            fctl.b(obj);
            if (((Boolean) obj).booleanValue()) {
                fctx fctxVar = fctx.a;
                this.b.x.set(false);
                return fctxVar;
            }
            ctsy ctsyVar3 = this.b;
            ajln ajlnVar = (ajln) ctsyVar3.g.b();
            ConversationId conversationId = ctsyVar3.e;
            conversationId.getClass();
            eiju eijuVarW = ajlnVar.w(conversationId, this.c);
            eijuVarW.getClass();
            this.a = 2;
            obj = fdxs.c(eijuVarW, this);
        } catch (Throwable th) {
            this.b.x.set(false);
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new ctrz(this.b, this.c, fcxyVar);
    }
}
