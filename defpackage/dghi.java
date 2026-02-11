package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes4.dex */
public final class dghi implements dghb {
    public static final ekrg a = ekrg.c("com/google/android/ims/provisioning/api/identitymapping/IdentityMappingProducerImpl");
    public final cqbm b;
    public final fcsu c;
    public final fcsu d;
    public final fcsu e;
    public final fcyh f;
    private final fcsu g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public dghi(cqbm cqbmVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcsu fcsuVar4, fcyh fcyhVar) {
        cqbmVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcsuVar4.getClass();
        fcyhVar.getClass();
        this.b = cqbmVar;
        this.g = fcsuVar;
        this.c = fcsuVar2;
        this.d = fcsuVar3;
        this.e = fcsuVar4;
        this.f = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r6v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v4, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005f, code lost:
    
        if (r11 != r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00bb, code lost:
    
        if (r11 != r1) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x00bb -> B:29:0x00bd). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:37:0x00ff -> B:38:0x0100). Please report as a decompilation issue!!! */
    @Override // defpackage.dghb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(fcxy fcxyVar) throws Throwable {
        dghe dgheVar;
        Iterator it;
        ArrayList arrayList;
        Iterator it2;
        Collection collection;
        if (fcxyVar instanceof dghe) {
            dgheVar = (dghe) fcxyVar;
            int i = dgheVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                dgheVar.f = i - Integer.MIN_VALUE;
            } else {
                dgheVar = new dghe(this, fcxyVar);
            }
        }
        Object objK = dgheVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = dgheVar.f;
        if (i2 == 0) {
            fctl.b(objK);
            cmlb cmlbVar = (cmlb) this.g.b();
            dgheVar.f = 1;
            objK = cmlbVar.k(dgheVar);
        } else if (i2 == 1) {
            fctl.b(objK);
        } else if (i2 == 2) {
            Object next = dgheVar.c;
            Object obj = dgheVar.b;
            Object obj2 = dgheVar.a;
            fctl.b(objK);
            Iterator it3 = obj;
            ArrayList arrayList2 = obj2;
            it = it3;
            arrayList = arrayList2;
            if (((Boolean) objK).booleanValue()) {
                arrayList2.add(next);
                it = it3;
                arrayList = arrayList2;
            }
            if (it.hasNext()) {
                ArrayList arrayList3 = new ArrayList(fcva.p(arrayList, 10));
                it2 = arrayList.iterator();
                collection = arrayList3;
                if (it2.hasNext()) {
                }
            } else {
                next = it.next();
                dgheVar.a = arrayList;
                dgheVar.b = it;
                dgheVar.c = next;
                dgheVar.f = 2;
                objK = fdin.a(eicg.a(this.f), new dghh(null, this, (cmmh) next), dgheVar);
                it3 = it;
                arrayList2 = arrayList;
            }
        } else {
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            collection = (Collection) dgheVar.c;
            Object obj3 = dgheVar.b;
            Object obj4 = dgheVar.a;
            fctl.b(objK);
            Iterator it4 = obj3;
            Collection collection2 = obj4;
            collection.add((dgha) objK);
            collection = collection2;
            it2 = it4;
            if (it2.hasNext()) {
                cmmh cmmhVar = (cmmh) it2.next();
                dgheVar.a = collection;
                dgheVar.b = it2;
                dgheVar.c = collection;
                dgheVar.f = 3;
                objK = fdin.a(eicg.a(this.f), new dghd(null, this, cmmhVar), dgheVar);
                if (objK != fcylVar) {
                    collection2 = collection;
                    it4 = it2;
                    collection.add((dgha) objK);
                    collection = collection2;
                    it2 = it4;
                    if (it2.hasNext()) {
                        return fcva.ao(fcva.ae(collection));
                    }
                }
                return fcylVar;
            }
        }
        Set set = (Set) objK;
        if (set.isEmpty()) {
            ekrw ekrwVarH = a.h();
            ekrwVarH.X(eksq.a, "IdentityMappingPopulator");
            ((ekrd) ekrwVarH.h("com/google/android/ims/provisioning/api/identitymapping/IdentityMappingProducerImpl", "getIdentityMappingInfos", 42, "IdentityMappingProducerImpl.kt")).q("No eligible SIMs found while populating identity map.");
            return fcvo.a;
        }
        ArrayList arrayList4 = new ArrayList();
        it = set.iterator();
        arrayList = arrayList4;
        if (it.hasNext()) {
        }
    }
}
