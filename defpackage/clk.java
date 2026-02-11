package defpackage;

import android.util.Log;
import androidx.car.app.IAppHost;
import androidx.car.app.ICarHost;
import androidx.car.app.utils.RemoteUtils;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class clk {
    public ICarHost a;
    public IAppHost b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void a() {
        csb.a();
        this.a = null;
        this.b = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b(final String str, final clh clhVar) {
        RemoteUtils.e(str, new crr() { // from class: cli
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
            /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
            /* JADX WARN: Type inference failed for: r1v3, types: [androidx.car.app.IAppHost, java.lang.Object] */
            @Override // defpackage.crr
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object a() {
                IAppHost iAppHost;
                final clk clkVar = this.a;
                if (clkVar.a != null) {
                    try {
                        if (clkVar.b == null) {
                            clkVar.b = RemoteUtils.a("getHost(App)", new crr() { // from class: clj
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.crr
                                public final Object a() {
                                    ICarHost iCarHost = clkVar.a;
                                    iCarHost.getClass();
                                    return IAppHost.Stub.asInterface(iCarHost.getHost("app"));
                                }
                            });
                        }
                        iAppHost = clkVar.b;
                    } catch (cll unused) {
                        Log.e("CarApp.Dispatch", "Host threw an exception when attempting to retrieve host service");
                    }
                    if (iAppHost != null) {
                        Log.e("CarApp.Dispatch", "Could not retrieve host while dispatching call ".concat(str));
                    } else {
                        clhVar.a(iAppHost);
                    }
                    return null;
                }
                Log.e("CarApp.Dispatch", "Host is not bound when attempting to retrieve host service");
                iAppHost = null;
                if (iAppHost != null) {
                }
                return null;
            }
        });
    }
}
