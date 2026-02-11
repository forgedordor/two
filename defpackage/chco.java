package defpackage;

import android.net.Uri;
import androidx.car.app.hardware.info.EnergyProfile;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class chco implements cgxk {
    private final fcsu a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public chco(fcsu fcsuVar) {
        fcsuVar.getClass();
        this.a = fcsuVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cgxk
    public final cgxm a() {
        return new cgxm("RcsGroupInviteLinkUpdateLocalStateInterceptor");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: c(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgxk
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(chda chdaVar, fcxy fcxyVar) throws Throwable {
        chcn chcnVar;
        chda chdaVar2;
        audc audcVarA;
        chcz chczVar;
        if (fcxyVar instanceof chcn) {
            chcnVar = (chcn) fcxyVar;
            int i = chcnVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                chcnVar.c = i - Integer.MIN_VALUE;
            } else {
                chcnVar = new chcn(this, fcxyVar);
            }
        }
        Object obj = chcnVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = chcnVar.c;
        Uri uri = null;
        if (i2 == 0) {
            fctl.b(obj);
            if (chdaVar instanceof chcz) {
                ekrw ekrwVarH = cgxj.a.h();
                ekrwVarH.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", EnergyProfile.EVCONNECTOR_TYPE_OTHER, "Interceptor.kt");
                String str = new cgxm("RcsGroupInviteLinkUpdateLocalStateInterceptor").a;
                int i3 = fdcj.a;
                ekrdVar.D("Running Interceptor %s. Subject is expected type %s", str, new fdbi(chcz.class).c());
                chdaVar2 = chdaVar;
            } else {
                ekrw ekrwVarH2 = cgxj.a.h();
                ekrwVarH2.X(eksq.a, "BuglePipeline");
                ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/pipeline/Interceptor$Companion", "checkSubjectType", 110, "Interceptor.kt");
                String str2 = new cgxm("RcsGroupInviteLinkUpdateLocalStateInterceptor").a;
                int i4 = fdcj.a;
                ekrdVar2.I("Skipping Interceptor %s. Expected type is %s but received subject of type %s", str2, new fdbi(chcz.class).c(), new fdbi(chdaVar.getClass()).c());
                chdaVar2 = null;
            }
            chcz chczVar2 = (chcz) chdaVar2;
            if (chczVar2 == null) {
                return chdaVar;
            }
            eqdw eqdwVar = chczVar2.b;
            if (fdbq.f(eqdwVar, eqdu.a)) {
                aude audeVarA = audd.a((audb) audc.c.createBuilder());
                awsn awsnVar = (awsn) awso.a.createBuilder();
                awsnVar.getClass();
                awsp.b(chczVar2.a.b.a(), awsnVar);
                audeVarA.e(awsp.a(awsnVar));
                audeVarA.h();
                audcVarA = audeVarA.a();
            } else {
                if (!(eqdwVar instanceof eqdv)) {
                    throw new fctg();
                }
                aude audeVarA2 = audd.a((audb) audc.c.createBuilder());
                awsn awsnVar2 = (awsn) awso.a.createBuilder();
                awsnVar2.getClass();
                awsp.b(chczVar2.a.b.a(), awsnVar2);
                audeVarA2.e(awsp.a(awsnVar2));
                String string = ((eqdv) eqdwVar).a.toString();
                string.getClass();
                audeVarA2.f(string);
                audcVarA = audeVarA2.a();
            }
            awnf awnfVar = (awnf) this.a.b();
            List listB = fcva.b(audcVarA);
            chcnVar.d = chczVar2;
            chcnVar.c = 1;
            Object objS = awnfVar.s(listB, chcnVar);
            if (objS == fcylVar) {
                return fcylVar;
            }
            obj = objS;
            chczVar = chczVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            chczVar = chcnVar.d;
            fctl.b(obj);
        }
        Object obj2 = ((Map) obj).get(chczVar.a.b);
        if (obj2 == null) {
            throw new IllegalStateException("group token is absent");
        }
        eqdw eqdwVar2 = chczVar.b;
        awpz awpzVar = (awpz) obj2;
        if (!fdbq.f(eqdwVar2, eqdu.a)) {
            if (!(eqdwVar2 instanceof eqdv)) {
                throw new fctg();
            }
            String string2 = ((eqdv) eqdwVar2).a.toString();
            string2.getClass();
            uri = Uri.parse(string2);
        }
        return !fdbq.f(((awmt) awpzVar.b.d).j, uri) ? new chcu() : new chcv(eqdwVar2);
    }
}
