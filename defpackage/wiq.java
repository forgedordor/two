package defpackage;

import android.net.Uri;
import android.text.format.Formatter;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.conversation.draft.EditingData;
import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wiq {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentController");
    public static final wlk b = new wlk(true, 104857600, true, true, 10, eoob.e(6));
    private final fctc A;
    public final fcyh c;
    public final fdjx d;
    public final fdjx e;
    public final wre f;
    public final wli g;
    public final wjc h;
    public final xee i;
    public final fcsu j;
    public final whk k;
    public final aqdn l;
    public final ejya m;
    public final fcsu n;
    public final fcsu o;
    public final fdvc p;
    public final dnib q;
    public final whw r;
    private final wmp s;
    private final fduj t;
    private final wob u;
    private final whe v;
    private final fcsu w;
    private final woh x;
    private final wkt y;
    private final dlvl z;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wiq(fcyh fcyhVar, fdjx fdjxVar, fdjx fdjxVar2, wre wreVar, wmp wmpVar, wli wliVar, wjc wjcVar, fduj fdujVar, wob wobVar, whe wheVar, xee xeeVar, final fcsu fcsuVar, fcsu fcsuVar2, whk whkVar, aqdn aqdnVar, fcsu fcsuVar3, ejya ejyaVar, woh wohVar, wkt wktVar, fcsu fcsuVar4, dlvl dlvlVar, vuc vucVar, fcsu fcsuVar5) {
        fcyhVar.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        wreVar.getClass();
        wjcVar.getClass();
        fdujVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        wohVar.getClass();
        wktVar.getClass();
        fcsuVar4.getClass();
        dlvlVar.getClass();
        vucVar.getClass();
        this.c = fcyhVar;
        this.d = fdjxVar;
        this.e = fdjxVar2;
        this.f = wreVar;
        this.s = wmpVar;
        this.g = wliVar;
        this.h = wjcVar;
        this.t = fdujVar;
        this.u = wobVar;
        this.v = wheVar;
        this.i = xeeVar;
        this.j = fcsuVar2;
        this.k = whkVar;
        this.l = aqdnVar;
        this.w = fcsuVar3;
        this.m = ejyaVar;
        this.x = wohVar;
        this.y = wktVar;
        this.n = fcsuVar4;
        this.z = dlvlVar;
        this.o = fcsuVar5;
        this.A = fctd.a(new fdae() { // from class: whm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                ekrg ekrgVar = wiq.a;
                return (vwj) fcsuVar.b();
            }
        });
        this.p = fdtg.b(new wip(new wim(fdujVar)), fdjxVar2, fdur.a, b);
        this.r = new whw(this);
        this.q = new wig(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final vwj a() {
        Object objA = this.A.a();
        objA.getClass();
        return (vwj) objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(vvs vvsVar, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.c), new whr(null, this, vvsVar), fcxyVar);
    }

    /* JADX DEBUG: Class process forced to load method for inline: wmp.m(wmp, java.lang.String, java.lang.String, fdae, fdae, int):void */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v11, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(vvs vvsVar, wlk wlkVar, fcxy fcxyVar) throws Throwable {
        whs whsVar;
        final vvs vvsVar2 = vvsVar;
        final wlk wlkVar2 = wlkVar;
        if (fcxyVar instanceof whs) {
            whsVar = (whs) fcxyVar;
            int i = whsVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                whsVar.d = i - Integer.MIN_VALUE;
            } else {
                whsVar = new whs(this, fcxyVar);
            }
        }
        Object objA = whsVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = whsVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            xee xeeVar = this.i;
            whsVar.a = vvsVar2;
            whsVar.e = wlkVar2;
            whsVar.d = 1;
            objA = xeeVar.a(vvsVar2, wlkVar2, whsVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wlk wlkVar3 = whsVar.e;
            Object obj = whsVar.a;
            fctl.b(objA);
            wlkVar2 = wlkVar3;
            vvsVar2 = obj;
        }
        if (((Boolean) objA).booleanValue()) {
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentController", "addSizedAttachment-xIRbtt8", 237, "DraftAttachmentController.kt")).D("addAttachment showing video trimmer dialog: %s, %s", vvsVar2, wlkVar2);
            final wmp wmpVar = this.s;
            final fdae fdaeVar = new fdae() { // from class: whn
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdae
                public final Object invoke() {
                    wiq wiqVar = this.a;
                    auvw.k(wiqVar.e, null, null, new whu(wiqVar, vvsVar2, wlkVar2, null), 3);
                    return fctx.a;
                }
            };
            wmpVar.d.d(true, new fdap() { // from class: wln
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    ((ahat) obj2).getClass();
                    wmp wmpVar2 = wmpVar;
                    return new djmj(wmp.n(wmpVar2, R.string.video_trimmer_dialog_text), null, null, wmp.n(wmpVar2, R.string.video_trimmer_dialog_title), false, false, new dktq(wmp.n(wmpVar2, R.string.video_trimmer_dialog_positive_button), fdaeVar), new dktq(wmp.n(wmpVar2, R.string.video_trimmer_dialog_negative_button), new fdae() { // from class: wlm
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            return fctx.a;
                        }
                    }), null, 310);
                }
            });
            return null;
        }
        ekrg ekrgVar = a;
        ekrw ekrwVarH = ekrgVar.h();
        ekrz ekrzVar = eksq.a;
        ekrwVarH.X(ekrzVar, "BugleComposeRow2");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentController", "addSizedAttachment-xIRbtt8", 257, "DraftAttachmentController.kt")).D("Begin addAttachment with constraints: %s, %s", new whq(vvsVar2), wlkVar2);
        final fdci fdciVar = new fdci();
        vvw vvwVarB = this.f.b(new fdap() { // from class: who
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj2) {
                wmq wmqVar;
                vvw vvwVar = (vvw) obj2;
                vvwVar.getClass();
                wlk wlkVar4 = wlkVar2;
                wlkVar4.getClass();
                vvs vvsVar3 = vvsVar2;
                vvsVar3.getClass();
                List list = vvwVar.b;
                if (list.isEmpty()) {
                    wmqVar = this.a.g.a(wlkVar4, fcva.ai(list, vvsVar3)).g;
                } else {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (dlth.a(vvsVar3, (vvs) it.next())) {
                            wmqVar = wmq.a;
                            break;
                        }
                    }
                    wmqVar = this.a.g.a(wlkVar4, fcva.ai(list, vvsVar3)).g;
                }
                fdciVar.a = wmqVar;
                return wmqVar == wmq.g ? vvw.c(vvwVar, null, fcva.ai(list, vvsVar3), null, false, null, null, false, 0, null, 2045) : vvwVar;
            }
        });
        Object obj2 = fdciVar.a;
        if (obj2 == null) {
            throw new IllegalStateException("Result was not set during addToMutableDraftState");
        }
        whp whpVar = new whp((wmq) obj2, vvwVarB.b);
        wmq wmqVar = whpVar.a;
        if (wmqVar == wmq.g) {
            ekrw ekrwVarG = ekrgVar.g();
            ekrwVarG.X(ekrzVar, "BugleComposeRow2");
            ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentController", "addSizedAttachment-xIRbtt8", 261, "DraftAttachmentController.kt")).t("addToMutableDraftState result: %s", whpVar);
            return whpVar;
        }
        ekrw ekrwVarE2 = ekrgVar.e();
        ekrwVarE2.X(ekrzVar, "BugleComposeRow2");
        ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentController", "addSizedAttachment-xIRbtt8", 263, "DraftAttachmentController.kt")).t("addToMutableDraftState result: %s", whpVar);
        wmp wmpVar2 = this.s;
        wlkVar2.getClass();
        switch (wmqVar.ordinal()) {
            case 0:
                wmp.m(wmpVar2, wmp.n(wmpVar2, R.string.add_duplicate_attachment_notice_text), null, null, null, 14);
                return whpVar;
            case 1:
                wmpVar2.e();
                return whpVar;
            case 2:
                wmp.m(wmpVar2, qxq.b(wmpVar2.a, R.string.add_too_many_attachments_count_limit_notice_text, "attachment_limit", Integer.valueOf(wlkVar2.e)), wmp.n(wmpVar2, R.string.attachment_limit_reached_notice_title), null, null, 12);
                return whpVar;
            case 3:
                wmpVar2.l(wlkVar2);
                return whpVar;
            case 4:
                wmp.m(wmpVar2, wmpVar2.d(R.string.add_single_attachment_too_large_notice_text, Formatter.formatFileSize(wmpVar2.a, wlkVar2.b)), null, null, null, 14);
                return whpVar;
            case 5:
                wmpVar2.f();
                return whpVar;
            case 6:
                throw new IllegalArgumentException("Cannot show add notice for ACCEPTED");
            default:
                throw new fctg();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object d(vvs vvsVar, fcxy fcxyVar) {
        Object obj;
        Object objF;
        if (vvsVar instanceof vvr) {
            vvr vvrVar = (vvr) vvsVar;
            this.x.a(vvrVar);
            obj = vvrVar.a;
        } else if (vvsVar instanceof vvn) {
            obj = ((vvn) vvsVar).b;
        } else {
            if (!(vvsVar instanceof vvo)) {
                boolean z = vvsVar instanceof vvm;
                if (!z) {
                    throw new fctg();
                }
                if (!z) {
                    throw new fctg();
                }
            }
            obj = null;
        }
        if (obj instanceof dlto) {
            ekrw ekrwVarG = a.g();
            ekrwVarG.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentController", "cleanUpRemovedAttachment", 350, "DraftAttachmentController.kt")).t("Removing from vCardFlowCache for %s", obj);
        }
        return ((vvsVar instanceof vvp) || (objF = f(vvsVar, fcxyVar)) != fcyl.a) ? fctx.a : objF;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(vvs vvsVar, fcxy fcxyVar) throws Throwable {
        whx whxVar;
        Object obj;
        vvo vvoVar;
        if (fcxyVar instanceof whx) {
            whxVar = (whx) fcxyVar;
            int i = whxVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                whxVar.d = i - Integer.MIN_VALUE;
            } else {
                whxVar = new whx(this, fcxyVar);
            }
        }
        Object objA = whxVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = whxVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            if (!(vvsVar instanceof vvo)) {
                if (!(vvsVar instanceof vvn) && !(vvsVar instanceof vvm) && !(vvsVar instanceof vvr)) {
                    throw new fctg();
                }
                vvsVar.getClass();
                return vvsVar;
            }
            vvo vvoVar2 = (vvo) vvsVar;
            if (vvoVar2.d != null) {
                vvsVar.getClass();
                return vvsVar;
            }
            ekrw ekrwVarG = a.g();
            ekrwVarG.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentController", "getSizedAttachment-luYlX0k", 205, "DraftAttachmentController.kt")).q("Getting size bytes for Unresolved attachment without sizeBytes");
            dlvl dlvlVar = this.z;
            Uri uri = vvoVar2.c;
            dlvv dlvvVar = dlvv.a;
            whxVar.a = vvsVar;
            whxVar.d = 1;
            objA = dlvlVar.a(uri, dlvvVar, whxVar);
            obj = vvsVar;
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = whxVar.a;
            fctl.b(objA);
            obj = obj2;
        }
        dlvd dlvdVar = (dlvd) objA;
        Long l = null;
        if (dlvdVar != null) {
            try {
                Long lD = dlvdVar.d();
                fczl.a(dlvdVar, null);
                l = lD;
            } finally {
            }
        }
        if (l != null) {
            ekrw ekrwVarF = a.f();
            ekrwVarF.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarF.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentController", "getSizedAttachment-luYlX0k", 213, "DraftAttachmentController.kt")).s("Retrieved size bytes for Unresolved attachment %s", l.longValue());
            vvo vvoVar3 = (vvo) obj;
            vvoVar = new vvo(vvoVar3.a, vvoVar3.b, vvoVar3.c, l, vvoVar3.e);
        } else {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentController", "getSizedAttachment-luYlX0k", 218, "DraftAttachmentController.kt")).t("Failed to retrieve size bytes for Unresolved attachment %s", obj);
            vvoVar = (vvo) obj;
        }
        vvoVar.getClass();
        return vvoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object f(vvs vvsVar, fcxy fcxyVar) {
        Object objB;
        vvr vvrVar = vvsVar instanceof vvr ? (vvr) vvsVar : null;
        Uri uri = vvrVar != null ? vvrVar.b.c : null;
        if (uri != null) {
            wob wobVar = this.u;
            if (wobVar.c(uri) && (objB = wobVar.b(uri, fcxyVar)) == fcyl.a) {
                return objB;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(vvs vvsVar, fcxy fcxyVar) throws Throwable {
        wij wijVar;
        Object obj;
        Object obj2;
        if (fcxyVar instanceof wij) {
            wijVar = (wij) fcxyVar;
            int i = wijVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                wijVar.d = i - Integer.MIN_VALUE;
            } else {
                wijVar = new wij(this, fcxyVar);
            }
        }
        Object objA = wijVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = wijVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            boolean z = vvsVar instanceof vvp;
            obj = vvsVar;
            if (z) {
                whe wheVar = this.v;
                wijVar.a = vvsVar;
                wijVar.d = 1;
                objA = fdin.a(eicg.a(wheVar.c), new wha(null, (vvp) vvsVar, wheVar), wijVar);
                obj2 = vvsVar;
                if (objA == fcylVar) {
                    return fcylVar;
                }
            }
            EditingData editingData = ((vvw) this.f.a.c()).f;
            if (((Boolean) this.w.b()).booleanValue() || editingData == null) {
                return false;
            }
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentController", "shouldRejectAttachmentEarly", 186, "DraftAttachmentController.kt")).D("Skipping addAttachment because draft is editing message: %s, %s", obj, editingData);
            wmp wmpVar = this.s;
            wmp.m(wmpVar, wmp.n(wmpVar, R.string.error_text_attachment_with_draft_edit), null, null, null, 14);
            return true;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        Object obj3 = wijVar.a;
        fctl.b(objA);
        obj2 = obj3;
        obj = obj2;
        if (!((Boolean) objA).booleanValue()) {
            ekrw ekrwVarI = a.i();
            ekrwVarI.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarI.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/draft/attachment/DraftAttachmentController", "shouldRejectAttachmentEarly", 178, "DraftAttachmentController.kt")).t("Attachment blocked by security filter: silently rejecting %s", obj2);
            return true;
        }
        EditingData editingData2 = ((vvw) this.f.a.c()).f;
        if (((Boolean) this.w.b()).booleanValue()) {
        }
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h(fdap fdapVar) {
        auvw.k(this.e, null, null, new wii(this, fdapVar, null), 3);
    }
}
