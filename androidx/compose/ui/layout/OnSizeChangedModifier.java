package androidx.compose.ui.layout;

import defpackage.fdap;
import defpackage.icr;
import defpackage.iyf;
import defpackage.jdy;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class OnSizeChangedModifier extends jdy<iyf> {
    private final fdap a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public OnSizeChangedModifier(fdap fdapVar) {
        this.a = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jdy
    public final /* bridge */ /* synthetic */ icr d() {
        return new iyf(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jdy
    public final /* bridge */ /* synthetic */ void e(icr icrVar) {
        iyf iyfVar = (iyf) icrVar;
        iyfVar.a = this.a;
        iyfVar.b = -9223372034707292160L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OnSizeChangedModifier) && this.a == ((OnSizeChangedModifier) obj).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }
}
