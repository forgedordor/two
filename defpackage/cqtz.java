package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class cqtz implements cquc {
    private final List a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cqtz(List list) {
        this.a = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cquc
    public final void a() {
        Iterator it = this.a.iterator();
        while (it.hasNext()) {
            ((cquc) it.next()).a();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cquc, java.io.Closeable, java.lang.AutoCloseable
    public final /* synthetic */ void close() {
        cqub.a(this);
    }
}
