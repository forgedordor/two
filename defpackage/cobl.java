package defpackage;

import j$.time.Duration;
import j$.time.Instant;
import j$.util.concurrent.atomic.DesugarAtomicReference;
import j$.util.function.Function$CC;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.function.UnaryOperator;

/* compiled from: PG */
/* loaded from: classes8.dex */
public final class cobl implements cnyi {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/telephony/forwardsync/workorganizer/PausingForwardSyncWorkOrganizer");
    public final coaw b;
    public final cnyh c;
    public final fdjx d;
    public final fdjx e;
    public final eizx f;
    public final AtomicReference g;
    private final Set h;
    private final cnry i;
    private final ains j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public cobl(coaw coawVar, cnyh cnyhVar, Set set, cnry cnryVar, ains ainsVar, fdjx fdjxVar, fdjx fdjxVar2) {
        coawVar.getClass();
        cnyhVar.getClass();
        set.getClass();
        ainsVar.getClass();
        fdjxVar.getClass();
        fdjxVar2.getClass();
        this.b = coawVar;
        this.c = cnyhVar;
        this.h = set;
        this.i = cnryVar;
        this.j = ainsVar;
        this.d = fdjxVar;
        this.e = fdjxVar2;
        this.f = new eizx();
        this.g = new AtomicReference(null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f4, code lost:
    
        if (defpackage.fdxs.c(r9, r0) == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0103, code lost:
    
        if (r11.a(r9, r10, r0) != r1) goto L46;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cnyi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(cnyz cnyzVar, enqq enqqVar, fcxy fcxyVar) throws Throwable {
        coba cobaVar;
        if (fcxyVar instanceof coba) {
            cobaVar = (coba) fcxyVar;
            int i = cobaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cobaVar.c = i - Integer.MIN_VALUE;
            } else {
                cobaVar = new coba(this, fcxyVar);
            }
        }
        Object objC = cobaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cobaVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            if (cnyzVar.c != 5) {
                coaw coawVar = this.b;
                cobaVar.d = null;
                cobaVar.e = null;
                cobaVar.c = 3;
            } else {
                cnyh cnyhVar = this.c;
                cobaVar.d = cnyzVar;
                cobaVar.e = enqqVar;
                cobaVar.c = 1;
                objC = cnyhVar.c(cobaVar);
                if (objC != fcylVar) {
                }
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            return fctx.a;
        }
        enqqVar = cobaVar.e;
        cnyzVar = cobaVar.d;
        fctl.b(objC);
        if (((Boolean) objC).booleanValue()) {
            cnry cnryVar = this.i;
            cnrz cnrzVar = (cnrz) cnsa.a.createBuilder();
            cnrzVar.getClass();
            evqs evqsVar = cnyzVar.e;
            evqsVar.getClass();
            cnrzVar.copyOnWrite();
            ((cnsa) cnrzVar.instance).c = evqsVar;
            String str = (cnyzVar.c == 5 ? (cnyt) cnyzVar.d : cnyt.a).c;
            str.getClass();
            cnrzVar.copyOnWrite();
            ((cnsa) cnrzVar.instance).d = str;
            evvp evvpVar = (cnyzVar.c == 5 ? (cnyt) cnyzVar.d : cnyt.a).d;
            if (evvpVar == null) {
                evvpVar = evvp.a;
            }
            evvpVar.getClass();
            cnrzVar.copyOnWrite();
            cnsa cnsaVar = (cnsa) cnrzVar.instance;
            cnsaVar.e = evvpVar;
            cnsaVar.b |= 1;
            evvp evvpVar2 = cnyzVar.g;
            if (evvpVar2 == null) {
                evvpVar2 = evvp.a;
            }
            evvpVar2.getClass();
            cnrzVar.copyOnWrite();
            cnsa cnsaVar2 = (cnsa) cnrzVar.instance;
            cnsaVar2.f = evvpVar2;
            cnsaVar2.b |= 2;
            evsn evsnVarBuild = cnrzVar.build();
            evsnVarBuild.getClass();
            eiju eijuVarB = ((cazj) cnryVar.a.b()).b(cbcu.f("spot_sync", (cnsa) evsnVarBuild));
            cobaVar.d = null;
            cobaVar.e = null;
            cobaVar.c = 2;
        }
        coaw coawVar2 = this.b;
        cobaVar.d = null;
        cobaVar.e = null;
        cobaVar.c = 3;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r10v10, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r10v11, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r10v9, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00be, code lost:
    
        if (r10.c(r0) == r1) goto L37;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cnyi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(cnxb cnxbVar, fcxy fcxyVar) throws Throwable {
        cobg cobgVar;
        cnxb cnxbVar2;
        cnxb cnxbVar3;
        final cnxb cnxbVar4;
        if (fcxyVar instanceof cobg) {
            cobgVar = (cobg) fcxyVar;
            int i = cobgVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                cobgVar.d = i - Integer.MIN_VALUE;
            } else {
                cobgVar = new cobg(this, fcxyVar);
            }
        }
        Object objE = cobgVar.b;
        Object obj = fcyl.a;
        int i2 = cobgVar.d;
        if (i2 == 0) {
            fctl.b(objE);
            cobgVar.a = cnxbVar;
            cobgVar.d = 1;
            objE = e(cobgVar);
            cnxbVar2 = cnxbVar;
            if (objE != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            Object obj2 = cobgVar.a;
            fctl.b(objE);
            cnxbVar2 = obj2;
        } else if (i2 == 2) {
            Object obj3 = cobgVar.a;
            fctl.b(objE);
            cnxbVar3 = obj3;
            cnxbVar4 = cnxbVar3;
            if (((Boolean) objE).booleanValue()) {
                ekrw ekrwVarH = a.h();
                ekrwVarH.X(eksq.a, "BugleTelephony");
                ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/telephony/forwardsync/workorganizer/PausingForwardSyncWorkOrganizer", "processBatches", 171, "PausingForwardSyncWorkOrganizer.kt")).q("processBatches is paused");
                this.j.c("Bugle.Telephony.ForwardSync.Unlatched");
                cobgVar.a = cnxbVar3;
                cobgVar.d = 3;
                cnxbVar4 = cnxbVar3;
                if (g(cobgVar) != obj) {
                }
                return obj;
            }
            fdkf fdkfVar = (fdkf) DesugarAtomicReference.updateAndGet(this.g, new UnaryOperator() { // from class: coaz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj4) {
                    fdkf fdkfVar2 = (fdkf) obj4;
                    if (fdkfVar2 != null && fdkfVar2.v()) {
                        throw new IllegalStateException("processBatches already running");
                    }
                    cnxb cnxbVar5 = cnxbVar4;
                    cobl coblVar = this.a;
                    fcyi fcyiVar = fcyi.a;
                    fdjz fdjzVar = fdjz.a;
                    return fdin.b(coblVar.d, eicg.a(fcyiVar), fdjzVar, new cobh(null, coblVar, cnxbVar5));
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            fdkfVar.getClass();
            cobgVar.a = null;
            cobgVar.d = 4;
        } else {
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objE);
                return fctx.a;
            }
            Object obj4 = cobgVar.a;
            fctl.b(objE);
            cnxbVar4 = obj4;
            fdkf fdkfVar2 = (fdkf) DesugarAtomicReference.updateAndGet(this.g, new UnaryOperator() { // from class: coaz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj42) {
                    fdkf fdkfVar22 = (fdkf) obj42;
                    if (fdkfVar22 != null && fdkfVar22.v()) {
                        throw new IllegalStateException("processBatches already running");
                    }
                    cnxb cnxbVar5 = cnxbVar4;
                    cobl coblVar = this.a;
                    fcyi fcyiVar = fcyi.a;
                    fdjz fdjzVar = fdjz.a;
                    return fdin.b(coblVar.d, eicg.a(fcyiVar), fdjzVar, new cobh(null, coblVar, cnxbVar5));
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            fdkfVar2.getClass();
            cobgVar.a = null;
            cobgVar.d = 4;
        }
        if (((Boolean) objE).booleanValue()) {
            throw new cnxw("Forward Sync is paused", null);
        }
        cnyh cnyhVar = this.c;
        cobgVar.a = cnxbVar2;
        cobgVar.d = 2;
        objE = cnyhVar.c(cobgVar);
        cnxbVar3 = cnxbVar2;
        if (objE != obj) {
            cnxbVar4 = cnxbVar3;
            if (((Boolean) objE).booleanValue()) {
            }
            fdkf fdkfVar22 = (fdkf) DesugarAtomicReference.updateAndGet(this.g, new UnaryOperator() { // from class: coaz
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj42) {
                    fdkf fdkfVar222 = (fdkf) obj42;
                    if (fdkfVar222 != null && fdkfVar222.v()) {
                        throw new IllegalStateException("processBatches already running");
                    }
                    cnxb cnxbVar5 = cnxbVar4;
                    cobl coblVar = this.a;
                    fcyi fcyiVar = fcyi.a;
                    fdjz fdjzVar = fdjz.a;
                    return fdin.b(coblVar.d, eicg.a(fcyiVar), fdjzVar, new cobh(null, coblVar, cnxbVar5));
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            fdkfVar22.getClass();
            cobgVar.a = null;
            cobgVar.d = 4;
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cnyi
    public final void c(Instant instant) {
        this.b.c(instant);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.cnyi
    public final boolean d() {
        return this.b.d;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        cobb cobbVar;
        if (fcxyVar instanceof cobb) {
            cobbVar = (cobb) fcxyVar;
            int i = cobbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cobbVar.c = i - Integer.MIN_VALUE;
            } else {
                cobbVar = new cobb(this, fcxyVar);
            }
        }
        Object objA = cobbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cobbVar.c;
        boolean z = true;
        if (i2 == 0) {
            fctl.b(objA);
            Set<cnxx> set = this.h;
            ArrayList arrayList = new ArrayList(fcva.p(set, 10));
            for (cnxx cnxxVar : set) {
                arrayList.add(fdin.b(this.e, eicg.a(fcyi.a), fdjz.a, new cobc(null, cnxxVar)));
            }
            cobbVar.c = 1;
            objA = fdii.a(arrayList, cobbVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        Iterable iterable = (Iterable) objA;
        if ((iterable instanceof Collection) && ((Collection) iterable).isEmpty()) {
            z = false;
        } else {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                if (((Boolean) it.next()).booleanValue()) {
                    break;
                }
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        cobe cobeVar;
        if (fcxyVar instanceof cobe) {
            cobeVar = (cobe) fcxyVar;
            int i = cobeVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cobeVar.c = i - Integer.MIN_VALUE;
            } else {
                cobeVar = new cobe(this, fcxyVar);
            }
        }
        Object objE = cobeVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = cobeVar.c;
        if (i2 == 0) {
            fctl.b(objE);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleTelephony");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/telephony/forwardsync/workorganizer/PausingForwardSyncWorkOrganizer", "pause", 63, "PausingForwardSyncWorkOrganizer.kt")).q("Pausing forward sync");
            cnyh cnyhVar = this.c;
            cobeVar.c = 1;
            objE = cnyhVar.e(true, cobeVar);
            if (objE == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objE);
        }
        if (!((Boolean) objE).booleanValue()) {
            ekrw ekrwVarH2 = a.h();
            ekrwVarH2.X(eksq.a, "BugleTelephony");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/telephony/forwardsync/workorganizer/PausingForwardSyncWorkOrganizer", "pause", 65, "PausingForwardSyncWorkOrganizer.kt")).q("Sync already paused");
            return fctx.a;
        }
        this.j.c("Bugle.Telephony.ForwardSync.Paused");
        fdkf fdkfVar = (fdkf) this.g.getAndSet(null);
        if (fdkfVar != null) {
            fdkfVar.t(null);
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00ae, code lost:
    
        if (f(r0) == r1) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        cobj cobjVar;
        Duration duration;
        Duration duration2;
        if (fcxyVar instanceof cobj) {
            cobjVar = (cobj) fcxyVar;
            int i = cobjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                cobjVar.c = i - Integer.MIN_VALUE;
            } else {
                cobjVar = new cobj(this, fcxyVar);
            }
        }
        Object objD = cobjVar.a;
        Object obj = fcyl.a;
        int i2 = cobjVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "BugleTelephony");
            ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/telephony/forwardsync/workorganizer/PausingForwardSyncWorkOrganizer", "resume", 89, "PausingForwardSyncWorkOrganizer.kt")).q("Unpausing forward sync");
            cnyh cnyhVar = this.c;
            cobjVar.c = 1;
            objD = cnyhVar.d(cobjVar);
            if (objD != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    fctl.b(objD);
                    return fctx.a;
                }
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                duration2 = cobjVar.d;
                fctl.b(objD);
                if (((Boolean) objD).booleanValue()) {
                    this.j.g("Bugle.Telephony.ForwardSync.PauseDuration", duration2.toMillis());
                    return fctx.a;
                }
                ekrw ekrwVarH2 = a.h();
                ekrwVarH2.X(eksq.a, "BugleTelephony");
                ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/telephony/forwardsync/workorganizer/PausingForwardSyncWorkOrganizer", "resume", 102, "PausingForwardSyncWorkOrganizer.kt")).q("Sync already unpaused");
                return fctx.a;
            }
            duration = cobjVar.d;
            fctl.b(objD);
            if (((Boolean) objD).booleanValue()) {
                if (duration != null) {
                    cnyh cnyhVar2 = this.c;
                    cobjVar.d = duration;
                    cobjVar.c = 4;
                    objD = cnyhVar2.e(false, cobjVar);
                    if (objD != obj) {
                        duration2 = duration;
                        if (((Boolean) objD).booleanValue()) {
                        }
                    }
                }
                ekrw ekrwVarH22 = a.h();
                ekrwVarH22.X(eksq.a, "BugleTelephony");
                ((ekrd) ekrwVarH22.h("com/google/android/apps/messaging/shared/telephony/forwardsync/workorganizer/PausingForwardSyncWorkOrganizer", "resume", 102, "PausingForwardSyncWorkOrganizer.kt")).q("Sync already unpaused");
                return fctx.a;
            }
            ekrw ekrwVarH3 = a.h();
            ekrwVarH3.X(eksq.a, "BugleTelephony");
            ((ekrd) ekrwVarH3.h("com/google/android/apps/messaging/shared/telephony/forwardsync/workorganizer/PausingForwardSyncWorkOrganizer", "resume", 96, "PausingForwardSyncWorkOrganizer.kt")).q("Failed to resume Forward Sync because it is latched.");
            cobjVar.d = null;
            cobjVar.c = 3;
            return obj;
        }
        fctl.b(objD);
        Duration duration3 = (Duration) objD;
        cobjVar.d = duration3;
        cobjVar.c = 2;
        Object objE = e(cobjVar);
        if (objE != obj) {
            duration = duration3;
            objD = objE;
            if (((Boolean) objD).booleanValue()) {
            }
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void h() {
        ekrg ekrgVar = a;
        ekrw ekrwVarH = ekrgVar.h();
        ekrz ekrzVar = eksq.a;
        ekrwVarH.X(ekrzVar, "BugleTelephony");
        ((ekrd) ekrwVarH.h("com/google/android/apps/messaging/shared/telephony/forwardsync/workorganizer/PausingForwardSyncWorkOrganizer", "pauseInTransaction", 74, "PausingForwardSyncWorkOrganizer.kt")).q("Pausing forward sync");
        final fdci fdciVar = new fdci();
        fdciVar.a = new AtomicBoolean(false);
        final cnyh cnyhVar = this.c;
        if (!((AtomicBoolean) fdciVar.a).get()) {
            ekrw ekrwVarH2 = ekrgVar.h();
            ekrwVarH2.X(ekrzVar, "BugleTelephony");
            ((ekrd) ekrwVarH2.h("com/google/android/apps/messaging/shared/telephony/forwardsync/workorganizer/PausingForwardSyncWorkOrganizer", "pauseInTransaction", 76, "PausingForwardSyncWorkOrganizer.kt")).q("Sync already paused");
        } else {
            this.j.c("Bugle.Telephony.ForwardSync.Paused");
            fdkf fdkfVar = (fdkf) this.g.getAndSet(null);
            if (fdkfVar != null) {
                fdkfVar.t(null);
            }
        }
    }
}
