package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dgom {
    private final fctc A;
    public final String d = "ProvisioningStateMachine";
    public final fdjx e;
    public final fcyh f;
    public final dfmk g;
    public final Deque h;
    public final ArrayList i;
    public final ArrayList j;
    public final Deque k;
    public final AtomicBoolean l;
    public final feav m;
    public final eizx n;
    public Object o;
    public final AtomicBoolean p;
    private final Map s;
    private final Map t;
    private final Map u;
    private final Deque v;
    private final AtomicReference w;
    private final ArrayList x;
    private List y;
    private List z;
    public static final dfny a = dfnv.b("enable_state_machine_v2");
    private static final dfny q = dfnv.b("crash_on_unhandled_state_machine_message");
    public static final dfny b = dfnv.b("is_state_machine_v2_executing");
    private static final dfny r = dfnv.b("crash_on_multiple_transitioning_requests");
    public static final ekrg c = ekrg.c("com/google/android/ims/provisioning/engine/statemachine/StateMachineV2");

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dgom(Map map, Map map2, fdjx fdjxVar, fcyh fcyhVar, dfmk dfmkVar) {
        this.s = map;
        this.t = map2;
        this.e = fdjxVar;
        this.f = fcyhVar;
        this.g = dfmkVar;
        ekhx<Map.Entry> ekhxVarEntrySet = ((ekgp) map).entrySet();
        LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(ekhxVarEntrySet, 10)), 16));
        for (Map.Entry entry : ekhxVarEntrySet) {
            fcti fctiVar = new fcti(entry.getKey(), new dgny(entry.getKey(), (dgnu) entry.getValue()));
            linkedHashMap.put(fctiVar.a, fctiVar.b);
        }
        this.u = linkedHashMap;
        this.v = new ConcurrentLinkedDeque();
        this.h = new ConcurrentLinkedDeque();
        this.i = new ArrayList();
        this.j = new ArrayList();
        this.k = new ConcurrentLinkedDeque();
        this.w = new AtomicReference(dgnw.a);
        this.l = new AtomicBoolean(false);
        this.m = new feaz();
        this.n = new eizx();
        this.x = new ArrayList();
        this.p = new AtomicBoolean(false);
        this.y = new ArrayList();
        this.z = new ArrayList();
        this.A = fctd.a(new fdae() { // from class: dgnv
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.fdae
            public final Object invoke() {
                dfny dfnyVar = dgom.a;
                return (((Boolean) dfnyVar.a()).booleanValue() && ((Boolean) dgom.b.a()).booleanValue()) ? dgnx.a : (!((Boolean) dfnyVar.a()).booleanValue() || ((Boolean) dgom.b.a()).booleanValue()) ? dgnx.c : dgnx.b;
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final dgnx r() {
        return (dgnx) this.A.a();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private final dgny s() {
        return (dgny) this.v.peekLast();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final dgnu a() {
        dgny dgnyVarS = s();
        if (dgnyVarS != null) {
            return dgnyVarS.b;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture b(Object obj, Object obj2) {
        obj.getClass();
        return fdxs.a(ejaa.a(this.e, this.n, new dgoa(this, obj, obj2, null)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture c(Object obj, Object obj2) {
        obj.getClass();
        return fdxs.a(ejaa.a(this.e, this.n, new dgog(this, obj, obj2, null)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final ListenableFuture d(Object obj) {
        obj.getClass();
        fcti fctiVar = new fcti(e(), obj);
        Deque deque = this.k;
        deque.add(fctiVar);
        if (deque.size() > 1) {
            if (this.p.get() && ((Boolean) r.a()).booleanValue()) {
                throw new IllegalStateException("Current state " + e() + " and its parents requested to transition to more than 1 state. Requests: " + deque);
            }
            ((ekrd) c.j().h("com/google/android/ims/provisioning/engine/statemachine/StateMachineV2", "transitionToAsync", 275, "StateMachineV2.kt")).D("Current state %s and its parents requested to transition to more than 1 state. Requests: %s", e(), deque);
        }
        return fdxs.a(ejaa.a(this.e, this.n, new dgol(this, obj, null)));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object e() {
        dgny dgnyVarS = s();
        if (dgnyVarS != null) {
            return dgnyVarS.a;
        }
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        dgob dgobVar;
        Object obj;
        Object obj2;
        if (fcxyVar instanceof dgob) {
            dgobVar = (dgob) fcxyVar;
            int i = dgobVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dgobVar.c = i - Integer.MIN_VALUE;
            } else {
                dgobVar = new dgob(this, fcxyVar);
            }
        }
        Object obj3 = dgobVar.a;
        Object obj4 = fcyl.a;
        int i2 = dgobVar.c;
        if (i2 != 0 && i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        fctl.b(obj3);
        do {
            Deque deque = this.h;
            if (deque.isEmpty()) {
                return fctx.a;
            }
            fcti fctiVar = (fcti) deque.removeFirst();
            ekrd ekrdVar = (ekrd) c.h().h("com/google/android/ims/provisioning/engine/statemachine/StateMachineV2", "innerSendDeferredMessages", 420, "StateMachineV2.kt");
            obj = fctiVar.a;
            dgny dgnyVarS = s();
            ekrdVar.D("Sending deferred %s to %s", obj, dgnyVarS != null ? dgnyVarS.a : null);
            obj2 = fctiVar.b;
            dgobVar.c = 1;
        } while (i(obj, obj2, dgobVar) != obj4);
        return obj4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        dgoc dgocVar;
        if (fcxyVar instanceof dgoc) {
            dgocVar = (dgoc) fcxyVar;
            int i = dgocVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                dgocVar.c = i - Integer.MIN_VALUE;
            } else {
                dgocVar = new dgoc(this, fcxyVar);
            }
        }
        Object obj = dgocVar.a;
        Object obj2 = fcyl.a;
        int i2 = dgocVar.c;
        if (i2 == 0) {
            fctl.b(obj);
            AtomicBoolean atomicBoolean = this.p;
            Object objA = b.a();
            objA.getClass();
            atomicBoolean.set(((Boolean) objA).booleanValue());
            this.w.set(dgnw.b);
            Object obj3 = this.o;
            if (obj3 == null) {
                fdbq.c("initialState");
                obj3 = fctx.a;
            }
            dgocVar.c = 1;
            if (j(obj3, dgocVar) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(obj);
        }
        this.w.set(dgnw.c);
        ekrd ekrdVar = (ekrd) c.h().h("com/google/android/ims/provisioning/engine/statemachine/StateMachineV2", "innerStart", 176, "StateMachineV2.kt");
        Object obj4 = this.o;
        if (obj4 == null) {
            fdbq.c("initialState");
            obj4 = fctx.a;
        }
        ekrdVar.t("Initialized StateMachineV2 to %s", obj4);
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Can't wrap try/catch for region: R(11:0|2|(2:4|(1:6)(1:7))(0)|8|(1:(1:(3:(1:(5:14|124|15|111|112)(2:19|20))(9:21|122|22|94|(3:96|(2:99|97)|126)|100|(2:102|(1:104))(2:105|(1:107))|(3:110|111|112)|119)|117|118)(10:26|120|27|28|74|(4:77|(7:128|79|80|(1:82)(2:83|(1:85)(1:86))|87|(2:90|88)|131)(1:130)|129|75)|127|91|(6:93|94|(0)|100|(0)(0)|(0))|119))(1:31))(3:32|(1:34)|119)|123|35|36|(7:38|(1:40)(1:41)|42|(1:44)|50|111|112)|45|(2:47|(4:49|50|111|112)(9:51|(2:53|(2:137|135)(1:134))|132|57|(5:62|63|(2:65|141)(2:66|(2:68|142)(2:69|140))|70|58)|139|71|(6:73|74|(1:75)|127|91|(0))|119))(2:113|114)) */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x02a5, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x02a6, code lost:
    
        r2 = r12;
     */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0273 A[Catch: all -> 0x0052, TryCatch #1 {all -> 0x0052, blocks: (B:22:0x004d, B:94:0x0237, B:96:0x0247, B:97:0x024d, B:99:0x0253, B:100:0x025f, B:102:0x0273, B:104:0x0279, B:105:0x027c, B:107:0x028d), top: B:122:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x027c A[Catch: all -> 0x0052, TryCatch #1 {all -> 0x0052, blocks: (B:22:0x004d, B:94:0x0237, B:96:0x0247, B:97:0x024d, B:99:0x0253, B:100:0x025f, B:102:0x0273, B:104:0x0279, B:105:0x027c, B:107:0x028d), top: B:122:0x004d }] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01ad A[Catch: all -> 0x0062, TryCatch #0 {all -> 0x0062, blocks: (B:27:0x005c, B:74:0x019b, B:75:0x01a7, B:77:0x01ad, B:79:0x01bb, B:82:0x01d0, B:87:0x021c, B:88:0x0222, B:90:0x0228, B:83:0x01e6, B:85:0x01ee, B:86:0x0207, B:91:0x0232), top: B:120:0x005c }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0247 A[Catch: all -> 0x0052, TryCatch #1 {all -> 0x0052, blocks: (B:22:0x004d, B:94:0x0237, B:96:0x0247, B:97:0x024d, B:99:0x0253, B:100:0x025f, B:102:0x0273, B:104:0x0279, B:105:0x027c, B:107:0x028d), top: B:122:0x004d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(Object obj, fcxy fcxyVar) throws Throwable {
        dgod dgodVar;
        Object obj2;
        feav feavVar;
        feav feavVar2;
        Object obj3;
        fcuq fcuqVar;
        feav feavVar3;
        feav feavVar4;
        Object objA;
        if (fcxyVar instanceof dgod) {
            dgodVar = (dgod) fcxyVar;
            int i = dgodVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                dgodVar.d = i - Integer.MIN_VALUE;
            } else {
                dgodVar = new dgod(this, fcxyVar);
            }
        }
        Object obj4 = dgodVar.b;
        Object obj5 = fcyl.a;
        int i2 = dgodVar.d;
        if (i2 == 0) {
            fctl.b(obj4);
            feav feavVar5 = this.m;
            obj2 = obj;
            dgodVar.a = obj2;
            dgodVar.f = (feaz) feavVar5;
            dgodVar.d = 1;
            if (feavVar5.b(dgodVar) != obj5) {
                feavVar = feavVar5;
            }
            return obj5;
        }
        if (i2 == 1) {
            feaz feazVar = dgodVar.f;
            Object obj6 = dgodVar.a;
            fctl.b(obj4);
            feavVar = feazVar;
            obj2 = obj6;
        } else {
            if (i2 != 2) {
                if (i2 == 3) {
                    feavVar4 = dgodVar.f;
                    obj3 = dgodVar.a;
                    try {
                        fctl.b(obj4);
                        if (((dgnw) this.w.get()).equals(dgnw.c)) {
                            Iterator it = this.i.iterator();
                            while (it.hasNext()) {
                                ((dgkw) it.next()).a.B();
                            }
                        }
                        this.x.add(obj3);
                        dgodVar.a = feavVar4;
                        dgodVar.f = null;
                        dgodVar.d = 4;
                        if (this.g.a()) {
                            objA = fdin.a(eicg.a(this.f), new dgoe(null, this), dgodVar);
                            if (objA != obj5) {
                                objA = fctx.a;
                            }
                        } else {
                            objA = f(dgodVar);
                            if (objA != obj5) {
                                objA = fctx.a;
                            }
                        }
                        if (objA != obj5) {
                            feavVar2 = feavVar4;
                            feavVar2.d();
                            return fctx.a;
                        }
                        return obj5;
                    } catch (Throwable th) {
                        th = th;
                        feavVar2 = feavVar4;
                    }
                } else {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    feavVar2 = (feav) dgodVar.a;
                    try {
                        fctl.b(obj4);
                        feavVar2.d();
                        return fctx.a;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                feavVar2.d();
                throw th;
            }
            fcuqVar = dgodVar.e;
            feavVar3 = dgodVar.f;
            Object obj7 = dgodVar.a;
            try {
                fctl.b(obj4);
                obj3 = obj7;
                dgodVar.a = obj3;
                dgodVar.f = (feaz) feavVar3;
                dgodVar.e = null;
                dgodVar.d = 3;
                while (!fcuqVar.isEmpty()) {
                    dgny dgnyVar = (dgny) this.u.get(fcuqVar.removeLast());
                    if (dgnyVar != null) {
                        this.v.addLast(dgnyVar);
                        dgnyVar.c.set(true);
                        if (this.l.get()) {
                            ((ekrd) c.j().h("com/google/android/ims/provisioning/engine/statemachine/StateMachineV2", "enterStates", 342, "StateMachineV2.kt")).t("State machine has quit, can't enter %s", dgnyVar.b);
                        } else if (this.p.get()) {
                            ekrd ekrdVar = (ekrd) c.h().h("com/google/android/ims/provisioning/engine/statemachine/StateMachineV2", "enterStates", 344, "StateMachineV2.kt");
                            dgnu dgnuVar = dgnyVar.b;
                            ekrdVar.t("Entering %s", dgnuVar);
                            dgnuVar.b();
                        } else {
                            ((ekrd) c.h().h("com/google/android/ims/provisioning/engine/statemachine/StateMachineV2", "enterStates", 347, "StateMachineV2.kt")).t("Pretend entering %s", dgnyVar.b);
                        }
                        Iterator it2 = this.y.iterator();
                        while (it2.hasNext()) {
                            ((dgoo) it2.next()).a();
                        }
                    }
                }
                if (fctx.a != obj5) {
                    feavVar4 = feavVar3;
                    if (((dgnw) this.w.get()).equals(dgnw.c)) {
                    }
                    this.x.add(obj3);
                    dgodVar.a = feavVar4;
                    dgodVar.f = null;
                    dgodVar.d = 4;
                    if (this.g.a()) {
                    }
                    if (objA != obj5) {
                    }
                }
                return obj5;
            } catch (Throwable th3) {
                th = th3;
                feavVar2 = feavVar3;
            }
        }
        Deque deque = this.v;
        if (!deque.isEmpty()) {
            dgny dgnyVarS = s();
            if (fdbq.f(obj2, dgnyVarS != null ? dgnyVarS.a : null)) {
                ((ekrd) c.h().h("com/google/android/ims/provisioning/engine/statemachine/StateMachineV2", "innerTransitionTo", 206, "StateMachineV2.kt")).t("Ignoring transitioning request to %s, state machine is already at that state", obj2);
            }
            feavVar2 = feavVar;
            feavVar2.d();
            return fctx.a;
        }
        if (this.s.get(obj2) == null) {
            throw new IllegalStateException(a.l(obj2, "Requested destination state is not registered with the state machine: "));
        }
        if (l()) {
            ((ekrd) c.j().h("com/google/android/ims/provisioning/engine/statemachine/StateMachineV2", "innerTransitionTo", 220, "StateMachineV2.kt")).t("State machine has quit, can't transition to %s", obj2);
            feavVar2 = feavVar;
            feavVar2.d();
            return fctx.a;
        }
        ekrg ekrgVar = c;
        ((ekrd) ekrgVar.h().h("com/google/android/ims/provisioning/engine/statemachine/StateMachineV2", "innerTransitionTo", 226, "StateMachineV2.kt")).D("State transition requested, from %s to %s", e(), obj2);
        fcuq fcuqVar2 = new fcuq();
        Object obj8 = obj2;
        while (obj8 != null) {
            fcuqVar2.add(obj8);
            obj8 = this.t.get(obj8);
            dgny dgnyVar2 = (dgny) this.u.get(obj8);
            if (dgnyVar2 != null && dgnyVar2.c.get()) {
                break;
            }
        }
        dgodVar.a = obj2;
        dgodVar.f = (feaz) feavVar;
        dgodVar.e = fcuqVar2;
        dgodVar.d = 2;
        while (!deque.isEmpty() && !fdbq.f(((dgny) fcva.R(deque)).a, obj8)) {
            dgny dgnyVar3 = (dgny) deque.removeLast();
            if (this.l.get()) {
                ((ekrd) ekrgVar.j().h("com/google/android/ims/provisioning/engine/statemachine/StateMachineV2", "exitCurrentStatesUntil", 314, "StateMachineV2.kt")).t("State machine has quit, can't exit %s", dgnyVar3.b);
            } else if (this.p.get()) {
                ekrd ekrdVar2 = (ekrd) ekrgVar.h().h("com/google/android/ims/provisioning/engine/statemachine/StateMachineV2", "exitCurrentStatesUntil", 316, "StateMachineV2.kt");
                dgnu dgnuVar2 = dgnyVar3.b;
                ekrdVar2.t("Exiting %s", dgnuVar2);
                dgnuVar2.c();
            } else {
                ((ekrd) ekrgVar.h().h("com/google/android/ims/provisioning/engine/statemachine/StateMachineV2", "exitCurrentStatesUntil", 319, "StateMachineV2.kt")).t("Pretend exiting %s", dgnyVar3.b);
            }
            dgnyVar3.c.set(false);
        }
        if (fctx.a != obj5) {
            obj3 = obj2;
            fcuqVar = fcuqVar2;
            feavVar3 = feavVar;
            dgodVar.a = obj3;
            dgodVar.f = (feaz) feavVar3;
            dgodVar.e = null;
            dgodVar.d = 3;
            while (!fcuqVar.isEmpty()) {
            }
            if (fctx.a != obj5) {
            }
        }
        return obj5;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object i(Object obj, Object obj2, fcxy fcxyVar) {
        if (this.g.a()) {
            Object objQ = q(obj, obj2);
            if (objQ == fcyl.a) {
                return objQ;
            }
        } else {
            Object objA = fdin.a(eicg.a(this.f), new dgof(null, this, obj, obj2), fcxyVar);
            if (objA == fcyl.a) {
                return objA;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object j(Object obj, fcxy fcxyVar) throws Throwable {
        if (this.g.a()) {
            Object objH = h(obj, fcxyVar);
            if (objH == fcyl.a) {
                return objH;
            }
        } else {
            Object objA = fdin.a(eicg.a(this.f), new dgok(null, this, obj), fcxyVar);
            if (objA == fcyl.a) {
                return objA;
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final void k(Object obj, Object obj2) {
        obj.getClass();
        this.h.addLast(new fcti(obj, obj2));
        ((ekrd) c.h().h("com/google/android/ims/provisioning/engine/statemachine/StateMachineV2", "deferMessageDeprecated", 383, "StateMachineV2.kt")).t("[deprecated] Added deferred %s", obj);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean l() {
        return this.l.get();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean m() {
        return r() == dgnx.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean n() {
        return m() || r() == dgnx.c;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean o() {
        return m() || p();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final boolean p() {
        return r() == dgnx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final Object q(Object obj, Object obj2) {
        AtomicBoolean atomicBoolean = this.l;
        if (atomicBoolean.get()) {
            ((ekrd) c.j().h("com/google/android/ims/provisioning/engine/statemachine/StateMachineV2", "innerSendMessage", 454, "StateMachineV2.kt")).t("Can't send message %s on a StateMachineV2 instance that has already quit.", obj);
            return fctx.a;
        }
        dgny dgnyVarS = s();
        Iterator it = this.z.iterator();
        while (it.hasNext()) {
            ((dgon) it.next()).a();
        }
        if (!this.p.get()) {
            ((ekrd) c.h().h("com/google/android/ims/provisioning/engine/statemachine/StateMachineV2", "innerSendMessage", 464, "StateMachineV2.kt")).D("Pretend sent message %s to %s", obj, a());
            return fctx.a;
        }
        while (true) {
            if (dgnyVarS == null || dgnyVarS.b.v(obj, obj2)) {
                break;
            }
            ekrg ekrgVar = c;
            ekrd ekrdVar = (ekrd) ekrgVar.h().h("com/google/android/ims/provisioning/engine/statemachine/StateMachineV2", "innerSendMessage", 469, "StateMachineV2.kt");
            Object obj3 = dgnyVarS.a;
            ekrdVar.D("Sent message %s to %s", obj, obj3);
            Object obj4 = this.t.get(obj3);
            dgnyVarS = obj4 == null ? null : (dgny) this.u.get(obj4);
            if (dgnyVarS == null && !atomicBoolean.get()) {
                if (((Boolean) q.a()).booleanValue()) {
                    throw new IllegalStateException("No state could handle the message: " + obj + ", current states: " + e());
                }
                ((ekrd) ekrgVar.j().h("com/google/android/ims/provisioning/engine/statemachine/StateMachineV2", "innerSendMessage", 485, "StateMachineV2.kt")).D("No state could handle the message %s, current states: %s", obj, e());
            }
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public final String toString() {
        dgnw dgnwVar = (dgnw) this.w.get();
        if (dgnwVar != null) {
            int iOrdinal = dgnwVar.ordinal();
            if (iOrdinal == 1) {
                return "name=" + this.d + " state=initializing";
            }
            if (iOrdinal == 2) {
                return "name=" + this.d + " state=" + e();
            }
        }
        return "name=" + this.d + " state=not_initialized";
    }
}
