package defpackage;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dvmh implements dvqz {
    public final /* synthetic */ dvmi a;
    public dwck b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dvmh(dvmi dvmiVar) {
        this.a = dvmiVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:100:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x046d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(dvqu dvquVar) {
        boolean zK;
        int iK;
        long j;
        long jC;
        dvia.b();
        dvqh dvqhVar = (dvqh) dvquVar;
        ejwi ejwiVar = dvqhVar.b;
        if (ejwiVar.g()) {
            long jA = fbel.a.get().a();
            if (jA > 0) {
                final dvmi dvmiVar = this.a;
                synchronized (dvmiVar) {
                    Set set = dvmiVar.r;
                    if (set.isEmpty()) {
                        dvmiVar.x.postDelayed(new Runnable() { // from class: dvmg
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.lang.Runnable
                            public final void run() {
                                dvmiVar.d();
                            }
                        }, jA);
                    }
                    set.add(ejwiVar.c());
                }
            } else {
                this.a.l(Collections.singletonList(dvqhVar.b.c()));
            }
        }
        ejwi ejwiVar2 = dvqhVar.a;
        if (ejwiVar2.g()) {
            final dvmi dvmiVar2 = this.a;
            final dwbk dwbkVar = (dwbk) ejwiVar2.c();
            int iK2 = dwbkVar.k() - 1;
            if (iK2 != 0) {
                if (iK2 == 4) {
                    dwbkVar.d();
                    zK = dvmiVar2.k(((dvzx) dwbkVar.d().b()).a, ((dvzx) dwbkVar.d().b()).b);
                }
                iK = dwbkVar.k() - 1;
                if (iK == 0) {
                    if (iK == 1) {
                        dwbd dwbdVarE = dwbkVar.e();
                        dwbc dwbcVar = ((dwae) dwbdVarE).b;
                        int iB = dwbcVar.b() - 1;
                        if (iB == 0) {
                            if (((dvzs) dwbdVarE.e()).b) {
                                dvmiVar2.f.a(dvmiVar2.b);
                            }
                            if (((dvzs) dwbdVarE.e()).a.g() && ((dvzs) dwbdVarE.e()).c.g()) {
                                dvmiVar2.n.i(dvmiVar2.b, (dwpx) ((dvzs) dwbdVarE.e()).a.c(), (dwaz) ((dvzs) dwbdVarE.e()).c.c());
                            }
                        } else if (iB == 1) {
                            dwbcVar.c();
                            dvmiVar2.f.a(dvmiVar2.b);
                        } else if (iB == 2) {
                            dvmiVar2.e.C(((dvzp) dwbdVarE.c()).a, ((dvzz) ((dvzp) dwbdVarE.c()).b).a);
                        } else if (iB != 3) {
                            dwws dwwsVar = dvmiVar2.e;
                            dwwsVar.al(((dvzw) dwbdVarE.f()).a);
                            if (((dvzw) dwbdVarE.f()).b.g()) {
                                dwwsVar.C(((dwna) ((dvzw) dwbdVarE.f()).a).a, ((dvzz) ((dvzw) dwbdVarE.f()).b.c()).a);
                            }
                            dvmiVar2.f.a(dvmiVar2.b);
                        } else {
                            dvmiVar2.e.H(((dvzp) dwbdVarE.d()).a, ((dvzz) ((dvzp) dwbdVarE.d()).b).a);
                        }
                    } else if (iK == 2) {
                        dwbf dwbfVarF = dwbkVar.f();
                        dwag dwagVar = (dwag) dwbfVarF;
                        int i = dwagVar.a;
                        if (i == 0) {
                            if (dvmiVar2.j(dwbfVarF)) {
                                dwws dwwsVar2 = dvmiVar2.e;
                                dwpx dwpxVar = dwagVar.e;
                                List<String> list = dwagVar.c;
                                dwwsVar2.ac(dwpxVar, list, Arrays.asList(dwqq.OUTGOING_SENT, dwqq.OUTGOING_SENDING), dwqq.OUTGOING_DELIVERED);
                                for (String str : list) {
                                    dvyx dvyxVar = dvmiVar2.m;
                                    dwhp dwhpVarR = dwhq.r();
                                    dwhpVarR.g(22);
                                    dwje dwjeVar = dvmiVar2.b;
                                    dwhpVarR.n(dwjeVar.c().f());
                                    dwhpVarR.o(dwjeVar.d().E());
                                    dwhpVarR.p(str);
                                    dwhpVarR.d(dwpxVar);
                                    dvyxVar.b(dwhpVarR.a());
                                    dwhw.a().c("MessageDeliveredLatency", str);
                                }
                            }
                            dvyx dvyxVar2 = dvmiVar2.m;
                            dwhp dwhpVarR2 = dwhq.r();
                            dwhpVarR2.g(16);
                            dwje dwjeVar2 = dvmiVar2.b;
                            dwhpVarR2.n(dwjeVar2.c().f());
                            dwhpVarR2.o(dwjeVar2.d().E());
                            dwhpVarR2.p(dwagVar.b);
                            dwhpVarR2.d(dwagVar.e);
                            dvyxVar2.b(dwhpVarR2.a());
                        } else if (i == 1) {
                            if (dvmiVar2.j(dwbfVarF)) {
                                dwws dwwsVar3 = dvmiVar2.e;
                                dwpx dwpxVar2 = dwagVar.e;
                                List<String> list2 = dwagVar.c;
                                dwwsVar3.ac(dwpxVar2, list2, Arrays.asList(dwqq.OUTGOING_DELIVERED, dwqq.OUTGOING_SENT, dwqq.OUTGOING_SENDING), dwqq.OUTGOING_READ);
                                dwwsVar3.ac(dwpxVar2, list2, Arrays.asList(dwqq.INCOMING_READ, dwqq.INCOMING_RECEIVED), dwqq.INCOMING_READ_RECEIPT_SENT);
                                for (String str2 : list2) {
                                    dvyx dvyxVar3 = dvmiVar2.m;
                                    dwhp dwhpVarR3 = dwhq.r();
                                    dwhpVarR3.g(44);
                                    dwje dwjeVar3 = dvmiVar2.b;
                                    dwhpVarR3.n(dwjeVar3.c().f());
                                    dwhpVarR3.o(dwjeVar3.d().E());
                                    dwhpVarR3.p(str2);
                                    dwhpVarR3.d(dwpxVar2);
                                    dvyxVar3.b(dwhpVarR3.a());
                                }
                            }
                            dvyx dvyxVar4 = dvmiVar2.m;
                            dwhp dwhpVarR4 = dwhq.r();
                            dwhpVarR4.g(17);
                            dwje dwjeVar4 = dvmiVar2.b;
                            dwhpVarR4.n(dwjeVar4.c().f());
                            dwhpVarR4.o(dwjeVar4.d().E());
                            dwhpVarR4.p(dwagVar.b);
                            dwhpVarR4.d(dwagVar.e);
                            dvyxVar4.b(dwhpVarR4.a());
                        } else {
                            dwws dwwsVar4 = dvmiVar2.e;
                            dwpx dwpxVar3 = dwagVar.e;
                            List<String> list3 = dwagVar.c;
                            dwwsVar4.ac(dwpxVar3, list3, Arrays.asList(dwqq.OUTGOING_DELIVERED, dwqq.OUTGOING_SENT, dwqq.OUTGOING_SENDING), dwqq.OUTGOING_FAILED_TO_DELIVER);
                            for (String str3 : list3) {
                                dvyx dvyxVar5 = dvmiVar2.m;
                                dwhp dwhpVarR5 = dwhq.r();
                                dwhpVarR5.g(45);
                                dwje dwjeVar5 = dvmiVar2.b;
                                dwhpVarR5.n(dwjeVar5.c().f());
                                dwhpVarR5.o(dwjeVar5.d().E());
                                dwhpVarR5.p(str3);
                                dwhpVarR5.d(dwpxVar3);
                                dvyxVar5.b(dwhpVarR5.a());
                            }
                            dvyx dvyxVar6 = dvmiVar2.m;
                            dwhp dwhpVarR6 = dwhq.r();
                            dwhpVarR6.g(21);
                            dwje dwjeVar6 = dvmiVar2.b;
                            dwhpVarR6.n(dwjeVar6.c().f());
                            dwhpVarR6.o(dwjeVar6.d().E());
                            dwhpVarR6.p(dwagVar.b);
                            dwhpVarR6.d(dwpxVar3);
                            dvyxVar6.b(dwhpVarR6.a());
                        }
                        dvmiVar2.x.post(new Runnable() { // from class: dvln
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.lang.Runnable
                            public final void run() {
                                ((dvop) dvmiVar2.k).m.post(new Runnable() { // from class: dvoi
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                    }
                                });
                            }
                        });
                    } else if (iK == 3) {
                        final dwbm dwbmVarH = dwbkVar.h();
                        dwwr.d(dvmiVar2.e.o(dwxi.a(((dwal) dwbmVarH).b)), new ejvr() { // from class: dvlm
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj) {
                                return Boolean.valueOf(((dwov) obj).a());
                            }
                        }).k(new dwwx() { // from class: dvlu
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.dwwx
                            public final void a(Object obj) {
                                if (((Boolean) obj).booleanValue()) {
                                    return;
                                }
                                dwbm dwbmVar = dwbmVarH;
                                final dvmi dvmiVar3 = dvmiVar2;
                                dwal dwalVar = (dwal) dwbmVar;
                                dwpx dwpxVar4 = dwalVar.b;
                                dwpk dwpkVar = dwalVar.c;
                                dvhn.a();
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                synchronized (dvmiVar3.y) {
                                    int i2 = ((dwal) dwbmVar).d;
                                    if (i2 == 1) {
                                        long millis = TimeUnit.MICROSECONDS.toMillis(((dwal) dwbmVar).e);
                                        dvmiVar3.g.b(dwpxVar4, dwpkVar, ((dwal) dwbmVar).f);
                                        long j2 = jCurrentTimeMillis + millis;
                                        Map map = dvmiVar3.z;
                                        if (!map.containsKey(dwpxVar4)) {
                                            map.put(dwpxVar4, new HashMap());
                                        }
                                        ((Map) map.get(dwpxVar4)).put(dwpkVar, Long.valueOf(j2));
                                        if (millis > 0) {
                                            dvmiVar3.A.schedule(new dvmf(dvmiVar3, dwpxVar4, dwpkVar), millis);
                                        }
                                        dvyx dvyxVar7 = dvmiVar3.m;
                                        dwhp dwhpVarR7 = dwhq.r();
                                        dwhpVarR7.g(47);
                                        dwhpVarR7.f(347);
                                        dwje dwjeVar7 = dvmiVar3.b;
                                        dwhpVarR7.n(dwjeVar7.c().f());
                                        dwhpVarR7.o(dwjeVar7.d().E());
                                        dwhpVarR7.p(((dwal) dwbmVar).a);
                                        dwhpVarR7.d(dwpxVar4);
                                        dvyxVar7.b(dwhpVarR7.a());
                                    } else if (i2 == 2) {
                                        dvmiVar3.g.d(dwpxVar4, dwpkVar, ((dwal) dwbmVar).f);
                                        dvmiVar3.g(dwpxVar4, dwpkVar);
                                        dvyx dvyxVar8 = dvmiVar3.m;
                                        dwhp dwhpVarR8 = dwhq.r();
                                        dwhpVarR8.g(47);
                                        dwhpVarR8.f(348);
                                        dwje dwjeVar8 = dvmiVar3.b;
                                        dwhpVarR8.n(dwjeVar8.c().f());
                                        dwhpVarR8.o(dwjeVar8.d().E());
                                        dwhpVarR8.p(((dwal) dwbmVar).a);
                                        dwhpVarR8.d(dwpxVar4);
                                        dvyxVar8.b(dwhpVarR8.a());
                                    } else {
                                        dvyx dvyxVar9 = dvmiVar3.m;
                                        dwhp dwhpVarR9 = dwhq.r();
                                        dwhpVarR9.g(47);
                                        dwhpVarR9.f(341);
                                        dwje dwjeVar9 = dvmiVar3.b;
                                        dwhpVarR9.n(dwjeVar9.c().f());
                                        dwhpVarR9.o(dwjeVar9.d().E());
                                        dwhpVarR9.p(((dwal) dwbmVar).a);
                                        dwhpVarR9.d(dwpxVar4);
                                        dvyxVar9.b(dwhpVarR9.a());
                                    }
                                    dvmiVar3.x.post(new Runnable() { // from class: dvlw
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ((dvop) dvmiVar3.k).m.post(new Runnable() { // from class: dvml
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                }
                                            });
                                        }
                                    });
                                }
                            }
                        });
                    } else if (iK != 4) {
                        dwah dwahVar = (dwah) dwbkVar.g();
                        dwpx dwpxVar4 = dwahVar.a;
                        if (dwpu.GROUP.equals(dwpxVar4.e())) {
                            dvmiVar2.n.i(dvmiVar2.b, dwpxVar4, dwahVar.b);
                        } else {
                            final dwpk dwpkVarC = dwpxVar4.c();
                            dvkb dvkbVar = dvmiVar2.i;
                            final dwje dwjeVar7 = dvmiVar2.b;
                            final dwaz dwazVar = dwahVar.b;
                            final dvop dvopVar = (dvop) dvkbVar;
                            dvopVar.e.b(dwjeVar7).p(dwpkVarC).k(new dwwx() { // from class: dvne
                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                @Override // defpackage.dwwx
                                public final void a(Object obj) {
                                    ejwi ejwiVar3 = (ejwi) obj;
                                    boolean zG = ejwiVar3.g();
                                    dwpk dwpkVar = dwpkVarC;
                                    if (!zG) {
                                        dvhv.c("LiMsgController", "Profile changes received for non-existent contactId: ".concat(dwpkVar.toString()));
                                        return;
                                    }
                                    final dwaz dwazVar2 = dwazVar;
                                    final dwpf dwpfVar = (dwpf) ejwiVar3.c();
                                    ejwi ejwiVar4 = ((dwac) dwazVar2).j;
                                    if (ejwiVar4.g() && dwpfVar.b() > ((Long) ejwiVar4.c()).longValue()) {
                                        dvhv.c("LiMsgController", "Profile changes received that were older than current contact.");
                                        return;
                                    }
                                    final dwje dwjeVar8 = dwjeVar7;
                                    final dvop dvopVar2 = dvopVar;
                                    dvhv.a("LiMsgController", a.c(dwpkVar, dwazVar2, "Profile changes: ", " for contact: "));
                                    dvopVar2.c.submit(new Runnable() { // from class: dvmn
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        /* JADX DEBUG: Multi-variable search result rejected for r4v1, resolved type: dwpe */
                                        /* JADX WARN: Multi-variable type inference failed */
                                        /* JADX WARN: Type inference failed for: r2v15, types: [dwpy, java.lang.Object] */
                                        /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.CharSequence, java.lang.Object] */
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            byte[] bArr;
                                            int length;
                                            int iC = (int) fbfm.c();
                                            dvop dvopVar3 = dvopVar2;
                                            long jNextInt = dvopVar3.i.nextInt(iC) + fbfm.b();
                                            dwpf dwpfVar2 = dwpfVar;
                                            dwpe dwpeVarC = dwpfVar2.c();
                                            dvhn.a();
                                            dwpeVarC.e(System.currentTimeMillis() + jNextInt);
                                            dwaz dwazVar3 = dwazVar2;
                                            dwac dwacVar = (dwac) dwazVar3;
                                            String str4 = dwacVar.a;
                                            if (!TextUtils.isEmpty(str4)) {
                                                dwpeVarC.k(str4);
                                            }
                                            ejwi ejwiVar5 = dwacVar.b;
                                            if (ejwiVar5.g() && !TextUtils.isEmpty(ejwiVar5.c())) {
                                                dwpeVarC.b((String) ejwiVar5.c());
                                            }
                                            if (dvop.z(dwpfVar2.g(), dwazVar3)) {
                                                dwpeVarC.g((String) dwacVar.c.c());
                                                dwpeVarC.h(true);
                                            } else {
                                                ejwi ejwiVar6 = dwacVar.d;
                                                if (ejwiVar6.g() && (length = (bArr = (byte[]) ejwiVar6.c()).length) > 0) {
                                                    dwpeVarC.f(BitmapFactory.decodeByteArray(bArr, 0, length));
                                                }
                                            }
                                            ejwi ejwiVar7 = dwacVar.h;
                                            if (ejwiVar7.g()) {
                                                dwpeVarC.i((dwqj) ejwiVar7.c());
                                            }
                                            ejwi ejwiVar8 = dwacVar.i;
                                            if (ejwiVar8.g()) {
                                                dwpeVarC.d(ejwiVar8.c());
                                            }
                                            ejwi ejwiVar9 = dwacVar.j;
                                            if (ejwiVar9.g()) {
                                                dwpeVarC.l(((Long) ejwiVar9.c()).longValue());
                                            }
                                            dwje dwjeVar9 = dwjeVar8;
                                            dwpeVarC.j(dwacVar.f);
                                            dwpeVarC.m(dwacVar.g);
                                            dwpf dwpfVarA = dwpeVarC.a();
                                            dvopVar3.l(dwjeVar9).aj(dwpfVarA);
                                            dwmw dwmwVar = (dwmw) dwpfVarA;
                                            if (dwpfVar2.g().equals(dwmwVar.d) && dwmwVar.e.g()) {
                                                return;
                                            }
                                            dvopVar3.n.b(dwjeVar9, dwpfVarA);
                                        }
                                    });
                                }
                            });
                        }
                    } else {
                        dwas dwasVarD = dwbkVar.d();
                        dvlj dvljVar = dvmiVar2.h;
                        dwje dwjeVar8 = dvmiVar2.b;
                        dvzx dvzxVar = (dvzx) dwasVarD.b();
                        dvljVar.a.b(dwjeVar8).F(dvzxVar.a, dvzxVar.b);
                    }
                    j = 0;
                    List<dwbk> listAsList = Arrays.asList((dwbk) ejwiVar2.c());
                    HashMap map = new HashMap();
                    for (dwbk dwbkVar2 : listAsList) {
                        if (dwbkVar2.k() - 1 == 0) {
                            dwpx dwpxVar5 = ((dwnq) dwbkVar2.j()).c;
                            if (!map.containsKey(dwpxVar5)) {
                                map.put(dwpxVar5, new HashSet());
                            }
                            if (((dwnq) dwbkVar2.j()).r == 1) {
                                ((Set) map.get(dwpxVar5)).add(((dwnq) dwbkVar2.j()).a);
                            }
                        }
                    }
                    jC = fbfa.a.get().c();
                    if (jC <= j) {
                        dvmiVar2.i(map);
                    } else {
                        synchronized (dvmiVar2) {
                            Map map2 = dvmiVar2.s;
                            if (map2.isEmpty() && !map.isEmpty()) {
                                dvmiVar2.x.postDelayed(new Runnable() { // from class: dvlr
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        dvmiVar2.e();
                                    }
                                }, jC);
                            }
                            for (dwpx dwpxVar6 : map.keySet()) {
                                if (map2.containsKey(dwpxVar6)) {
                                    ((Set) map2.get(dwpxVar6)).addAll((Collection) map.get(dwpxVar6));
                                } else {
                                    map2.put(dwpxVar6, (Set) map.get(dwpxVar6));
                                }
                            }
                        }
                    }
                } else {
                    final dwqw dwqwVarJ = dwbkVar.j();
                    dvyx dvyxVar7 = dvmiVar2.m;
                    dwhp dwhpVarR7 = dwhq.r();
                    dwhpVarR7.g(3);
                    final dwje dwjeVar9 = dvmiVar2.b;
                    dwhpVarR7.n(dwjeVar9.c().f());
                    dwhpVarR7.o(dwjeVar9.d().E());
                    dwnq dwnqVar = (dwnq) dwqwVarJ;
                    String str4 = dwnqVar.a;
                    dwhpVarR7.p(str4);
                    final dwpx dwpxVar7 = dwnqVar.c;
                    dwhpVarR7.d(dwpxVar7);
                    j = 0;
                    dwhpVarR7.i(dvjt.a(dwqwVarJ));
                    dvyxVar7.b(dwhpVarR7.a());
                    dwqo dwqoVar = dwnqVar.f;
                    if (dwqoVar.a() == 3) {
                        Map map3 = dvmiVar2.p;
                        if (map3.containsKey(((dwnt) dwqoVar.b()).a)) {
                            ((dwdz) map3.get(((dwnt) dwqoVar.b()).a)).c(dwjeVar9, dwqwVarJ, dvyxVar7);
                        }
                    }
                    if (dvmiVar2.e.ae(str4)) {
                        dvhv.a("MsgReceiver", "Already handled message.");
                    } else {
                        dwht.a().b(dwhu.c, dwqwVarJ);
                        final dvkp dvkpVar = (dvkp) dvmiVar2.f;
                        Callable callable = new Callable() { // from class: dvki
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return Long.valueOf(dvkpVar.b.a(dwjeVar9).getLong("BLOCK_LAST_SYNC_KEY", 0L));
                            }
                        };
                        eosc eoscVar = dvkpVar.a;
                        new dwwp(eork.m(callable, eoscVar), new ejvr() { // from class: dvkj
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.ejvr
                            public final Object apply(Object obj) {
                                final long jB = fbel.a.get().b() + ((Long) obj).longValue();
                                return dvkpVar.c(dwjeVar9, dwpxVar7, new ejwm() { // from class: dvkf
                                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                    @Override // defpackage.ejwm
                                    public final boolean a(Object obj2) {
                                        dvhn.a();
                                        return System.currentTimeMillis() > jB;
                                    }
                                });
                            }
                        }, eoscVar).k(new dwwx() { // from class: dvlv
                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                            @Override // defpackage.dwwx
                            public final void a(Object obj) {
                                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                                final dvmi dvmiVar3 = dvmiVar2;
                                final dwqw dwqwVar = dwqwVarJ;
                                if (!zBooleanValue) {
                                    final dwbk dwbkVar3 = dwbkVar;
                                    dvmiVar3.j.submit(new Runnable() { // from class: dvlt
                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            final dwqw dwqwVar2 = dwqwVar;
                                            dwnq dwnqVar2 = (dwnq) dwqwVar2;
                                            long j2 = dwnqVar2.d;
                                            dwpk dwpkVar = dwnqVar2.b;
                                            dwpx dwpxVar8 = dwnqVar2.c;
                                            final dvmi dvmiVar4 = dvmiVar3;
                                            dvmiVar4.g.d(dwpxVar8, dwpkVar, j2);
                                            int iA = dwnqVar2.f.a();
                                            dwsg dwsgVarB = dwbkVar3.b();
                                            if (iA == 5) {
                                                ConcurrentMap concurrentMap = dvmiVar4.q;
                                                String str5 = ((dwon) dwsgVarB).a;
                                                concurrentMap.put(str5, dwsgVarB);
                                                dvmiVar4.h(dwsgVarB);
                                                dvyx dvyxVar8 = dvmiVar4.m;
                                                dwhp dwhpVarR8 = dwhq.r();
                                                dwhpVarR8.g(10020);
                                                dwje dwjeVar10 = dvmiVar4.b;
                                                dwhpVarR8.n(dwjeVar10.c().f());
                                                dwhpVarR8.o(dwjeVar10.d().E());
                                                dwhpVarR8.p(str5);
                                                dvyxVar8.b(dwhpVarR8.a());
                                            } else {
                                                if (dwnqVar2.k.a() == dwqv.TOMBSTONE) {
                                                    dvmiVar4.e.W(dwqwVar2);
                                                } else {
                                                    dvmiVar4.e.V(dwqwVar2);
                                                }
                                                String str6 = dwnqVar2.a;
                                                if (dwsgVarB != null) {
                                                    dvmiVar4.e.l(dwsgVarB);
                                                } else {
                                                    dwsg dwsgVar = (dwsg) dvmiVar4.q.get(str6);
                                                    if (dwsgVar != null) {
                                                        dvmiVar4.h(dwsgVar);
                                                    }
                                                }
                                            }
                                            dvmiVar4.x.post(new Runnable() { // from class: dvmc
                                                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                @Override // java.lang.Runnable
                                                public final void run() {
                                                    dvmi dvmiVar5 = dvmiVar4;
                                                    final dvop dvopVar2 = (dvop) dvmiVar5.k;
                                                    final dwje dwjeVar11 = dvmiVar5.b;
                                                    final dwqw dwqwVar3 = dwqwVar2;
                                                    dvopVar2.c.submit(new Runnable() { // from class: dvmr
                                                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                            dwnq dwnqVar3 = (dwnq) dwqwVar3;
                                                            dvop dvopVar3 = dvopVar2;
                                                            dwje dwjeVar12 = dwjeVar11;
                                                            dvopVar3.a(dwjeVar12, dwnqVar3.c).g();
                                                            dvopVar3.n.a(dwjeVar12, dwnqVar3.b).g();
                                                        }
                                                    });
                                                    dvopVar2.m.post(new Runnable() { // from class: dvmy
                                                        @Override // java.lang.Runnable
                                                        public final void run() {
                                                        }
                                                    });
                                                }
                                            });
                                        }
                                    });
                                    return;
                                }
                                dvyx dvyxVar8 = dvmiVar3.m;
                                dwhp dwhpVarR8 = dwhq.r();
                                dwhpVarR8.g(15);
                                dwje dwjeVar10 = dvmiVar3.b;
                                dwhpVarR8.n(dwjeVar10.c().f());
                                dwhpVarR8.o(dwjeVar10.d().E());
                                dwnq dwnqVar2 = (dwnq) dwqwVar;
                                dwhpVarR8.p(dwnqVar2.a);
                                dwhpVarR8.d(dwnqVar2.c);
                                dwhpVarR8.f(51);
                                dvyxVar8.b(dwhpVarR8.a());
                            }
                        });
                    }
                    List<dwbk> listAsList2 = Arrays.asList((dwbk) ejwiVar2.c());
                    HashMap map4 = new HashMap();
                    while (r0.hasNext()) {
                    }
                    jC = fbfa.a.get().c();
                    if (jC <= j) {
                    }
                }
            } else {
                zK = dvmiVar2.k(((dwnq) dwbkVar.j()).c, ((dwnq) dwbkVar.j()).d);
            }
            if (zK) {
                dvhv.a("MsgReceiver", "dropping message of type ".concat(dwbi.a(dwbkVar.k())));
                dwhp dwhpVarR8 = dwhq.r();
                dwhpVarR8.g(15);
                dwje dwjeVar10 = dvmiVar2.b;
                dwhpVarR8.n(dwjeVar10.c().f());
                dwhpVarR8.o(dwjeVar10.d().E());
                dwhpVarR8.f(58);
                if (dwbkVar.i() != null) {
                    dwhpVarR8.d(dwbkVar.i());
                }
                dvmiVar2.m.b(dwhpVarR8.a());
            } else {
                iK = dwbkVar.k() - 1;
                if (iK == 0) {
                }
            }
            j = 0;
            List<dwbk> listAsList22 = Arrays.asList((dwbk) ejwiVar2.c());
            HashMap map42 = new HashMap();
            while (r0.hasNext()) {
            }
            jC = fbfa.a.get().c();
            if (jC <= j) {
            }
        }
        this.a.o.a();
    }
}
