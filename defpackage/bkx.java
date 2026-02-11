package defpackage;

import android.util.Size;
import android.view.Surface;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class bkx extends bjz {
    private final Surface a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bkx(Surface surface) {
        super(bjz.b, 0);
        this.a = surface;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bjz
    public final ListenableFuture a() {
        return bqk.b(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public bkx(Surface surface, Size size, int i) {
        super(size, i);
        this.a = surface;
    }
}
