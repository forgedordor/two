package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dlzk {
    public static final ekrg a = ekrg.c("com/google/android/libraries/compose/audio/recorder/AudioRecorder");
    public final dmaz b;
    public final dmah c;
    public final dlzl d;
    public dlxt e;
    public dmaf f;
    public dmaw g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dlzk(dmaz dmazVar, dmah dmahVar, dlzl dlzlVar) {
        this.b = dmazVar;
        this.c = dmahVar;
        this.d = dlzlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object a(fcxy fcxyVar) throws Throwable {
        ekrw ekrwVarH = a.h();
        ekrwVarH.X(eksq.a, "HugoAudio");
        ((ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/recorder/AudioRecorder", "release", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "AudioRecorder.kt")).t("Releasing AudioRecorder for %s", this.d.a);
        dlxt dlxtVar = this.e;
        if (dlxtVar == null) {
            fdbq.c("audioGraph");
            dlxtVar = null;
        }
        Object objB = dlxtVar.b(fcxyVar);
        return objB == fcyl.a ? objB : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        dlzj dlzjVar;
        if (fcxyVar instanceof dlzj) {
            dlzjVar = (dlzj) fcxyVar;
            int i = dlzjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dlzjVar.c = i - Integer.MIN_VALUE;
            } else {
                dlzjVar = new dlzj(this, fcxyVar);
            }
        }
        Object obj = dlzjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = dlzjVar.c;
        dmaf dmafVar = null;
        if (i2 == 0) {
            fctl.b(obj);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "HugoAudio");
            ((ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/recorder/AudioRecorder", "stop", 94, "AudioRecorder.kt")).t("Stopping AudioRecorder for %s", this.d.a);
            dlxt dlxtVar = this.e;
            if (dlxtVar == null) {
                fdbq.c("audioGraph");
                dlxtVar = null;
            }
            dlzjVar.c = 1;
            Object objA = dlxtVar.a.a(dlzjVar);
            if (objA != fcylVar) {
                objA = fctx.a;
            }
            if (objA != fcylVar) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return obj;
        }
        fctl.b(obj);
        dmaf dmafVar2 = this.f;
        if (dmafVar2 == null) {
            fdbq.c("fileAudioSink");
        } else {
            dmafVar = dmafVar2;
        }
        dlzjVar.c = 2;
        Object objHJ = ((fdme) dmafVar.g).hJ(dlzjVar);
        return objHJ == fcylVar ? fcylVar : objHJ;
    }
}
