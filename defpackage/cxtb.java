package defpackage;

import com.google.android.apps.messaging.ui.debug.DebugPrefsActivity;

/* compiled from: PG */
/* loaded from: classes3.dex */
public abstract class cxtb extends cukc {
    private boolean n = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cxtb() {
        x(new cxta(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cukp
    protected final void B() {
        if (this.n) {
            return;
        }
        this.n = true;
        DebugPrefsActivity debugPrefsActivity = (DebugPrefsActivity) this;
        ahhk ahhkVar = (ahhk) bb();
        ahkn ahknVar = ahhkVar.b;
        debugPrefsActivity.s = (cogw) ahknVar.cD.b();
        debugPrefsActivity.t = (cukm) ahhkVar.f.b();
        debugPrefsActivity.u = ahhkVar.h;
        debugPrefsActivity.v = (baci) ahknVar.dg.b();
        debugPrefsActivity.w = (cpch) ahknVar.a.qj.b();
        debugPrefsActivity.x = ahhkVar.i;
    }
}
