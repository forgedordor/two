package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.google.android.apps.messaging.R;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cpcc extends cpby {
    private String c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cpcc(Context context, cpbz cpbzVar, alqm alqmVar, String str) {
        super(context, cpbzVar, alqmVar);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.c = str.replaceFirst("mailto:", "");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cpby
    public final int a() {
        return R.string.business_info_email_default_sub_header;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cpby
    public final int b() {
        return R.drawable.quantum_gm_ic_email_black_24;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cpby
    public final int c() {
        return R.string.business_action_email_short_content_description;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cpby
    public final int d() {
        return R.string.business_action_email_short_text_m2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cpby
    public final Intent e() {
        String[] strArr = {this.c};
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra("android.intent.extra.EMAIL", strArr);
        return intent;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cpby
    public final String g(String str) {
        return this.a.getResources().getString(R.string.business_action_email_full_content_description, this.c, str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cpby
    public final int j() {
        return 4;
    }
}
