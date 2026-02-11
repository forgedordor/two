package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class ckat extends fcyz implements fdat {
    int a;
    final /* synthetic */ ckbk b;
    int c;
    int d;
    private /* synthetic */ Object e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ckat(fcxy fcxyVar, ckbk ckbkVar) {
        super(2, fcxyVar);
        this.b = ckbkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((ckat) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0097, code lost:
    
        if (r12 != r0) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0109, code lost:
    
        if (r12 != r0) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0166, code lost:
    
        if (r12 != r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x017a, code lost:
    
        if (r12 != r0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0187, code lost:
    
        if (r12 == r0) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01e6, code lost:
    
        if (r3 != r0) goto L63;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01d4  */
    /* JADX WARN: Type inference failed for: r0v2, types: [int] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        List list;
        cmmh cmmhVar;
        Set set;
        cmmh cmmhVar2;
        boolean zE;
        int i;
        Object objI;
        fcyl fcylVar = fcyl.a;
        switch (this.a) {
            case 0:
                fctl.b(obj);
                ckbk ckbkVar = this.b;
                list = fcvo.a;
                if (ckbkVar.m.b()) {
                    ((ekrd) ckbk.a.h().h("com/google/android/apps/messaging/shared/rcsdata/settings/RcsSettingsDataServiceImpl$getRcsSettingsUiData$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 661, "RcsSettingsDataServiceImpl.kt")).q("Wearable device, fetching RcsSettingsUiData for default call SIM");
                    cmlb cmlbVar = (cmlb) ckbkVar.g.b();
                    cmla cmlaVar = cmla.a;
                    this.e = list;
                    this.a = 1;
                    obj = cmlbVar.l(cmlaVar, this);
                    if (obj != fcylVar) {
                        cmmhVar = (cmmh) obj;
                        if (cmmhVar != null) {
                            ((ekrd) ckbk.a.j().h("com/google/android/apps/messaging/shared/rcsdata/settings/RcsSettingsDataServiceImpl$getRcsSettingsUiData$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 670, "RcsSettingsDataServiceImpl.kt")).q("failed to fetch RcsSettingsUiData for default call SIM");
                            if (dfpi.z()) {
                                ckbk ckbkVar2 = this.b;
                                Set setO = ((cmlb) ckbkVar2.g.b()).o();
                                if (!setO.isEmpty()) {
                                    Iterator it = setO.iterator();
                                    while (it.hasNext()) {
                                        if (((cebq) ckbkVar2.k.b()).c(dggo.a((dggn) it.next()).a).n) {
                                            i = 1;
                                            zE = ckbkVar2.E();
                                        }
                                    }
                                }
                                i = 0;
                                zE = ckbkVar2.E();
                            } else {
                                zE = false;
                                i = 0;
                            }
                            ckbk ckbkVar3 = this.b;
                            this.e = list;
                            this.c = zE ? 1 : 0;
                            this.d = i;
                            this.a = 8;
                            objI = ckbkVar3.i(this);
                            break;
                        } else {
                            ckbk ckbkVar4 = this.b;
                            Set setB = fcwm.b(cmmhVar);
                            this.e = null;
                            this.a = 2;
                            obj = ckbkVar4.x(setB, this);
                            break;
                        }
                    }
                } else {
                    fcsu fcsuVar = ckbkVar.h;
                    if (((apwv) fcsuVar.b()).a() || ((arwz) ckbkVar.n.b()).a()) {
                        ekrd ekrdVar = (ekrd) ckbk.a.h().h("com/google/android/apps/messaging/shared/rcsdata/settings/RcsSettingsDataServiceImpl$getRcsSettingsUiData$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 675, "RcsSettingsDataServiceImpl.kt");
                        boolean zA = ((apwv) fcsuVar.b()).a();
                        fcsu fcsuVar2 = ckbkVar.n;
                        ekrdVar.H("Fetching RcsSettingsUiData for all eligible SIMs: enableMultiSimRcs=%b enableMultiSimRcsInRcsSettings=%b", zA, ((arwz) fcsuVar2.b()).a());
                        if (!((arwz) fcsuVar2.b()).a()) {
                            cmlb cmlbVar2 = (cmlb) ckbkVar.g.b();
                            this.a = 4;
                            obj = cmlbVar2.u();
                            break;
                        } else {
                            cmlb cmlbVar3 = (cmlb) ckbkVar.g.b();
                            this.a = 3;
                            obj = cmlbVar3.k(this);
                            break;
                        }
                    } else {
                        ((ekrd) ckbk.a.h().h("com/google/android/apps/messaging/shared/rcsdata/settings/RcsSettingsDataServiceImpl$getRcsSettingsUiData$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 690, "RcsSettingsDataServiceImpl.kt")).q("DSDR disabled, fetching RcsSettingsUiData for default call SIM");
                        cmlb cmlbVar4 = (cmlb) ckbkVar.g.b();
                        cmla cmlaVar2 = cmla.a;
                        this.e = list;
                        this.a = 6;
                        obj = cmlbVar4.l(cmlaVar2, this);
                        if (obj != fcylVar) {
                            cmmhVar2 = (cmmh) obj;
                            if (cmmhVar2 == null) {
                                ckbk ckbkVar5 = this.b;
                                Set setB2 = fcwm.b(cmmhVar2);
                                this.e = null;
                                this.a = 7;
                                obj = ckbkVar5.x(setB2, this);
                                break;
                            } else {
                                ((ekrd) ckbk.a.j().h("com/google/android/apps/messaging/shared/rcsdata/settings/RcsSettingsDataServiceImpl$getRcsSettingsUiData$$inlined$withLegacyPropagatingContext$1", "invokeSuspend", 699, "RcsSettingsDataServiceImpl.kt")).q("failed to fetch RcsSettingsUiData for default call SIM");
                                if (dfpi.z()) {
                                }
                                ckbk ckbkVar32 = this.b;
                                this.e = list;
                                this.c = zE ? 1 : 0;
                                this.d = i;
                                this.a = 8;
                                objI = ckbkVar32.i(this);
                            }
                        }
                    }
                }
                return fcylVar;
            case 1:
                list = (List) this.e;
                fctl.b(obj);
                cmmhVar = (cmmh) obj;
                if (cmmhVar != null) {
                }
                break;
            case 2:
                fctl.b(obj);
                list = (List) obj;
                if (dfpi.z()) {
                }
                ckbk ckbkVar322 = this.b;
                this.e = list;
                this.c = zE ? 1 : 0;
                this.d = i;
                this.a = 8;
                objI = ckbkVar322.i(this);
                break;
            case 3:
                fctl.b(obj);
                set = (Set) obj;
                ckbk ckbkVar6 = this.b;
                this.a = 5;
                obj = ckbkVar6.x(set, this);
                break;
            case 4:
                fctl.b(obj);
                set = (Set) obj;
                ckbk ckbkVar62 = this.b;
                this.a = 5;
                obj = ckbkVar62.x(set, this);
                break;
            case 5:
                fctl.b(obj);
                list = (List) obj;
                if (dfpi.z()) {
                }
                ckbk ckbkVar3222 = this.b;
                this.e = list;
                this.c = zE ? 1 : 0;
                this.d = i;
                this.a = 8;
                objI = ckbkVar3222.i(this);
                break;
            case 6:
                list = (List) this.e;
                fctl.b(obj);
                cmmhVar2 = (cmmh) obj;
                if (cmmhVar2 == null) {
                }
                break;
            case 7:
                fctl.b(obj);
                list = (List) obj;
                if (dfpi.z()) {
                }
                ckbk ckbkVar32222 = this.b;
                this.e = list;
                this.c = zE ? 1 : 0;
                this.d = i;
                this.a = 8;
                objI = ckbkVar32222.i(this);
                break;
            default:
                i = this.d;
                ?? r0 = this.c;
                list = (List) this.e;
                fctl.b(obj);
                objI = obj;
                zE = r0;
                return new ckck((ckbz) objI, list, true == zE, 1 == i);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        ckat ckatVar = new ckat(fcxyVar, this.b);
        ckatVar.e = obj;
        return ckatVar;
    }
}
