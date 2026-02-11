package defpackage;

import androidx.work.WorkerParameters;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cmkw implements egsc {
    public static final eksp a = eksp.c("BugleSimStateTracker");
    public final cmjl b;
    private final fdjx c;
    private final fcyh d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cmkw(fdjx fdjxVar, fcyh fcyhVar, cmjl cmjlVar) {
        fdjxVar.getClass();
        fcyhVar.getClass();
        cmjlVar.getClass();
        this.c = fdjxVar;
        this.d = fcyhVar;
        this.b = cmjlVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsp
    public final /* synthetic */ ListenableFuture a(WorkerParameters workerParameters) {
        return egso.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.egsc, defpackage.egsp
    public final ListenableFuture b(WorkerParameters workerParameters) {
        workerParameters.getClass();
        return auvw.c(this.c, fcyi.a, fdjz.a, new cmku(this, workerParameters, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(eoaz eoazVar, fcxy fcxyVar) throws Throwable {
        cmkq cmkqVar;
        if (fcxyVar instanceof cmkq) {
            cmkqVar = (cmkq) fcxyVar;
            int i = cmkqVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmkqVar.c = i - Integer.MIN_VALUE;
            } else {
                cmkqVar = new cmkq(this, fcxyVar);
            }
        }
        Object obj = cmkqVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cmkqVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            fdkf fdkfVarC = this.b.c(eoazVar);
            cmkqVar.c = 1;
            if (fdkfVarC.c(cmkqVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        return new qao();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(pzs pzsVar, fcxy fcxyVar) throws Throwable {
        cmkr cmkrVar;
        int[] iArr;
        if (fcxyVar instanceof cmkr) {
            cmkrVar = (cmkr) fcxyVar;
            int i = cmkrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmkrVar.c = i - Integer.MIN_VALUE;
            } else {
                cmkrVar = new cmkr(this, fcxyVar);
            }
        }
        Object obj = cmkrVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cmkrVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            Object obj2 = pzsVar.b.get("unstable_subscription_id_list");
            ArrayList arrayList = null;
            if (obj2 instanceof Object[]) {
                Object[] objArr = (Object[]) obj2;
                if (objArr instanceof Object[]) {
                    int length = objArr.length;
                    pzq pzqVar = new pzq(obj2);
                    iArr = new int[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        iArr[i3] = ((Number) pzqVar.invoke(Integer.valueOf(i3))).intValue();
                    }
                } else {
                    iArr = null;
                }
                if (iArr != null) {
                    arrayList = new ArrayList(iArr.length);
                    for (int i4 : iArr) {
                        arrayList.add(new dggr(i4));
                    }
                }
                if (arrayList == null || arrayList.isEmpty()) {
                    a.n().q("No unstable subscription Ids provided.");
                    return new qam();
                }
                fdkf fdkfVarB = this.b.b(arrayList, eoaz.UPDATE_TRIGGER_UNSTABLE_SUBSCRIPTION);
                cmkrVar.c = 1;
                if (fdkfVarB.c(cmkrVar) == fcylVar) {
                    return fcylVar;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        return new qao();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(eoaz eoazVar, fcxy fcxyVar) throws Throwable {
        cmkt cmktVar;
        if (fcxyVar instanceof cmkt) {
            cmktVar = (cmkt) fcxyVar;
            int i = cmktVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cmktVar.c = i - Integer.MIN_VALUE;
            } else {
                cmktVar = new cmkt(this, fcxyVar);
            }
        }
        Object objA = cmktVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cmktVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            fcyh fcyhVarA = eicg.a(this.d);
            cmks cmksVar = new cmks(null, this, eoazVar);
            cmktVar.c = 1;
            objA = fdin.a(fcyhVarA, cmksVar, cmktVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        objA.getClass();
        return objA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00bc, code lost:
    
        if (r12 != r1) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00c7, code lost:
    
        if (r12 != r1) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x00d5, code lost:
    
        if (r12 != r1) goto L67;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00cc A[Catch: IllegalArgumentException -> 0x00db, TryCatch #0 {IllegalArgumentException -> 0x00db, blocks: (B:13:0x0029, B:59:0x00be, B:17:0x0036, B:63:0x00c9, B:18:0x003b, B:67:0x00d7, B:28:0x006d, B:54:0x00b1, B:57:0x00b6, B:61:0x00c1, B:65:0x00cc, B:50:0x00a8, B:51:0x00ad), top: B:72:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(WorkerParameters workerParameters, fcxy fcxyVar) throws Throwable {
        cmkv cmkvVar;
        int i;
        int i2;
        if (fcxyVar instanceof cmkv) {
            cmkvVar = (cmkv) fcxyVar;
            int i3 = cmkvVar.c;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                cmkvVar.c = i3 - Integer.MIN_VALUE;
            } else {
                cmkvVar = new cmkv(this, fcxyVar);
            }
        }
        Object objE = cmkvVar.a;
        Object obj = fcyl.a;
        int i4 = cmkvVar.c;
        try {
            if (i4 != 0) {
                if (i4 == 1) {
                    fctl.b(objE);
                    return (qap) objE;
                }
                if (i4 == 2) {
                    fctl.b(objE);
                    return (qap) objE;
                }
                if (i4 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objE);
                return (qap) objE;
            }
            fctl.b(objE);
            pzs pzsVar = workerParameters.b;
            String strD = pzsVar.d("sim_state_delay_type");
            if (strD == null) {
                return new qam();
            }
            char c = 0;
            eoaz eoazVarB = eoaz.b(pzsVar.a("update_trigger", 0));
            if (eoazVarB == null) {
                eoazVarB = eoaz.UPDATE_TRIGGER_UNKNOWN;
            }
            a.n().t("Input work type: %s", strD);
            int iHashCode = strD.hashCode();
            if (iHashCode == -2085550814) {
                if (!strD.equals("VERIFY_UNSTABLE_SUBSCRIPTION")) {
                }
                if (c == 0) {
                }
                i2 = i - 1;
                if (i2 == 0) {
                }
                return obj;
            }
            if (iHashCode == -1336946306) {
                if (strD.equals("VERIFY_SIM_REMOVAL")) {
                    c = 1;
                }
                if (c == 0) {
                }
                i2 = i - 1;
                if (i2 == 0) {
                }
                return obj;
            }
            c = (iHashCode == 959368501 && strD.equals("UPDATE_PHONE_SIMS_STATE")) ? (char) 2 : (char) 65535;
            if (c == 0) {
                i = 1;
            } else if (c == 1) {
                i = 2;
            } else {
                if (c != 2) {
                    throw new IllegalArgumentException();
                }
                i = 3;
            }
            i2 = i - 1;
            if (i2 == 0) {
                pzsVar.getClass();
                cmkvVar.c = 1;
                objE = e(pzsVar, cmkvVar);
            } else if (i2 != 1) {
                cmkvVar.c = 3;
                objE = f(eoazVarB, cmkvVar);
            } else {
                cmkvVar.c = 2;
                objE = d(eoazVarB, cmkvVar);
            }
            return obj;
        } catch (IllegalArgumentException unused) {
            return new qam();
        }
    }

    @Override // defpackage.egsp
    public final /* synthetic */ void c(egsf egsfVar) {
    }
}
