package defpackage;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.google.android.gms.learning.internal.training.IHttpUrlConnectionFactory;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import org.chromium.net.CronetEngine;
import org.chromium.net.CronetProvider;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ddkk extends IHttpUrlConnectionFactory.Stub {
    private static CronetEngine a = null;
    private static boolean b = false;
    private static boolean c = false;
    private final Context d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ddkk(Context context) {
        this.d = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e A[Catch: all -> 0x0047, TryCatch #2 {, blocks: (B:4:0x0003, B:6:0x0007, B:7:0x0009, B:9:0x000b, B:11:0x000f, B:13:0x001e, B:15:0x0020, B:16:0x0030, B:21:0x0035, B:23:0x003e, B:24:0x0045), top: B:29:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final CronetEngine a(Context context) {
        synchronized (ddkk.class) {
            if (b) {
                return a;
            }
            b = true;
            try {
                if (!ekis.q(CronetProvider.getAllProviders(context), new ejwm() { // from class: ddkj
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejwm
                    public final boolean a(Object obj) {
                        CronetProvider cronetProvider = (CronetProvider) obj;
                        return cronetProvider.isEnabled() && !CronetProvider.PROVIDER_NAME_FALLBACK.equals(cronetProvider.getName());
                    }
                })) {
                    return null;
                }
                CronetEngine.Builder builder = new CronetEngine.Builder(context);
                builder.enableQuic(c);
                CronetEngine cronetEngineBuild = builder.build();
                a = cronetEngineBuild;
                return cronetEngineBuild;
            } catch (IllegalStateException e) {
                e = e;
                if (Log.isLoggable("brella.CrntHttpUrlFctry", 5)) {
                    Log.w("brella.CrntHttpUrlFctry", "failed to load Cronet engine", e);
                }
                return null;
            } catch (UnsatisfiedLinkError e2) {
                e = e2;
                if (Log.isLoggable("brella.CrntHttpUrlFctry", 5)) {
                }
                return null;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.learning.internal.training.IHttpUrlConnectionFactory
    public final boolean allowFallbackToDefault() {
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.learning.internal.training.IHttpUrlConnectionFactory
    public final IObjectWrapper createUrlConnection(String str) throws RemoteException {
        try {
            CronetEngine cronetEngineA = a(this.d);
            if (cronetEngineA != null) {
                return ObjectWrapper.wrap((HttpURLConnection) cronetEngineA.openConnection(new URL(str)));
            }
            throw new RemoteException("failed to initialize CronetEngine");
        } catch (IOException e) {
            throw new RemoteException("unexpected IOException: ".concat(String.valueOf(e.getMessage())));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.learning.internal.training.IHttpUrlConnectionFactory
    public final boolean initialize() {
        return a(this.d) != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.learning.internal.training.IHttpUrlConnectionFactory
    public final void requestEnableQuic(boolean z) {
        synchronized (ddkk.class) {
            c = z;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.learning.internal.training.IHttpUrlConnectionFactory
    public final boolean supportAcceptEncodingHeader() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.google.android.gms.learning.internal.training.IHttpUrlConnectionFactory
    public final boolean supportSetConnectTimeoutMs() {
        return false;
    }
}
