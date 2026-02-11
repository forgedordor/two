package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
final class ctwc implements fdpm {
    final /* synthetic */ ctwh a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctwc(ctwh ctwhVar) {
        this.a = ctwhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: fO(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(cudx cudxVar, fcxy fcxyVar) throws Throwable {
        ctwb ctwbVar;
        if (fcxyVar instanceof ctwb) {
            ctwbVar = (ctwb) fcxyVar;
            int i = ctwbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctwbVar.c = i - Integer.MIN_VALUE;
            } else {
                ctwbVar = new ctwb(this, fcxyVar);
            }
        }
        Object objA = ctwbVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctwbVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            cueh cuehVar = cudxVar.d;
            if (!cuehVar.c()) {
                this.a.l.f(new ctvw(cudxVar.a, 3));
                return fctx.a;
            }
            ctwh ctwhVar = this.a;
            ctwbVar.d = cudxVar;
            ctwbVar.c = 1;
            List list = cudxVar.e;
            boolean zB = cuehVar.b();
            if (list.isEmpty()) {
                objA = fcvo.a;
            } else if (zB) {
                aoer aoerVar = (aoer) ((cuec) ctwhVar.h.b()).a().c();
                if (aoerVar == null) {
                    throw new IllegalStateException("Self identity should be present when adding a participant.");
                }
                objA = ctwhVar.e.a(list, aoerVar, ctwbVar);
            } else {
                objA = ctwhVar.e.b(list, ctwbVar);
            }
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            cudxVar = ctwbVar.d;
            fctl.b(objA);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        boolean z = true;
        boolean z2 = true;
        for (ctva ctvaVar : (List) objA) {
            boolean z3 = ctvaVar.b;
            z = z3 && z;
            boolean z4 = ctvaVar.c;
            z2 = z4 && z2;
            if (!z3) {
                arrayList.add(ctvaVar.a);
            }
            if (!z4) {
                arrayList2.add(ctvaVar.a);
            }
        }
        ctvw ctvwVar = new ctvw(arrayList, arrayList2, cudxVar.a);
        ctwh ctwhVar2 = this.a;
        ctwhVar2.l.f(ctvwVar);
        if (ctvwVar.a.isEmpty()) {
            ctwhVar2.j.f(false);
        }
        if (ctvwVar.b.isEmpty() && cudxVar.d == cueh.f) {
            ctwhVar2.k.f(false);
        }
        return fctx.a;
    }
}
