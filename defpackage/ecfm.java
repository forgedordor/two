package defpackage;

import android.net.Uri;
import java.io.File;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ecfm {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final File a(Uri uri, ecfc ecfcVar) throws ecge {
        char c;
        String scheme = uri.getScheme();
        int iHashCode = scheme.hashCode();
        if (iHashCode != -861391249) {
            c = (iHashCode == 3143036 && scheme.equals("file")) ? (char) 1 : (char) 65535;
        } else if (scheme.equals("android")) {
            c = 0;
        }
        if (c == 0) {
            return ecfcVar.a(uri);
        }
        if (c == 1) {
            return ecfl.a(uri);
        }
        throw new ecge("Couldn't convert URI to path: ".concat(String.valueOf(String.valueOf(uri))));
    }
}
