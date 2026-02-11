package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.StrictMode;
import java.io.IOException;
import java.net.Socket;
import org.chromium.base.ApplicationStatus;
import org.chromium.base.TraceEvent;
import org.chromium.net.AndroidNetworkLibrary;
import org.chromium.net.DnsStatus;
import org.chromium.net.NetworkChangeNotifierAutoDetect;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ffzr {
    public final ConnectivityManager a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    ffzr() {
        this.a = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final boolean h(Network network) throws IOException {
        boolean z;
        Socket socket = new Socket();
        try {
            TraceEvent traceEventA = TraceEvent.a("StrictModeContext.allowAllVmPolicies");
            try {
                StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
                StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
                ffyi ffyiVar = new ffyi(null, vmPolicy);
                if (traceEventA != null) {
                    traceEventA.close();
                }
                try {
                    network.bindSocket(socket);
                    ffyiVar.close();
                    z = true;
                } catch (Throwable th) {
                    try {
                        ffyiVar.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                if (traceEventA != null) {
                    try {
                        traceEventA.close();
                    } catch (Throwable th4) {
                        th3.addSuppressed(th4);
                    }
                }
                throw th3;
            }
        } catch (IOException unused) {
            z = false;
        } catch (Throwable th5) {
            try {
                socket.close();
            } catch (IOException unused2) {
            }
            throw th5;
        }
        try {
            socket.close();
        } catch (IOException unused3) {
        }
        return z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int a(Network network) {
        NetworkInfo networkInfoC = c(network);
        if (networkInfoC == null || !networkInfoC.isConnected()) {
            return 6;
        }
        return NetworkChangeNotifierAutoDetect.convertToConnectionType(networkInfoC.getType(), networkInfoC.getSubtype());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Network b() {
        ConnectivityManager connectivityManager = this.a;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (activeNetwork == null) {
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return null;
            }
            for (Network network : NetworkChangeNotifierAutoDetect.getAllNetworksFiltered(this, null)) {
                NetworkInfo networkInfoD = d(network);
                if (networkInfoD != null && (networkInfoD.getType() == activeNetworkInfo.getType() || networkInfoD.getType() == 17)) {
                    if (activeNetwork == null || Build.VERSION.SDK_INT < 29) {
                        if (activeNetwork != null) {
                            ffyc.c(NetworkChangeNotifierAutoDetect.TAG, "There should not be multiple connected networks of the same type. At least as of Android Marshmallow this is not supported. If this becomes supported this assertion may trigger.");
                        }
                        activeNetwork = network;
                    } else if (networkInfoD.getDetailedState() != NetworkInfo.DetailedState.CONNECTING) {
                        NetworkInfo networkInfoD2 = d(activeNetwork);
                        if (networkInfoD2 != null && networkInfoD2.getDetailedState() == NetworkInfo.DetailedState.CONNECTING) {
                            activeNetwork = null;
                        }
                        if (activeNetwork != null) {
                        }
                        activeNetwork = network;
                    }
                }
            }
        }
        return activeNetwork;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final NetworkInfo c(Network network) {
        NetworkInfo networkInfoD = d(network);
        return (networkInfoD == null || networkInfoD.getType() != 17) ? networkInfoD : this.a.getActiveNetworkInfo();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final NetworkInfo d(Network network) {
        try {
            try {
                return this.a.getNetworkInfo(network);
            } catch (NullPointerException unused) {
                return null;
            }
        } catch (NullPointerException unused2) {
            return this.a.getNetworkInfo(network);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ffzn e(Network network) {
        for (int i = 0; i < 2; i++) {
            try {
                return new ffzn(this.a.getNetworkCapabilities(network));
            } catch (SecurityException unused) {
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(ConnectivityManager.NetworkCallback networkCallback) {
        this.a.unregisterNetworkCallback(networkCallback);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final NetworkChangeNotifierAutoDetect.NetworkState g() {
        Network networkB = b();
        NetworkInfo networkInfoC = c(networkB);
        if (networkInfoC == null) {
            networkInfoC = null;
        } else if (!networkInfoC.isConnected()) {
            if (networkInfoC.getDetailedState() == NetworkInfo.DetailedState.BLOCKED) {
                ApplicationStatus.getStateForApplication();
            }
            networkInfoC = null;
        }
        if (networkInfoC == null) {
            return new NetworkChangeNotifierAutoDetect.NetworkState(false, -1, -1, false, null, false, "");
        }
        if (networkB != null) {
            ffzn ffznVarE = e(networkB);
            boolean z = (ffznVarE == null || ffznVarE.a(11)) ? false : true;
            DnsStatus dnsStatusB = AndroidNetworkLibrary.b(networkB);
            return dnsStatusB == null ? new NetworkChangeNotifierAutoDetect.NetworkState(true, networkInfoC.getType(), networkInfoC.getSubtype(), z, String.valueOf(NetworkChangeNotifierAutoDetect.networkToNetId(networkB)), false, "") : new NetworkChangeNotifierAutoDetect.NetworkState(true, networkInfoC.getType(), networkInfoC.getSubtype(), z, String.valueOf(NetworkChangeNotifierAutoDetect.networkToNetId(networkB)), dnsStatusB.getPrivateDnsActive(), dnsStatusB.getPrivateDnsServerName());
        }
        if (networkInfoC.getType() != 1) {
            return new NetworkChangeNotifierAutoDetect.NetworkState(true, networkInfoC.getType(), networkInfoC.getSubtype(), false, null, false, "");
        }
        if (networkInfoC.getExtraInfo() != null && !"".equals(networkInfoC.getExtraInfo())) {
            return new NetworkChangeNotifierAutoDetect.NetworkState(true, networkInfoC.getType(), networkInfoC.getSubtype(), false, networkInfoC.getExtraInfo(), false, "");
        }
        networkInfoC.getType();
        networkInfoC.getSubtype();
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public ffzr(Context context) {
        this.a = (ConnectivityManager) context.getSystemService("connectivity");
    }
}
