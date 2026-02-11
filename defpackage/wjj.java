package defpackage;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class wjj extends fcyz implements fdat {
    int a;
    final /* synthetic */ wjy b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wjj(wjy wjyVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = wjyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((wjj) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x008e, code lost:
    
        if (r10 == r0) goto L26;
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
            if (i != 1) {
                if (!((Boolean) obj).booleanValue()) {
                    ekrw ekrwVarF = wjy.a.f();
                    ekrwVarF.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarF.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentUiAdapterImpl$1", "invokeSuspend", 79, "DraftAttachmentUiAdapterImpl.kt")).q("Adding attachment viewer result failed");
                }
            }
            return fctx.a;
        }
        ekrw ekrwVarG = wjy.a.g();
        ekrwVarG.X(eksq.a, "BugleComposeRow2");
        ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentUiAdapterImpl$1", "invokeSuspend", 57, "DraftAttachmentUiAdapterImpl.kt")).q("Checking to recover media viewer result");
        wjy wjyVar = this.b;
        this.a = 1;
        obj = wjyVar.l.a(this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        aggc aggcVar = (aggc) obj;
        ekrw ekrwVarG2 = wjy.a.g();
        ekrwVarG2.X(eksq.a, "BugleComposeRow2");
        ((ekrd) ekrwVarG2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentUiAdapterImpl$1", "invokeSuspend", 59, "DraftAttachmentUiAdapterImpl.kt")).t("Recovered media viewer result %s", aggcVar);
        wkl wklVarB = null;
        if (aggcVar != null) {
            wjy wjyVar2 = this.b;
            vth vthVar = (vth) wjyVar2.h.b();
            aqhi aqhiVar = wjyVar2.i;
            dltb dltbVar = wkn.b;
            doig doigVarA = aqhiVar.a() ? dohx.a(aggcVar.a) : null;
            wklVarB = wkn.b(aggcVar, vthVar.j(dltbVar, doigVarA != null ? doigVarA.b : null));
        }
        if (wklVarB != null) {
            wjy wjyVar3 = this.b;
            this.a = 2;
            obj = wjyVar3.f.b(wklVarB.a, this);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new wjj(this.b, fcxyVar);
    }
}
