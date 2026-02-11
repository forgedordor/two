package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaCodec;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import java.nio.ByteBuffer;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlwo implements dlwv {
    public static final ekrg a = ekrg.c("com/google/android/libraries/compose/audio/codec/AmrEncoder");
    public static final byte[] b = {35, 33, 65, 77, 82, 10};
    public final Context c;
    public final dlwp d;
    public MediaCodec e;
    public AssetFileDescriptor.AutoCloseOutputStream f;
    public long g;
    public long h;
    public boolean i;
    private final fcyh j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlwo(fcyh fcyhVar, Context context, dlwp dlwpVar) {
        this.j = fcyhVar;
        this.c = context;
        this.d = dlwpVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final long a() {
        return eont.a(dmba.a(this.g, this.d.c, 1));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        dlwi dlwiVar;
        MediaCodec mediaCodec;
        int iDequeueInputBuffer;
        if (fcxyVar instanceof dlwi) {
            dlwiVar = (dlwi) fcxyVar;
            int i = dlwiVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlwiVar.d = i - Integer.MIN_VALUE;
            } else {
                dlwiVar = new dlwi(this, fcxyVar);
            }
        }
        Object obj = dlwiVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dlwiVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            MediaCodec mediaCodec2 = this.e;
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
            iDequeueInputBuffer = dlwiVar.a;
            mediaCodec = dlwiVar.e;
            fctl.b(obj);
        }
        while (iDequeueInputBuffer < 0) {
            iDequeueInputBuffer = mediaCodec.dequeueInputBuffer(0L);
            dlwiVar.e = mediaCodec;
            dlwiVar.a = iDequeueInputBuffer;
            dlwiVar.d = 1;
            if (fdnh.a(dlwiVar) == fcylVar) {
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
        dlwj dlwjVar;
        MediaCodec mediaCodec;
        MediaCodec.BufferInfo bufferInfo2;
        int iDequeueOutputBuffer;
        if (fcxyVar instanceof dlwj) {
            dlwjVar = (dlwj) fcxyVar;
            int i = dlwjVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlwjVar.d = i - Integer.MIN_VALUE;
            } else {
                dlwjVar = new dlwj(this, fcxyVar);
            }
        }
        Object obj = dlwjVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dlwjVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            MediaCodec mediaCodec2 = this.e;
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
            iDequeueOutputBuffer = dlwjVar.a;
            mediaCodec = dlwjVar.f;
            bufferInfo2 = dlwjVar.e;
            fctl.b(obj);
        }
        while (iDequeueOutputBuffer == -1) {
            iDequeueOutputBuffer = mediaCodec.dequeueOutputBuffer(bufferInfo2, 0L);
            dlwjVar.e = bufferInfo2;
            dlwjVar.f = mediaCodec;
            dlwjVar.a = iDequeueOutputBuffer;
            dlwjVar.d = 1;
            if (fdnh.a(dlwjVar) == fcylVar) {
                return fcylVar;
            }
        }
        return new Integer(iDequeueOutputBuffer);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlwv
    public final Object d(fcxy fcxyVar) {
        Object objA = fdin.a(this.j, new dlwk(this, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlwv
    public final Object e(fcxy fcxyVar) {
        Object objA = fdin.a(this.j, new dlwl(this, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlwv
    public final Object f(ByteBuffer byteBuffer, fcxy fcxyVar) {
        Object objA = fdin.a(this.j, new dlwm(byteBuffer, this, null), fcxyVar);
        return objA == fcyl.a ? objA : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlwv
    public final Object g(fcxy fcxyVar) {
        return fdin.a(this.j, new dlwn(this, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlwv
    public final void h() {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "HugoAudio");
        ((ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/codec/AmrEncoder", "release", 80, "AmrEncoder.kt")).t("Releasing AmrEncoder for %s", this.d.a.toString());
        MediaCodec mediaCodec = this.e;
        if (mediaCodec != null) {
            mediaCodec.release();
        }
        AssetFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = this.f;
        if (autoCloseOutputStream != null) {
            autoCloseOutputStream.close();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlwv
    public final void i() {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "HugoAudio");
        ((ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/codec/AmrEncoder", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 68, "AmrEncoder.kt")).t("Starting AmrEncoder for %s", this.d.a.toString());
        MediaCodec mediaCodec = this.e;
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
        ((ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/codec/AmrEncoder", "stop", 73, "AmrEncoder.kt")).t("Stopping AmrEncoder for %s", this.d.a.toString());
        MediaCodec mediaCodec = this.e;
        if (mediaCodec != null) {
            mediaCodec.stop();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlwv
    public final boolean k() {
        return this.i;
    }
}
