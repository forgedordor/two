package defpackage;

import android.os.Bundle;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eeyl extends eeyk {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eeyl(eeyn eeynVar, defr defrVar) {
        super(eeynVar, new eeza("OnCompleteUpdateCallback"), defrVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.eeyk, com.google.android.play.core.appupdate.protocol.IAppUpdateServiceCallback
    public final void onCompleteUpdate(Bundle bundle) {
        super.onCompleteUpdate(bundle);
        if (eeyn.a(bundle) != 0) {
            this.b.c(new eeyv(eeyn.a(bundle)));
        } else {
            this.b.d(null);
        }
    }
}
