package defpackage;

import android.R;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import android.util.Log;
import androidx.core.app.RemoteActionCompat;
import androidx.core.graphics.drawable.IconCompat;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eufu {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final Intent e;
    public final int f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eufu(String str, String str2, String str3, String str4, Intent intent, int i) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("titleWithEntity and titleWithoutEntity should not be both null");
        }
        this.a = str;
        this.b = str2;
        str3.getClass();
        this.c = str3;
        this.d = str4;
        intent.getClass();
        this.e = intent;
        this.f = i;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static /* synthetic */ CharSequence a(eufu eufuVar) {
        String str = eufuVar.b;
        return !TextUtils.isEmpty(str) ? str : eufuVar.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final RemoteActionCompat c(Context context, Intent intent, IconCompat iconCompat, boolean z, ResolveInfo resolveInfo) {
        String str;
        PendingIntent activity = PendingIntent.getActivity(context, this.f, intent, 201326592);
        CharSequence charSequenceA = a(this);
        if (TextUtils.isEmpty(charSequenceA)) {
            eufs.a("Custom titleChooser return null, fallback to the default titleChooser");
            charSequenceA = a(this);
        }
        PackageManager packageManager = context.getPackageManager();
        String str2 = this.d;
        if (!TextUtils.isEmpty(str2)) {
            String string = null;
            if (resolveInfo != null && resolveInfo.activityInfo != null && !"android".equals(resolveInfo.activityInfo.packageName) && resolveInfo.activityInfo.applicationInfo != null) {
                string = packageManager.getApplicationLabel(resolveInfo.activityInfo.applicationInfo).toString();
            }
            str = !TextUtils.isEmpty(string) ? String.format(str2, string) : this.c;
        }
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat(iconCompat, charSequenceA, str, activity);
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final euft b(Context context) {
        PackageManager packageManager = context.getPackageManager();
        Intent intent = this.e;
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(intent, 65536);
        IconCompat iconCompatH = null;
        if (resolveInfoResolveActivity == null || resolveInfoResolveActivity.activityInfo == null) {
            if ("android.intent.action.VIEW".equals(intent.getAction())) {
                String scheme = intent.getScheme();
                if (ejwh.a(scheme, "http") || ejwh.a(scheme, "https")) {
                    return new euft(new Intent(intent), c(context, intent, IconCompat.h(context, R.drawable.ic_menu_more), false, resolveInfoResolveActivity));
                }
            }
            eufs.a("resolveInfo or activityInfo is null");
            return null;
        }
        ActivityInfo activityInfo = resolveInfoResolveActivity.activityInfo;
        if (!activityInfo.exported || (activityInfo.permission != null && kxj.c(context, activityInfo.permission) != 0)) {
            String strValueOf = String.valueOf(String.valueOf(resolveInfoResolveActivity.activityInfo));
            int i = eufs.a;
            Log.d("androidtc", "No permission to access: ".concat(strValueOf));
            return null;
        }
        String str = resolveInfoResolveActivity.activityInfo.packageName;
        String str2 = resolveInfoResolveActivity.activityInfo.name;
        if (str == null || str2 == null) {
            eufs.a("packageName or className is null");
            return null;
        }
        Intent intent2 = new Intent(intent);
        boolean z = false;
        if (!"android".equals(str)) {
            intent2.setComponent(new ComponentName(str, str2));
            if (resolveInfoResolveActivity.activityInfo.getIconResource() != 0) {
                try {
                    iconCompatH = IconCompat.h(context.createPackageContext(str, 0), resolveInfoResolveActivity.activityInfo.getIconResource());
                } catch (PackageManager.NameNotFoundException e) {
                    int i2 = eufs.a;
                    Log.e("androidtc", "createIconFromPackage: failed to create package context", e);
                }
                z = true;
            }
        }
        boolean z2 = z;
        if (iconCompatH == null) {
            iconCompatH = IconCompat.h(context, R.drawable.ic_menu_more);
        }
        return new euft(intent2, c(context, intent2, iconCompatH, z2, resolveInfoResolveActivity));
    }
}
