package defpackage;

/* compiled from: PG */
/* loaded from: classes.dex */
public final class lkj {
    final /* synthetic */ feav a;
    final /* synthetic */ fdce b;
    final /* synthetic */ fdci c;
    final /* synthetic */ llo d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public lkj(feav feavVar, fdce fdceVar, fdci fdciVar, llo lloVar) {
        this.a = feavVar;
        this.b = fdceVar;
        this.c = fdciVar;
        this.d = lloVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b2 A[Catch: all -> 0x0053, TRY_LEAVE, TryCatch #0 {all -> 0x0053, blocks: (B:21:0x004f, B:34:0x00aa, B:36:0x00b2), top: B:51:0x004f }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fdat fdatVar, fcxy fcxyVar) throws Throwable {
        lki lkiVar;
        feav feavVar;
        llo lloVar;
        fdce fdceVar;
        fdci fdciVar;
        feav feavVar2;
        feav feavVar3;
        llo lloVar2;
        Object obj;
        fdci fdciVar2;
        if (fcxyVar instanceof lki) {
            lkiVar = (lki) fcxyVar;
            int i = lkiVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                lkiVar.f = i - Integer.MIN_VALUE;
            } else {
                lkiVar = new lki(this, fcxyVar);
            }
        }
        Object obj2 = lkiVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = lkiVar.f;
        try {
            if (i2 == 0) {
                fctl.b(obj2);
                feavVar = this.a;
                fdce fdceVar2 = this.b;
                fdci fdciVar3 = this.c;
                lloVar = this.d;
                lkiVar.a = fdatVar;
                lkiVar.b = feavVar;
                lkiVar.c = fdceVar2;
                lkiVar.g = fdciVar3;
                lkiVar.h = lloVar;
                lkiVar.f = 1;
                if (feavVar.b(lkiVar) != fcylVar) {
                    fdceVar = fdceVar2;
                    fdciVar = fdciVar3;
                }
                return fcylVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    obj = lkiVar.c;
                    fdciVar2 = (fdci) lkiVar.b;
                    feavVar2 = (feav) lkiVar.a;
                    try {
                        fctl.b(obj2);
                        fdciVar2.a = obj;
                        fdciVar = fdciVar2;
                        Object obj3 = fdciVar.a;
                        feavVar2.d();
                        return obj3;
                    } catch (Throwable th) {
                        th = th;
                        feavVar2.d();
                        throw th;
                    }
                }
                lloVar2 = (llo) lkiVar.c;
                fdciVar = (fdci) lkiVar.b;
                feavVar3 = (feav) lkiVar.a;
                try {
                    fctl.b(obj2);
                    if (!fdbq.f(obj2, fdciVar.a)) {
                        feavVar2 = feavVar3;
                        Object obj32 = fdciVar.a;
                        feavVar2.d();
                        return obj32;
                    }
                    lkiVar.a = feavVar3;
                    lkiVar.b = fdciVar;
                    lkiVar.c = obj2;
                    lkiVar.f = 3;
                    if (lloVar2.l(obj2, false, lkiVar) != fcylVar) {
                        obj = obj2;
                        fdciVar2 = fdciVar;
                        feavVar2 = feavVar3;
                        fdciVar2.a = obj;
                        fdciVar = fdciVar2;
                        Object obj322 = fdciVar.a;
                        feavVar2.d();
                        return obj322;
                    }
                    return fcylVar;
                } catch (Throwable th2) {
                    th = th2;
                    feavVar2 = feavVar3;
                    feavVar2.d();
                    throw th;
                }
            }
            llo lloVar3 = lkiVar.h;
            fdciVar = lkiVar.g;
            fdceVar = (fdce) lkiVar.c;
            feav feavVar4 = (feav) lkiVar.b;
            fdat fdatVar2 = (fdat) lkiVar.a;
            fctl.b(obj2);
            lloVar = lloVar3;
            fdatVar = fdatVar2;
            feavVar = feavVar4;
            if (fdceVar.a) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
            }
            Object obj4 = fdciVar.a;
            lkiVar.a = feavVar;
            lkiVar.b = fdciVar;
            lkiVar.c = lloVar;
            lkiVar.g = null;
            lkiVar.h = null;
            lkiVar.f = 2;
            Object objA = fdatVar.a(obj4, lkiVar);
            if (objA != fcylVar) {
                feavVar3 = feavVar;
                obj2 = objA;
                lloVar2 = lloVar;
                if (!fdbq.f(obj2, fdciVar.a)) {
                }
            }
            return fcylVar;
        } catch (Throwable th3) {
            th = th3;
            feavVar2 = feavVar;
            feavVar2.d();
            throw th;
        }
    }
}
