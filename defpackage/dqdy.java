package defpackage;

import com.google.android.apps.messaging.R;
import j$.time.Duration;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dqdy extends fcyz implements fdap {
    int a;
    final /* synthetic */ dqee b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dqdy(dqee dqeeVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.b = dqeeVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0099, code lost:
    
        if (r6 == r0) goto L22;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            dqee dqeeVar = this.b;
            fduf fdufVar = dqeeVar.m;
            if (!(fdufVar.c() instanceof dqdm) && !(fdufVar.c() instanceof dqdl)) {
                ((ekrd) dqee.a.j().h("com/google/android/libraries/compose/voice/recorder/VoiceRecordingManager$startRecording$2", "invokeSuspend", 103, "VoiceRecordingManager.kt")).t("Cannot start recording while in state '%s'", fdufVar.c());
                return false;
            }
            dqeeVar.j();
            dqeeVar.f.a();
            Duration duration = Duration.ZERO;
            duration.getClass();
            fdufVar.f(new dqdn(duration));
            fdlr fdlrVar = dqeeVar.l;
            if (fdlrVar != null) {
                this.a = 1;
                if (fdlw.a(fdlrVar, this) != fcylVar) {
                }
                return fcylVar;
            }
        } else {
            if (i != 1 && i != 2) {
                fctl.b(obj);
                Boolean bool = (Boolean) obj;
                if (!bool.booleanValue()) {
                    this.b.k(R.string.audio_recording_start_failed);
                }
                return bool;
            }
            fctl.b(obj);
        }
        dqee dqeeVar2 = this.b;
        dqeeVar2.f.b();
        dqeeVar2.k = dqeeVar2.d.a();
        dqdv dqdvVar = new dqdv(dqeeVar2, null);
        dqdw dqdwVar = new dqdw(dqeeVar2, null);
        dqdx dqdxVar = new dqdx(dqeeVar2, null);
        this.a = 3;
        obj = dqeeVar2.c.b(dqdvVar, dqdwVar, dqdxVar, this);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new dqdy(this.b, (fcxy) obj).b(fctx.a);
    }
}
