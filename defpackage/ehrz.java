package defpackage;

import android.app.Application;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* compiled from: PG */
/* loaded from: classes5.dex */
public final class ehrz implements eyif {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ehry a(Application application, ScheduledExecutorService scheduledExecutorService, dbys dbysVar, ehrw ehrwVar) {
        int i;
        int i2;
        List list = dbyl.m;
        dbyi dbyiVar = new dbyi(application, "STREAMZ_TIKTOK");
        dbyiVar.b(eyek.UNMETERED_OR_DAILY);
        eyfb eyfbVar = eyfb.g;
        dbyiVar.h = dbysVar;
        dbyiVar.i = eyfbVar;
        if ((dbysVar.b & 2) != 0) {
            dbyr dbyrVar = dbysVar.d;
            if (dbyrVar == null) {
                dbyrVar = dbyr.a;
            }
            if ((dbyrVar.b & 1) != 0) {
                double d = dbyrVar.c;
                if (d < 0.0d || d > 1.0d) {
                }
            }
            dbyn dbynVar = (dbyn) dbysVar.toBuilder();
            dbyo dbyoVar = (dbyo) dbyp.a.createBuilder();
            dbyoVar.copyOnWrite();
            dbyp dbypVar = (dbyp) dbyoVar.instance;
            dbypVar.b |= 1;
            dbypVar.c = 0.0d;
            dbynVar.copyOnWrite();
            dbys dbysVar2 = (dbys) dbynVar.instance;
            dbyp dbypVar2 = (dbyp) dbyoVar.build();
            dbypVar2.getClass();
            dbysVar2.c = dbypVar2;
            dbysVar2.b |= 1;
            dbyq dbyqVar = (dbyq) dbyr.a.createBuilder();
            dbyqVar.copyOnWrite();
            dbyr dbyrVar2 = (dbyr) dbyqVar.instance;
            dbyrVar2.b |= 1;
            dbyrVar2.c = 0.0d;
            dbynVar.copyOnWrite();
            dbys dbysVar3 = (dbys) dbynVar.instance;
            dbyr dbyrVar3 = (dbyr) dbyqVar.build();
            dbyrVar3.getClass();
            dbysVar3.d = dbyrVar3;
            dbysVar3.b |= 2;
            dbyiVar.h = (dbys) dbynVar.build();
        } else if ((dbysVar.b & 1) != 0) {
            dbyp dbypVar3 = dbysVar.c;
            if (dbypVar3 == null) {
                dbypVar3 = dbyp.a;
            }
            int i3 = dbypVar3.b;
            if ((i3 & 1) != 0) {
                double d2 = dbypVar3.c;
                if (d2 < 0.0d || d2 > 1.0d || (i = dbypVar3.d) <= 0 || ((i3 & 4) != 0 && ((i2 = dbypVar3.e) <= 0 || i2 > i))) {
                }
            }
            dbyn dbynVar2 = (dbyn) dbysVar.toBuilder();
            dbyo dbyoVar2 = (dbyo) dbyp.a.createBuilder();
            dbyoVar2.copyOnWrite();
            dbyp dbypVar4 = (dbyp) dbyoVar2.instance;
            dbypVar4.b |= 1;
            dbypVar4.c = 0.0d;
            dbynVar2.copyOnWrite();
            dbys dbysVar22 = (dbys) dbynVar2.instance;
            dbyp dbypVar22 = (dbyp) dbyoVar2.build();
            dbypVar22.getClass();
            dbysVar22.c = dbypVar22;
            dbysVar22.b |= 1;
            dbyq dbyqVar2 = (dbyq) dbyr.a.createBuilder();
            dbyqVar2.copyOnWrite();
            dbyr dbyrVar22 = (dbyr) dbyqVar2.instance;
            dbyrVar22.b |= 1;
            dbyrVar22.c = 0.0d;
            dbynVar2.copyOnWrite();
            dbys dbysVar32 = (dbys) dbynVar2.instance;
            dbyr dbyrVar32 = (dbyr) dbyqVar2.build();
            dbyrVar32.getClass();
            dbysVar32.d = dbyrVar32;
            dbysVar32.b |= 2;
            dbyiVar.h = (dbys) dbynVar2.build();
        } else if (eyfbVar == eyfb.a) {
            dbyn dbynVar22 = (dbyn) dbysVar.toBuilder();
            dbyo dbyoVar22 = (dbyo) dbyp.a.createBuilder();
            dbyoVar22.copyOnWrite();
            dbyp dbypVar42 = (dbyp) dbyoVar22.instance;
            dbypVar42.b |= 1;
            dbypVar42.c = 0.0d;
            dbynVar22.copyOnWrite();
            dbys dbysVar222 = (dbys) dbynVar22.instance;
            dbyp dbypVar222 = (dbyp) dbyoVar22.build();
            dbypVar222.getClass();
            dbysVar222.c = dbypVar222;
            dbysVar222.b |= 1;
            dbyq dbyqVar22 = (dbyq) dbyr.a.createBuilder();
            dbyqVar22.copyOnWrite();
            dbyr dbyrVar222 = (dbyr) dbyqVar22.instance;
            dbyrVar222.b |= 1;
            dbyrVar222.c = 0.0d;
            dbynVar22.copyOnWrite();
            dbys dbysVar322 = (dbys) dbynVar22.instance;
            dbyr dbyrVar322 = (dbyr) dbyqVar22.build();
            dbyrVar322.getClass();
            dbysVar322.d = dbyrVar322;
            dbysVar322.b |= 2;
            dbyiVar.h = (dbys) dbynVar22.build();
        }
        ecod ecodVar = new ecod(dbyiVar.c(), "STREAMZ_TIKTOK");
        if ((dbysVar.b & 2) != 0) {
            dbyr dbyrVar4 = dbysVar.d;
            if (dbyrVar4 == null) {
                dbyrVar4 = dbyr.a;
            }
            ehrwVar.a(dbyrVar4.c, application.getPackageName(), "present");
        } else {
            dbyr dbyrVar5 = dbysVar.d;
            if (dbyrVar5 == null) {
                dbyrVar5 = dbyr.a;
            }
            ehrwVar.a(dbyrVar5.c, application.getPackageName(), "absent");
        }
        return new ehry(scheduledExecutorService, ecodVar, application);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsu
    public final /* bridge */ /* synthetic */ Object b() {
        throw null;
    }
}
