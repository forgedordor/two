package defpackage;

import android.view.View;
import androidx.compose.ui.platform.AndroidComposeView;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class jhe extends lcl {
    final /* synthetic */ AndroidComposeView a;
    final /* synthetic */ jcr b;
    final /* synthetic */ AndroidComposeView c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public jhe(AndroidComposeView androidComposeView, jcr jcrVar, AndroidComposeView androidComposeView2) {
        this.a = androidComposeView;
        this.b = jcrVar;
        this.c = androidComposeView2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0043  */
    @Override // defpackage.lcl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(View view, lhg lhgVar) {
        super.c(view, lhgVar);
        AndroidComposeView androidComposeView = this.a;
        jir jirVar = androidComposeView.r;
        if (jirVar.D()) {
            lhgVar.X(false);
        }
        jcr jcrVar = this.b;
        jcr jcrVarS = jcrVar.s();
        while (true) {
            if (jcrVarS == null) {
                jcrVarS = null;
                break;
            } else if (jcrVarS.v.j(8)) {
                break;
            } else {
                jcrVarS = jcrVarS.s();
            }
        }
        Integer numValueOf = jcrVarS != null ? Integer.valueOf(jcrVarS.c) : null;
        if (numValueOf != null) {
            if (numValueOf.intValue() == androidComposeView.q.a().e) {
                numValueOf = -1;
            }
        }
        AndroidComposeView androidComposeView2 = this.c;
        lhgVar.L(androidComposeView2, numValueOf.intValue());
        int i = jcrVar.c;
        int iB = jirVar.w.b(i);
        if (iB != -1) {
            View viewA = joh.a(androidComposeView.F(), iB);
            if (viewA != null) {
                lhgVar.V(viewA);
            } else {
                lhgVar.W(androidComposeView2, iB);
            }
            androidComposeView.G(i, lhgVar.a, jirVar.y);
        }
        int iB2 = jirVar.x.b(i);
        if (iB2 != -1) {
            View viewA2 = joh.a(androidComposeView.F(), iB2);
            if (viewA2 != null) {
                lhgVar.U(viewA2);
            } else {
                lhgVar.a.setTraversalAfter(androidComposeView2, iB2);
            }
            androidComposeView.G(i, lhgVar.a, jirVar.z);
        }
    }
}
