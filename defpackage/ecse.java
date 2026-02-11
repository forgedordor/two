package defpackage;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.util.Patterns;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.inputmethod.InputMethodManager;
import android.webkit.URLUtil;
import j$.net.URLEncoder;
import j$.util.DesugarTimeZone;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URISyntaxException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecse {
    public static final long a = TimeUnit.DAYS.toMillis(1);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static int a() {
        String strG = g();
        if (strG.contains(".")) {
            strG = strG.substring(strG.lastIndexOf(".") + 1);
        }
        return Integer.parseInt(strG);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public static Bundle b(expy expyVar) {
        expx expxVar = expyVar.c;
        if (expxVar == null) {
            expxVar = expx.a;
        }
        evtg evtgVar = expxVar.b;
        int size = evtgVar.size();
        Bundle bundle = new Bundle(size);
        for (int i = 0; i < size; i++) {
            expw expwVar = (expw) evtgVar.get(i);
            bundle.putString(expwVar.b, expwVar.c);
        }
        return bundle;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static evuh c(evuh evuhVar, byte[] bArr) {
        try {
            return evuhVar.toBuilder().mergeFrom(bArr, evrr.a()).build();
        } catch (evtj e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x013f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static exny d(Context context) throws PackageManager.NameNotFoundException {
        PackageManager.NameNotFoundException e;
        String string;
        String string2;
        evsx evsxVar;
        PackageManager packageManager = context.getPackageManager();
        if (packageManager != null) {
            try {
                PackageInfo packageInfo = packageManager.getPackageInfo(context.getPackageName(), 0);
                if (packageInfo != null) {
                    CharSequence applicationLabel = packageManager.getApplicationLabel(packageInfo.applicationInfo);
                    string = !TextUtils.isEmpty(applicationLabel) ? applicationLabel.toString() : "Unknown";
                    try {
                        string2 = !TextUtils.isEmpty(packageInfo.versionName) ? packageInfo.versionName : Integer.toString(packageInfo.versionCode);
                    } catch (PackageManager.NameNotFoundException e2) {
                        e = e2;
                        Log.e("SurveyUtils", "Exception while retrieving application information.", e);
                        string2 = "Unknown";
                        if (TextUtils.isEmpty(context.getPackageName())) {
                        }
                        exnt exntVar = (exnt) exnu.a.createBuilder();
                        exntVar.copyOnWrite();
                        exnu exnuVar = (exnu) exntVar.instance;
                        packageName.getClass();
                        exnuVar.g = packageName;
                        exntVar.copyOnWrite();
                        exnu exnuVar2 = (exnu) exntVar.instance;
                        string.getClass();
                        exnuVar2.f = string;
                        exntVar.copyOnWrite();
                        exnu exnuVar3 = (exnu) exntVar.instance;
                        string2.getClass();
                        exnuVar3.h = string2;
                        String str = Build.MODEL;
                        exntVar.copyOnWrite();
                        exnu exnuVar4 = (exnu) exntVar.instance;
                        str.getClass();
                        exnuVar4.b = str;
                        String str2 = Build.VERSION.RELEASE;
                        exntVar.copyOnWrite();
                        exnu exnuVar5 = (exnu) exntVar.instance;
                        str2.getClass();
                        exnuVar5.e = str2;
                        exntVar.copyOnWrite();
                        ((exnu) exntVar.instance).d = 1;
                        exnu exnuVar6 = (exnu) exntVar.build();
                        long seconds = TimeUnit.MILLISECONDS.toSeconds(DesugarTimeZone.getTimeZone(TimeZone.getDefault().getID()).getRawOffset());
                        evri evriVar = (evri) evrj.a.createBuilder();
                        evriVar.copyOnWrite();
                        ((evrj) evriVar.instance).b = seconds;
                        evrj evrjVar = (evrj) evriVar.build();
                        exns exnsVar = (exns) exnv.a.createBuilder();
                        exnsVar.copyOnWrite();
                        exnv exnvVar = (exnv) exnsVar.instance;
                        exnuVar6.getClass();
                        exnvVar.d = exnuVar6;
                        exnvVar.b |= 2;
                        exnsVar.copyOnWrite();
                        exnv exnvVar2 = (exnv) exnsVar.instance;
                        evrjVar.getClass();
                        exnvVar2.e = evrjVar;
                        exnvVar2.b |= 4;
                        exnv exnvVar3 = (exnv) exnsVar.build();
                        exnw exnwVar = (exnw) exnx.a.createBuilder();
                        String strG = g();
                        exnwVar.copyOnWrite();
                        ((exnx) exnwVar.instance).c = strG;
                        int iA = a();
                        exnwVar.copyOnWrite();
                        ((exnx) exnwVar.instance).e = iA;
                        exnwVar.copyOnWrite();
                        exnx exnxVar = (exnx) exnwVar.instance;
                        evsxVar = exnxVar.d;
                        if (!evsxVar.c()) {
                        }
                        exnxVar.d.h(1);
                        exnwVar.copyOnWrite();
                        ((exnx) exnwVar.instance).b = 2;
                        exnx exnxVar2 = (exnx) exnwVar.build();
                        exnp exnpVar = (exnp) exny.a.createBuilder();
                        exnpVar.copyOnWrite();
                        exny exnyVar = (exny) exnpVar.instance;
                        exnvVar3.getClass();
                        exnyVar.c = exnvVar3;
                        exnyVar.b |= 1;
                        exnpVar.copyOnWrite();
                        exny exnyVar2 = (exny) exnpVar.instance;
                        exnxVar2.getClass();
                        exnyVar2.d = exnxVar2;
                        exnyVar2.b |= 2;
                        return (exny) exnpVar.build();
                    }
                } else {
                    string = "Unknown";
                    string2 = string;
                }
            } catch (PackageManager.NameNotFoundException e3) {
                e = e3;
                string = "Unknown";
            }
        }
        String packageName = TextUtils.isEmpty(context.getPackageName()) ? "Unknown" : context.getPackageName();
        exnt exntVar2 = (exnt) exnu.a.createBuilder();
        exntVar2.copyOnWrite();
        exnu exnuVar7 = (exnu) exntVar2.instance;
        packageName.getClass();
        exnuVar7.g = packageName;
        exntVar2.copyOnWrite();
        exnu exnuVar22 = (exnu) exntVar2.instance;
        string.getClass();
        exnuVar22.f = string;
        exntVar2.copyOnWrite();
        exnu exnuVar32 = (exnu) exntVar2.instance;
        string2.getClass();
        exnuVar32.h = string2;
        String str3 = Build.MODEL;
        exntVar2.copyOnWrite();
        exnu exnuVar42 = (exnu) exntVar2.instance;
        str3.getClass();
        exnuVar42.b = str3;
        String str22 = Build.VERSION.RELEASE;
        exntVar2.copyOnWrite();
        exnu exnuVar52 = (exnu) exntVar2.instance;
        str22.getClass();
        exnuVar52.e = str22;
        exntVar2.copyOnWrite();
        ((exnu) exntVar2.instance).d = 1;
        exnu exnuVar62 = (exnu) exntVar2.build();
        long seconds2 = TimeUnit.MILLISECONDS.toSeconds(DesugarTimeZone.getTimeZone(TimeZone.getDefault().getID()).getRawOffset());
        evri evriVar2 = (evri) evrj.a.createBuilder();
        evriVar2.copyOnWrite();
        ((evrj) evriVar2.instance).b = seconds2;
        evrj evrjVar2 = (evrj) evriVar2.build();
        exns exnsVar2 = (exns) exnv.a.createBuilder();
        exnsVar2.copyOnWrite();
        exnv exnvVar4 = (exnv) exnsVar2.instance;
        exnuVar62.getClass();
        exnvVar4.d = exnuVar62;
        exnvVar4.b |= 2;
        exnsVar2.copyOnWrite();
        exnv exnvVar22 = (exnv) exnsVar2.instance;
        evrjVar2.getClass();
        exnvVar22.e = evrjVar2;
        exnvVar22.b |= 4;
        exnv exnvVar32 = (exnv) exnsVar2.build();
        exnw exnwVar2 = (exnw) exnx.a.createBuilder();
        String strG2 = g();
        exnwVar2.copyOnWrite();
        ((exnx) exnwVar2.instance).c = strG2;
        int iA2 = a();
        exnwVar2.copyOnWrite();
        ((exnx) exnwVar2.instance).e = iA2;
        exnwVar2.copyOnWrite();
        exnx exnxVar3 = (exnx) exnwVar2.instance;
        evsxVar = exnxVar3.d;
        if (!evsxVar.c()) {
            exnxVar3.d = evsn.mutableCopy(evsxVar);
        }
        exnxVar3.d.h(1);
        exnwVar2.copyOnWrite();
        ((exnx) exnwVar2.instance).b = 2;
        exnx exnxVar22 = (exnx) exnwVar2.build();
        exnp exnpVar2 = (exnp) exny.a.createBuilder();
        exnpVar2.copyOnWrite();
        exny exnyVar3 = (exny) exnpVar2.instance;
        exnvVar32.getClass();
        exnyVar3.c = exnvVar32;
        exnyVar3.b |= 1;
        exnpVar2.copyOnWrite();
        exny exnyVar22 = (exny) exnpVar2.instance;
        exnxVar22.getClass();
        exnyVar22.d = exnxVar22;
        exnyVar22.b |= 2;
        return (exny) exnpVar2.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String e(PackageInfo packageInfo) {
        if (packageInfo.signatures != null && packageInfo.signatures.length > 0) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(packageInfo.signatures[0].toByteArray());
                if (bArrDigest == null) {
                    return null;
                }
                int length = bArrDigest.length;
                StringBuilder sb = new StringBuilder(length + length);
                for (byte b : bArrDigest) {
                    sb.append(String.format("%02x", Byte.valueOf(b)));
                }
                return sb.toString();
            } catch (NoSuchAlgorithmException e) {
                Log.e("SurveyUtils", "Can't find SHA1.", e);
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String f(String str) {
        if (TextUtils.isEmpty(str) || !Patterns.WEB_URL.matcher(ejuf.c(str)).matches()) {
            Log.e("SurveyUtils", "Follow up URL was empty or invalid.");
            return "";
        }
        if (URLUtil.isHttpUrl(str) || URLUtil.isHttpsUrl(str)) {
            Uri uri = Uri.parse(str);
            try {
                ecsj ecsjVar = ecrz.c;
                if (ecrz.b(fblz.a.get().a(ecrz.b))) {
                    return new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), uri.getQuery(), null).toString();
                }
                return new URI(uri.getScheme(), uri.getAuthority(), uri.getPath(), uri.getQuery() != null ? URLEncoder.encode(uri.getQuery(), "utf-8") : "").toString();
            } catch (UnsupportedEncodingException | URISyntaxException e) {
                Log.e("SurveyUtils", e.getMessage());
            }
        }
        Log.e("SurveyUtils", "Follow up URL is not http or https.");
        return "";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static String g() {
        ecsj ecsjVar = ecrz.c;
        Context context = ecrz.b;
        fbkg fbkgVar = fbkg.a;
        String strA = fbkgVar.get().a(context);
        if (!strA.equals("1")) {
            return strA;
        }
        ecsj ecsjVar2 = ecrz.c;
        return fbkgVar.get().b(ecrz.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void h(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void i(View view) {
        ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean j(Context context) {
        return ((AccessibilityManager) context.getSystemService("accessibility")).isEnabled();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean k(expq expqVar) {
        exps expsVar = expqVar.f;
        if (expsVar == null) {
            expsVar = exps.a;
        }
        return expsVar.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean l(Context context) {
        return (context.getResources().getConfiguration().uiMode & 15) == 6;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v2, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    public static boolean m(expq expqVar) {
        if (expqVar.g.size() <= 1) {
            exqd exqdVar = (exqd) expqVar.g.get(0);
            int i = exqdVar.i;
            int iA = exqc.a(i);
            if (iA != 0 && iA == 3) {
                exnl exnlVar = (exqdVar.c == 4 ? (exqz) exqdVar.d : exqz.a).c;
                if (exnlVar == null) {
                    exnlVar = exnl.a;
                }
                Iterator<E> it = exnlVar.b.iterator();
                while (it.hasNext()) {
                    int iA2 = exnh.a(((exnj) it.next()).c);
                    if (iA2 != 0 && iA2 == 4) {
                        return true;
                    }
                }
                return false;
            }
            int iA3 = exqc.a(i);
            if (iA3 != 0 && iA3 == 5) {
                return false;
            }
        }
        return true;
    }
}
