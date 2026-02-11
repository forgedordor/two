package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csss {
    public static final /* synthetic */ int a = 0;
    private static final eins b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        String str = (String) cswn.a.e();
        if (str == null) {
            str = "null";
        }
        int i = eins.c;
        b = new eins(Pattern.compile(str, 1), false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(String str) {
        String[] strArr;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str)) {
            return null;
        }
        eins einsVar = b;
        if (str == null) {
            strArr = null;
            if (strArr != null) {
                if (strArr.length <= 1) {
                    return null;
                }
                for (int i = 1; i < strArr.length; i++) {
                    String str2 = strArr[i];
                    if (str2 != null) {
                        return str2;
                    }
                }
            }
        } else {
            Matcher matcher = einsVar.b.matcher(str);
            ArrayList arrayList = new ArrayList();
            if (einsVar.a) {
                while (matcher.find()) {
                    arrayList.add(matcher.group(0));
                }
                if (!arrayList.isEmpty()) {
                    strArr = (String[]) arrayList.toArray(new String[0]);
                }
                if (strArr != null) {
                }
            } else {
                if (matcher.find()) {
                    arrayList.add(matcher.group(0));
                    int iGroupCount = matcher.groupCount();
                    int i2 = 0;
                    while (i2 < iGroupCount) {
                        i2++;
                        arrayList.add(matcher.group(i2));
                    }
                    strArr = (String[]) arrayList.toArray(new String[0]);
                }
                if (strArr != null) {
                }
            }
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean b(String str) {
        return !TextUtils.isEmpty(str) && Pattern.matches("(http(s?)://)?((maps\\.google\\.(\\w)+/)|((www\\.)?google\\.(\\w)+/maps[/?])|(maps.app.goo.gl/)|(goo.gl/maps/)).*", str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean c(String str) {
        if (b(str)) {
            return true;
        }
        return !TextUtils.isEmpty(str) && Pattern.matches("(http(s?)://)?(maps.apple.com/).*", str);
    }
}
