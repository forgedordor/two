package defpackage;

import android.content.ComponentName;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import j$.util.Optional;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class suu extends fcyz implements fdat {
    final /* synthetic */ sux a;
    private /* synthetic */ Object b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public suu(fcxy fcxyVar, sux suxVar) {
        super(2, fcxyVar);
        this.a = suxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((suu) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a3 A[Catch: all -> 0x00de, TRY_ENTER, TryCatch #2 {all -> 0x00de, blocks: (B:3:0x000d, B:5:0x0016, B:8:0x001c, B:10:0x002d, B:11:0x0034, B:15:0x003f, B:17:0x0043, B:22:0x004e, B:25:0x0064, B:27:0x006e, B:29:0x0076, B:31:0x0088, B:33:0x00a3, B:35:0x00ab, B:37:0x00bd, B:39:0x00d8), top: B:51:0x000d }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d8 A[Catch: all -> 0x00de, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00de, blocks: (B:3:0x000d, B:5:0x0016, B:8:0x001c, B:10:0x002d, B:11:0x0034, B:15:0x003f, B:17:0x0043, B:22:0x004e, B:25:0x0064, B:27:0x006e, B:29:0x0076, B:31:0x0088, B:33:0x00a3, B:35:0x00ab, B:37:0x00bd, B:39:0x00d8), top: B:51:0x000d }] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        PackageInfo packageInfo;
        Object aonuVar;
        ApplicationInfo applicationInfo;
        fctl.b(obj);
        eieu eieuVarH = eiiy.h("SodaAvailability#isSodaHostAppUpToDate");
        try {
            sux suxVar = this.a;
            if (suxVar.a()) {
                aonq aonqVar = aonq.a;
                fczl.a(eieuVarH, null);
                return aonqVar;
            }
            ComponentName componentName = (ComponentName) ((Optional) suxVar.b.b()).orElse(null);
            if (componentName != null) {
                String packageName = componentName.getPackageName();
                packageName.getClass();
                try {
                    packageInfo = suxVar.j.getPackageInfo(packageName, 0);
                } catch (PackageManager.NameNotFoundException unused) {
                    packageInfo = null;
                }
                if (packageInfo == null || (applicationInfo = packageInfo.applicationInfo) == null || !applicationInfo.enabled) {
                    packageInfo = null;
                }
            }
            if (packageInfo == null) {
                ((eksl) sux.a.h()).q("SODA unavailable, no RecognitionService component found.");
                aonuVar = new aonu(new aons(true != craf.e ? "com.google.android.googlequicksearchbox" : "com.google.android.tts"));
                fczl.a(eieuVarH, null);
            } else if (fdbq.f(packageInfo.packageName, "com.google.android.googlequicksearchbox")) {
                int i = packageInfo.versionCode;
                cczi ccziVar = stt.a;
                if (i < ((Number) stt.h.e()).intValue()) {
                    ((eksl) sux.a.h()).q("SODA unavailable, AGSA below minimum required version.");
                    aonuVar = new aonu(new aonr("com.google.android.googlequicksearchbox"));
                    fczl.a(eieuVarH, null);
                } else if (fdbq.f(packageInfo.packageName, "com.google.android.tts")) {
                    int i2 = packageInfo.versionCode;
                    cczi ccziVar2 = stt.a;
                    if (i2 < ((Number) stt.i.e()).intValue()) {
                        ((eksl) sux.a.h()).q("SODA unavailable, SSBG below minimum required version.");
                        aonuVar = new aonu(new aonr("com.google.android.tts"));
                        fczl.a(eieuVarH, null);
                    } else {
                        aonuVar = aonq.a;
                        fczl.a(eieuVarH, null);
                    }
                }
            }
            return aonuVar;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                fczl.a(eieuVarH, th);
                throw th2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        suu suuVar = new suu(fcxyVar, this.a);
        suuVar.b = obj;
        return suuVar;
    }
}
