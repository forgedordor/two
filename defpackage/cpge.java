package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cpge {
    public static final /* synthetic */ int a = 0;
    private static final ejxr b = ejxx.a(new ejxr() { // from class: cpgd
        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // defpackage.ejxr
        public final Object get() {
            int i = cpge.a;
            return Pattern.compile("messages\\.android_(\\d+)_(\\d+)_rc(\\d+)[^\\d].*");
        }
    });
    private static final AtomicReference c = new AtomicReference("");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int a(Context context) throws PackageManager.NameNotFoundException {
        String[] strArrF = f(context);
        if (strArrF.length > 2) {
            try {
                return Integer.parseInt(strArrF[2]);
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int b(Context context) throws PackageManager.NameNotFoundException {
        String[] strArrF = f(context);
        if (strArrF.length > 0) {
            try {
                return Integer.parseInt(strArrF[0]);
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static int c(Context context) throws PackageManager.NameNotFoundException {
        String[] strArrF = f(context);
        if (strArrF.length > 1) {
            try {
                return Integer.parseInt(strArrF[1]);
            } catch (NumberFormatException unused) {
            }
        }
        return -1;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String d(Context context) throws PackageManager.NameNotFoundException {
        String lowerCase;
        PackageInfo packageInfo;
        String str = (String) c.get();
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        if (!TextUtils.isEmpty(packageInfo.versionName)) {
            lowerCase = packageInfo.versionName.toLowerCase(Locale.US);
            if (!TextUtils.equals("unknown_app_version", lowerCase)) {
            }
            return lowerCase;
        }
        lowerCase = "unknown_app_version";
        if (!TextUtils.equals("unknown_app_version", lowerCase)) {
            c.set(lowerCase);
        }
        return lowerCase;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String e(Context context) throws PackageManager.NameNotFoundException {
        String strD = d(context);
        Matcher matcher = ((Pattern) b.get()).matcher(strD);
        if (!matcher.matches()) {
            int iIndexOf = strD.indexOf(32);
            return iIndexOf == -1 ? strD : strD.substring(0, iIndexOf);
        }
        return matcher.group(1) + "." + matcher.group(2) + "." + matcher.group(3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String[] f(Context context) throws PackageManager.NameNotFoundException {
        String strD = d(context);
        Matcher matcher = ((Pattern) b.get()).matcher(strD);
        return matcher.matches() ? new String[]{matcher.group(1), matcher.group(2), matcher.group(3)} : strD.split("[\\. ]", -1);
    }
}
