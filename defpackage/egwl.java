package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class egwl implements fdpm {
    final /* synthetic */ fdjx a;
    final /* synthetic */ feav b;
    final /* synthetic */ fdci c;
    final /* synthetic */ fdau d;
    final /* synthetic */ fdap e;
    final /* synthetic */ List f;
    final /* synthetic */ fdos g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egwl(fdjx fdjxVar, feav feavVar, fdci fdciVar, fdau fdauVar, fdap fdapVar, List list, fdos fdosVar) {
        this.a = fdjxVar;
        this.b = feavVar;
        this.c = fdciVar;
        this.d = fdauVar;
        this.e = fdapVar;
        this.f = list;
        this.g = fdosVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Method merged with bridge method: fO(Ljava/lang/Object;Lfcxy;)Ljava/lang/Object; */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v3, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.fdpm
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(fdpl fdplVar, fcxy fcxyVar) throws Throwable {
        egwi egwiVar;
        fdlr fdlrVar;
        feav feavVar;
        List list;
        if (fcxyVar instanceof egwi) {
            egwiVar = (egwi) fcxyVar;
            int i = egwiVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                egwiVar.e = i - Integer.MIN_VALUE;
            } else {
                egwiVar = new egwi(this, fcxyVar);
            }
        }
        Object obj = egwiVar.c;
        fcyl fcylVar = fcyl.a;
        int i2 = egwiVar.e;
        if (i2 == 0) {
            fctl.b(obj);
            fdjx fdjxVar = this.a;
            feav feavVar2 = this.b;
            fdci fdciVar = this.c;
            fdau fdauVar = this.d;
            fdap fdapVar = this.e;
            List list2 = this.f;
            fdos fdosVar = this.g;
            fdlr fdlrVarC = fdin.c(fdjxVar, eicg.a(fcyi.a), fdjz.b, new egwh(null, fdplVar, feavVar2, fdciVar, fdauVar, fdapVar, list2, fdosVar));
            egwiVar.a = fdlrVarC;
            egwiVar.f = (feaz) feavVar2;
            egwiVar.b = list2;
            egwiVar.e = 1;
            if (feavVar2.b(egwiVar) == fcylVar) {
                return fcylVar;
            }
            fdlrVar = fdlrVarC;
            feavVar = feavVar2;
            list = list2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj2 = egwiVar.b;
            feavVar = egwiVar.f;
            Object obj3 = egwiVar.a;
            fctl.b(obj);
            fdlrVar = obj3;
            list = obj2;
        }
        try {
            if (list.size() > 2) {
                throw new IllegalStateException("This Job queue has overflowed. Please report this as a bug at go/tiktok-bug");
            }
            if (list.size() + 1 > 2) {
                ((fdlr) list.remove(1)).t(null);
            }
            list.add(fdlrVar);
            feavVar.d();
            fdlrVar.z();
            return fctx.a;
        } catch (Throwable th) {
            feavVar.d();
            throw th;
        }
    }
}
