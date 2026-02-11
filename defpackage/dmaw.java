package defpackage;

import android.media.AudioFormat;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import j$.time.Duration;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.ShortBuffer;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dmaw implements dmai {
    public static final ekrg a = ekrg.c("com/google/android/libraries/compose/audio/source/MicrophoneAudioSource");
    public final fcyh b;
    public final dmay c;
    public final fdue d;
    public final fduj e;
    public final Long f;
    public long g;
    public int h;
    private final fdjx i;
    private euwi j;
    private fdlr k;
    private boolean l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dmaw(fdjx fdjxVar, fcyh fcyhVar, dmay dmayVar) {
        Long lValueOf;
        this.i = fdjxVar;
        this.b = fcyhVar;
        this.c = dmayVar;
        fdue fdueVarE = fdun.e(0, 0, 0, 5);
        this.d = fdueVarE;
        this.e = new fdug(fdueVarE);
        Duration duration = dmayVar.d;
        if (duration != null) {
            int i = dmayVar.a;
            long jA = eont.a(duration) * i * dmayVar.b;
            lValueOf = Long.valueOf((jA + jA) / 1000000);
        } else {
            lValueOf = null;
        }
        this.f = lValueOf;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final void f() throws IllegalStateException, InterruptedException {
        if (this.l) {
            euwi euwiVar = this.j;
            if (euwiVar == null) {
                fdbq.c("microphoneHelper");
                euwiVar = null;
            }
            euwiVar.c();
            this.l = false;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dmai
    public final Object a(fcxy fcxyVar) throws IllegalStateException, InterruptedException {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "HugoAudio");
        ((ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/source/MicrophoneAudioSource", "stop", 112, "MicrophoneAudioSource.kt")).q("Stopping MicrophoneAudioSource.");
        f();
        Object objFO = this.d.fO(new dlyn((byte[]) null), fcxyVar);
        return objFO == fcyl.a ? objFO : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlym
    public final Object b(fcxy fcxyVar) {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "HugoAudio");
        ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/source/MicrophoneAudioSource", "prepare", 78, "MicrophoneAudioSource.kt");
        StringBuilder sb = new StringBuilder("sampleRate = ");
        dmay dmayVar = this.c;
        int i = dmayVar.a;
        sb.append(i);
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder("channelCount = ");
        int i2 = dmayVar.b;
        sb2.append(i2);
        String string2 = sb2.toString();
        Duration duration = dmayVar.c;
        Objects.toString(duration);
        String strConcat = "outputTimeout = ".concat(duration.toString());
        Duration duration2 = dmayVar.d;
        Objects.toString(duration2);
        ekrdVar.t("Preparing MicrophoneAudioSource with configuration %s", fcur.S(new String[]{string, string2, "outputBufferCapacity = 0", strConcat, "maxDuration = ".concat(String.valueOf(duration2))}, null, null, null, 63));
        if (i2 != 1) {
            throw new IllegalArgumentException(a.e(i2, "Channel count ", " not supported."));
        }
        euwi euwiVar = new euwi(i, 16);
        this.j = euwiVar;
        euwiVar.a(new euvx() { // from class: dmar
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.euvx
            public final void a(ByteBuffer byteBuffer, long j, AudioFormat audioFormat) {
                ShortBuffer shortBufferAsShortBuffer = byteBuffer.order(ByteOrder.nativeOrder()).asShortBuffer();
                shortBufferAsShortBuffer.getClass();
                while (true) {
                    dmaw dmawVar = this.a;
                    if (!shortBufferAsShortBuffer.hasRemaining()) {
                        byteBuffer.getClass();
                        fdim.a(dmawVar.b, new dmat(dmawVar, byteBuffer, null));
                        return;
                    } else {
                        int iAbs = Math.abs((int) shortBufferAsShortBuffer.get());
                        if (iAbs > dmawVar.h) {
                            dmawVar.h = iAbs;
                        }
                    }
                }
            }
        });
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlym
    public final Object c(fcxy fcxyVar) throws IllegalStateException, InterruptedException {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "HugoAudio");
        ((ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/source/MicrophoneAudioSource", "release", 118, "MicrophoneAudioSource.kt")).q("Releasing MicrophoneAudioSource.");
        f();
        Object objFO = this.d.fO(new dlyn((byte[]) null), fcxyVar);
        return objFO == fcyl.a ? objFO : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlym
    public final Object d(fcxy fcxyVar) throws UnsupportedOperationException, IllegalStateException {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "HugoAudio");
        ((ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/source/MicrophoneAudioSource", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 96, "MicrophoneAudioSource.kt")).q("Starting MicrophoneAudioSource.");
        if (!this.l) {
            euwi euwiVar = this.j;
            if (euwiVar == null) {
                fdbq.c("microphoneHelper");
                euwiVar = null;
            }
            euwiVar.b();
            this.l = true;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        dmau dmauVar;
        if (fcxyVar instanceof dmau) {
            dmauVar = (dmau) fcxyVar;
            int i = dmauVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dmauVar.c = i - Integer.MIN_VALUE;
            } else {
                dmauVar = new dmau(this, fcxyVar);
            }
        }
        Object obj = dmauVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dmauVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (this.k != null) {
                return fctx.a;
            }
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "HugoAudio");
            ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/source/MicrophoneAudioSource", "onMaxDurationReached", 179, "MicrophoneAudioSource.kt");
            Duration duration = this.c.d;
            Long l = duration != null ? new Long(duration.toMillis()) : null;
            if (l == null) {
                throw new IllegalStateException("Cannot invoke onMaxDurationReached with 'null' maxDuration.");
            }
            ekrdVar.s("Max duration of %d ms reached, stopping recording.", l.longValue());
            fdue fdueVar = this.d;
            dlyn dlynVar = new dlyn((byte[]) null);
            dmauVar.c = 1;
            if (fdueVar.fO(dlynVar, dmauVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        this.k = fdil.d(this.i, null, null, new dmav(this, null), 3);
        return fctx.a;
    }
}
