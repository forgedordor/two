package defpackage;

import java.nio.ByteBuffer;
import org.chromium.net.UploadDataProvider;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgaj {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static UploadDataProvider a(byte[] bArr, int i, int i2) {
        return new fgag(ByteBuffer.wrap(bArr, i, i2).slice());
    }
}
