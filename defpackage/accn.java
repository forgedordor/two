package defpackage;

import com.google.android.apps.messaging.gaia.signoutaccount.SignOutAccountActivity;

/* compiled from: PG */
/* loaded from: classes2.dex */
public class accn extends cukn {
    private boolean n = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public accn() {
        x(new accm(this));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cukt, defpackage.cukr, defpackage.cukp
    protected final void B() {
        if (this.n) {
            return;
        }
        this.n = true;
        SignOutAccountActivity signOutAccountActivity = (SignOutAccountActivity) this;
        ahhk ahhkVar = (ahhk) bb();
        ahkn ahknVar = ahhkVar.b;
        signOutAccountActivity.s = (cogw) ahknVar.cD.b();
        signOutAccountActivity.t = (cukm) ahhkVar.f.b();
        signOutAccountActivity.u = ahhkVar.h;
        signOutAccountActivity.v = (baci) ahknVar.dg.b();
        ahnh ahnhVar = ahknVar.a;
        signOutAccountActivity.w = (cpch) ahnhVar.qj.b();
        signOutAccountActivity.x = ahhkVar.i;
        signOutAccountActivity.A = ahnhVar.Wy;
        signOutAccountActivity.B = ahnhVar.wF;
        signOutAccountActivity.C = ahknVar.da;
        signOutAccountActivity.D = ahhkVar.k;
        signOutAccountActivity.E = (eigp) ahknVar.aI.b();
        signOutAccountActivity.F = ahhkVar.f;
        signOutAccountActivity.G = ahknVar.b.mW;
        signOutAccountActivity.I = ahhkVar.c.bu;
        signOutAccountActivity.J = ahnhVar.adO;
        signOutAccountActivity.K = (eg) ahhkVar.g.b();
    }
}
