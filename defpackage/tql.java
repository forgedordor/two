package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: PG */
/* loaded from: classes2.dex */
final class tql extends fcyz implements fdat {
    Object a;
    Object b;
    boolean c;
    boolean d;
    int e;
    final /* synthetic */ tqo f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tql(tqo tqoVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.f = tqoVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((tql) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00be A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c7 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ff A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x010e A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0117 A[ADDED_TO_REGION] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Object objC;
        Object obj3;
        Object obj4;
        boolean zF;
        boolean zF2;
        boolean zF3;
        Boolean bool;
        boolean z;
        boolean z2;
        fcyl fcylVar = fcyl.a;
        int i = this.e;
        boolean z3 = false;
        if (i == 0) {
            fctl.b(obj);
            eiju eijuVarF = this.f.b.f();
            this.e = 1;
            obj = fdxs.c(eijuVarF, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                obj2 = this.a;
                fctl.b(obj);
                tqo tqoVar = this.f;
                auml aumlVar = (auml) obj;
                ListenableFuture listenableFutureC = tqoVar.g.c(tqoVar.a);
                this.a = obj2;
                this.b = aumlVar;
                this.e = 3;
                objC = fdxs.c(listenableFutureC, this);
                if (objC != fcylVar) {
                    Object obj5 = obj2;
                    obj3 = aumlVar;
                    obj = objC;
                    obj4 = obj5;
                    zF = fdbq.f(((egbe) obj).b().k, "pseudonymous");
                    tqo tqoVar2 = this.f;
                    zF2 = aurw.f((auml) obj4);
                    zF3 = aurw.f((auml) obj3);
                    if (!zF) {
                    }
                }
                return fcylVar;
            }
            if (i != 3) {
                z = this.d;
                z2 = this.c;
                fctl.b(obj);
                zF2 = z2;
                zF3 = z;
                bool = (Boolean) obj;
                zF = z3;
                return (zF && zF2 && zF3) ? tqk.b : (zF && zF2 && bool.booleanValue()) ? tqk.c : (zF && zF2 && !bool.booleanValue()) ? tqk.d : (!zF || zF2 || zF3 || !bool.booleanValue()) ? (!zF || zF2 || zF3 || bool.booleanValue()) ? (zF && !zF2 && zF3 && bool.booleanValue()) ? tqk.g : (!zF && zF2 && zF3) ? tqk.h : (zF || zF2 || zF3) ? tqk.a : tqk.i : tqk.f : tqk.e;
            }
            obj3 = this.b;
            obj4 = this.a;
            fctl.b(obj);
            zF = fdbq.f(((egbe) obj).b().k, "pseudonymous");
            tqo tqoVar22 = this.f;
            zF2 = aurw.f((auml) obj4);
            zF3 = aurw.f((auml) obj3);
            if (!zF) {
                bool = false;
                if (zF) {
                }
            }
            eiju eijuVarC = auvw.c(tqoVar22.f, fcyi.a, fdjz.a, new tqn(tqoVar22, null));
            this.a = null;
            this.b = null;
            this.c = zF2;
            this.d = zF3;
            this.e = 4;
            Object objC2 = fdxs.c(eijuVarC, this);
            if (objC2 != fcylVar) {
                z3 = zF;
                obj = objC2;
                z = zF3;
                z2 = zF2;
                zF2 = z2;
                zF3 = z;
                bool = (Boolean) obj;
                zF = z3;
                if (zF) {
                }
            }
            return fcylVar;
        }
        fctl.b(obj);
        auml aumlVar2 = (auml) obj;
        eiju eijuVarR = this.f.b.r();
        this.a = aumlVar2;
        this.e = 2;
        Object objC3 = fdxs.c(eijuVarR, this);
        if (objC3 != fcylVar) {
            obj2 = aumlVar2;
            obj = objC3;
            tqo tqoVar3 = this.f;
            auml aumlVar3 = (auml) obj;
            ListenableFuture listenableFutureC2 = tqoVar3.g.c(tqoVar3.a);
            this.a = obj2;
            this.b = aumlVar3;
            this.e = 3;
            objC = fdxs.c(listenableFutureC2, this);
            if (objC != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new tql(this.f, fcxyVar);
    }
}
