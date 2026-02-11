package defpackage;

import java.util.NoSuchElementException;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final /* synthetic */ class fdtc {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(fdpl fdplVar, fcxy fcxyVar) throws Throwable {
        fdsr fdsrVar;
        fdci fdciVar;
        fdvn e;
        fdso fdsoVar;
        Object obj;
        if (fcxyVar instanceof fdsr) {
            fdsrVar = (fdsr) fcxyVar;
            int i = fdsrVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdsrVar.b = i - Integer.MIN_VALUE;
            } else {
                fdsrVar = new fdsr(fcxyVar);
            }
        }
        Object obj2 = fdsrVar.a;
        Object obj3 = fcyl.a;
        int i2 = fdsrVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdci fdciVar2 = new fdci();
            fdciVar2.a = fdwz.a;
            fdso fdsoVar2 = new fdso(fdciVar2);
            try {
                fdsrVar.c = fdciVar2;
                fdsrVar.d = fdsoVar2;
                fdsrVar.b = 1;
                if (fdplVar.a(fdsoVar2, fdsrVar) == obj3) {
                    return obj3;
                }
                fdciVar = fdciVar2;
            } catch (fdvn e2) {
                fdciVar = fdciVar2;
                e = e2;
                fdsoVar = fdsoVar2;
                fdwu.a(e, fdsoVar);
                fdlw.f(fdsrVar.u());
                obj = fdciVar.a;
                if (obj != fdwz.a) {
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdsoVar = fdsrVar.d;
            fdciVar = fdsrVar.c;
            try {
                fctl.b(obj2);
            } catch (fdvn e3) {
                e = e3;
                fdwu.a(e, fdsoVar);
                fdlw.f(fdsrVar.u());
                obj = fdciVar.a;
                if (obj != fdwz.a) {
                }
            }
        }
        obj = fdciVar.a;
        if (obj != fdwz.a) {
            return obj;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0069 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(fdpl fdplVar, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        fdss fdssVar;
        fdci fdciVar;
        fdvn e;
        fdsq fdsqVar;
        Object obj;
        if (fcxyVar instanceof fdss) {
            fdssVar = (fdss) fcxyVar;
            int i = fdssVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdssVar.b = i - Integer.MIN_VALUE;
            } else {
                fdssVar = new fdss(fcxyVar);
            }
        }
        Object obj2 = fdssVar.a;
        Object obj3 = fcyl.a;
        int i2 = fdssVar.b;
        if (i2 == 0) {
            fctl.b(obj2);
            fdci fdciVar2 = new fdci();
            fdciVar2.a = fdwz.a;
            fdsq fdsqVar2 = new fdsq(fdatVar, fdciVar2);
            try {
                fdssVar.c = fdciVar2;
                fdssVar.d = fdsqVar2;
                fdssVar.b = 1;
                if (fdplVar.a(fdsqVar2, fdssVar) == obj3) {
                    return obj3;
                }
                fdciVar = fdciVar2;
            } catch (fdvn e2) {
                fdciVar = fdciVar2;
                e = e2;
                fdsqVar = fdsqVar2;
                fdwu.a(e, fdsqVar);
                fdlw.f(fdssVar.u());
                obj = fdciVar.a;
                if (obj != fdwz.a) {
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdsqVar = fdssVar.d;
            fdciVar = fdssVar.c;
            try {
                fctl.b(obj2);
            } catch (fdvn e3) {
                e = e3;
                fdwu.a(e, fdsqVar);
                fdlw.f(fdssVar.u());
                obj = fdciVar.a;
                if (obj != fdwz.a) {
                }
            }
        }
        obj = fdciVar.a;
        if (obj != fdwz.a) {
            return obj;
        }
        throw new NoSuchElementException("Expected at least one element matching the predicate");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object c(fdpl fdplVar, fcxy fcxyVar) throws Throwable {
        fdsw fdswVar;
        fdci fdciVar;
        fdvn e;
        fdst fdstVar;
        if (fcxyVar instanceof fdsw) {
            fdswVar = (fdsw) fcxyVar;
            int i = fdswVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdswVar.b = i - Integer.MIN_VALUE;
            } else {
                fdswVar = new fdsw(fcxyVar);
            }
        }
        Object obj = fdswVar.a;
        Object obj2 = fcyl.a;
        int i2 = fdswVar.b;
        if (i2 == 0) {
            fctl.b(obj);
            fdci fdciVar2 = new fdci();
            fdst fdstVar2 = new fdst(fdciVar2);
            try {
                fdswVar.c = fdciVar2;
                fdswVar.d = fdstVar2;
                fdswVar.b = 1;
                if (fdplVar.a(fdstVar2, fdswVar) == obj2) {
                    return obj2;
                }
                fdciVar = fdciVar2;
            } catch (fdvn e2) {
                fdciVar = fdciVar2;
                e = e2;
                fdstVar = fdstVar2;
                fdwu.a(e, fdstVar);
                fdlw.f(fdswVar.u());
                return fdciVar.a;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdstVar = fdswVar.d;
            fdciVar = fdswVar.c;
            try {
                fctl.b(obj);
            } catch (fdvn e3) {
                e = e3;
                fdwu.a(e, fdstVar);
                fdlw.f(fdswVar.u());
                return fdciVar.a;
            }
        }
        return fdciVar.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object d(fdpl fdplVar, fdat fdatVar, fcxy fcxyVar) throws Throwable {
        fdsx fdsxVar;
        fdci fdciVar;
        fdvn e;
        fdsv fdsvVar;
        if (fcxyVar instanceof fdsx) {
            fdsxVar = (fdsx) fcxyVar;
            int i = fdsxVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdsxVar.b = i - Integer.MIN_VALUE;
            } else {
                fdsxVar = new fdsx(fcxyVar);
            }
        }
        Object obj = fdsxVar.a;
        Object obj2 = fcyl.a;
        int i2 = fdsxVar.b;
        if (i2 == 0) {
            fctl.b(obj);
            fdci fdciVar2 = new fdci();
            fdsv fdsvVar2 = new fdsv(fdatVar, fdciVar2);
            try {
                fdsxVar.c = fdciVar2;
                fdsxVar.d = fdsvVar2;
                fdsxVar.b = 1;
                if (fdplVar.a(fdsvVar2, fdsxVar) == obj2) {
                    return obj2;
                }
                fdciVar = fdciVar2;
            } catch (fdvn e2) {
                fdciVar = fdciVar2;
                e = e2;
                fdsvVar = fdsvVar2;
                fdwu.a(e, fdsvVar);
                fdlw.f(fdsxVar.u());
                return fdciVar.a;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdsvVar = fdsxVar.d;
            fdciVar = fdsxVar.c;
            try {
                fctl.b(obj);
            } catch (fdvn e3) {
                e = e3;
                fdwu.a(e, fdsvVar);
                fdlw.f(fdsxVar.u());
                return fdciVar.a;
            }
        }
        return fdciVar.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object e(fdpl fdplVar, fcxy fcxyVar) throws Throwable {
        fdsy fdsyVar;
        fdci fdciVar;
        if (fcxyVar instanceof fdsy) {
            fdsyVar = (fdsy) fcxyVar;
            int i = fdsyVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdsyVar.b = i - Integer.MIN_VALUE;
            } else {
                fdsyVar = new fdsy(fcxyVar);
            }
        }
        Object obj = fdsyVar.a;
        Object obj2 = fcyl.a;
        int i2 = fdsyVar.b;
        if (i2 == 0) {
            fctl.b(obj);
            fdci fdciVar2 = new fdci();
            fdciVar2.a = fdwz.a;
            fdpm fdszVar = new fdsz(fdciVar2);
            fdsyVar.c = fdciVar2;
            fdsyVar.b = 1;
            if (fdplVar.a(fdszVar, fdsyVar) == obj2) {
                return obj2;
            }
            fdciVar = fdciVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdciVar = fdsyVar.c;
            fctl.b(obj);
        }
        Object obj3 = fdciVar.a;
        if (obj3 != fdwz.a) {
            return obj3;
        }
        throw new NoSuchElementException("Expected at least one element");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object f(fdpl fdplVar, fcxy fcxyVar) throws Throwable {
        fdta fdtaVar;
        fdci fdciVar;
        if (fcxyVar instanceof fdta) {
            fdtaVar = (fdta) fcxyVar;
            int i = fdtaVar.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                fdtaVar.b = i - Integer.MIN_VALUE;
            } else {
                fdtaVar = new fdta(fcxyVar);
            }
        }
        Object obj = fdtaVar.a;
        Object obj2 = fcyl.a;
        int i2 = fdtaVar.b;
        if (i2 == 0) {
            fctl.b(obj);
            fdci fdciVar2 = new fdci();
            fdciVar2.a = fdwz.a;
            fdpm fdtbVar = new fdtb(fdciVar2);
            fdtaVar.c = fdciVar2;
            fdtaVar.b = 1;
            if (fdplVar.a(fdtbVar, fdtaVar) == obj2) {
                return obj2;
            }
            fdciVar = fdciVar2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdciVar = fdtaVar.c;
            fctl.b(obj);
        }
        Object obj3 = fdciVar.a;
        if (obj3 != fdwz.a) {
            return obj3;
        }
        throw new NoSuchElementException("Flow is empty");
    }
}
