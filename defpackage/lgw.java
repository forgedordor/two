package defpackage;

import android.view.Window;
import com.android.vcard.VCardConfig;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lgw extends lgv {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lgw(Window window, leb lebVar) {
        super(window, lebVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lha
    public final void i(boolean z) {
        if (!z) {
            b(16);
            return;
        }
        c(VCardConfig.FLAG_CONVERT_PHONETIC_NAME_STRINGS);
        d();
        a(16);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lha
    public final boolean j() {
        return (this.a.getDecorView().getSystemUiVisibility() & 16) != 0;
    }
}
