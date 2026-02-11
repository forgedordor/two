package defpackage;

import java.io.File;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class ahzb extends fcyz implements fdat {
    int a;
    final /* synthetic */ ahzi b;
    final /* synthetic */ UUID c;
    final /* synthetic */ File d;
    final /* synthetic */ szf e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ahzb(fcxy fcxyVar, ahzi ahziVar, UUID uuid, File file, szf szfVar) {
        super(2, fcxyVar);
        this.b = ahziVar;
        this.c = uuid;
        this.d = file;
        this.e = szfVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ahzb) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00e8, code lost:
    
        if (r1.g(r3, r11.k, r10) != r0) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00d4  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        aiad aiadVarA;
        ahwd ahwdVar;
        UUID uuid;
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        if (i == 0) {
            fctl.b(obj);
            ekrw ekrwVarH = ahzi.a.h();
            ekrwVarH.X(eksq.a, "BugleRestore");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.V(10, TimeUnit.SECONDS);
            ekrd ekrdVar2 = (ekrd) ekrdVar.h("com/google/android/apps/messaging/restore/impl/RestoreAnytimeCompatibleRestoreWorkflowSteps$requestAttachmentRestore$lambda$7$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 250, "RestoreAnytimeCompatibleRestoreWorkflowSteps.kt");
            UUID uuid2 = this.c;
            ekrdVar2.w("Requested attachment restore: workflowVersion: [%s] sessionId: [%s]", 5, uuid2);
            ahtt ahttVar = (ahtt) this.b.l.b();
            this.a = 1;
            obj = ahttVar.a(uuid2, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    fctl.b(obj);
                    aiac aiacVar = (aiac) aiad.a.createBuilder();
                    aiacVar.getClass();
                    String absolutePath = this.d.getAbsolutePath();
                    absolutePath.getClass();
                    aiae.d(absolutePath, aiacVar);
                    aiae.b(this.e.a(), aiacVar);
                    ahzi ahziVar = this.b;
                    aiadVarA = aiae.a(aiacVar);
                    ahwdVar = (ahwd) ahziVar.b.b();
                    uuid = this.c;
                    this.a = 4;
                    if (ahwdVar.d(uuid, aiadVarA, this) != fcylVar) {
                        ahzi ahziVar2 = this.b;
                        ahtn ahtnVar = (ahtn) ahziVar2.d.b();
                        UUID uuid3 = this.c;
                        this.a = 5;
                    }
                    return fcylVar;
                }
                if (i != 4) {
                    fctl.b(obj);
                    return fctx.a;
                }
            }
            fctl.b(obj);
            ahzi ahziVar22 = this.b;
            ahtn ahtnVar2 = (ahtn) ahziVar22.d.b();
            UUID uuid32 = this.c;
            this.a = 5;
        } else {
            fctl.b(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            ahzi ahziVar3 = this.b;
            UUID uuid4 = this.c;
            this.a = 2;
            if (ahziVar3.p.b(new ahyu(ahziVar3, uuid4, null), this) != fcylVar) {
            }
        } else {
            ahwd ahwdVar2 = (ahwd) this.b.b.b();
            UUID uuid5 = this.c;
            this.a = 3;
            if (ahwdVar2.z(uuid5) != fcylVar) {
                aiac aiacVar2 = (aiac) aiad.a.createBuilder();
                aiacVar2.getClass();
                String absolutePath2 = this.d.getAbsolutePath();
                absolutePath2.getClass();
                aiae.d(absolutePath2, aiacVar2);
                aiae.b(this.e.a(), aiacVar2);
                ahzi ahziVar4 = this.b;
                aiadVarA = aiae.a(aiacVar2);
                ahwdVar = (ahwd) ahziVar4.b.b();
                uuid = this.c;
                this.a = 4;
                if (ahwdVar.d(uuid, aiadVarA, this) != fcylVar) {
                }
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ahzb ahzbVar = new ahzb(fcxyVar, this.b, this.c, this.d, this.e);
        ahzbVar.f = obj;
        return ahzbVar;
    }
}
