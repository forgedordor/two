package defpackage;

import java.nio.ByteBuffer;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class eydp extends UploadDataProvider {
    public eydo b;
    public final long c;
    private final ExecutorService f;
    private final eycb g;
    private final diep h;
    private final boolean j;
    private long l;
    public int d = 0;
    public int e = 0;
    private int k = 0;
    public final AtomicLong a = new AtomicLong(0);
    private final byte[] i = new byte[65536];

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public eydp(ExecutorService executorService, eycb eycbVar, diep diepVar) {
        this.f = executorService;
        this.g = eycbVar;
        this.h = diepVar;
        this.l = diepVar.a();
        boolean z = eycbVar.e() == -1;
        this.j = z;
        this.c = z ? 0L : eycbVar.e() - eycbVar.d();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.net.UploadDataProvider
    public final long getLength() {
        if (this.j) {
            return -1L;
        }
        eycb eycbVar = this.g;
        return Math.min(eycbVar.e() - eycbVar.d(), (eycbVar.b() + eycbVar.c()) - eycbVar.d());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    @Override // org.chromium.net.UploadDataProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void read(UploadDataSink uploadDataSink, ByteBuffer byteBuffer) {
        eydo eydoVar;
        int iMin = Math.min(65536, byteBuffer.capacity());
        eycb eycbVar = this.g;
        byte[] bArr = this.i;
        boolean z = false;
        int iA = eycbVar.a(bArr, 0, iMin);
        if (iA > 0) {
            byteBuffer.put(bArr, 0, iA);
            int i = this.k + iA;
            this.k = i;
            if (i >= this.d) {
                if (this.e > 0) {
                    long jA = this.h.a();
                    if (jA - this.l >= this.e) {
                        this.l = jA;
                        this.a.getAndAdd(this.k);
                        eydoVar = this.b;
                        if (eydoVar != null) {
                            this.f.execute(eydoVar);
                        }
                        this.k = 0;
                    }
                } else {
                    this.a.getAndAdd(this.k);
                    eydoVar = this.b;
                    if (eydoVar != null) {
                    }
                    this.k = 0;
                }
            }
        }
        if (this.j && !eycbVar.i()) {
            z = true;
        }
        uploadDataSink.onReadSucceeded(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // org.chromium.net.UploadDataProvider
    public final void rewind(UploadDataSink uploadDataSink) {
        this.g.h();
        uploadDataSink.onRewindSucceeded();
    }
}
