package defpackage;

import android.media.MediaCodec;
import j$.time.Instant;
import java.nio.ByteBuffer;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dmal extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ dmao c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dmal(dmao dmaoVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = dmaoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dmal) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00b6, code lost:
    
        if (r0.fO(r6, r16) != r2) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00c7, code lost:
    
        if (defpackage.fdnh.a(r16) != r2) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ff, code lost:
    
        if (r3.f.fO(r4, r16) != r2) goto L41;
     */
    /* JADX WARN: Path cross not found for [B:28:0x0064, B:30:0x0084], limit reached: 43 */
    /* JADX WARN: Path cross not found for [B:30:0x0084, B:28:0x0064], limit reached: 43 */
    /* JADX WARN: Removed duplicated region for block: B:25:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005c A[Catch: all -> 0x0039, PHI: r0
      0x005c: PHI (r0v18 java.lang.Object) = (r0v23 java.lang.Object), (r0v24 java.lang.Object) binds: [B:24:0x0058, B:15:0x0036] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0039, blocks: (B:9:0x0022, B:19:0x003f, B:21:0x0045, B:23:0x0049, B:26:0x005c, B:28:0x0064, B:30:0x0084, B:32:0x008c, B:34:0x00b8, B:35:0x00bd, B:10:0x0028, B:13:0x002f, B:14:0x0033), top: B:43:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0064 A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:9:0x0022, B:19:0x003f, B:21:0x0045, B:23:0x0049, B:26:0x005c, B:28:0x0064, B:30:0x0084, B:32:0x008c, B:34:0x00b8, B:35:0x00bd, B:10:0x0028, B:13:0x002f, B:14:0x0033), top: B:43:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008c A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:9:0x0022, B:19:0x003f, B:21:0x0045, B:23:0x0049, B:26:0x005c, B:28:0x0064, B:30:0x0084, B:32:0x008c, B:34:0x00b8, B:35:0x00bd, B:10:0x0028, B:13:0x002f, B:14:0x0033), top: B:43:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bd A[Catch: all -> 0x0039, TRY_LEAVE, TryCatch #0 {all -> 0x0039, blocks: (B:9:0x0022, B:19:0x003f, B:21:0x0045, B:23:0x0049, B:26:0x005c, B:28:0x0064, B:30:0x0084, B:32:0x008c, B:34:0x00b8, B:35:0x00bd, B:10:0x0028, B:13:0x002f, B:14:0x0033), top: B:43:0x0013 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:36:0x00c7 -> B:37:0x00c9). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Object objA;
        ByteBuffer byteBuffer;
        dmao dmaoVar;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        try {
        } catch (Throwable th) {
            ekrw ekrwVarJ = dmao.a.j();
            ekrwVarJ.X(eksq.a, "HugoAudio");
            ((ekrd) ((ekrd) ekrwVarJ).g(th).h("com/google/android/libraries/compose/audio/source/FileAudioSource$launchOutputCoroutine$1", "invokeSuspend", 131, "FileAudioSource.kt")).q("Error in decoding output coroutine.");
            dmao dmaoVar2 = this.c;
            dmaoVar2.c = false;
            dlyn dlynVar = new dlyn(th);
            this.a = null;
            this.b = 5;
        }
        if (i == 0) {
            fctl.b(obj);
            dmaoVar = this.c;
            if (dmaoVar.c) {
                dlwu dlwuVar = dmaoVar.b;
                this.b = 1;
                objA = fdin.a(dlwuVar.b, new dlwt(dlwuVar, null), this);
                if (objA == fcylVar) {
                }
                return fcylVar;
            }
            return fctx.a;
        }
        if (i == 1) {
            fctl.b(obj);
            objA = obj;
            dlxi dlxiVar = (dlxi) objA;
            byteBuffer = dlxiVar.a;
            MediaCodec.BufferInfo bufferInfo = dlxiVar.b;
            obj2 = bufferInfo;
            if (byteBuffer != null) {
            }
            if (dlxn.b((MediaCodec.BufferInfo) obj2)) {
            }
            return fcylVar;
        }
        if (i == 2) {
            Object obj3 = this.a;
            fctl.b(obj);
            obj2 = obj3;
            if (dlxn.b((MediaCodec.BufferInfo) obj2)) {
            }
            return fcylVar;
        }
        if (i == 3) {
            fctl.b(obj);
            this.c.e = true;
            return fctx.a;
        }
        if (i != 4) {
            fctl.b(obj);
            return fctx.a;
        }
        fctl.b(obj);
        char c = 4;
        dmaoVar = this.c;
        if (dmaoVar.c && !dmaoVar.e) {
            dlwu dlwuVar2 = dmaoVar.b;
            this.b = 1;
            objA = fdin.a(dlwuVar2.b, new dlwt(dlwuVar2, null), this);
            if (objA == fcylVar) {
                dlxi dlxiVar2 = (dlxi) objA;
                byteBuffer = dlxiVar2.a;
                MediaCodec.BufferInfo bufferInfo2 = dlxiVar2.b;
                obj2 = bufferInfo2;
                if (byteBuffer != null) {
                    fdue fdueVar = this.c.f;
                    Instant instantB = eonw.b(bufferInfo2.presentationTimeUs);
                    instantB.getClass();
                    dlyo dlyoVar = new dlyo(instantB, byteBuffer.slice());
                    this.a = bufferInfo2;
                    this.b = 2;
                    obj2 = bufferInfo2;
                    if (fdueVar.fO(dlyoVar, this) != fcylVar) {
                    }
                }
                if (dlxn.b((MediaCodec.BufferInfo) obj2)) {
                    ekrw ekrwVarE = dmao.a.e();
                    ekrwVarE.X(eksq.a, "HugoAudio");
                    ((ekrd) ekrwVarE.h("com/google/android/libraries/compose/audio/source/FileAudioSource$launchOutputCoroutine$1", "invokeSuspend", 123, "FileAudioSource.kt")).q("Reached end of output stream, stopping output coroutine.");
                    fdue fdueVar2 = this.c.f;
                    dlyn dlynVar2 = new dlyn((byte[]) null);
                    this.a = null;
                    this.b = 3;
                } else {
                    this.a = null;
                    c = 4;
                    this.b = 4;
                }
            }
            return fcylVar;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dmal(this.c, fcxyVar);
    }
}
