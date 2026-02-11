package defpackage;

import android.view.Window;
import android.view.WindowInsetsController;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lgz extends lgy {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lgz(Window window, lhb lhbVar, leb lebVar) {
        super(window, lebVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lgx, defpackage.lha
    public final boolean h() {
        return (this.a.getSystemBarsAppearance() & 8) != 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lgx, defpackage.lha
    public final boolean j() {
        return (this.a.getSystemBarsAppearance() & 16) != 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public lgz(WindowInsetsController windowInsetsController, leb lebVar) {
        super(windowInsetsController);
    }
}
