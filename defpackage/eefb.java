package defpackage;

import android.app.Dialog;
import android.os.Bundle;

/* compiled from: PG */
/* loaded from: classes5.dex */
public class eefb extends kc {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.kc, defpackage.dn
    public Dialog gK(Bundle bundle) {
        return new eefa(z(), this.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dn
    public void hh() {
        Dialog dialog = this.d;
        if (dialog instanceof eefa) {
            boolean z = ((eefa) dialog).a().u;
        }
        super.hh();
    }
}
