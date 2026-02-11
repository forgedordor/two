package defpackage;

import android.content.Context;
import android.util.Base64;
import com.google.common.util.concurrent.ListenableFuture;
import io.grpc.Status;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dwfn implements dwgk {
    private final dwje a;
    private final int b;
    private final String c;
    private final Context d;
    private final Map e;
    private final dwhr f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dwfn(dwje dwjeVar, int i, String str, Context context, Map map, dwhr dwhrVar) {
        this.a = dwjeVar;
        this.b = i;
        this.c = str;
        this.d = context;
        this.e = map;
        this.f = dwhrVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwgk
    public final ListenableFuture a(ezpp ezppVar) {
        eyok eyokVar = (eyok) eyol.a.createBuilder();
        eyokVar.copyOnWrite();
        eyol eyolVar = (eyol) eyokVar.instance;
        ezppVar.getClass();
        eyolVar.c = ezppVar;
        eyolVar.b |= 1;
        eyokVar.copyOnWrite();
        ((eyol) eyokVar.instance).d = 0L;
        eyokVar.copyOnWrite();
        ((eyol) eyokVar.instance).e = 0L;
        eyokVar.copyOnWrite();
        ((eyol) eyokVar.instance).f = this.b;
        eyokVar.copyOnWrite();
        ((eyol) eyokVar.instance).h = true;
        eyokVar.copyOnWrite();
        ((eyol) eyokVar.instance).g = this.c;
        return eork.i((eyol) eyokVar.build());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwgk
    public final /* bridge */ /* synthetic */ ListenableFuture b(ListenableFuture listenableFuture, Object obj) {
        final eyol eyolVar = (eyol) obj;
        return eooq.g(listenableFuture, new eooz() { // from class: dwfm
            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // defpackage.eooz
            public final ListenableFuture a(Object obj2) {
                eyoe eyoeVar = (eyoe) obj2;
                fbnd fbndVar = eyoeVar.a;
                fbrk fbrkVarA = eyof.a;
                if (fbrkVarA == null) {
                    synchronized (eyof.class) {
                        fbrkVarA = eyof.a;
                        if (fbrkVarA == null) {
                            fbrh fbrhVarA = fbrk.a();
                            fbrhVarA.c = fbrj.UNARY;
                            fbrhVarA.d = fbrk.c("google.internal.communications.instantmessaging.v1.LighterCloudMessageService", "ListConversations");
                            fbrhVarA.b();
                            eyol eyolVar2 = eyol.a;
                            evrr evrrVar = fcrj.a;
                            fbrhVarA.a = new fcrh(eyolVar2);
                            fbrhVarA.b = new fcrh(eyon.a);
                            fbrkVarA = fbrhVarA.a();
                            eyof.a = fbrkVarA;
                        }
                    }
                }
                return fcrw.a(fbndVar.a(fbrkVarA, eyoeVar.b), eyolVar);
            }
        }, eoqg.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r15v5, resolved type: E */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0222  */
    @Override // defpackage.dwgk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final /* synthetic */ Object c(Object obj) {
        Iterator it;
        Context context;
        Map map;
        dwhr dwhrVar;
        ejwi ejwiVarJ;
        boolean z;
        dwfn dwfnVar = this;
        eyon eyonVar = (eyon) obj;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = eyonVar.b.iterator();
        while (it2.hasNext()) {
            eynp eynpVar = (eynp) it2.next();
            Context context2 = dwfnVar.d;
            dwje dwjeVar = dwfnVar.a;
            Map map2 = dwfnVar.e;
            dwhr dwhrVar2 = dwfnVar.f;
            int i = ekgb.d;
            ekfw ekfwVar = new ekfw();
            Iterator<E> it3 = eynpVar.c.iterator();
            while (it3.hasNext()) {
                ejwi ejwiVarA = dwec.a((eynn) it3.next());
                if (ejwiVarA.g()) {
                    ekfwVar.h(ejwiVarA.c());
                }
            }
            ekfw ekfwVar2 = new ekfw();
            eynr eynrVar = eynpVar.d;
            if (eynrVar == null) {
                eynrVar = eynr.a;
            }
            for (eynv eynvVar : eynrVar.b) {
                eysq eysqVar = eynvVar.c;
                if (eysqVar == null) {
                    eysqVar = eysq.a;
                }
                ejwi ejwiVarC = dwei.c(ejwi.j(eysqVar), dwjeVar, context2, map2, dwhrVar2);
                if (ejwiVarC.g()) {
                    dwqw dwqwVarJ = ((dwbk) ejwiVarC.c()).j();
                    dwnp dwnpVar = new dwnp(dwqwVarJ);
                    dwnq dwnqVar = (dwnq) dwqwVarJ;
                    it = it2;
                    context = context2;
                    if (!dwnqVar.k.a().equals(dwqv.OVERLAY)) {
                        dwqo dwqoVar = dwnqVar.f;
                        if (dwqoVar.a() == 5) {
                            map = map2;
                            dwhrVar = dwhrVar2;
                            ejwiVarJ = ejud.a;
                        } else {
                            map = map2;
                            if (dwnqVar.j != -1 && dwqoVar.a() == 1) {
                                dwnpVar.b = dwlc.b(evqs.x(Base64.encode(eynvVar.toByteArray(), 8)));
                            }
                            ekfw ekfwVar3 = new ekfw();
                            Iterator it4 = eynvVar.d.iterator();
                            while (it4.hasNext()) {
                                ejwi ejwiVarA2 = dwec.a((eynn) it4.next());
                                if (ejwiVarA2.g()) {
                                    ekfwVar3.h(ejwiVarA2.c());
                                    Object objC = ejwiVarA2.c();
                                    dwqq dwqqVar = ((dwnq) dwnpVar.a()).g;
                                    ekfw ekfwVar4 = ekfwVar3;
                                    int i2 = dwnqVar.r;
                                    Iterator it5 = it4;
                                    dwpx dwpxVar = dwnqVar.c;
                                    dwmr dwmrVar = (dwmr) objC;
                                    int i3 = dwmrVar.a;
                                    dwhr dwhrVar3 = dwhrVar2;
                                    if (i3 != 3) {
                                        if (i3 != 4) {
                                            if (i3 == 5 && i2 == 2 && dwqq.m.contains(dwqqVar)) {
                                                dwnpVar.k(dwqq.OUTGOING_SENT);
                                            }
                                        } else if (i2 == 1) {
                                            dwqq dwqqVar2 = dwqq.INCOMING_RECEIVED;
                                            if (dwqqVar.equals(dwqqVar2)) {
                                                dwoy dwoyVar = dwmrVar.b;
                                                if (((dwnw) ((dwko) dwoyVar).a).a.contains(dwpxVar.a())) {
                                                    dwnpVar.k(dwqqVar2);
                                                }
                                            }
                                        } else if (!dwqqVar.equals(dwqq.OUTGOING_READ) && !dwqqVar.equals(dwqq.OUTGOING_FAILED_TO_DELIVER)) {
                                            dwnpVar.k(dwqq.OUTGOING_DELIVERED);
                                        }
                                        ekfwVar3 = ekfwVar4;
                                        it4 = it5;
                                        dwhrVar2 = dwhrVar3;
                                    } else {
                                        if (i2 == 1) {
                                            dwoy dwoyVar2 = dwmrVar.b;
                                            if (((dwnw) ((dwko) dwoyVar2).a).a.contains(dwpxVar.a())) {
                                                dwnpVar.k(dwqq.INCOMING_READ_RECEIPT_SENT);
                                            }
                                        } else {
                                            dwnpVar.k(dwqq.OUTGOING_READ);
                                        }
                                        ekfwVar3 = ekfwVar4;
                                        it4 = it5;
                                        dwhrVar2 = dwhrVar3;
                                    }
                                }
                            }
                            dwhrVar = dwhrVar2;
                            ekgb ekgbVarG = ekfwVar3.g();
                            dwqw dwqwVarA = dwnpVar.a();
                            if (ekgbVarG == null) {
                                throw new NullPointerException("Null annotations");
                            }
                            dwpx dwpxVar2 = dwnqVar.c;
                            if (((dwnq) dwqwVarA).r == 2) {
                                z = false;
                                ejwiVarJ = ejwi.j(new dwmu(dwqwVarA, ekgbVarG, ejwi.j(Boolean.valueOf(z)), ejwi.i(((dwaj) ejwiVarC.c()).a)));
                            } else {
                                int i4 = ((ekoe) ekgbVarG).c;
                                for (int i5 = 0; i5 < i4; i5++) {
                                    dwoz dwozVar = (dwoz) ekgbVarG.get(i5);
                                    if (dwozVar.a() == 4) {
                                        dwrc dwrcVar = ((dwko) dwozVar.b()).a;
                                        if (((dwnw) dwrcVar).a.contains(dwpxVar2.a())) {
                                            z = false;
                                            break;
                                        }
                                    }
                                }
                                z = true;
                                ejwiVarJ = ejwi.j(new dwmu(dwqwVarA, ekgbVarG, ejwi.j(Boolean.valueOf(z)), ejwi.i(((dwaj) ejwiVarC.c()).a)));
                            }
                        }
                    }
                } else {
                    ejwiVarJ = ejud.a;
                    it = it2;
                    context = context2;
                    map = map2;
                    dwhrVar = dwhrVar2;
                }
                if (ejwiVarJ.g()) {
                    ekfwVar2.h(ejwiVarJ.c());
                }
                it2 = it;
                context2 = context;
                map2 = map;
                dwhrVar2 = dwhrVar;
            }
            Iterator it6 = it2;
            eyph eyphVar = eynpVar.b;
            if (eyphVar == null) {
                eyphVar = eyph.a;
            }
            dwpx dwpxVarA = dwee.a(dwjeVar, eyphVar);
            ekgb ekgbVarG2 = ekfwVar2.g();
            if (ekgbVarG2 == null) {
                throw new NullPointerException("Null cloudMessages");
            }
            dwmt dwmtVar = new dwmt(ekgbVarG2);
            ekgb ekgbVarG3 = ekfwVar.g();
            if (ekgbVarG3 == null) {
                throw new NullPointerException("Null annotations");
            }
            arrayList.add(new dwms(dwpxVarA, dwmtVar, ekgbVarG3));
            dwfnVar = this;
            it2 = it6;
        }
        String str = eyonVar.c;
        if (str == null) {
            throw new NullPointerException("Null nextPageToken");
        }
        ekgb ekgbVarN = ekgb.n(arrayList);
        if (ekgbVarN != null) {
            return new dvqf(str, ekgbVarN);
        }
        throw new IllegalStateException("Missing required properties:".concat(" conversations"));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwgk
    public final void d(UUID uuid, int i, Status status, dvyx dvyxVar, long j) {
        dwhp dwhpVarR = dwhq.r();
        dwhpVarR.g(10003);
        dwje dwjeVar = this.a;
        dwhpVarR.n(dwjeVar.c().f());
        dwhpVarR.o(dwjeVar.d().E());
        dwhpVarR.p(uuid.toString());
        dwhpVarR.j(24);
        dwhpVarR.m(Integer.valueOf(status.getCode().value()));
        dwhpVarR.f(i);
        dwhpVarR.e(j);
        dvyxVar.b(dwhpVarR.a());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.dwgk
    public final /* bridge */ /* synthetic */ void e(UUID uuid, Object obj, dvyx dvyxVar, long j) {
        dwhp dwhpVarR = dwhq.r();
        dwhpVarR.g(10003);
        dwje dwjeVar = this.a;
        dwhpVarR.n(dwjeVar.c().f());
        dwhpVarR.o(dwjeVar.d().E());
        dwhpVarR.p(uuid.toString());
        dwhpVarR.j(24);
        dwhpVarR.f(1);
        dwhpVarR.e(j);
        dvyxVar.b(dwhpVarR.a());
    }
}
