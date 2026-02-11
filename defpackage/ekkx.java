package defpackage;

import java.lang.ref.ReferenceQueue;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class ekkx extends ekkn {
    public final ReferenceQueue g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ekkx(eklm eklmVar, int i) {
        super(eklmVar, i);
        this.g = new ReferenceQueue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekkn
    public final void g() {
        n(this.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekkn
    public final void h() {
        f(this.g);
    }
}
