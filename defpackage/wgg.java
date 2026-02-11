package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes2.dex */
final /* synthetic */ class wgg extends fdbb implements fdav {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wgg(Object obj) {
        super(4, obj, wgk.class, "uiDataForReason", "uiDataForReason(Lcom/google/android/apps/messaging/shared/api/messaging/ComposeDisabledReason;Lcom/google/android/apps/messaging/shared/api/messaging/ConversationProperties;Z)Lcom/google/android/apps/messaging/conversation2/bottomcontent/composerow/disabled/DisabledComposeRowUiData;", 4);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00e6  */
    @Override // defpackage.fdav
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2, Object obj3, Object obj4) {
        wgl wglVarB;
        ajli ajliVar = (ajli) obj;
        ajlk ajlkVar = (ajlk) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        final wgk wgkVar = (wgk) this.b;
        String strM = ajlkVar.m();
        switch (ajliVar) {
            case NONE:
                wglVarB = null;
                if (wglVarB != null) {
                    ekrw ekrwVarH = wgk.a.h();
                    ekrwVarH.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/disabled/DisabledComposeRowUiAdapterImpl", "uiDataForReason", 100, "DisabledComposeRowUiAdapterImpl.kt")).t("Composition is disabled: %s", ajliVar);
                } else {
                    ekrw ekrwVarG = wgk.a.g();
                    ekrwVarG.X(eksq.a, "BugleComposeRow2");
                    ((ekrd) ekrwVarG.h("com/google/android/apps/messaging/conversation2/bottomcontent/composerow/disabled/DisabledComposeRowUiAdapterImpl", "uiDataForReason", 102, "DisabledComposeRowUiAdapterImpl.kt")).t("Composition is enabled: %s", ajliVar);
                }
                cida cidaVar = (cida) wgkVar.h.b();
                ajliVar.getClass();
                ajlkVar.getClass();
                auvw.k(cidaVar.c, null, null, new cicz(ajlkVar, cidaVar, ajliVar, null), 3);
                return wglVarB;
            case CONVERSATION_UNKNOWN:
                wglVarB = wgkVar.b(R.string.conversation_unknown_info_line);
                if (wglVarB != null) {
                }
                cida cidaVar2 = (cida) wgkVar.h.b();
                ajliVar.getClass();
                ajlkVar.getClass();
                auvw.k(cidaVar2.c, null, null, new cicz(ajlkVar, cidaVar2, ajliVar, null), 3);
                return wglVarB;
            case GROUP_EMPTY:
                wglVarB = wgkVar.b(R.string.group_empty_info_line);
                if (wglVarB != null) {
                }
                cida cidaVar22 = (cida) wgkVar.h.b();
                ajliVar.getClass();
                ajlkVar.getClass();
                auvw.k(cidaVar22.c, null, null, new cicz(ajlkVar, cidaVar22, ajliVar, null), 3);
                return wglVarB;
            case GROUP_TOO_LARGE:
                wglVarB = wgkVar.b(R.string.group_too_large_info_line);
                if (wglVarB != null) {
                }
                cida cidaVar222 = (cida) wgkVar.h.b();
                ajliVar.getClass();
                ajlkVar.getClass();
                auvw.k(cidaVar222.c, null, null, new cicz(ajlkVar, cidaVar222, ajliVar, null), 3);
                return wglVarB;
            case GROUP_NOT_A_MEMBER:
                wglVarB = wgkVar.b(R.string.group_not_a_member_info_line);
                if (wglVarB != null) {
                }
                cida cidaVar2222 = (cida) wgkVar.h.b();
                ajliVar.getClass();
                ajlkVar.getClass();
                auvw.k(cidaVar2222.c, null, null, new cicz(ajlkVar, cidaVar2222, ajliVar, null), 3);
                return wglVarB;
            case RECIPIENT_INCOMING_ONLY:
                wglVarB = wgkVar.c(null, R.string.recipient_incoming_only_info_learn_more, new fdae() { // from class: wfp
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        final wgk wgkVar2 = wgkVar;
                        wgkVar2.d.d(true, new fdap() { // from class: wfu
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.fdap
                            public final Object invoke(Object obj5) {
                                final ahat ahatVar = (ahat) obj5;
                                ahatVar.getClass();
                                Context context = wgkVar2.b;
                                String string = context.getString(R.string.recipient_incoming_only_dialog_body);
                                string.getClass();
                                String string2 = context.getString(android.R.string.ok);
                                string2.getClass();
                                return new djmj(string, null, null, null, false, false, new dktq(string2, new fdae() { // from class: wfv
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.fdae
                                    public final Object invoke() {
                                        ahatVar.a();
                                        return fctx.a;
                                    }
                                }), null, null, 446);
                            }
                        });
                        return fctx.a;
                    }
                });
                if (wglVarB != null) {
                }
                cida cidaVar22222 = (cida) wgkVar.h.b();
                ajliVar.getClass();
                ajlkVar.getClass();
                auvw.k(cidaVar22222.c, null, null, new cicz(ajlkVar, cidaVar22222, ajliVar, null), 3);
                return wglVarB;
            case SELFIDENTITY_UNAVAILABLE:
                if (zBooleanValue) {
                    wglVarB = wgkVar.b(R.string.no_sim_inserted_info_line);
                }
                if (wglVarB != null) {
                }
                cida cidaVar222222 = (cida) wgkVar.h.b();
                ajliVar.getClass();
                ajlkVar.getClass();
                auvw.k(cidaVar222222.c, null, null, new cicz(ajlkVar, cidaVar222222, ajliVar, null), 3);
                return wglVarB;
            case RCS_DISCONNECTED:
                wglVarB = wgkVar.c(null, R.string.rcs_disconnected_error_info_change, new fdae() { // from class: wfq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        ((afzc) wgkVar.e.b()).h(agfb.a);
                        return fctx.a;
                    }
                });
                if (wglVarB != null) {
                }
                cida cidaVar2222222 = (cida) wgkVar.h.b();
                ajliVar.getClass();
                ajlkVar.getClass();
                auvw.k(cidaVar2222222.c, null, null, new cicz(ajlkVar, cidaVar2222222, ajliVar, null), 3);
                return wglVarB;
            case RCS_UNSUPPORTED_BY_CARRIER:
                wglVarB = wgkVar.c(strM, R.string.rcs_unsupported_error_info_learn_more, new fdae() { // from class: wfr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdae
                    public final Object invoke() {
                        ((afzc) wgkVar.e.b()).h(agey.a);
                        return fctx.a;
                    }
                });
                if (wglVarB != null) {
                }
                cida cidaVar22222222 = (cida) wgkVar.h.b();
                ajliVar.getClass();
                ajlkVar.getClass();
                auvw.k(cidaVar22222222.c, null, null, new cicz(ajlkVar, cidaVar22222222, ajliVar, null), 3);
                return wglVarB;
            case CONVERSATION_ENDED:
                wglVarB = wgkVar.g.a() ? wgkVar.b(R.string.conversation_ended_replies_not_available) : wgkVar.b(R.string.conversation_ended_info_line);
                if (wglVarB != null) {
                }
                cida cidaVar222222222 = (cida) wgkVar.h.b();
                ajliVar.getClass();
                ajlkVar.getClass();
                auvw.k(cidaVar222222222.c, null, null, new cicz(ajlkVar, cidaVar222222222, ajliVar, null), 3);
                return wglVarB;
            case NOT_DEFAULT_SMS_APP:
                wglVarB = wgkVar.c(null, R.string.not_default_sms_app_error_info_change, new wgi(wgkVar));
                if (wglVarB != null) {
                }
                cida cidaVar2222222222 = (cida) wgkVar.h.b();
                ajliVar.getClass();
                ajlkVar.getClass();
                auvw.k(cidaVar2222222222.c, null, null, new cicz(ajlkVar, cidaVar2222222222, ajliVar, null), 3);
                return wglVarB;
            case GROUP_NO_SELF_NUMBER:
                wglVarB = wgkVar.c(null, R.string.group_no_phone_number_fix_add, new wgj(wgkVar));
                if (wglVarB != null) {
                }
                cida cidaVar22222222222 = (cida) wgkVar.h.b();
                ajliVar.getClass();
                ajlkVar.getClass();
                auvw.k(cidaVar22222222222.c, null, null, new cicz(ajlkVar, cidaVar22222222222, ajliVar, null), 3);
                return wglVarB;
            case PARENTAL_APPROVAL_REQUIRED:
                wglVarB = wgkVar.b(R.string.parental_approval_required);
                if (wglVarB != null) {
                }
                cida cidaVar222222222222 = (cida) wgkVar.h.b();
                ajliVar.getClass();
                ajlkVar.getClass();
                auvw.k(cidaVar222222222222.c, null, null, new cicz(ajlkVar, cidaVar222222222222, ajliVar, null), 3);
                return wglVarB;
            case RCS_GROUP_CREATION_IN_PROGRESS:
                wglVarB = wgkVar.b(R.string.rcs_group_creation_in_progress_info_line);
                if (wglVarB != null) {
                }
                cida cidaVar2222222222222 = (cida) wgkVar.h.b();
                ajliVar.getClass();
                ajlkVar.getClass();
                auvw.k(cidaVar2222222222222.c, null, null, new cicz(ajlkVar, cidaVar2222222222222, ajliVar, null), 3);
                return wglVarB;
            case GROUP_UNSUPPORTED_BY_MANUAL_SATELLITE:
                wglVarB = wgkVar.b(R.string.group_unsupported_by_manual_satellite_error_info);
                if (wglVarB != null) {
                }
                cida cidaVar22222222222222 = (cida) wgkVar.h.b();
                ajliVar.getClass();
                ajlkVar.getClass();
                auvw.k(cidaVar22222222222222.c, null, null, new cicz(ajlkVar, cidaVar22222222222222, ajliVar, null), 3);
                return wglVarB;
            default:
                throw new fctg();
        }
    }
}
