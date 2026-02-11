package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class abyy implements efze, efzf {
    public static final abyu g = new abyu();
    public final egcd a;
    public final abzk b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcsu f;
    private final egbf h;
    private final fdjx i;
    private final egyt j;
    private final fdjx k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public abyy(egbf egbfVar, egcd egcdVar, abzk abzkVar, fcsu fcsuVar, fdjx fdjxVar, fcsu fcsuVar2, egyt egytVar, fcsu fcsuVar3, fcsu fcsuVar4, fdjx fdjxVar2) {
        egbfVar.getClass();
        egcdVar.getClass();
        fdjxVar.getClass();
        egytVar.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fdjxVar2.getClass();
        this.h = egbfVar;
        this.a = egcdVar;
        this.b = abzkVar;
        this.c = fcsuVar;
        this.i = fdjxVar;
        this.d = fcsuVar2;
        this.j = egytVar;
        this.e = fcsuVar3;
        this.f = fcsuVar4;
        this.k = fdjxVar2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    @Override // defpackage.efze, defpackage.efzc
    public final ListenableFuture a(efzi efziVar) throws IOException {
        eieu eieuVarA = eiiy.a("AutoSelect Account");
        try {
            eiju eijuVarC = auvw.c(this.k, fcyi.a, fdjz.a, new abyv(this, null));
            eieuVarA.b(eijuVarC);
            fczl.a(eieuVarA, null);
            return eijuVarC;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efze
    public final ListenableFuture b(efwo efwoVar) {
        return auvw.c(this.i, fcyi.a, fdjz.a, new abyx(this, efwoVar, null));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.efze
    public final /* synthetic */ ListenableFuture c(efwo efwoVar) {
        return efzd.a(this, efwoVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(egzr egzrVar, fcxy fcxyVar) {
        abyw abywVar;
        if (fcxyVar instanceof abyw) {
            abywVar = (abyw) fcxyVar;
            int i = abywVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                abywVar.c = i - Integer.MIN_VALUE;
            } else {
                abywVar = new abyw(this, fcxyVar);
            }
        }
        Object objC = abywVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = abywVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureA = this.j.a(this.h.b(), egzrVar);
            listenableFutureA.getClass();
            abywVar.c = 1;
            objC = fdxs.c(listenableFutureA, abywVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        ArrayList arrayList = new ArrayList();
        for (egbe egbeVar : (List) objC) {
            if (egbeVar.c() != 3 && !fdbq.f("pseudonymous", egbeVar.b().k)) {
                egbeVar.getClass();
                arrayList.add(egbeVar);
            }
        }
        if (arrayList.size() == 1) {
            return ((egbe) arrayList.get(0)).a();
        }
        return null;
    }
}
