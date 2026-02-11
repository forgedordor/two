package defpackage;

import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class eieb extends PhantomReference {
    final eiea a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eieb(Object obj, ReferenceQueue referenceQueue) {
        super(obj, referenceQueue);
        this.a = new eiea(this);
    }
}
