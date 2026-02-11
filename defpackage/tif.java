package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class tif implements fdpm {
    final /* synthetic */ fdpm a;
    final /* synthetic */ tih b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public tif(fdpm fdpmVar, tih tihVar) {
        this.a = fdpmVar;
        this.b = tihVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Type inference failed for: r9v3, types: [alqm, java.lang.Object] */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        tie tieVar;
        Object tinVar;
        if (fcxyVar instanceof tie) {
            tieVar = (tie) fcxyVar;
            int i = tieVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                tieVar.b = i - Integer.MIN_VALUE;
            } else {
                tieVar = new tie(this, fcxyVar);
            }
        }
        Object obj2 = tieVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = tieVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdpm fdpmVar = this.a;
            Object obj3 = ((fctk) obj).a;
            tih tihVar = this.b;
            if (fctk.c(obj3) == null) {
                List<baie> list = (List) obj3;
                ArrayList arrayList = new ArrayList(fcva.p(list, 10));
                for (baie baieVar : list) {
                    tic ticVar = tihVar.a;
                    fdjx fdjxVar = tihVar.c;
                    fcyh fcyhVar = (fcyh) ticVar.a.b();
                    fcyhVar.getClass();
                    cpjp cpjpVar = (cpjp) ticVar.b.b();
                    cpjpVar.getClass();
                    eigp eigpVar = (eigp) ticVar.d.b();
                    eigpVar.getClass();
                    tib tibVar = new tib(fcyhVar, cpjpVar, ticVar.c, eigpVar, fdjxVar);
                    baieVar.getClass();
                    baieVar.e().isPresent();
                    ?? r9 = baieVar.e().get();
                    cczv cczvVar = alvx.a;
                    String strP = r9.p(((Boolean) new aluy().get()).booleanValue());
                    fcsu fcsuVar = tibVar.c;
                    String str = baieVar.b;
                    lbo lboVarA = lbo.a();
                    lbq lbqVar = lbu.a;
                    if (str == null) {
                        str = "";
                    }
                    String strC = lboVarA.c(str, lbqVar);
                    strC.getClass();
                    arrayList.add(new tik(strP, baieVar.a, fcsuVar, strC, new thy(tibVar)));
                }
                Object objE = ((cczi) tgd.a.get()).e();
                objE.getClass();
                tinVar = new tin(arrayList, ((Boolean) objE).booleanValue(), new tid(tihVar));
            } else {
                tinVar = til.a;
            }
            tieVar.b = 1;
            if (fdpmVar.fO(tinVar, tieVar) == fcylVar) {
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
