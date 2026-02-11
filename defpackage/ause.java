package defpackage;

import j$.util.function.Function$CC;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class ause {
    public final fdjx a;
    private final aurx b;
    private final bzox c;
    private final bzrq d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ause(aurx aurxVar, fdjx fdjxVar, bzox bzoxVar, bzrq bzrqVar) {
        aurxVar.getClass();
        fdjxVar.getClass();
        bzoxVar.getClass();
        bzrqVar.getClass();
        this.b = aurxVar;
        this.a = fdjxVar;
        this.c = bzoxVar;
        this.d = bzrqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0068, code lost:
    
        if (defpackage.fdxs.c(r6, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(final boolean z, fcxy fcxyVar) throws Throwable {
        ausc auscVar;
        if (fcxyVar instanceof ausc) {
            auscVar = (ausc) fcxyVar;
            int i = auscVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                auscVar.d = i - Integer.MIN_VALUE;
            } else {
                auscVar = new ausc(this, fcxyVar);
            }
        }
        Object obj = auscVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = auscVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            bzox bzoxVar = this.c;
            auscVar.a = z;
            auscVar.d = 1;
            if (bzoxVar.b(z, auscVar) != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            return fctx.a;
        }
        z = auscVar.a;
        fctl.b(obj);
        this.d.e(z);
        final aurx aurxVar = this.b;
        eiju eijuVarH = aurxVar.z(new Function() { // from class: auqk
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            /* renamed from: andThen */
            public final /* synthetic */ Function mo536andThen(Function function) {
                return Function$CC.$default$andThen(this, function);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Function
            public final Object apply(Object obj2) {
                aumg aumgVar = (aumg) obj2;
                cqce cqceVar = aurx.a;
                aumgVar.copyOnWrite();
                aumq aumqVar = (aumq) aumgVar.instance;
                aumq aumqVar2 = aumq.a;
                aumqVar.b |= 1;
                aumqVar.d = z;
                return aumgVar;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Function compose(Function function) {
                return Function$CC.$default$compose(this, function);
            }
        }).h(new ejvr() { // from class: auql
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.ejvr
            public final Object apply(Object obj2) {
                aurxVar.K();
                return null;
            }
        }, aurxVar.f);
        auscVar.d = 2;
    }
}
