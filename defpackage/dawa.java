package defpackage;

import j$.time.Instant;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class dawa extends fcyz implements fdat {
    Object a;
    int b;
    final /* synthetic */ dawc c;
    final /* synthetic */ Set d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dawa(dawc dawcVar, Set set, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.c = dawcVar;
        this.d = set;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dawa) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:29:0x0065 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v13, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v15, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v21, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0072, code lost:
    
        if (r10 != r0) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x007a, code lost:
    
        if (((java.lang.Boolean) r10).booleanValue() != false) goto L34;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0067 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:4:0x000f, B:5:0x0014, B:44:0x00d8, B:8:0x001b, B:42:0x00ac, B:11:0x0022, B:36:0x0089, B:38:0x0091, B:40:0x0097, B:47:0x010b, B:14:0x0028, B:32:0x0074, B:34:0x007c, B:17:0x002e, B:30:0x0067, B:18:0x0032, B:26:0x004b, B:23:0x003c), top: B:53:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007c A[Catch: all -> 0x0036, PHI: r1
      0x007c: PHI (r1v11 ekhx) = (r1v9 ekhx), (r1v12 ekhx) binds: [B:29:0x0065, B:33:0x007a] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0036, blocks: (B:4:0x000f, B:5:0x0014, B:44:0x00d8, B:8:0x001b, B:42:0x00ac, B:11:0x0022, B:36:0x0089, B:38:0x0091, B:40:0x0097, B:47:0x010b, B:14:0x0028, B:32:0x0074, B:34:0x007c, B:17:0x002e, B:30:0x0067, B:18:0x0032, B:26:0x004b, B:23:0x003c), top: B:53:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d8 A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:4:0x000f, B:5:0x0014, B:44:0x00d8, B:8:0x001b, B:42:0x00ac, B:11:0x0022, B:36:0x0089, B:38:0x0091, B:40:0x0097, B:47:0x010b, B:14:0x0028, B:32:0x0074, B:34:0x007c, B:17:0x002e, B:30:0x0067, B:18:0x0032, B:26:0x004b, B:23:0x003c), top: B:53:0x000c }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x010a  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objF;
        ekhx ekhxVar;
        ekhx ekhxVar2;
        ekhx ekhxVar3;
        ctcm ctcmVar;
        ekhx ekhxVarF;
        Instant instantF;
        dawo dawoVar;
        Object objB;
        fcyl fcylVar = fcyl.a;
        try {
        } catch (Throwable th) {
            ekrw ekrwVarI = dawc.a.i();
            ekrwVarI.X(eksq.a, "BugleWelcome");
            ((ekrd) ((ekrd) ekrwVarI).g(th).h("com/google/android/apps/messaging/welcome/v1/consent/ConsentRcsProvisioningListenerImpl$onRcsProvisioningChange$1", "invokeSuspend", 67, "ConsentRcsProvisioningListenerImpl.kt")).q("Failed process RCS provisioning change.");
        }
        switch (this.b) {
            case 0:
                fctl.b(obj);
                dawc dawcVar = this.c;
                Set set = this.d;
                this.b = 1;
                obj = dawcVar.d(set, this);
                if (obj != fcylVar) {
                    ekhx ekhxVar4 = (ekhx) obj;
                    ctcm ctcmVar2 = (ctcm) this.c.b.b();
                    this.a = ekhxVar4;
                    this.b = 2;
                    objF = ctcmVar2.f(this);
                    if (objF != fcylVar) {
                        ekhxVar = ekhxVar4;
                        obj = objF;
                        if (obj == null) {
                            dawc dawcVar2 = this.c;
                            this.a = ekhxVar;
                            this.b = 3;
                            obj = dawcVar2.c(ekhxVar, this);
                            ekhxVar = ekhxVar;
                            break;
                        } else {
                            dawc dawcVar3 = this.c;
                            this.a = ekhxVar;
                            this.b = 4;
                            obj = dawcVar3.a(this);
                            ekhxVar2 = ekhxVar;
                            if (obj != fcylVar) {
                                if (((Boolean) obj).booleanValue() || !fcva.ay(ekhxVar2)) {
                                    ekrw ekrwVarE = dawc.a.e();
                                    ekrwVarE.X(eksq.a, "BugleWelcome");
                                    ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/welcome/v1/consent/ConsentRcsProvisioningListenerImpl$onRcsProvisioningChange$1", "invokeSuspend", 63, "ConsentRcsProvisioningListenerImpl.kt")).q("Provisioned RCS identities have changed, but cannot schedule verification.");
                                    return fctx.a;
                                }
                                ctcm ctcmVar3 = (ctcm) this.c.b.b();
                                this.a = ekhxVar2;
                                this.b = 5;
                                obj = ctcmVar3.e(this);
                                ekhxVar3 = ekhxVar2;
                                if (obj != fcylVar) {
                                    dawc dawcVar4 = this.c;
                                    ctcmVar = (ctcm) dawcVar4.b.b();
                                    ekhxVarF = ekfv.f(fcva.aw((ekhx) obj, ekhxVar3));
                                    instantF = ((cogw) dawcVar4.c.b()).f();
                                    this.a = null;
                                    this.b = 6;
                                    if (ctcmVar.i(ekhxVarF, instantF, this) != fcylVar) {
                                        ekrw ekrwVarH = dawc.a.h();
                                        ekrwVarH.X(eksq.a, "BugleWelcome");
                                        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/welcome/v1/consent/ConsentRcsProvisioningListenerImpl$onRcsProvisioningChange$1", "invokeSuspend", 58, "ConsentRcsProvisioningListenerImpl.kt")).q("Provisioned RCS identities have changed. Scheduling phone verification.");
                                        dawoVar = dawu.a;
                                        objB = this.c.d.b();
                                        objB.getClass();
                                        this.b = 7;
                                        if (dawoVar.a((egsh) objB, 0L, this) == fcylVar) {
                                        }
                                        return fctx.a;
                                    }
                                }
                            }
                        }
                    }
                }
                return fcylVar;
            case 1:
                fctl.b(obj);
                ekhx ekhxVar42 = (ekhx) obj;
                ctcm ctcmVar22 = (ctcm) this.c.b.b();
                this.a = ekhxVar42;
                this.b = 2;
                objF = ctcmVar22.f(this);
                if (objF != fcylVar) {
                }
                return fcylVar;
            case 2:
                Object obj2 = this.a;
                fctl.b(obj);
                ekhxVar = obj2;
                if (obj == null) {
                }
                return fcylVar;
            case 3:
                Object obj3 = this.a;
                fctl.b(obj);
                ekhxVar = obj3;
                break;
            case 4:
                Object obj4 = this.a;
                fctl.b(obj);
                ekhxVar2 = obj4;
                if (((Boolean) obj).booleanValue()) {
                    break;
                }
                ekrw ekrwVarE2 = dawc.a.e();
                ekrwVarE2.X(eksq.a, "BugleWelcome");
                ((ekrd) ekrwVarE2.h("com/google/android/apps/messaging/welcome/v1/consent/ConsentRcsProvisioningListenerImpl$onRcsProvisioningChange$1", "invokeSuspend", 63, "ConsentRcsProvisioningListenerImpl.kt")).q("Provisioned RCS identities have changed, but cannot schedule verification.");
                return fctx.a;
            case 5:
                Object obj5 = this.a;
                fctl.b(obj);
                ekhxVar3 = obj5;
                dawc dawcVar42 = this.c;
                ctcmVar = (ctcm) dawcVar42.b.b();
                ekhxVarF = ekfv.f(fcva.aw((ekhx) obj, ekhxVar3));
                instantF = ((cogw) dawcVar42.c.b()).f();
                this.a = null;
                this.b = 6;
                if (ctcmVar.i(ekhxVarF, instantF, this) != fcylVar) {
                }
                return fcylVar;
            case 6:
                fctl.b(obj);
                ekrw ekrwVarH2 = dawc.a.h();
                ekrwVarH2.X(eksq.a, "BugleWelcome");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/welcome/v1/consent/ConsentRcsProvisioningListenerImpl$onRcsProvisioningChange$1", "invokeSuspend", 58, "ConsentRcsProvisioningListenerImpl.kt")).q("Provisioned RCS identities have changed. Scheduling phone verification.");
                dawoVar = dawu.a;
                objB = this.c.d.b();
                objB.getClass();
                this.b = 7;
                if (dawoVar.a((egsh) objB, 0L, this) == fcylVar) {
                }
                return fctx.a;
            default:
                fctl.b(obj);
                return fctx.a;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dawa(this.c, this.d, fcxyVar);
    }
}
