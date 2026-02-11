package defpackage;

import android.net.Network;
import org.chromium.net.NetworkChangeNotifierAutoDetect;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class ffzw implements Runnable {
    final /* synthetic */ Network a;
    final /* synthetic */ ffzy b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ffzw(ffzy ffzyVar, Network network) {
        this.a = network;
        this.b = ffzyVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.b.mObserver.onNetworkDisconnect(NetworkChangeNotifierAutoDetect.networkToNetId(this.a));
    }
}
