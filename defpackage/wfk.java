package defpackage;

import android.content.Context;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wfk {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/directsend/imagecompression/DirectSendImageCompressionUiAdapter");
    public final Context b;
    public final fdjx c;
    public final fcsu d;
    public final ahax e;
    public final fcsu f;
    private final eygg g;
    private final wre h;
    private final aqht i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wfk(Context context, fdjx fdjxVar, fdjx fdjxVar2, fcsu fcsuVar, ahax ahaxVar, fcsu fcsuVar2, eygg eyggVar, wre wreVar, aqht aqhtVar) {
        context.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        fcsuVar.getClass();
        ahaxVar.getClass();
        fcsuVar2.getClass();
        eyggVar.getClass();
        wreVar.getClass();
        this.b = context;
        this.c = fdjxVar;
        this.d = fcsuVar;
        this.e = ahaxVar;
        this.f = fcsuVar2;
        this.g = eyggVar;
        this.h = wreVar;
        this.i = aqhtVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        wfd wfdVar;
        if (fcxyVar instanceof wfd) {
            wfdVar = (wfd) fcxyVar;
            int i = wfdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                wfdVar.c = i - Integer.MIN_VALUE;
            } else {
                wfdVar = new wfd(this, fcxyVar);
            }
        }
        Object objC = wfdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wfdVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            cmfo cmfoVar = (cmfo) this.f.b();
            wfdVar.c = 1;
            objC = cmfoVar.c(wfdVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return ((cqsz) objC).e ? wfm.a : wfm.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        if (!this.i.a()) {
            ekrw ekrwVarE = a.e();
            ekrwVarE.X(eksq.a, "BugleComposeRow2");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/directsend/imagecompression/DirectSendImageCompressionUiAdapter", "cancelAllAttachmentPostProcessing", 172, "DirectSendImageCompressionUiAdapter.kt")).q("Skipping cancelAllAttachmentPostProcessing");
            return;
        }
        wre wreVar = this.h;
        List<vvs> list = ((vvw) wreVar.a.c()).b;
        ekrg ekrgVar = a;
        ekrw ekrwVarG = ekrgVar.g();
        ekrz ekrzVar = eksq.a;
        ekrwVarG.X(ekrzVar, "BugleComposeRow2");
        ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/directsend/imagecompression/DirectSendImageCompressionUiAdapter", "cancelAllAttachmentPostProcessing", 178, "DirectSendImageCompressionUiAdapter.kt")).t("Cancelling attachment post processing after image compression settings change for %s", list);
        final ArrayList arrayList = new ArrayList(fcva.p(list, 10));
        for (vvs vvsVarA : list) {
            if ((vvsVarA instanceof vvr) && fdbq.f(vvt.b(vvsVarA), doid.a)) {
                ekrw ekrwVarE2 = ekrgVar.e();
                ekrwVarE2.X(ekrzVar, "BugleComposeRow2");
                ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/directsend/imagecompression/DirectSendImageCompressionUiAdapter", "cancelAllAttachmentPostProcessing", 188, "DirectSendImageCompressionUiAdapter.kt")).t("Cancelling post processing for %s", vvsVarA);
                vvsVarA = ((woh) this.g.b()).a((vvr) vvsVarA);
            }
            arrayList.add(vvsVarA);
        }
        List list2 = wreVar.a(new fdap() { // from class: wes
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                vvw vvwVar = (vvw) obj;
                vvwVar.getClass();
                return vvw.c(vvwVar, null, arrayList, null, false, null, null, false, 0, null, 2045);
            }
        }).b;
        if (!fdbq.f(list2, list)) {
            ekrw ekrwVarJ = ekrgVar.j();
            ekrwVarJ.X(ekrzVar, "BugleComposeRow2");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/directsend/imagecompression/DirectSendImageCompressionUiAdapter", "cancelAllAttachmentPostProcessing", BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED, "DirectSendImageCompressionUiAdapter.kt")).t("Attachments changed while cancelling attachment post processing, expected: %s", list);
        }
        ekrw ekrwVarH = ekrgVar.h();
        ekrwVarH.X(ekrzVar, "BugleComposeRow2");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/directsend/imagecompression/DirectSendImageCompressionUiAdapter", "cancelAllAttachmentPostProcessing", 209, "DirectSendImageCompressionUiAdapter.kt")).D("Cancelled attachment post processing and updated attachments to %s from %s", arrayList, list2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object c(wfm wfmVar, wfm wfmVar2) {
        ((ains) this.d.b()).e("Bugle.DirectSend.FastImageSending.OptionSelected.Count", wfn.a(wfmVar, wfmVar2) - 1);
        return fctx.a;
    }
}
