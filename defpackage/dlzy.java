package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dlzy extends fcyz implements fdat {
    int a;
    final /* synthetic */ dmaf b;
    final /* synthetic */ fdjc c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dlzy(dmaf dmafVar, fdjc fdjcVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = dmafVar;
        this.c = fdjcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dlzy) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0076, code lost:
    
        if (r11.e(r10) == r0) goto L19;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        try {
            if (i == 0) {
                fctl.b(obj);
                dmaf dmafVar = this.b;
                fdrw fdrwVar = new fdrw(new fdvl(dmafVar.h, new dlzu(this.c, null)), new dlzv(null));
                dlzw dlzwVar = new dlzw(dmafVar);
                this.a = 1;
                if (fdrwVar.a(dlzwVar, this) == fcylVar) {
                }
                return fcylVar;
            }
            if (i != 1) {
                fctl.b(obj);
                return fctx.a;
            }
            fctl.b(obj);
            ekrw ekrwVarE = dmaf.a.e();
            ekrwVarE.X(eksq.a, "HugoAudio");
            ekrd ekrdVar = (ekrd) ekrwVarE.h("com/google/android/libraries/compose/audio/sink/FileAudioSink$launchInputCoroutine$job$1", "invokeSuspend", 97, "FileAudioSink.kt");
            dmaf dmafVar2 = this.b;
            ekrdVar.t("Reached end of input flow for %s", dmafVar2.f.a);
            dlwv dlwvVar = dmafVar2.i;
            if (dlwvVar == null) {
                fdbq.c("encoder");
                dlwvVar = null;
            }
            this.a = 2;
        } catch (CancellationException unused) {
            ekrw ekrwVarH = dmaf.a.h();
            ekrwVarH.X(eksq.a, "HugoAudio");
            ((ekrd) ekrwVarH.h("com/google/android/libraries/compose/audio/sink/FileAudioSink$launchInputCoroutine$job$1", "invokeSuspend", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "FileAudioSink.kt")).q("Input job cancelled.");
            return fctx.a;
        } catch (Exception e) {
            ekrw ekrwVarJ = dmaf.a.j();
            ekrwVarJ.X(eksq.a, "HugoAudio");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/libraries/compose/audio/sink/FileAudioSink$launchInputCoroutine$job$1", "invokeSuspend", 103, "FileAudioSink.kt")).q("Unexpected error when encoding input data.");
            dmaf dmafVar3 = this.b;
            fdil.d(dmafVar3.b, null, null, new dlzx(dmafVar3, e, null), 3);
            return fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dlzy(this.b, this.c, fcxyVar);
    }
}
