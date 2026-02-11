package defpackage;

import android.view.Window;
import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes.dex */
class lgv extends lgu {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lgv(Window window, leb lebVar) {
        super(window, lebVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lha
    public final void g(boolean z) {
        if (!z) {
            b(8192);
            return;
        }
        c(VCardConfig.FLAG_APPEND_TYPE_PARAM);
        d();
        a(8192);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lha
    public final boolean h() {
        return (this.a.getDecorView().getSystemUiVisibility() & 8192) != 0;
    }
}
