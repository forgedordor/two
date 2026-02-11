package defpackage;

import java.io.File;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ahxs extends fcyz implements fdat {
    int a;
    final /* synthetic */ UUID b;
    final /* synthetic */ ahxy c;
    final /* synthetic */ File d;
    final /* synthetic */ szf e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahxs(fcxy fcxyVar, UUID uuid, ahxy ahxyVar, File file, szf szfVar) {
        super(2, fcxyVar);
        this.b = uuid;
        this.c = ahxyVar;
        this.d = file;
        this.e = szfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ahxs) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00a2, code lost:
    
        if (r1.g(r2, r8.k, r7) != r0) goto L15;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            ekrw ekrwVarH = ahxy.a.h();
            ekrwVarH.X(eksq.a, "BugleRestore");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.V(10, TimeUnit.SECONDS);
            ekrd ekrdVar2 = (ekrd) ekrdVar.h("com/google/android/apps/messaging/restore/impl/BasicRestoreWorkflowSteps$requestAttachmentRestore$lambda$6$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 167, "BasicRestoreWorkflowSteps.kt");
            UUID uuid = this.b;
            ekrdVar2.t("Requested attachment restore [%s]", uuid);
            ahwd ahwdVar = (ahwd) this.c.b.b();
            this.a = 1;
            if (ahwdVar.z(uuid) != fcylVar) {
            }
            return fcylVar;
        }
        fctl.b(obj);
        if (i != 1) {
            if (i == 2) {
            }
            return fctx.a;
        }
        ahxy ahxyVar = this.c;
        ahtn ahtnVar = (ahtn) ahxyVar.d.b();
        UUID uuid2 = this.b;
        this.a = 3;
        aiac aiacVar = (aiac) aiad.a.createBuilder();
        aiacVar.getClass();
        String absolutePath = this.d.getAbsolutePath();
        absolutePath.getClass();
        aiae.d(absolutePath, aiacVar);
        aiae.b(this.e.a(), aiacVar);
        ahxy ahxyVar2 = this.c;
        aiad aiadVarA = aiae.a(aiacVar);
        ahwd ahwdVar2 = (ahwd) ahxyVar2.b.b();
        UUID uuid3 = this.b;
        this.a = 2;
        if (ahwdVar2.d(uuid3, aiadVarA, this) != fcylVar) {
            ahxy ahxyVar3 = this.c;
            ahtn ahtnVar2 = (ahtn) ahxyVar3.d.b();
            UUID uuid22 = this.b;
            this.a = 3;
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ahxs ahxsVar = new ahxs(fcxyVar, this.b, this.c, this.d, this.e);
        ahxsVar.f = obj;
        return ahxsVar;
    }
}
