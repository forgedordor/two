package defpackage;

import android.net.ConnectivityManager;
import android.net.Network;
import com.google.common.util.concurrent.SettableFuture;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dhhk extends ConnectivityManager.NetworkCallback {
    final /* synthetic */ SettableFuture a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhhk(SettableFuture settableFuture) {
        this.a = settableFuture;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        this.a.set(network);
    }
}
