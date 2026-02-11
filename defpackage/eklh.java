package defpackage;

import java.lang.ref.ReferenceQueue;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eklh extends ekkn {
    public final ReferenceQueue g;
    public final ReferenceQueue h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eklh(eklm eklmVar, int i) {
        super(eklmVar, i);
        this.g = new ReferenceQueue();
        this.h = new ReferenceQueue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekkn
    public final void g() {
        n(this.g);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ekkn
    public final void h() {
        e(this.g);
        f(this.h);
    }
}
