package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.os.ParcelFileDescriptor;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class svx extends fcyz implements fdat {
    int a;
    final /* synthetic */ svy b;
    final /* synthetic */ ParcelFileDescriptor c;
    Object d;
    Object e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public svx(fcxy fcxyVar, svy svyVar, ParcelFileDescriptor parcelFileDescriptor) {
        super(2, fcxyVar);
        this.b = svyVar;
        this.c = parcelFileDescriptor;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((svx) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v11, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0060 A[Catch: all -> 0x0117, TryCatch #0 {all -> 0x0117, blocks: (B:59:0x00f1, B:20:0x005a, B:22:0x0060, B:23:0x0064, B:53:0x00c7, B:26:0x006d, B:28:0x0071, B:29:0x0075, B:31:0x007b, B:34:0x0081, B:35:0x0085, B:37:0x008c, B:39:0x0090, B:41:0x0096, B:42:0x00a0, B:44:0x00a4, B:46:0x00aa, B:48:0x00ae, B:49:0x00b2, B:51:0x00c0, B:52:0x00c4, B:67:0x010f, B:68:0x0116, B:61:0x00f7, B:63:0x00fd, B:64:0x0101, B:16:0x0049, B:18:0x0052, B:19:0x0056), top: B:77:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006d A[Catch: all -> 0x0117, TryCatch #0 {all -> 0x0117, blocks: (B:59:0x00f1, B:20:0x005a, B:22:0x0060, B:23:0x0064, B:53:0x00c7, B:26:0x006d, B:28:0x0071, B:29:0x0075, B:31:0x007b, B:34:0x0081, B:35:0x0085, B:37:0x008c, B:39:0x0090, B:41:0x0096, B:42:0x00a0, B:44:0x00a4, B:46:0x00aa, B:48:0x00ae, B:49:0x00b2, B:51:0x00c0, B:52:0x00c4, B:67:0x010f, B:68:0x0116, B:61:0x00f7, B:63:0x00fd, B:64:0x0101, B:16:0x0049, B:18:0x0052, B:19:0x0056), top: B:77:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f7 A[Catch: all -> 0x0117, TryCatch #0 {all -> 0x0117, blocks: (B:59:0x00f1, B:20:0x005a, B:22:0x0060, B:23:0x0064, B:53:0x00c7, B:26:0x006d, B:28:0x0071, B:29:0x0075, B:31:0x007b, B:34:0x0081, B:35:0x0085, B:37:0x008c, B:39:0x0090, B:41:0x0096, B:42:0x00a0, B:44:0x00a4, B:46:0x00aa, B:48:0x00ae, B:49:0x00b2, B:51:0x00c0, B:52:0x00c4, B:67:0x010f, B:68:0x0116, B:61:0x00f7, B:63:0x00fd, B:64:0x0101, B:16:0x0049, B:18:0x0052, B:19:0x0056), top: B:77:0x0049 }] */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:57:0x00ee -> B:7:0x0019). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Throwable th;
        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream;
        MediaCodec.BufferInfo bufferInfo;
        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream2;
        Object obj2;
        MediaCodec.BufferInfo bufferInfo2;
        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream3;
        svy svyVar;
        MediaCodec mediaCodec;
        int iDequeueInputBuffer;
        MediaCodec mediaCodec2;
        MediaCodec mediaCodec3;
        FileChannel channel;
        ParcelFileDescriptor.AutoCloseOutputStream autoCloseOutputStream4;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            if (i == 0) {
                fctl.b(obj);
                svy svyVar2 = this.b;
                if (!svyVar2.c()) {
                    throw new IllegalStateException("This instance needs to be prepared prior to starting");
                }
                bufferInfo = new MediaCodec.BufferInfo();
                autoCloseOutputStream2 = new ParcelFileDescriptor.AutoCloseOutputStream(this.c);
                try {
                    svyVar2.e.a(autoCloseOutputStream2);
                    MediaCodec mediaCodec4 = svyVar2.d;
                    if (mediaCodec4 == null) {
                        fdbq.c("mediaCodec");
                        mediaCodec4 = null;
                    }
                    mediaCodec4.start();
                    obj2 = autoCloseOutputStream2;
                    svyVar = this.b;
                    mediaCodec = svyVar.d;
                    if (mediaCodec == null) {
                    }
                    iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
                    if (iDequeueInputBuffer >= 0) {
                    }
                    channel = ((ParcelFileDescriptor.AutoCloseOutputStream) obj2).getChannel();
                    channel.getClass();
                    this.f = bufferInfo;
                    this.d = autoCloseOutputStream2;
                    this.e = obj2;
                    this.a = 1;
                    if (svyVar.a(bufferInfo, channel, this) == fcylVar) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    autoCloseOutputStream = autoCloseOutputStream2;
                    try {
                        throw th;
                    } catch (Throwable th3) {
                        fczl.a(autoCloseOutputStream, th);
                        throw th3;
                    }
                }
            } else if (i != 1) {
                obj2 = this.e;
                Object obj3 = this.d;
                bufferInfo2 = (MediaCodec.BufferInfo) this.f;
                fctl.b(obj);
                autoCloseOutputStream4 = obj3;
                autoCloseOutputStream2 = autoCloseOutputStream4;
                bufferInfo = bufferInfo2;
                if ((bufferInfo.flags & 4) != 0) {
                    svy svyVar3 = this.b;
                    MediaCodec mediaCodec5 = svyVar3.d;
                    if (mediaCodec5 == null) {
                        fdbq.c("mediaCodec");
                        mediaCodec5 = null;
                    }
                    mediaCodec5.stop();
                    svyVar3.e.close();
                    fczl.a(autoCloseOutputStream2, null);
                    return fctx.a;
                }
                svyVar = this.b;
                mediaCodec = svyVar.d;
                if (mediaCodec == null) {
                    fdbq.c("mediaCodec");
                    mediaCodec = null;
                }
                iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
                if (iDequeueInputBuffer >= 0) {
                    MediaCodec mediaCodec6 = svyVar.d;
                    if (mediaCodec6 == null) {
                        fdbq.c("mediaCodec");
                        mediaCodec6 = null;
                    }
                    ByteBuffer inputBuffer = mediaCodec6.getInputBuffer(iDequeueInputBuffer);
                    if (inputBuffer == null) {
                        throw new IllegalStateException("Input buffer should have been dequeued");
                    }
                    MediaExtractor mediaExtractor = svyVar.c;
                    if (mediaExtractor == null) {
                        fdbq.c("mediaExtractor");
                        mediaExtractor = null;
                    }
                    int sampleData = mediaExtractor.readSampleData(inputBuffer, 0);
                    if (sampleData >= 0) {
                        MediaCodec mediaCodec7 = svyVar.d;
                        if (mediaCodec7 == null) {
                            fdbq.c("mediaCodec");
                            mediaCodec2 = null;
                        } else {
                            mediaCodec2 = mediaCodec7;
                        }
                        MediaExtractor mediaExtractor2 = svyVar.c;
                        if (mediaExtractor2 == null) {
                            fdbq.c("mediaExtractor");
                            mediaExtractor2 = null;
                        }
                        mediaCodec2.queueInputBuffer(iDequeueInputBuffer, 0, sampleData, mediaExtractor2.getSampleTime(), 0);
                        MediaExtractor mediaExtractor3 = svyVar.c;
                        if (mediaExtractor3 == null) {
                            fdbq.c("mediaExtractor");
                            mediaExtractor3 = null;
                        }
                        mediaExtractor3.advance();
                    } else {
                        MediaCodec mediaCodec8 = svyVar.d;
                        if (mediaCodec8 == null) {
                            fdbq.c("mediaCodec");
                            mediaCodec3 = null;
                        } else {
                            mediaCodec3 = mediaCodec8;
                        }
                        mediaCodec3.queueInputBuffer(iDequeueInputBuffer, 0, 0, 0L, 4);
                    }
                }
                channel = ((ParcelFileDescriptor.AutoCloseOutputStream) obj2).getChannel();
                channel.getClass();
                this.f = bufferInfo;
                this.d = autoCloseOutputStream2;
                this.e = obj2;
                this.a = 1;
                if (svyVar.a(bufferInfo, channel, this) == fcylVar) {
                    bufferInfo2 = bufferInfo;
                    autoCloseOutputStream3 = autoCloseOutputStream2;
                    this.f = bufferInfo2;
                    this.d = autoCloseOutputStream3;
                    this.e = obj2;
                    this.a = 2;
                    autoCloseOutputStream4 = autoCloseOutputStream3;
                    if (fdnh.a(this) == fcylVar) {
                        return fcylVar;
                    }
                    autoCloseOutputStream2 = autoCloseOutputStream4;
                    bufferInfo = bufferInfo2;
                    if ((bufferInfo.flags & 4) != 0) {
                    }
                    svyVar = this.b;
                    mediaCodec = svyVar.d;
                    if (mediaCodec == null) {
                    }
                    iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
                    if (iDequeueInputBuffer >= 0) {
                    }
                    channel = ((ParcelFileDescriptor.AutoCloseOutputStream) obj2).getChannel();
                    channel.getClass();
                    this.f = bufferInfo;
                    this.d = autoCloseOutputStream2;
                    this.e = obj2;
                    this.a = 1;
                    if (svyVar.a(bufferInfo, channel, this) == fcylVar) {
                        return fcylVar;
                    }
                }
            } else {
                obj2 = this.e;
                Object obj4 = this.d;
                bufferInfo2 = (MediaCodec.BufferInfo) this.f;
                fctl.b(obj);
                autoCloseOutputStream3 = obj4;
                this.f = bufferInfo2;
                this.d = autoCloseOutputStream3;
                this.e = obj2;
                this.a = 2;
                autoCloseOutputStream4 = autoCloseOutputStream3;
                if (fdnh.a(this) == fcylVar) {
                }
                autoCloseOutputStream2 = autoCloseOutputStream4;
                bufferInfo = bufferInfo2;
                if ((bufferInfo.flags & 4) != 0) {
                }
                svyVar = this.b;
                mediaCodec = svyVar.d;
                if (mediaCodec == null) {
                }
                iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
                if (iDequeueInputBuffer >= 0) {
                }
                channel = ((ParcelFileDescriptor.AutoCloseOutputStream) obj2).getChannel();
                channel.getClass();
                this.f = bufferInfo;
                this.d = autoCloseOutputStream2;
                this.e = obj2;
                this.a = 1;
                if (svyVar.a(bufferInfo, channel, this) == fcylVar) {
                }
            }
        } catch (Throwable th4) {
            th = th4;
            autoCloseOutputStream = autoCloseOutputStream3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        svx svxVar = new svx(fcxyVar, this.b, this.c);
        svxVar.f = obj;
        return svxVar;
    }
}
