package androidx.car.app;

import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.content.res.Configuration;
import android.os.Binder;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import android.util.Pair;
import androidx.car.app.ICarApp;
import androidx.car.app.navigation.NavigationManager;
import androidx.car.app.utils.RemoteUtils;
import defpackage.a;
import defpackage.cku;
import defpackage.clg;
import defpackage.clk;
import defpackage.clm;
import defpackage.clu;
import defpackage.clw;
import defpackage.cly;
import defpackage.cqy;
import defpackage.cre;
import defpackage.crq;
import defpackage.csb;
import defpackage.csd;
import defpackage.cse;
import defpackage.lva;
import defpackage.lvb;
import defpackage.lvc;
import defpackage.lvn;
import java.security.InvalidParameterException;
import java.util.Deque;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class CarAppBinder extends ICarApp.Stub {
    private cly mCurrentSession;
    private final SessionInfo mCurrentSessionInfo;
    private HandshakeInfo mHandshakeInfo;
    private csd mHostValidator;
    private cku mService;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public CarAppBinder(cku ckuVar, SessionInfo sessionInfo) {
        this.mService = ckuVar;
        this.mCurrentSessionInfo = sessionInfo;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private lvc getCurrentLifecycle() {
        cly clyVar = this.mCurrentSession;
        if (clyVar == null) {
            return null;
        }
        return clyVar.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private csd getHostValidator() {
        if (this.mHostValidator == null) {
            cku ckuVar = this.mService;
            ckuVar.getClass();
            this.mHostValidator = ckuVar.b();
        }
        return this.mHostValidator;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void onConfigurationChangedInternal(cly clyVar, Configuration configuration) {
        csb.a();
        if (Log.isLoggable("CarApp", 3)) {
            Objects.toString(configuration);
            Log.d("CarApp", "onCarConfigurationChanged configuration: ".concat(String.valueOf(configuration)));
        }
        clg clgVar = clyVar.b;
        clgVar.c(configuration);
        clgVar.getResources().getConfiguration();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private void onNewIntentInternal(cly clyVar, Intent intent) {
        csb.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void destroy() {
        onDestroyLifecycle();
        this.mCurrentSession = null;
        this.mHostValidator = null;
        this.mHandshakeInfo = null;
        this.mService = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.car.app.ICarApp
    public void getAppInfo(IOnDoneCallback iOnDoneCallback) {
        try {
            cku ckuVar = this.mService;
            ckuVar.getClass();
            RemoteUtils.g(iOnDoneCallback, "getAppInfo", ckuVar.fj());
        } catch (IllegalArgumentException e) {
            RemoteUtils.f(iOnDoneCallback, "getAppInfo", e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    cku getCarAppService() {
        return this.mService;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    cly getCurrentSession() {
        return this.mCurrentSession;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public SessionInfo getCurrentSessionInfo() {
        return this.mCurrentSessionInfo;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public HandshakeInfo getHandshakeInfo() {
        return this.mHandshakeInfo;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.car.app.ICarApp
    public void getManager(final String str, final IOnDoneCallback iOnDoneCallback) {
        csb.b(new Runnable() { // from class: ckn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.lang.Runnable
            public final void run() {
                this.a.m212lambda$getManager$7$androidxcarappCarAppBinder(str, iOnDoneCallback);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /* renamed from: lambda$getManager$7$androidx-car-app-CarAppBinder, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ void m212lambda$getManager$7$androidxcarappCarAppBinder(String str, IOnDoneCallback iOnDoneCallback) {
        char c;
        cly clyVar = this.mCurrentSession;
        clyVar.getClass();
        int iHashCode = str.hashCode();
        if (iHashCode != 96801) {
            c = (iHashCode == 1862666772 && str.equals("navigation")) ? (char) 1 : (char) 65535;
        } else if (str.equals("app")) {
            c = 0;
        }
        if (c == 0) {
            RemoteUtils.g(iOnDoneCallback, "getManager", ((AppManager) clyVar.a().a(AppManager.class)).b);
        } else if (c == 1) {
            RemoteUtils.g(iOnDoneCallback, "getManager", ((NavigationManager) clyVar.a().a(NavigationManager.class)).a);
        } else {
            Log.e("CarApp", String.valueOf(str).concat("%s is not a valid manager"));
            RemoteUtils.f(iOnDoneCallback, "getManager", new InvalidParameterException(String.valueOf(str).concat(" is not a valid manager type")));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* renamed from: lambda$onAppCreate$0$androidx-car-app-CarAppBinder, reason: not valid java name */
    public /* synthetic */ Object m213lambda$onAppCreate$0$androidxcarappCarAppBinder(ICarHost iCarHost, Configuration configuration, Intent intent) {
        cku ckuVar = this.mService;
        ckuVar.getClass();
        cly clyVarFi = this.mCurrentSession;
        if (clyVarFi == null || clyVarFi.a.c == lvb.a) {
            this.mCurrentSessionInfo.getClass();
            clyVarFi = ckuVar.fi();
            this.mCurrentSession = clyVarFi;
        }
        HandshakeInfo handshakeInfo = getHandshakeInfo();
        handshakeInfo.getClass();
        ckuVar.b.getClass();
        clg clgVar = clyVarFi.b;
        clgVar.c = handshakeInfo.getHostCarAppApiLevel();
        clgVar.b(ckuVar, configuration);
        csb.a();
        clk clkVar = clgVar.b;
        iCarHost.getClass();
        csb.a();
        clkVar.a();
        clkVar.a = iCarHost;
        lvn lvnVar = clyVarFi.a;
        lvb lvbVar = lvnVar.c;
        int size = ((clw) clyVarFi.a().a(clw.class)).a.size();
        if (lvbVar.a(lvb.c) && size > 0) {
            if (Log.isLoggable("CarApp", 3)) {
                Log.d("CarApp", "onAppCreate the app was already created");
            }
            onNewIntentInternal(clyVarFi, intent);
            return null;
        }
        if (Log.isLoggable("CarApp", 3)) {
            Log.d("CarApp", "onAppCreate the app was not yet created or the screen stack was empty state: " + lvnVar.c + ", stack size: " + size);
        }
        clyVarFi.b(lva.ON_CREATE);
        clw clwVar = (clw) clyVarFi.a().a(clw.class);
        clu cluVarC = clyVarFi.c();
        csb.a();
        lvn lvnVar2 = (lvn) clwVar.c;
        lvb lvbVar2 = lvnVar2.c;
        lvb lvbVar3 = lvb.a;
        if (lvbVar2.equals(lvbVar3)) {
            if (!Log.isLoggable("CarApp", 3)) {
                return null;
            }
            Log.d("CarApp", "Pushing screens after the DESTROYED state is a no-op");
            return null;
        }
        if (cluVarC.a.c.equals(lvbVar3)) {
            throw new IllegalStateException(String.format(Locale.US, "Failed to push screen (%s), because it has already been destroyed. Please note that screens are single-use, so a fresh instance is required every time you call screenManager.push().", cluVarC));
        }
        cluVarC.getClass();
        if (Log.isLoggable("CarApp", 3)) {
            Log.d("CarApp", a.h(cluVarC, "Pushing screen ", " to the top of the screen stack"));
        }
        Deque deque = clwVar.a;
        if (!deque.contains(cluVarC)) {
            clu cluVar = (clu) deque.peek();
            clwVar.b(cluVarC, true);
            if (!deque.contains(cluVarC)) {
                return null;
            }
            if (cluVar != null) {
                clw.c(cluVar, false);
            }
            if (!lvnVar2.c.a(lvb.e)) {
                return null;
            }
            cluVarC.b(lva.ON_RESUME);
            return null;
        }
        clu cluVar2 = (clu) deque.peek();
        if (cluVar2 == null || cluVar2 == cluVarC) {
            return null;
        }
        deque.remove(cluVarC);
        clwVar.b(cluVarC, false);
        clw.c(cluVar2, false);
        if (!lvnVar2.c.a(lvb.e)) {
            return null;
        }
        cluVarC.b(lva.ON_RESUME);
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* renamed from: lambda$onAppPause$3$androidx-car-app-CarAppBinder, reason: not valid java name */
    public /* synthetic */ Object m214lambda$onAppPause$3$androidxcarappCarAppBinder() {
        cly clyVar = this.mCurrentSession;
        clyVar.getClass();
        clyVar.b(lva.ON_PAUSE);
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* renamed from: lambda$onAppResume$2$androidx-car-app-CarAppBinder, reason: not valid java name */
    public /* synthetic */ Object m215lambda$onAppResume$2$androidxcarappCarAppBinder() {
        cly clyVar = this.mCurrentSession;
        clyVar.getClass();
        clyVar.b(lva.ON_RESUME);
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* renamed from: lambda$onAppStart$1$androidx-car-app-CarAppBinder, reason: not valid java name */
    public /* synthetic */ Object m216lambda$onAppStart$1$androidxcarappCarAppBinder() {
        cly clyVar = this.mCurrentSession;
        clyVar.getClass();
        clyVar.b(lva.ON_START);
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* renamed from: lambda$onAppStop$4$androidx-car-app-CarAppBinder, reason: not valid java name */
    public /* synthetic */ Object m217lambda$onAppStop$4$androidxcarappCarAppBinder() {
        cly clyVar = this.mCurrentSession;
        clyVar.getClass();
        clyVar.b(lva.ON_STOP);
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* renamed from: lambda$onConfigurationChanged$6$androidx-car-app-CarAppBinder, reason: not valid java name */
    public /* synthetic */ Object m218lambda$onConfigurationChanged$6$androidxcarappCarAppBinder(Configuration configuration) {
        cly clyVar = this.mCurrentSession;
        clyVar.getClass();
        onConfigurationChangedInternal(clyVar, configuration);
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* renamed from: lambda$onNewIntent$5$androidx-car-app-CarAppBinder, reason: not valid java name */
    public /* synthetic */ Object m219lambda$onNewIntent$5$androidxcarappCarAppBinder(Intent intent) {
        cly clyVar = this.mCurrentSession;
        clyVar.getClass();
        onNewIntentInternal(clyVar, intent);
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.car.app.ICarApp
    public void onAppCreate(final ICarHost iCarHost, final Intent intent, final Configuration configuration, IOnDoneCallback iOnDoneCallback) {
        if (Log.isLoggable("CarApp", 3)) {
            Objects.toString(intent);
            Log.d("CarApp", "onAppCreate intent: ".concat(String.valueOf(intent)));
        }
        RemoteUtils.b(iOnDoneCallback, "onAppCreate", new crq() { // from class: ckm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.crq
            public final Object a() {
                this.a.m213lambda$onAppCreate$0$androidxcarappCarAppBinder(iCarHost, configuration, intent);
                return null;
            }
        });
        if (Log.isLoggable("CarApp", 3)) {
            Log.d("CarApp", "onAppCreate completed");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.car.app.ICarApp
    public void onAppPause(IOnDoneCallback iOnDoneCallback) {
        RemoteUtils.d(getCurrentLifecycle(), iOnDoneCallback, "onAppPause", new crq() { // from class: ckj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.crq
            public final Object a() {
                this.a.m214lambda$onAppPause$3$androidxcarappCarAppBinder();
                return null;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.car.app.ICarApp
    public void onAppResume(IOnDoneCallback iOnDoneCallback) {
        RemoteUtils.d(getCurrentLifecycle(), iOnDoneCallback, "onAppResume", new crq() { // from class: ckp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.crq
            public final Object a() {
                this.a.m215lambda$onAppResume$2$androidxcarappCarAppBinder();
                return null;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.car.app.ICarApp
    public void onAppStart(IOnDoneCallback iOnDoneCallback) {
        RemoteUtils.d(getCurrentLifecycle(), iOnDoneCallback, "onAppStart", new crq() { // from class: ckk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.crq
            public final Object a() {
                this.a.m216lambda$onAppStart$1$androidxcarappCarAppBinder();
                return null;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.car.app.ICarApp
    public void onAppStop(IOnDoneCallback iOnDoneCallback) {
        RemoteUtils.d(getCurrentLifecycle(), iOnDoneCallback, "onAppStop", new crq() { // from class: ckl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.crq
            public final Object a() {
                this.a.m217lambda$onAppStop$4$androidxcarappCarAppBinder();
                return null;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void onAutoDriveEnabled() {
        cly clyVar = this.mCurrentSession;
        if (clyVar != null) {
            csb.a();
            if (Log.isLoggable("CarApp.Nav", 3)) {
                Log.d("CarApp.Nav", "Executing onAutoDriveEnabled");
            }
            Log.w("CarApp.Nav", "NavigationManagerCallback not set, skipping onAutoDriveEnabled");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.car.app.ICarApp
    public void onConfigurationChanged(final Configuration configuration, IOnDoneCallback iOnDoneCallback) {
        RemoteUtils.d(getCurrentLifecycle(), iOnDoneCallback, "onConfigurationChanged", new crq() { // from class: cki
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.crq
            public final Object a() {
                this.a.m218lambda$onConfigurationChanged$6$androidxcarappCarAppBinder(configuration);
                return null;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void onDestroyLifecycle() {
        cly clyVar = this.mCurrentSession;
        if (clyVar != null) {
            clyVar.b(lva.ON_DESTROY);
        }
        this.mCurrentSession = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01c4 A[Catch: IllegalArgumentException -> 0x023a, cre | IllegalArgumentException -> 0x023c, TryCatch #4 {cre | IllegalArgumentException -> 0x023c, blocks: (B:109:0x01f7, B:112:0x020d, B:115:0x0220, B:116:0x022f, B:20:0x0074, B:108:0x01e6, B:23:0x007c, B:25:0x0080, B:35:0x00a9, B:106:0x01cf, B:36:0x00b5, B:38:0x00bc, B:50:0x00dc, B:53:0x00e1, B:55:0x00e9, B:57:0x00f1, B:73:0x0124, B:82:0x014e, B:84:0x0154, B:86:0x015b, B:89:0x0165, B:91:0x016c, B:94:0x0176, B:96:0x017d, B:98:0x0185, B:100:0x018c, B:101:0x0192, B:76:0x0133, B:78:0x0138, B:81:0x0149, B:61:0x00fe, B:63:0x0103, B:65:0x010b, B:67:0x0110, B:70:0x011d, B:102:0x01aa, B:103:0x01c3, B:104:0x01c4, B:41:0x00c3, B:42:0x00cc, B:44:0x00d0, B:47:0x00d6, B:27:0x008b, B:29:0x008f, B:30:0x0097, B:33:0x009f, B:15:0x0069, B:18:0x006e), top: B:132:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01e6 A[Catch: IllegalArgumentException -> 0x023a, cre | IllegalArgumentException -> 0x023c, TryCatch #4 {cre | IllegalArgumentException -> 0x023c, blocks: (B:109:0x01f7, B:112:0x020d, B:115:0x0220, B:116:0x022f, B:20:0x0074, B:108:0x01e6, B:23:0x007c, B:25:0x0080, B:35:0x00a9, B:106:0x01cf, B:36:0x00b5, B:38:0x00bc, B:50:0x00dc, B:53:0x00e1, B:55:0x00e9, B:57:0x00f1, B:73:0x0124, B:82:0x014e, B:84:0x0154, B:86:0x015b, B:89:0x0165, B:91:0x016c, B:94:0x0176, B:96:0x017d, B:98:0x0185, B:100:0x018c, B:101:0x0192, B:76:0x0133, B:78:0x0138, B:81:0x0149, B:61:0x00fe, B:63:0x0103, B:65:0x010b, B:67:0x0110, B:70:0x011d, B:102:0x01aa, B:103:0x01c3, B:104:0x01c4, B:41:0x00c3, B:42:0x00cc, B:44:0x00d0, B:47:0x00d6, B:27:0x008b, B:29:0x008f, B:30:0x0097, B:33:0x009f, B:15:0x0069, B:18:0x006e), top: B:132:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0074 A[Catch: IllegalArgumentException -> 0x023a, cre | IllegalArgumentException -> 0x023c, TRY_LEAVE, TryCatch #4 {cre | IllegalArgumentException -> 0x023c, blocks: (B:109:0x01f7, B:112:0x020d, B:115:0x0220, B:116:0x022f, B:20:0x0074, B:108:0x01e6, B:23:0x007c, B:25:0x0080, B:35:0x00a9, B:106:0x01cf, B:36:0x00b5, B:38:0x00bc, B:50:0x00dc, B:53:0x00e1, B:55:0x00e9, B:57:0x00f1, B:73:0x0124, B:82:0x014e, B:84:0x0154, B:86:0x015b, B:89:0x0165, B:91:0x016c, B:94:0x0176, B:96:0x017d, B:98:0x0185, B:100:0x018c, B:101:0x0192, B:76:0x0133, B:78:0x0138, B:81:0x0149, B:61:0x00fe, B:63:0x0103, B:65:0x010b, B:67:0x0110, B:70:0x011d, B:102:0x01aa, B:103:0x01c3, B:104:0x01c4, B:41:0x00c3, B:42:0x00cc, B:44:0x00d0, B:47:0x00d6, B:27:0x008b, B:29:0x008f, B:30:0x0097, B:33:0x009f, B:15:0x0069, B:18:0x006e), top: B:132:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a9 A[Catch: IllegalArgumentException -> 0x023a, cre | IllegalArgumentException -> 0x023c, TryCatch #4 {cre | IllegalArgumentException -> 0x023c, blocks: (B:109:0x01f7, B:112:0x020d, B:115:0x0220, B:116:0x022f, B:20:0x0074, B:108:0x01e6, B:23:0x007c, B:25:0x0080, B:35:0x00a9, B:106:0x01cf, B:36:0x00b5, B:38:0x00bc, B:50:0x00dc, B:53:0x00e1, B:55:0x00e9, B:57:0x00f1, B:73:0x0124, B:82:0x014e, B:84:0x0154, B:86:0x015b, B:89:0x0165, B:91:0x016c, B:94:0x0176, B:96:0x017d, B:98:0x0185, B:100:0x018c, B:101:0x0192, B:76:0x0133, B:78:0x0138, B:81:0x0149, B:61:0x00fe, B:63:0x0103, B:65:0x010b, B:67:0x0110, B:70:0x011d, B:102:0x01aa, B:103:0x01c3, B:104:0x01c4, B:41:0x00c3, B:42:0x00cc, B:44:0x00d0, B:47:0x00d6, B:27:0x008b, B:29:0x008f, B:30:0x0097, B:33:0x009f, B:15:0x0069, B:18:0x006e), top: B:132:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5 A[Catch: IllegalArgumentException -> 0x023a, cre | IllegalArgumentException -> 0x023c, TryCatch #4 {cre | IllegalArgumentException -> 0x023c, blocks: (B:109:0x01f7, B:112:0x020d, B:115:0x0220, B:116:0x022f, B:20:0x0074, B:108:0x01e6, B:23:0x007c, B:25:0x0080, B:35:0x00a9, B:106:0x01cf, B:36:0x00b5, B:38:0x00bc, B:50:0x00dc, B:53:0x00e1, B:55:0x00e9, B:57:0x00f1, B:73:0x0124, B:82:0x014e, B:84:0x0154, B:86:0x015b, B:89:0x0165, B:91:0x016c, B:94:0x0176, B:96:0x017d, B:98:0x0185, B:100:0x018c, B:101:0x0192, B:76:0x0133, B:78:0x0138, B:81:0x0149, B:61:0x00fe, B:63:0x0103, B:65:0x010b, B:67:0x0110, B:70:0x011d, B:102:0x01aa, B:103:0x01c3, B:104:0x01c4, B:41:0x00c3, B:42:0x00cc, B:44:0x00d0, B:47:0x00d6, B:27:0x008b, B:29:0x008f, B:30:0x0097, B:33:0x009f, B:15:0x0069, B:18:0x006e), top: B:132:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00dc A[Catch: IllegalArgumentException -> 0x023a, cre | IllegalArgumentException -> 0x023c, TryCatch #4 {cre | IllegalArgumentException -> 0x023c, blocks: (B:109:0x01f7, B:112:0x020d, B:115:0x0220, B:116:0x022f, B:20:0x0074, B:108:0x01e6, B:23:0x007c, B:25:0x0080, B:35:0x00a9, B:106:0x01cf, B:36:0x00b5, B:38:0x00bc, B:50:0x00dc, B:53:0x00e1, B:55:0x00e9, B:57:0x00f1, B:73:0x0124, B:82:0x014e, B:84:0x0154, B:86:0x015b, B:89:0x0165, B:91:0x016c, B:94:0x0176, B:96:0x017d, B:98:0x0185, B:100:0x018c, B:101:0x0192, B:76:0x0133, B:78:0x0138, B:81:0x0149, B:61:0x00fe, B:63:0x0103, B:65:0x010b, B:67:0x0110, B:70:0x011d, B:102:0x01aa, B:103:0x01c3, B:104:0x01c4, B:41:0x00c3, B:42:0x00cc, B:44:0x00d0, B:47:0x00d6, B:27:0x008b, B:29:0x008f, B:30:0x0097, B:33:0x009f, B:15:0x0069, B:18:0x006e), top: B:132:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012e A[PHI: r0
      0x012e: PHI (r0v40 boolean) = (r0v20 boolean), (r0v21 boolean) binds: [B:74:0x012c, B:133:0x012e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0133 A[Catch: IllegalArgumentException -> 0x023a, cre | IllegalArgumentException -> 0x023c, TryCatch #4 {cre | IllegalArgumentException -> 0x023c, blocks: (B:109:0x01f7, B:112:0x020d, B:115:0x0220, B:116:0x022f, B:20:0x0074, B:108:0x01e6, B:23:0x007c, B:25:0x0080, B:35:0x00a9, B:106:0x01cf, B:36:0x00b5, B:38:0x00bc, B:50:0x00dc, B:53:0x00e1, B:55:0x00e9, B:57:0x00f1, B:73:0x0124, B:82:0x014e, B:84:0x0154, B:86:0x015b, B:89:0x0165, B:91:0x016c, B:94:0x0176, B:96:0x017d, B:98:0x0185, B:100:0x018c, B:101:0x0192, B:76:0x0133, B:78:0x0138, B:81:0x0149, B:61:0x00fe, B:63:0x0103, B:65:0x010b, B:67:0x0110, B:70:0x011d, B:102:0x01aa, B:103:0x01c3, B:104:0x01c4, B:41:0x00c3, B:42:0x00cc, B:44:0x00d0, B:47:0x00d6, B:27:0x008b, B:29:0x008f, B:30:0x0097, B:33:0x009f, B:15:0x0069, B:18:0x006e), top: B:132:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0154 A[Catch: IllegalArgumentException -> 0x023a, cre | IllegalArgumentException -> 0x023c, TryCatch #4 {cre | IllegalArgumentException -> 0x023c, blocks: (B:109:0x01f7, B:112:0x020d, B:115:0x0220, B:116:0x022f, B:20:0x0074, B:108:0x01e6, B:23:0x007c, B:25:0x0080, B:35:0x00a9, B:106:0x01cf, B:36:0x00b5, B:38:0x00bc, B:50:0x00dc, B:53:0x00e1, B:55:0x00e9, B:57:0x00f1, B:73:0x0124, B:82:0x014e, B:84:0x0154, B:86:0x015b, B:89:0x0165, B:91:0x016c, B:94:0x0176, B:96:0x017d, B:98:0x0185, B:100:0x018c, B:101:0x0192, B:76:0x0133, B:78:0x0138, B:81:0x0149, B:61:0x00fe, B:63:0x0103, B:65:0x010b, B:67:0x0110, B:70:0x011d, B:102:0x01aa, B:103:0x01c3, B:104:0x01c4, B:41:0x00c3, B:42:0x00cc, B:44:0x00d0, B:47:0x00d6, B:27:0x008b, B:29:0x008f, B:30:0x0097, B:33:0x009f, B:15:0x0069, B:18:0x006e), top: B:132:0x0069 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0163  */
    @Override // androidx.car.app.ICarApp
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onHandshakeCompleted(cqy cqyVar, IOnDoneCallback iOnDoneCallback) {
        Boolean bool;
        PackageInfo packageInfo;
        Signature[] signingCertificateHistory;
        boolean zBooleanValue;
        int i;
        boolean z;
        List list;
        boolean z2;
        boolean z3;
        PackageManager packageManager;
        cku ckuVar = this.mService;
        ckuVar.getClass();
        try {
            HandshakeInfo handshakeInfo = (HandshakeInfo) cqyVar.a();
            String hostPackageName = handshakeInfo.getHostPackageName();
            int callingUid = Binder.getCallingUid();
            clm clmVar = new clm(hostPackageName, callingUid);
            csd hostValidator = getHostValidator();
            if (Log.isLoggable("CarApp.Val", 3)) {
                clmVar.toString();
                Log.d("CarApp.Val", "Evaluating ".concat(clmVar.toString()));
            }
            if (!hostValidator.c) {
                Map map = hostValidator.d;
                String str = clmVar.a;
                Pair pair = (Pair) map.get(str);
                if (pair == null) {
                    bool = null;
                    if (bool != null) {
                        zBooleanValue = bool.booleanValue();
                    } else {
                        try {
                            packageManager = hostValidator.e;
                        } catch (PackageManager.NameNotFoundException e) {
                            Log.w("CarApp.Val", a.a(str, "Package ", " not found"), e);
                        }
                        if (packageManager == null) {
                            Log.d("CarApp.Val", a.v(str, "PackageManager is null. Package info cannot be found for package "));
                            packageInfo = null;
                            if (packageInfo != null) {
                                Log.w("CarApp.Val", a.a(str, "Rejected - package name ", " not found"));
                                zBooleanValue = false;
                            } else if (Build.VERSION.SDK_INT < 28) {
                                signingCertificateHistory = (packageInfo.signatures == null || packageInfo.signatures.length != 1) ? null : packageInfo.signatures;
                                if (signingCertificateHistory == null) {
                                }
                            } else if (packageInfo.signingInfo == null) {
                                if (signingCertificateHistory == null || signingCertificateHistory.length == 0) {
                                    Log.w("CarApp.Val", a.a(str, "Package ", " is not signed or it has more than one signature"));
                                } else {
                                    int i2 = packageInfo.applicationInfo.uid;
                                    if (i2 != clmVar.b) {
                                        throw new IllegalStateException("Host " + clmVar + " doesn't match caller's actual UID " + i2);
                                    }
                                    if (packageInfo.requestedPermissionsFlags != null) {
                                        if (packageInfo.requestedPermissions != null) {
                                            i = 2;
                                            for (int i3 = 0; i3 < packageInfo.requestedPermissionsFlags.length; i3++) {
                                                if ((packageInfo.requestedPermissionsFlags[i3] & 2) != 0 && i3 < packageInfo.requestedPermissions.length && "android.car.permission.TEMPLATE_RENDERER".equals(packageInfo.requestedPermissions[i3])) {
                                                    z = true;
                                                    break;
                                                }
                                            }
                                        } else {
                                            z = false;
                                            i = 2;
                                        }
                                        list = (List) hostValidator.b.get(str);
                                        if (list != null) {
                                            z2 = z;
                                            z3 = false;
                                            if (i2 != Process.myUid()) {
                                                if (Log.isLoggable("CarApp.Val", 3)) {
                                                    Log.d("CarApp.Val", "Accepted - Local service call");
                                                }
                                            } else if (z3) {
                                                if (Log.isLoggable("CarApp.Val", 3)) {
                                                    Log.d("CarApp.Val", "Accepted - Host in allow-list");
                                                }
                                            } else if (i2 == 1000) {
                                                if (Log.isLoggable("CarApp.Val", 3)) {
                                                    Log.d("CarApp.Val", "Accepted - System binding");
                                                }
                                            } else if (!z2) {
                                                String strA = hostValidator.a(signingCertificateHistory[0]);
                                                Object[] objArr = new Object[i];
                                                objArr[0] = str;
                                                objArr[1] = strA;
                                                Log.e("CarApp.Val", String.format("Unrecognized host.\nIf this is a valid caller, please add the following to your CarAppService#createHostValidator() implementation:\nreturn new HostValidator.Builder(context)\n\t.addAllowedHost(\"%s\", \"%s\");\n\t.build()", objArr));
                                            } else if (Log.isLoggable("CarApp.Val", 3)) {
                                                Log.d("CarApp.Val", "Accepted - Host has android.car.permission.TEMPLATE_RENDERER");
                                            }
                                            zBooleanValue = true;
                                        } else {
                                            int length = signingCertificateHistory.length;
                                            int i4 = 0;
                                            while (i4 < length) {
                                                z2 = z;
                                                if (list.contains(hostValidator.a(signingCertificateHistory[i4]))) {
                                                    z3 = true;
                                                    break;
                                                } else {
                                                    i4++;
                                                    z = z2;
                                                }
                                            }
                                            z2 = z;
                                            z3 = false;
                                            if (i2 != Process.myUid()) {
                                            }
                                            zBooleanValue = true;
                                        }
                                    } else {
                                        i = 2;
                                    }
                                    z = false;
                                    list = (List) hostValidator.b.get(str);
                                    if (list != null) {
                                    }
                                }
                                zBooleanValue = false;
                            } else {
                                signingCertificateHistory = packageInfo.signingInfo.getSigningCertificateHistory();
                                if (signingCertificateHistory == null) {
                                    Log.w("CarApp.Val", a.a(str, "Package ", " is not signed or it has more than one signature"));
                                    zBooleanValue = false;
                                }
                            }
                            hostValidator.d.put(clmVar.a, Pair.create(Integer.valueOf(clmVar.b), Boolean.valueOf(zBooleanValue)));
                        } else {
                            packageInfo = Build.VERSION.SDK_INT >= 28 ? packageManager.getPackageInfo(str, 134221824) : packageManager.getPackageInfo(str, 4160);
                            if (packageInfo != null) {
                            }
                            hostValidator.d.put(clmVar.a, Pair.create(Integer.valueOf(clmVar.b), Boolean.valueOf(zBooleanValue)));
                        }
                    }
                    if (!zBooleanValue) {
                        RemoteUtils.f(iOnDoneCallback, "onHandshakeCompleted", new IllegalArgumentException(a.B(callingUid, hostPackageName, "Unknown host '", "', uid:")));
                    }
                } else {
                    try {
                        if (((Integer) pair.first).intValue() != clmVar.b) {
                            bool = null;
                            if (bool != null) {
                            }
                            if (!zBooleanValue) {
                            }
                        } else {
                            bool = (Boolean) pair.second;
                            if (bool != null) {
                            }
                            if (!zBooleanValue) {
                            }
                        }
                    } catch (cre | IllegalArgumentException e2) {
                        e = e2;
                        ckuVar.b = null;
                        RemoteUtils.f(iOnDoneCallback, "onHandshakeCompleted", e);
                        return;
                    }
                }
            }
            if (Log.isLoggable("CarApp.Val", 3)) {
                Log.d("CarApp.Val", "Accepted - Validator disabled, all hosts allowed");
            }
            AppInfo appInfoFj = ckuVar.fj();
            int minCarAppApiLevel = appInfoFj.getMinCarAppApiLevel();
            int latestCarAppApiLevel = appInfoFj.getLatestCarAppApiLevel();
            int hostCarAppApiLevel = handshakeInfo.getHostCarAppApiLevel();
            if (minCarAppApiLevel > hostCarAppApiLevel) {
                RemoteUtils.f(iOnDoneCallback, "onHandshakeCompleted", new IllegalArgumentException(a.z(minCarAppApiLevel, hostCarAppApiLevel, "Host API level (", ") is less than the app's min API level (", ")")));
            } else {
                if (latestCarAppApiLevel >= hostCarAppApiLevel) {
                    ckuVar.b = clmVar;
                    this.mHandshakeInfo = handshakeInfo;
                    RemoteUtils.g(iOnDoneCallback, "onHandshakeCompleted", null);
                    return;
                }
                RemoteUtils.f(iOnDoneCallback, "onHandshakeCompleted", new IllegalArgumentException(a.z(latestCarAppApiLevel, hostCarAppApiLevel, "Host API level (", ") is greater than the app's max API level (", ")")));
            }
        } catch (cre e3) {
            e = e3;
        } catch (IllegalArgumentException e4) {
            e = e4;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // androidx.car.app.ICarApp
    public void onNewIntent(final Intent intent, IOnDoneCallback iOnDoneCallback) {
        RemoteUtils.d(getCurrentLifecycle(), iOnDoneCallback, "onNewIntent", new crq() { // from class: cko
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.crq
            public final Object a() {
                this.a.m219lambda$onNewIntent$5$androidxcarappCarAppBinder(intent);
                return null;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    void setHandshakeInfo(HandshakeInfo handshakeInfo) {
        int hostCarAppApiLevel = handshakeInfo.getHostCarAppApiLevel();
        if (hostCarAppApiLevel <= 0 || hostCarAppApiLevel > cse.a()) {
            throw new IllegalArgumentException(a.g(hostCarAppApiLevel, "Invalid Car App API level received: "));
        }
        this.mHandshakeInfo = handshakeInfo;
    }
}
