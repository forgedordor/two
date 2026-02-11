package defpackage;

import java.io.File;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class aicr extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ aics c;
    final /* synthetic */ dbco d;
    final /* synthetic */ fcsf e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public aicr(aics aicsVar, dbco dbcoVar, fcsf fcsfVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = aicsVar;
        this.d = dbcoVar;
        this.e = fcsfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((aicr) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x011e, code lost:
    
        if (defpackage.fdin.a(r10.d, r1, r9) != r0) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b5  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        String str;
        int iA;
        UUID uuidRandomUUID;
        Object objA;
        ahwy ahwyVar;
        File file;
        boolean z;
        fcyl fcylVar = fcyl.a;
        int i = this.b;
        if (i == 0) {
            fctl.b(obj);
            aics aicsVar = this.c;
            dbco dbcoVar = this.d;
            int iA2 = dbcl.a(dbcoVar.b);
            if (iA2 == 0) {
                str = "UNRECOGNIZED";
                aicsVar.g.i("Starting handshake on target device for os migration, item type=%s, request=%s", str, fczx.c(fczx.a, dbcoVar.toByteArray()));
                iA = dbcl.a(dbcoVar.b);
                if (iA != 0 && iA == 8) {
                    fcsu fcsuVar = aicsVar.c;
                    uuidRandomUUID = UUID.randomUUID();
                    aico aicoVar = (aico) fcsuVar.b();
                    aicu aicuVar = (aicu) aicv.a.createBuilder();
                    aicuVar.getClass();
                    String string = uuidRandomUUID.toString();
                    string.getClass();
                    aicuVar.copyOnWrite();
                    aicv aicvVar = (aicv) aicuVar.instance;
                    aicvVar.b |= 1;
                    aicvVar.c = string;
                    evsn evsnVarBuild = aicuVar.build();
                    evsnVarBuild.getClass();
                    this.a = uuidRandomUUID;
                    this.b = 1;
                    objA = fdin.a(aicoVar.a, new aicn(aicoVar, (aicv) evsnVarBuild, null), this);
                    if (objA != fcylVar) {
                        objA = fctx.a;
                    }
                    if (objA != fcylVar) {
                    }
                    return fcylVar;
                }
            } else {
                switch (iA2) {
                    case 2:
                        str = "SYSTEM_APP_API_ITEM_TYPE_UNSPECIFIED";
                        break;
                    case 3:
                        str = "SYSTEM_APP_API_ITEM_TYPE_CONTACT_ARRAY";
                        break;
                    case 4:
                        str = "SYSTEM_APP_API_ITEM_TYPE_CONTACT_PHOTO";
                        break;
                    case 5:
                        str = "SYSTEM_APP_API_ITEM_TYPE_VOICE_RECORDING";
                        break;
                    case 6:
                        str = "SYSTEM_APP_API_ITEM_TYPE_MESSAGES_ARRAY";
                        break;
                    case 7:
                        str = "SYSTEM_APP_API_ITEM_TYPE_MESSAGE_CONVERSATIONS_ARRAY";
                        break;
                    case 8:
                        str = "SYSTEM_APP_API_ITEM_TYPE_MESSAGE_PARTICIPANTS_ARRAY";
                        break;
                    case 9:
                        str = "SYSTEM_APP_API_ITEM_TYPE_MESSAGE_ATTACHMENT";
                        break;
                }
                aicsVar.g.i("Starting handshake on target device for os migration, item type=%s, request=%s", str, fczx.c(fczx.a, dbcoVar.toByteArray()));
                iA = dbcl.a(dbcoVar.b);
                if (iA != 0) {
                    fcsu fcsuVar2 = aicsVar.c;
                    uuidRandomUUID = UUID.randomUUID();
                    aico aicoVar2 = (aico) fcsuVar2.b();
                    aicu aicuVar2 = (aicu) aicv.a.createBuilder();
                    aicuVar2.getClass();
                    String string2 = uuidRandomUUID.toString();
                    string2.getClass();
                    aicuVar2.copyOnWrite();
                    aicv aicvVar2 = (aicv) aicuVar2.instance;
                    aicvVar2.b |= 1;
                    aicvVar2.c = string2;
                    evsn evsnVarBuild2 = aicuVar2.build();
                    evsnVarBuild2.getClass();
                    this.a = uuidRandomUUID;
                    this.b = 1;
                    objA = fdin.a(aicoVar2.a, new aicn(aicoVar2, (aicv) evsnVarBuild2, null), this);
                    if (objA != fcylVar) {
                    }
                    if (objA != fcylVar) {
                    }
                    return fcylVar;
                }
            }
            aics aicsVar2 = this.c;
            dbcp dbcpVar = (dbcp) dbcq.a.createBuilder();
            dbcpVar.getClass();
            file = aicsVar2.e;
            z = false;
            if (file != null) {
                z = true;
            }
            dbcpVar.copyOnWrite();
            dbcq dbcqVar = (dbcq) dbcpVar.instance;
            dbcqVar.b = 1 | dbcqVar.b;
            dbcqVar.c = z;
            int iLongValue = (int) ((Number) aicsVar2.b.b()).longValue();
            dbcpVar.copyOnWrite();
            dbcq dbcqVar2 = (dbcq) dbcpVar.instance;
            dbcqVar2.b = 2 | dbcqVar2.b;
            dbcqVar2.d = iLongValue;
            evsn evsnVarBuild3 = dbcpVar.build();
            evsnVarBuild3.getClass();
            dbcq dbcqVar3 = (dbcq) evsnVarBuild3;
            aicsVar2.g.h("Finishing handshake on target device for os migration, response=%s", fczx.c(fczx.a, dbcqVar3.toByteArray()));
            fcsf fcsfVar = this.e;
            fcsfVar.c(dbcqVar3);
            fcsfVar.a();
            return fctx.a;
        }
        if (i == 1) {
            uuidRandomUUID = (UUID) this.a;
            fctl.b(obj);
        } else {
            if (i != 2) {
                fctl.b(obj);
                this.c.g.g("Successfully created backup database during handshake");
                aics aicsVar22 = this.c;
                dbcp dbcpVar2 = (dbcp) dbcq.a.createBuilder();
                dbcpVar2.getClass();
                file = aicsVar22.e;
                z = false;
                if (file != null && file.exists()) {
                    z = true;
                }
                dbcpVar2.copyOnWrite();
                dbcq dbcqVar4 = (dbcq) dbcpVar2.instance;
                dbcqVar4.b = 1 | dbcqVar4.b;
                dbcqVar4.c = z;
                int iLongValue2 = (int) ((Number) aicsVar22.b.b()).longValue();
                dbcpVar2.copyOnWrite();
                dbcq dbcqVar22 = (dbcq) dbcpVar2.instance;
                dbcqVar22.b = 2 | dbcqVar22.b;
                dbcqVar22.d = iLongValue2;
                evsn evsnVarBuild32 = dbcpVar2.build();
                evsnVarBuild32.getClass();
                dbcq dbcqVar32 = (dbcq) evsnVarBuild32;
                aicsVar22.g.h("Finishing handshake on target device for os migration, response=%s", fczx.c(fczx.a, dbcqVar32.toByteArray()));
                fcsf fcsfVar2 = this.e;
                fcsfVar2.c(dbcqVar32);
                fcsfVar2.a();
                return fctx.a;
            }
            ahwyVar = (ahwy) this.a;
            fctl.b(obj);
            aics aicsVar3 = this.c;
            aicsVar3.f = new ahwz(ahwyVar);
            aicp aicpVar = new aicp(aicsVar3, null);
            this.a = null;
            this.b = 3;
        }
        aics aicsVar4 = this.c;
        aicsVar4.g.h("Creating backup database and initializing new session on target device, sessionId=%s", uuidRandomUUID.toString());
        File file2 = new File(new File(aicsVar4.a.getFilesDir(), "restore"), uuidRandomUUID.toString());
        file2.mkdirs();
        aicsVar4.e = new File(file2, "backup_db.db");
        File file3 = aicsVar4.e;
        file3.getClass();
        ahwyVar = new ahwy(file3);
        aicq aicqVar = new aicq(ahwyVar, null);
        this.a = ahwyVar;
        this.b = 2;
        obj = fdin.a(aicsVar4.d, aicqVar, this);
        if (obj != fcylVar) {
            aics aicsVar32 = this.c;
            aicsVar32.f = new ahwz(ahwyVar);
            aicp aicpVar2 = new aicp(aicsVar32, null);
            this.a = null;
            this.b = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new aicr(this.c, this.d, this.e, fcxyVar);
    }
}
