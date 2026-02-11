package defpackage;

import android.content.Context;
import android.util.Base64;
import j$.time.Instant;
import j$.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ahwx implements cdfg {
    public final Context a;
    public final fcsu b;
    private final fcsu c;
    private final fdjx d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ahwx(fcsu fcsuVar, Context context, fdjx fdjxVar, fcsu fcsuVar2) {
        fcsuVar.getClass();
        context.getClass();
        fdjxVar.getClass();
        fcsuVar2.getClass();
        this.c = fcsuVar;
        this.a = context;
        this.d = fdjxVar;
        this.b = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final String f(ahto ahtoVar) {
        Instant instant;
        UUID uuid = ahtoVar.a;
        String strEncodeToString = Base64.encodeToString(cobs.d(uuid), 2);
        String strName = ahtoVar.b.name();
        String strName2 = ahtoVar.c.name();
        Instant instantTruncatedTo = ahtoVar.d.truncatedTo(ChronoUnit.SECONDS);
        Instant instant2 = ahtoVar.e;
        String str = null;
        Instant instantTruncatedTo2 = instant2 != null ? instant2.truncatedTo(ChronoUnit.SECONDS) : null;
        aiaa aiaaVar = ahtoVar.f;
        if (aiaaVar != null) {
            String str2 = aiaaVar.d;
            evvp evvpVar = aiaaVar.e;
            if (evvpVar == null) {
                evvpVar = evvp.a;
            }
            evvo evvoVar = (evvo) evvpVar.toBuilder();
            evvoVar.copyOnWrite();
            ((evvp) evvoVar.instance).c = 0;
            evsn evsnVarBuild = evvoVar.build();
            evsnVarBuild.getClass();
            instant = instantTruncatedTo2;
            str = "backupId: [" + str2 + "], backupTimestamp: [" + evxd.d((evvp) evsnVarBuild) + ", schemaVersion: [" + aiaaVar.c + "], minBackupSchemaVersion: [" + aiaaVar.f + "], restoreWorkflowVersion: [" + aiaaVar.g + "]";
        } else {
            instant = instantTruncatedTo2;
        }
        return "{sessionId = [" + uuid + "], sessionId64 = [" + strEncodeToString + "], feature = [" + strName + "], status = [" + strName2 + "], startTime = [" + instantTruncatedTo + "], finishTime = [" + instant + "], dbMetaData = [" + str + "]";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) {
        ahwq ahwqVar;
        StringBuilder sb;
        if (fcxyVar instanceof ahwq) {
            ahwqVar = (ahwq) fcxyVar;
            int i = ahwqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahwqVar.c = i - Integer.MIN_VALUE;
            } else {
                ahwqVar = new ahwq(this, fcxyVar);
            }
        }
        Object obj = ahwqVar.a;
        Object obj2 = fcyl.a;
        int i2 = ahwqVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Section: RestoreWorkflow\n");
            ahwqVar.d = sb2;
            ahwqVar.c = 1;
            Object objE = e(ahwqVar);
            if (objE == obj2) {
                return obj2;
            }
            sb = sb2;
            obj = objE;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sb = ahwqVar.d;
            fctl.b(obj);
        }
        for (cdff cdffVar : (List) obj) {
            sb.append(cdffVar.a() + ": " + cdffVar.b() + "\n");
        }
        String string = sb.toString();
        string.getClass();
        return string;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdfg
    public final eiju b() {
        return auvw.c(this.d, fcyi.a, fdjz.a, new ahwu(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdfg
    public final eiju c() {
        return auvw.c(this.d, fcyi.a, fdjz.a, new ahwv(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cdfg
    public final eiju d() {
        return auvw.c(this.d, fcyi.a, fdjz.a, new ahww(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0128 A[LOOP:0: B:27:0x0122->B:29:0x0128, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) {
        ahwr ahwrVar;
        fcww fcwwVar;
        fcww fcwwVar2;
        fcww fcwwVar3;
        fcww fcwwVar4;
        fcww fcwwVar5;
        fcww fcwwVar6;
        if (fcxyVar instanceof ahwr) {
            ahwrVar = (ahwr) fcxyVar;
            int i = ahwrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahwrVar.c = i - Integer.MIN_VALUE;
            } else {
                ahwrVar = new ahwr(this, fcxyVar);
            }
        }
        Object objI = ahwrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ahwrVar.c;
        if (i2 == 0) {
            fctl.b(objI);
            fcwwVar = new fcww((byte[]) null);
            ahwd ahwdVar = (ahwd) this.c.b();
            ahwrVar.d = fcwwVar;
            ahwrVar.e = fcwwVar;
            ahwrVar.f = fcwwVar;
            ahwrVar.c = 1;
            objI = ahwdVar.i(ahwrVar);
            if (objI != fcylVar) {
                fcwwVar2 = fcwwVar;
                fcwwVar3 = fcwwVar2;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fcwwVar5 = ahwrVar.f;
            fcwwVar6 = ahwrVar.e;
            fcwwVar4 = ahwrVar.d;
            fctl.b(objI);
            cdew cdewVar = new cdew();
            cdewVar.b("restore_workflow_inactive_execution_count");
            cdewVar.c(String.valueOf(((List) objI).size()));
            fcwwVar6.add(cdewVar.a());
            List<ahto> listAl = fcva.al(fcva.am((Iterable) objI, 100), new ahwt());
            ArrayList arrayList = new ArrayList(fcva.p(listAl, 10));
            for (ahto ahtoVar : listAl) {
                cdew cdewVar2 = new cdew();
                cdewVar2.b("restore_workflow_inactive_execution");
                cdewVar2.c(f(ahtoVar));
                arrayList.add(cdewVar2.a());
            }
            fcwwVar5.addAll(arrayList);
            return fcva.a(fcwwVar4);
        }
        fcww fcwwVar7 = ahwrVar.f;
        fcwwVar2 = ahwrVar.e;
        fcww fcwwVar8 = ahwrVar.d;
        fctl.b(objI);
        fcwwVar3 = fcwwVar7;
        fcwwVar = fcwwVar8;
        cdew cdewVar3 = new cdew();
        cdewVar3.b("restore_workflow_active_execution_count");
        cdewVar3.c(String.valueOf(((List) objI).size()));
        fcwwVar2.add(cdewVar3.a());
        List<ahto> listAl2 = fcva.al(fcva.am((Iterable) objI, 100), new ahws());
        ArrayList arrayList2 = new ArrayList(fcva.p(listAl2, 10));
        for (ahto ahtoVar2 : listAl2) {
            cdew cdewVar4 = new cdew();
            cdewVar4.b("restore_workflow_active_execution");
            cdewVar4.c(f(ahtoVar2));
            arrayList2.add(cdewVar4.a());
        }
        fcwwVar3.addAll(arrayList2);
        ahwd ahwdVar2 = (ahwd) this.c.b();
        ahwrVar.d = fcwwVar;
        ahwrVar.e = fcwwVar2;
        ahwrVar.f = fcwwVar2;
        ahwrVar.c = 2;
        objI = ahwdVar2.j(ahwrVar);
        if (objI != fcylVar) {
            fcwwVar4 = fcwwVar;
            fcwwVar5 = fcwwVar2;
            fcwwVar6 = fcwwVar5;
            cdew cdewVar5 = new cdew();
            cdewVar5.b("restore_workflow_inactive_execution_count");
            cdewVar5.c(String.valueOf(((List) objI).size()));
            fcwwVar6.add(cdewVar5.a());
            List<ahto> listAl3 = fcva.al(fcva.am((Iterable) objI, 100), new ahwt());
            ArrayList arrayList3 = new ArrayList(fcva.p(listAl3, 10));
            while (r14.hasNext()) {
            }
            fcwwVar5.addAll(arrayList3);
            return fcva.a(fcwwVar4);
        }
        return fcylVar;
    }
}
