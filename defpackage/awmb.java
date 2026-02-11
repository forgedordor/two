package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes6.dex */
final class awmb extends fcyz implements fdat {
    Object a;
    Object b;
    Object c;
    Object d;
    int e;
    /* synthetic */ Object f;
    final /* synthetic */ List g;
    final /* synthetic */ awmk h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public awmb(List list, awmk awmkVar, fcxy fcxyVar) {
        super(2, fcxyVar);
        this.g = list;
        this.h = awmkVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdat
    public final /* bridge */ /* synthetic */ Object a(Object obj, Object obj2) {
        return ((awmb) c((Set) obj, (fcxy) obj2)).b(fctx.a);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x008a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0062  */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x007c -> B:11:0x007d). Please report as a decompilation issue!!! */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Iterator it;
        awmk awmkVar;
        LinkedHashMap linkedHashMap;
        fcyl fcylVar = fcyl.a;
        if (this.e != 0) {
            Object next = this.d;
            ?? r2 = this.c;
            ?? r3 = this.b;
            ?? r4 = this.a;
            awmkVar = (awmk) this.f;
            fctl.b(obj);
            LinkedHashMap linkedHashMap2 = r2;
            Iterator it2 = r3;
            linkedHashMap2.put(next, new awmq((awmp) obj));
            linkedHashMap = r4;
            it = it2;
            if (it.hasNext()) {
                next = it.next();
                this.f = awmkVar;
                this.a = linkedHashMap;
                this.b = it;
                this.c = linkedHashMap;
                this.d = next;
                this.e = 1;
                obj = awmkVar.i((awpx) next, this);
                if (obj == fcylVar) {
                    return fcylVar;
                }
                r4 = linkedHashMap;
                linkedHashMap2 = linkedHashMap;
                it2 = it;
                linkedHashMap2.put(next, new awmq((awmp) obj));
                linkedHashMap = r4;
                it = it2;
                if (it.hasNext()) {
                    return linkedHashMap;
                }
            }
        } else {
            fctl.b(obj);
            Set set = (Set) this.f;
            ekrw ekrwVarE = awmk.a.e();
            ekrwVarE.X(eksq.a, "BugleCME");
            ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/shared/core/group/CachingGroupManager$getGroupsFromLegacyGroupsCache$2$1", "invokeSuspend", 327, "CachingGroupManager.kt")).t("Cache miss looking up groups %s from legacyGroupsCache.", this.g);
            awmk awmkVar2 = this.h;
            LinkedHashMap linkedHashMap3 = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(set, 10)), 16));
            it = set.iterator();
            awmkVar = awmkVar2;
            linkedHashMap = linkedHashMap3;
            if (it.hasNext()) {
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fcyt
    public final fcxy c(Object obj, fcxy fcxyVar) {
        awmb awmbVar = new awmb(this.g, this.h, fcxyVar);
        awmbVar.f = obj;
        return awmbVar;
    }
}
