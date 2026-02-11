package defpackage;

import android.content.Context;
import android.net.Uri;
import com.google.android.apps.messaging.R;
import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class voj extends fcyz implements fdat {
    int a;
    final /* synthetic */ vok b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public voj(vok vokVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = vokVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((voj) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0022, code lost:
    
        r6 = (defpackage.anvx) defpackage.fdct.b(r6);
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        anvx anvxVar;
        final String strE;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i == 0) {
            vok vokVar = this.b;
            this.a = 1;
            obj = fdtc.c(vokVar.d, this);
            if (obj == fcylVar) {
                return fcylVar;
            }
        }
        Optional optional = (Optional) obj;
        if (optional == null || anvxVar == null || (strE = anvxVar.e()) == null) {
            return fctx.a;
        }
        try {
            final Uri uri = Uri.parse(anvxVar.d());
            if (!cqmz.p(uri)) {
                ((ekrd) vok.a.j().h("com/google/android/apps/messaging/conversation2/actions/verifiedbadge/RbmVerificationDialog$showDialog$1", "invokeSuspend", 60, "RbmVerificationDialog.kt")).q("Verifier logo is not a local resource. Not showing verification dialog.");
                return fctx.a;
            }
            final vok vokVar2 = this.b;
            vokVar2.e.d(true, new fdap() { // from class: voi
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.fdap
                public final Object invoke(Object obj2) {
                    Uri uri2 = uri;
                    uri2.getClass();
                    final vok vokVar3 = vokVar2;
                    Context context = vokVar3.b;
                    String strB = cpef.b(context.getString(R.string.rbm_verification_dialog_learn_more_v2));
                    strB.getClass();
                    String string = context.getString(R.string.rbm_verification_dialog_verified_message_generalized_v2, strB);
                    string.getClass();
                    fcti fctiVar = new fcti(strB, string);
                    String str = (String) fctiVar.a;
                    String str2 = (String) fctiVar.b;
                    djmu djmuVar = new djmu(uri2);
                    String string2 = context.getString(R.string.rbm_platform_generalized_verifier_title, strE);
                    string2.getClass();
                    List listB = fcva.b(new diin(dijs.h, str2.length() - str.length(), str2.length(), str, new fdap() { // from class: vog
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdap
                        public final Object invoke(Object obj3) {
                            ((afzc) vokVar3.f.b()).h(new agcz("verified", null, 2));
                            return true;
                        }
                    }));
                    String string3 = context.getString(R.string.rbm_verification_dialog_close_button_text_m2);
                    string3.getClass();
                    return new djmv(djmuVar, string2, str2, listB, new dktq(string3, new fdae() { // from class: voh
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            return fctx.a;
                        }
                    }), null, new fdae() { // from class: djmt
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.fdae
                        public final Object invoke() {
                            return fctx.a;
                        }
                    });
                }
            });
            return fctx.a;
        } catch (Exception e) {
            ((ekrd) ((ekrd) vok.a.j()).g(e).h("com/google/android/apps/messaging/conversation2/actions/verifiedbadge/RbmVerificationDialog$showDialog$1", "invokeSuspend", 50, "RbmVerificationDialog.kt")).t("Unable to parse verifier logo URI: %s. Not showing verification dialog.", anvxVar.d());
            return fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new voj(this.b, fcxyVar);
    }
}
