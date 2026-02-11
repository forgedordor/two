package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;
import j$.time.Instant;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chfk implements cgxk {
    private final atau a;
    private final cogw b;
    private final awjh c;
    private final cgxm d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chfk(atau atauVar, cogw cogwVar, awjh awjhVar) {
        atauVar.getClass();
        cogwVar.getClass();
        awjhVar.getClass();
        this.a = atauVar;
        this.b = cogwVar;
        this.c = awjhVar;
        this.d = new cgxm("OpaqueDataGeneratorInterceptor");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final cgxm a() {
        return this.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgxk
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(chfs chfsVar, fcxy fcxyVar) throws Throwable {
        chfj chfjVar;
        chfs chfsVar2;
        chfr chfrVar;
        evvp evvpVarB;
        auhh auhhVarA;
        chfr chfrVar2;
        auhh auhhVar;
        if (fcxyVar instanceof chfj) {
            chfjVar = (chfj) fcxyVar;
            int i = chfjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chfjVar.c = i - Integer.MIN_VALUE;
            } else {
                chfjVar = new chfj(this, fcxyVar);
            }
        }
        Object obj = chfjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chfjVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            if (chfsVar instanceof chfr) {
                ekrw ekrwVarH = cgxj.a.h();
                ekrwVarH.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "Interceptor.kt");
                cgxm cgxmVar = this.d;
                int i3 = fdcj.a;
                ekrdVar.D("Running Interceptor %s. Subject is expected type %s", cgxmVar.a, new fdbi(chfr.class).c());
                chfsVar2 = chfsVar;
            } else {
                ekrw ekrwVarH2 = cgxj.a.h();
                ekrwVarH2.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", 110, "Interceptor.kt");
                cgxm cgxmVar2 = this.d;
                int i4 = fdcj.a;
                ekrdVar2.I("Skipping Interceptor %s. Expected type is %s but received subject of type %s", cgxmVar2.a, new fdbi(chfr.class).c(), new fdbi(chfsVar.getClass()).c());
                chfsVar2 = null;
            }
            chfrVar = (chfr) chfsVar2;
            if (chfrVar == null) {
                return chfsVar;
            }
            if (chfrVar.b.c != null) {
                return chfrVar;
            }
            Instant instantF = this.b.f();
            instantF.getClass();
            evvpVarB = evxd.b(instantF);
            auhhVarA = auhg.a((auhe) auhf.a.createBuilder());
            chft chftVar = chfrVar.a;
            auhhVarA.b(chftVar.g.f());
            Object objFM = this.a.fM(chftVar.h);
            objFM.getClass();
            auhhVarA.e((auib) objFM);
            if (chftVar.f.a.e()) {
                auhm auhmVar = (auhm) auhn.a.createBuilder();
                auhmVar.getClass();
                auho.b(evvpVarB, auhmVar);
                auhhVarA.c(auho.a(auhmVar));
            } else {
                chfg chfgVar = chftVar.e;
                if (chfgVar instanceof chfd) {
                    auhp auhpVar = (auhp) auhq.a.createBuilder();
                    auhpVar.getClass();
                    auhhVarA.d(auhr.a(auhpVar));
                } else if (chfgVar instanceof chff) {
                    awjh awjhVar = this.c;
                    chfjVar.d = chfrVar;
                    chfjVar.e = evvpVarB;
                    chfjVar.f = auhhVarA;
                    chfjVar.g = auhhVarA;
                    chfjVar.c = 1;
                    Object objE = awjhVar.e(chftVar.c, chfjVar);
                    if (objE == fcylVar) {
                        return fcylVar;
                    }
                    chfrVar2 = chfrVar;
                    obj = objE;
                    auhhVar = auhhVarA;
                }
            }
            return new chfr(chfrVar.a, chem.a(chfrVar.b, null, null, auhhVarA.a(), 3));
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        auhhVarA = chfjVar.g;
        auhhVar = chfjVar.f;
        evvpVarB = chfjVar.e;
        chfrVar2 = chfjVar.d;
        fctl.b(obj);
        awja awjaVar = ((awjb) obj).b;
        awja awjaVar2 = awja.c;
        augt augtVar = (augt) augu.a.createBuilder();
        augtVar.getClass();
        boolean z = awjaVar == awjaVar2;
        augtVar.copyOnWrite();
        augu auguVar = (augu) augtVar.instance;
        auguVar.b |= 2;
        auguVar.d = z;
        evvpVarB.getClass();
        augtVar.copyOnWrite();
        augu auguVar2 = (augu) augtVar.instance;
        auguVar2.c = evvpVarB;
        auguVar2.b |= 1;
        evsn evsnVarBuild = augtVar.build();
        evsnVarBuild.getClass();
        auhe auheVar = auhhVarA.a;
        auheVar.copyOnWrite();
        auhf auhfVar = (auhf) auheVar.instance;
        auhf auhfVar2 = auhf.a;
        auhfVar.d = (augu) evsnVarBuild;
        auhfVar.c = 2;
        chfrVar = chfrVar2;
        auhhVarA = auhhVar;
        return new chfr(chfrVar.a, chem.a(chfrVar.b, null, null, auhhVarA.a(), 3));
    }
}
