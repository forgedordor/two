package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.apps.messaging.R;
import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class byed {
    private final fcsu c;
    private final fcsu d;
    private final aqhc e;
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/datamodel/tombstones/status/TombstoneStatusChecker");
    public static final ekhx a = ekhx.v(Integer.valueOf(BasePaymentResult.ERROR_BOT_DOMAIN_NOT_WHITELISTED), 229, 204, 221, 231, Integer.valueOf(BasePaymentResult.ERROR_REQUEST_FAILED), 225, 226, 218, 220, 230, 243, 244, 245);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public byed(fcsu fcsuVar, fcsu fcsuVar2, aqhc aqhcVar) {
        this.c = fcsuVar;
        this.d = fcsuVar2;
        this.e = aqhcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String a(Context context) {
        return context.getResources().getString(R.string.this_chat_is_no_longer_encrypted_v2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b(Context context) {
        return context.getResources().getString(R.string.this_chat_is_encrypted_v2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean d(int i) {
        return i == 117 || i == 23;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean e(int i) {
        return i == 209 || i == 208;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean f(int i) {
        return i == 211 || i == 217 || i == 239 || i == 249 || i == 248 || i == 247 || i == 246 || i == 250 || i == 240 || i == 245;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean g(int i) {
        return i >= 200 && i <= 270;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean h(List list, fcsu fcsuVar) {
        return ((Boolean) ((cczi) crbf.aE.get()).e()).booleanValue() && ((Optional) ((eyig) fcsuVar).a).isPresent() && list.size() == 1 && ((bajs) list.get(0)).c();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:100:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0208  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String c(List list, int i, boolean z, String str, String str2, String str3, String str4, Context context) throws Resources.NotFoundException {
        fcsu fcsuVar;
        Resources resources = context.getResources();
        String strA = aqbw.a() ? cssf.a(str3) : str3;
        if (list.isEmpty()) {
            if (i == 201) {
                return resources.getString(R.string.someone_left_group);
            }
            if (i == 200) {
                return resources.getString(R.string.someone_joined_group);
            }
        }
        if (i == 232 || i == 251 || i == 254 || i == 265) {
            return null;
        }
        switch (i) {
            case BasePaymentResult.ERROR_REQUEST_FAILED /* 200 */:
            case 225:
                if (bajt.j(list, str2)) {
                    return resources.getString(R.string.participant_joined_group, bajt.g(resources, list, str, true));
                }
                if (TextUtils.equals(str, str2)) {
                    fcsu fcsuVar2 = this.d;
                    return h(list, fcsuVar2) ? resources.getString(((cgse) ((Optional) ((eyig) fcsuVar2).a).get()).c(), bajt.f(resources, list, str)) : resources.getString(R.string.you_added_participant, bajt.f(resources, list, str));
                }
                fcsu fcsuVar3 = this.d;
                return h(list, fcsuVar3) ? resources.getString(((cgse) ((Optional) ((eyig) fcsuVar3).a).get()).a(), strA, bajt.f(resources, list, str)) : resources.getString(R.string.someone_added_participant, strA, bajt.f(resources, list, str));
            case BasePaymentResult.ERROR_REQUEST_TIMEOUT /* 201 */:
            case 227:
                return resources.getString(R.string.participant_left_group, bajt.g(resources, list, str, true));
            case BasePaymentResult.ERROR_REQUEST_CONNECTION_FAILED /* 202 */:
            case 228:
                return resources.getString(R.string.you_left_group);
            case BasePaymentResult.ERROR_BOT_DOMAIN_NOT_WHITELISTED /* 203 */:
            case 229:
                return apsb.a() ? TextUtils.equals(str, str2) ? resources.getString(R.string.you_created_group, bajt.f(resources, list, str)) : resources.getString(R.string.someone_else_created_group, strA, bajt.f(resources, list, str)) : TextUtils.equals(str, str2) ? resources.getString(R.string.you_created_rcs_group_v2, bajt.f(resources, list, str)) : resources.getString(R.string.someone_else_created_rcs_group, strA, bajt.f(resources, list, str));
            case 204:
                return apsb.a() ? TextUtils.equals(str, str2) ? resources.getString(R.string.you_created_group, bajt.f(resources, list, str)) : resources.getString(R.string.someone_else_created_group, strA, bajt.f(resources, list, str)) : TextUtils.equals(str, str2) ? resources.getString(R.string.you_created_mms_group, bajt.f(resources, list, str)) : resources.getString(R.string.someone_else_created_mms_group, strA, bajt.f(resources, list, str));
            case 205:
                return resources.getString(R.string.sms_broadcast_group_conversation_created) + "\n" + resources.getString(R.string.sms_broadcast_group_conversation_details);
            case 206:
                return apsb.a() ? resources.getString(R.string.one_on_one_chat_created, bajt.f(resources, list, str)) : resources.getString(R.string.text_conversation_tombstone, bajt.f(resources, list, str));
            case 207:
            case 213:
                return apsb.a() ? resources.getString(R.string.one_on_one_chat_created, bajt.f(resources, list, str)) : resources.getString(R.string.rcs_conversation_tombstone_v2, bajt.f(resources, list, str));
            case 208:
                return resources.getString(R.string.mms_group_conversation_changed_to) + "\n" + resources.getString(R.string.mms_group_conversation_details);
            case 209:
                return resources.getString(R.string.sms_broadcast_group_conversation_changed_to) + "\n" + resources.getString(R.string.sms_broadcast_group_conversation_details);
            case 210:
                return z ? context.getResources().getString(R.string.tombstone_show_link_previews) : context.getResources().getString(R.string.tombstone_show_link_previews_disabled);
            case 211:
                return resources.getString(R.string.tombstone_group_renamed_local, ejwk.b(str4));
            case 212:
                return resources.getString(R.string.please_try_again_later);
            case 214:
            case 222:
            case 236:
                return resources.getString(R.string.text_conversation_tombstone, bajt.f(resources, list, str));
            case 215:
            case 216:
            case 219:
            case 223:
            case 224:
            case 235:
                return resources.getString(R.string.rcs_conversation_tombstone_v2, bajt.f(resources, list, str));
            case 217:
                if (list.size() > 1) {
                    ((ekrd) ((ekrd) b.j()).h("com/google/android/apps/messaging/shared/datamodel/tombstones/status/TombstoneStatusChecker", "getTombstoneText", 467, "TombstoneStatusChecker.java")).q("Global group rename tombstone had more than one user reference, just using the first one.");
                } else {
                    ejwl.b(list.size() <= 1, "Global group rename tombstone must have at most one user reference");
                }
                if (list.isEmpty()) {
                    return resources.getString(R.string.tombstone_group_renamed_global_by_unknown, ejwk.b(str4));
                }
                bajs bajsVar = (bajs) list.get(0);
                return str.equals(bajsVar.b()) ? resources.getString(R.string.tombstone_group_renamed_global_by_you, ejwk.b(str4)) : resources.getString(R.string.tombstone_group_renamed_global_by_participant, bajsVar.a(), ejwk.b(str4));
            case 218:
                ejwl.b(list.size() <= 1, "Global group name cleared tombstone had more than one user reference: expected at most one.");
                if (list.isEmpty()) {
                    return resources.getString(R.string.tombstone_group_name_cleared_global_by_unknown);
                }
                bajs bajsVar2 = (bajs) list.get(0);
                return str.equals(bajsVar2.b()) ? resources.getString(R.string.tombstone_group_name_cleared_global_by_you) : resources.getString(R.string.tombstone_group_name_cleared_global_by_participant, bajsVar2.a());
            case 220:
            case 230:
                return (str2.isEmpty() || str2.equals(str)) ? resources.getString(R.string.tombstone_self_removed_from_group) : resources.getString(R.string.tombstone_self_removed_from_group_referrer_known, strA);
            case 221:
            case 231:
                if (TextUtils.equals(str, str2)) {
                    fcsu fcsuVar4 = this.d;
                    return h(list, fcsuVar4) ? resources.getString(((cgse) ((Optional) ((eyig) fcsuVar4).a).get()).d(), bajt.f(resources, list, str)) : resources.getString(R.string.tombstone_self_removing_others_from_group, bajt.f(resources, list, str));
                }
                fcsu fcsuVar5 = this.d;
                return h(list, fcsuVar5) ? resources.getString(((cgse) ((Optional) ((eyig) fcsuVar5).a).get()).b(), strA, bajt.f(resources, list, str)) : resources.getString(R.string.tombstone_removed_from_group_referrer_known, strA, bajt.f(resources, list, str));
            case 226:
                if (bajt.j(list, str2)) {
                    return resources.getString(R.string.participant_joined_group, bajt.g(resources, list, str, true));
                }
                if (TextUtils.equals(str, str2)) {
                    fcsu fcsuVar6 = this.d;
                    return h(list, fcsuVar6) ? resources.getString(((cgse) ((Optional) ((eyig) fcsuVar6).a).get()).c(), bajt.f(resources, list, str)) : resources.getString(R.string.you_added_participant, bajt.f(resources, list, str));
                }
                fcsu fcsuVar7 = this.d;
                return h(list, fcsuVar7) ? resources.getString(((cgse) ((Optional) ((eyig) fcsuVar7).a).get()).a(), strA, bajt.f(resources, list, str)) : resources.getString(R.string.someone_added_participant, strA, bajt.f(resources, list, str));
            case 232:
            case 251:
            case 254:
            case 265:
            default:
                cqaz.c(a.g(i, "Unknown bugle status in getTombstoneText: "));
                return null;
            case 233:
                return b(context);
            case 234:
            case 252:
                return a(context);
            case 237:
                return b(context);
            case 238:
                return a(context);
            case 239:
            case 246:
            case 247:
            case 248:
            case 249:
            case 250:
                return str4;
            case 240:
                return resources.getString(R.string.rbm_sim_change, str4);
            case 241:
                return resources.getString(R.string.rbm_privacy_notice);
            case 242:
                Optional optional = (Optional) this.c.b();
                if (optional.isPresent()) {
                    return ((cgsa) optional.get()).k();
                }
                fcsuVar = this.c;
                if (((Optional) fcsuVar.b()).isPresent()) {
                    return ((cgsa) ((Optional) fcsuVar.b()).get()).t();
                }
                boolean zEquals = TextUtils.equals(str, str2);
                return !TextUtils.isEmpty(str4) ? zEquals ? resources.getString(R.string.tombstone_self_changed_theme_with_theme_name, str4, resources.getString(R.string.change_link)) : resources.getString(R.string.tombstone_referrer_changed_theme_with_theme_name, strA, str4, resources.getString(R.string.change_link)) : zEquals ? resources.getString(R.string.tombstone_self_changed_theme, resources.getString(R.string.change_link)) : resources.getString(R.string.tombstone_referrer_changed_theme, strA, resources.getString(R.string.change_link));
            case 243:
                return resources.getString(R.string.reachability_tombstone_text, strA);
            case 244:
                return resources.getString(R.string.missed_video_call_tombstone_text, strA);
            case 245:
                boolean zEquals2 = TextUtils.equals(str, str2);
                if (!TextUtils.isEmpty(str4)) {
                }
                break;
            case 253:
                fcsuVar = this.c;
                if (((Optional) fcsuVar.b()).isPresent()) {
                }
                boolean zEquals22 = TextUtils.equals(str, str2);
                if (!TextUtils.isEmpty(str4)) {
                }
                break;
            case 255:
                return context.getString(R.string.tombstone_chatbot_unsubscribe_request_sent, context.getString(R.string.tombstone_chatbot_subscribe_link));
            case 256:
                return context.getString(R.string.tombstone_chatbot_subscribe_request_sent, context.getString(R.string.tombstone_chatbot_unsubscribe_link));
            case 257:
                return context.getString(R.string.tombstone_chatbot_unsubscribe_confirmed, context.getString(R.string.tombstone_chatbot_subscribe_link));
            case 258:
                return context.getString(R.string.tombstone_chatbot_subscribe_confirmed, context.getString(R.string.tombstone_chatbot_unsubscribe_link));
            case 259:
                return this.e.a() ? list.size() == 1 ? context.getString(R.string.tombstone_active_self_identity_changed, ((bajs) list.get(0)).a()) : context.getString(R.string.tombstone_active_self_identity_changed_unknown) : context.getString(R.string.tombstone_active_self_identity_changed_unknown);
            case 260:
                if (list.isEmpty()) {
                    return resources.getString(R.string.tombstone_group_icon_changed_global_by_unknown);
                }
                bajs bajsVar3 = (bajs) list.get(0);
                return str.equals(bajsVar3.b()) ? resources.getString(R.string.tombstone_group_icon_changed_global_by_you) : resources.getString(R.string.tombstone_group_icon_changed_global_by_participant, bajsVar3.a());
            case 261:
                if (list.isEmpty()) {
                    return resources.getString(R.string.tombstone_group_icon_cleared_global_by_unknown);
                }
                bajs bajsVar4 = (bajs) list.get(0);
                return str.equals(bajsVar4.b()) ? resources.getString(R.string.tombstone_group_icon_cleared_global_by_you) : resources.getString(R.string.tombstone_group_icon_cleared_global_by_participant, bajsVar4.a());
            case 262:
                return context.getString(R.string.tombstone_chatbot_unsubscribe_error, context.getString(R.string.tombstone_chatbot_subscription_error_link));
            case 263:
                return context.getString(R.string.tombstone_chatbot_subscribe_error, context.getString(R.string.tombstone_chatbot_subscription_error_link));
            case 264:
                return resources.getString(R.string.one_on_one_chat_created, bajt.f(resources, list, str));
            case 266:
                return context.getString(R.string.tombstone_chatbot_unsubscribe_confirmed, "");
            case 267:
                return context.getString(R.string.tombstone_chatbot_subscribe_confirmed, "");
            case 268:
                return resources.getString(R.string.emergency_conversation_qustionnaire);
            case 269:
                return context.getString(R.string.tombstone_chatbot_unsubscribe_request_sent, "");
            case 270:
                return context.getString(R.string.tombstone_chatbot_subscribe_request_sent, "");
        }
    }
}
