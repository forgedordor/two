package defpackage;

import android.content.Context;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bzht implements bzho {
    public static final cqce a = cqce.g("BugleCms", "CmsBatchBackupCompletionProcessorImpl");
    public final dqsn b;
    public final aurx c;
    public final caby d;
    public final cogw e;
    public final bzky f;
    public final caru g;
    public final bzug h;
    public final bzuq i;
    public final aukz j;
    public final fcsu k;
    public final fcsu l;
    public final autx m;
    public final apow n;
    public final egzh o;
    public final fdjx p;
    public final fcsu q;
    public final fcsu r;
    public final appn s;
    public final bzlr t;
    private final axlf u;
    private final Context v;

    /* compiled from: PG */
    public interface a {
        cpup fC();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bzht(dqsn dqsnVar, aurx aurxVar, caby cabyVar, cogw cogwVar, bzky bzkyVar, caru caruVar, bzug bzugVar, bzuq bzuqVar, aukz aukzVar, axlf axlfVar, fcsu fcsuVar, @apop fcsu fcsuVar2, autx autxVar, apow apowVar, egzh egzhVar, Context context, fdjx fdjxVar, fcsu fcsuVar3, fcsu fcsuVar4, appn appnVar, bzlr bzlrVar) {
        dqsnVar.getClass();
        aurxVar.getClass();
        cogwVar.getClass();
        aukzVar.getClass();
        axlfVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        autxVar.getClass();
        apowVar.getClass();
        egzhVar.getClass();
        context.getClass();
        fdjxVar.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        this.b = dqsnVar;
        this.c = aurxVar;
        this.d = cabyVar;
        this.e = cogwVar;
        this.f = bzkyVar;
        this.g = caruVar;
        this.h = bzugVar;
        this.i = bzuqVar;
        this.j = aukzVar;
        this.u = axlfVar;
        this.k = fcsuVar;
        this.l = fcsuVar2;
        this.m = autxVar;
        this.n = apowVar;
        this.o = egzhVar;
        this.v = context;
        this.p = fdjxVar;
        this.q = fcsuVar3;
        this.r = fcsuVar4;
        this.s = appnVar;
        this.t = bzlrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v5, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.bzho
    public final boolean a(ekgb ekgbVar, ekgb ekgbVar2) {
        ekgbVar.getClass();
        ekgbVar2.getClass();
        if (!ekgbVar.isEmpty()) {
            return false;
        }
        final ArrayList arrayList = new ArrayList(fcva.p(ekgbVar2, 10));
        ekqh it = ekgbVar2.iterator();
        while (it.hasNext()) {
            arrayList.add(bzio.b((byiv) it.next()));
        }
        cbfd cbfdVarA = cbfi.a();
        cbfdVarA.A("isBatchBackupComplete");
        cbfdVarA.e(new Function() { // from class: bzhp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                cbfh cbfhVar = (cbfh) obj;
                cbfhVar.i("cms_batch_backup");
                cbfhVar.b(arrayList);
                return cbfhVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        });
        return cbfdVarA.b().h() == 0;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
    
        if (defpackage.fdxs.c(r6, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, fcxy fcxyVar) throws Throwable {
        bzhv bzhvVar;
        if (fcxyVar instanceof bzhv) {
            bzhvVar = (bzhv) fcxyVar;
            int i2 = bzhvVar.c;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                bzhvVar.c = i2 - Integer.MIN_VALUE;
            } else {
                bzhvVar = new bzhv(this, fcxyVar);
            }
        }
        Object objC = bzhvVar.a;
        fcyl fcylVar = fcyl.a;
        int i3 = bzhvVar.c;
        if (i3 == 0) {
            fctl.b(objC);
            eiju eijuVarB = this.u.b(i);
            bzhvVar.c = 1;
            objC = fdxs.c(eijuVarB, bzhvVar);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return fctx.a;
        }
        fctl.b(objC);
        eiju eijuVarA = ((a) ehlh.a(this.v, a.class, (efwo) objC)).fC().a(1);
        bzhvVar.c = 2;
    }
}
