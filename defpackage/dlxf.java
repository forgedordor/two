package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaCodec;
import android.media.MediaMuxer;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlxf implements dlwv {
    public static final ekrg a = ekrg.c("com/google/android/libraries/compose/audio/codec/Mpeg4Encoder");
    public final Context b;
    public final dlxg c;
    public MediaCodec d;
    public MediaMuxer e;
    public AssetFileDescriptor f;
    public int g = -1;
    public long h;
    public long i;
    public boolean j;
    private final fcyh k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlxf(fcyh fcyhVar, Context context, dlxg dlxgVar) {
        this.k = fcyhVar;
        this.b = context;
        this.c = dlxgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long a() {
        return eont.a(dmba.a(this.h, this.c.c, 1));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        dlwz dlwzVar;
        MediaCodec mediaCodec;
        int iDequeueInputBuffer;
        if (fcxyVar instanceof dlwz) {
            dlwzVar = (dlwz) fcxyVar;
            int i = dlwzVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlwzVar.d = i - Integer.MIN_VALUE;
            } else {
                dlwzVar = new dlwz(this, fcxyVar);
            }
        }
        Object obj = dlwzVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dlwzVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            MediaCodec mediaCodec2 = this.d;
            if (mediaCodec2 == null) {
                fdbq.c("mediaCodec");
                mediaCodec2 = null;
            }
            mediaCodec = mediaCodec2;
            iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iDequeueInputBuffer = dlwzVar.a;
            mediaCodec = dlwzVar.e;
            fctl.b(obj);
        }
        while (iDequeueInputBuffer < 0) {
            iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
            dlwzVar.e = mediaCodec;
            dlwzVar.a = iDequeueInputBuffer;
            dlwzVar.d = 1;
            if (fdnh.a(dlwzVar) == fcylVar) {
                return fcylVar;
            }
        }
        return new Integer(iDequeueInputBuffer);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(MediaCodec.BufferInfo bufferInfo, fcxy fcxyVar) throws Throwable {
        dlxa dlxaVar;
        MediaCodec mediaCodec;
        MediaCodec.BufferInfo bufferInfo2;
        int iDequeueOutputBuffer;
        if (fcxyVar instanceof dlxa) {
            dlxaVar = (dlxa) fcxyVar;
            int i = dlxaVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlxaVar.d = i - Integer.MIN_VALUE;
            } else {
                dlxaVar = new dlxa(this, fcxyVar);
            }
        }
        Object obj = dlxaVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dlxaVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            MediaCodec mediaCodec2 = this.d;
            if (mediaCodec2 == null) {
                fdbq.c("mediaCodec");
                mediaCodec2 = null;
            }
            mediaCodec = mediaCodec2;
            bufferInfo2 = bufferInfo;
            iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo, 0L);
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            iDequeueOutputBuffer = dlxaVar.a;
            mediaCodec = dlxaVar.f;
            bufferInfo2 = dlxaVar.e;
            fctl.b(obj);
        }
        while (iDequeueOutputBuffer == -1) {
            iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo2, 0L);
            dlxaVar.e = bufferInfo2;
            dlxaVar.f = mediaCodec;
            dlxaVar.a = iDequeueOutputBuffer;
            dlxaVar.d = 1;
            if (fdnh.a(dlxaVar) == fcylVar) {
                return fcylVar;
            }
        }
        return new Integer(iDequeueOutputBuffer);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlwv
    public final Object d(fcxy fcxyVar) {
        Object objA = fdin.a(this.k, new dlxb(this, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlwv
    public final Object e(fcxy fcxyVar) {
        Object objA = fdin.a(this.k, new dlxc(this, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlwv
    public final Object f(ByteBuffer byteBuffer, fcxy fcxyVar) {
        Object objA = fdin.a(this.k, new dlxd(byteBuffer, this, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlwv
    public final Object g(fcxy fcxyVar) {
        return fdin.a(this.k, new dlxe(this, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlwv
    public final void h() throws IOException {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "HugoAudio");
        ((ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/codec/Mpeg4Encoder", "release", 92, "Mpeg4Encoder.kt")).t("Releasing Mpeg4Encoder for %s", this.c.a.toString());
        MediaMuxer mediaMuxer = this.e;
        if (mediaMuxer != null) {
            mediaMuxer.release();
        }
        MediaCodec mediaCodec = this.d;
        if (mediaCodec != null) {
            mediaCodec.release();
        }
        AssetFileDescriptor assetFileDescriptor = this.f;
        if (assetFileDescriptor != null) {
            assetFileDescriptor.close();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlwv
    public final void i() {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "HugoAudio");
        ((ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/codec/Mpeg4Encoder", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 76, "Mpeg4Encoder.kt")).t("Starting Mpeg4Encoder for %s", this.c.a.toString());
        MediaCodec mediaCodec = this.d;
        if (mediaCodec == null) {
            fdbq.c("mediaCodec");
            mediaCodec = null;
        }
        mediaCodec.start();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlwv
    public final void j() {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "HugoAudio");
        ((ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/codec/Mpeg4Encoder", "stop", 81, "Mpeg4Encoder.kt")).t("Stopping Mpeg4Encoder for %s", this.c.a.toString());
        MediaMuxer mediaMuxer = this.e;
        if (mediaMuxer != null) {
            mediaMuxer.stop();
        }
        MediaCodec mediaCodec = this.d;
        if (mediaCodec != null) {
            mediaCodec.stop();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlwv
    public final boolean k() {
        return this.j;
    }
}
