package defpackage;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecfc {
    private final Context a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ecfc(Context context) {
        this.a = context;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final File a(Uri uri) throws ecge {
        char c;
        File filesDir;
        if (!uri.getScheme().equals("android")) {
            throw new ecge("Scheme must be 'android'");
        }
        if (uri.getPathSegments().isEmpty()) {
            throw new ecge(String.format("Path must start with a valid logical location: %s", uri));
        }
        if (!TextUtils.isEmpty(uri.getQuery())) {
            throw new ecge("Did not expect uri to have query");
        }
        ArrayList arrayList = new ArrayList(uri.getPathSegments());
        String str = (String) arrayList.get(0);
        switch (str.hashCode()) {
            case -1820761141:
                if (!str.equals("external")) {
                    c = 65535;
                    break;
                } else {
                    c = 5;
                    break;
                }
            case 94416770:
                if (str.equals("cache")) {
                    c = 3;
                    break;
                }
                break;
            case 97434231:
                if (str.equals("files")) {
                    c = 2;
                    break;
                }
                break;
            case 835260319:
                if (str.equals("managed")) {
                    c = 4;
                    break;
                }
                break;
            case 988548496:
                if (str.equals("directboot-cache")) {
                    c = 1;
                    break;
                }
                break;
            case 991565957:
                if (str.equals("directboot-files")) {
                    c = 0;
                    break;
                }
                break;
        }
        if (c == 0) {
            filesDir = this.a.createDeviceProtectedStorageContext().getFilesDir();
        } else if (c == 1) {
            filesDir = this.a.createDeviceProtectedStorageContext().getCacheDir();
        } else if (c == 2) {
            filesDir = ecez.b(this.a);
        } else if (c == 3) {
            filesDir = this.a.getCacheDir();
        } else if (c == 4) {
            File file = new File(ecez.b(this.a), "managed");
            if (arrayList.size() >= 3) {
                try {
                    if (!ecew.c(ecew.a((String) arrayList.get(2)))) {
                        throw new ecge("AccountManager cannot be null");
                    }
                } catch (IllegalArgumentException e) {
                    throw new ecge(e);
                }
            }
            filesDir = file;
        } else {
            if (c != 5) {
                throw new ecge(String.format("Path must start with a valid logical location: %s", uri));
            }
            filesDir = this.a.getExternalFilesDir(null);
        }
        return new File(filesDir, TextUtils.join(File.separator, arrayList.subList(1, arrayList.size())));
    }
}
