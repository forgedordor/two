package defpackage;

import android.content.res.AssetFileDescriptor;
import android.media.MediaCodec;
import android.media.MediaMuxer;
import java.nio.ByteBuffer;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dlxe extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ dlxf c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dlxe(dlxf dlxfVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = dlxfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dlxe) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d9  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objC;
        Object obj2;
        MediaCodec mediaCodec;
        ByteBuffer byteBuffer;
        MediaMuxer mediaMuxer;
        MediaCodec mediaCodec2;
        fcyl fcylVar = fcyl.a;
        if (this.b != 0) {
            obj2 = this.a;
            fctl.b(obj);
            objC = obj;
        } else {
            fctl.b(obj);
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            dlxf dlxfVar = this.c;
            this.a = bufferInfo;
            this.b = 1;
            objC = dlxfVar.c(bufferInfo, this);
            if (objC == fcylVar) {
                return fcylVar;
            }
            obj2 = bufferInfo;
        }
        int iIntValue = ((Number) objC).intValue();
        if (iIntValue < 0) {
            return obj2;
        }
        MediaCodec.BufferInfo bufferInfo2 = (MediaCodec.BufferInfo) obj2;
        if (dlxn.a(bufferInfo2)) {
            MediaCodec mediaCodec3 = this.c.d;
            if (mediaCodec3 == null) {
                fdbq.c("mediaCodec");
                mediaCodec2 = null;
            } else {
                mediaCodec2 = mediaCodec3;
            }
            mediaCodec2.releaseOutputBuffer(iIntValue, false);
            return obj2;
        }
        dlxf dlxfVar2 = this.c;
        MediaCodec mediaCodec4 = dlxfVar2.d;
        if (mediaCodec4 == null) {
            fdbq.c("mediaCodec");
            mediaCodec4 = null;
        }
        ByteBuffer outputBuffer = mediaCodec4.getOutputBuffer(iIntValue);
        if (outputBuffer == null) {
            throw new IllegalStateException("Output buffer should have been dequeued");
        }
        if (!dlxfVar2.j) {
            int i = bufferInfo2.size;
            dlxg dlxgVar = dlxfVar2.c;
            if (dlxgVar.f != null) {
                byteBuffer = outputBuffer;
                if (dlxfVar2.i + i > r12.intValue()) {
                    dlxfVar2.j = true;
                }
            } else {
                byteBuffer = outputBuffer;
            }
            if (dlxfVar2.e != null) {
                dlxfVar2.i += bufferInfo2.size;
                mediaMuxer = dlxfVar2.e;
                if (mediaMuxer == null) {
                    fdbq.c("mediaMuxer");
                    mediaMuxer = null;
                }
                mediaMuxer.writeSampleData(dlxfVar2.g, byteBuffer, bufferInfo2);
            } else if (bufferInfo2.size > 0) {
                dlxfVar2.f = ebsv.a(dlxfVar2.b, dlxgVar.a, "wt", dlxgVar.b);
                AssetFileDescriptor assetFileDescriptor = dlxfVar2.f;
                if (assetFileDescriptor == null) {
                    fdbq.c("fileDescriptor");
                    assetFileDescriptor = null;
                }
                dlxfVar2.e = new MediaMuxer(assetFileDescriptor.getFileDescriptor(), 0);
                MediaMuxer mediaMuxer2 = dlxfVar2.e;
                if (mediaMuxer2 == null) {
                    fdbq.c("mediaMuxer");
                    mediaMuxer2 = null;
                }
                MediaCodec mediaCodec5 = dlxfVar2.d;
                if (mediaCodec5 == null) {
                    fdbq.c("mediaCodec");
                    mediaCodec5 = null;
                }
                dlxfVar2.g = mediaMuxer2.addTrack(mediaCodec5.getOutputFormat());
                MediaMuxer mediaMuxer3 = dlxfVar2.e;
                if (mediaMuxer3 == null) {
                    fdbq.c("mediaMuxer");
                    mediaMuxer3 = null;
                }
                mediaMuxer3.start();
                dlxfVar2.i += bufferInfo2.size;
                mediaMuxer = dlxfVar2.e;
                if (mediaMuxer == null) {
                }
                mediaMuxer.writeSampleData(dlxfVar2.g, byteBuffer, bufferInfo2);
            }
        }
        MediaCodec mediaCodec6 = dlxfVar2.d;
        if (mediaCodec6 == null) {
            fdbq.c("mediaCodec");
            mediaCodec = null;
        } else {
            mediaCodec = mediaCodec6;
        }
        mediaCodec.releaseOutputBuffer(iIntValue, false);
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dlxe(this.c, fcxyVar);
    }
}
