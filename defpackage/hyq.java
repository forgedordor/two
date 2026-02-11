package defpackage;

import android.os.Bundle;
import java.util.Arrays;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class hyq implements hyk, pjb {
    public final pja a;
    private final /* synthetic */ hyk b;
    private final lvn c;
    private final pix d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public hyq(hyk hykVar) {
        this.b = hykVar;
        pja pjaVarA = piz.a(this);
        this.a = pjaVarA;
        this.c = new lvn(this);
        this.d = pjaVarA.a;
        Object objA = a("androidx.savedstate.SavedStateRegistry");
        pjaVarA.b(objA instanceof Bundle ? (Bundle) objA : null);
        e("androidx.savedstate.SavedStateRegistry", new fdae() { // from class: hyp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                Bundle bundleA = lab.a((fcti[]) Arrays.copyOf(new fcti[0], 0));
                this.a.a.c(bundleA);
                if (bundleA.isEmpty()) {
                    return null;
                }
                return bundleA;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lvj
    public final /* synthetic */ lvc P() {
        return this.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.pjb
    public final pix U() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hyk
    public final Object a(String str) {
        return this.b.a(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hyk
    public final Map b() {
        return this.b.b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hyk
    public final boolean d(Object obj) {
        return this.b.d(obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.hyk
    public final hyl e(String str, fdae fdaeVar) {
        return this.b.e(str, fdaeVar);
    }
}
