package defpackage;

import android.accounts.AccountManagerCallback;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import org.chromium.net.HttpNegotiateAuthenticator;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ffzk extends BroadcastReceiver {
    final /* synthetic */ Context a;
    final /* synthetic */ ffzl b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffzk(ffzl ffzlVar, Context context) {
        this.a = context;
        this.b = ffzlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        this.a.unregisterReceiver(this);
        ffzl ffzlVar = this.b;
        HttpNegotiateAuthenticator httpNegotiateAuthenticator = ffzlVar.b;
        ffzm ffzmVar = ffzlVar.a;
        ffzmVar.b.getAuthToken(ffzmVar.e, ffzmVar.d, ffzmVar.c, true, (AccountManagerCallback<Bundle>) new ffzl(httpNegotiateAuthenticator, ffzmVar), (Handler) null);
    }
}
