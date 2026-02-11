package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class abvk implements abvi {
    public static final /* synthetic */ int f = 0;
    volatile Boolean e;
    private final Context i;
    private final Optional j;
    private final aidr k;
    private static final ekrg g = ekrg.c("com/google/android/apps/messaging/externalapi/enableandromedamde/EnableAndromedaMdeImpl");
    static final cczi b = cdag.m(cdag.b, "enable_device_always_support_andromeda", false);
    static final ejxr c = cdag.v("support_non_prod_packages_for_andromeda");
    private static final Object h = new Object();
    static final ekgb d = ekgb.A("com.samsung.android.mdecservice", "com.samsung.android.geargplugin", "com.samsung.android.gearnplugin", "com.samsung.android.gearoplugin", "com.samsung.android.gearpplugin", "com.samsung.android.gearrplugin", "com.samsung.android.gear1plugin", "com.samsung.android.gear2plugin", "com.samsung.android.gearfit2plugin", "com.samsung.android.bixby.agent");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abvk(Context context, Optional optional, aidr aidrVar) {
        this.i = context;
        this.j = optional;
        this.k = aidrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v1, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0116 A[RETURN] */
    @Override // defpackage.abvi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a() {
        boolean zBooleanValue;
        ApplicationInfo applicationInfo;
        boolean z;
        if (((Boolean) a.e()).booleanValue()) {
            if (this.e == null) {
                synchronized (h) {
                    if (this.e != null) {
                        zBooleanValue = this.e.booleanValue();
                    } else {
                        if (((Boolean) b.e()).booleanValue()) {
                            ekrw ekrwVarH = g.h();
                            ekrwVarH.X(eksq.a, "Bugle");
                            ((ekrd) ((ekrd) ekrwVarH).h("com/google/android/apps/messaging/externalapi/enableandromedamde/EnableAndromedaMdeImpl", "initDeviceSupportsAndromeda", 204, "EnableAndromedaMdeImpl.java")).q("Assuming device always supports Andromeda");
                        } else {
                            if (this.k.a()) {
                                int i = ekgb.d;
                                final ekfw ekfwVar = new ekfw();
                                ekfwVar.j(d);
                                if (((Boolean) ((cczi) c.get()).e()).booleanValue()) {
                                    this.j.ifPresent(new Consumer() { // from class: abvj
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.util.function.Consumer
                                        /* renamed from: accept */
                                        public final void z(Object obj) {
                                            int i2 = abvk.f;
                                            ekfwVar.j(((abvl) obj).a());
                                        }

                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        public final /* synthetic */ Consumer andThen(Consumer consumer) {
                                            return Consumer$CC.$default$andThen(this, consumer);
                                        }
                                    });
                                }
                                ekgb ekgbVarG = ekfwVar.g();
                                int i2 = ((ekoe) ekgbVarG).c;
                                for (int i3 = 0; i3 < i2; i3++) {
                                    try {
                                        applicationInfo = this.i.getPackageManager().getApplicationInfo((String) ekgbVarG.get(i3), 128);
                                    } catch (PackageManager.NameNotFoundException unused) {
                                        applicationInfo = null;
                                    }
                                    if (applicationInfo == null || applicationInfo.metaData == null || !applicationInfo.metaData.getBoolean("com.samsung.android.mdecservice.android_message_support", false)) {
                                    }
                                }
                                ekrw ekrwVarJ = g.j();
                                ekrwVarJ.X(eksq.a, "Bugle");
                                ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/externalapi/enableandromedamde/EnableAndromedaMdeImpl", "initDeviceSupportsAndromeda", 230, "EnableAndromedaMdeImpl.java")).q("Can't find any CMC/MP packages");
                            } else {
                                ekrw ekrwVarH2 = g.h();
                                ekrwVarH2.X(eksq.a, "Bugle");
                                ((ekrd) ((ekrd) ekrwVarH2).h("com/google/android/apps/messaging/externalapi/enableandromedamde/EnableAndromedaMdeImpl", "initDeviceSupportsAndromeda", 209, "EnableAndromedaMdeImpl.java")).q("Device does not support Andromeda");
                            }
                            z = false;
                            this.e = Boolean.valueOf(z);
                            zBooleanValue = this.e.booleanValue();
                        }
                        z = true;
                        this.e = Boolean.valueOf(z);
                        zBooleanValue = this.e.booleanValue();
                    }
                }
                if (!zBooleanValue) {
                    return true;
                }
            } else {
                zBooleanValue = this.e.booleanValue();
                if (!zBooleanValue) {
                }
            }
        }
        return false;
    }
}
