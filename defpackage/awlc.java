package defpackage;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awlc {
    private final fcsu a;
    private final fdjx b;
    private final List c;
    private final ReentrantLock d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awlc(fcsu fcsuVar, fdjx fdjxVar) {
        fcsuVar.getClass();
        fdjxVar.getClass();
        this.a = fcsuVar;
        this.b = fdjxVar;
        this.c = fcva.aq(fcvo.a);
        this.d = new ReentrantLock();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final eiju a(Function function) {
        return auvw.c(this.b, fcyi.a, fdjz.a, new awlb(this, function, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v5, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fdat fdatVar, fcxy fcxyVar) throws Throwable {
        awkz awkzVar;
        fdat fdatVar2;
        Iterator it;
        if (fcxyVar instanceof awkz) {
            awkzVar = (awkz) fcxyVar;
            int i = awkzVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                awkzVar.e = i - Integer.MIN_VALUE;
            } else {
                awkzVar = new awkz(this, fcxyVar);
            }
        }
        Object obj = awkzVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = awkzVar.e;
        if (i2 == 0) {
            fctl.b(obj);
            fdatVar2 = fdatVar;
            it = c().iterator();
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = awkzVar.b;
            Object obj3 = awkzVar.a;
            fctl.b(obj);
            fdatVar2 = obj3;
            it = obj2;
        }
        while (it.hasNext()) {
            Object next = it.next();
            awkzVar.a = fdatVar2;
            awkzVar.b = it;
            awkzVar.e = 1;
            if (fdatVar2.a(next, awkzVar) == fcylVar) {
                return fcylVar;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Collection c() {
        Object objB = this.a.b();
        objB.getClass();
        Set set = (Set) objB;
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            List list = this.c;
            reentrantLock.unlock();
            return fcwm.g(set, list);
        } catch (Throwable th) {
            reentrantLock.unlock();
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void d(Consumer consumer) {
        Iterator it = c().iterator();
        while (it.hasNext()) {
            consumer.accept(it.next());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void e(Object obj) {
        obj.getClass();
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            this.c.add(obj);
        } finally {
            reentrantLock.unlock();
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(Object obj) {
        obj.getClass();
        ReentrantLock reentrantLock = this.d;
        reentrantLock.lock();
        try {
            this.c.remove(obj);
        } finally {
            reentrantLock.unlock();
        }
    }
}
