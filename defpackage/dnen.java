package defpackage;

import j$.time.Instant;
import java.util.ArrayList;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnen extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    final /* synthetic */ dneq f;
    final /* synthetic */ fdue g;
    final /* synthetic */ dnce h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnen(dneq dneqVar, fdue fdueVar, dnce dnceVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.f = dneqVar;
        this.g = fdueVar;
        this.h = dnceVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dnen) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00b2  */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17, types: [fdpl] */
    /* JADX WARN: Type inference failed for: r0v22, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [fdpl] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object] */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object objC;
        Object obj2;
        Object objA;
        fduj fdujVar;
        Object obj3;
        fdue fdueVar;
        Object objF;
        Object obj4;
        Object obj5;
        ?? r0;
        ?? r1;
        fcyl fcylVar = fcyl.a;
        int i = this.e;
        if (i == 0) {
            fctl.b(obj);
            fdkf fdkfVar = (fdkf) this.f.g.a();
            this.e = 1;
            objC = fdkfVar.c(this);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i == 2) {
                obj3 = this.d;
                ?? r2 = this.c;
                ?? r3 = this.b;
                obj2 = this.a;
                fctl.b(obj);
                fdueVar = r2;
                fdujVar = r3;
                objA = obj;
                Object obj6 = obj2;
                Instant instantA = this.f.d.a();
                instantA.getClass();
                dnce dnceVar = this.h;
                this.a = obj6;
                this.b = fdujVar;
                this.c = fdueVar;
                this.d = null;
                this.e = 3;
                objF = dnfa.f((dnfa) obj3, (Iterable) objA, instantA, dnceVar, 0, this, 8);
                if (objF != fcylVar) {
                    obj4 = fdujVar;
                    obj5 = obj6;
                    this.a = obj5;
                    this.b = obj4;
                    this.c = null;
                    this.e = 4;
                    if (fdueVar.fO(objF, this) != fcylVar) {
                    }
                }
                return fcylVar;
            }
            if (i != 3) {
                Object obj7 = this.b;
                Object obj8 = this.a;
                fctl.b(obj);
                r0 = obj7;
                r1 = obj8;
                fdue fdueVar2 = this.g;
                dneq dneqVar = this.f;
                dnce dnceVar2 = this.h;
                fdtm fdtmVar = new fdtm(r0, new dnel(fdueVar2, dneqVar, dnceVar2, null));
                fdjx fdjxVar = dneqVar.b;
                fdpy.d(fdtmVar, fdjxVar);
                fdpy.d(new fdtm(r1, new dnem(fdueVar2, dneqVar, dnceVar2, null)), fdjxVar);
                return fctx.a;
            }
            ?? r02 = this.c;
            obj4 = this.b;
            obj5 = this.a;
            fctl.b(obj);
            fdueVar = r02;
            objF = obj;
            this.a = obj5;
            this.b = obj4;
            this.c = null;
            this.e = 4;
            if (fdueVar.fO(objF, this) != fcylVar) {
                r0 = obj4;
                r1 = obj5;
                fdue fdueVar22 = this.g;
                dneq dneqVar2 = this.f;
                dnce dnceVar22 = this.h;
                fdtm fdtmVar2 = new fdtm(r0, new dnel(fdueVar22, dneqVar2, dnceVar22, null));
                fdjx fdjxVar2 = dneqVar2.b;
                fdpy.d(fdtmVar2, fdjxVar2);
                fdpy.d(new fdtm(r1, new dnem(fdueVar22, dneqVar2, dnceVar22, null)), fdjxVar2);
                return fctx.a;
            }
            return fcylVar;
        }
        fctl.b(obj);
        objC = obj;
        fcto fctoVar = (fcto) objC;
        fdpl fdplVar = (fdpl) fctoVar.a;
        obj2 = (fduj) fctoVar.b;
        fduj fdujVar2 = (fduj) fctoVar.c;
        fdue fdueVar3 = this.g;
        dneq dneqVar3 = this.f;
        this.a = obj2;
        this.b = fdujVar2;
        this.c = fdueVar3;
        dnfa dnfaVar = dneqVar3.f;
        this.d = dnfaVar;
        this.e = 2;
        objA = fdqb.a(fdplVar, new ArrayList(), this);
        if (objA != fcylVar) {
            fdujVar = fdujVar2;
            obj3 = dnfaVar;
            fdueVar = fdueVar3;
            Object obj62 = obj2;
            Instant instantA2 = this.f.d.a();
            instantA2.getClass();
            dnce dnceVar3 = this.h;
            this.a = obj62;
            this.b = fdujVar;
            this.c = fdueVar;
            this.d = null;
            this.e = 3;
            objF = dnfa.f((dnfa) obj3, (Iterable) objA, instantA2, dnceVar3, 0, this, 8);
            if (objF != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new dnen(this.f, this.g, this.h, fcxyVar);
    }
}
