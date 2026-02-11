package defpackage;

import j$.util.Optional;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class awpk extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    Object e;
    boolean f;
    int g;
    final /* synthetic */ awpo h;
    final /* synthetic */ boolean i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awpk(awpo awpoVar, boolean z, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.h = awpoVar;
        this.i = z;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((awpk) c((fdjx) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Duplicate block (B:19:0x009d) to fix multi-entry loop: BACK_EDGE: B:19:0x009d -> B:20:0x00a0 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:23:0x00a0 */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a0, code lost:
    
        r10 = defpackage.fcvq.a;
        r5 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x002b, code lost:
    
        if (r10 != r0) goto L9;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00ae A[RETURN] */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0097 -> B:18:0x0099). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Object obj2;
        boolean z;
        LinkedHashMap linkedHashMap;
        Iterator it;
        fcyl fcylVar = fcyl.a;
        int i = this.g;
        if (i == 0) {
            fctl.b(obj);
            awpo awpoVar = this.h;
            this.g = 1;
            obj = awpoVar.g.e(this);
        } else if (i != 1) {
            z = this.f;
            ?? r2 = this.e;
            ?? r3 = this.d;
            ?? r4 = this.c;
            ?? r5 = this.b;
            obj2 = this.a;
            fctl.b(obj);
            axcm axcmVar = r2;
            linkedHashMap = r3;
            it = r4;
            Object obj3 = (Set) obj;
            axcm axcmVarB = axcmVar;
            fcti fctiVar = new fcti(axcmVarB, obj3);
            linkedHashMap.put(fctiVar.a, fctiVar.b);
            linkedHashMap = r5;
            it = it;
            if (!it.hasNext()) {
                awxn awxnVar = (awxn) it.next();
                awpo awpoVar2 = (awpo) obj2;
                awyv awyvVarA = awpoVar2.h.a(awxnVar);
                Optional optionalC = awyvVarA.c();
                optionalC.getClass();
                String str = (String) fdct.b(optionalC);
                axcmVarB = awxnVar.b();
                if (awyvVarA.f() && str != null) {
                    axcm axcmVarB2 = awxnVar.b();
                    this.a = obj2;
                    this.b = linkedHashMap;
                    this.c = it;
                    this.d = linkedHashMap;
                    this.e = axcmVarB;
                    this.f = z;
                    this.g = 2;
                    obj = awpoVar2.i(axcmVarB2, str, z, this);
                    if (obj != fcylVar) {
                        r5 = linkedHashMap;
                        axcmVar = axcmVarB;
                        linkedHashMap = linkedHashMap;
                        it = it;
                        Object obj32 = (Set) obj;
                        axcm axcmVarB3 = axcmVar;
                        fcti fctiVar2 = new fcti(axcmVarB3, obj32);
                        linkedHashMap.put(fctiVar2.a, fctiVar2.b);
                        linkedHashMap = r5;
                        it = it;
                        if (!it.hasNext()) {
                        }
                    }
                    return fcylVar;
                }
                obj32 = fcvq.a;
                r5 = linkedHashMap;
                fcti fctiVar22 = new fcti(axcmVarB3, obj32);
                linkedHashMap.put(fctiVar22.a, fctiVar22.b);
                linkedHashMap = r5;
                it = it;
                if (!it.hasNext()) {
                    return linkedHashMap;
                }
            }
        } else {
            fctl.b(obj);
        }
        awpo awpoVar3 = this.h;
        boolean z2 = this.i;
        Iterable iterable = (Iterable) obj;
        obj2 = awpoVar3;
        z = z2;
        linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(iterable, 10)), 16));
        it = iterable.iterator();
        if (!it.hasNext()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        return new awpk(this.h, this.i, fcxyVar);
    }
}
