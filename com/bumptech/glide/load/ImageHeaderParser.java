package com.bumptech.glide.load;

import defpackage.rig;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: PG */
/* loaded from: classes.dex */
public interface ImageHeaderParser {

    /* compiled from: PG */
    public enum ImageType {
        GIF(true),
        JPEG(false),
        RAW(false),
        PNG_A(true),
        PNG(false),
        WEBP_A(true),
        WEBP(false),
        ANIMATED_WEBP(true),
        AVIF(true),
        ANIMATED_AVIF(true),
        UNKNOWN(false);

        private final boolean a;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        ImageType(boolean z) {
            this.a = z;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean hasAlpha() {
            return this.a;
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public boolean isWebp() {
            int iOrdinal = ordinal();
            return iOrdinal == 5 || iOrdinal == 6 || iOrdinal == 7;
        }
    }

    int a(InputStream inputStream, rig rigVar);

    int b(ByteBuffer byteBuffer, rig rigVar);

    ImageType c(InputStream inputStream);

    ImageType d(ByteBuffer byteBuffer);

    boolean e(InputStream inputStream, rig rigVar);

    boolean f(ByteBuffer byteBuffer, rig rigVar);
}
