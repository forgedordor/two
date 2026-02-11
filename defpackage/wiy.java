package defpackage;

import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class wiy extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    int d;
    final /* synthetic */ vvp e;
    final /* synthetic */ wjc f;
    final /* synthetic */ int g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wiy(vvp vvpVar, wjc wjcVar, int i, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.e = vvpVar;
        this.f = wjcVar;
        this.g = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((wiy) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a4, code lost:
    
        if (r12 != r0) goto L22;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Exception {
        final vvp vvpVar;
        int i;
        Object obj2;
        Exception e;
        vvr vvrVar;
        fcyl fcylVar = fcyl.a;
        int i2 = this.d;
        if (i2 == 0) {
            fctl.b(obj);
            ekrw ekrwVarF = wjc.a.f();
            ekrwVarF.X(eksq.a, "BugleComposeRow2");
            ekrd ekrdVar = (ekrd) ekrwVarF.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentState$launchProcessing$1", "invokeSuspend", 195, "DraftAttachmentState.kt");
            vvpVar = this.e;
            ekrdVar.t("Processing starting for %s", vvpVar);
            wjc wjcVar = this.f;
            i = this.g;
            try {
                wpa wpaVar = wjcVar.g;
                this.a = vvpVar;
                this.b = wjcVar;
                this.c = i;
                this.d = 1;
                Object objA = wpaVar.a(vvpVar, this);
                if (objA != fcylVar) {
                    obj2 = wjcVar;
                    obj = objA;
                }
                return fcylVar;
            } catch (Exception e2) {
                obj2 = wjcVar;
                e = e2;
                if (!(e instanceof CancellationException) || (e instanceof InterruptedException)) {
                    throw e;
                }
                ekrw ekrwVarI = wjc.a.i();
                ekrwVarI.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ((ekrd) ekrwVarI).g(e).h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentState$launchProcessing$1", "invokeSuspend", BasePaymentResult.ERROR_REQUEST_TIMEOUT, "DraftAttachmentState.kt")).t("Exception when processing: removing %s", vvpVar);
                wjc wjcVar2 = (wjc) obj2;
                wjcVar2.b.c(new fdap() { // from class: wis
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj3) {
                        vvw vvwVar = (vvw) obj3;
                        vvwVar.getClass();
                        List listAq = fcva.aq(vvwVar.b);
                        listAq.remove(vvpVar);
                        return vvw.c(vvwVar, null, listAq, null, false, null, null, false, 0, null, 2045);
                    }
                });
                ((vth) wjcVar2.e.b()).b(vvpVar, i);
                return fctx.a;
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                vvrVar = (vvr) this.a;
                fctl.b(obj);
                ekrw ekrwVarF2 = wjc.a.f();
                ekrwVarF2.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarF2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentState$launchProcessing$1", "invokeSuspend", 225, "DraftAttachmentState.kt")).t("Post processed attachment triggered, ready to update draft state with %s.", vvrVar);
                this.f.e(this.e, this.g, vvrVar);
                return fctx.a;
            }
            fctl.b(obj);
            vvrVar = (vvr) obj;
            ekrw ekrwVarF22 = wjc.a.f();
            ekrwVarF22.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarF22.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentState$launchProcessing$1", "invokeSuspend", 225, "DraftAttachmentState.kt")).t("Post processed attachment triggered, ready to update draft state with %s.", vvrVar);
            this.f.e(this.e, this.g, vvrVar);
            return fctx.a;
        }
        i = this.c;
        obj2 = this.b;
        vvpVar = (vvp) this.a;
        try {
            fctl.b(obj);
        } catch (Exception e3) {
            e = e3;
            if (e instanceof CancellationException) {
            }
            throw e;
        }
        vvr vvrVar2 = (vvr) obj;
        ekrw ekrwVarF3 = wjc.a.f();
        ekrwVarF3.X(eksq.a, "BugleComposeRow2");
        ((ekrd) ekrwVarF3.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentState$launchProcessing$1", "invokeSuspend", 210, "DraftAttachmentState.kt")).t("Processing finished for %s", this.e);
        wjc wjcVar3 = this.f;
        if (wjcVar3.d.a()) {
            woh wohVar = wjcVar3.c;
            boolean z = ((vvw) wjcVar3.b.a.c()).h;
            this.a = null;
            this.b = null;
            this.d = 2;
            obj = wohVar.b(vvrVar2, z, this);
        } else {
            woh wohVar2 = wjcVar3.c;
            this.a = vvrVar2;
            this.b = null;
            this.d = 3;
            if (wohVar2.c(vvrVar2) != fcylVar) {
                vvrVar = vvrVar2;
                ekrw ekrwVarF222 = wjc.a.f();
                ekrwVarF222.X(eksq.a, "BugleComposeRow2");
                ((ekrd) ekrwVarF222.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentState$launchProcessing$1", "invokeSuspend", 225, "DraftAttachmentState.kt")).t("Post processed attachment triggered, ready to update draft state with %s.", vvrVar);
                this.f.e(this.e, this.g, vvrVar);
                return fctx.a;
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new wiy(this.e, this.f, this.g, fcxyVar);
    }
}
