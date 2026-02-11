package defpackage;

import android.content.Context;
import android.view.View;
import com.google.android.apps.messaging.R;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Collection;
import j$.util.Optional;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cwwv implements acth {
    public final cjqw a;
    public final cwwx b;
    public final egzh c;
    public final Context d;
    private final cjrp e;
    private final eosc f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cwwv(cjqw cjqwVar, cjrp cjrpVar, cwwx cwwxVar, egzh egzhVar, eosc eoscVar, Context context) {
        this.a = cjqwVar;
        this.e = cjrpVar;
        this.b = cwwxVar;
        this.f = eoscVar;
        this.c = egzhVar;
        this.d = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.acth
    public final eiju a() {
        return this.e.c(cjqt.BANNER).h(new ejvr() { // from class: cwwr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            /* JADX WARN: Removed duplicated region for block: B:26:0x006b  */
            /* JADX WARN: Removed duplicated region for block: B:60:0x00db  */
            @Override // defpackage.ejvr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object apply(Object obj) {
                char c;
                char c2;
                final cjro cjroVar = (cjro) obj;
                actk actkVarL = actn.l();
                acte acteVar = (acte) actkVarL;
                acteVar.a = "google_tos_banner";
                actkVarL.c(R.drawable.gs_android_messages_vd_theme_24);
                String strV = dfpi.v();
                switch (strV.hashCode()) {
                    case -427685855:
                        if (!strV.equals("google_tos_banner_variant_a")) {
                            c = 65535;
                            break;
                        } else {
                            c = 0;
                            break;
                        }
                    case -427685854:
                        if (strV.equals("google_tos_banner_variant_b")) {
                            c = 1;
                            break;
                        }
                        break;
                    case -427685853:
                        if (strV.equals("google_tos_banner_variant_c")) {
                            c = 2;
                            break;
                        }
                        break;
                    case -427685852:
                        if (strV.equals("google_tos_banner_variant_d")) {
                            c = 3;
                            break;
                        }
                        break;
                    case -427685851:
                        if (strV.equals("google_tos_banner_variant_e")) {
                            c = 4;
                            break;
                        }
                        break;
                    case -427685850:
                        if (strV.equals("google_tos_banner_variant_f")) {
                            c = 5;
                            break;
                        }
                        break;
                    case -427685849:
                        if (strV.equals("google_tos_banner_variant_g")) {
                            c = 6;
                            break;
                        }
                        break;
                }
                int i = R.string.google_tos_banner_title_text_variant_a;
                switch (c) {
                    case 1:
                        i = R.string.google_tos_banner_title_text_variant_b;
                        break;
                    case 2:
                        i = R.string.google_tos_banner_title_text_variant_c;
                        break;
                    case 3:
                        i = R.string.google_tos_banner_title_text_variant_d;
                        break;
                    case 4:
                        i = R.string.google_tos_banner_title_text_variant_e;
                        break;
                    case 5:
                        i = R.string.google_tos_banner_title_text_variant_f;
                        break;
                    case 6:
                        i = R.string.google_tos_banner_title_text_variant_g;
                        break;
                }
                final cwwv cwwvVar = this.a;
                Context context = cwwvVar.d;
                acteVar.b = context.getString(i);
                String strV2 = dfpi.v();
                switch (strV2.hashCode()) {
                    case -427685855:
                        if (!strV2.equals("google_tos_banner_variant_a")) {
                            c2 = 65535;
                            break;
                        } else {
                            c2 = 0;
                            break;
                        }
                    case -427685854:
                        if (strV2.equals("google_tos_banner_variant_b")) {
                            c2 = 1;
                            break;
                        }
                        break;
                    case -427685853:
                        if (strV2.equals("google_tos_banner_variant_c")) {
                            c2 = 2;
                            break;
                        }
                        break;
                    case -427685852:
                        if (strV2.equals("google_tos_banner_variant_d")) {
                            c2 = 3;
                            break;
                        }
                        break;
                    case -427685851:
                        if (strV2.equals("google_tos_banner_variant_e")) {
                            c2 = 4;
                            break;
                        }
                        break;
                    case -427685850:
                        if (strV2.equals("google_tos_banner_variant_f")) {
                            c2 = 5;
                            break;
                        }
                        break;
                    case -427685849:
                        if (strV2.equals("google_tos_banner_variant_g")) {
                            c2 = 6;
                            break;
                        }
                        break;
                }
                int i2 = R.string.google_tos_banner_body_text_variant_a;
                switch (c2) {
                    case 1:
                        i2 = R.string.google_tos_banner_body_text_variant_b;
                        break;
                    case 2:
                        i2 = R.string.google_tos_banner_body_text_variant_c;
                        break;
                    case 3:
                        i2 = R.string.google_tos_banner_body_text_variant_d;
                        break;
                    case 4:
                        i2 = R.string.google_tos_banner_body_text_variant_e;
                        break;
                    case 5:
                        i2 = R.string.google_tos_banner_body_text_variant_f;
                        break;
                    case 6:
                        i2 = R.string.google_tos_banner_body_text_variant_g;
                        break;
                }
                acteVar.c = context.getString(i2);
                acteVar.d = context.getString(R.string.google_tos_banner_positive_button_text);
                acteVar.f = new actm() { // from class: cwws
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.actm
                    public final void a(egpr egprVar, View view) {
                        cwwv cwwvVar2 = cwwvVar;
                        cjqw cjqwVar = cwwvVar2.a;
                        cjqwVar.e(5);
                        cjqwVar.c(emfc.RCS_PROVISIONING_GOOGLE_TOS_BANNER_ACCEPTED, cjroVar);
                        cwwvVar2.c.a(eijx.e(null), "POPUP_KEY");
                    }
                };
                actkVarL.e(context.getString(R.string.google_tos_banner_negative_button_text));
                acteVar.e = new actm() { // from class: cwwt
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.actm
                    public final void a(egpr egprVar, View view) {
                        cwwv cwwvVar2 = cwwvVar;
                        cwwvVar2.b.a(egprVar, view);
                        cjqw cjqwVar = cwwvVar2.a;
                        cjqwVar.e(6);
                        cjqwVar.c(emfc.RCS_PROVISIONING_GOOGLE_TOS_BANNER_DISMISSED, cjroVar);
                    }
                };
                actkVarL.d(new cwwu(cwwvVar, cjroVar));
                return actkVarL.a();
            }
        }, this.f);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.acth
    public final eiju b() {
        final cjrp cjrpVar = this.e;
        return cjrpVar.d().i(new eooz() { // from class: cjrf
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj) {
                Optional optional = (Optional) obj;
                if (optional.isEmpty()) {
                    cjrp.a.m("shouldShowBanner: decided false, no ui was requested");
                    return eijx.e(false);
                }
                if (((cjqt) optional.get()).equals(cjqt.BANNER)) {
                    cjrp.a.m("shouldShowBanner: decided true");
                    return eijx.e(true);
                }
                if (((cjqt) optional.get()).equals(cjqt.BOTTOMSHEET)) {
                    cjrp cjrpVar2 = cjrpVar;
                    return cjrpVar2.c.c().h(new ejvr() { // from class: cjre
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) {
                            int iA;
                            cqce cqceVar = cjrp.a;
                            cjqt cjqtVar = cjqt.BANNER;
                            Optional optionalMax = Collection.EL.stream((ekgb) obj2).filter(new cjrl()).max(cjrp.b);
                            if (!optionalMax.isEmpty()) {
                                cjqt cjqtVarB = cjqt.b(((cjqu) optionalMax.get()).d);
                                if (cjqtVarB == null) {
                                    cjqtVarB = cjqt.UNRECOGNIZED;
                                }
                                if (cjqtVar.equals(cjqtVarB) && (iA = cjqr.a(((cjqu) optionalMax.get()).e)) != 0 && iA == 5) {
                                    cjrp.a.m("shouldShowBanner: decided true, user just accepted banner");
                                    return true;
                                }
                            }
                            cjrp.a.m("shouldShowBanner: decided false, bottomsheet was requested");
                            return false;
                        }
                    }, cjrpVar2.e);
                }
                cjrp.a.m("shouldShowBanner: decided false");
                return eijx.e(false);
            }
        }, cjrpVar.d);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.acth
    public final /* synthetic */ Set c() {
        return new ekph(cdpg.HOME);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.acth
    public final int d() {
        return 2;
    }
}
