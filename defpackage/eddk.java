package defpackage;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eddk {
    private final AccountManager a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eddk(Context context) {
        this.a = AccountManager.get(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Account[] a() {
        return this.a.getAccountsByType("com.google");
    }
}
