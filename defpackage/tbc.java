package defpackage;

import java.util.List;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tbc extends fcyz implements fdat {
    int a;
    final /* synthetic */ tbe b;
    final /* synthetic */ UUID c;
    final /* synthetic */ boolean d;
    final /* synthetic */ dbww e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tbc(fcxy fcxyVar, tbe tbeVar, UUID uuid, boolean z, dbww dbwwVar) {
        super(2, fcxyVar);
        this.b = tbeVar;
        this.c = uuid;
        this.d = z;
        this.e = dbwwVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((tbc) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00fe, code lost:
    
        if (r15 == r0) goto L44;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Exception {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i != 1) {
            }
            return fctx.a;
        }
        tch tchVar = (tch) tci.a.createBuilder();
        tchVar.getClass();
        String string = this.c.toString();
        string.getClass();
        tchVar.copyOnWrite();
        tci tciVar = (tci) tchVar.instance;
        tciVar.b |= 1;
        tciVar.c = string;
        boolean z = this.d;
        tchVar.copyOnWrite();
        tci tciVar2 = (tci) tchVar.instance;
        tciVar2.b |= 2;
        tciVar2.d = z;
        evsn evsnVarBuild = tchVar.build();
        evsnVarBuild.getClass();
        tbt tbtVar = (tbt) this.b.i.b();
        this.a = 1;
        Object objA = fdin.a(eicg.a(tbtVar.a), new tbr(null, tbtVar, (tci) evsnVarBuild), this);
        if (objA != fcylVar) {
            objA = fctx.a;
        }
        if (objA != fcylVar) {
        }
        return fcylVar;
        tbe tbeVar = this.b;
        UUID uuid = this.c;
        tbeVar.g.j("rcs_provisioning_rcs_default_on_server_update_time_key", uuid.toString(), "bugle");
        if (this.d) {
            dbww dbwwVar = this.e;
            long j = (dbwwVar.b == 1 ? (dbxn) dbwwVar.c : dbxn.a).d;
            fcww fcwwVar = new fcww((byte[]) null);
            if (tbeVar.j.a()) {
                if ((dbwwVar.b == 1 ? (dbxn) dbwwVar.c : dbxn.a).c < 273782000) {
                    fcwwVar.add("link_preview_backup");
                }
            }
            List listA = fcva.a(fcwwVar);
            fcww fcwwVar2 = new fcww((byte[]) null);
            if (tbeVar.k.a()) {
                if ((dbwwVar.b == 1 ? (dbxn) dbwwVar.c : dbxn.a).c < 273782000) {
                    fcwwVar2.add(emng.BACKUP_TABLE_LINK_PREVIEWS);
                }
            }
            aytc aytcVar = new aytc(j >= 70, listA, fcva.a(fcwwVar2), 8);
            aysi aysiVar = tbeVar.f;
            azva azvaVar = azva.BACKUP_FEATURE_D2D;
            this.a = 2;
            obj = aysiVar.b(aytcVar, uuid, azvaVar, this);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        tbc tbcVar = new tbc(fcxyVar, this.b, this.c, this.d, this.e);
        tbcVar.f = obj;
        return tbcVar;
    }
}
