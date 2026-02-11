package defpackage;

import android.media.AudioFormat;
import android.net.Uri;
import com.google.android.ims.rcsservice.chatsession.message.ConversationSuggestion;
import j$.time.Duration;
import j$.util.Optional;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dqdh {
    private static final ekrg d = ekrg.c("com/google/android/libraries/compose/voice/recorder/VoiceRecorder");
    public final dqcw a;
    public dlzk b;
    public Uri c;
    private final fdjx e;
    private final fdjx f;
    private final dqdk g;
    private final Optional h;
    private fdlr i;
    private final ahnu j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dqdh(fdjx fdjxVar, fdjx fdjxVar2, dqdk dqdkVar, ahnu ahnuVar, Optional optional, dqcw dqcwVar) {
        fdjxVar.getClass();
        fdjxVar2.getClass();
        dqdkVar.getClass();
        ahnuVar.getClass();
        this.e = fdjxVar;
        this.f = fdjxVar2;
        this.g = dqdkVar;
        this.j = ahnuVar;
        this.h = optional;
        this.a = dqcwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final dqdi g() {
        return this.g.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final domv a() {
        return this.g.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:108:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:89:0x0367 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:93:0x037d */
    /* JADX DEBUG: Multi-variable search result rejected for r4v6, resolved type: dlzk */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x03aa, code lost:
    
        if (r4.a(r2) == r3) goto L102;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x035b A[Catch: Exception -> 0x037d, TryCatch #1 {Exception -> 0x037d, blocks: (B:90:0x0369, B:83:0x0332, B:85:0x035b, B:86:0x035f, B:88:0x0365), top: B:107:0x0332 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0365 A[Catch: Exception -> 0x037d, TryCatch #1 {Exception -> 0x037d, blocks: (B:90:0x0369, B:83:0x0332, B:85:0x035b, B:86:0x035f, B:88:0x0365), top: B:107:0x0332 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0369 A[Catch: Exception -> 0x037d, PHI: r4 r5 r17
      0x0369: PHI (r4v8 ??) = (r4v9 ??), (r4v27 ??) binds: [B:89:0x0367, B:25:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0369: PHI (r5v7 android.net.Uri) = (r5v8 android.net.Uri), (r5v39 android.net.Uri) binds: [B:89:0x0367, B:25:0x0066] A[DONT_GENERATE, DONT_INLINE]
      0x0369: PHI (r17v2 java.lang.String) = (r17v3 java.lang.String), (r17v11 java.lang.String) binds: [B:89:0x0367, B:25:0x0066] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {Exception -> 0x037d, blocks: (B:90:0x0369, B:83:0x0332, B:85:0x035b, B:86:0x035f, B:88:0x0365), top: B:107:0x0332 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x037b  */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v27, types: [dlzk] */
    /* JADX WARN: Type inference failed for: r4v31 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [dlzk, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v9, types: [dlzk, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fdat fdatVar, fdat fdatVar2, fdau fdauVar, fcxy fcxyVar) throws Throwable {
        dqcx dqcxVar;
        fdat fdatVar3;
        fdat fdatVar4;
        fdau fdauVar2;
        String str;
        Exception e;
        Uri uri;
        String str2;
        dlxt dlxtVar;
        Object objC;
        dogg doggVar;
        int i;
        Integer num;
        String str3;
        dlzn dlzmVar;
        fduj fdujVarB;
        if (fcxyVar instanceof dqcx) {
            dqcxVar = (dqcx) fcxyVar;
            int i2 = dqcxVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dqcxVar.e = i2 - Integer.MIN_VALUE;
            } else {
                dqcxVar = new dqcx(this, fcxyVar);
            }
        }
        Object objA = dqcxVar.c;
        Object obj = fcyl.a;
        dlzk dlzkVar = dqcxVar.e;
        boolean z = true;
        if (dlzkVar == 0) {
            fctl.b(objA);
            if (f()) {
                throw new IllegalStateException("Cannot start recording while recording is already in progress.");
            }
            domv domvVarA = a();
            doig doigVarA = dogh.a(((xks) g()).b);
            fdatVar3 = fdatVar;
            dqcxVar.a = fdatVar3;
            fdatVar4 = fdatVar2;
            dqcxVar.b = fdatVar4;
            dqcxVar.f = (dqdx) fdauVar;
            dqcxVar.e = 1;
            objA = domvVarA.a(doigVarA, dqcxVar);
            if (objA != obj) {
                fdauVar2 = fdauVar;
            }
            return obj;
        }
        if (dlzkVar != 1) {
            try {
            } catch (Exception e2) {
                e = e2;
                str = "startRecording";
                ((ekrd) ((ekrd) d.j()).g(e).h("com/google/android/libraries/compose/voice/recorder/VoiceRecorder", str, 98, "VoiceRecorder.kt")).q("Unable to start voice recording.");
                dqcxVar.a = null;
                dqcxVar.b = null;
                dqcxVar.f = null;
                dqcxVar.e = 5;
            }
            if (dlzkVar != 2) {
                if (dlzkVar != 3) {
                    if (dlzkVar == 4) {
                        fctl.b(objA);
                        return Boolean.valueOf(z);
                    }
                    if (dlzkVar != 5) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objA);
                    z = false;
                    return Boolean.valueOf(z);
                }
                dlzkVar = (dlzk) dqcxVar.b;
                uri = (Uri) dqcxVar.a;
                fctl.b(objA);
                str = "startRecording";
                this.b = dlzkVar;
                this.c = uri;
                dqcxVar.a = dlzkVar;
                dqcxVar.b = null;
                dqcxVar.e = 4;
                if (c(dqcxVar) != obj) {
                    z = true;
                    return Boolean.valueOf(z);
                }
                return obj;
            }
            dlzk dlzkVar2 = (dlzk) dqcxVar.b;
            Uri uri2 = (Uri) dqcxVar.a;
            fctl.b(objA);
            str2 = "audioGraph";
            str = "startRecording";
            uri = uri2;
            dlzkVar = dlzkVar2;
            try {
                dqcxVar.a = uri;
                dqcxVar.b = dlzkVar;
                dqcxVar.e = 3;
                ekrw ekrwVarH = dlzk.a.h();
                ekrwVarH.X(eksq.a, "HugoAudio");
                ((ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/recorder/AudioRecorder", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 71, "AudioRecorder.kt")).t("Starting AudioRecorder for %s", dlzkVar.d.a);
                dlxtVar = dlzkVar.e;
                if (dlxtVar == null) {
                    fdbq.c(str2);
                    dlxtVar = null;
                }
                objC = dlxtVar.c(dqcxVar);
                if (objC != obj) {
                    objC = fctx.a;
                }
                if (objC != obj) {
                    this.b = dlzkVar;
                    this.c = uri;
                    dqcxVar.a = dlzkVar;
                    dqcxVar.b = null;
                    dqcxVar.e = 4;
                    if (c(dqcxVar) != obj) {
                    }
                }
            } catch (Exception e3) {
                e = e3;
                ((ekrd) ((ekrd) d.j()).g(e).h("com/google/android/libraries/compose/voice/recorder/VoiceRecorder", str, 98, "VoiceRecorder.kt")).q("Unable to start voice recording.");
                dqcxVar.a = null;
                dqcxVar.b = null;
                dqcxVar.f = null;
                dqcxVar.e = 5;
            }
            return obj;
        }
        fdauVar2 = dqcxVar.f;
        fdat fdatVar5 = (fdat) dqcxVar.b;
        fdat fdatVar6 = (fdat) dqcxVar.a;
        fctl.b(objA);
        fdatVar4 = fdatVar5;
        fdatVar3 = fdatVar6;
        Uri uri3 = (Uri) objA;
        if (uri3 == null) {
            ((ekrd) d.j().h("com/google/android/libraries/compose/voice/recorder/VoiceRecorder", "startRecording", 67, "VoiceRecorder.kt")).t("Unable to create output Uri for media type '%s'", dogh.a(((xks) g()).b));
            return false;
        }
        ahnu ahnuVar = this.j;
        ebsu ebsuVar = ebsu.c;
        ebsuVar.getClass();
        dogg doggVar2 = ((xks) g()).b;
        int i3 = ((xks) g()).d;
        str2 = "audioGraph";
        int i4 = ((xks) g()).c;
        Duration duration = (Duration) ((xks) g()).f.c();
        if (((Integer) ((xks) g()).e.c()) != null) {
            doggVar = doggVar2;
            i = i3;
            num = new Integer((int) (r5.intValue() * 0.8d));
        } else {
            doggVar = doggVar2;
            i = i3;
            num = null;
        }
        dlzl dlzlVar = new dlzl(uri3, ebsuVar, doggVar, i, i4, (xln) fdct.b(this.h), duration, new dqcy(fdatVar3, this, null), num, new dqcz(fdatVar4, this, null), new dqda(this, fdauVar2, null));
        ahoi ahoiVar = ahnuVar.a.c;
        ahjr ahjrVar = ahoiVar.b;
        str = "startRecording";
        dlzk dlzkVar3 = new dlzk(new dmaz(ahjrVar.ka, ahjrVar.jZ), new dmah(ahjrVar.jZ, ahjrVar.ka, ahoiVar.cS, ahoiVar.cT, ahoiVar.cU), dlzlVar);
        try {
            dqcxVar.a = uri3;
            dqcxVar.b = dlzkVar3;
            dqcxVar.f = null;
            dqcxVar.e = 2;
            ekrw ekrwVarH2 = dlzk.a.h();
            ekrwVarH2.X(eksq.a, "HugoAudio");
            ekrd ekrdVar = (ekrd) ekrwVarH2.h("com/google/android/libraries/compose/audio/recorder/AudioRecorder", "prepare", 47, "AudioRecorder.kt");
            dlzl dlzlVar2 = dlzkVar3.d;
            Uri uri4 = dlzlVar2.a;
            ekrdVar.t("Preparing AudioRecorder for %s", uri4);
            dmaz dmazVar = dlzkVar3.b;
            int i5 = dlzlVar2.d;
            dmay dmayVar = new dmay(i5, 1, dlzlVar2.f, new dlzi(dlzkVar3, dlzlVar2, null), 12);
            fdjx fdjxVar = (fdjx) dmazVar.a.b();
            fdjxVar.getClass();
            fcyh fcyhVar = (fcyh) dmazVar.b.b();
            fcyhVar.getClass();
            dlzkVar3.g = new dmaw(fdjxVar, fcyhVar, dmayVar);
            xln xlnVar = dlzlVar2.k;
            if (xlnVar != null) {
                dmaw dmawVar = dlzkVar3.g;
                if (dmawVar == null) {
                    fdbq.c("microphoneAudioSource");
                    dmawVar = null;
                }
                fduj fdujVar = dmawVar.e;
                AudioFormat.Builder builder = new AudioFormat.Builder();
                builder.setSampleRate(i5);
                str3 = "microphoneAudioSource";
                builder.setChannelMask(16);
                AudioFormat audioFormatBuild = builder.build();
                audioFormatBuild.getClass();
                aoov aoovVar = xlnVar.a;
                dlzp dlzpVar = xlnVar.b;
                if (aoovVar.a()) {
                    dlzd dlzdVar = new dlzd(fdujVar, audioFormatBuild);
                    dlze dlzeVar = (dlze) dlzpVar.a.b();
                    dlzeVar.getClass();
                    dlzmVar = new dlzo(dlzeVar, dlzdVar);
                } else {
                    dlzmVar = new dlzm(fdujVar);
                }
            } else {
                str3 = "microphoneAudioSource";
                dlzmVar = null;
            }
            dmah dmahVar = dlzkVar3.c;
            if (dlzmVar != null) {
                fdujVarB = dlzmVar.b();
            } else {
                dmaw dmawVar2 = dlzkVar3.g;
                if (dmawVar2 == null) {
                    fdbq.c(str3);
                    dmawVar2 = null;
                }
                fdujVarB = dmawVar2.e;
            }
            dlzn dlznVar = dlzmVar;
            dmag dmagVar = new dmag(uri4, dlzlVar2.b, fdujVarB, dlzlVar2.c, i5, dlzlVar2.e, dlzlVar2.h, new dlzg(dlzkVar3, dlzlVar2, null), new dlzh(dlzkVar3, dlzlVar2, null));
            fcyh fcyhVar2 = (fcyh) dmahVar.a.b();
            fcyhVar2.getClass();
            fdjx fdjxVar2 = (fdjx) dmahVar.b.b();
            fdjxVar2.getClass();
            dlxh dlxhVar = (dlxh) dmahVar.c.b();
            dlxhVar.getClass();
            dlwq dlwqVar = (dlwq) dmahVar.d.b();
            dlwqVar.getClass();
            Optional optional = (Optional) dmahVar.e.b();
            optional.getClass();
            dlzkVar3.f = new dmaf(fcyhVar2, fdjxVar2, dlxhVar, dlwqVar, optional, dmagVar);
            dmaw dmawVar3 = dlzkVar3.g;
            if (dmawVar3 == null) {
                fdbq.c(str3);
                dmawVar3 = null;
            }
            Set setA = dlznVar != null ? dlznVar.a() : fcvq.a;
            dmaf dmafVar = dlzkVar3.f;
            if (dmafVar == null) {
                fdbq.c("fileAudioSink");
                dmafVar = null;
            }
            dmawVar3.getClass();
            dmafVar.getClass();
            dlzkVar3.e = new dlxt(dmawVar3, setA, dmafVar);
            dlxt dlxtVar2 = dlzkVar3.e;
            if (dlxtVar2 == null) {
                fdbq.c(str2);
                dlxtVar2 = null;
            }
            Object objA2 = dlxtVar2.a(dqcxVar);
            if (objA2 != obj) {
                objA2 = fctx.a;
            }
            if (objA2 != obj) {
                dlzkVar = dlzkVar3;
                uri = uri3;
                dqcxVar.a = uri;
                dqcxVar.b = dlzkVar;
                dqcxVar.e = 3;
                ekrw ekrwVarH3 = dlzk.a.h();
                ekrwVarH3.X(eksq.a, "HugoAudio");
                ((ekrd) ekrwVarH3.h("com/google/android/libraries/compose/audio/recorder/AudioRecorder", ConversationSuggestion.SUGGESTION_PROPERTY_CALENDAR_START_TIME, 71, "AudioRecorder.kt")).t("Starting AudioRecorder for %s", dlzkVar.d.a);
                dlxtVar = dlzkVar.e;
                if (dlxtVar == null) {
                }
                objC = dlxtVar.c(dqcxVar);
                if (objC != obj) {
                }
                if (objC != obj) {
                }
            }
        } catch (Exception e4) {
            e = e4;
            dlzkVar = dlzkVar3;
            ((ekrd) ((ekrd) d.j()).g(e).h("com/google/android/libraries/compose/voice/recorder/VoiceRecorder", str, 98, "VoiceRecorder.kt")).q("Unable to start voice recording.");
            dqcxVar.a = null;
            dqcxVar.b = null;
            dqcxVar.f = null;
            dqcxVar.e = 5;
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        dqdb dqdbVar;
        if (fcxyVar instanceof dqdb) {
            dqdbVar = (dqdb) fcxyVar;
            int i = dqdbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dqdbVar.c = i - Integer.MIN_VALUE;
            } else {
                dqdbVar = new dqdb(this, fcxyVar);
            }
        }
        Object obj = dqdbVar.a;
        Object obj2 = fcyl.a;
        int i2 = dqdbVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            dqdbVar.c = 1;
            if (e(dqdbVar) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        Duration duration = this.g.f;
        if (duration.compareTo(Duration.ZERO) <= 0) {
            ((ekrd) d.h().h("com/google/android/libraries/compose/voice/recorder/VoiceRecorder", "startTrackingAudioLevel", 137, "VoiceRecorder.kt")).q("Audio level polling is disabled by override.");
            return fctx.a;
        }
        this.i = fdil.d(this.f, null, null, new dqdc(this, duration, null), 3);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00e2, code lost:
    
        if (r2.a(r0) != r1) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0086 A[Catch: all -> 0x005c, Exception -> 0x005f, TryCatch #0 {Exception -> 0x005f, blocks: (B:21:0x0058, B:34:0x007e, B:36:0x0086, B:37:0x0089, B:32:0x0074), top: B:59:0x002a, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0089 A[Catch: all -> 0x005c, Exception -> 0x005f, TRY_LEAVE, TryCatch #0 {Exception -> 0x005f, blocks: (B:21:0x0058, B:34:0x007e, B:36:0x0086, B:37:0x0089, B:32:0x0074), top: B:59:0x002a, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [dlzk, int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) {
        dqdd dqddVar;
        Throwable th;
        dlzk dlzkVar;
        Uri uri;
        Uri uri2;
        if (fcxyVar instanceof dqdd) {
            dqddVar = (dqdd) fcxyVar;
            int i = dqddVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dqddVar.d = i - Integer.MIN_VALUE;
            } else {
                dqddVar = new dqdd(this, fcxyVar);
            }
        }
        Object objB = dqddVar.b;
        Object obj = fcyl.a;
        ?? r2 = dqddVar.d;
        try {
            try {
            } catch (Exception e) {
                ((ekrd) ((ekrd) d.j()).g(e).h("com/google/android/libraries/compose/voice/recorder/VoiceRecorder", "stopRecording", 123, "VoiceRecorder.kt")).q("Exception occurred while stopping VoiceRecorder, deleting output.");
                fdil.d(this.e, null, null, new dqdf(this, null), 3);
                dqddVar.a = null;
                dqddVar.d = 4;
            }
        } catch (Throwable th2) {
            dqddVar.a = th2;
            dqddVar.d = 5;
            if (r2.a(dqddVar) != obj) {
                th = th2;
            }
        }
        if (r2 == 0) {
            fctl.b(objB);
            dqddVar.d = 1;
            if (e(dqddVar) != obj) {
            }
            return obj;
        }
        if (r2 != 1) {
            if (r2 == 2) {
                dlzkVar = (dlzk) dqddVar.a;
                fctl.b(objB);
                if (((Boolean) objB).booleanValue()) {
                    ((ekrd) d.j().h("com/google/android/libraries/compose/voice/recorder/VoiceRecorder", "stopRecording", 115, "VoiceRecorder.kt")).q("No audio recorded, deleting output.");
                    fdil.d(this.e, null, null, new dqde(this, null), 3);
                    uri = null;
                } else {
                    uri = this.c;
                }
                dqddVar.a = uri;
                dqddVar.d = 3;
                if (dlzkVar.a(dqddVar) != obj) {
                    uri2 = uri;
                    this.c = null;
                    this.b = null;
                    return uri2;
                }
                return obj;
            }
            if (r2 == 3) {
                uri2 = (Uri) dqddVar.a;
                fctl.b(objB);
                this.c = null;
                this.b = null;
                return uri2;
            }
            if (r2 == 4) {
                fctl.b(objB);
                this.c = null;
                this.b = null;
                return null;
            }
            if (r2 != 5) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            th = (Throwable) dqddVar.a;
            fctl.b(objB);
            this.c = null;
            this.b = null;
            throw th;
        }
        fctl.b(objB);
        dlzkVar = this.b;
        if (dlzkVar == null) {
            throw new IllegalStateException("Not currently recording. ");
        }
        dqddVar.a = dlzkVar;
        dqddVar.d = 2;
        objB = dlzkVar.b(dqddVar);
        if (objB != obj) {
            if (((Boolean) objB).booleanValue()) {
            }
            dqddVar.a = uri;
            dqddVar.d = 3;
            if (dlzkVar.a(dqddVar) != obj) {
            }
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        dqdg dqdgVar;
        if (fcxyVar instanceof dqdg) {
            dqdgVar = (dqdg) fcxyVar;
            int i = dqdgVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dqdgVar.c = i - Integer.MIN_VALUE;
            } else {
                dqdgVar = new dqdg(this, fcxyVar);
            }
        }
        Object obj = dqdgVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dqdgVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fdlr fdlrVar = this.i;
            if (fdlrVar != null) {
                dqdgVar.c = 1;
                if (fdlw.a(fdlrVar, dqdgVar) == fcylVar) {
                    return fcylVar;
                }
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(obj);
        this.i = null;
        dqcw dqcwVar = this.a;
        fdue fdueVar = dqcwVar.a;
        dqcwVar.b = fdueVar.d();
        fdueVar.e();
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean f() {
        return this.b != null;
    }
}
