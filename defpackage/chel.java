package defpackage;

import androidx.car.app.hardware.info.EnergyProfile;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chel implements cgxk {
    private final awlc a;
    private final cgxm b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chel(awlc awlcVar) {
        awlcVar.getClass();
        this.a = awlcVar;
        this.b = new cgxm("BroadcastPipelineResultInterceptor");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final cgxm a() {
        return this.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgxk
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(chfs chfsVar, fcxy fcxyVar) throws Throwable {
        cheg chegVar;
        chfs chfsVar2;
        Object obj;
        if (fcxyVar instanceof cheg) {
            chegVar = (cheg) fcxyVar;
            int i = chegVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                chegVar.d = i - Integer.MIN_VALUE;
            } else {
                chegVar = new cheg(this, fcxyVar);
            }
        }
        Object obj2 = chegVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = chegVar.d;
        if (i2 != 0) {
            if (i2 == 1) {
                obj = chegVar.a;
            } else {
                if (i2 != 2 && i2 != 3 && i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj3 = chegVar.a;
                obj = (chfq) obj3;
            }
            fctl.b(obj2);
            return obj;
        }
        fctl.b(obj2);
        chfi chfiVar = chfsVar.a().a;
        if (chfsVar instanceof chfq) {
            ekrw ekrwVarH = cgxj.a.h();
            ekrwVarH.X(eksq.a, "BuglePipeline");
            ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "Interceptor.kt");
            cgxm cgxmVar = this.b;
            int i3 = fdcj.a;
            ekrdVar.D("Running Interceptor %s. Subject is expected type %s", cgxmVar.a, new fdbi(chfq.class).c());
            chfsVar2 = chfsVar;
        } else {
            ekrw ekrwVarH2 = cgxj.a.h();
            ekrwVarH2.X(eksq.a, "BuglePipeline");
            ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", 110, "Interceptor.kt");
            cgxm cgxmVar2 = this.b;
            int i4 = fdcj.a;
            ekrdVar2.I("Skipping Interceptor %s. Expected type is %s but received subject of type %s", cgxmVar2.a, new fdbi(chfq.class).c(), new fdbi(chfsVar.getClass()).c());
            chfsVar2 = null;
        }
        chfq chfqVar = (chfq) chfsVar2;
        if (chfqVar == null) {
            awlc awlcVar = this.a;
            cheh chehVar = new cheh(chfiVar, null);
            chegVar.a = chfsVar;
            chegVar.d = 1;
            if (awlcVar.b(chehVar, chegVar) != fcylVar) {
                return chfsVar;
            }
        } else {
            int i5 = chfqVar.a;
            if (i5 == -1) {
                awlc awlcVar2 = this.a;
                chej chejVar = new chej(chfiVar, null);
                chegVar.a = chfqVar;
                chegVar.d = 3;
                if (awlcVar2.b(chejVar, chegVar) != fcylVar) {
                }
            } else if (i5 != 0) {
                awlc awlcVar3 = this.a;
                chek chekVar = new chek(chfiVar, chfqVar, null);
                chegVar.a = chfqVar;
                chegVar.d = 4;
                if (awlcVar3.b(chekVar, chegVar) != fcylVar) {
                    return chfqVar;
                }
            } else {
                awlc awlcVar4 = this.a;
                chei cheiVar = new chei(chfiVar, null);
                chegVar.a = chfqVar;
                chegVar.d = 2;
                if (awlcVar4.b(cheiVar, chegVar) != fcylVar) {
                }
            }
        }
        return fcylVar;
    }
}
