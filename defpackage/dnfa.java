package defpackage;

import j$.time.Duration;
import j$.time.Instant;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnfa {
    public static final ekrg a = ekrg.c("com/google/android/libraries/compose/core/data/usage/FrecencyProcessor");
    public final eony b;
    public final dngc c;
    public final fdap d;
    public final feav e = new feaz();
    public Map f;
    private final dnfv g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnfa(eony eonyVar, dngc dngcVar, dnfv dnfvVar, fdap fdapVar) {
        this.b = eonyVar;
        this.c = dngcVar;
        this.g = dnfvVar;
        this.d = fdapVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static /* synthetic */ Object f(dnfa dnfaVar, Iterable iterable, Instant instant, dnce dnceVar, int i, fcxy fcxyVar, int i2) {
        if ((i2 & 2) != 0) {
            instant = dnfaVar.b.a();
        }
        Instant instant2 = instant;
        if ((i2 & 8) != 0) {
            i = 50;
        }
        return dnfaVar.b(iterable, instant2, dnceVar, i, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final double a(dnft dnftVar, Instant instant, dnce dnceVar) {
        double d = fdbq.f(dnftVar.a(), dnceVar) ? this.g.a : this.g.b;
        Duration.between(dnftVar.b(), instant).getClass();
        return d * Math.pow(0.95d, Math.sqrt(r5.toMillis() / this.g.c.toMillis()) + 1.0d) * 5.0d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object b(Iterable iterable, Instant instant, dnce dnceVar, int i, fcxy fcxyVar) {
        return this.c.c("FrecencyProcessor#computeFrecent", new dnew(this, iterable, instant, dnceVar, i, null), fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0081 A[Catch: all -> 0x0099, TRY_ENTER, TryCatch #0 {all -> 0x0099, blocks: (B:27:0x007a, B:30:0x0081, B:31:0x0085, B:33:0x008c, B:35:0x0091), top: B:41:0x007a }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c A[Catch: all -> 0x0099, TryCatch #0 {all -> 0x0099, blocks: (B:27:0x007a, B:30:0x0081, B:31:0x0085, B:33:0x008c, B:35:0x0091), top: B:41:0x007a }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(Object obj, dnce dnceVar, Instant instant, int i, fcxy fcxyVar) throws Throwable {
        dney dneyVar;
        dnfa dnfaVar;
        feav feavVar;
        Object obj2;
        int i2;
        Map map;
        Map map2;
        if (fcxyVar instanceof dney) {
            dneyVar = (dney) fcxyVar;
            int i3 = dneyVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dneyVar.e = i3 - Integer.MIN_VALUE;
            } else {
                dneyVar = new dney(this, fcxyVar);
            }
        }
        dney dneyVar2 = dneyVar;
        Object obj3 = dneyVar2.c;
        fcyl fcylVar = fcyl.a;
        int i4 = dneyVar2.e;
        if (i4 == 0) {
            fctl.b(obj3);
            if (this.f == null) {
                fcvo fcvoVar = fcvo.a;
                dneyVar2.a = obj;
                dneyVar2.b = i;
                dneyVar2.e = 1;
                dnfaVar = this;
                if (dnfaVar.b(fcvoVar, instant, dnceVar, i, dneyVar2) != fcylVar) {
                    i = i;
                }
                return fcylVar;
            }
            dnfaVar = this;
        } else {
            if (i4 != 1) {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i2 = dneyVar2.b;
                feavVar = dneyVar2.f;
                obj2 = dneyVar2.a;
                fctl.b(obj3);
                dnfaVar = this;
                try {
                    map = dnfaVar.f;
                    Map map3 = null;
                    if (map == null) {
                        fdbq.c("scores");
                        map = null;
                    }
                    map.remove(obj2);
                    map2 = dnfaVar.f;
                    if (map2 != null) {
                        fdbq.c("scores");
                    } else {
                        map3 = map2;
                    }
                    return e(map3, i2);
                } finally {
                    feavVar.d();
                }
            }
            int i5 = dneyVar2.b;
            Object obj4 = dneyVar2.a;
            fctl.b(obj3);
            dnfaVar = this;
            i = i5;
            obj = obj4;
        }
        feavVar = dnfaVar.e;
        dneyVar2.a = obj;
        dneyVar2.f = (feaz) feavVar;
        dneyVar2.b = i;
        dneyVar2.e = 2;
        if (feavVar.b(dneyVar2) != fcylVar) {
            obj2 = obj;
            i2 = i;
            map = dnfaVar.f;
            Map map32 = null;
            if (map == null) {
            }
            map.remove(obj2);
            map2 = dnfaVar.f;
            if (map2 != null) {
            }
            return e(map32, i2);
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x007b, code lost:
    
        if (r12.b(r6) != r0) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(dnft dnftVar, Instant instant, dnce dnceVar, int i, fcxy fcxyVar) throws Throwable {
        dnez dnezVar;
        dnfa dnfaVar;
        int i2;
        double dA;
        feav feavVar;
        if (fcxyVar instanceof dnez) {
            dnezVar = (dnez) fcxyVar;
            int i3 = dnezVar.e;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                dnezVar.e = i3 - Integer.MIN_VALUE;
            } else {
                dnezVar = new dnez(this, fcxyVar);
            }
        }
        dnez dnezVar2 = dnezVar;
        Object obj = dnezVar2.c;
        fcyl fcylVar = fcyl.a;
        int i4 = dnezVar2.e;
        if (i4 == 0) {
            fctl.b(obj);
            if (this.f == null) {
                List listB = fcva.b(dnftVar);
                dnezVar2.e = 1;
                Object objB = b(listB, instant, dnceVar, i, dnezVar2);
                if (objB != fcylVar) {
                    return objB;
                }
            } else {
                dnfaVar = this;
                i2 = i;
                dA = a(dnftVar, instant, dnceVar);
                feavVar = dnfaVar.e;
                dnezVar2.f = (dneb) dnftVar;
                dnezVar2.g = (feaz) feavVar;
                dnezVar2.a = i2;
                dnezVar2.b = dA;
                dnezVar2.e = 2;
            }
            return fcylVar;
        }
        if (i4 == 1) {
            fctl.b(obj);
            return obj;
        }
        if (i4 != 2) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        double d = dnezVar2.b;
        int i5 = dnezVar2.a;
        feaz feazVar = dnezVar2.g;
        dneb dnebVar = dnezVar2.f;
        fctl.b(obj);
        dnfaVar = this;
        i2 = i5;
        feavVar = feazVar;
        dA = d;
        dnftVar = dnebVar;
        try {
            Object objInvoke = dnfaVar.d.invoke(dnftVar);
            Map map = dnfaVar.f;
            Map map2 = null;
            if (map == null) {
                fdbq.c("scores");
                map = null;
            }
            Object dnesVar = map.get(objInvoke);
            if (dnesVar == null) {
                dnesVar = new dnes(objInvoke, 0.0d);
                map.put(objInvoke, dnesVar);
            }
            ((dnes) dnesVar).b += dA;
            Map map3 = dnfaVar.f;
            if (map3 == null) {
                fdbq.c("scores");
            } else {
                map2 = map3;
            }
            return e(map2, i2);
        } finally {
            feavVar.d();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final fdev e(final Map map, final int i) {
        return (fdev) this.c.d("FrecencyProcessor#topEntityFrecencies", new fdae() { // from class: dnet
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                int i2 = i;
                return i2 == 0 ? fdeo.a : fdey.l(new fdfl(new fdeq(fcva.ax(map.values()), true, new fdap() { // from class: dnev
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.fdap
                    public final Object invoke(Object obj) {
                        dnes dnesVar = (dnes) obj;
                        dnesVar.getClass();
                        return Boolean.valueOf(dnesVar.b > 0.0d);
                    }
                }), new dnex()), i2);
            }
        });
    }
}
