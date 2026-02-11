package defpackage;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.KeyCharacterMap;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.TextView;
import com.google.android.apps.messaging.R;
import java.lang.reflect.Method;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class dakl {
    private final Context e;
    private final fcsu f;
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/ui/util/UiUtils");
    public static final cqce a = cqce.g("Bugle", "UiUtils");
    private static int c = -1;
    private static int d = -1;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dakl(Context context, fcsu fcsuVar) {
        this.e = context;
        this.f = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int a(Context context) {
        if (context.getResources().getConfiguration().orientation == 1) {
            return b(context);
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int b(Context context) {
        if (ViewConfiguration.get(context).hasPermanentMenuKey() || KeyCharacterMap.deviceHasKey(4)) {
            int identifier = context.getResources().getIdentifier("config_showNavigationBar", "bool", "android");
            boolean z = identifier > 0 && context.getResources().getBoolean(identifier);
            String str = null;
            try {
                Class<?> cls = Class.forName("android.os.SystemProperties");
                Method declaredMethod = cls.getDeclaredMethod("get", String.class, String.class);
                declaredMethod.setAccessible(true);
                String str2 = (String) declaredMethod.invoke(cls, "qemu.hw.mainkeys", null);
                if (str2 != null) {
                    str = str2;
                }
            } catch (Throwable th) {
                ekrw ekrwVarI = crai.a.i();
                ekrwVarI.X(eksq.a, "Bugle");
                ((ekrd) ((ekrd) ((ekrd) ekrwVarI).g(th)).h("com/google/android/apps/messaging/shared/util/os/SystemProperties", "getSystemProperty", 38, "SystemProperties.java")).t("Error while trying to retrieve system property '%s'", "qemu.hw.mainkeys");
            }
            if (!"1".equals(str) && ("0".equals(str) || z)) {
                Resources resources = context.getResources();
                int i = resources.getConfiguration().orientation;
                String str3 = (context.getResources().getConfiguration().screenLayout & 15) < 3 ? "navigation_bar_width" : "navigation_bar_height_landscape";
                if (i == 1) {
                    str3 = "navigation_bar_height";
                }
                int identifier2 = resources.getIdentifier(str3, "dimen", "android");
                if (identifier2 > 0) {
                    return resources.getDimensionPixelSize(identifier2);
                }
                ekrw ekrwVarJ = b.j();
                ekrwVarJ.X(eksq.a, "Bugle");
                ((ekrd) ((ekrd) ekrwVarJ).h("com/google/android/apps/messaging/ui/util/UiUtils", "getNavigationBarSize", 325, "UiUtils.java")).q("Could not find navigation bar size");
            }
        }
        return 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int c(Context context) throws Resources.NotFoundException {
        int i;
        int i2;
        boolean z = context.getResources().getConfiguration().orientation == 1;
        if (z && (i2 = c) != -1) {
            return i2;
        }
        if (!z && (i = d) != -1) {
            return i;
        }
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier <= 0) {
            return 0;
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(identifier);
        if (z) {
            c = dimensionPixelSize;
            return dimensionPixelSize;
        }
        d = dimensionPixelSize;
        return dimensionPixelSize;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Activity d(Context context) {
        if (context == null) {
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return d(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Activity e(View view) {
        return d(view.getContext());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static Activity f(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void g(View view) {
        Activity activityE = e(view);
        if (activityE instanceof iy) {
            iy iyVar = (iy) activityE;
            lxr.b(view, iyVar);
            lxs.b(view, iyVar);
            pje.b(view, iyVar);
        }
        if (activityE instanceof eg) {
            eg egVar = (eg) activityE;
            lxr.b(view, egVar);
            lxs.b(view, egVar);
            pje.b(view, egVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void h(TextView textView, CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
            textView.setText(charSequence);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean m(Context context) {
        return context.getResources().getConfiguration().orientation == 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void n(Activity activity, View view) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        double d2 = displayMetrics.widthPixels;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        if (marginLayoutParams != null) {
            int i = (int) (d2 * 0.15d);
            marginLayoutParams.setMargins(i, 0, i, 0);
            view.setLayoutParams(marginLayoutParams);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final void i(int i) {
        j(this.e.getString(i));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final void j(String str) {
        cqbd cqbdVarC = a.c();
        cqbdVarC.I("showToastAtBottom");
        cqbdVarC.A("message", str);
        cqbdVarC.r();
        ((dain) this.f.b()).a(str, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final void k(String str) {
        cqbd cqbdVarC = a.c();
        cqbdVarC.I("showToastAtBottomLogSanitizedPii");
        cqbdVarC.D("message", str);
        cqbdVarC.r();
        ((dain) this.f.b()).a(str, true);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean l() {
        return m(this.e);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void o(Context context, Intent intent) {
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException e) {
            ekrw ekrwVarJ = b.j();
            ekrwVarJ.X(eksq.a, "Bugle");
            ((ekrd) ((ekrd) ((ekrd) ekrwVarJ).g(e)).h("com/google/android/apps/messaging/ui/util/UiUtils", "startExternalActivity", (char) 384, "UiUtils.java")).q("Couldn't find activity:");
            i(R.string.activity_not_found_message);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Deprecated
    public final void p(int i) {
        ((dain) this.f.b()).c(i, false);
    }
}
