package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.media.MediaCodec;
import java.nio.ByteBuffer;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dlwn extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ dlwo c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dlwn(dlwo dlwoVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = dlwoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dlwn) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        fcyl fcylVar = fcyl.a;
        if (this.b != 0) {
            obj2 = this.a;
            fctl.b(obj);
        } else {
            fctl.b(obj);
            MediaCodec.BufferInfo bufferInfo = new MediaCodec.BufferInfo();
            dlwo dlwoVar = this.c;
            this.a = bufferInfo;
            this.b = 1;
            Object objC = dlwoVar.c(bufferInfo, this);
            if (objC == fcylVar) {
                return fcylVar;
            }
            obj2 = bufferInfo;
            obj = objC;
        }
        int iIntValue = ((Number) obj).intValue();
        MediaCodec mediaCodec = null;
        if (iIntValue == -2) {
            dlwo dlwoVar2 = this.c;
            if (dlwoVar2.f == null) {
                Context context = dlwoVar2.c;
                dlwp dlwpVar = dlwoVar2.d;
                dlwoVar2.f = new AssetFileDescriptor.AutoCloseOutputStream(ebsv.a(context, dlwpVar.a, "wt", dlwpVar.b));
                dlwoVar2.h += 6;
                AssetFileDescriptor.AutoCloseOutputStream autoCloseOutputStream = dlwoVar2.f;
                if (autoCloseOutputStream == null) {
                    fdbq.c("outputStream");
                    autoCloseOutputStream = null;
                }
                autoCloseOutputStream.getChannel().write(ByteBuffer.wrap(dlwo.b));
            }
            iIntValue = -2;
        }
        if (iIntValue < 0) {
            return obj2;
        }
        dlwo dlwoVar3 = this.c;
        MediaCodec mediaCodec2 = dlwoVar3.e;
        if (mediaCodec2 == null) {
            fdbq.c("mediaCodec");
            mediaCodec2 = null;
        }
        ByteBuffer outputBuffer = mediaCodec2.getOutputBuffer(iIntValue);
        if (outputBuffer == null) {
            throw new IllegalStateException("Output buffer should have been dequeued");
        }
        if (!dlwoVar3.i) {
            int i = ((MediaCodec.BufferInfo) obj2).size;
            if (dlwoVar3.d.f != null) {
                if (dlwoVar3.h + i > r9.intValue()) {
                    dlwoVar3.i = true;
                } else {
                    dlwoVar3.h += r7.size;
                    AssetFileDescriptor.AutoCloseOutputStream autoCloseOutputStream2 = dlwoVar3.f;
                    if (autoCloseOutputStream2 == null) {
                        fdbq.c("outputStream");
                        autoCloseOutputStream2 = null;
                    }
                    autoCloseOutputStream2.getChannel().write(outputBuffer);
                }
            }
        }
        MediaCodec mediaCodec3 = dlwoVar3.e;
        if (mediaCodec3 == null) {
            fdbq.c("mediaCodec");
        } else {
            mediaCodec = mediaCodec3;
        }
        mediaCodec.releaseOutputBuffer(iIntValue, false);
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dlwn(this.c, fcxyVar);
    }
}
