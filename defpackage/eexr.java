package defpackage;

import com.google.android.odml.image.ImageProperties;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class eexr extends ImageProperties.Builder {
    private int a;
    private int b;
    private byte c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ImageProperties build() {
        if (this.c == 3) {
            return new eext(this.a, this.b);
        }
        StringBuilder sb = new StringBuilder();
        if ((this.c & 1) == 0) {
            sb.append(" imageFormat");
        }
        if ((this.c & 2) == 0) {
            sb.append(" storageType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ImageProperties.Builder setImageFormat(int i) {
        this.a = i;
        this.c = (byte) (this.c | 1);
        return this;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    final ImageProperties.Builder setStorageType(int i) {
        this.b = i;
        this.c = (byte) (this.c | 2);
        return this;
    }
}
