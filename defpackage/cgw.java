package defpackage;

import android.media.MediaCodec;
import android.util.LruCache;
import java.io.IOException;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class cgw {
    public static final LruCache a = new LruCache(10);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static MediaCodec a(String str) throws cgm {
        try {
            return MediaCodec.createEncoderByType(str);
        } catch (IOException | IllegalArgumentException e) {
            throw new cgm(e);
        }
    }
}
