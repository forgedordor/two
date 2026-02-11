package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class wed implements fdpm {
    final /* synthetic */ fdpm a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public wed(fdpm fdpmVar) {
        this.a = fdpmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        wec wecVar;
        if (fcxyVar instanceof wec) {
            wecVar = (wec) fcxyVar;
            int i = wecVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                wecVar.b = i - Integer.MIN_VALUE;
            } else {
                wecVar = new wec(this, fcxyVar);
            }
        }
        Object obj2 = wecVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = wecVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            List<vvs> list = ((vvw) obj).b;
            ArrayList arrayList = new ArrayList();
            for (vvs vvsVar : list) {
                vvsVar.getClass();
                web webVar = null;
                if (vvsVar instanceof vvr) {
                    vvr vvrVar = (vvr) vvsVar;
                    dltd dltdVar = vvrVar.a;
                    dojv dojvVar = dltdVar instanceof dojv ? (dojv) dltdVar : null;
                    if (dojvVar != null) {
                        webVar = new web(dojvVar, vvrVar.c);
                    }
                } else if (vvsVar instanceof vvn) {
                    vvn vvnVar = (vvn) vvsVar;
                    dltn dltnVar = vvnVar.b;
                    dojv dojvVar2 = dltnVar instanceof dojv ? (dojv) dltnVar : null;
                    if (dojvVar2 != null) {
                        webVar = new web(dojvVar2, vvnVar.a);
                    }
                } else if (!(vvsVar instanceof vvo) && !(vvsVar instanceof vvm)) {
                    throw new fctg();
                }
                if (webVar != null) {
                    arrayList.add(webVar);
                }
            }
            wecVar.b = 1;
            if (fdpmVar.fO(arrayList, wecVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj2);
        }
        return fctx.a;
    }
}
