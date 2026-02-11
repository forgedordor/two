package defpackage;

import com.google.android.ims.rcsservice.businessinfo.BasePaymentResult;
import com.google.common.util.concurrent.ListenableFuture;
import j$.time.Duration;
import java.util.concurrent.CancellationException;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class ccvp implements ehwh {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/e2ee/mls/synclet/ZinniaMaintenanceSynclet");
    public final fcsu b;
    public final fcsu c;
    public final awyu d;
    public final arny e;
    public final arnw f;
    private final fdjx g;
    private final fcsu h;
    private final dggx i;
    private final ains j;
    private final ccvd k;
    private final cctq l;
    private final ckhg m;
    private final fcsu n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ccvp(fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, dggx dggxVar, awyu awyuVar, ains ainsVar, ccvd ccvdVar, arny arnyVar, arnw arnwVar, cctq cctqVar, ckhg ckhgVar, fcsu fcsuVar4) {
        fdjxVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        dggxVar.getClass();
        awyuVar.getClass();
        ainsVar.getClass();
        arnyVar.getClass();
        ckhgVar.getClass();
        fcsuVar4.getClass();
        this.g = fdjxVar;
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.h = fcsuVar3;
        this.i = dggxVar;
        this.d = awyuVar;
        this.j = ainsVar;
        this.k = ccvdVar;
        this.e = arnyVar;
        this.f = arnwVar;
        this.l = cctqVar;
        this.m = ckhgVar;
        this.n = fcsuVar4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ehwh
    public final ListenableFuture a() {
        return auvw.c(this.g, fcyi.a, fdjz.a, new ccvo(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(awyv awyvVar, fcxy fcxyVar) {
        ccvf ccvfVar;
        if (fcxyVar instanceof ccvf) {
            ccvfVar = (ccvf) fcxyVar;
            int i = ccvfVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccvfVar.c = i - Integer.MIN_VALUE;
            } else {
                ccvfVar = new ccvf(this, fcxyVar);
            }
        }
        Object objM = ccvfVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ccvfVar.c;
        if (i2 == 0) {
            fctl.b(objM);
            if (awyvVar.e().isEmpty()) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar = (ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/mls/synclet/ZinniaMaintenanceSynclet", "hasRcs", 214, "ZinniaMaintenanceSynclet.kt");
                Object objOrElse = awyvVar.d().orElse(new Integer(Integer.MIN_VALUE));
                objOrElse.getClass();
                ekrdVar.r("ZinniaMaintenanceSynclet: Identity does not have a provisioning ID, won't be used for Zinnia maintenance. SubId: %s", ((Number) objOrElse).intValue());
                return false;
            }
            dggx dggxVar = this.i;
            axcm axcmVarB = awyvVar.a.b();
            ccvfVar.d = awyvVar;
            ccvfVar.c = 1;
            objM = dggxVar.m(axcmVarB, ccvfVar);
            if (objM == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            awyvVar = ccvfVar.d;
            fctl.b(objM);
        }
        if (((dgid) objM).c()) {
            return true;
        }
        ekrw ekrwVarH2 = a.h();
        ekrwVarH2.X(eksq.a, "BugleE2eeMls");
        ekrd ekrdVar2 = (ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/e2ee/mls/synclet/ZinniaMaintenanceSynclet", "hasRcs", 228, "ZinniaMaintenanceSynclet.kt");
        Object objOrElse2 = awyvVar.d().orElse(new Integer(Integer.MIN_VALUE));
        objOrElse2.getClass();
        ekrdVar2.r("ZinniaMaintenanceSynclet: Identity does not have RCS available, won't be used for Zinnia maintenance. SubId: %s", ((Number) objOrElse2).intValue());
        return false;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00a4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(ccpl ccplVar, fcxy fcxyVar) {
        ccvg ccvgVar;
        cbum cbumVarA;
        if (fcxyVar instanceof ccvg) {
            ccvgVar = (ccvg) fcxyVar;
            int i = ccvgVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccvgVar.d = i - Integer.MIN_VALUE;
            } else {
                ccvgVar = new ccvg(this, fcxyVar);
            }
        }
        Object obj = ccvgVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = ccvgVar.d;
        try {
        } catch (Exception e) {
            e = e;
        }
        if (i2 != 0) {
            if (i2 == 1) {
                Object obj2 = ccvgVar.a;
                fctl.b(obj);
                return obj2;
            }
            if (i2 != 2 && i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = ccvgVar.a;
            fctl.b(obj);
            return obj3;
        }
        fctl.b(obj);
        try {
            cbumVarA = cbun.a((cbun) this.h.b(), ccplVar, false, 6);
            ccvgVar.a = cbumVarA;
            ccvgVar.d = 1;
        } catch (Exception e2) {
            e = e2;
            ccplVar = null;
            ekrw ekrwVarI = a.i();
            ekrwVarI.X(eksq.a, "BugleE2eeMls");
            ekrd ekrdVar = (ekrd) ekrwVarI;
            ekrdVar.Z(eksk.FULL);
            ((ekrd) ekrdVar.g(e).h("com/google/android/apps/messaging/shared/e2ee/mls/synclet/ZinniaMaintenanceSynclet", "initializeClient", BasePaymentResult.ERROR_REQUEST_FAILED, "ZinniaMaintenanceSynclet.kt")).q("ZinniaMaintenanceSynclet: Exception during client initialization.");
            if (e instanceof cbws) {
                ccvgVar.a = ccplVar;
                ccvgVar.d = 2;
                if (g(12) != fcylVar) {
                    return ccplVar;
                }
            } else {
                ccvgVar.a = ccplVar;
                ccvgVar.d = 3;
                if (g(2) != fcylVar) {
                }
            }
        }
        return g(1) != fcylVar ? cbumVarA : fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(cbum cbumVar, String str, ccpl ccplVar, fcxy fcxyVar) throws Throwable {
        ccvh ccvhVar;
        ccpl ccplVar2;
        String str2;
        if (fcxyVar instanceof ccvh) {
            ccvhVar = (ccvh) fcxyVar;
            int i = ccvhVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccvhVar.d = i - Integer.MIN_VALUE;
            } else {
                ccvhVar = new ccvh(this, fcxyVar);
            }
        }
        Object objK = ccvhVar.b;
        Object obj = fcyl.a;
        int i2 = ccvhVar.d;
        if (i2 == 0) {
            fctl.b(objK);
            if (((dflr) this.n.b()).a()) {
                ccvhVar.e = str;
                ccvhVar.a = ccplVar;
                ccvhVar.d = 1;
                objK = cbumVar.k(ccvhVar);
                ccplVar2 = ccplVar;
                if (objK != obj) {
                }
                return obj;
            }
            return fctx.a;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = ccvhVar.e;
            fctl.b(objK);
            if (((Boolean) objK).booleanValue()) {
                this.m.f(str2, Duration.ZERO, true, enxe.REFRESH_CERTIFICATE_CHAIN_FROM_ZINNIA_MAINTENANCE_SYNCLET);
            }
            return fctx.a;
        }
        Object obj2 = ccvhVar.a;
        str = ccvhVar.e;
        fctl.b(objK);
        ccplVar2 = obj2;
        if (((Boolean) objK).booleanValue()) {
            cctq cctqVar = this.l;
            ccvhVar.e = str;
            ccvhVar.a = null;
            ccvhVar.d = 2;
            objK = cctqVar.a(ccplVar2, ccvhVar);
            if (objK != obj) {
                str2 = str;
                if (((Boolean) objK).booleanValue()) {
                }
            }
            return obj;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0070, code lost:
    
        if (g(3) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f4, code lost:
    
        if (g(5) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x013c, code lost:
    
        if (g(11) == r1) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0145, code lost:
    
        if (g(6) == r1) goto L62;
     */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00ec A[Catch: Exception -> 0x0049, TryCatch #1 {Exception -> 0x0049, blocks: (B:13:0x003f, B:53:0x00f6, B:14:0x0044, B:51:0x00ec, B:49:0x00e1), top: B:65:0x002f }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        ccvi ccviVar;
        ccvd ccvdVar;
        if (fcxyVar instanceof ccvi) {
            ccviVar = (ccvi) fcxyVar;
            int i = ccviVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ccviVar.c = i - Integer.MIN_VALUE;
            } else {
                ccviVar = new ccvi(this, fcxyVar);
            }
        }
        Object obj = ccviVar.a;
        fcyl fcylVar = fcyl.a;
        try {
            try {
            } catch (Exception e) {
                ekrw ekrwVarI = a.i();
                ekrwVarI.X(eksq.a, "BugleE2eeMls");
                ekrd ekrdVar = (ekrd) ekrwVarI;
                ekrdVar.Z(eksk.FULL);
                ((ekrd) ekrdVar.g(e).h("com/google/android/apps/messaging/shared/e2ee/mls/synclet/ZinniaMaintenanceSynclet", "runMlsTests", 249, "ZinniaMaintenanceSynclet.kt")).q("ZinniaMaintenanceSynclet: Exception during key package generation test.");
                if (e instanceof ccuy) {
                    ccviVar.c = 3;
                    if (g(9) != fcylVar) {
                    }
                } else if (e instanceof ccuz) {
                    ccviVar.c = 4;
                    if (g(10) != fcylVar) {
                    }
                } else if (e instanceof CancellationException) {
                    ccviVar.c = 5;
                    if (g(11) != fcylVar) {
                    }
                } else {
                    ccviVar.c = 6;
                    if (g(4) != fcylVar) {
                    }
                }
            }
        } catch (Exception e2) {
            ekrw ekrwVarI2 = a.i();
            ekrwVarI2.X(eksq.a, "BugleE2eeMls");
            ekrd ekrdVar2 = (ekrd) ekrwVarI2;
            ekrdVar2.Z(eksk.FULL);
            ((ekrd) ekrdVar2.g(e2).h("com/google/android/apps/messaging/shared/e2ee/mls/synclet/ZinniaMaintenanceSynclet", "runMlsTests", 271, "ZinniaMaintenanceSynclet.kt")).q("ZinniaMaintenanceSynclet: Exception during group creation test.");
            if (e2 instanceof CancellationException) {
                ccviVar.c = 9;
            } else {
                ccviVar.c = 10;
            }
        }
        switch (ccviVar.c) {
            case 0:
                fctl.b(obj);
                ccvd ccvdVar2 = this.k;
                ccviVar.c = 1;
                if (ccvdVar2.c(ccviVar) != fcylVar) {
                    ccviVar.c = 2;
                    break;
                }
                return fcylVar;
            case 1:
                fctl.b(obj);
                ccviVar.c = 2;
                break;
            case 2:
                fctl.b(obj);
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleE2eeMls");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/e2ee/mls/synclet/ZinniaMaintenanceSynclet", "runMlsTests", 243, "ZinniaMaintenanceSynclet.kt")).q("ZinniaMaintenanceSynclet: Successful key package generation test.");
                ccvdVar = this.k;
                ccviVar.c = 7;
                if (ccvdVar.b(ccviVar) != fcylVar) {
                    ccviVar.c = 8;
                    break;
                }
                return fcylVar;
            case 3:
            case 4:
            case 5:
            case 6:
                fctl.b(obj);
                ccvdVar = this.k;
                ccviVar.c = 7;
                if (ccvdVar.b(ccviVar) != fcylVar) {
                }
                return fcylVar;
            case 7:
                fctl.b(obj);
                ccviVar.c = 8;
                break;
            case 8:
                fctl.b(obj);
                ekrw ekrwVarH2 = a.h();
                ekrwVarH2.X(eksq.a, "BugleE2eeMls");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/e2ee/mls/synclet/ZinniaMaintenanceSynclet", "runMlsTests", 265, "ZinniaMaintenanceSynclet.kt")).q("ZinniaMaintenanceSynclet: Successful group creation test.");
                return fctx.a;
            case 9:
            case 10:
                fctl.b(obj);
                return fctx.a;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(int i, fdap fdapVar, fcxy fcxyVar) {
        ccvj ccvjVar;
        if (fcxyVar instanceof ccvj) {
            ccvjVar = (ccvj) fcxyVar;
            int i2 = ccvjVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                ccvjVar.c = i2 - Integer.MIN_VALUE;
            } else {
                ccvjVar = new ccvj(this, fcxyVar);
            }
        }
        Object obj = ccvjVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = ccvjVar.c;
        try {
        } catch (CancellationException e) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleE2eeMls");
            ekrd ekrdVar = (ekrd) ekrwVarH;
            ekrdVar.Z(eksk.FULL);
            ekrd ekrdVar2 = (ekrd) ekrdVar.g(e).h("com/google/android/apps/messaging/shared/e2ee/mls/synclet/ZinniaMaintenanceSynclet", "runWithLogging", 298, "ZinniaMaintenanceSynclet.kt");
            if (i == 0) {
                throw null;
            }
            ekrdVar2.t("ZinniaMaintenanceSynclet: Job cancelled for %s.", ccve.a(i));
            ccvjVar.d = 0;
            ccvjVar.c = 2;
            if (g(11) != fcylVar) {
                return null;
            }
        } catch (Exception e2) {
            ekrw ekrwVarI = a.i();
            ekrwVarI.X(eksq.a, "BugleE2eeMls");
            ekrd ekrdVar3 = (ekrd) ekrwVarI;
            ekrdVar3.Z(eksk.FULL);
            ekrd ekrdVar4 = (ekrd) ekrdVar3.g(e2).h("com/google/android/apps/messaging/shared/e2ee/mls/synclet/ZinniaMaintenanceSynclet", "runWithLogging", 306, "ZinniaMaintenanceSynclet.kt");
            if (i == 0) {
                throw null;
            }
            ekrdVar4.t("ZinniaMaintenanceSynclet: Exception for %s.", ccve.a(i));
            ccvjVar.d = 0;
            ccvjVar.c = 3;
            if (g(i) != fcylVar) {
            }
        }
        if (i3 == 0) {
            fctl.b(obj);
            ccvjVar.d = i;
            ccvjVar.c = 1;
            Object objInvoke = fdapVar.invoke(ccvjVar);
            return objInvoke == fcylVar ? fcylVar : objInvoke;
        }
        if (i3 == 1) {
            int i4 = ccvjVar.d;
            fctl.b(obj);
            return obj;
        }
        if (i3 == 2) {
            fctl.b(obj);
            return null;
        }
        if (i3 != 3) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(obj);
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object g(int i) {
        this.j.e("Bugle.Mls.Synclet.ZinniaTest.Outcome", i - 1);
        return fctx.a;
    }
}
