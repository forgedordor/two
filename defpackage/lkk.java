package defpackage;

import java.util.Iterator;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes.dex */
final class lkk extends fcyz implements fdap {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    int f;
    int g;
    final /* synthetic */ llo h;
    final /* synthetic */ lkl i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lkk(llo lloVar, lkl lklVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.h = lloVar;
        this.i = lklVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v12, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00f5  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        feav feavVar;
        fdce fdceVar;
        fdci fdciVar;
        fdci fdciVar2;
        lkj lkjVar;
        fdce fdceVar2;
        feav feavVar2;
        fdci fdciVar3;
        Iterator it;
        Object obj2;
        Object objD;
        int i;
        fcyl fcylVar = fcyl.a;
        int i2 = this.g;
        if (i2 == 0) {
            fctl.b(obj);
            feaz feazVar = new feaz();
            fdce fdceVar3 = new fdce();
            fdci fdciVar4 = new fdci();
            llo lloVar = this.h;
            this.a = feazVar;
            this.b = fdceVar3;
            this.c = fdciVar4;
            this.d = fdciVar4;
            this.g = 1;
            Object objK = lloVar.k(true, this);
            if (objK != fcylVar) {
                feavVar = feazVar;
                fdceVar = fdceVar3;
                fdciVar = fdciVar4;
                obj = objK;
                fdciVar2 = fdciVar;
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    i = this.f;
                    obj2 = this.a;
                    fctl.b(obj);
                    return new ljt(obj2, i, ((Number) obj).intValue());
                }
                feavVar2 = (feav) this.c;
                fdciVar3 = (fdci) this.b;
                fdceVar2 = (fdce) this.a;
                fctl.b(obj);
                try {
                    fdceVar2.a = true;
                    feavVar2.d();
                    obj2 = fdciVar3.a;
                    int iHashCode = obj2 == null ? obj2.hashCode() : 0;
                    lmg lmgVarC = this.h.c();
                    this.a = obj2;
                    this.b = null;
                    this.c = null;
                    this.f = iHashCode;
                    this.g = 4;
                    objD = lmgVarC.d();
                    if (objD != fcylVar) {
                        i = iHashCode;
                        obj = objD;
                        return new ljt(obj2, i, ((Number) obj).intValue());
                    }
                    return fcylVar;
                } catch (Throwable th) {
                    feavVar2.d();
                    throw th;
                }
            }
            Object obj3 = this.e;
            lkjVar = (lkj) this.d;
            fdciVar2 = (fdci) this.c;
            fdceVar = (fdce) this.b;
            feavVar = (feav) this.a;
            fctl.b(obj);
            it = obj3;
            while (it.hasNext()) {
                fdat fdatVar = (fdat) it.next();
                this.a = feavVar;
                this.b = fdceVar;
                this.c = fdciVar2;
                this.d = lkjVar;
                this.e = it;
                this.g = 2;
                if (fdatVar.a(lkjVar, this) == fcylVar) {
                    break;
                }
            }
            fdceVar2 = fdceVar;
            feavVar2 = feavVar;
            this.i.a = null;
            this.a = fdceVar2;
            this.b = fdciVar2;
            this.c = feavVar2;
            this.d = null;
            this.e = null;
            this.g = 3;
            if (feavVar2.b(this) != fcylVar) {
                fdciVar3 = fdciVar2;
                fdceVar2.a = true;
                feavVar2.d();
                obj2 = fdciVar3.a;
                if (obj2 == null) {
                }
                lmg lmgVarC2 = this.h.c();
                this.a = obj2;
                this.b = null;
                this.c = null;
                this.f = iHashCode;
                this.g = 4;
                objD = lmgVarC2.d();
                if (objD != fcylVar) {
                }
            }
            return fcylVar;
        }
        fdciVar = (fdci) this.d;
        fdci fdciVar5 = (fdci) this.c;
        fdce fdceVar4 = (fdce) this.b;
        feav feavVar3 = (feav) this.a;
        fctl.b(obj);
        feavVar = feavVar3;
        fdceVar = fdceVar4;
        fdciVar2 = fdciVar5;
        fdciVar.a = ((ljt) obj).a;
        lkjVar = new lkj(feavVar, fdceVar, fdciVar2, this.h);
        List list = this.i.a;
        if (list != null) {
            it = list.iterator();
            while (it.hasNext()) {
            }
        }
        fdceVar2 = fdceVar;
        feavVar2 = feavVar;
        this.i.a = null;
        this.a = fdceVar2;
        this.b = fdciVar2;
        this.c = feavVar2;
        this.d = null;
        this.e = null;
        this.g = 3;
        if (feavVar2.b(this) != fcylVar) {
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new lkk(this.h, this.i, (fcxy) obj).b(fctx.a);
    }
}
