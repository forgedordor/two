package defpackage;

import android.media.AudioFormat;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import com.google.research.xeno.effect.Callbacks$StatusCallback;
import com.google.research.xeno.effect.Effect;
import com.google.research.xeno.effect.InputFrameSource;
import j$.time.Instant;
import java.nio.ByteBuffer;
import java.util.concurrent.CopyOnWriteArraySet;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlzc implements dlym {
    public static final ekrg a = ekrg.c("com/google/android/libraries/compose/audio/processor/XenoAudioProcessor");
    public final fdjx b;
    public final dlzf c;
    public final dlzd d;
    public final fdue e;
    public final fduj f;
    public final fduj g;
    public exkx h;
    public fdlr i;
    public int j;
    public int k;
    private final fdjx l;
    private final dqiz m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlzc(fdjx fdjxVar, fdjx fdjxVar2, dqiz dqizVar, dlzf dlzfVar, dlzd dlzdVar) {
        this.l = fdjxVar;
        this.b = fdjxVar2;
        this.m = dqizVar;
        this.c = dlzfVar;
        this.d = dlzdVar;
        fdue fdueVarE = fdun.e(0, 100, 0, 5);
        this.e = fdueVarE;
        this.f = dlzdVar.b;
        this.g = new fdug(fdueVarE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final boolean a() {
        return this.h != null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0085, code lost:
    
        if (r7.e(r4.a, r5, r0) == r1) goto L29;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dlym
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        dlyt dlytVar;
        dlzc dlzcVar;
        if (fcxyVar instanceof dlyt) {
            dlytVar = (dlyt) fcxyVar;
            int i = dlytVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlytVar.c = i - Integer.MIN_VALUE;
            } else {
                dlytVar = new dlyt(this, fcxyVar);
            }
        }
        Object objG = dlytVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dlytVar.c;
        if (i2 == 0) {
            fctl.b(objG);
            if (a()) {
                throw new IllegalStateException("This instance has already been prepared.");
            }
            dqiz dqizVar = this.m;
            dlytVar.d = this;
            dlytVar.c = 1;
            objG = dqizVar.g(exkb.e().a(), dlytVar);
            if (objG != fcylVar) {
                dlzcVar = this;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objG);
            return fctx.a;
        }
        dlzcVar = dlytVar.d;
        fctl.b(objG);
        dlzcVar.h = (exkx) objG;
        exkx exkxVar = this.h;
        if (exkxVar == null) {
            fdbq.c("processor");
            exkxVar = null;
        }
        euvx euvxVar = new euvx() { // from class: dlyr
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.euvx
            public final void a(ByteBuffer byteBuffer, long j, AudioFormat audioFormat) {
                Instant instantB = eonw.b(j);
                instantB.getClass();
                dlyo dlyoVar = new dlyo(instantB, byteBuffer);
                dlzc dlzcVar2 = this.a;
                if (dlzcVar2.e.h(dlyoVar)) {
                    dlzcVar2.k += byteBuffer.remaining();
                    return;
                }
                ekrw ekrwVarJ = dlzc.a.j();
                ekrwVarJ.X(eksq.a, "HugoAudio");
                ((ekrd) ekrwVarJ.h("com/google/android/libraries/compose/audio/processor/XenoAudioProcessor", "prepare$lambda$1", 70, "XenoAudioProcessor.kt")).v("Failed to emit %d bytes at timestamp %d.", byteBuffer.remaining(), j);
            }
        };
        CopyOnWriteArraySet copyOnWriteArraySet = exkxVar.i;
        copyOnWriteArraySet.clear();
        copyOnWriteArraySet.add(euvxVar);
        dqiz dqizVar2 = this.m;
        dlzd dlzdVar = this.d;
        fdap fdapVar = new fdap() { // from class: dlys
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                dbgm dbgmVar = (dbgm) obj;
                dbgmVar.getClass();
                dbgg dbggVar = (dbgg) dbgmVar.e;
                dbgk dbgkVar = dbggVar.a;
                if (dbgkVar != dbgk.SUCCESS) {
                    ekrw ekrwVarJ = dlzc.a.j();
                    ekrwVarJ.X(eksq.a, "HugoAudio");
                    ((ekrd) ekrwVarJ.h("com/google/android/libraries/compose/audio/processor/XenoAudioProcessor", "prepare$lambda$3", 83, "XenoAudioProcessor.kt")).D("Effect loading state: %s. %s", dbgkVar, dbggVar.b);
                    return fctx.a;
                }
                dlzc dlzcVar2 = this.a;
                final Effect effect = dbgmVar.d;
                exkx exkxVar2 = dlzcVar2.h;
                if (exkxVar2 == null) {
                    fdbq.c("processor");
                    exkxVar2 = null;
                }
                exkxVar2.b(effect, new Callbacks$StatusCallback() { // from class: dlyq
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // com.google.research.xeno.effect.NativeCallbacks$StatusCallback
                    public final void onCompletion(boolean z, String str) {
                        if (!z) {
                            ekrw ekrwVarJ2 = dlzc.a.j();
                            ekrwVarJ2.X(eksq.a, "HugoAudio");
                            ((ekrd) ((ekrd) ekrwVarJ2).g(new IllegalStateException(str)).h("com/google/android/libraries/compose/audio/processor/XenoAudioProcessor", "setEffectInternal$lambda$5", 131, "XenoAudioProcessor.kt")).o();
                        } else {
                            Effect effect2 = effect;
                            ekrw ekrwVarH = dlzc.a.h();
                            ekrwVarH.X(eksq.a, "HugoAudio");
                            ((ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/processor/XenoAudioProcessor", "setEffectInternal$lambda$5", 129, "XenoAudioProcessor.kt")).t("Successfully set effect %s.", effect2 != null ? (String) ejwi.i(effect2.nativeGetName(effect2.b)).c() : null);
                        }
                    }
                });
                dlzcVar2.i = fdpy.d(new fdpe(new fdtm(dlzcVar2.c.b, new dlyu(dlzcVar2, dbgmVar, null))), dlzcVar2.b);
                return fctx.a;
            }
        };
        dlytVar.d = null;
        dlytVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlym
    public final Object c(fcxy fcxyVar) {
        if (a()) {
            exkx exkxVar = this.h;
            if (exkxVar == null) {
                fdbq.c("processor");
                exkxVar = null;
            }
            exkxVar.d();
            fdlr fdlrVar = this.i;
            if (fdlrVar != null) {
                fdlrVar.t(null);
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0088, code lost:
    
        if (r10.hJ(r0) == r1) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dlym
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        dlyv dlyvVar;
        if (fcxyVar instanceof dlyv) {
            dlyvVar = (dlyv) fcxyVar;
            int i = dlyvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlyvVar.c = i - Integer.MIN_VALUE;
            } else {
                dlyvVar = new dlyv(this, fcxyVar);
            }
        }
        Object obj = dlyvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dlyvVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (!a()) {
                throw new IllegalStateException("This instance needs to be prepared prior to starting.");
            }
            dlyvVar.c = 1;
            fdiu fdiuVar = new fdiu(fcym.c(dlyvVar), 1);
            fdiuVar.B();
            exkx exkxVar = this.h;
            if (exkxVar == null) {
                fdbq.c("processor");
                exkxVar = null;
            }
            exkxVar.c(InputFrameSource.VIDEO, exkx.c, this.d.c, new dlza(fdiuVar));
            Object objM = fdiuVar.m();
            if (objM != fcylVar) {
                objM = fctx.a;
            }
            if (objM != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "HugoAudio");
            ((ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/processor/XenoAudioProcessor", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 123, "XenoAudioProcessor.kt")).q("Successfully started audio processing.");
            return fctx.a;
        }
        fctl.b(obj);
        fdjd fdjdVar = new fdjd();
        fdil.d(this.l, null, null, new dlyz(this, fdjdVar, null), 3);
        dlyvVar.c = 2;
    }
}
