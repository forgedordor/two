package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.DisplayMetrics;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class asph implements aspd {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/business/RbmWebviewHelperImpl");
    public final fcsu b;
    private final Context c;
    private final fdjx d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public asph(Context context, fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2) {
        context.getClass();
        fdjxVar.getClass();
        fcsuVar2.getClass();
        this.c = context;
        this.d = fdjxVar;
        this.b = fcsuVar;
        this.e = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aspd
    public final Object a(String str, String str2, fcxy fcxyVar) {
        return fdin.a(eicg.a(this.d.hE()), new aspf(null, str2, this, str), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final akz b(String str) {
        String upperCase;
        float f;
        DisplayMetrics displayMetrics = this.c.getResources().getDisplayMetrics();
        if (str != null) {
            try {
                upperCase = str.toUpperCase(Locale.ROOT);
                upperCase.getClass();
            } catch (IllegalArgumentException unused) {
                ((ekrd) a.j().h("com/google/android/apps/messaging/shared/business/RbmWebviewHelperImpl", "getCustomTabsIntent", 70, "RbmWebviewHelperImpl.kt")).t("Invalid view mode: %s, default to full view.", str);
                f = 1.0f;
            }
        } else {
            upperCase = "FULL";
        }
        aspe aspeVar = aspe.a;
        f = ((aspe) Enum.valueOf(aspe.class, upperCase)).d;
        float f2 = displayMetrics.heightPixels;
        aky akyVar = new aky();
        int i = true != ((cpch) this.e.b()).g() ? 1 : 2;
        Intent intent = akyVar.a;
        intent.putExtra("androidx.browser.customtabs.extra.COLOR_SCHEME", i);
        akyVar.e();
        akyVar.d(1);
        intent.putExtra("android.support.customtabs.extra.ENABLE_URLBAR_HIDING", true);
        intent.putExtra("org.chromium.chrome.browser.customtabs.EXTRA_DISABLE_STAR_BUTTON", true);
        if (f > 1.0f) {
            int i2 = (int) (f2 / f);
            if (i2 <= 0) {
                throw new IllegalArgumentException("Invalid value for the initialHeightPx argument");
            }
            intent.putExtra("androidx.browser.customtabs.extra.INITIAL_ACTIVITY_HEIGHT_PX", i2);
            intent.putExtra("androidx.browser.customtabs.extra.ACTIVITY_HEIGHT_RESIZE_BEHAVIOR", 1);
        }
        return akyVar.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, String str2, fcxy fcxyVar) throws Throwable {
        aspg aspgVar;
        if (fcxyVar instanceof aspg) {
            aspgVar = (aspg) fcxyVar;
            int i = aspgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aspgVar.c = i - Integer.MIN_VALUE;
            } else {
                aspgVar = new aspg(this, fcxyVar);
            }
        }
        Object objF = aspgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aspgVar.c;
        if (i2 == 0) {
            fctl.b(objF);
            Intent intent = b(str2).a;
            intent.setData(Uri.parse(str));
            afzc afzcVar = (afzc) this.b.b();
            agau agauVar = new agau("RbmWebviewCustomTabs", new aeo(), intent);
            aspgVar.c = 1;
            objF = afzcVar.f(agauVar, aspgVar);
            if (objF == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objF);
        }
        return fctx.a;
    }
}
