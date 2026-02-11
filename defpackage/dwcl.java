package defpackage;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.os.SystemClock;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.SettableFuture;
import io.grpc.Status;
import j$.util.DesugarCollections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwcl implements fcrx {
    public fcrp a;
    final /* synthetic */ SettableFuture b;
    final /* synthetic */ dvqz c;
    final /* synthetic */ UUID d;
    final /* synthetic */ dwje e;
    final /* synthetic */ dwcm f;
    final /* synthetic */ dwft g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwcl(dwcm dwcmVar, SettableFuture settableFuture, dvqz dvqzVar, dwft dwftVar, UUID uuid, dwje dwjeVar) {
        this.b = settableFuture;
        this.c = dvqzVar;
        this.g = dwftVar;
        this.d = uuid;
        this.e = dwjeVar;
        this.f = dwcmVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsf
    public final void a() {
        dvmi dvmiVar = ((dvmh) this.c).a;
        dvhv.a("MsgReceiver", "BindV2 stream onCompleted for ".concat(((dwiq) dvmiVar.b.c().f()).a));
        dvmiVar.f();
        dvka.a();
        Context context = dvmiVar.c;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                ActivityManager.RunningAppProcessInfo next = it.next();
                if (next.processName.contains(context.getPackageName())) {
                    if (next.importance == 100 || next.importance == 200) {
                        dvmiVar.b();
                    }
                }
            }
        }
        dvmiVar.o.a();
        this.a = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcsf
    public final void b(Throwable th) {
        long micros = 0;
        try {
            SettableFuture settableFuture = this.b;
            if (settableFuture.isDone()) {
                micros = TimeUnit.MILLISECONDS.toMicros(SystemClock.elapsedRealtime() - ((Long) settableFuture.q()).longValue());
            }
        } catch (InterruptedException | ExecutionException e) {
            dvhv.b("Backend", "Unexpected exception", e);
        }
        final dvmi dvmiVar = ((dvmh) this.c).a;
        dvmiVar.f();
        Status statusC = Status.c(th);
        if (statusC == null || !Status.Code.CANCELLED.equals(statusC.getCode())) {
            dvhv.d("MsgReceiver", "BindV2 stream error for ".concat(((dwiq) dvmiVar.b.c().f()).a), th);
            dvke dvkeVar = dvmiVar.o;
            Context context = dvmiVar.c;
            eosc eoscVar = dvmiVar.j;
            if (fbfm.a.get().l() && dvjv.a(context) && Status.Code.UNAVAILABLE.equals(statusC.getCode()) && dvkeVar.b > 0) {
                Random random = dvkeVar.a;
                dvxd dvxdVar = (dvxd) dvxj.g;
                int iNextInt = random.nextInt(dvxdVar.e);
                int i = dvkeVar.b;
                int i2 = (i == 3 ? (int) dvxdVar.c : (int) (dvxdVar.d * dvkeVar.c)) + iNextInt;
                dvkeVar.c = i2;
                dvkeVar.b = i - 1;
                final ejxr ejxrVar = new ejxr() { // from class: dvkd
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejxr
                    public final Object get() {
                        return dvmiVar.b();
                    }
                };
                final long j = i2;
                dvkeVar.d = eooq.g(eoscVar.submit(new Callable() { // from class: dvjn
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // java.util.concurrent.Callable
                    public final Object call() throws InterruptedException {
                        long j2 = j;
                        try {
                            if (dvjq.a == null) {
                                dvjq.a = dvjz.a();
                            }
                            Thread.sleep(j2);
                            return null;
                        } catch (InterruptedException e2) {
                            dvhv.d("FutureUtils", "error when sleeping", e2);
                            throw e2;
                        }
                    }
                }), new eooz() { // from class: dvjo
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.common.util.concurrent.ListenableFuture, java.lang.Object] */
                    @Override // defpackage.eooz
                    public final ListenableFuture a(Object obj) {
                        return ejxrVar.get();
                    }
                }, eoscVar);
            } else {
                dvmiVar.l.h(4);
            }
        } else {
            dvhv.b("MsgReceiver", "BindV2 stream CANCELLED for ".concat(((dwiq) dvmiVar.b.c().f()).a), th);
        }
        dwft dwftVar = this.g;
        UUID uuid = this.d;
        int iValue = Status.c(th).getCode().value();
        dwcm dwcmVar = this.f;
        dwhp dwhpVarR = dwhq.r();
        dwhpVarR.g(10003);
        dwje dwjeVar = dwftVar.a;
        dwhpVarR.n(dwjeVar.c().f());
        dwhpVarR.o(dwjeVar.d().E());
        dwhpVarR.p(uuid.toString());
        dwhpVarR.j(11);
        dwhpVarR.m(Integer.valueOf(iValue));
        dwhpVarR.f(5);
        dwhpVarR.e(micros);
        dwcmVar.c.b(dwhpVarR.a());
        this.a = null;
        if (dwda.b().c(th) == felx.REGISTRATION_NOT_FOUND) {
            dwje dwjeVar2 = this.e;
            dvhv.f("Backend", "Registration was not found for streaming RPC. This was likely deleted from a Tachyon Janitor job or Unregistered previously.");
            dwcmVar.e.d(dwjeVar2.c().f());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0555  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0568  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x05b5  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x05bf  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x0617 A[Catch: ExecutionException -> 0x062d, InterruptedException | ExecutionException -> 0x062f, TRY_LEAVE, TryCatch #8 {InterruptedException | ExecutionException -> 0x062f, blocks: (B:272:0x060f, B:274:0x0617), top: B:317:0x060f }] */
    /* JADX WARN: Removed duplicated region for block: B:282:0x0645  */
    /* JADX WARN: Removed duplicated region for block: B:329:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e1  */
    @Override // defpackage.fcsf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ void c(Object obj) {
        dvqu dvquVarA;
        ejwi ejwiVar;
        String string;
        SettableFuture settableFuture;
        int i;
        ejwi ejwiVarJ;
        eyqb eyqbVar;
        dwbd dwbdVarA;
        eyqb eyqbVar2;
        ezrp ezrpVar;
        ezjh ezjhVarB;
        ejwi ejwiVarJ2;
        ezlb ezlbVar = (ezlb) ((evuh) obj);
        final dvqg dvqgVar = new dvqg();
        int i2 = ezlbVar.b;
        if (i2 == 2) {
            dwft dwftVar = this.g;
            ezjj ezjjVar = (ezjj) ezlbVar.c;
            Context context = dwftVar.b;
            dvyx dvyxVarA = dvyx.a(context);
            int i3 = dwei.a;
            ezji ezjiVarB = ezji.b(ezjjVar.d);
            if (ezjiVarB == null) {
                ezjiVarB = ezji.UNRECOGNIZED;
            }
            dwje dwjeVar = dwftVar.a;
            int iOrdinal = ezjiVarB.ordinal();
            if (iOrdinal != 5) {
                if (iOrdinal == 7) {
                    try {
                        eznm eznmVar = (eznm) evsn.parseFrom(eznm.a, ezjjVar.e, evrr.a());
                        dwad dwadVar = new dwad();
                        dwadVar.c(ezjjVar.c);
                        fely felyVarB = fely.b(eznmVar.d);
                        if (felyVarB == null) {
                            felyVarB = fely.UNRECOGNIZED;
                        }
                        switch (felyVarB.ordinal()) {
                            case 13:
                            case 14:
                            case 15:
                                dwadVar.a = new dvzd(new dvzq());
                                dwai dwaiVar = new dwai();
                                dwaiVar.d(dwadVar.a());
                                ejwiVarJ = ejwi.j(dwaiVar.a());
                                break;
                            default:
                                dvhv.c("MsgProtoConverter", "UNSUPPORTED type UserDataMessage received");
                                ejwiVarJ = ejud.a;
                                break;
                        }
                    } catch (evtj e) {
                        dvhv.d("MsgProtoConverter", "Error parsing UserDataMessage", e);
                        ejwiVarJ = ejud.a;
                    }
                } else if (iOrdinal != 24) {
                    dwhp dwhpVarR = dwhq.r();
                    dwhpVarR.g(15);
                    dwhpVarR.n(dwjeVar.c().f());
                    dwhpVarR.o(dwjeVar.d().E());
                    dwhpVarR.p(ezjjVar.c);
                    dwhpVarR.f(52);
                    dvyxVarA.b(dwhpVarR.a());
                    dvhv.c("MsgProtoConverter", "Unsupported InboxMessage received: ".concat(String.valueOf(ezjjVar.c)));
                    ejwiVarJ = ejud.a;
                    i = 2;
                    ejwiVarJ.b(new ejvr() { // from class: dwfq
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) {
                            ejwi ejwiVarJ3 = ejwi.j((dwbk) obj2);
                            dvqt dvqtVar = dvqgVar;
                            ((dvqg) dvqtVar).a = ejwiVarJ3;
                            return dvqtVar;
                        }
                    });
                    ezjj ezjjVar2 = ezlbVar.b == i ? (ezjj) ezlbVar.c : ezjj.a;
                    ezjhVarB = ezjh.b(ezjjVar2.k);
                    if (ezjhVarB == null) {
                        ezjhVarB = ezjh.UNRECOGNIZED;
                    }
                    ((ezjh.EPHEMERAL.equals(ezjhVarB) || ezjh.PUSH_ONLY.equals(ezjhVarB)) ? ejud.a : ejwi.j(ezjjVar2.c)).b(new ejvr() { // from class: dwfr
                        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                        @Override // defpackage.ejvr
                        public final Object apply(Object obj2) {
                            ejwi ejwiVarJ3 = ejwi.j((String) obj2);
                            dvqt dvqtVar = dvqgVar;
                            ((dvqg) dvqtVar).b = ejwiVarJ3;
                            return dvqtVar;
                        }
                    });
                    dvquVarA = dvqgVar.a();
                } else {
                    try {
                        ejwiVarJ2 = ejwi.j((eysq) evsn.parseFrom(eysq.a, ezjjVar.e, evrr.a()));
                    } catch (evtj e2) {
                        dvhv.d("MsgProtoConverter", "Error parsing LighterMessage", e2);
                        ejwiVarJ2 = ejud.a;
                    }
                    ejwiVarJ = dwei.c(ejwiVarJ2, dwjeVar, context, dwftVar.c, dvyxVarA);
                }
                i = 2;
            } else {
                try {
                    ezjd ezjdVar = (ezjd) evsn.parseFrom(ezjd.a, ezjjVar.e, evrr.a());
                    int i4 = ezjdVar.e;
                    int iC = ezjc.c(i4);
                    if (iC == 0) {
                        iC = 1;
                    }
                    int i5 = iC - 2;
                    i = 2;
                    eyqb eyqbVar3 = null;
                    if (i5 == 5) {
                        ezqx ezqxVar = ezjdVar.c == 105 ? (ezqx) ezjdVar.d : ezqx.a;
                        dvhv.a("MsgProtoConverter", "CreateGroupPush received: ".concat(String.valueOf(String.valueOf(ezqxVar))));
                        ezrp ezrpVar2 = ezqxVar.d;
                        if (ezrpVar2 == null) {
                            ezrpVar2 = ezrp.a;
                        }
                        if ((ezrpVar2.b & 1) == 0) {
                            ejwiVarJ = ejud.a;
                        } else {
                            ezrp ezrpVar3 = ezqxVar.d;
                            if (ezrpVar3 == null) {
                                ezrpVar3 = ezrp.a;
                            }
                            if ((ezrpVar3.b & 2) != 0) {
                                dwad dwadVar2 = new dwad();
                                dwadVar2.c(ezjjVar.c);
                                ezrp ezrpVar4 = ezqxVar.d;
                                if (ezrpVar4 == null) {
                                    ezrpVar4 = ezrp.a;
                                }
                                ezrp ezrpVar5 = ezrpVar4;
                                dwpn dwpnVarR = dwpo.r();
                                ezol ezolVar = ezrpVar5.c;
                                if (ezolVar == null) {
                                    ezolVar = ezol.a;
                                }
                                dwpnVarR.f(dweb.b(ezolVar, dwjeVar));
                                ezoz ezozVar = ezrpVar5.d;
                                if (ezozVar == null) {
                                    ezozVar = ezoz.a;
                                }
                                dwpnVarR.p(ezozVar.b);
                                ezoz ezozVar2 = ezrpVar5.d;
                                if (ezozVar2 == null) {
                                    ezozVar2 = ezoz.a;
                                }
                                dwpnVarR.j(ezozVar2.c);
                                dwpnVarR.k(false);
                                dwpnVarR.c(false);
                                dwpnVarR.h(-1L);
                                ezoz ezozVar3 = ezrpVar5.d;
                                if (ezozVar3 == null) {
                                    ezozVar3 = ezoz.a;
                                }
                                if (ezozVar3.d.I().length > 0) {
                                    ezoz ezozVar4 = ezrpVar5.d;
                                    if (ezozVar4 == null) {
                                        ezozVar4 = ezoz.a;
                                    }
                                    byte[] bArrI = ezozVar4.d.I();
                                    ezoz ezozVar5 = ezrpVar5.d;
                                    if (ezozVar5 == null) {
                                        ezozVar5 = ezoz.a;
                                    }
                                    dwpnVarR.i(BitmapFactory.decodeByteArray(bArrI, 0, ezozVar5.d.I().length));
                                }
                                try {
                                    ezoz ezozVar6 = ezrpVar5.d;
                                    if (ezozVar6 == null) {
                                        ezozVar6 = ezoz.a;
                                    }
                                    eyqbVar = (eyqb) evsn.parseFrom(eyqb.a, ezozVar6.f, evrr.a());
                                } catch (evtj e3) {
                                    dvhv.d("MsgProtoConverter", "Error parsing AppData", e3);
                                    eyqbVar = null;
                                }
                                if (eyqbVar != null) {
                                    HashMap map = new HashMap();
                                    Map mapUnmodifiableMap = DesugarCollections.unmodifiableMap(eyqbVar.b);
                                    for (String str : mapUnmodifiableMap.keySet()) {
                                        map.put(str, ((evqe) mapUnmodifiableMap.get(str)).toByteArray());
                                    }
                                    dwpnVarR.b(map);
                                }
                                ejwi ejwiVarJ3 = ejud.a;
                                dwpo dwpoVarA = dwpnVarR.a();
                                evtg<ezrs> evtgVar = ezrpVar5.e;
                                ArrayList arrayList = new ArrayList();
                                for (ezrs ezrsVar : evtgVar) {
                                    if ((ezrsVar.b & 1) != 0) {
                                        ezol ezolVar2 = ezrsVar.c;
                                        if (ezolVar2 == null) {
                                            ezolVar2 = ezol.a;
                                        }
                                        dwpk dwpkVarA = dweb.a(ezolVar2);
                                        if (dwpkVarA != null) {
                                            arrayList.add(dwpkVarA);
                                        } else {
                                            ezol ezolVar3 = ezrsVar.c;
                                            if (ezolVar3 == null) {
                                                ezolVar3 = ezol.a;
                                            }
                                            dvhv.c("MsgProtoConverter", "Failed to convert Id: " + ezolVar3.c + " to ContactId");
                                        }
                                    }
                                }
                                if (!arrayList.isEmpty()) {
                                    dvzy dvzyVar = new dvzy();
                                    dvzyVar.b(arrayList);
                                    ejwiVarJ3 = ejwi.j(dvzyVar.a());
                                }
                                dwadVar2.a = new dvzf(new dvzw(dwpoVarA, ejwiVarJ3));
                                dwbd dwbdVarA2 = dwadVar2.a();
                                dwai dwaiVar2 = new dwai();
                                dwaiVar2.d(dwbdVarA2);
                                ejwiVarJ = ejwi.j(dwaiVar2.a());
                            }
                        }
                    } else if (i5 == 6) {
                        ezqh ezqhVar = ezjdVar.c == 106 ? (ezqh) ezjdVar.d : ezqh.a;
                        dvhv.a("MsgProtoConverter", "AddGroupUsersPush received: ".concat(String.valueOf(String.valueOf(ezqhVar))));
                        ezrp ezrpVar6 = ezqhVar.d;
                        if (ezrpVar6 == null) {
                            ezrpVar6 = ezrp.a;
                        }
                        if ((ezrpVar6.b & 1) == 0 || ezqhVar.e.isEmpty()) {
                            ejwiVarJ = ejud.a;
                        } else {
                            dwad dwadVar3 = new dwad();
                            dwadVar3.c(ezjjVar.c);
                            ezrp ezrpVar7 = ezqhVar.d;
                            if (ezrpVar7 == null) {
                                ezrpVar7 = ezrp.a;
                            }
                            ezol ezolVar4 = ezrpVar7.c;
                            if (ezolVar4 == null) {
                                ezolVar4 = ezol.a;
                            }
                            dwadVar3.a = new dvzc(dwei.a(dwjeVar, ezolVar4, ezqhVar.e));
                            dwbd dwbdVarA3 = dwadVar3.a();
                            dwai dwaiVar3 = new dwai();
                            dwaiVar3.d(dwbdVarA3);
                            ejwiVarJ = ejwi.j(dwaiVar3.a());
                        }
                    } else if (i5 == 7) {
                        ezru ezruVar = ezjdVar.c == 107 ? (ezru) ezjdVar.d : ezru.a;
                        dvhv.a("MsgProtoConverter", "KickGroupUsersPush received: ".concat(String.valueOf(String.valueOf(ezruVar))));
                        ezrp ezrpVar8 = ezruVar.d;
                        if (ezrpVar8 == null) {
                            ezrpVar8 = ezrp.a;
                        }
                        if ((ezrpVar8.b & 1) == 0 || ezruVar.e.isEmpty()) {
                            ejwiVarJ = ejud.a;
                        } else {
                            dwad dwadVar4 = new dwad();
                            dwadVar4.c(ezjjVar.c);
                            ezrp ezrpVar9 = ezruVar.d;
                            if (ezrpVar9 == null) {
                                ezrpVar9 = ezrp.a;
                            }
                            ezol ezolVar5 = ezrpVar9.c;
                            if (ezolVar5 == null) {
                                ezolVar5 = ezol.a;
                            }
                            dwadVar4.a = new dvzg(dwei.a(dwjeVar, ezolVar5, ezruVar.e));
                            dwbd dwbdVarA4 = dwadVar4.a();
                            dwai dwaiVar4 = new dwai();
                            dwaiVar4.d(dwbdVarA4);
                            ejwiVarJ = ejwi.j(dwaiVar4.a());
                        }
                    } else if (i5 != 8) {
                        int iC2 = ezjc.c(i4);
                        if (iC2 == 0) {
                            iC2 = 1;
                        }
                        dvhv.c("MsgProtoConverter", "UNSUPPORTED " + ezjc.b(iC2) + "type GroupMessage received");
                        ejwiVarJ = ejud.a;
                    } else {
                        ezqr ezqrVar = ezjdVar.c == 108 ? (ezqr) ezjdVar.d : ezqr.a;
                        dvhv.a("MsgProtoConverter", "ChangeGroupProfilePush received: ".concat(String.valueOf(String.valueOf(ezqrVar))));
                        dwai dwaiVar5 = new dwai();
                        String str2 = ezjjVar.c;
                        dwad dwadVar5 = new dwad();
                        dwadVar5.c(str2);
                        dvzr dvzrVar = new dvzr();
                        dvzrVar.b(false);
                        if ((ezqrVar.b & 4) != 0) {
                            ezot ezotVar = ezqrVar.f;
                            if (ezotVar == null) {
                                ezotVar = ezot.a;
                            }
                            if ((ezotVar.b & 16) != 0) {
                                try {
                                    ezot ezotVar2 = ezqrVar.f;
                                    if (ezotVar2 == null) {
                                        ezotVar2 = ezot.a;
                                    }
                                    evqu evquVar = ezotVar2.f;
                                    if (evquVar == null) {
                                        evquVar = evqu.a;
                                    }
                                    eyqbVar2 = (eyqb) evsn.parseFrom(eyqb.a, evquVar.b, evrr.a());
                                    try {
                                        if (eyqbVar2.b.containsKey("Lighter")) {
                                            dvzrVar.b(true);
                                        }
                                    } catch (evtj e4) {
                                        e = e4;
                                        eyqbVar3 = eyqbVar2;
                                        dvhv.d("MsgProtoConverter", "Error parsing AppData", e);
                                        eyqbVar2 = eyqbVar3;
                                        ezrpVar = ezqrVar.e;
                                        if (ezrpVar == null) {
                                        }
                                        if ((ezrpVar.b & 1) != 0) {
                                        }
                                        dwaiVar5.d(dwbdVarA);
                                        ejwiVarJ = ejwi.j(dwaiVar5.a());
                                        if (!ejwiVarJ.g()) {
                                        }
                                        ejwiVarJ.b(new ejvr() { // from class: dwfq
                                            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                                            @Override // defpackage.ejvr
                                            public final Object apply(Object obj2) {
                                                ejwi ejwiVarJ32 = ejwi.j((dwbk) obj2);
                                                dvqt dvqtVar = dvqgVar;
                                                ((dvqg) dvqtVar).a = ejwiVarJ32;
                                                return dvqtVar;
                                            }
                                        });
                                        if (ezlbVar.b == i) {
                                        }
                                        ezjhVarB = ezjh.b(ezjjVar2.k);
                                        if (ezjhVarB == null) {
                                        }
                                        dvqu dvquVar = dvquVarA;
                                        ((dvmh) this.c).a(dvquVar);
                                        long micros = 0;
                                        settableFuture = this.b;
                                        if (settableFuture.isDone()) {
                                        }
                                        dwft dwftVar2 = this.g;
                                        dwcm dwcmVar = this.f;
                                        ejwiVar = ((dvqh) dvquVar).a;
                                        if (ejwiVar.g()) {
                                        }
                                    }
                                } catch (evtj e5) {
                                    e = e5;
                                }
                                ezrpVar = ezqrVar.e;
                                if (ezrpVar == null) {
                                    ezrpVar = ezrp.a;
                                }
                                if ((ezrpVar.b & 1) != 0) {
                                    ezrp ezrpVar10 = ezqrVar.e;
                                    if (ezrpVar10 == null) {
                                        ezrpVar10 = ezrp.a;
                                    }
                                    ezol ezolVar6 = ezrpVar10.c;
                                    if (ezolVar6 == null) {
                                        ezolVar6 = ezol.a;
                                    }
                                    dvzrVar.a = ejwi.j(dweb.b(ezolVar6, dwjeVar));
                                    dwab dwabVar = new dwab();
                                    dwabVar.f("");
                                    dwabVar.b("");
                                    dwabVar.e(new HashMap());
                                    ezot ezotVar3 = ezqrVar.f;
                                    if (((ezotVar3 == null ? ezot.a : ezotVar3).b & 1) != 0) {
                                        if (ezotVar3 == null) {
                                            ezotVar3 = ezot.a;
                                        }
                                        evvh evvhVar = ezotVar3.c;
                                        if (evvhVar == null) {
                                            evvhVar = evvh.a;
                                        }
                                        dwabVar.f(evvhVar.b);
                                    }
                                    ezot ezotVar4 = ezqrVar.f;
                                    if (((ezotVar4 == null ? ezot.a : ezotVar4).b & 32) != 0) {
                                        if (ezotVar4 == null) {
                                            ezotVar4 = ezot.a;
                                        }
                                        evvh evvhVar2 = ezotVar4.g;
                                        if (evvhVar2 == null) {
                                            evvhVar2 = evvh.a;
                                        }
                                        dwabVar.c(evvhVar2.b);
                                    } else if (((ezotVar4 == null ? ezot.a : ezotVar4).b & 4) != 0) {
                                        if (ezotVar4 == null) {
                                            ezotVar4 = ezot.a;
                                        }
                                        ezon ezonVar = ezotVar4.d;
                                        if (ezonVar == null) {
                                            ezonVar = ezon.a;
                                        }
                                        dwabVar.b(ezonVar.c);
                                        ezot ezotVar5 = ezqrVar.f;
                                        if (ezotVar5 == null) {
                                            ezotVar5 = ezot.a;
                                        }
                                        ezon ezonVar2 = ezotVar5.d;
                                        if (ezonVar2 == null) {
                                            ezonVar2 = ezon.a;
                                        }
                                        dwabVar.g(ezonVar2.b.I());
                                    }
                                    if (eyqbVar2 != null) {
                                        HashMap map2 = new HashMap();
                                        Map mapUnmodifiableMap2 = DesugarCollections.unmodifiableMap(eyqbVar2.b);
                                        for (String str3 : mapUnmodifiableMap2.keySet()) {
                                            map2.put(str3, ((evqe) mapUnmodifiableMap2.get(str3)).toByteArray());
                                        }
                                        dwabVar.e(map2);
                                    }
                                    int i6 = ekgb.d;
                                    ekgb ekgbVar = ekoe.a;
                                    dwabVar.d(ekgbVar);
                                    dwabVar.h(ekgbVar);
                                    dvzrVar.b = ejwi.j(dwabVar.a());
                                    dwadVar5.d(dvzrVar.a());
                                    dwbdVarA = dwadVar5.a();
                                } else {
                                    dwadVar5.d(dvzrVar.a());
                                    dwbdVarA = dwadVar5.a();
                                }
                            } else {
                                eyqbVar2 = eyqbVar3;
                                ezrpVar = ezqrVar.e;
                                if (ezrpVar == null) {
                                }
                                if ((ezrpVar.b & 1) != 0) {
                                }
                            }
                        } else {
                            dwadVar5.d(dvzrVar.a());
                            dwbdVarA = dwadVar5.a();
                        }
                        dwaiVar5.d(dwbdVarA);
                        ejwiVarJ = ejwi.j(dwaiVar5.a());
                    }
                } catch (evtj e6) {
                    i = 2;
                    dvhv.d("MsgProtoConverter", "Error parsing GroupMessage", e6);
                    ejwiVarJ = ejud.a;
                }
            }
            if (!ejwiVarJ.g()) {
                dwhp dwhpVarR2 = dwhq.r();
                dwhpVarR2.g(15);
                dwhpVarR2.n(dwjeVar.c().f());
                dwhpVarR2.o(dwjeVar.d().E());
                dwhpVarR2.p(ezjjVar.c);
                dwhpVarR2.f(53);
                dvyxVarA.b(dwhpVarR2.a());
            }
            ejwiVarJ.b(new ejvr() { // from class: dwfq
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // defpackage.ejvr
                public final Object apply(Object obj2) {
                    ejwi ejwiVarJ32 = ejwi.j((dwbk) obj2);
                    dvqt dvqtVar = dvqgVar;
                    ((dvqg) dvqtVar).a = ejwiVarJ32;
                    return dvqtVar;
                }
            });
            if (ezlbVar.b == i) {
            }
            ezjhVarB = ezjh.b(ezjjVar2.k);
            if (ezjhVarB == null) {
            }
            if (ezjh.EPHEMERAL.equals(ezjhVarB)) {
                ((ezjh.EPHEMERAL.equals(ezjhVarB) || ezjh.PUSH_ONLY.equals(ezjhVarB)) ? ejud.a : ejwi.j(ezjjVar2.c)).b(new ejvr() { // from class: dwfr
                    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                    @Override // defpackage.ejvr
                    public final Object apply(Object obj2) {
                        ejwi ejwiVarJ32 = ejwi.j((String) obj2);
                        dvqt dvqtVar = dvqgVar;
                        ((dvqg) dvqtVar).b = ejwiVarJ32;
                        return dvqtVar;
                    }
                });
                dvquVarA = dvqgVar.a();
            }
        } else if (i2 == 3 || i2 == 4 || i2 == 5) {
            dvquVarA = dvqgVar.a();
        } else {
            dvhv.a("ReceiveMessagesHdlr", "non-InboxMessage received".concat(String.valueOf(String.valueOf(ezlbVar))));
            dvquVarA = dvqgVar.a();
        }
        dvqu dvquVar2 = dvquVarA;
        ((dvmh) this.c).a(dvquVar2);
        long micros2 = 0;
        try {
            settableFuture = this.b;
            if (settableFuture.isDone()) {
                micros2 = TimeUnit.MILLISECONDS.toMicros(SystemClock.elapsedRealtime() - ((Long) settableFuture.q()).longValue());
            }
        } catch (InterruptedException | ExecutionException e7) {
            dvhv.b("Backend", "Unexpected exception", e7);
        }
        dwft dwftVar22 = this.g;
        dwcm dwcmVar2 = this.f;
        ejwiVar = ((dvqh) dvquVar2).a;
        if (ejwiVar.g()) {
            return;
        }
        int iK = ((dwbk) ejwiVar.c()).k() - 1;
        if (iK == 0) {
            string = ((dwnq) ((dwbk) ejwiVar.c()).j()).a;
        } else if (iK == 1) {
            string = ((dwae) ((dwbk) ejwiVar.c()).e()).a;
        } else if (iK == 2) {
            string = ((dwag) ((dwbk) ejwiVar.c()).f()).b;
        } else if (iK == 3) {
            string = ((dwal) ((dwbk) ejwiVar.c()).h()).a;
        } else {
            if (iK != 4) {
                dvhv.c("ReceiveMessagesHdlr", "Unknown message type");
                return;
            }
            dwpx dwpxVarI = ((dwbk) ejwiVar.c()).i();
            if (dwpxVarI == null) {
                dvhv.c("ReceiveMessagesHdlr", "Cloud update message without conversationId");
                return;
            }
            string = dwpxVarI.toString();
        }
        dvyx dvyxVar = dwcmVar2.c;
        dwhp dwhpVarR3 = dwhq.r();
        dwhpVarR3.g(10003);
        dwje dwjeVar2 = dwftVar22.a;
        dwhpVarR3.n(dwjeVar2.c().f());
        dwhpVarR3.o(dwjeVar2.d().E());
        dwhpVarR3.p(string);
        dwhpVarR3.j(11);
        dwhpVarR3.f(4);
        dwhpVarR3.e(micros2);
        dvyxVar.b(dwhpVarR3.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcrx
    public final void d(fcrp fcrpVar) {
        this.b.set(Long.valueOf(SystemClock.elapsedRealtime()));
        this.a = fcrpVar;
        ((dvmh) this.c).b = new dwck(this);
    }
}
