package defpackage;

import j$.util.concurrent.atomic.DesugarAtomicReference;
import j$.util.function.Function$CC;
import java.util.function.Function;
import java.util.function.UnaryOperator;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cfve implements cfvh {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/net/proxy/server/bindchannel/machine/PermanentFailureState");
    private final cfuz b;
    private final cfvj c;
    private final cftg d;
    private final String e = "PermanentFailure";

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cfve(cfuz cfuzVar, cfvj cfvjVar, cftg cftgVar) {
        this.b = cfuzVar;
        this.c = cfvjVar;
        this.d = cftgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cfvh
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        cfvd cfvdVar;
        Object objA;
        if (fcxyVar instanceof cfvd) {
            cfvdVar = (cfvd) fcxyVar;
            int i = cfvdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cfvdVar.c = i - Integer.MIN_VALUE;
            } else {
                cfvdVar = new cfvd(this, fcxyVar);
            }
        }
        Object obj = cfvdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cfvdVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            this.c.a();
            cftg cftgVar = this.d;
            cfvdVar.c = 1;
            objA = cftgVar.a(cfvdVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
            objA = ((fctk) obj).a;
        }
        Throwable thC = fctk.c(objA);
        if (thC != null) {
            ekrw ekrwVarJ = a.j();
            ekrwVarJ.X(eksq.a, "BugleBindChannelProxy");
            ((ekrd) ((ekrd) ekrwVarJ).g(thC).h("com/google/android/apps/messaging/shared/net/proxy/server/bindchannel/machine/PermanentFailureState", "onEntry", 31, "PermanentFailureState.kt")).q("Failed to notify the main process about the connection failure.");
        }
        if (fctk.d(objA)) {
            cfsr cfsrVar = (cfsr) objA;
            ezns eznsVar = cfsrVar.c;
            if (eznsVar == null) {
                eznsVar = ezns.a;
            }
            evqs evqsVar = eznsVar.b;
            evqsVar.getClass();
            if (evwm.b(evqsVar)) {
                cfvj cfvjVar = this.c;
                final ezns eznsVar2 = cfsrVar.c;
                if (eznsVar2 == null) {
                    eznsVar2 = ezns.a;
                }
                eznsVar2.getClass();
                DesugarAtomicReference.getAndUpdate(cfvjVar.c, new UnaryOperator() { // from class: cfvi
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    /* renamed from: andThen */
                    public final /* synthetic */ Function mo536andThen(Function function) {
                        return Function$CC.$default$andThen(this, function);
                    }

                    /* JADX DEBUG: Class process forced to load method for inline: eyze.a(ezkk):ezkl */
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.function.Function
                    public final Object apply(Object obj2) {
                        cfvn cfvnVar = (cfvn) obj2;
                        if (cfvnVar == null) {
                            throw new IllegalArgumentException("Previous request is empty - cannot update the AuthToken.");
                        }
                        ezkk ezkkVar = (ezkk) cfvnVar.a.toBuilder();
                        ezkkVar.getClass();
                        ezpp ezppVar = ((ezkl) ezkkVar.instance).c;
                        if (ezppVar == null) {
                            ezppVar = ezpp.a;
                        }
                        ezns eznsVar3 = eznsVar2;
                        ezppVar.getClass();
                        eyzl eyzlVarA = eyzk.a((ezpo) ezppVar.toBuilder());
                        evqs evqsVar2 = eznsVar3.b;
                        evqsVar2.getClass();
                        eyzlVarA.b(evqsVar2);
                        ezpp ezppVarA = eyzlVarA.a();
                        ezkkVar.copyOnWrite();
                        ezkl ezklVar = (ezkl) ezkkVar.instance;
                        ezklVar.c = ezppVarA;
                        ezklVar.b |= 1;
                        return new cfvn(eyze.a(ezkkVar), cfvnVar.b, cfvnVar.c);
                    }

                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    public final /* synthetic */ Function compose(Function function) {
                        return Function$CC.$default$compose(this, function);
                    }
                });
                this.b.a(cfuy.l);
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfvh
    public final String b() {
        return this.e;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cfvh
    public final Object c() {
        return fctx.a;
    }
}
