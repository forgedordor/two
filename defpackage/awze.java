package defpackage;

import j$.util.Optional;
import j$.util.function.Function$CC;
import java.util.concurrent.Callable;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awze implements bati {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/core/myidentity/MyIdentityForeignKeyUpgrader");
    public final arpd b;
    private final batf c;
    private final fdjx d;
    private final fdjx e;
    private final bvdj f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awze(batf batfVar, arpd arpdVar, fdjx fdjxVar, fdjx fdjxVar2) {
        batfVar.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        this.c = batfVar;
        this.b = arpdVar;
        this.d = fdjxVar;
        this.e = fdjxVar2;
        this.f = bvdj.MY_IDENTITY_FOREIGN_KEY;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bati
    public final long a() {
        return 2L;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bati
    public final bvdj b() {
        return this.f;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bati
    public final eiju c() {
        return auvw.c(this.d, fcyi.a, fdjz.a, new awzb(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bati
    public final eiju d(long j) {
        return auvw.c(this.e, fcyi.a, fdjz.a, new awzc(this, j, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.bati
    public final eiju e(Optional optional) {
        optional.getClass();
        return auvw.c(this.e, fcyi.a, fdjz.a, new awzd(this, optional, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) {
        awza awzaVar;
        if (fcxyVar instanceof awza) {
            awzaVar = (awza) fcxyVar;
            int i = awzaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awzaVar.c = i - Integer.MIN_VALUE;
            } else {
                awzaVar = new awza(this, fcxyVar);
            }
        }
        Object objC = awzaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = awzaVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            final batf batfVar = this.c;
            final bvdj bvdjVar = bvdj.PARTICIPANTS_TABLE_MY_IDENTITY;
            eiju eijuVarG = eijx.g(new Callable() { // from class: batc
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    ekgp ekgpVar = batfVar.a;
                    bvdj bvdjVar2 = bvdjVar;
                    final fcsu fcsuVar = (fcsu) ekgpVar.get(bvdjVar2);
                    ejyb.e(fcsuVar);
                    Function function = new Function() { // from class: batd
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        /* renamed from: andThen */
                        public final /* synthetic */ Function mo536andThen(Function function2) {
                            return Function$CC.$default$andThen(this, function2);
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return Boolean.valueOf(((bouo) obj).k() >= ((bati) fcsuVar.b()).a());
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Function compose(Function function2) {
                            return Function$CC.$default$compose(this, function2);
                        }
                    };
                    bouo bouoVarA = bovn.a(bvdjVar2);
                    Boolean bool = (Boolean) (bouoVarA != null ? function.apply(bouoVarA) : false);
                    bool.booleanValue();
                    return bool;
                }
            }, batfVar.c);
            eijuVarG.getClass();
            awzaVar.c = 1;
            objC = fdxs.c(eijuVarG, awzaVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        return ((Boolean) objC).booleanValue() ? basj.EXECUTE_UPGRADE : basj.DISABLED;
    }
}
