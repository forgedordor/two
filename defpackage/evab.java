package defpackage;

import com.google.mediapipe.framework.ProtoUtil;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class evab implements AutoCloseable {
    public static final /* synthetic */ int d = 0;
    public final euzo a;
    public final String b = "image_in";
    public final String c = "norm_rect_in";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    static {
        ProtoUtil.b(euwx.class, "mediapipe.NormalizedRect");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public evab(euzo euzoVar) {
        this.a = euzoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }
}
