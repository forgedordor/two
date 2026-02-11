package defpackage;

import android.content.Context;
import androidx.car.app.hardware.info.EnergyProfile;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chhx implements cgxk {
    public final aydh a;
    private final fcyh b;
    private final Context c;
    private final aypv d;
    private final cggg e;
    private final cgxm f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chhx(aydh aydhVar, fcyh fcyhVar, Context context, aypv aypvVar, cggg cgggVar) {
        aydhVar.getClass();
        fcyhVar.getClass();
        context.getClass();
        aypvVar.getClass();
        cgggVar.getClass();
        this.a = aydhVar;
        this.b = fcyhVar;
        this.c = context;
        this.d = aypvVar;
        this.e = cgggVar;
        this.f = new cgxm("LaunchActionsForReceiveSms");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final cgxm a() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgxk
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(chil chilVar, fcxy fcxyVar) throws Throwable {
        chhv chhvVar;
        chil chilVar2;
        if (fcxyVar instanceof chhv) {
            chhvVar = (chhv) fcxyVar;
            int i = chhvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chhvVar.c = i - Integer.MIN_VALUE;
            } else {
                chhvVar = new chhv(this, fcxyVar);
            }
        }
        Object obj = chhvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chhvVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            chif chifVar = chhvVar.d;
            fctl.b(obj);
            return chifVar;
        }
        fctl.b(obj);
        if (chilVar instanceof chif) {
            ekrw ekrwVarH = cgxj.a.h();
            ekrwVarH.X(eksq.a, "BuglePipeline");
            ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "Interceptor.kt");
            cgxm cgxmVar = this.f;
            int i3 = fdcj.a;
            ekrdVar.D("Running Interceptor %s. Subject is expected type %s", cgxmVar.a, new fdbi(chif.class).c());
            chilVar2 = chilVar;
        } else {
            ekrw ekrwVarH2 = cgxj.a.h();
            ekrwVarH2.X(eksq.a, "BuglePipeline");
            ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", 110, "Interceptor.kt");
            cgxm cgxmVar2 = this.f;
            int i4 = fdcj.a;
            ekrdVar2.I("Skipping Interceptor %s. Expected type is %s but received subject of type %s", cgxmVar2.a, new fdbi(chif.class).c(), new fdbi(chilVar.getClass()).c());
            chilVar2 = null;
        }
        chif chifVar2 = (chif) chilVar2;
        if (chifVar2 == null) {
            return chilVar;
        }
        if (chifVar2.f.g != null) {
            if (!craf.i(this.c)) {
                this.d.b(2).w(0L);
            }
            this.e.b();
            fcyh fcyhVar = this.b;
            chhw chhwVar = new chhw(this, chifVar2, null);
            chhvVar.d = chifVar2;
            chhvVar.c = 1;
            if (eicj.a(fcyhVar, chhwVar, chhvVar) == fcylVar) {
                return fcylVar;
            }
        }
        return chifVar2;
    }
}
