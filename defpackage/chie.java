package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import j$.time.Instant;
import j$.time.ZoneId;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chie implements cgxk {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/pipeline/sms/receive/RawSmsExtractor");
    private final alrj b;
    private final fcsu c;
    private final cogw d;
    private final cgxm e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chie(alrj alrjVar, fcsu fcsuVar, cogw cogwVar) {
        alrjVar.getClass();
        fcsuVar.getClass();
        cogwVar.getClass();
        this.b = alrjVar;
        this.c = fcsuVar;
        this.d = cogwVar;
        this.e = new cgxm("RawSmsExtractor");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final cgxm a() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(chij chijVar, fcxy fcxyVar) throws Throwable {
        chid chidVar;
        alqm alqmVar;
        chic chicVar;
        chij chijVar2;
        axls axlsVar;
        if (fcxyVar instanceof chid) {
            chidVar = (chid) fcxyVar;
            int i = chidVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chidVar.c = i - Integer.MIN_VALUE;
            } else {
                chidVar = new chid(this, fcxyVar);
            }
        }
        Object obj = chidVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chidVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            chic chicVar2 = chijVar.d;
            String str = chicVar2.f;
            axls axlsVar2 = new axls(str, chicVar2.g, chicVar2.h);
            alrj alrjVar = this.b;
            int i3 = chicVar2.b;
            fcsu fcsuVar = this.c;
            alqm alqmVarU = alrjVar.u(str, i3);
            awxo awxoVar = (awxo) fcsuVar.b();
            chidVar.d = chijVar;
            chidVar.e = chicVar2;
            chidVar.f = axlsVar2;
            chidVar.g = (alqk) alqmVarU;
            chidVar.c = 1;
            Object objG = awxoVar.g(i3, chidVar);
            if (objG == fcylVar) {
                return fcylVar;
            }
            alqmVar = alqmVarU;
            obj = objG;
            chicVar = chicVar2;
            chijVar2 = chijVar;
            axlsVar = axlsVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            alqk alqkVar = chidVar.g;
            axls axlsVar3 = chidVar.f;
            chic chicVar3 = chidVar.e;
            chij chijVar3 = chidVar.d;
            fctl.b(obj);
            alqmVar = alqkVar;
            chijVar2 = chijVar3;
            chicVar = chicVar3;
            axlsVar = axlsVar3;
        }
        awxn awxnVar = (awxn) obj;
        Instant instantF = this.d.f();
        if (instantF.atZone(ZoneId.systemDefault()).getYear() < 2025) {
            Instant instant = chicVar.j;
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "RawSmsExtractor");
            ((ekrd) ekrwVarJ.h("com/google/android/apps/messaging/shared/pipeline/sms/receive/RawSmsExtractor", "currentTimeWithErrorCorrection", 85, "RawSmsExtractor.kt")).D("Current time is before 2025; using SMS sent time as received time instead. Current time: %s. Sent time: %s", instantF, instant);
            instantF = instant;
        } else {
            instantF.getClass();
        }
        String str2 = chicVar.a;
        int i4 = chicVar.b;
        boolean z = chicVar.c;
        String str3 = chicVar.d;
        int i5 = chicVar.e;
        axlsVar.getClass();
        chjn chjnVar = new chjn(str2, i4, z, str3, i5, axlsVar);
        axcm axcmVarB = awxnVar.b();
        Instant instant2 = instantF;
        String str4 = chicVar.i;
        alqmVar.getClass();
        return new chik(chijVar2.a, chijVar2.b, chijVar2.c, new chia(axcmVarB, str4, alqmVar, chicVar.j, instant2, chicVar.k, chjnVar));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final /* synthetic */ Object c(Object obj, fcxy fcxyVar) {
        Object obj2;
        Object obj3 = (chil) obj;
        if (obj3 instanceof chij) {
            ekrw ekrwVarH = cgxj.a.h();
            ekrwVarH.X(eksq.a, "BuglePipeline");
            ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "Interceptor.kt");
            cgxm cgxmVar = this.e;
            int i = fdcj.a;
            ekrdVar.D("Running Interceptor %s. Subject is expected type %s", cgxmVar.a, new fdbi(chij.class).c());
            obj2 = obj3;
        } else {
            ekrw ekrwVarH2 = cgxj.a.h();
            ekrwVarH2.X(eksq.a, "BuglePipeline");
            ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", 110, "Interceptor.kt");
            cgxm cgxmVar2 = this.e;
            int i2 = fdcj.a;
            ekrdVar2.I("Skipping Interceptor %s. Expected type is %s but received subject of type %s", cgxmVar2.a, new fdbi(chij.class).c(), new fdbi(obj3.getClass()).c());
            obj2 = null;
        }
        chij chijVar = (chij) obj2;
        return chijVar == null ? obj3 : b(chijVar, fcxyVar);
    }
}
