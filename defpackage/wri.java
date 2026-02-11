package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wri extends fcyz implements fdat {
    int a;
    final /* synthetic */ wrt b;
    private /* synthetic */ Object c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wri(fcxy fcxyVar, wrt wrtVar) {
        super(2, fcxyVar);
        this.b = wrtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((wri) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0044, code lost:
    
        if (r8 != r0) goto L21;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Exception {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
        } catch (Exception e) {
            if ((e instanceof CancellationException) || (e instanceof InterruptedException)) {
                throw e;
            }
            ekrw ekrwVarI = wrt.a.i();
            ekrwVarI.X(eksq.a, "BugleComposeRow2");
            ekrd ekrdVar = (ekrd) ((ekrd) ekrwVarI).g(e);
            wrt wrtVar = this.b;
            ekrdVar.X(cqnc.t, wrtVar.b);
            ((ekrd) ekrdVar.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/data/persistence/ConversationDraftPersistence$query$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 70, "ConversationDraftPersistence.kt")).q("Exception when querying draft");
            this.a = 3;
            if (wrtVar.c(this) != fcylVar) {
                return null;
            }
        }
        if (i == 0) {
            fctl.b(obj);
            wrt wrtVar2 = this.b;
            fcyh fcyhVarA = eicg.a(wrtVar2.d);
            wrj wrjVar = new wrj(null, wrtVar2);
            this.a = 1;
            obj = fdin.a(fcyhVarA, wrjVar, this);
            if (obj == fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                fctl.b(obj);
                return null;
            }
            fctl.b(obj);
            return (vvw) obj;
        }
        fctl.b(obj);
        bpbj bpbjVar = (bpbj) obj;
        if (bpbjVar == null) {
            return null;
        }
        wrt wrtVar3 = this.b;
        this.a = 2;
        obj = wrtVar3.e(bpbjVar, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        wri wriVar = new wri(fcxyVar, this.b);
        wriVar.c = obj;
        return wriVar;
    }
}
