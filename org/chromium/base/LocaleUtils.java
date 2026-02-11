package org.chromium.base;

import android.os.LocaleList;
import android.text.TextUtils;
import defpackage.a;
import internal.J.N;
import java.util.ArrayList;
import java.util.Locale;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class LocaleUtils {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private LocaleUtils() {
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:33:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(String str) {
        char c;
        int iHashCode = str.hashCode();
        if (iHashCode != 3365) {
            if (iHashCode != 3374) {
                if (iHashCode != 3391) {
                    if (iHashCode != 3405) {
                        if (iHashCode != 3704) {
                            c = (iHashCode == 102533 && str.equals("gom")) ? (char) 0 : (char) 65535;
                        } else if (str.equals("tl")) {
                            c = 5;
                        }
                    } else if (str.equals("jw")) {
                        c = 4;
                    }
                } else if (str.equals("ji")) {
                    c = 3;
                }
            } else if (str.equals("iw")) {
                c = 2;
            }
        } else if (str.equals("in")) {
            c = 1;
        }
        return c != 0 ? c != 1 ? c != 2 ? c != 3 ? c != 4 ? c != 5 ? str : "fil" : "jv" : "yi" : "he" : "id" : "kok";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b(Locale locale) {
        String strA = a(locale.getLanguage());
        String country = locale.getCountry();
        return (strA.equals("no") && country.equals("NO") && locale.getVariant().equals("NY")) ? "nn-NO" : country.isEmpty() ? strA : a.q(country, strA, "-");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String getDefaultCountryCode() {
        String str = (String) N.MZJ2lrZY("default-country-code");
        if (true == TextUtils.isEmpty(str)) {
            str = null;
        }
        return str != null ? str : Locale.getDefault().getCountry();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String getDefaultLocaleListString() {
        LocaleList localeList = LocaleList.getDefault();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < localeList.size(); i++) {
            Locale localeBuild = localeList.get(i);
            String language = localeBuild.getLanguage();
            String strA = a(language);
            if (!strA.equals(language)) {
                localeBuild = new Locale.Builder().setLocale(localeBuild).setLanguage(strA).build();
            }
            arrayList.add(b(localeBuild));
        }
        return TextUtils.join(",", arrayList);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String getDefaultLocaleString() {
        return b(Locale.getDefault());
    }
}
