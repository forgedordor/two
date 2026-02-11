package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class akja extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ akjb c;
    final /* synthetic */ ezol d;
    final /* synthetic */ ccep e;
    final /* synthetic */ ccpl f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akja(akjb akjbVar, ezol ezolVar, ccep ccepVar, ccpl ccplVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = akjbVar;
        this.d = ezolVar;
        this.e = ccepVar;
        this.f = ccplVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((akja) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v8, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a2, code lost:
    
        if (defpackage.fdxs.c(r9, r8) == r0) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0085  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        ConversationId conversationId;
        aoer aoerVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            akjb akjbVar = this.c;
            ezol ezolVar = this.d;
            this.b = 1;
            obj = akjbVar.b(ezolVar, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
        } else {
            if (i != 2) {
                fctl.b(obj);
                return fctx.a;
            }
            Object obj2 = this.a;
            fctl.b(obj);
            conversationId = obj2;
            aoerVar = (aoer) obj;
            if (aoerVar != null) {
                ekrw ekrwVarJ = akjb.a.j();
                ekrwVarJ.X(eksq.a, "BugleE2eeMls");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/api/messaging/conversation/mls/MlsStateChangeHandler$onMlsGroupStarted$1", "invokeSuspend", 60, "MlsStateChangeHandler.kt")).q("Cannot find self identity for MLS identity. Not upgrading.");
                return fctx.a;
            }
            akjb akjbVar2 = this.c;
            ccep ccepVar = this.e;
            eiju eijuVarM = akjbVar2.b.M(conversationId, cbqz.c, new cbqx(ccepVar.a), aoerVar);
            this.a = null;
            this.b = 3;
        }
        ConversationId conversationId2 = (ConversationId) obj;
        if (conversationId2 == null) {
            ekrw ekrwVarJ2 = akjb.a.j();
            ekrwVarJ2.X(eksq.a, "BugleE2eeMls");
            ((ekrd) ekrwVarJ2.h("com/google/android/apps/messaging/shared/api/messaging/conversation/mls/MlsStateChangeHandler$onMlsGroupStarted$1", "invokeSuspend", 54, "MlsStateChangeHandler.kt")).t("Cannot find conversation for MLS group %s. Not upgrading.", this.e.toString());
            return fctx.a;
        }
        akjb akjbVar3 = this.c;
        ccpl ccplVar = this.f;
        this.a = conversationId2;
        this.b = 2;
        obj = akjbVar3.c(ccplVar, this);
        conversationId = conversationId2;
        if (obj != fcylVar) {
            aoerVar = (aoer) obj;
            if (aoerVar != null) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new akja(this.c, this.d, this.e, this.f, fcxyVar);
    }
}
