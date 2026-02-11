package defpackage;

import android.window.BackEvent;
import android.window.OnBackAnimationCallback;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eemw implements OnBackAnimationCallback {
    final /* synthetic */ eemt a;
    final /* synthetic */ eemx b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eemw(eemx eemxVar, eemt eemtVar) {
        this.a = eemtVar;
        this.b = eemxVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void onBackCancelled() {
        if (this.b.d()) {
            this.a.x();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void onBackInvoked() {
        this.a.z();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void onBackProgressed(BackEvent backEvent) {
        if (this.b.d()) {
            this.a.I(new aao(backEvent));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void onBackStarted(BackEvent backEvent) {
        if (this.b.d()) {
            this.a.G(new aao(backEvent));
        }
    }
}
