package defpackage;

import android.media.MediaCodec;
import android.util.Log;
import java.nio.ByteBuffer;

/* compiled from: PG */
/* loaded from: classes5.dex */
class euxz {
    public static final String a = "euxz";
    protected final long b;
    protected final long c;
    protected final long d;
    protected final euxy f;
    protected MediaCodec g;
    protected int h;
    protected MediaCodec.BufferInfo i;
    boolean m;
    private int n;
    protected long e = 0;
    protected boolean j = false;
    protected boolean k = false;
    protected boolean l = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    protected euxz(euxy euxyVar, long j, long j2, long j3) {
        this.f = euxyVar;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        int iAddTrack = this.f.d.addTrack(this.g.getOutputFormat());
        this.h = iAddTrack;
        Log.d(a, a.g(iAddTrack, "Added track to muxer: "));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void c() {
        ejwl.a(this.j);
        ejwl.a(!this.l);
        try {
            int iDequeueInputBuffer = this.g.dequeueInputBuffer(this.b);
            if (iDequeueInputBuffer == -1) {
                return;
            }
            this.g.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
            this.l = true;
        } catch (IllegalStateException e) {
            Log.e(a, "Failed to signal end of stream: ".concat(String.valueOf(e.toString())));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public void d() {
        try {
            if (this.g != null) {
                String str = a;
                Log.i(str, "Encoder is not null");
                if (!this.l) {
                    c();
                }
                int i = 0;
                while (true) {
                    if (!this.k) {
                        if (i >= 200) {
                            Log.e(str, "Never received BUFFER_FLAG_END_OF_STREAM flag.");
                            break;
                        } else {
                            e();
                            i++;
                        }
                    } else {
                        break;
                    }
                }
                this.g.flush();
                this.g.stop();
                this.g.release();
                Log.i(str, "Done encoding");
            }
        } catch (IllegalStateException e) {
            Log.e(a, "Encoder/muxer was in an illegal state:".concat(String.valueOf(e.getMessage())));
        }
        this.g = null;
        this.j = false;
        this.k = false;
        this.l = false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0027, code lost:
    
        if (r1 >= 0) goto L18;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final boolean e() {
        int iDequeueOutputBuffer = this.n;
        if (!this.m) {
            try {
                iDequeueOutputBuffer = this.g.dequeueOutputBuffer(this.i, this.c);
                if (iDequeueOutputBuffer != -1) {
                    if (iDequeueOutputBuffer == -2) {
                        Log.d(a, "Received INFO_OUTPUT_FORMAT_CHANGED");
                        this.f.a(this);
                        return false;
                    }
                }
                return false;
            } catch (IllegalStateException e) {
                Log.e(a, "Encoder in invalid state:".concat(String.valueOf(e.getMessage())));
                return false;
            }
        }
        euxy euxyVar = this.f;
        if (!euxyVar.e) {
            Log.i(a, "Track " + this.h + " waiting for muxer to start");
            this.n = iDequeueOutputBuffer;
            this.m = true;
            return false;
        }
        this.m = false;
        try {
            ByteBuffer outputBuffer = this.g.getOutputBuffer(iDequeueOutputBuffer);
            if (outputBuffer == null) {
                Log.i(a, "Received null buffer");
            } else {
                if ((this.i.flags & 2) != 0) {
                    Log.i(a, "Buffer flag codec config");
                    this.i.size = 0;
                }
                if ((this.i.flags & 4) != 0) {
                    Log.i(a, "End of stream");
                    this.k = true;
                }
                if (this.i.size != 0) {
                    long j = this.i.presentationTimeUs;
                    long j2 = this.e;
                    if (j < j2) {
                        this.i.presentationTimeUs = j2 + this.d;
                    }
                    long j3 = this.i.presentationTimeUs;
                    this.e = j3;
                    Log.d(a, "Track: " + this.h + " Encode() timestamp: " + j3);
                    outputBuffer.position(this.i.offset);
                    outputBuffer.limit(this.i.offset + this.i.size);
                    euxyVar.d.writeSampleData(this.h, outputBuffer, this.i);
                    return true;
                }
                Log.d(a, "Empty buffer");
            }
            return false;
        } finally {
            this.g.releaseOutputBuffer(iDequeueOutputBuffer, false);
        }
    }
}
