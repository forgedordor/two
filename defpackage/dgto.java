package defpackage;

import android.content.Context;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgto implements dfxv {
    public final deyv a;
    public final dhes b;
    public final dgsy c;
    public final fcsu d;
    public final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgto(dhes dhesVar, deyv deyvVar, dgsy dgsyVar, fcsu fcsuVar, fcsu fcsuVar2) {
        this.b = dhesVar;
        this.a = deyvVar;
        this.c = dgsyVar;
        this.d = fcsuVar;
        this.e = fcsuVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003a, code lost:
    
        if (r2 != defpackage.ewps.CONFIGURED_STAGE) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(ewqd ewqdVar) {
        ewow ewowVar = ewqdVar.d;
        if (ewowVar == null) {
            ewowVar = ewow.a;
        }
        if (ewowVar != null) {
            if (((Boolean) dfpi.t().a.D.a()).booleanValue()) {
                if (!ewowVar.c.isEmpty()) {
                    ewps ewpsVarB = ewps.b(((ewpu) ekis.j(ewowVar.c)).c);
                    if (ewpsVarB == null) {
                        ewpsVarB = ewps.UNKNOWN_PROVISIONING_STAGE;
                    }
                }
            }
            if ((ewqdVar.b & 4) != 0) {
                ewou ewouVar = (ewou) ewowVar.toBuilder();
                ewpu ewpuVar = ewqdVar.e;
                if (ewpuVar == null) {
                    ewpuVar = ewpu.a;
                }
                ewouVar.a(ewpuVar);
                ewowVar = (ewow) ewouVar.build();
            }
            ewph ewphVar = (ewph) ewpi.a.createBuilder();
            if (dfpi.Q()) {
                ewow ewowVar2 = ewqdVar.c;
                if (ewowVar2 == null) {
                    ewowVar2 = ewow.a;
                }
                ewphVar.copyOnWrite();
                ewpi ewpiVar = (ewpi) ewphVar.instance;
                ewowVar2.getClass();
                ewpiVar.c = ewowVar2;
                ewpiVar.b |= 1;
            }
            deyv deyvVar = this.a;
            ewou ewouVar2 = (ewou) ewowVar.toBuilder();
            ewpg ewpgVar = ewqdVar.f;
            if (ewpgVar == null) {
                ewpgVar = ewpg.a;
            }
            ewouVar2.copyOnWrite();
            ewow ewowVar3 = (ewow) ewouVar2.instance;
            ewpgVar.getClass();
            ewowVar3.d = ewpgVar;
            ewowVar3.b |= 1;
            ewow ewowVar4 = (ewow) ewouVar2.build();
            ewphVar.copyOnWrite();
            ewpi ewpiVar2 = (ewpi) ewphVar.instance;
            ewowVar4.getClass();
            ewpiVar2.d = ewowVar4;
            ewpiVar2.b |= 2;
            ewpi ewpiVar3 = (ewpi) ewphVar.build();
            Context context = deyvVar.b;
            emkm emkmVarK = deyvVar.K(context);
            if (emkmVarK == null) {
                dhja.q("Unable to send provisioning snapshots log", new Object[0]);
                return;
            }
            emkmVarK.copyOnWrite();
            emkr emkrVar = (emkr) emkmVarK.instance;
            emkr emkrVar2 = emkr.a;
            ewpiVar3.getClass();
            emkrVar.f = ewpiVar3;
            emkrVar.e = 36;
            deyvVar.M(context, (emkr) emkmVarK.build(), ewqu.RCS_PROVISIONING_DETAILS);
            return;
        }
        dhja.c("doReportProvisioningSnapshot is skipped.", new Object[0]);
    }
}
