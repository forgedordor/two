package defpackage;

import android.app.Activity;
import com.google.android.apps.messaging.datadonation.ui.DataDonationActivity;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class aatm implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static DataDonationActivity a(Activity activity) {
        if (!(activity instanceof DataDonationActivity)) {
            throw new IllegalStateException(a.L(activity, aath.class, "Attempt to inject a Activity wrapper of type "));
        }
        DataDonationActivity dataDonationActivity = (DataDonationActivity) activity;
        dataDonationActivity.getClass();
        return dataDonationActivity;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
