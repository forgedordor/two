package defpackage;

import j$.time.Duration;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class aisw implements aisp {
    public final aite a;
    private final fdjx b;
    private final dsvn c;
    private final cogw d;
    private final fcsu e;
    private final fcsu f;
    private final eksp g;
    private final ConcurrentHashMap h;
    private final ConcurrentHashMap i;
    private final AtomicInteger j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public aisw(fdjx fdjxVar, dsvn dsvnVar, cogw cogwVar, fcsu fcsuVar, fcsu fcsuVar2, aite aiteVar) {
        fdjxVar.getClass();
        dsvnVar.getClass();
        cogwVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        aiteVar.getClass();
        this.b = fdjxVar;
        this.c = dsvnVar;
        this.d = cogwVar;
        this.e = fcsuVar;
        this.f = fcsuVar2;
        this.a = aiteVar;
        this.g = eksp.c("BugleSemanticLogger");
        this.h = new ConcurrentHashMap();
        this.i = new ConcurrentHashMap();
        this.j = new AtomicInteger(1);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aisp
    public final void a(int i, enko enkoVar) {
        auvw.k(this.b, null, null, new aiss(i, enkoVar, this, null), 3);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.aisp
    public final aisq b(int i, Duration duration) {
        int andIncrement = this.j.getAndIncrement();
        aisq aisqVar = new aisq(this, andIncrement, i, this.d.a());
        this.h.put(Integer.valueOf(andIncrement), aisqVar);
        this.i.put(Integer.valueOf(aisqVar.a), auvw.k(this.b, null, null, new aisu(this, aisqVar, duration != null ? Long.valueOf(duration.toMillis()) : (Long) this.e.b(), null), 3));
        return aisqVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(dsvm dsvmVar, fcxy fcxyVar) throws Throwable {
        aist aistVar;
        if (fcxyVar instanceof aist) {
            aistVar = (aist) fcxyVar;
            int i = aistVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aistVar.c = i - Integer.MIN_VALUE;
            } else {
                aistVar = new aist(this, fcxyVar);
            }
        }
        Object objB = aistVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aistVar.c;
        if (i2 == 0) {
            fctl.b(objB);
            aisn aisnVar = (aisn) this.f.b();
            aistVar.d = dsvmVar;
            aistVar.c = 1;
            objB = aisnVar.b(aistVar);
            if (objB == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dsvmVar = aistVar.d;
            fctl.b(objB);
        }
        if (((Boolean) objB).booleanValue()) {
            this.c.a(dsvmVar);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(aisq aisqVar, long j, fcxy fcxyVar) throws Throwable {
        aisv aisvVar;
        if (fcxyVar instanceof aisv) {
            aisvVar = (aisv) fcxyVar;
            int i = aisvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                aisvVar.c = i - Integer.MIN_VALUE;
            } else {
                aisvVar = new aisv(this, fcxyVar);
            }
        }
        Object obj = aisvVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = aisvVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            aisvVar.d = aisqVar;
            aisvVar.c = 1;
            if (fdkj.c(j, aisvVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aisqVar = aisvVar.d;
            fctl.b(obj);
        }
        f(aisqVar, exmt.DEADLINE_EXCEEDED);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void f(aisq aisqVar, exmt exmtVar) {
        int i = aisqVar.b;
        fdlr fdlrVar = (fdlr) this.i.remove(Integer.valueOf(i));
        if (fdlrVar != null) {
            fdlrVar.t(null);
        }
        if (((aisq) this.h.remove(Integer.valueOf(aisqVar.a))) == null) {
            ((eksl) this.g.j()).q("Received stop event for a CUI tracker that was not started or is already stopped!");
            return;
        }
        cogw cogwVar = this.d;
        auvw.k(this.b, null, null, new aisr(i, exmtVar, cogwVar.a() - aisqVar.c, this, null), 3);
    }
}
