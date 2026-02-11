package com.google.android.apps.messaging.ui.conversation.message;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.car.app.hardware.info.EnergyProfile;
import com.android.vcard.VCardConstants;
import com.google.android.apps.messaging.R;
import defpackage.baea;
import defpackage.baeb;
import defpackage.bvur;
import defpackage.cczi;
import defpackage.cpfx;
import defpackage.cpga;
import defpackage.cqaz;
import defpackage.cvjl;
import defpackage.cwkt;
import defpackage.cwlc;
import defpackage.cwld;
import defpackage.cwlx;
import defpackage.dalo;
import defpackage.eifs;
import defpackage.eigp;
import defpackage.fcsu;
import defpackage.ley;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ConversationMessageTransferView extends cwlx {
    public baea a;
    public cwlc b;
    public baeb c;
    public dalo d;
    public cvjl e;
    public eigp f;
    public fcsu g;
    public fcsu h;
    private ViewGroup i;
    private ImageView j;
    private final int k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ConversationMessageTransferView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        inflate(context, R.layout.conversation_message_transfer_view, this);
        this.k = getResources().getDimensionPixelSize(R.dimen.message_transfer_attachment_padding);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final int d() {
        int iE = this.a.e();
        if (iE != 24 && iE != 210 && iE != 243) {
            switch (iE) {
                case 1:
                case 2:
                case 11:
                case 14:
                case 15:
                case 16:
                case 17:
                case 18:
                case 19:
                case 21:
                case 22:
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 10:
                case 20:
                    return (this.a.ag() && (this.a.ah() || this.a.ap())) ? R.drawable.ic_cancel_small_light : this.a.ao() ? R.drawable.quantum_gm_ic_play_circle_filled_white_24 : R.drawable.quantum_gm_ic_image_white_24;
                case 8:
                case 9:
                case 12:
                case 13:
                    return R.drawable.quantum_gm_ic_autorenew_white_24;
                default:
                    switch (iE) {
                        case VCardConstants.DEFAULT_PREF /* 100 */:
                        case 108:
                        case 109:
                            break;
                        case EnergyProfile.EVCONNECTOR_TYPE_OTHER /* 101 */:
                        case 106:
                        case 110:
                        case 115:
                            return R.drawable.quantum_gm_ic_file_download_white_24;
                        case 102:
                        case 103:
                        case 104:
                        case 105:
                            break;
                        case 107:
                        case 111:
                        case 112:
                            return R.drawable.quantum_gm_ic_autorenew_white_24;
                        default:
                            cqaz.c("unknown status " + this.a.e());
                        case 113:
                        case 114:
                        case 116:
                            return 0;
                    }
                    break;
            }
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final int e() {
        return (this.a.ag() && this.a.ah()) ? R.string.stop_send_description : this.b != null ? this.d.c(this.a.b(), this.a.p()) ? this.a.R() ? R.string.waiting_to_connect_tap_for_options : R.string.message_status_waiting_for_connection : this.a.Q() ? R.string.message_status_rcs_stuck_in_sending_hint : R.string.message_status_sending : R.string.message_status_sending;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0166  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(baea baeaVar) {
        int i;
        Drawable drawableE;
        this.a = baeaVar;
        cqaz.l(this.b);
        int iE = 0;
        if (this.a.ag()) {
            i = this.k;
            Context context = getContext();
            GradientDrawable gradientDrawableF = cvjl.f(context.getColor(R.color.message_transfer_background));
            gradientDrawableF.setStroke(context.getResources().getDimensionPixelSize(R.dimen.message_transfer_progress_border), context.getColor(R.color.message_transfer_border));
            drawableE = gradientDrawableF;
        } else {
            i = 0;
            drawableE = this.e.e();
        }
        setPadding(i, i, i, i);
        this.i.setBackground(drawableE);
        this.j.setImageResource(d());
        ViewGroup viewGroup = this.i;
        Resources resources = getResources();
        int iE2 = this.a.e();
        if (iE2 != 24) {
            switch (iE2) {
                case 1:
                case 2:
                case 11:
                case 16:
                    if (!this.a.ao()) {
                        iE = R.string.unknown_attachment_content_description;
                        break;
                    } else {
                        iE = R.string.video_thumbnail_view_play_button_content_description;
                        break;
                    }
                case 3:
                case 4:
                case 5:
                case 10:
                case 20:
                    iE = e();
                    break;
                case 6:
                case 7:
                    if ((!this.a.ap() && !this.a.ac()) || this.d.c(this.a.b(), this.a.p())) {
                        iE = e();
                        break;
                    } else {
                        iE = R.string.message_status_trouble_sending_retrying;
                        break;
                    }
                    break;
                case 8:
                case 9:
                case 12:
                    iE = R.string.failed_message_content_description;
                    break;
                case 13:
                    if (!this.a.an()) {
                        if (!this.a.ao()) {
                            iE = R.string.message_status_send_failed_too_large;
                            break;
                        } else {
                            iE = R.string.message_status_send_failed_video_too_large;
                            break;
                        }
                    } else {
                        iE = R.string.message_status_send_failed_image_too_large;
                        break;
                    }
                case 14:
                    iE = R.string.message_status_not_delivered_yet;
                    break;
                case 15:
                    if (this.a.ao()) {
                    }
                    break;
                case 17:
                    iE = R.string.rcs_message_failed_recipient_lost_rcs_content_description;
                    break;
                case 18:
                    iE = R.string.message_status_send_failed_no_retry_no_fallback;
                    break;
                case 19:
                case 22:
                    iE = R.string.message_status_recipient_failed_decryption;
                    break;
                case 21:
                    iE = R.string.rcs_message_failed_recipient_lost_encryption_content_description;
                    break;
                default:
                    switch (iE2) {
                        case VCardConstants.DEFAULT_PREF /* 100 */:
                        case 108:
                        case 109:
                            break;
                        case EnergyProfile.EVCONNECTOR_TYPE_OTHER /* 101 */:
                        case 106:
                        case 110:
                        case 115:
                            iE = R.string.message_status_download;
                            break;
                        case 102:
                        case 103:
                        case 104:
                        case 105:
                            if (!this.a.ag() || !this.a.ah()) {
                                iE = R.string.message_status_downloading;
                                break;
                            } else {
                                iE = R.string.stop_download_description;
                                break;
                            }
                            break;
                        case 107:
                            iE = R.string.message_status_download_error;
                            break;
                        case 111:
                            if (!this.a.an()) {
                                if (!this.a.ao()) {
                                    iE = R.string.message_status_download_too_large;
                                    break;
                                } else {
                                    iE = R.string.message_status_download_video_too_large;
                                    break;
                                }
                            } else {
                                iE = R.string.message_status_download_image_too_large;
                                break;
                            }
                        case 112:
                            iE = R.string.message_status_download_failed_sim_has_no_data;
                            break;
                        case 113:
                        case 114:
                            if (((bvur) this.g.b()).k()) {
                                iE = R.string.conversation_list_message_fail_to_decrypt;
                                break;
                            }
                            break;
                        case 116:
                            break;
                        default:
                            cqaz.c("unknown status " + this.a.e());
                            break;
                    }
            }
        } else {
            iE = R.string.message_status_rcs_delivery_failed_recipient_not_rcs_and_no_fallback;
        }
        viewGroup.setContentDescription(resources.getString(iE));
        if (this.a.ah() || this.a.ap() || (!this.a.al() && !this.a.V())) {
            this.i.setOnClickListener(new eifs(this.f, "com/google/android/apps/messaging/ui/conversation/message/ConversationMessageTransferView", "updateIcon", 128, "ConversationMessageTransferView#updateIcon onClick", new cwld(this)));
            if (d() != 0) {
                ley.p(this.i, new cpfx(cpga.b));
            }
        } else {
            this.i.setOnClickListener(null);
        }
        cwlc cwlcVar = this.b;
        if (!((Boolean) ((cczi) ConversationMessageView.b.get()).e()).booleanValue()) {
            ConversationMessageView conversationMessageView = (ConversationMessageView) cwlcVar;
            cwkt cwktVar = conversationMessageView.l;
            conversationMessageView.d.r();
            throw null;
        }
        ConversationMessageView conversationMessageView2 = (ConversationMessageView) cwlcVar;
        if (conversationMessageView2.d.g() == -1) {
            cwkt cwktVar2 = conversationMessageView2.l;
            conversationMessageView2.d.r();
            throw null;
        }
        cwkt cwktVar3 = conversationMessageView2.l;
        conversationMessageView2.d.g();
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.view.View
    protected final void onFinishInflate() {
        super.onFinishInflate();
        this.a = this.c.a();
        this.i = (ViewGroup) findViewById(R.id.icon_container);
        this.j = (ImageView) findViewById(R.id.icon);
    }
}
