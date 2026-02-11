package defpackage;

import j$.time.Instant;
import java.util.ArrayList;
import java.util.List;

/* compiled from: PG */
/* loaded from: classes4.dex */
final class dnek extends fcyz implements fdat {
    Object a;
    Object b;
    int c;
    final /* synthetic */ dneq d;
    final /* synthetic */ dnce e;
    private /* synthetic */ Object f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dnek(dneq dneqVar, dnce dnceVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.d = dneqVar;
        this.e = dnceVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((dnek) c((fdpm) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00e0, code lost:
    
        if (r0.a(r4, r13) != r7) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00ca  */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v15, types: [fduj] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v20, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v23 */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        fdpm fdpmVar;
        Object objC;
        Object objA;
        fdpm fdpmVar2;
        fduj fdujVar;
        Object objF;
        fdpm fdpmVar3;
        Object obj2;
        ?? r0;
        fdpm fdpmVar4;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            fdpmVar = (fdpm) this.f;
            fdkf fdkfVarA = this.d.a();
            this.f = fdpmVar;
            this.c = 1;
            objC = fdkfVarA.c(this);
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i == 1) {
            fdpmVar = (fdpm) this.f;
            fctl.b(obj);
            objC = obj;
        } else {
            if (i == 2) {
                ?? r02 = this.a;
                fdpm fdpmVar5 = (fdpm) this.f;
                fctl.b(obj);
                fdujVar = r02;
                fdpmVar2 = fdpmVar5;
                objA = obj;
                List list = (List) objA;
                ((ekrd) dneq.a.f().h("com/google/android/libraries/compose/core/data/usage/EntityUsageProcessor$observeFrecency$1$1", "invokeSuspend", 54, "EntityUsageProcessor.kt")).r("Number of past usages: %x", list.size());
                dneq dneqVar = this.d;
                Instant instantA = dneqVar.d.a();
                instantA.getClass();
                dnce dnceVar = this.e;
                this.f = fdpmVar2;
                this.a = fdujVar;
                this.b = fdpmVar2;
                this.c = 3;
                objF = dnfa.f(dneqVar.f, list, instantA, dnceVar, 0, this, 8);
                if (objF != fcylVar) {
                    fdpmVar3 = fdpmVar2;
                    obj2 = fdujVar;
                    this.f = fdpmVar3;
                    this.a = obj2;
                    this.b = null;
                    this.c = 4;
                    if (fdpmVar2.fO(objF, this) != fcylVar) {
                    }
                }
                return fcylVar;
            }
            if (i == 3) {
                ?? r03 = this.b;
                obj2 = this.a;
                fdpmVar3 = (fdpm) this.f;
                fctl.b(obj);
                fdpmVar2 = r03;
                objF = obj;
                this.f = fdpmVar3;
                this.a = obj2;
                this.b = null;
                this.c = 4;
                if (fdpmVar2.fO(objF, this) != fcylVar) {
                    r0 = obj2;
                    fdpmVar4 = fdpmVar3;
                    dnej dnejVar = new dnej(fdpmVar4, this.d, this.e);
                    this.f = null;
                    this.a = null;
                    this.c = 5;
                }
                return fcylVar;
            }
            if (i != 4) {
                fctl.b(obj);
                throw new fcta();
            }
            Object obj3 = this.a;
            fdpmVar4 = (fdpm) this.f;
            fctl.b(obj);
            r0 = obj3;
            dnej dnejVar2 = new dnej(fdpmVar4, this.d, this.e);
            this.f = null;
            this.a = null;
            this.c = 5;
        }
        fcti fctiVar = (fcti) objC;
        fdpl fdplVar = (fdpl) fctiVar.a;
        fduj fdujVar2 = (fduj) fctiVar.b;
        this.f = fdpmVar;
        this.a = fdujVar2;
        this.c = 2;
        objA = fdqb.a(fdplVar, new ArrayList(), this);
        if (objA != fcylVar) {
            fdpmVar2 = fdpmVar;
            fdujVar = fdujVar2;
            List list2 = (List) objA;
            ((ekrd) dneq.a.f().h("com/google/android/libraries/compose/core/data/usage/EntityUsageProcessor$observeFrecency$1$1", "invokeSuspend", 54, "EntityUsageProcessor.kt")).r("Number of past usages: %x", list2.size());
            dneq dneqVar2 = this.d;
            Instant instantA2 = dneqVar2.d.a();
            instantA2.getClass();
            dnce dnceVar2 = this.e;
            this.f = fdpmVar2;
            this.a = fdujVar;
            this.b = fdpmVar2;
            this.c = 3;
            objF = dnfa.f(dneqVar2.f, list2, instantA2, dnceVar2, 0, this, 8);
            if (objF != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        dnek dnekVar = new dnek(this.d, this.e, fcxyVar);
        dnekVar.f = obj;
        return dnekVar;
    }
}
