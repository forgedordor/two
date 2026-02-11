package defpackage;

import com.google.android.apps.messaging.shared.datamodel.data.datatypes.ConversationIdType;

/* compiled from: PG */
/* loaded from: classes8.dex */
final class cjny extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ cjob c;
    final /* synthetic */ ConversationIdType d;
    final /* synthetic */ awjl e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cjny(cjob cjobVar, ConversationIdType conversationIdType, awjl awjlVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = cjobVar;
        this.d = conversationIdType;
        this.e = awjlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((cjny) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v22, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x007c, code lost:
    
        if (r7 != r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00ac, code lost:
    
        if (r7 == r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ae, code lost:
    
        r7 = (defpackage.aubq) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d4, code lost:
    
        if (r7 == r0) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00d7, code lost:
    
        r7 = (defpackage.awhp) r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00db, code lost:
    
        return defpackage.fctx.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0010, code lost:
    
        if (r1 != 3) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        awjd awjdVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            cjob cjobVar = this.c;
            bakt baktVar = (bakt) cjobVar.b.b();
            ConversationIdType conversationIdType = this.d;
            bojh bojhVarR = baktVar.r(conversationIdType);
            if (bojhVarR == null) {
                ekrw ekrwVarJ = cjob.a.j();
                ekrwVarJ.X(eksq.a, "Bugle");
                ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/rcs/participant/ConversationDraftingUpdater$refreshNonRcsCapabilities$1", "invokeSuspend", 196, "ConversationDraftingUpdater.kt")).t("Could not get conversation data for conversationId: %s", conversationIdType.a());
                return fctx.a;
            }
            if (!cjob.f(bojhVarR)) {
                return fctx.a;
            }
            if (cjobVar.j.a()) {
                awjh awjhVar = (awjh) cjobVar.e.b();
                awjl awjlVar = this.e;
                this.b = 1;
                obj = awjhVar.i(awjlVar, this);
            } else {
                awjd awjdVar2 = (awjd) cjobVar.f.b();
                awjh awjhVar2 = (awjh) cjobVar.e.b();
                awjl awjlVar2 = this.e;
                this.a = awjdVar2;
                this.b = 2;
                obj = awjhVar2.e(awjlVar2, this);
                awjdVar = awjdVar2;
                if (obj != fcylVar) {
                    awjf awjfVarA = awjdVar.a((awjb) obj);
                    this.a = null;
                    this.b = 3;
                    obj = awjfVarA.a(this);
                }
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
            aubq aubqVar = (aubq) obj;
            cjob cjobVar2 = this.c;
            eiju eijuVarC = ((awhr) cjobVar2.g.b()).c(((alrj) cjobVar2.d.b()).b(aubqVar));
            eijuVarC.getClass();
            this.b = 4;
            obj = fdxs.c(eijuVarC, this);
        } else if (i != 2) {
            fctl.b(obj);
        } else {
            Object obj2 = this.a;
            fctl.b(obj);
            awjdVar = obj2;
            awjf awjfVarA2 = awjdVar.a((awjb) obj);
            this.a = null;
            this.b = 3;
            obj = awjfVarA2.a(this);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new cjny(this.c, this.d, this.e, fcxyVar);
    }
}
