package defpackage;

import android.media.MediaCodec;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dmab extends fcyz implements fdat {
    int a;
    int b;
    final /* synthetic */ dmaf c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dmab(dmaf dmafVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = dmafVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dmab) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r14v24, resolved type: fdjc */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0068 A[Catch: Exception -> 0x00cd, CancellationException -> 0x00fb, TryCatch #2 {CancellationException -> 0x00fb, Exception -> 0x00cd, blocks: (B:6:0x0017, B:13:0x0037, B:15:0x003d, B:17:0x0041, B:19:0x0045, B:20:0x0049, B:22:0x0053, B:24:0x0057, B:26:0x005d, B:29:0x0062, B:31:0x0068, B:32:0x006c, B:34:0x0072, B:36:0x0076, B:37:0x0083, B:39:0x0089, B:41:0x00ab, B:42:0x00af, B:45:0x00b7, B:46:0x00c1, B:9:0x001d, B:12:0x0024), top: B:56:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0089 A[Catch: Exception -> 0x00cd, CancellationException -> 0x00fb, TryCatch #2 {CancellationException -> 0x00fb, Exception -> 0x00cd, blocks: (B:6:0x0017, B:13:0x0037, B:15:0x003d, B:17:0x0041, B:19:0x0045, B:20:0x0049, B:22:0x0053, B:24:0x0057, B:26:0x005d, B:29:0x0062, B:31:0x0068, B:32:0x006c, B:34:0x0072, B:36:0x0076, B:37:0x0083, B:39:0x0089, B:41:0x00ab, B:42:0x00af, B:45:0x00b7, B:46:0x00c1, B:9:0x001d, B:12:0x0024), top: B:56:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c1 A[Catch: Exception -> 0x00cd, CancellationException -> 0x00fb, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x00fb, Exception -> 0x00cd, blocks: (B:6:0x0017, B:13:0x0037, B:15:0x003d, B:17:0x0041, B:19:0x0045, B:20:0x0049, B:22:0x0053, B:24:0x0057, B:26:0x005d, B:29:0x0062, B:31:0x0068, B:32:0x006c, B:34:0x0072, B:36:0x0076, B:37:0x0083, B:39:0x0089, B:41:0x00ab, B:42:0x00af, B:45:0x00b7, B:46:0x00c1, B:9:0x001d, B:12:0x0024), top: B:56:0x0011 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00ca -> B:13:0x0037). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        int i;
        MediaCodec.BufferInfo bufferInfo;
        dmaf dmafVar;
        dlwv dlwvVar;
        fcyl fcylVar = fcyl.a;
        int i2 = this.b;
        try {
        } catch (CancellationException unused) {
            ekrw ekrwVarE = dmaf.a.e();
            ekrwVarE.X(eksq.a, "HugoAudio");
            ((ekrd) ekrwVarE.h("com/google/android/libraries/compose/audio/sink/FileAudioSink$launchOutputCoroutine$1", "invokeSuspend", 138, "FileAudioSink.kt")).q("Output job cancelled.");
        } catch (Exception e) {
            ekrw ekrwVarJ = dmaf.a.j();
            ekrwVarJ.X(eksq.a, "HugoAudio");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/libraries/compose/audio/sink/FileAudioSink$launchOutputCoroutine$1", "invokeSuspend", 140, "FileAudioSink.kt")).q("Unexpected error when writing output data.");
            dmaf dmafVar2 = this.c;
            fdil.d(dmafVar2.b, null, null, new dmaa(dmafVar2, e, null), 3);
        }
        if (i2 == 0) {
            fctl.b(obj);
            i = !((dlxp) fdct.a(this.c.e, new dlxp((byte[]) null))).a ? 1 : 0;
        } else {
            if (i2 == 1) {
                i = this.a;
                fctl.b(obj);
                bufferInfo = (MediaCodec.BufferInfo) obj;
                if (i == 0 && !dlxn.a(bufferInfo) && bufferInfo.size > 0) {
                    i = 1;
                }
                dmafVar = this.c;
                dlwvVar = dmafVar.i;
                if (dlwvVar == null) {
                    fdbq.c("encoder");
                    dlwvVar = null;
                }
                if (dlwvVar.k() && dmafVar.l == null) {
                    dmafVar.l = fdil.d(dmafVar.b, null, null, new dlzz(dmafVar, null), 3);
                }
                if (dlxn.b(bufferInfo)) {
                    this.a = i;
                    this.b = 2;
                    if (fdnh.a(this) != fcylVar) {
                    }
                    return fcylVar;
                }
                ekrw ekrwVarE2 = dmaf.a.e();
                ekrwVarE2.X(eksq.a, "HugoAudio");
                ((ekrd) ekrwVarE2.h("com/google/android/libraries/compose/audio/sink/FileAudioSink$launchOutputCoroutine$1", "invokeSuspend", 129, "FileAudioSink.kt")).t("Reached end of output stream for %s", dmafVar.f.a);
                dmafVar.k = true;
                dlwv dlwvVar2 = dmafVar.i;
                if (dlwvVar2 == null) {
                    fdbq.c("encoder");
                    dlwvVar2 = null;
                }
                dlwvVar2.j();
                ((fdme) dmafVar.g).R(Boolean.valueOf(1 == i));
                return fctx.a;
            }
            i = this.a;
            fctl.b(obj);
        }
        dmaf dmafVar3 = this.c;
        if (dmafVar3.j && !dmafVar3.k) {
            dlwv dlwvVar3 = dmafVar3.i;
            if (dlwvVar3 == null) {
                fdbq.c("encoder");
                dlwvVar3 = null;
            }
            this.a = i;
            this.b = 1;
            obj = dlwvVar3.g(this);
            if (obj != fcylVar) {
                bufferInfo = (MediaCodec.BufferInfo) obj;
                if (i == 0) {
                    i = 1;
                }
                dmafVar = this.c;
                dlwvVar = dmafVar.i;
                if (dlwvVar == null) {
                }
                if (dlwvVar.k()) {
                    dmafVar.l = fdil.d(dmafVar.b, null, null, new dlzz(dmafVar, null), 3);
                }
                if (dlxn.b(bufferInfo)) {
                }
            }
            return fcylVar;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dmab(this.c, fcxyVar);
    }
}
