package defpackage;

import java.nio.charset.StandardCharsets;
import java.util.Collections;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvhz {
    public static final String[] a = {"http://", "https://", "rtsp://"};

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static ekgb a(byte[] bArr) {
        int length = bArr.length;
        return ekgb.n(length == 0 ? Collections.EMPTY_LIST : new eoms(bArr, 0, length));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static byte[] b(String str) {
        return str.getBytes(StandardCharsets.UTF_8);
    }
}
