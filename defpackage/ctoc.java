package defpackage;

import android.content.Context;
import com.google.android.apps.messaging.startchat.chip.ChipData;
import j$.util.Optional;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class ctoc implements ctnw {
    public final Context a;
    public final fcyh b;
    public final fdjx c;
    public final fcsu d;
    public final ctxf e;
    public final eigp f;
    public final fcsu g;
    private final fcsu h;
    private final cudy i;
    private final fcsu j;
    private final asdy k;
    private final fdpl l;
    private final fdvc m;
    private final fdpl n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public ctoc(Context context, fcyh fcyhVar, fdjx fdjxVar, fcsu fcsuVar, fcsu fcsuVar2, cudy cudyVar, ctxf ctxfVar, eigp eigpVar, fcsu fcsuVar3, fcsu fcsuVar4, fcsu fcsuVar5, asdy asdyVar) {
        context.getClass();
        fcyhVar.getClass();
        fdjxVar.getClass();
        fcsuVar.getClass();
        cudyVar.getClass();
        ctxfVar.getClass();
        eigpVar.getClass();
        fcsuVar4.getClass();
        fcsuVar5.getClass();
        this.a = context;
        this.b = fcyhVar;
        this.c = fdjxVar;
        this.h = fcsuVar;
        this.d = fcsuVar2;
        this.i = cudyVar;
        this.e = ctxfVar;
        this.f = eigpVar;
        this.g = fcsuVar4;
        this.j = fcsuVar5;
        this.k = asdyVar;
        Object objB = fcsuVar3.b();
        objB.getClass();
        fdpl fdplVarA = fdqq.a(new fdui(new ctod((Optional) objB, null)));
        this.l = fdplVarA;
        fdvc fdvcVarB = fdtg.b(fdplVarA, fdjxVar, fdur.b, null);
        this.m = fdvcVarB;
        fdpl fduaVar = new fdua(asdyVar.a() ? fdplVarA : fdvcVarB, cudyVar.a(), new ctny(this, null));
        this.n = asdyVar.a() ? fduaVar : fdtg.b(fduaVar, fdjxVar, fdur.a(0L, 3), null);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.ctnw
    public final fdpl a() {
        return this.n;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(cudx cudxVar, fcxy fcxyVar) throws Throwable {
        ctoa ctoaVar;
        alqm alqmVar;
        if (fcxyVar instanceof ctoa) {
            ctoaVar = (ctoa) fcxyVar;
            int i = ctoaVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                ctoaVar.c = i - Integer.MIN_VALUE;
            } else {
                ctoaVar = new ctoa(this, fcxyVar);
            }
        }
        Object objC = ctoaVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = ctoaVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            alqm alqmVarV = ((alrj) this.h.b()).v();
            fcsu fcsuVar = this.d;
            this.i.c(new ChipData(alqmVarV, ((cgsa) fcsuVar.b()).s(), null, ((cgsa) fcsuVar.b()).c(), false, 20, null));
            if (cudxVar.d == cueh.a) {
                eiju eijuVarB = ((aofc) this.j.b()).a().b();
                eijuVarB.getClass();
                ctoaVar.d = (alqk) alqmVarV;
                ctoaVar.c = 1;
                objC = fdxs.c(eijuVarB, ctoaVar);
                if (objC == fcylVar) {
                    return fcylVar;
                }
                alqmVar = alqmVarV;
            }
            return fctx.a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        alqmVar = ctoaVar.d;
        fctl.b(objC);
        objC.getClass();
        auvw.k(this.c, null, null, new ctob(this, alqmVar, (aoer) fcva.P((List) objC), null), 3);
        return fctx.a;
    }
}
