package defpackage;

import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: PG */
/* loaded from: classes.dex */
public abstract class pfl extends lvv {
    public final pex a;
    public final fcyh i;
    private final pdq j;
    private final pdu l;
    private final boolean k = true;
    public final AtomicBoolean h = new AtomicBoolean(true);
    private final AtomicBoolean m = new AtomicBoolean(false);
    private final AtomicBoolean n = new AtomicBoolean(false);

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public pfl(pex pexVar, pdq pdqVar, String[] strArr) {
        this.a = pexVar;
        this.j = pdqVar;
        this.l = new pfi(strArr, this);
        this.i = pexVar.r() ? pexVar.j() : fcyi.a;
    }

    public abstract Object b();

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b6 A[Catch: all -> 0x002c, Exception -> 0x002f, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x002f, blocks: (B:12:0x0027, B:40:0x00b6), top: B:58:0x0027, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cd A[Catch: all -> 0x002c, TRY_LEAVE, TryCatch #1 {all -> 0x002c, blocks: (B:12:0x0027, B:38:0x00ae, B:40:0x00b6, B:47:0x00cd, B:44:0x00c3, B:45:0x00ca), top: B:58:0x0027, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00ac -> B:38:0x00ae). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x00dc -> B:52:0x00dd). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        pfk pfkVar;
        if (fcxyVar instanceof pfk) {
            pfkVar = (pfk) fcxyVar;
            int i = pfkVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                pfkVar.d = i - Integer.MIN_VALUE;
            } else {
                pfkVar = new pfk(this, fcxyVar);
            }
        }
        Object objB = pfkVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = pfkVar.d;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            int i3 = pfkVar.a;
            try {
                try {
                    fctl.b(objB);
                    while (this.h.compareAndSet(true, false)) {
                        pfkVar.a = 1;
                        pfkVar.d = 1;
                        objB = b();
                        if (objB == fcylVar) {
                            return fcylVar;
                        }
                        i3 = 1;
                    }
                    if (i3 != 0) {
                        j(objB);
                    }
                    if (i3 != 0 || !this.h.get()) {
                        return fctx.a;
                    }
                    if (this.m.compareAndSet(false, true)) {
                        i3 = 0;
                        if (i3 != 0) {
                        }
                        return fctx.a;
                    }
                    objB = null;
                    i3 = 0;
                    while (this.h.compareAndSet(true, false)) {
                    }
                    if (i3 != 0) {
                    }
                    if (i3 != 0) {
                    }
                    return fctx.a;
                } catch (Exception e) {
                    throw new RuntimeException("Exception while computing database live data.", e);
                }
            } finally {
                this.m.set(false);
            }
        }
        fctl.b(objB);
        if (this.n.compareAndSet(false, true)) {
            pex pexVar = this.a;
            pdu pduVar = this.l;
            pdz pdzVarB = pexVar.b();
            pduVar.getClass();
            pgo pgoVar = new pgo(pdzVarB, pduVar);
            fcti fctiVarF = pdzVarB.b.f(pgoVar.a);
            Object obj = fctiVarF.a;
            int[] iArr = (int[]) fctiVarF.b;
            peh pehVar = new peh(pgoVar, iArr, (String[]) obj);
            ReentrantLock reentrantLock = pdzVarB.d;
            reentrantLock.lock();
            try {
                Map map = pdzVarB.c;
                if ((map.containsKey(pgoVar) ? (peh) fcwa.e(map, pgoVar) : (peh) map.put(pgoVar, pehVar)) == null) {
                    pgn pgnVar = pdzVarB.b;
                    iArr.getClass();
                    if (pgnVar.c.a(iArr)) {
                        pgy.a(new pdv(pdzVarB, null));
                    }
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        if (this.m.compareAndSet(false, true)) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lvv
    protected final void h() {
        this.j.b.add(this);
        fdil.d(this.a.k(), this.i, null, new pfj(this, null), 2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.lvv
    protected final void i() {
        this.j.b.remove(this);
    }
}
