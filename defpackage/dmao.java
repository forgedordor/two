package defpackage;

import android.media.MediaCodec;
import android.media.MediaExtractor;
import android.net.Uri;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import java.util.Objects;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dmao implements dmai {
    public static final ekrg a = ekrg.c("com/google/android/libraries/compose/audio/source/FileAudioSource");
    public final dlwu b;
    public volatile boolean c;
    public boolean d;
    public boolean e;
    public final fdue f;
    public final fduj g;
    public dlww h;
    private final fdjx i;
    private final dmap j;
    private fdlr k;
    private fdlr l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dmao(fdjx fdjxVar, dlwu dlwuVar, dmap dmapVar) {
        fdjxVar.getClass();
        this.i = fdjxVar;
        this.b = dlwuVar;
        this.j = dmapVar;
        fdue fdueVarE = fdun.e(0, 0, 0, 7);
        this.f = fdueVarE;
        this.g = new fdug(fdueVarE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dmai
    public final Object a(fcxy fcxyVar) {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dlym
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        dmam dmamVar;
        dmao dmaoVar;
        if (fcxyVar instanceof dmam) {
            dmamVar = (dmam) fcxyVar;
            int i = dmamVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dmamVar.c = i - Integer.MIN_VALUE;
            } else {
                dmamVar = new dmam(this, fcxyVar);
            }
        }
        Object objA = dmamVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dmamVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            dmap dmapVar = this.j;
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "HugoAudio");
            ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/source/FileAudioSource", "prepare", 52, "FileAudioSource.kt");
            Uri uri = dmapVar.a;
            Objects.toString(uri);
            String strConcat = "audioUri = ".concat(uri.toString());
            ebsu ebsuVar = dmapVar.b;
            Objects.toString(ebsuVar);
            ekrdVar.t("Preparing FileAudioSource with configuration %s", fcur.S(new String[]{strConcat, "sourcePolicy = ".concat(ebsuVar.toString())}, null, null, null, 63));
            dlwu dlwuVar = this.b;
            dmamVar.d = this;
            dmamVar.c = 1;
            objA = fdin.a(dlwuVar.b, new dlwr(dlwuVar, uri, ebsuVar, null), dmamVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
            dmaoVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dmaoVar = dmamVar.d;
            fctl.b(objA);
        }
        dmaoVar.h = (dlww) objA;
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0073, code lost:
    
        if (r10.fO(r2, r0) != r1) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dlym
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        dman dmanVar;
        if (fcxyVar instanceof dman) {
            dmanVar = (dman) fcxyVar;
            int i = dmanVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dmanVar.c = i - Integer.MIN_VALUE;
            } else {
                dmanVar = new dman(this, fcxyVar);
            }
        }
        Object obj = dmanVar.a;
        Object obj2 = fcyl.a;
        int i2 = dmanVar.c;
        MediaCodec mediaCodec = null;
        if (i2 == 0) {
            fctl.b(obj);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "HugoAudio");
            ((ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/source/FileAudioSource", "release", 80, "FileAudioSource.kt")).t("Releasing FileAudioSource for %s", this.j.a);
            dmanVar.c = 1;
            if (e(dmanVar) != obj2) {
            }
            return obj2;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            dlwu dlwuVar = this.b;
            MediaCodec mediaCodec2 = dlwuVar.d;
            if (mediaCodec2 != null) {
                mediaCodec2.stop();
                MediaCodec mediaCodec3 = dlwuVar.d;
                if (mediaCodec3 == null) {
                    fdbq.c("mediaCodec");
                } else {
                    mediaCodec = mediaCodec3;
                }
                mediaCodec.release();
            }
            MediaExtractor mediaExtractor = dlwuVar.c;
            if (mediaExtractor != null) {
                mediaExtractor.release();
            }
            return fctx.a;
        }
        fctl.b(obj);
        fdue fdueVar = this.f;
        dlyn dlynVar = new dlyn((byte[]) null);
        dmanVar.c = 2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dlym
    public final Object d(fcxy fcxyVar) {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "HugoAudio");
        ((ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/source/FileAudioSource", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 58, "FileAudioSource.kt")).t("Starting FileAudioSource for %s", this.j.a);
        if (this.k != null || this.l != null) {
            throw new IllegalStateException("FileAudioSource cannot resume while previous jobs are active.");
        }
        this.c = true;
        fdjx fdjxVar = this.i;
        this.k = fdil.d(fdjxVar, null, null, new dmak(this, null), 3);
        this.l = fdil.d(fdjxVar, null, null, new dmal(this, null), 3);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0052, code lost:
    
        if (r6.o(r0) == r1) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        dmaj dmajVar;
        if (fcxyVar instanceof dmaj) {
            dmajVar = (dmaj) fcxyVar;
            int i = dmajVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dmajVar.c = i - Integer.MIN_VALUE;
            } else {
                dmajVar = new dmaj(this, fcxyVar);
            }
        }
        Object obj = dmajVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dmajVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            this.c = false;
            fdlr fdlrVar = this.k;
            if (fdlrVar != null) {
                dmajVar.c = 1;
                if (fdlrVar.o(dmajVar) != fcylVar) {
                }
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
                this.k = null;
                this.l = null;
                return fctx.a;
            }
            fctl.b(obj);
        }
        fdlr fdlrVar2 = this.l;
        if (fdlrVar2 != null) {
            dmajVar.c = 2;
        }
        this.k = null;
        this.l = null;
        return fctx.a;
    }
}
