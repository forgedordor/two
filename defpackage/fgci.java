package defpackage;

import java.nio.ByteBuffer;
import org.chromium.net.impl.CronetBidirectionalStream;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class fgci implements Runnable {
    final /* synthetic */ CronetBidirectionalStream a;
    private ByteBuffer b;
    private final boolean c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public fgci(CronetBidirectionalStream cronetBidirectionalStream, ByteBuffer byteBuffer, boolean z) {
        this.a = cronetBidirectionalStream;
        this.b = byteBuffer;
        this.c = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // java.lang.Runnable
    public final void run() {
        try {
            ByteBuffer byteBuffer = this.b;
            this.b = null;
            CronetBidirectionalStream cronetBidirectionalStream = this.a;
            synchronized (cronetBidirectionalStream.l) {
                if (cronetBidirectionalStream.g()) {
                    return;
                }
                boolean z = false;
                if (this.c) {
                    cronetBidirectionalStream.r = 10;
                    if (cronetBidirectionalStream.q == 4) {
                        z = true;
                    }
                }
                CronetBidirectionalStream cronetBidirectionalStream2 = this.a;
                cronetBidirectionalStream2.b.onWriteCompleted(cronetBidirectionalStream2, cronetBidirectionalStream2.s, byteBuffer, this.c);
                if (z) {
                    cronetBidirectionalStream2.c();
                }
            }
        } catch (Exception e) {
            this.a.e(e);
        }
    }
}
