package defpackage;

import android.media.MediaCodec;
import java.nio.ByteBuffer;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dlwm extends fcyz implements fdat {
    int a;
    final /* synthetic */ ByteBuffer b;
    final /* synthetic */ dlwo c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dlwm(ByteBuffer byteBuffer, dlwo dlwoVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = byteBuffer;
        this.c = dlwoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dlwm) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0023 -> B:12:0x0025). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        MediaCodec mediaCodec;
        ByteBuffer inputBuffer;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0 || i != 1) {
            fctl.b(obj);
            if (this.b.remaining() <= 0) {
                dlwo dlwoVar = this.c;
                this.a = 1;
                ekrg ekrgVar = dlwo.a;
                obj = dlwoVar.b(this);
                if (obj != fcylVar) {
                    int iIntValue = ((Number) obj).intValue();
                    ekrg ekrgVar2 = dlwo.a;
                    dlwo dlwoVar2 = this.c;
                    mediaCodec = dlwoVar2.e;
                    MediaCodec mediaCodec2 = null;
                    if (mediaCodec == null) {
                        fdbq.c("mediaCodec");
                        mediaCodec = null;
                    }
                    inputBuffer = mediaCodec.getInputBuffer(iIntValue);
                    if (inputBuffer != null) {
                        throw new IllegalStateException("Input buffer should have been dequeued");
                    }
                    ByteBuffer byteBuffer = this.b;
                    int iMin = Math.min(byteBuffer.remaining(), inputBuffer.remaining());
                    dlxo.a(inputBuffer, byteBuffer, iMin);
                    MediaCodec mediaCodec3 = dlwoVar2.e;
                    if (mediaCodec3 == null) {
                        fdbq.c("mediaCodec");
                    } else {
                        mediaCodec2 = mediaCodec3;
                    }
                    mediaCodec2.queueInputBuffer(iIntValue, 0, iMin, dlwoVar2.a(), 0);
                    dlwoVar2.g += iMin;
                    this.a = 2;
                    if (fdnh.a(this) != fcylVar) {
                        if (this.b.remaining() <= 0) {
                            return fctx.a;
                        }
                    }
                }
                return fcylVar;
            }
        } else {
            fctl.b(obj);
            int iIntValue2 = ((Number) obj).intValue();
            ekrg ekrgVar22 = dlwo.a;
            dlwo dlwoVar22 = this.c;
            mediaCodec = dlwoVar22.e;
            MediaCodec mediaCodec22 = null;
            if (mediaCodec == null) {
            }
            inputBuffer = mediaCodec.getInputBuffer(iIntValue2);
            if (inputBuffer != null) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dlwm(this.b, this.c, fcxyVar);
    }
}
