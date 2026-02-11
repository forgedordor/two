package defpackage;

import java.util.List;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dhop implements dhov {
    public static final ekrg a = ekrg.c("com/google/android/libraries/abuse/hades/moirai/MoiraiApi");
    public final dhnv b;
    public final dhwt c;
    public final dhub d;
    public final dhpu e;
    public dhwy f;
    public final feav g;
    private final dhoh h;
    private final fdjq i;
    private volatile boolean j;
    private final ahjw k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dhop(dhnv dhnvVar, ahjw ahjwVar, dhwt dhwtVar, dhub dhubVar, dhoh dhohVar, fdjq fdjqVar, dhxa dhxaVar) {
        ahjwVar.getClass();
        dhxaVar.getClass();
        this.b = dhnvVar;
        this.k = ahjwVar;
        this.c = dhwtVar;
        this.d = dhubVar;
        this.h = dhohVar;
        this.i = fdjqVar;
        ahkn ahknVar = ahjwVar.a.a;
        this.e = new dhrh(dhnvVar, ahknVar.dz(), ahknVar.gz(), new dhqg(ahknVar.dw(), (dhxa) ahknVar.kT.b(), ahknVar.dx()), (dhxa) ahknVar.kT.b(), ahknVar.dw());
        this.g = new feaz();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final Object g(dhnv dhnvVar, int i) {
        dhuh dhuhVarA = this.d.a(dhnvVar.b);
        if (dhuhVarA != null) {
            dhuhVarA.f(dhnvVar, i);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00c2, code lost:
    
        if (defpackage.fctx.a != r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008f A[PHI: r2
      0x008f: PHI (r2v5 java.lang.Object) = (r2v4 java.lang.Object), (r2v11 java.lang.Object) binds: [B:35:0x008d, B:18:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        dhoj dhojVar;
        dhvz dhvzVar;
        Object obj;
        dhwy dhwyVar;
        if (fcxyVar instanceof dhoj) {
            dhojVar = (dhoj) fcxyVar;
            int i = dhojVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhojVar.d = i - Integer.MIN_VALUE;
            } else {
                dhojVar = new dhoj(this, fcxyVar);
            }
        }
        Object objA = dhojVar.b;
        Object obj2 = fcyl.a;
        int i2 = dhojVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            dhojVar.d = 1;
            if (e(dhojVar) != obj2) {
            }
            return obj2;
        }
        if (i2 == 1) {
            fctl.b(objA);
        } else {
            if (i2 == 2) {
                fctl.b(objA);
                dhvzVar = (dhvz) objA;
                if (dhvzVar != null) {
                    dhnv dhnvVar = this.b;
                    dhojVar.a = dhvzVar;
                    dhojVar.d = 3;
                    if (g(dhnvVar, 7) != obj2) {
                        obj = dhvzVar;
                        dhwyVar = this.f;
                        if (dhwyVar == null) {
                        }
                        dhojVar.a = obj;
                        dhojVar.d = 4;
                        if (dhwyVar.b((dhvz) obj, dhojVar) != obj2) {
                        }
                    }
                    return obj2;
                }
                return fctx.a;
            }
            if (i2 == 3) {
                obj = dhojVar.a;
                fctl.b(objA);
                dhwyVar = this.f;
                if (dhwyVar == null) {
                    fdbq.c("classifier");
                    dhwyVar = null;
                }
                dhojVar.a = obj;
                dhojVar.d = 4;
                if (dhwyVar.b((dhvz) obj, dhojVar) != obj2) {
                    dhojVar.a = null;
                    dhojVar.d = 5;
                    ((ekrd) a.h().h("com/google/android/libraries/abuse/hades/moirai/MoiraiApi", "logProtections", 412, "MoiraiApi.kt")).t("Loaded protections with protection token: %s", eldz.h.f().j(((dhvz) obj).a().I()));
                }
                return obj2;
            }
            if (i2 != 4) {
                if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objA);
                return fctx.a;
            }
            obj = dhojVar.a;
            fctl.b(objA);
            dhojVar.a = null;
            dhojVar.d = 5;
            ((ekrd) a.h().h("com/google/android/libraries/abuse/hades/moirai/MoiraiApi", "logProtections", 412, "MoiraiApi.kt")).t("Loaded protections with protection token: %s", eldz.h.f().j(((dhvz) obj).a().I()));
        }
        dhpu dhpuVar = this.e;
        dhojVar.d = 2;
        objA = dhpuVar.a(dhojVar);
        if (objA != obj2) {
            dhvzVar = (dhvz) objA;
            if (dhvzVar != null) {
            }
            return fctx.a;
        }
        return obj2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dhov
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(dhuu dhuuVar, fcxy fcxyVar) throws Throwable {
        dhok dhokVar;
        if (fcxyVar instanceof dhok) {
            dhokVar = (dhok) fcxyVar;
            int i = dhokVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dhokVar.c = i - Integer.MIN_VALUE;
            } else {
                dhokVar = new dhok(this, fcxyVar);
            }
        }
        Object objC = dhokVar.a;
        Object obj = fcyl.a;
        int i2 = dhokVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            List list = fcvo.a;
            dhokVar.c = 1;
            objC = c(dhuuVar, null, list, dhokVar);
            if (objC == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return ((dhuw) objC).a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r12v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ee A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(dhuu dhuuVar, sfp sfpVar, List list, fcxy fcxyVar) throws Throwable {
        dhol dholVar;
        dhnv dhnvVar;
        dhuh dhuhVarA;
        ejxm ejxmVarC;
        dhnv dhnvVar2;
        dhuh dhuhVar;
        dhvf dhvfVar;
        ejxm ejxmVar;
        dhuu dhuuVar2;
        sfp sfpVar2;
        List list2;
        if (fcxyVar instanceof dhol) {
            dholVar = (dhol) fcxyVar;
            int i = dholVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dholVar.d = i - Integer.MIN_VALUE;
            } else {
                dholVar = new dhol(this, fcxyVar);
            }
        }
        Object obj = dholVar.b;
        Object obj2 = fcyl.a;
        int i2 = dholVar.d;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                if (this.j) {
                    throw new IllegalStateException("Moirai instance previously closed.");
                }
                if (!this.h.a) {
                    ((ekrd) a.h().h("com/google/android/libraries/abuse/hades/moirai/MoiraiApi", "classifyForInstrumentation", 231, "MoiraiApi.kt")).q("config.enableClassification was not enabled, returning NOT_AVAILABLE verdict");
                    return new dhuw(new dhvp("NOT_AVAILABLE", dhun.e, 4));
                }
                dhnv dhnvVar3 = this.b;
                dholVar.e = dhuuVar;
                dholVar.f = sfpVar;
                dholVar.i = (fcvo) list;
                dholVar.d = 1;
                if (g(dhnvVar3, 6) != obj2) {
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(obj);
                    return obj;
                }
                ejxmVar = dholVar.h;
                Object obj3 = dholVar.a;
                dhnv dhnvVar4 = dholVar.g;
                fcvo fcvoVar = dholVar.i;
                sfp sfpVar3 = dholVar.f;
                dhuu dhuuVar3 = dholVar.e;
                try {
                    fctl.b(obj);
                    list2 = fcvoVar;
                    sfpVar2 = sfpVar3;
                    dhuuVar2 = dhuuVar3;
                    fdjq fdjqVar = this.i;
                    dhom dhomVar = new dhom(this, sfpVar2, list2, dhuuVar2, null);
                    dholVar.e = null;
                    dholVar.f = null;
                    dholVar.i = null;
                    dholVar.g = null;
                    dholVar.a = null;
                    dholVar.h = null;
                    dholVar.d = 3;
                    Object objA = fdin.a(fdjqVar, dhomVar, dholVar);
                    return objA != obj2 ? obj2 : objA;
                } catch (dhvf e) {
                    dhvfVar = e;
                    dhuhVar = obj3;
                    dhnvVar2 = dhnvVar4;
                    if (dhuhVar != null) {
                        throw dhvfVar;
                    }
                    dhuhVar.d(dhnvVar2, dhvfVar.a, ejxmVar.a(TimeUnit.MILLISECONDS), dhvfVar.b, dhvfVar.c, dhvfVar.d);
                    throw dhvfVar;
                }
            }
            list = dholVar.i;
            sfpVar = dholVar.f;
            dhuuVar = dholVar.e;
            fctl.b(obj);
            dholVar.e = dhuuVar;
            dholVar.f = sfpVar;
            dholVar.i = (fcvo) list;
            dholVar.g = dhnvVar;
            dholVar.a = dhuhVarA;
            dholVar.h = ejxmVarC;
            dholVar.d = 2;
            if (a(dholVar) != obj2) {
                dhuuVar2 = dhuuVar;
                sfpVar2 = sfpVar;
                list2 = list;
                fdjq fdjqVar2 = this.i;
                dhom dhomVar2 = new dhom(this, sfpVar2, list2, dhuuVar2, null);
                dholVar.e = null;
                dholVar.f = null;
                dholVar.i = null;
                dholVar.g = null;
                dholVar.a = null;
                dholVar.h = null;
                dholVar.d = 3;
                Object objA2 = fdin.a(fdjqVar2, dhomVar2, dholVar);
                if (objA2 != obj2) {
                }
            }
        } catch (dhvf e2) {
            dhnvVar2 = dhnvVar;
            dhuhVar = dhuhVarA;
            dhvfVar = e2;
            ejxmVar = ejxmVarC;
            if (dhuhVar != null) {
            }
        }
        dhnvVar = this.b;
        dhuhVarA = this.d.a(dhnvVar.b);
        ejxmVarC = ejxm.c(ejya.b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhov
    public final Object d(dhuu dhuuVar, sfp sfpVar, fcxy fcxyVar) throws Throwable {
        Object objC = c(dhuuVar, sfpVar, fcvo.a, fcxyVar);
        return objC == fcyl.a ? objC : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        dhoo dhooVar;
        int i;
        int i2;
        String str;
        if (fcxyVar instanceof dhoo) {
            dhooVar = (dhoo) fcxyVar;
            int i3 = dhooVar.c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dhooVar.c = i3 - Integer.MIN_VALUE;
            } else {
                dhooVar = new dhoo(this, fcxyVar);
            }
        }
        Object obj = dhooVar.a;
        fcyl fcylVar = fcyl.a;
        int i4 = dhooVar.c;
        if (i4 == 0) {
            fctl.b(obj);
            if (this.f != null) {
                return fctx.a;
            }
            dhooVar.e = 2;
            i = 3;
            dhooVar.f = 3;
            dhooVar.d = "Classification attempted before initialize called.";
            dhooVar.c = 1;
            dhuo dhuoVar = dhuo.a;
            if (dhuoVar == fcylVar) {
                return fcylVar;
            }
            i2 = 2;
            obj = dhuoVar;
            str = "Classification attempted before initialize called.";
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = dhooVar.d;
            i = dhooVar.f;
            int i5 = dhooVar.e;
            fctl.b(obj);
            str = str2;
            i2 = i5;
        }
        throw new dhvf(i2, i, str, null, (dhuo) obj, 24);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dhov
    public final Object f() {
        dhwy dhwyVar = this.f;
        if (dhwyVar != null) {
            dhwyVar.close();
        } else {
            ((ekrd) a.h().h("com/google/android/libraries/abuse/hades/moirai/MoiraiApi", "close", 215, "MoiraiApi.kt")).q("Moirai API v %s not initialized, skipping close");
        }
        this.j = true;
        return fctx.a;
    }
}
