package defpackage;

import com.google.android.apps.messaging.shared.ui.AsyncImageView;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cpah implements Runnable {
    final /* synthetic */ AsyncImageView a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cpah(AsyncImageView asyncImageView) {
        this.a = asyncImageView;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        AsyncImageView asyncImageView = this.a;
        babw babwVar = asyncImageView.a;
        if (babwVar.g()) {
            asyncImageView.c = (bxgf) ((bxfw) babwVar.a()).d();
        }
        asyncImageView.e();
        asyncImageView.b();
        cpai cpaiVar = asyncImageView.d;
        if (cpaiVar != null) {
            cpaiVar.c();
            asyncImageView.d = null;
        }
    }
}
