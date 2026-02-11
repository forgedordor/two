package defpackage;

import android.webkit.MimeTypeMap;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bwvy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(etyb etybVar) {
        char c;
        int iB = etxz.b(etybVar.e);
        if (iB == 0) {
            iB = 1;
        }
        int i = iB - 2;
        if (i == 2) {
            return "image/png";
        }
        if (i == 3) {
            return "image/gif";
        }
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(etybVar.c);
        int iHashCode = fileExtensionFromUrl.hashCode();
        if (iHashCode != 102340) {
            c = (iHashCode == 111145 && fileExtensionFromUrl.equals("png")) ? (char) 0 : (char) 65535;
        } else if (fileExtensionFromUrl.equals("gif")) {
            c = 1;
        }
        return c != 0 ? c != 1 ? "image/*" : "image/gif" : "image/png";
    }
}
