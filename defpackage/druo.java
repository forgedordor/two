package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.media.AudioManager;
import android.os.Build;
import android.os.SystemClock;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.View;
import com.android.vcard.VCardConfig;
import com.google.android.apps.messaging.R;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class druo implements drly {
    public static final ekrg a = ekrg.c("com/google/android/libraries/inputmethod/keypresseffect/PressEffectPlayer");
    private static volatile druo c;
    public boolean b;
    private final ejxr d;
    private final drwx e;
    private final int f;
    private final boolean g;
    private final drur h;
    private int i;
    private final int j;
    private final drww k;
    private final drww l;
    private final drww m;
    private final drww n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private druo(final Context context) throws Resources.NotFoundException, NumberFormatException {
        Intent intentAddFlags;
        drur drurVar;
        String strSubstring;
        String str;
        drwx drwxVar;
        ejxx.a(new ejxr() { // from class: drum
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return (AudioManager) context.getSystemService("audio");
            }
        });
        ejxr ejxrVarA = ejxx.a(new ejxr() { // from class: drun
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejxr
            public final Object get() {
                return (Vibrator) context.getSystemService("vibrator");
            }
        });
        drwx drwxVar2 = drwx.d;
        if (drwxVar2 == null) {
            synchronized (drwx.class) {
                if (drwx.d == null) {
                    drwx.d = new drwx(context.getApplicationContext());
                    drwx drwxVar3 = drwx.d;
                    drwxVar3.h.a(new drwv(drwxVar3));
                }
                drwxVar = drwx.d;
            }
            drwxVar2 = drwxVar;
        }
        this.k = new drww() { // from class: drui
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.drww
            public final void a(drwx drwxVar4, String str2) {
                drwxVar4.k(str2);
            }
        };
        this.l = new drww() { // from class: druj
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.drww
            public final void a(drwx drwxVar4, String str2) {
                druo druoVar = this.a;
                druoVar.b = drwxVar4.k(str2);
                ((ekrd) ((ekrd) druo.a.h()).h("com/google/android/libraries/inputmethod/keypresseffect/PressEffectPlayer", "<init>", 134, "PressEffectPlayer.java")).t("vibrateOnPressEnabled is changed to %s", Boolean.valueOf(druoVar.b));
            }
        };
        this.n = new drww() { // from class: druk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.drww
            public final void a(drwx drwxVar4, String str2) {
                drwxVar4.c();
            }
        };
        ekgi ekgiVar = new ekgi();
        ekgiVar.i(62, 6);
        ekgiVar.i(67, 7);
        ekgiVar.i(66, 8);
        ekgiVar.i(-10018, 8);
        ekgiVar.c();
        this.e = drwxVar2;
        this.d = ejxrVarA;
        int iIntValue = ((Long) druh.b.b()).intValue();
        this.f = iIntValue;
        ((ekrd) ((ekrd) a.e()).h("com/google/android/libraries/inputmethod/keypresseffect/PressEffectPlayer", "<init>", 171, "PressEffectPlayer.java")).r("Haptic effect cutoff is %d", iIntValue);
        ekrg ekrgVar = drur.a;
        PackageManager packageManager = context.getPackageManager();
        if (Build.VERSION.SDK_INT < 34) {
            intentAddFlags = null;
        } else {
            Intent intent = new Intent("android.settings.KEYBOARD_VIBRATION_SETTINGS");
            intent.setPackage("com.android.settings");
            if (packageManager.resolveActivity(intent, 65536) != null) {
                intentAddFlags = intent.addFlags(VCardConfig.FLAG_REFRAIN_QP_TO_NAME_PROPERTIES);
            }
        }
        if (intentAddFlags == null) {
            drurVar = null;
        } else {
            drurVar = new drur((Application) context.getApplicationContext());
            drur.b.c(drurVar.d);
            drurVar.a();
        }
        this.h = drurVar;
        final Resources resources = context.getResources();
        eksp ekspVar = dryf.a;
        String[] stringArray = resources.getStringArray(R.array.pref_def_value_per_device_vibration_duration_on_keypress);
        Map map = dryf.b;
        boolean z = false;
        if (stringArray == null || map == null) {
            strSubstring = null;
        } else {
            strSubstring = null;
            String strSubstring2 = null;
            for (String str2 : stringArray) {
                int iIndexOf = str2.indexOf(44);
                if (iIndexOf < 0) {
                    ((eksl) ((eksl) dryf.a.i()).h("com/google/android/libraries/inputmethod/utils/ResourceUtil", "findConstantForKeyValuePairs", 322, "ResourceUtil.java")).t("Array element has no comma: %s", str2);
                    if (drxl.a) {
                        throw new ejyc("Device override pattern syntax error, array element has no comma");
                    }
                } else {
                    String strSubstring3 = str2.substring(0, iIndexOf);
                    if (strSubstring3.isEmpty()) {
                        ((eksl) ((eksl) dryf.a.j()).h("com/google/android/libraries/inputmethod/utils/ResourceUtil", "findConstantForKeyValuePairs", 331, "ResourceUtil.java")).t("Array element has no condition: %s", str2);
                        if (strSubstring == null) {
                            strSubstring = str2.substring(iIndexOf + 1);
                        }
                    } else {
                        try {
                            if (dryf.b(map, strSubstring3) && strSubstring2 == null) {
                                strSubstring2 = str2.substring(iIndexOf + 1);
                                if (!drxl.a) {
                                    break;
                                }
                            }
                        } catch (drye e) {
                            ((eksl) ((eksl) ((eksl) dryf.a.j()).g(e)).h("com/google/android/libraries/inputmethod/utils/ResourceUtil", "findConstantForKeyValuePairs", (char) 350, "ResourceUtil.java")).q("Syntax error, ignored, ");
                            if (drxl.a) {
                                throw new ejyc("Device override pattern syntax error: " + strSubstring3 + " : " + e.toString());
                            }
                        }
                    }
                }
            }
            if (strSubstring2 != null) {
                strSubstring = strSubstring2;
            }
        }
        if (strSubstring != null) {
            ((eksl) ((eksl) dryf.a.e()).h("com/google/android/libraries/inputmethod/utils/ResourceUtil", "getDeviceSpecificDefaultValue", 282, "ResourceUtil.java")).I("Find override value: resource= %s build=%s override=%s", new ekri() { // from class: dryd
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ekri
                public final Object a() {
                    eksp ekspVar2 = dryf.a;
                    return resources.getResourceEntryName(R.array.pref_def_value_per_device_vibration_duration_on_keypress);
                }
            }, dryf.c, strSubstring);
            str = strSubstring;
        } else {
            str = null;
        }
        this.j = str != null ? Integer.parseInt(str) : -1;
        String strA = drwxVar2.g.a(R.string.pref_key_enable_vibrate_on_keypress);
        Object obj = drwxVar2.j.get(strA);
        if (obj != drwx.c && ((obj != null || drwxVar2.i.containsKey(strA)) && !drwxVar2.j(R.string.pref_key_enable_vibrate_on_keypress))) {
            z = true;
        }
        this.g = z;
        this.e.j(R.string.pref_key_enable_sound_on_keypress);
        this.b = this.e.j(R.string.pref_key_enable_vibrate_on_keypress);
        this.e.c();
        b();
        drwxVar2.g(this.k, R.string.pref_key_enable_sound_on_keypress);
        drwxVar2.g(this.l, R.string.pref_key_enable_vibrate_on_keypress);
        drww drwwVar = new drww() { // from class: drul
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.drww
            public final void a(drwx drwxVar4, String str3) throws NumberFormatException {
                this.a.b();
            }
        };
        this.m = drwwVar;
        drwxVar2.g(drwwVar, R.string.pref_key_vibration_duration_on_keypress);
        drwxVar2.g(this.n, R.string.pref_key_sound_volume_on_keypress);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static druo a(Context context) {
        if (c == null) {
            synchronized (druo.class) {
                if (c == null) {
                    drlx drlxVar = drlx.a;
                    c = new druo(context.getApplicationContext());
                    drlxVar.a(c);
                }
            }
        }
        return c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final void e(View view) {
        try {
            view.performHapticFeedback(3);
        } catch (RuntimeException unused) {
        }
        SystemClock.uptimeMillis();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() throws NumberFormatException {
        int i;
        if (this.g) {
            i = this.j;
        } else {
            drwx drwxVar = this.e;
            int i2 = this.j;
            try {
                i = Integer.parseInt((String) drwxVar.d(drwxVar.g.a(R.string.pref_key_vibration_duration_on_keypress), String.class, "", null));
            } catch (NumberFormatException unused) {
                i = i2;
            }
        }
        this.i = Math.min(i, 100);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final boolean c() {
        return this.j != this.i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(View view) {
        if (view == null) {
            return;
        }
        drur drurVar = this.h;
        Boolean bool = drurVar != null ? drurVar.e : null;
        if (bool != null) {
            if (Boolean.TRUE.equals(bool)) {
                e(view);
                return;
            }
            return;
        }
        if (this.b) {
            if (drxx.b || c()) {
                Vibrator vibrator = (Vibrator) this.d.get();
                if (vibrator == null || (this.j == -1 && !c())) {
                    e(view);
                    return;
                }
                int i = this.i;
                if (i > 0) {
                    if (Build.VERSION.SDK_INT < 30 || Build.VERSION.SDK_INT < ((Long) druh.a.b()).longValue() || !vibrator.areAllPrimitivesSupported(1)) {
                        try {
                            vibrator.vibrate(i);
                        } catch (RuntimeException unused) {
                        }
                    } else {
                        vibrator.vibrate(VibrationEffect.startComposition().addPrimitive(1, i * 0.01f).compose());
                    }
                    SystemClock.uptimeMillis();
                }
            }
        }
    }
}
