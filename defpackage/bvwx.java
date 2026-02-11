package defpackage;

import j$.util.function.Function$CC;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvwx extends fcyz implements fdap {
    Object a;
    Object b;
    int c;
    final /* synthetic */ bvwz d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bvwx(bvwz bvwzVar, fcxy fcxyVar) {
        super(1, fcxyVar);
        this.d = bvwzVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r1v20, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r1v21, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v6, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00e6, code lost:
    
        if (r12.d(r11) == r0) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00dd  */
    @Override // defpackage.fcyt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Object obj) throws Throwable {
        Map map;
        bvwz bvwzVar;
        Map map2;
        Map map3;
        Map map4;
        bvwz bvwzVar2;
        Set setKeySet;
        Set setKeySet2;
        fcyl fcylVar = fcyl.a;
        int i = this.c;
        if (i == 0) {
            fctl.b(obj);
            this.c = 1;
            bvzt bvztVarA = bvzw.a("IdentityKeyContactSync#getMessagesDatabaseKeys");
            bvztVarA.s();
            bvztVarA.c(new Function() { // from class: bvwm
                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                /* renamed from: andThen */
                public final /* synthetic */ Function mo536andThen(Function function) {
                    return Function$CC.$default$andThen(this, function);
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    bvzv bvzvVar = (bvzv) obj2;
                    bvzvVar.b();
                    return bvzvVar;
                }

                /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
                public final /* synthetic */ Function compose(Function function) {
                    return Function$CC.$default$compose(this, function);
                }
            });
            ekgb<bvxg> ekgbVarZ = bvztVarA.b().z();
            ekgbVarZ.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap(fddu.f(fcwa.a(fcva.p(ekgbVarZ, 10)), 16));
            for (bvxg bvxgVar : ekgbVarZ) {
                String strG = bvxgVar.g();
                strG.getClass();
                String strF = bvxgVar.f();
                strF.getClass();
                bwaa bwaaVar = new bwaa(strG, strF, "google_messages_v1");
                byte[] bArrH = bvxgVar.h();
                bArrH.getClass();
                fcti fctiVar = new fcti(bwaaVar, bArrH);
                linkedHashMap.put(fctiVar.a, fctiVar.b);
            }
            if (linkedHashMap != fcylVar) {
                obj = linkedHashMap;
            }
            return fcylVar;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    fctl.b(obj);
                    if (i == 4) {
                        bvwz bvwzVar3 = this.d;
                        this.c = 5;
                    }
                    return fctx.a;
                }
                Object obj2 = this.b;
                Object obj3 = this.a;
                fctl.b(obj);
                map4 = obj2;
                map3 = obj3;
                bvwzVar2 = this.d;
                setKeySet = map4.keySet();
                setKeySet2 = map3.keySet();
                this.a = null;
                this.b = null;
                this.c = 4;
                if (bvwzVar2.a.a(setKeySet, setKeySet2, this) != fcylVar) {
                }
                return fcylVar;
            }
            Object obj4 = this.a;
            fctl.b(obj);
            map = obj4;
            bvwzVar = this.d;
            map2 = (Map) obj;
            this.a = map;
            this.b = map2;
            this.c = 3;
            if (bvwzVar.a.f(map2, map, this) != fcylVar) {
                map3 = map;
                map4 = map2;
                bvwzVar2 = this.d;
                setKeySet = map4.keySet();
                setKeySet2 = map3.keySet();
                this.a = null;
                this.b = null;
                this.c = 4;
                if (bvwzVar2.a.a(setKeySet, setKeySet2, this) != fcylVar) {
                }
            }
            return fcylVar;
        }
        fctl.b(obj);
        bvwz bvwzVar4 = this.d;
        Map map5 = (Map) obj;
        this.a = map5;
        this.c = 2;
        Object objE = bvwzVar4.a.e(this);
        if (objE != fcylVar) {
            map = map5;
            obj = objE;
            bvwzVar = this.d;
            map2 = (Map) obj;
            this.a = map;
            this.b = map2;
            this.c = 3;
            if (bvwzVar.a.f(map2, map, this) != fcylVar) {
            }
        }
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // defpackage.fdap
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return new bvwx(this.d, (fcxy) obj).b(fctx.a);
    }
}
