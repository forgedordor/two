package defpackage;

import com.google.android.apps.messaging.shared.api.messaging.selfidentity.SelfIdentityId;
import j$.util.Collection;
import j$.util.Optional;
import j$.util.function.Consumer$CC;
import j$.util.function.Predicate$CC;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.function.Predicate;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awuo implements awzf, awzo {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/core/myidentity/BaseMyIdentityManager");
    public final fcsu b;
    public final awlc c;
    public final alrj d;
    public final fdjx e;
    public final arpg f;
    private final fcsu g;
    private final axfu h;
    private final fdjx i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awuo(fcsu fcsuVar, fcsu fcsuVar2, awlc awlcVar, alrj alrjVar, axfu axfuVar, fdjx fdjxVar, fdjx fdjxVar2, arpg arpgVar) {
        fcsuVar.getClass();
        fcsuVar2.getClass();
        awlcVar.getClass();
        alrjVar.getClass();
        axfuVar.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        this.b = fcsuVar;
        this.g = fcsuVar2;
        this.c = awlcVar;
        this.d = alrjVar;
        this.h = axfuVar;
        this.i = fdjxVar;
        this.e = fdjxVar2;
        this.f = arpgVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awzf
    public final axcm a(final String str) {
        SelfIdentityId selfIdentityIdA;
        ejwl.a(!str.isEmpty());
        Optional optionalFindFirst = Collection.EL.stream(this.h.j()).filter(new Predicate() { // from class: axfl
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Predicate and(Predicate predicate) {
                return Predicate$CC.$default$and(this, predicate);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Predicate
            /* renamed from: negate */
            public final /* synthetic */ Predicate mo538negate() {
                return Predicate$CC.$default$negate(this);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Predicate or(Predicate predicate) {
                return Predicate$CC.$default$or(this, predicate);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Predicate
            public final boolean test(Object obj) {
                eksp ekspVar = axfu.a;
                return ((axft) obj).b().equals(str);
            }
        }).findFirst();
        if (optionalFindFirst.isEmpty()) {
            ((eksl) ((eksl) axfu.a.h()).h("com/google/android/apps/messaging/shared/core/myidentity/SubscriptionsTracker", "getSelfIdentityIdForSelfRowId", 170, "SubscriptionsTracker.java")).t("missing a match in SubscriptionsTracker for %s", str);
            selfIdentityIdA = null;
        } else {
            selfIdentityIdA = aofa.a(str, ((axft) optionalFindFirst.get()).a());
        }
        return selfIdentityIdA != null ? selfIdentityIdA.a() : ((awvj) this.b.b()).b(str);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awzf
    public final eiju b() {
        return auvw.c(this.i, fcyi.a, fdjz.a, new awtz(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awzf
    public final eiju c(axcm axcmVar) {
        return auvw.c(this.i, fcyi.a, fdjz.a, new awuc(this, axcmVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awzo
    @fcsv
    public final eiju d() {
        return auvw.c(this.i, fcyi.a, fdjz.a, new awuf(this, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.awzf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) {
        awty awtyVar;
        if (fcxyVar instanceof awty) {
            awtyVar = (awty) fcxyVar;
            int i = awtyVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awtyVar.c = i - Integer.MIN_VALUE;
            } else {
                awtyVar = new awty(this, fcxyVar);
            }
        }
        Object objK = awtyVar.a;
        Object obj = fcyl.a;
        int i2 = awtyVar.c;
        if (i2 == 0) {
            fctl.b(objK);
            awtyVar.c = 1;
            objK = k(awtyVar);
            if (objK != obj) {
            }
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objK);
            return objK;
        }
        fctl.b(objK);
        awvj awvjVar = (awvj) this.b.b();
        Set set = ((awxj) objK).a;
        awtyVar.c = 2;
        Object objD = awvjVar.d(set, awtyVar);
        return objD == obj ? obj : objD;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.awzf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        awua awuaVar;
        eieu eieuVar;
        Throwable th;
        if (fcxyVar instanceof awua) {
            awuaVar = (awua) fcxyVar;
            int i = awuaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awuaVar.c = i - Integer.MIN_VALUE;
            } else {
                awuaVar = new awua(this, fcxyVar);
            }
        }
        Object obj = awuaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = awuaVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = awuaVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        eieu eieuVarA = eiiy.a("BaseMyIdentityManager::getAll");
        try {
            awvj awvjVar = (awvj) this.b.b();
            awuaVar.d = eieuVarA;
            awuaVar.c = 1;
            Object objC = awvjVar.c(awuaVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
            eieuVar = eieuVarA;
            obj = objC;
            fczl.a(eieuVar, null);
            return obj;
        } catch (Throwable th4) {
            eieuVar = eieuVarA;
            th = th4;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Failed to analyze thrown exceptions
    java.util.ConcurrentModificationException
    	at java.base/java.util.ArrayList$Itr.checkForComodification(ArrayList.java:1095)
    	at java.base/java.util.ArrayList$Itr.next(ArrayList.java:1049)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:118)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.checkInsn(MethodThrowsVisitor.java:179)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.processInstructions(MethodThrowsVisitor.java:132)
    	at jadx.core.dex.visitors.MethodThrowsVisitor.visit(MethodThrowsVisitor.java:69)
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.awzf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(axcm axcmVar, fcxy fcxyVar) {
        awub awubVar;
        Throwable th;
        eieu eieuVar;
        if (fcxyVar instanceof awub) {
            awubVar = (awub) fcxyVar;
            int i = awubVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awubVar.c = i - Integer.MIN_VALUE;
            } else {
                awubVar = new awub(this, fcxyVar);
            }
        }
        Object obj = awubVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = awubVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = awubVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        eieu eieuVarA = eiiy.a("BaseMyIdentityManager::getMyIdentity");
        try {
            awvj awvjVar = (awvj) this.b.b();
            awubVar.d = eieuVarA;
            awubVar.c = 1;
            Object objE = awvjVar.e(axcmVar, awubVar);
            if (objE == fcylVar) {
                return fcylVar;
            }
            obj = objE;
            eieuVar = eieuVarA;
            fczl.a(eieuVar, null);
            return obj;
        } catch (Throwable th4) {
            th = th4;
            eieuVar = eieuVarA;
            throw th;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.awzf
    public final Object h(int i, fcxy fcxyVar) {
        throw new fcth("Not implemented as expected");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.awzf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(axcm axcmVar, fcxy fcxyVar) throws Throwable {
        awud awudVar;
        if (fcxyVar instanceof awud) {
            awudVar = (awud) fcxyVar;
            int i = awudVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awudVar.c = i - Integer.MIN_VALUE;
            } else {
                awudVar = new awud(this, fcxyVar);
            }
        }
        Object objE = awudVar.a;
        Object obj = fcyl.a;
        int i2 = awudVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objE);
            awudVar.d = axcmVar;
            awudVar.c = 1;
            objE = e(awudVar);
            if (objE == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            axcmVar = awudVar.d;
            fctl.b(objE);
        }
        Iterable iterable = (Iterable) objE;
        if ((iterable instanceof java.util.Collection) && ((java.util.Collection) iterable).isEmpty()) {
            z = false;
        } else {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (fdbq.f(((awxn) it.next()).b(), axcmVar)) {
                    break;
                }
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.awzo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(fcxy fcxyVar) throws Throwable {
        awue awueVar;
        if (fcxyVar instanceof awue) {
            awueVar = (awue) fcxyVar;
            int i = awueVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awueVar.c = i - Integer.MIN_VALUE;
            } else {
                awueVar = new awue(this, fcxyVar);
            }
        }
        Object objK = awueVar.a;
        Object obj = fcyl.a;
        int i2 = awueVar.c;
        if (i2 == 0) {
            fctl.b(objK);
            awueVar.c = 1;
            objK = k(awueVar);
            if (objK == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objK);
        }
        this.c.d(new Consumer() { // from class: awtv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.function.Consumer
            /* renamed from: accept */
            public final void z(Object obj2) {
                awvl awvlVar = (awvl) obj2;
                awvlVar.getClass();
                awvlVar.p();
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public final /* synthetic */ Consumer andThen(Consumer consumer) {
                return Consumer$CC.$default$andThen(this, consumer);
            }
        });
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object k(fcxy fcxyVar) throws Throwable {
        awuj awujVar;
        eieu eieuVar;
        Throwable th;
        if (fcxyVar instanceof awuj) {
            awujVar = (awuj) fcxyVar;
            int i = awujVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awujVar.c = i - Integer.MIN_VALUE;
            } else {
                awujVar = new awuj(this, fcxyVar);
            }
        }
        Object obj = awujVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = awujVar.c;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            eieuVar = awujVar.d;
            try {
                fctl.b(obj);
                fczl.a(eieuVar, null);
                return obj;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(eieuVar, th);
                    throw th3;
                }
            }
        }
        fctl.b(obj);
        eieu eieuVarA = eiiy.a("BaseMyIdentityManager::updateMyIdentities");
        try {
            awvj awvjVar = (awvj) this.b.b();
            List listM = ((crny) this.g.b()).m();
            awujVar.d = eieuVarA;
            awujVar.c = 1;
            Object objF = awvjVar.f(listM, awujVar);
            if (objF == fcylVar) {
                return fcylVar;
            }
            eieuVar = eieuVarA;
            obj = objF;
            fczl.a(eieuVar, null);
            return obj;
        } catch (Throwable th4) {
            eieuVar = eieuVarA;
            th = th4;
            throw th;
        }
    }
}
