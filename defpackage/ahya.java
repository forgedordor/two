package defpackage;

import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ahya {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/restore/impl/CommonRestoreFunctions");
    private final fcsu b;
    private final ahzu c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ahya(fcsu fcsuVar, ahzv ahzvVar) {
        fcsuVar.getClass();
        ahzvVar.getClass();
        this.b = fcsuVar;
        this.c = ahzvVar.a(a, null, null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final enzc a(ahto ahtoVar, int i) {
        aiaa aiaaVar = ahtoVar.f;
        if (aiaaVar != null) {
            if (aiaaVar.c > 150) {
                return enzc.BACKUP_SCHEMA_OUT_OF_DATE;
            }
            if (i < aiaaVar.g) {
                return enzc.RESTORE_WORKFLOW_OUT_OF_DATE;
            }
            throw new IllegalStateException("App update required but both backup DB schema and workflow version are up to date");
        }
        throw new IllegalStateException("No backup database metadata found for [" + ahtoVar.a + "]");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(UUID uuid, aiaa aiaaVar, fcxy fcxyVar) throws Throwable {
        ahxz ahxzVar;
        if (fcxyVar instanceof ahxz) {
            ahxzVar = (ahxz) fcxyVar;
            int i = ahxzVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ahxzVar.c = i - Integer.MIN_VALUE;
            } else {
                ahxzVar = new ahxz(this, fcxyVar);
            }
        }
        Object obj = ahxzVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ahxzVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            long j = aiaaVar.f;
            ahzu ahzuVar = this.c;
            ahzuVar.h("Backup database schema out of date: %s", Boolean.valueOf(j > 150));
            if (j <= 150) {
                return false;
            }
            ahzuVar.h("Could not proceed with restore after app update [%s]", uuid);
            ahwd ahwdVar = (ahwd) this.b.b();
            aiaf aiafVar = aiaf.COMPLETE_FAILED_APP_UPDATE;
            ahxzVar.c = 1;
            if (ahwdVar.s(uuid, aiafVar, ahxzVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        return true;
    }
}
