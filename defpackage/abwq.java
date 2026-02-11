package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import com.google.android.apps.messaging.shared.fcm.impl.BugleFirebaseMessagingService;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class abwq extends abws {
    private final eygg e;
    private final fcsu f;
    private final fcsu g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abwq(Context context, eygg eyggVar, fcsu fcsuVar, fcsu fcsuVar2, eosc eoscVar, fcsu fcsuVar3) {
        super(context, fcsuVar, eoscVar);
        this.e = eyggVar;
        this.f = fcsuVar2;
        this.g = fcsuVar3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean e() {
        return ((abjz) this.f.b()).a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abws, defpackage.cohg
    public final eieu a() {
        return eiiy.k("DittoRegistrationManagerStartupTask");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.abws, defpackage.cmwz
    public final boolean c() {
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0033  */
    @Override // defpackage.abws
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final void d() {
        int i;
        Context context = this.c;
        PackageManager packageManager = context.getPackageManager();
        ComponentName componentName = new ComponentName(context, (Class<?>) BugleFirebaseMessagingService.class);
        cczi ccziVar = ccze.i;
        if (!((Boolean) ccziVar.e()).booleanValue()) {
            i = (cezu.a() || e()) ? 1 : 2;
        }
        packageManager.setComponentEnabledSetting(componentName, i, 1);
        if (!e() && ((Boolean) ccziVar.e()).booleanValue()) {
            ((bvit) this.e.b()).t();
        }
    }
}
