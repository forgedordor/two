package defpackage;

import android.media.MediaCodec;
import java.nio.ByteBuffer;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dlxd extends fcyz implements fdat {
    int a;
    final /* synthetic */ ByteBuffer b;
    final /* synthetic */ dlxf c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dlxd(ByteBuffer byteBuffer, dlxf dlxfVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = byteBuffer;
        this.c = dlxfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dlxd) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x0021 -> B:12:0x0023). Please report as a decompilation issue!!! */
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
                dlxf dlxfVar = this.c;
                this.a = 1;
                obj = dlxfVar.b(this);
                if (obj != fcylVar) {
                    int iIntValue = ((Number) obj).intValue();
                    dlxf dlxfVar2 = this.c;
                    mediaCodec = dlxfVar2.d;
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
                    MediaCodec mediaCodec3 = dlxfVar2.d;
                    if (mediaCodec3 == null) {
                        fdbq.c("mediaCodec");
                    } else {
                        mediaCodec2 = mediaCodec3;
                    }
                    mediaCodec2.queueInputBuffer(iIntValue, 0, iMin, dlxfVar2.a(), 0);
                    dlxfVar2.h += iMin;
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
            dlxf dlxfVar22 = this.c;
            mediaCodec = dlxfVar22.d;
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
        return new dlxd(this.b, this.c, fcxyVar);
    }
}
