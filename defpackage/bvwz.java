package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* compiled from: PG */
/* loaded from: classes7.dex */
public final class bvwz {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/shared/datamodel/etouffee/identitykeycontactsync/IdentityKeyContactSync");
    public final bwaj a;
    private final cexn c;
    private final fcsu d;
    private final fcsu e;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public bvwz(bwaj bwajVar, cexn cexnVar, fcsu fcsuVar, fcsu fcsuVar2) {
        bwajVar.getClass();
        cexnVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        this.a = bwajVar;
        this.c = cexnVar;
        this.d = fcsuVar;
        this.e = fcsuVar2;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[]}, finally: {[THROW, INVOKE, MOVE_EXCEPTION, THROW, MOVE_EXCEPTION] complete} */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:34:0x001f */
    /* JADX DEBUG: Finally have unexpected throw blocks count: 2, expect 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v7, types: [fctx, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        bvwt bvwtVar;
        eieu eieuVarH;
        if (fcxyVar instanceof bvwt) {
            bvwtVar = (bvwt) fcxyVar;
            int i = bvwtVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvwtVar.c = i - Integer.MIN_VALUE;
            } else {
                bvwtVar = new bvwt(this, fcxyVar);
            }
        }
        Object obj = bvwtVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = bvwtVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                String strValueOf = String.valueOf((Object) str);
                if (!eicg.b(bvwtVar.u())) {
                    throw new IllegalStateException("TikTok trace may not live through suspension without TikTok provided CoroutineContext");
                }
                eieuVarH = eiiy.h("IdentityKeyContactSync#".concat(strValueOf));
                bvwtVar.d = eieuVarH;
                bvwtVar.c = 1;
                if (fdapVar.invoke(bvwtVar) == fcylVar) {
                    return fcylVar;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                eieuVarH = bvwtVar.d;
                fctl.b(obj);
            }
            fczl.a(eieuVarH, null);
            str = fctx.a;
            return str;
        } finally {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r4v4, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004f, code lost:
    
        if (r10 != r1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0086, code lost:
    
        if (r10 == r1) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a0, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0086 -> B:24:0x0089). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        bvwu bvwuVar;
        Iterator it;
        fcxe fcxeVar;
        fcxe fcxeVar2;
        if (fcxyVar instanceof bvwu) {
            bvwuVar = (bvwu) fcxyVar;
            int i = bvwuVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvwuVar.d = i - Integer.MIN_VALUE;
            } else {
                bvwuVar = new bvwu(this, fcxyVar);
            }
        }
        Object objJ = bvwuVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = bvwuVar.d;
        if (i2 == 0) {
            fctl.b(objJ);
            dghj dghjVar = (dghj) this.d.b();
            bvwuVar.d = 1;
            objJ = dghjVar.j(bvwuVar);
        } else if (i2 == 1) {
            fctl.b(objJ);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dggk dggkVar = bvwuVar.e;
            Object obj = bvwuVar.a;
            fcxeVar = bvwuVar.g;
            fcxeVar2 = bvwuVar.f;
            fctl.b(objJ);
            Iterator it2 = obj;
            byte[] bArr = (byte[]) objJ;
            bwab bwabVar = new bwab(dggkVar.a, "google_messages_v1");
            bArr.getClass();
            fcxeVar.put(bwabVar, bArr);
            it = it2;
            if (it.hasNext()) {
                return fcwa.b(fcxeVar2);
            }
            dggkVar = (dggk) it.next();
            eiju eijuVarH = this.c.a(dggkVar.a).h();
            bvwuVar.f = fcxeVar2;
            bvwuVar.g = fcxeVar;
            bvwuVar.a = it;
            bvwuVar.e = dggkVar;
            bvwuVar.d = 2;
            objJ = fdxs.c(eijuVarH, bvwuVar);
            it2 = it;
        }
        fcxe fcxeVar3 = new fcxe();
        it = ((Set) objJ).iterator();
        fcxeVar = fcxeVar3;
        fcxeVar2 = fcxeVar;
        if (it.hasNext()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, fdap fdapVar, fcxy fcxyVar) throws Throwable {
        bvwv bvwvVar;
        if (fcxyVar instanceof bvwv) {
            bvwvVar = (bvwv) fcxyVar;
            int i = bvwvVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvwvVar.c = i - Integer.MIN_VALUE;
            } else {
                bvwvVar = new bvwv(this, fcxyVar);
            }
        }
        Object obj = bvwvVar.a;
        Object obj2 = fcyl.a;
        int i2 = bvwvVar.c;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                fdap bvwwVar = new bvww(fdapVar, null);
                bvwvVar.c = 1;
                if (a(str, bvwwVar, bvwvVar) == obj2) {
                    return obj2;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(obj);
            }
        } catch (dcgc e) {
            ekrw ekrwVarJ = b.j();
            ekrwVarJ.X(eksq.a, "IdentityKeyContactSync");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/shared/datamodel/etouffee/identitykeycontactsync/IdentityKeyContactSync", "safeCall", 115, "IdentityKeyContactSync.kt")).q("API not supported");
        } catch (Exception e2) {
            ((ains) this.e.b()).c("Bugle.Etouffee.ContactKeyApiService.Failure.Count");
            ekrw ekrwVarJ2 = b.j();
            ekrwVarJ2.X(eksq.a, "IdentityKeyContactSync");
            ((ekrd) ((ekrd) ekrwVarJ2).g(e2).h("com/google/android/apps/messaging/shared/datamodel/etouffee/identitykeycontactsync/IdentityKeyContactSync", "safeCall", 118, "IdentityKeyContactSync.kt")).q("Exception in safeCall");
        }
        return fctx.a;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r2v9, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r4v5, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008d, code lost:
    
        if (r9.b(r4, r2, r0) != r1) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        bvwy bvwyVar;
        Map map;
        bwaj bwajVar;
        Map map2;
        Map map3;
        Map map4;
        if (fcxyVar instanceof bvwy) {
            bvwyVar = (bvwy) fcxyVar;
            int i = bvwyVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bvwyVar.e = i - Integer.MIN_VALUE;
            } else {
                bvwyVar = new bvwy(this, fcxyVar);
            }
        }
        Object objB = bvwyVar.c;
        Object obj = fcyl.a;
        int i2 = bvwyVar.e;
        if (i2 == 0) {
            fctl.b(objB);
            bvwyVar.e = 1;
            objB = b(bvwyVar);
            if (objB != obj) {
            }
            return obj;
        }
        if (i2 == 1) {
            fctl.b(objB);
        } else {
            if (i2 == 2) {
                Object obj2 = bvwyVar.a;
                fctl.b(objB);
                map = obj2;
                bwajVar = this.a;
                map2 = (Map) objB;
                bvwyVar.a = map;
                bvwyVar.b = map2;
                bvwyVar.e = 3;
                if (bwajVar.g(map, map2, bvwyVar) != obj) {
                    map3 = map;
                    map4 = map2;
                    bwaj bwajVar2 = this.a;
                    Set setKeySet = map3.keySet();
                    Set setKeySet2 = map4.keySet();
                    bvwyVar.a = null;
                    bvwyVar.b = null;
                    bvwyVar.e = 4;
                }
                return obj;
            }
            if (i2 != 3) {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objB);
                return fctx.a;
            }
            Object obj3 = bvwyVar.b;
            Object obj4 = bvwyVar.a;
            fctl.b(objB);
            map4 = obj3;
            map3 = obj4;
            bwaj bwajVar22 = this.a;
            Set setKeySet3 = map3.keySet();
            Set setKeySet22 = map4.keySet();
            bvwyVar.a = null;
            bvwyVar.b = null;
            bvwyVar.e = 4;
        }
        bwaj bwajVar3 = this.a;
        Map map5 = (Map) objB;
        bvwyVar.a = map5;
        bvwyVar.e = 2;
        Object objD = bwajVar3.d(bvwyVar);
        if (objD != obj) {
            map = map5;
            objB = objD;
            bwajVar = this.a;
            map2 = (Map) objB;
            bvwyVar.a = map;
            bvwyVar.b = map2;
            bvwyVar.e = 3;
            if (bwajVar.g(map, map2, bvwyVar) != obj) {
            }
        }
        return obj;
    }
}
