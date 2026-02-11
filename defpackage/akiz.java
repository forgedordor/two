package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.conversation.bugle.BugleConversation;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class akiz extends fcyz implements fdat {
    int a;
    final /* synthetic */ akjb b;
    final /* synthetic */ ccpl c;
    final /* synthetic */ ccep d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public akiz(akjb akjbVar, ccpl ccplVar, ccep ccepVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = akjbVar;
        this.c = ccplVar;
        this.d = ccepVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((akiz) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x005e, code lost:
    
        if (r1.a(r3, r6, r2, r5) == r0) goto L19;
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
        akjb akjbVar = this.b;
        ccpl ccplVar = this.c;
        this.a = 1;
        obj = akjbVar.c(ccplVar, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        aoer aoerVar = (aoer) obj;
        if (aoerVar == null) {
            ekrw ekrwVarJ = akjb.a.j();
            ekrwVarJ.X(eksq.a, "BugleE2eeMls");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/api/messaging/conversation/mls/MlsStateChangeHandler$onMlsGroupEnded$1", "invokeSuspend", 83, "MlsStateChangeHandler.kt")).q("Cannot find self identity for MLS identity. Not downgrading.");
            return fctx.a;
        }
        akjb akjbVar2 = this.b;
        ccep ccepVar = this.d;
        BugleConversation bugleConversationS = akjbVar2.b.S(new cbqx(ccepVar.a));
        if (bugleConversationS != null) {
            String string = ccepVar.toString();
            this.a = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new akiz(this.b, this.c, this.d, fcxyVar);
    }
}
