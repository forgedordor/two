package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class afpj extends fcyz implements fdat {
    int a;
    final /* synthetic */ ConversationId b;
    final /* synthetic */ vvw c;
    final /* synthetic */ afpm d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public afpj(fcxy fcxyVar, ConversationId conversationId, vvw vvwVar, afpm afpmVar) {
        super(2, fcxyVar);
        this.b = conversationId;
        this.c = vvwVar;
        this.d = afpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((afpj) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0074, code lost:
    
        if (r8.b(r1, r2, r7) == r0) goto L13;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        ekrw ekrwVarE = afpm.a.e();
        ekrwVarE.X(eksq.a, "BugleMultiShare");
        ekrd ekrdVar = (ekrd) ekrwVarE;
        ConversationId conversationId = this.b;
        ekrdVar.X(cqnc.t, conversationId);
        ekrd ekrdVar2 = (ekrd) ekrdVar.h("com/google/android/apps/messaging/multishare/editmessage/bottomcontent/composerow/draft/DraftPersistenceImpl$save$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 55, "DraftPersistenceImpl.kt");
        vvw vvwVar = this.c;
        ekrdVar2.t("Persistence saving draft %s", vvwVar);
        afpk afpkVar = new afpk(vvwVar, this.d, conversationId);
        String[] strArr = bpcy.a;
        bpbm bpbmVar = new bpbm();
        bpbmVar.c(ajwb.a(conversationId));
        afpkVar.invoke(bpbmVar);
        eiju eijuVarM = bpbmVar.a().m();
        eijuVarM.getClass();
        this.a = 1;
        if (fdxs.c(eijuVarM, this) != fcylVar) {
        }
        return fcylVar;
        afpm afpmVar = this.d;
        vvw vvwVar2 = this.c;
        ConversationId conversationId2 = this.b;
        this.a = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        afpj afpjVar = new afpj(fcxyVar, this.b, this.c, this.d);
        afpjVar.e = obj;
        return afpjVar;
    }
}
