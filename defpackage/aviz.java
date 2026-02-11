package defpackage;

import android.net.Uri;
import android.provider.ContactsContract;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class aviz {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final egsn f(pzy pzyVar, String str) {
        egsj egsjVarN = egsn.n(avjc.class);
        pza pzaVar = pza.a;
        Object objE = avbs.g.e();
        objE.getClass();
        egsjVarN.i(pzaVar, new egsa(((Number) objE).longValue(), TimeUnit.MILLISECONDS));
        egsjVarN.g(new egsb(str == null ? "CONTACTS_CHANGE_OBSERVER" : str, pzyVar));
        if (str != null) {
            egsjVarN.f(fcwm.b("CONTACTS_CHANGE_OBSERVER"));
        }
        pzh pzhVar = new pzh();
        Uri uri = ContactsContract.CommonDataKinds.Phone.CONTENT_URI;
        uri.getClass();
        pzhVar.b(uri, false);
        egsjVarN.d(pzhVar.a());
        return egsjVarN.h();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v8, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v9, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        if (r8 != r1) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0088, code lost:
    
        if (defpackage.fdxs.c(r7, r0) == r1) goto L31;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(egsh egshVar, fcxy fcxyVar) throws Throwable {
        aviu aviuVar;
        egsh egshVar2;
        egsh egshVar3;
        Iterator it;
        if (fcxyVar instanceof aviu) {
            aviuVar = (aviu) fcxyVar;
            int i = aviuVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                aviuVar.e = i - Integer.MIN_VALUE;
            } else {
                aviuVar = new aviu(this, fcxyVar);
            }
        }
        Object objE = aviuVar.c;
        Object obj = fcyl.a;
        int i2 = aviuVar.e;
        if (i2 == 0) {
            fctl.b(objE);
            aviuVar.a = egshVar;
            aviuVar.e = 1;
            objE = e(egshVar, aviuVar);
            egshVar2 = egshVar;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objE);
                    return fctx.a;
                }
                Object obj2 = aviuVar.b;
                Object obj3 = aviuVar.a;
                fctl.b(objE);
                egshVar3 = obj3;
                it = obj2;
                while (true) {
                    if (it.hasNext()) {
                        ListenableFuture listenableFutureA = egshVar3.a("CONTACTS_CHANGE_OBSERVER");
                        aviuVar.a = null;
                        aviuVar.b = null;
                        aviuVar.e = 3;
                    } else {
                        ListenableFuture listenableFutureB = egshVar3.b(((qbp) it.next()).a);
                        aviuVar.a = egshVar3;
                        aviuVar.b = it;
                        aviuVar.e = 2;
                        if (fdxs.c(listenableFutureB, aviuVar) == obj) {
                            break;
                        }
                    }
                }
                return obj;
            }
            Object obj4 = aviuVar.a;
            fctl.b(objE);
            egshVar2 = obj4;
        }
        egshVar3 = egshVar2;
        it = ((List) objE).iterator();
        while (true) {
            if (it.hasNext()) {
            }
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(cmfo cmfoVar, fcxy fcxyVar) throws Throwable {
        aviv avivVar;
        if (fcxyVar instanceof aviv) {
            avivVar = (aviv) fcxyVar;
            int i = avivVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                avivVar.c = i - Integer.MIN_VALUE;
            } else {
                avivVar = new aviv(this, fcxyVar);
            }
        }
        Object objC = avivVar.a;
        Object obj = fcyl.a;
        int i2 = avivVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            avivVar.c = 1;
            objC = cmfoVar.c(avivVar);
            if (objC == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        evvp evvpVar = ((avde) objC).e;
        if (evvpVar == null) {
            evvpVar = evvp.a;
        }
        return a.u(evxc.a(evvpVar), "CONTACTS_CHANGE_OBSERVER-");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v4, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x006c, code lost:
    
        if (r9 != r1) goto L26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(egsh egshVar, cmfo cmfoVar, fcxy fcxyVar) throws Throwable {
        aviw aviwVar;
        egsn egsnVarF;
        pzy pzyVar;
        egsh egshVar2;
        egsh egshVar3;
        if (fcxyVar instanceof aviw) {
            aviwVar = (aviw) fcxyVar;
            int i = aviwVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aviwVar.d = i - Integer.MIN_VALUE;
            } else {
                aviwVar = new aviw(this, fcxyVar);
            }
        }
        Object objB = aviwVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = aviwVar.d;
        if (i2 == 0) {
            fctl.b(objB);
            if (cmfoVar != null) {
                aviz avizVar = avjc.a;
                pzy pzyVar2 = pzy.b;
                aviwVar.e = pzyVar2;
                aviwVar.a = egshVar;
                aviwVar.d = 1;
                objB = avizVar.b(cmfoVar, aviwVar);
                if (objB != fcylVar) {
                    pzyVar = pzyVar2;
                    egshVar3 = egshVar;
                }
                return fcylVar;
            }
            egsnVarF = f(pzy.d, null);
            egshVar2 = egshVar;
            ListenableFuture listenableFutureC = egshVar2.c(egsnVarF);
            aviwVar.e = null;
            aviwVar.a = null;
            aviwVar.d = 2;
            objB = fdxs.c(listenableFutureC, aviwVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objB);
                objB.getClass();
                return objB;
            }
            Object obj = aviwVar.a;
            pzyVar = aviwVar.e;
            fctl.b(objB);
            egshVar3 = obj;
        }
        egsnVarF = f(pzyVar, (String) objB);
        egshVar2 = egshVar3;
        ListenableFuture listenableFutureC2 = egshVar2.c(egsnVarF);
        aviwVar.e = null;
        aviwVar.a = null;
        aviwVar.d = 2;
        objB = fdxs.c(listenableFutureC2, aviwVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r6v2, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r7v2, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
    
        if (r8 != r1) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(egsh egshVar, cmfo cmfoVar, fcxy fcxyVar) throws Throwable {
        avix avixVar;
        cmfo cmfoVar2;
        egsh egshVar2;
        if (fcxyVar instanceof avix) {
            avixVar = (avix) fcxyVar;
            int i = avixVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                avixVar.e = i - Integer.MIN_VALUE;
            } else {
                avixVar = new avix(this, fcxyVar);
            }
        }
        Object objE = avixVar.c;
        Object obj = fcyl.a;
        int i2 = avixVar.e;
        if (i2 == 0) {
            fctl.b(objE);
            avixVar.a = egshVar;
            avixVar.b = cmfoVar;
            avixVar.e = 1;
            objE = e(egshVar, avixVar);
            egshVar2 = egshVar;
            cmfoVar2 = cmfoVar;
            if (objE != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objE);
            return (UUID) objE;
        }
        Object obj2 = avixVar.b;
        Object obj3 = avixVar.a;
        fctl.b(objE);
        egshVar2 = obj3;
        cmfoVar2 = obj2;
        if (!((List) objE).isEmpty()) {
            return null;
        }
        avixVar.a = null;
        avixVar.b = null;
        avixVar.e = 2;
        objE = c(egshVar2, cmfoVar2, avixVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r7v4, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0060, code lost:
    
        if (r8 != r1) goto L22;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(egsh egshVar, fcxy fcxyVar) throws Throwable {
        aviy aviyVar;
        egsh egshVar2;
        List list;
        if (fcxyVar instanceof aviy) {
            aviyVar = (aviy) fcxyVar;
            int i = aviyVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                aviyVar.d = i - Integer.MIN_VALUE;
            } else {
                aviyVar = new aviy(this, fcxyVar);
            }
        }
        Object objC = aviyVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = aviyVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureE = egshVar.e("CONTACTS_CHANGE_OBSERVER");
            aviyVar.a = egshVar;
            aviyVar.d = 1;
            objC = fdxs.c(listenableFutureE, aviyVar);
            egshVar2 = egshVar;
            if (objC != fcylVar) {
            }
            return fcylVar;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
            list = (List) objC;
            list.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                qbo qboVar = ((qbp) obj).b;
                if (qboVar == qbo.a || qboVar == qbo.b) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        Object obj2 = aviyVar.a;
        fctl.b(objC);
        egshVar2 = obj2;
        list = (List) objC;
        if (list.isEmpty()) {
            ListenableFuture listenableFutureF = egshVar2.f("CONTACTS_CHANGE_OBSERVER");
            aviyVar.a = null;
            aviyVar.d = 2;
            objC = fdxs.c(listenableFutureF, aviyVar);
        }
        list.getClass();
        ArrayList arrayList2 = new ArrayList();
        while (r8.hasNext()) {
        }
        return arrayList2;
    }
}
