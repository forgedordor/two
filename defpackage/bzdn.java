package defpackage;

import j$.util.function.Function$CC;
import java.util.List;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
final class bzdn extends fcyz implements fdat {
    int a;
    final /* synthetic */ bzds b;
    final /* synthetic */ List c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bzdn(bzds bzdsVar, List list, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.b = bzdsVar;
        this.c = list;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((bzdn) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0040, code lost:
    
        if (defpackage.fdxs.c(r5, r4) == r0) goto L15;
     */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fcyl fcylVar = fcyl.a;
        int i = this.a;
        fctl.b(obj);
        if (i != 0) {
            if (i == 1) {
            }
            return fctx.a;
        }
        eiju eijuVarS = this.b.c.s();
        this.a = 1;
        obj = fdxs.c(eijuVarS, this);
        if (obj != fcylVar) {
        }
        return fcylVar;
        if (((Boolean) obj).booleanValue()) {
            bzds bzdsVar = this.b;
            final long size = this.c.size();
            final aurx aurxVar = bzdsVar.c;
            eiju eijuVarZ = aurxVar.z(new Function() { // from class: auqz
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
                    ausj ausjVar = ((aumq) aumgVar.instance).C;
                    if (ausjVar == null) {
                        ausjVar = ausj.a;
                    }
                    long j = size;
                    aurx aurxVar2 = aurxVar;
                    long j2 = ausjVar.e;
                    long j3 = ausjVar.f;
                    aurxVar2.al(j3, j, j2, "The backed up message count will be more than the total messages to backup");
                    ausi ausiVar = (ausi) ausjVar.toBuilder();
                    ausiVar.copyOnWrite();
                    ausj ausjVar2 = (ausj) ausiVar.instance;
                    ausjVar2.b |= 32;
                    ausjVar2.f = j3 + j;
                    aumgVar.copyOnWrite();
                    aumq aumqVar = (aumq) aumgVar.instance;
                    ausj ausjVar3 = (ausj) ausiVar.build();
                    ausjVar3.getClass();
                    aumqVar.C = ausjVar3;
                    aumqVar.b |= 1073741824;
                    return aumgVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            this.a = 2;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new bzdn(this.b, this.c, fcxyVar);
    }
}
