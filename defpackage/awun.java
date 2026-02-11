package defpackage;

import j$.util.function.Consumer$CC;
import java.util.function.Consumer;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awun extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ awuo d;
    final /* synthetic */ cmmh e;
    final /* synthetic */ dggk f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awun(awuo awuoVar, cmmh cmmhVar, dggk dggkVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = awuoVar;
        this.e = cmmhVar;
        this.f = dggkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((awun) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v12, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00a5, code lost:
    
        if (r10.b(r3, r9) != r0) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0086  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        Object objF;
        Iterable iterable;
        Object obj3;
        awuo awuoVar;
        awul awulVar;
        Object obj4;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            awvj awvjVar = (awvj) this.d.b.b();
            cmmh cmmhVar = this.e;
            dggk dggkVar = this.f;
            this.c = 1;
            obj = awvjVar.g(cmmhVar, dggkVar, this);
            if (obj != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fctl.b(obj);
        } else {
            if (i == 2) {
                obj2 = this.a;
                fctl.b(obj);
                awuo awuoVar2 = this.d;
                Iterable iterable2 = (Iterable) obj;
                this.a = obj2;
                this.b = iterable2;
                this.c = 3;
                objF = awuoVar2.f(this);
                if (objF != fcylVar) {
                    Object obj5 = obj2;
                    iterable = iterable2;
                    obj = objF;
                    obj3 = obj5;
                    awuoVar = this.d;
                    awulVar = new awul((Iterable) obj, iterable, null);
                    this.a = obj3;
                    this.b = null;
                    this.c = 4;
                    if (awuoVar.c.b(awulVar, this) != fcylVar) {
                    }
                }
                return fcylVar;
            }
            if (i == 3) {
                Object obj6 = this.b;
                obj3 = this.a;
                fctl.b(obj);
                iterable = obj6;
                awuoVar = this.d;
                awulVar = new awul((Iterable) obj, iterable, null);
                this.a = obj3;
                this.b = null;
                this.c = 4;
                if (awuoVar.c.b(awulVar, this) != fcylVar) {
                    obj4 = obj3;
                    awuo awuoVar3 = this.d;
                    Consumer consumer = new Consumer() { // from class: awuk
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // java.util.function.Consumer
                        /* renamed from: accept */
                        public final void z(Object obj7) {
                            ((awvl) obj7).p();
                        }

                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        public final /* synthetic */ Consumer andThen(Consumer consumer2) {
                            return Consumer$CC.$default$andThen(this, consumer2);
                        }
                    };
                    awlc awlcVar = awuoVar3.c;
                    awlcVar.d(consumer);
                    awum awumVar = new awum((axcm) obj4, this.f, null);
                    this.a = null;
                    this.c = 5;
                }
                return fcylVar;
            }
            if (i != 4) {
                fctl.b(obj);
                return fctx.a;
            }
            obj4 = this.a;
            fctl.b(obj);
            awuo awuoVar32 = this.d;
            Consumer consumer2 = new Consumer() { // from class: awuk
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Consumer
                /* renamed from: accept */
                public final void z(Object obj7) {
                    ((awvl) obj7).p();
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Consumer andThen(Consumer consumer22) {
                    return Consumer$CC.$default$andThen(this, consumer22);
                }
            };
            awlc awlcVar2 = awuoVar32.c;
            awlcVar2.d(consumer2);
            awum awumVar2 = new awum((axcm) obj4, this.f, null);
            this.a = null;
            this.c = 5;
        }
        obj2 = (axcm) obj;
        if (obj2 != null) {
            awuo awuoVar4 = this.d;
            this.a = obj2;
            this.c = 2;
            obj = awuoVar4.e(this);
            if (obj != fcylVar) {
                awuo awuoVar22 = this.d;
                Iterable iterable22 = (Iterable) obj;
                this.a = obj2;
                this.b = iterable22;
                this.c = 3;
                objF = awuoVar22.f(this);
                if (objF != fcylVar) {
                }
            }
            return fcylVar;
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new awun(this.d, this.e, this.f, fcxyVar);
    }
}
