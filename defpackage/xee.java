package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.videotrimmer.FileInfoResult;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class xee {
    public final afzc a;
    private final Context b;
    private final fdjx c;
    private final doht d;
    private final abvt e;
    private final wpa f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public xee(Context context, fdjx fdjxVar, doht dohtVar, wpa wpaVar, abvt abvtVar, afzc afzcVar) {
        context.getClass();
        fdjxVar.getClass();
        abvtVar.getClass();
        afzcVar.getClass();
        this.b = context;
        this.c = fdjxVar;
        this.d = dohtVar;
        this.f = wpaVar;
        this.e = abvtVar;
        this.a = afzcVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(vvs vvsVar, wlk wlkVar, fcxy fcxyVar) {
        xea xeaVar;
        if (fcxyVar instanceof xea) {
            xeaVar = (xea) fcxyVar;
            int i = xeaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xeaVar.c = i - Integer.MIN_VALUE;
            } else {
                xeaVar = new xea(this, fcxyVar);
            }
        }
        Object objB = xeaVar.a;
        Object obj = fcyl.a;
        int i2 = xeaVar.c;
        boolean zBooleanValue = true;
        if (i2 == 0) {
            fctl.b(objB);
            if (!((Boolean) daor.a.e()).booleanValue() || !(vvt.b(vvsVar) instanceof doie) || !vvt.e(vvsVar) || fdbq.f(vvt.a(vvsVar), new dlsx("com.samsung.app.newtrim", 2)) || !daom.a(this.b.getPackageManager())) {
                return false;
            }
            if (!(vvsVar instanceof vvo)) {
                if (!(vvsVar instanceof vvn) && !(vvsVar instanceof vvr)) {
                    if (vvsVar instanceof vvm) {
                        throw new IllegalStateException("Unexpected remote attachment in need of video trimming.");
                    }
                    throw new fctg();
                }
                doht dohtVar = this.d;
                long j = wlkVar.b;
                if (wpn.a(vvsVar, new wnn(doin.c, dohtVar, Long.valueOf(j))).a <= j) {
                    zBooleanValue = false;
                }
                return Boolean.valueOf(zBooleanValue);
            }
            xeaVar.c = 1;
            objB = b((vvo) vvsVar, wlkVar, xeaVar);
            if (objB == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objB);
        }
        zBooleanValue = ((Boolean) objB).booleanValue();
        return Boolean.valueOf(zBooleanValue);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(vvo vvoVar, wlk wlkVar, fcxy fcxyVar) throws Throwable {
        xeb xebVar;
        if (fcxyVar instanceof xeb) {
            xebVar = (xeb) fcxyVar;
            int i = xebVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xebVar.c = i - Integer.MIN_VALUE;
            } else {
                xebVar = new xeb(this, fcxyVar);
            }
        }
        Object objC = xebVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = xebVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objC);
            if (vvoVar.d != null) {
                doht dohtVar = this.d;
                long j = wlkVar.b;
                if (wpn.a(vvoVar, new wnn(doin.c, dohtVar, new Long(j))).a > j) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
            eiju eijuVarA = ((daot) this.e.a().get()).a(this.b, vvoVar.c);
            eijuVarA.getClass();
            xebVar.d = wlkVar;
            xebVar.c = 1;
            objC = fdxs.c(eijuVarA, xebVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wlkVar = xebVar.d;
            fctl.b(objC);
        }
        FileInfoResult fileInfoResult = (FileInfoResult) objC;
        if (fileInfoResult != null) {
            if (fileInfoResult.b > wlkVar.b) {
            }
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r8v11, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(vvs vvsVar, wlk wlkVar, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        xed xedVar;
        dltd dltdVar;
        vvs vvsVar2;
        dltd dltdVar2;
        vvs vvsVar3;
        if (fcxyVar instanceof xed) {
            xedVar = (xed) fcxyVar;
            int i = xedVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                xedVar.d = i - Integer.MIN_VALUE;
            } else {
                xedVar = new xed(this, fcxyVar);
            }
        }
        Object objA = xedVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = xedVar.d;
        if (i2 == 0) {
            fctl.b(objA);
            if (!(vvsVar instanceof vvo)) {
                if (vvsVar instanceof vvn) {
                    dltdVar = ((vvn) vvsVar).b;
                    vvsVar2 = vvsVar;
                } else {
                    if (!(vvsVar instanceof vvr)) {
                        if (vvsVar instanceof vvm) {
                            throw new IllegalStateException("Can't open video trimmer for remote attachment.");
                        }
                        throw new fctg();
                    }
                    dltdVar = ((vvr) vvsVar).a;
                    vvsVar2 = vvsVar;
                }
                wlk wlkVar2 = wlkVar;
                fdap fdapVar2 = fdapVar;
                dltdVar2 = dltdVar;
                vvl vvlVarA = vvsVar2.a();
                if (dltdVar2 instanceof doju) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                auvw.k(this.c, null, null, new xec(wlkVar2, this, dltdVar2, fdapVar2, vvlVarA, null), 3);
                return fctx.a;
            }
            xedVar.a = vvsVar;
            xedVar.e = wlkVar;
            xedVar.f = (wht) fdapVar;
            xedVar.d = 1;
            objA = this.f.a((vvp) vvsVar, xedVar);
            vvsVar3 = vvsVar;
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdapVar = xedVar.f;
            wlkVar = xedVar.e;
            Object obj = xedVar.a;
            fctl.b(objA);
            vvsVar3 = obj;
        }
        dltdVar = ((vvr) objA).a;
        vvsVar2 = vvsVar3;
        wlk wlkVar22 = wlkVar;
        fdap fdapVar22 = fdapVar;
        dltdVar2 = dltdVar;
        vvl vvlVarA2 = vvsVar2.a();
        if (dltdVar2 instanceof doju) {
        }
    }
}
