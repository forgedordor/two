package defpackage;

import android.view.ViewGroup;

/* compiled from: PG */
/* loaded from: classes.dex */
final class plu extends pmy {
    boolean a = false;
    final ViewGroup b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public plu(ViewGroup viewGroup) {
        this.b = viewGroup;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmy, defpackage.pmq
    public final void a(pmx pmxVar) {
        pnk.a(this.b, false);
        this.a = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmy, defpackage.pmq
    public final void b(pmx pmxVar) {
        if (!this.a) {
            pnk.a(this.b, false);
        }
        pmxVar.I(this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmy, defpackage.pmq
    public final void c() {
        pnk.a(this.b, false);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pmy, defpackage.pmq
    public final void d() {
        pnk.a(this.b, true);
    }
}
