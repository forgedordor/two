package defpackage;

import android.accounts.AccountManager;
import android.content.Context;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dtvx {
    public final String a;
    public final AccountManager b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dtvx(Context context) {
        this.a = context.getPackageName();
        this.b = AccountManager.get(context);
    }
}
