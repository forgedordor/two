package defpackage;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaExtractor;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class svy {
    public final Context a;
    public final fcyh b;
    public MediaExtractor c;
    public MediaCodec d;
    public final elee e;
    private final eygg f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public svy(Context context, fcyh fcyhVar, eygg eyggVar) {
        context.getClass();
        fcyhVar.getClass();
        eyggVar.getClass();
        this.a = context;
        this.b = fcyhVar;
        this.f = eyggVar;
        this.e = new elee();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v11, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:23:0x0052 -> B:36:0x0096). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x007c -> B:32:0x0081). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(MediaCodec.BufferInfo bufferInfo, FileChannel fileChannel, fcxy fcxyVar) throws Throwable {
        svv svvVar;
        MediaCodec mediaCodec;
        int iDequeueOutputBuffer;
        if (fcxyVar instanceof svv) {
            svvVar = (svv) fcxyVar;
            int i = svvVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                svvVar.f = i - Integer.MIN_VALUE;
            } else {
                svvVar = new svv(this, fcxyVar);
            }
        }
        Object obj = svvVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = svvVar.f;
        if (i2 == 0) {
            fctl.b(obj);
            mediaCodec = this.d;
            if (mediaCodec == null) {
            }
            iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer < 0) {
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = svvVar.c;
            Object obj2 = svvVar.b;
            Object obj3 = svvVar.a;
            MediaCodec.BufferInfo bufferInfo2 = svvVar.g;
            fctl.b(obj);
            FileChannel fileChannel2 = obj3;
            fileChannel2.write((ByteBuffer) obj2);
            iDequeueOutputBuffer = i3;
            fileChannel = fileChannel2;
            bufferInfo = bufferInfo2;
            MediaCodec mediaCodec2 = this.d;
            if (mediaCodec2 == null) {
                fdbq.c("mediaCodec");
                mediaCodec2 = null;
            }
            mediaCodec2.releaseOutputBuffer(iDequeueOutputBuffer, false);
            mediaCodec = this.d;
            if (mediaCodec == null) {
                fdbq.c("mediaCodec");
                mediaCodec = null;
            }
            iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
            if (iDequeueOutputBuffer < 0) {
                if (bufferInfo.size > 0) {
                    MediaCodec mediaCodec3 = this.d;
                    if (mediaCodec3 == null) {
                        fdbq.c("mediaCodec");
                        mediaCodec3 = null;
                    }
                    ByteBuffer outputBuffer = mediaCodec3.getOutputBuffer(iDequeueOutputBuffer);
                    if (outputBuffer == null) {
                        throw new IllegalStateException("Output buffer should have been dequeued");
                    }
                    avbh avbhVar = (avbh) this.f.b();
                    int i4 = bufferInfo.size;
                    svvVar.g = bufferInfo;
                    svvVar.a = fileChannel;
                    svvVar.b = outputBuffer;
                    svvVar.c = iDequeueOutputBuffer;
                    svvVar.f = 1;
                    if (avbhVar.a(i4, svvVar) == fcylVar) {
                        return fcylVar;
                    }
                    fileChannel2 = fileChannel;
                    obj2 = outputBuffer;
                    bufferInfo2 = bufferInfo;
                    i3 = iDequeueOutputBuffer;
                    fileChannel2.write((ByteBuffer) obj2);
                    iDequeueOutputBuffer = i3;
                    fileChannel = fileChannel2;
                    bufferInfo = bufferInfo2;
                }
                MediaCodec mediaCodec22 = this.d;
                if (mediaCodec22 == null) {
                }
                mediaCodec22.releaseOutputBuffer(iDequeueOutputBuffer, false);
                mediaCodec = this.d;
                if (mediaCodec == null) {
                }
                iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
                if (iDequeueOutputBuffer < 0) {
                    return fctx.a;
                }
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        MediaCodec mediaCodec = this.d;
        if (mediaCodec != null) {
            mediaCodec.stop();
            MediaCodec mediaCodec2 = this.d;
            if (mediaCodec2 == null) {
                fdbq.c("mediaCodec");
                mediaCodec2 = null;
            }
            mediaCodec2.release();
        }
        MediaExtractor mediaExtractor = this.c;
        if (mediaExtractor != null) {
            mediaExtractor.release();
        }
        this.e.close();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean c() {
        return (this.c == null || this.d == null) ? false : true;
    }
}
