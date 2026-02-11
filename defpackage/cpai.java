package defpackage;

import com.google.android.apps.messaging.shared.ui.AsyncImageView;
import java.lang.ref.WeakReference;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cpai implements bxgq {
    private WeakReference a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cpai(AsyncImageView asyncImageView) {
        this.a = new WeakReference(asyncImageView);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final AsyncImageView d() {
        WeakReference weakReference = this.a;
        if (weakReference == null) {
            return null;
        }
        return (AsyncImageView) weakReference.get();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void c() {
        this.a = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgq
    public final void fU(bxgk bxgkVar) {
        AsyncImageView asyncImageViewD = d();
        if (asyncImageViewD == null) {
            return;
        }
        asyncImageViewD.e();
        asyncImageViewD.f();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bxgq
    public final /* bridge */ /* synthetic */ void fV(bxgk bxgkVar, bxgz bxgzVar, boolean z) {
        bxgh bxghVar = (bxgh) bxgzVar;
        AsyncImageView asyncImageViewD = d();
        if (asyncImageViewD == null || asyncImageViewD.b == bxghVar) {
            return;
        }
        asyncImageViewD.c(bxghVar, z);
    }
}
