package defpackage;

import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dnkw implements dnkk, dnkh {
    public final fdjx a;
    public List b;
    public Map c;
    private final fctc d;
    private final fctc e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dnkw(fdjx fdjxVar) {
        fdjxVar.getClass();
        this.a = fdjxVar;
        this.d = fctd.a(new fdae() { // from class: dnkl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                dnkw dnkwVar = this.a;
                return fdil.d(dnkwVar.a, null, null, new dnkq(dnkwVar, null), 3);
            }
        });
        this.e = fctd.a(new fdae() { // from class: dnkm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                dnkw dnkwVar = this.a;
                return fdil.d(dnkwVar.a, null, null, new dnks(dnkwVar, null), 3);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnkh
    public final Object a(final dnmj dnmjVar, fcxy fcxyVar) {
        return f(new fdap() { // from class: dnkn
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                Object next;
                List list = (List) obj;
                list.getClass();
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    dnmj dnmjVar2 = dnmjVar;
                    next = it.next();
                    if (((dnkg) next).b.contains(dnmjVar2)) {
                        break;
                    }
                }
                return (dnkg) next;
            }
        }, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnkh
    public final Object b(fcxy fcxyVar) {
        return f(new fdap() { // from class: dnkp
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                List list = (List) obj;
                list.getClass();
                return list;
            }
        }, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnkk
    public final Object c(fcxy fcxyVar) {
        Object objO = ((fdlr) this.e.a()).o(fcxyVar);
        return objO == fcyl.a ? objO : fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.dnkk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(CharSequence charSequence, fcxy fcxyVar) throws Throwable {
        dnkt dnktVar;
        Object obj;
        if (fcxyVar instanceof dnkt) {
            dnktVar = (dnkt) fcxyVar;
            int i = dnktVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnktVar.d = i - Integer.MIN_VALUE;
            } else {
                dnktVar = new dnkt(this, fcxyVar);
            }
        }
        Object objE = dnktVar.b;
        Object obj2 = fcyl.a;
        int i2 = dnktVar.d;
        if (i2 == 0) {
            fctl.b(objE);
            dnktVar.a = charSequence;
            dnktVar.d = 1;
            objE = e(charSequence, dnktVar);
            obj = charSequence;
            if (objE == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj3 = dnktVar.a;
            fctl.b(objE);
            obj = obj3;
        }
        dnmj dnmjVar = (dnmj) objE;
        Object obj4 = null;
        if (dnmjVar == null) {
            return null;
        }
        if (fdbq.f(dnmjVar.a().a(), obj)) {
            return dnmjVar.a();
        }
        Iterator it = dnmjVar.i().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (fdbq.f(((dnke) next).a(), obj)) {
                obj4 = next;
                break;
            }
        }
        return (dnkf) obj4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dnkk
    public final Object e(final CharSequence charSequence, fcxy fcxyVar) {
        return g(new fdap() { // from class: dnko
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdap
            public final Object invoke(Object obj) {
                Map map = (Map) obj;
                map.getClass();
                return (dnmj) map.get(charSequence);
            }
        }, fcxyVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fdap fdapVar, fcxy fcxyVar) throws Throwable {
        dnku dnkuVar;
        fdap fdapVar2;
        if (fcxyVar instanceof dnku) {
            dnkuVar = (dnku) fcxyVar;
            int i = dnkuVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnkuVar.d = i - Integer.MIN_VALUE;
            } else {
                dnkuVar = new dnku(this, fcxyVar);
            }
        }
        Object obj = dnkuVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = dnkuVar.d;
        if (i2 == 0) {
            fctl.b(obj);
            fdlr fdlrVar = (fdlr) this.d.a();
            dnkuVar.a = fdapVar;
            dnkuVar.d = 1;
            fdapVar2 = fdapVar;
            if (fdlrVar.o(dnkuVar) == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = dnkuVar.a;
            fctl.b(obj);
            fdapVar2 = obj2;
        }
        List list = this.b;
        if (list == null) {
            fdbq.c("categories");
            list = null;
        }
        return fdapVar2.invoke(list);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fdap fdapVar, fcxy fcxyVar) throws Throwable {
        dnkv dnkvVar;
        if (fcxyVar instanceof dnkv) {
            dnkvVar = (dnkv) fcxyVar;
            int i = dnkvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnkvVar.c = i - Integer.MIN_VALUE;
            } else {
                dnkvVar = new dnkv(this, fcxyVar);
            }
        }
        Object obj = dnkvVar.a;
        Object obj2 = fcyl.a;
        int i2 = dnkvVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            dnkvVar.d = (dnko) fdapVar;
            dnkvVar.c = 1;
            if (c(dnkvVar) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdapVar = dnkvVar.d;
            fctl.b(obj);
        }
        Map map = this.c;
        if (map == null) {
            fdbq.c("literalsToEmoji");
            map = null;
        }
        return fdapVar.invoke(map);
    }
}
