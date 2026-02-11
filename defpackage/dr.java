package defpackage;

import android.view.View;

/* compiled from: PG */
/* loaded from: classes.dex */
final class dr extends ek {
    final /* synthetic */ ea a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dr(ea eaVar) {
        this.a = eaVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ek
    public final View a(int i) {
        ea eaVar = this.a;
        View view = eaVar.Q;
        if (view != null) {
            return view.findViewById(i);
        }
        throw new IllegalStateException(a.h(eaVar, "Fragment ", " does not have a view"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ek
    public final boolean b() {
        return this.a.Q != null;
    }
}
