package androidx.compose.ui.layout;

import defpackage.fdbq;
import defpackage.icr;
import defpackage.iwb;
import defpackage.jdy;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class LayoutIdElement extends jdy<iwb> {
    private final Object a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public LayoutIdElement(Object obj) {
        this.a = obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jdy
    public final /* bridge */ /* synthetic */ icr d() {
        return new iwb(this.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.jdy
    public final /* bridge */ /* synthetic */ void e(icr icrVar) {
        ((iwb) icrVar).a = this.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LayoutIdElement) && fdbq.f(this.a, ((LayoutIdElement) obj).a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final int hashCode() {
        return this.a.hashCode();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        return "LayoutIdElement(layoutId=" + this.a + ')';
    }
}
