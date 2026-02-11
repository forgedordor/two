package defpackage;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class cdpb {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/kids/sync/TrustedContactsSyncManager");
    public final fcsu b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    public final fcsu g;
    public final fcsu h;
    public final fcsu i;
    public final fcsu j;
    public final fcsu k;
    public final eizx l;
    public final fctc m;
    private final fcsu n;
    private final fcsu o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cdpb(fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, fcsu fcsuVar6, fcsu fcsuVar7, fcsu fcsuVar8, fcsu fcsuVar9, fcsu fcsuVar10, fcsu fcsuVar11, fcsu fcsuVar12) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        fcsuVar6.getClass();
        fcsuVar7.getClass();
        fcsuVar8.getClass();
        fcsuVar9.getClass();
        fcsuVar10.getClass();
        fcsuVar11.getClass();
        fcsuVar12.getClass();
        this.b = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = fcsuVar4;
        this.f = fcsuVar5;
        this.g = fcsuVar6;
        this.n = fcsuVar7;
        this.h = fcsuVar8;
        this.i = fcsuVar9;
        this.j = fcsuVar10;
        this.k = fcsuVar11;
        this.o = fcsuVar12;
        this.l = new eizx();
        this.m = fctd.a(new fdae() { // from class: cdor
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                return new cdou(this.a);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0093, code lost:
    
        if (r10 != r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Integer num, fcxy fcxyVar) throws Throwable {
        cdpa cdpaVar;
        if (fcxyVar instanceof cdpa) {
            cdpaVar = (cdpa) fcxyVar;
            int i = cdpaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cdpaVar.c = i - Integer.MIN_VALUE;
            } else {
                cdpaVar = new cdpa(this, fcxyVar);
            }
        }
        Object objA = cdpaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cdpaVar.c;
        boolean z = false;
        if (i2 == 0) {
            fctl.b(objA);
            cdnb cdnbVar = (cdnb) this.n.b();
            cdpaVar.d = num;
            cdpaVar.c = 1;
            objA = cdnbVar.a(cdpaVar);
            if (objA != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
            if (!((Boolean) objA).booleanValue()) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
        num = cdpaVar.d;
        fctl.b(objA);
        cdmq cdmqVar = (cdmq) objA;
        Integer num2 = (cdmqVar.b & 1) != 0 ? new Integer(cdmqVar.c) : null;
        if (cdmqVar.d || !fdbq.f(num2, num)) {
            return true;
        }
        if (((asjn) this.o.b()).a()) {
            cdnb cdnbVar2 = (cdnb) this.n.b();
            cdpaVar.d = null;
            cdpaVar.c = 2;
            objA = fdin.a(eicg.a(cdnbVar2.a), new cdmw(null, cdnbVar2), cdpaVar);
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void b() {
        Object objB = this.d.b();
        objB.getClass();
        auvw.k((fdjx) objB, null, null, new cdoz(this, null), 3);
    }
}
