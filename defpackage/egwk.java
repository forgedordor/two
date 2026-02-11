package defpackage;

import java.util.List;

/* compiled from: PG */
/* loaded from: classes5.dex */
final class egwk implements fdpm {
    final /* synthetic */ feav a;
    final /* synthetic */ fdci b;
    final /* synthetic */ fdau c;
    final /* synthetic */ fdap d;
    final /* synthetic */ List e;
    final /* synthetic */ fdlr f;
    final /* synthetic */ fdos g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public egwk(feav feavVar, fdci fdciVar, fdau fdauVar, fdap fdapVar, List list, fdlr fdlrVar, fdos fdosVar) {
        this.a = feavVar;
        this.b = fdciVar;
        this.c = fdauVar;
        this.d = fdapVar;
        this.e = list;
        this.f = fdlrVar;
        this.g = fdosVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v6, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.fdpm
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object fO(Object obj, fcxy fcxyVar) throws Throwable {
        egwj egwjVar;
        feav feavVar;
        fdci fdciVar;
        fdau fdauVar;
        fdap fdapVar;
        fdos fdosVar;
        fdlr fdlrVar;
        List list;
        if (fcxyVar instanceof egwj) {
            egwjVar = (egwj) fcxyVar;
            int i = egwjVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                egwjVar.f = i - Integer.MIN_VALUE;
            } else {
                egwjVar = new egwj(this, fcxyVar);
            }
        }
        Object obj2 = egwjVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = egwjVar.f;
        if (i2 == 0) {
            fctl.b(obj2);
            feavVar = this.a;
            fdciVar = this.b;
            fdauVar = this.c;
            fdapVar = this.d;
            List list2 = this.e;
            fdlr fdlrVar2 = this.f;
            fdosVar = this.g;
            egwjVar.a = obj;
            egwjVar.i = (feaz) feavVar;
            egwjVar.g = fdciVar;
            egwjVar.j = (egwp) fdauVar;
            egwjVar.h = (egwo) fdapVar;
            egwjVar.b = list2;
            egwjVar.c = fdlrVar2;
            egwjVar.k = fdosVar;
            egwjVar.f = 1;
            if (feavVar.b(egwjVar) == fcylVar) {
                return fcylVar;
            }
            fdlrVar = fdlrVar2;
            list = list2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fdos fdosVar2 = egwjVar.k;
            Object obj3 = egwjVar.c;
            Object obj4 = egwjVar.b;
            fdapVar = egwjVar.h;
            fdauVar = egwjVar.j;
            fdciVar = egwjVar.g;
            feavVar = egwjVar.i;
            Object obj5 = egwjVar.a;
            fctl.b(obj2);
            fdosVar = fdosVar2;
            obj = obj5;
            fdlrVar = obj3;
            list = obj4;
        }
        try {
            egxk egxkVar = (egxk) fdciVar.a;
            if (fdlrVar.v()) {
                if (!((Boolean) fdapVar.invoke(obj)).booleanValue()) {
                    egxkVar.a = fdauVar.a(egxkVar.a, obj, true);
                    if (!fdog.c(fdosVar.b(egxkVar.a))) {
                        throw new IllegalStateException("Check failed.");
                    }
                } else {
                    if (!list.contains(fdlrVar)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    for (fdlr fdlrVar3 = (fdlr) list.remove(0); !fdbq.f(fdlrVar3, fdlrVar); fdlrVar3 = (fdlr) list.remove(0)) {
                        fdlrVar3.t(null);
                    }
                    egxkVar.a = fdauVar.a(egxkVar.a, obj, Boolean.valueOf(!list.isEmpty()));
                    if (!fdog.c(fdosVar.b(egxkVar.a))) {
                        throw new IllegalStateException("Check failed.");
                    }
                    fdlrVar.t(null);
                }
            }
            feavVar.d();
            return fctx.a;
        } catch (Throwable th) {
            feavVar.d();
            throw th;
        }
    }
}
