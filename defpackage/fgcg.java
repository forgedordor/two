package defpackage;

import org.chromium.net.CronetException;
import org.chromium.net.impl.CronetBidirectionalStream;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgcg implements Runnable {
    final /* synthetic */ CronetException a;
    final /* synthetic */ CronetBidirectionalStream b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgcg(CronetBidirectionalStream cronetBidirectionalStream, CronetException cronetException) {
        this.a = cronetException;
        this.b = cronetBidirectionalStream;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        this.b.b(this.a);
    }
}
