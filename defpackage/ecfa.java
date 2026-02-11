package defpackage;

import android.accounts.Account;
import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecfa {
    public String a;
    public final ekfw b;
    private final Context c;
    private String d = "files";
    private String e = "common";
    private Account f = ecfb.b;
    private String g = "";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecfa(Context context) {
        int i = ekgb.d;
        this.b = new ekfw();
        ecgq.a(context != null, "Context cannot be null", new Object[0]);
        this.c = context;
        this.a = context.getPackageName();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Uri a() {
        return new Uri.Builder().scheme("android").authority(this.a).path("/" + this.d + "/" + this.e + "/" + ecew.b(this.f) + "/" + this.g).encodedFragment(ecgp.a(this.b.g())).build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(String str) throws NumberFormatException {
        String strSubstring;
        Context context = this.c;
        File fileB = ecez.b(context);
        String absolutePath = new File(fileB, "managed").getAbsolutePath();
        if (str.startsWith(absolutePath)) {
            e("managed");
            strSubstring = str.substring(absolutePath.length());
        } else {
            String absolutePath2 = fileB.getAbsolutePath();
            if (str.startsWith(absolutePath2)) {
                e("files");
                strSubstring = str.substring(absolutePath2.length());
            } else {
                String absolutePath3 = context.getCacheDir().getAbsolutePath();
                if (str.startsWith(absolutePath3)) {
                    e("cache");
                    strSubstring = str.substring(absolutePath3.length());
                } else {
                    File externalFilesDir = context.getExternalFilesDir(null);
                    if (externalFilesDir != null) {
                        String absolutePath4 = externalFilesDir.getAbsolutePath();
                        if (str.startsWith(absolutePath4)) {
                            e("external");
                            strSubstring = str.substring(absolutePath4.length());
                        } else {
                            File fileA = ecez.a(context);
                            String absolutePath5 = new File(fileA, "files").getAbsolutePath();
                            if (str.startsWith(absolutePath5)) {
                                e("directboot-files");
                                strSubstring = str.substring(absolutePath5.length());
                            } else {
                                String absolutePath6 = new File(fileA, "cache").getAbsolutePath();
                                if (!str.startsWith(absolutePath6)) {
                                    throw new IllegalArgumentException("Path must be in app-private files dir or external files dir: ".concat(String.valueOf(str)));
                                }
                                e("directboot-cache");
                                strSubstring = str.substring(absolutePath6.length());
                            }
                        }
                    }
                }
            }
        }
        List listAsList = Arrays.asList(strSubstring.split(File.separator));
        ecgq.a(listAsList.size() >= 3, "Path must be in module and account subdirectories: %s", str);
        f((String) listAsList.get(1));
        String str2 = (String) listAsList.get(2);
        if (!"managed".equals(this.d) || ecew.d(str2)) {
            c(ecew.a(str2));
            g(strSubstring.substring(this.e.length() + str2.length() + 2));
            return;
        }
        try {
            Integer.parseInt(str2);
            ecgq.a(false, "AccountManager cannot be null", new Object[0]);
            try {
                throw null;
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new IllegalArgumentException(new ecge(e));
            } catch (ExecutionException e2) {
                throw new IllegalArgumentException(new ecge(e2.getCause()));
            }
        } catch (NumberFormatException e3) {
            throw new IllegalArgumentException(e3);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c(Account account) {
        ecew.b(account);
        this.f = account;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d() {
        e("directboot-files");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(String str) {
        Set set = ecfb.d;
        ecgq.a(set.contains(str), "The only supported locations are %s: %s", set, str);
        this.d = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(String str) {
        ecgq.a(ecfb.a.matcher(str).matches(), "Module must match [a-z]+(_[a-z]+)*: %s", str);
        ecgq.a(!ecfb.c.contains(str), "Module name is reserved and cannot be used: %s", str);
        this.e = str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void g(String str) {
        if (str.startsWith("/")) {
            str = str.substring(1);
        }
        Pattern pattern = ecfb.a;
        this.g = str;
    }
}
