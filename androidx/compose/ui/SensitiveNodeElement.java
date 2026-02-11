package androidx.compose.ui;

import defpackage.icr;
import defpackage.icw;
import defpackage.jbg;
import defpackage.jdy;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class SensitiveNodeElement extends jdy<icw> {
    private final boolean a = true;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jdy
    public final /* synthetic */ icr d() {
        return new icw();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jdy
    public final /* bridge */ /* synthetic */ void e(icr icrVar) {
        icw icwVar = (icw) icrVar;
        icwVar.b = true;
        if (icwVar.a) {
            return;
        }
        jbg.f(icwVar).p();
        icwVar.a = true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SensitiveNodeElement)) {
            return false;
        }
        boolean z = ((SensitiveNodeElement) obj).a;
        return true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return 1231;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "SensitiveNodeElement(isContentSensitive=true)";
    }
}
