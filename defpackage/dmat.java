package defpackage;

import j$.time.Duration;
import j$.time.Instant;
import java.nio.ByteBuffer;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dmat extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ dmaw c;
    final /* synthetic */ ByteBuffer d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dmat(dmaw dmawVar, ByteBuffer byteBuffer, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = dmawVar;
        this.d = byteBuffer;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dmat) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x004d, code lost:
    
        if (r11.e(r10) == r0) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0084  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            dmaw dmawVar = this.c;
            Instant instant = Instant.EPOCH;
            long j = dmawVar.g;
            dmay dmayVar = dmawVar.c;
            Instant instantPlus = instant.plus(dmba.a(j, dmayVar.a, dmayVar.b));
            instantPlus.getClass();
            ByteBuffer byteBuffer = this.d;
            long jRemaining = dmawVar.g + byteBuffer.remaining();
            dmawVar.g = jRemaining;
            Long l = dmawVar.f;
            if (l != null && jRemaining > l.longValue()) {
                this.b = 1;
            } else {
                Duration duration = dmayVar.c;
                long j2 = fdhi.j(fdhk.g(duration.getSeconds(), fdhl.d), fdhk.f(duration.getNano(), fdhl.a));
                dmas dmasVar = new dmas(dmawVar, instantPlus, byteBuffer, null);
                this.a = instantPlus;
                this.b = 2;
                obj = fdna.c(fdkj.a(j2), dmasVar, this);
                if (obj != fcylVar) {
                    obj2 = instantPlus;
                    if (((fctx) obj) == null) {
                    }
                }
            }
            return fcylVar;
        }
        if (i != 1) {
            obj2 = this.a;
            fctl.b(obj);
            if (((fctx) obj) == null) {
                ekrw ekrwVarH = dmaw.a.h();
                ekrwVarH.X(eksq.a, "HugoAudio");
                ((ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/source/MicrophoneAudioSource$consumeAudioDataBlocking$1", "invokeSuspend", 161, "MicrophoneAudioSource.kt")).s("Dropped buffer with timestamp %d microseconds.", eonu.a((Instant) obj2));
            }
        } else {
            fctl.b(obj);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dmat(this.c, this.d, fcxyVar);
    }
}
