package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;
import com.google.android.apps.messaging.shared.api.messaging.conversation.ConversationId;
import com.google.android.apps.messaging.shared.api.messaging.recipient.ResolvedRecipient;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cvta implements tdg {
    public final Context a;
    public final fcyh b;
    public final fdjx c;
    public final ConversationId d;
    public final aaft e;
    public final cvtf f;
    private final cqce g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cvta(Context context, fcyh fcyhVar, fdjx fdjxVar, ConversationId conversationId, cvtf cvtfVar, aaft aaftVar) {
        context.getClass();
        fcyhVar.getClass();
        fdjxVar.getClass();
        conversationId.getClass();
        aaftVar.getClass();
        this.a = context;
        this.b = fcyhVar;
        this.c = fdjxVar;
        this.d = conversationId;
        this.f = cvtfVar;
        this.e = aaftVar;
        this.g = cqce.g("Bugle", "UnblockUnspamBanner2");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.tdg
    public final fdvc a() {
        cvtf cvtfVar = this.f;
        return egwx.a(fdqc.b(new fdua(cvtfVar.a, cvtfVar.b, new cvtc(cvtfVar, null)), this.b), this.c, new cvsr(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.tdg
    public final boolean b() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final tdo c(boolean z, final ResolvedRecipient resolvedRecipient) {
        String string;
        String string2;
        if (z) {
            Context context = this.a;
            string = context.getString(R.string.unspam_banner_title_v2);
            string.getClass();
            string2 = context.getString(R.string.unspam_banner_body_v3);
            string2.getClass();
        } else {
            Context context2 = this.a;
            string = context2.getString(R.string.unspam_detected_title_v2);
            string.getClass();
            string2 = context2.getString(R.string.unspam_detected_body_v2);
            string2.getClass();
        }
        String str = string2;
        tdr tdrVar = new tdr();
        String string3 = this.a.getString(R.string.unspam_banner_end_button);
        string3.getClass();
        return new tdo("unblock_unspam_banner", string, str, tdrVar, new tdk(string3, new fdae() { // from class: cvso
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                cvta cvtaVar = this.a;
                auvw.k(cvtaVar.c, cvtaVar.b, null, new cvss(cvtaVar, resolvedRecipient, null), 2);
                return fctx.a;
            }
        }), null, false, null, null, 1568);
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r0v19, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(ResolvedRecipient resolvedRecipient, fcxy fcxyVar) throws Throwable {
        cvsz cvszVar;
        ResolvedRecipient resolvedRecipient2;
        if (fcxyVar instanceof cvsz) {
            cvszVar = (cvsz) fcxyVar;
            int i = cvszVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cvszVar.d = i - Integer.MIN_VALUE;
            } else {
                cvszVar = new cvsz(this, fcxyVar);
            }
        }
        cvsz cvszVar2 = cvszVar;
        Object objC = cvszVar2.b;
        fcyl fcylVar = fcyl.a;
        int i2 = cvszVar2.d;
        if (i2 == 0) {
            fctl.b(objC);
            if (resolvedRecipient == null || !(resolvedRecipient.H().b() || resolvedRecipient.z())) {
                cvtf cvtfVar = this.f;
                auvw.k(cvtfVar.c, null, null, new cvte(cvtfVar, this.d, null), 3);
                eieu eieuVarH = eiiy.h("UnblockUnspamBanner2: undoUnarchiveClick");
                try {
                    auvw.k(this.c, null, null, new cvsv(this, null), 3);
                    fczl.a(eieuVarH, null);
                    return fctx.a;
                } finally {
                    try {
                        throw th;
                    } finally {
                    }
                }
            }
            elka elkaVarA = cvsq.a(resolvedRecipient.z());
            int iB = cvsq.b(resolvedRecipient.z());
            cvtf cvtfVar2 = this.f;
            ConversationId conversationId = this.d;
            cvszVar2.a = resolvedRecipient;
            cvszVar2.d = 1;
            objC = ((cpjw) cvtfVar2.e.b()).c(cpkg.a(1 == (9069 & 1) ? null : resolvedRecipient.z() ? false : null, (9069 & 2) != 0 ? null : resolvedRecipient.H().b() ? false : null, (9069 & 4) != 0 ? csdl.b : null, (9069 & 16) != 0 ? null : conversationId, null, (9069 & 128) != 0 ? null : resolvedRecipient, (!((9069 & 512) == 0)) | false, (9069 & 1024) != 0 ? null : elkaVarA, 3, iB, (9069 & 8192) != 0 ? 2 : 0, (9069 & 16384) != 0 ? null : null), cvszVar2);
            if (objC == fcylVar) {
                return fcylVar;
            }
            resolvedRecipient2 = resolvedRecipient;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = cvszVar2.a;
            fctl.b(objC);
            resolvedRecipient2 = obj;
        }
        cpkr cpkrVar = (cpkr) objC;
        if (cpkrVar == null) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        int i3 = resolvedRecipient2.z() ? resolvedRecipient2.H().d() ? R.string.unblock_unspam_snackbar : R.string.unblock_snackbar : R.string.unspam_snackbar;
        fdci fdciVar = new fdci();
        fdciVar.a = resolvedRecipient2.g().G(true).a;
        if (fdciVar.a == null) {
            this.g.r("Failed to set display destination in snackbar message for unblock/unspam banner because normalized destination is null");
            fdciVar.a = "";
        }
        elka elkaVarA2 = cvsq.a(resolvedRecipient2.z());
        int iB2 = cvsq.b(resolvedRecipient2.z());
        eieu eieuVarH2 = eiiy.h("UnblockUnspamBanner2: undoUnblockUnspamClick");
        try {
            auvw.k(this.c, null, null, new cvsy(this, i3, fdciVar, cpkrVar, elkaVarA2, iB2, null), 3);
            fczl.a(eieuVarH2, null);
            return fctx.a;
        } finally {
        }
    }
}
