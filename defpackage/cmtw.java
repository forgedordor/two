package defpackage;

import android.content.res.Resources;
import android.text.TextUtils;
import android.util.SparseIntArray;
import androidx.car.app.hardware.info.EnergyProfile;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmtw {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/sms/common/SmsErrorCodeDescription");
    private final String b;
    private final SparseIntArray c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cmtw(String str) {
        char c;
        SparseIntArray sparseIntArray = new SparseIntArray();
        this.c = sparseIntArray;
        this.b = str;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ekrg ekrgVar = a;
        ekrw ekrwVarH = ekrgVar.h();
        ekrz ekrzVar = eksq.a;
        ekrwVarH.X(ekrzVar, "Bugle");
        ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/shared/sms/common/SmsErrorCodeDescription", "<init>", 40, "SmsErrorCodeDescription.java")).t("SmsErrorCodeDescription: loading %s", str);
        switch (str.hashCode()) {
            case -2066302369:
                if (!str.equals("vivo_brazil")) {
                    c = 65535;
                    break;
                } else {
                    c = 1;
                    break;
                }
            case -877394353:
                if (str.equals("telcel")) {
                    c = 2;
                    break;
                }
                break;
            case 354684289:
                if (str.equals("verizon_cdma")) {
                    c = 0;
                    break;
                }
                break;
            case 465475731:
                if (str.equals("smart_communications")) {
                    c = 3;
                    break;
                }
                break;
        }
        if (c == 0) {
            c(R.string.send_error_recipient_not_confirmed, 0, 1, 32, 34, 37);
            c(R.string.send_error_recipient_unreachable, 2, 3, 33);
            c(R.string.send_error_recipient_has_too_many_unread_messages, 35);
            c(R.string.send_error_recipient_not_confirmed_or_changed, 38);
            c(R.string.send_error_recipient_blocked_or_unable, 98);
            c(R.string.send_error_contact_carrier, 4, 5, 96, 97, 99, 100);
            b(R.string.send_error_contact_carrier, 102, 106);
            b(R.string.send_error_contact_carrier, 32768, 32779);
            b(R.string.send_error_contact_manufacturer, 6, 31);
            c(R.string.send_error_contact_manufacturer, 36, EnergyProfile.EVCONNECTOR_TYPE_OTHER);
            b(R.string.send_error_contact_manufacturer, 39, 95);
            b(R.string.send_error_contact_manufacturer, 107, 255);
            return;
        }
        if (c == 1) {
            d();
            sparseIntArray.put(28, R.string.send_error_check_prepaid_balance);
            return;
        }
        if (c == 2) {
            d();
            sparseIntArray.put(21, R.string.send_error_check_prepaid_balance);
        } else if (c != 3) {
            ekrw ekrwVarJ = ekrgVar.j();
            ekrwVarJ.X(ekrzVar, "Bugle");
            ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/shared/sms/common/SmsErrorCodeDescription", "<init>", 58, "SmsErrorCodeDescription.java")).t("SmsErrorCodeDescription: Unknown map name %s", str);
        } else {
            d();
            sparseIntArray.put(21, R.string.send_error_check_prepaid_balance);
            sparseIntArray.put(31, R.string.send_error_recipient_not_confirmed);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void b(int i, int i2, int i3) {
        while (i2 <= i3) {
            this.c.put(i2, i);
            i2++;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void c(int i, int... iArr) {
        for (int i2 : iArr) {
            this.c.put(i2, i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void d() {
        c(R.string.send_error_network_error, 331, 332);
        c(R.string.send_error_network_error_or_check_prepaid_balance, 500);
        c(R.string.send_error_contact_manufacturer, 2065);
        b(R.string.send_error_contact_manufacturer, 2160, 2175);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String a(int i, Resources resources) {
        SparseIntArray sparseIntArray = this.c;
        int size = sparseIntArray.size();
        int i2 = R.string.message_status_send_failed;
        if (size == 0) {
            return resources.getString(R.string.message_status_send_failed);
        }
        int i3 = sparseIntArray.get(i);
        if (i3 != 0) {
            i2 = i3;
        }
        return resources.getString(R.string.sms_error_template, resources.getString(i2), Integer.valueOf(i));
    }
}
