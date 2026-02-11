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
public final class avkf {
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static final egsn f(pzy pzyVar, String str) {
        egsj egsjVarN = egsn.n(avki.class);
        pza pzaVar = pza.a;
        Object objE = avbs.g.e();
        objE.getClass();
        egsjVarN.i(pzaVar, new egsa(((Number) objE).longValue(), TimeUnit.MILLISECONDS));
        egsjVarN.g(new egsb(str == null ? "DELETED_CONTACTS_OBSERVER" : str, pzyVar));
        if (str != null) {
            egsjVarN.f(fcwm.b("DELETED_CONTACTS_OBSERVER"));
        }
        pzh pzhVar = new pzh();
        Uri uri = ContactsContract.DeletedContacts.CONTENT_URI;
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
        avka avkaVar;
        egsh egshVar2;
        egsh egshVar3;
        Iterator it;
        if (fcxyVar instanceof avka) {
            avkaVar = (avka) fcxyVar;
            int i = avkaVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                avkaVar.e = i - Integer.MIN_VALUE;
            } else {
                avkaVar = new avka(this, fcxyVar);
            }
        }
        Object objE = avkaVar.c;
        Object obj = fcyl.a;
        int i2 = avkaVar.e;
        if (i2 == 0) {
            fctl.b(objE);
            avkaVar.a = egshVar;
            avkaVar.e = 1;
            objE = e(egshVar, avkaVar);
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
                Object obj2 = avkaVar.b;
                Object obj3 = avkaVar.a;
                fctl.b(objE);
                egshVar3 = obj3;
                it = obj2;
                while (true) {
                    if (it.hasNext()) {
                        ListenableFuture listenableFutureA = egshVar3.a("DELETED_CONTACTS_OBSERVER");
                        avkaVar.a = null;
                        avkaVar.b = null;
                        avkaVar.e = 3;
                    } else {
                        ListenableFuture listenableFutureB = egshVar3.b(((qbp) it.next()).a);
                        avkaVar.a = egshVar3;
                        avkaVar.b = it;
                        avkaVar.e = 2;
                        if (fdxs.c(listenableFutureB, avkaVar) == obj) {
                            break;
                        }
                    }
                }
                return obj;
            }
            Object obj4 = avkaVar.a;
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
        avkb avkbVar;
        if (fcxyVar instanceof avkb) {
            avkbVar = (avkb) fcxyVar;
            int i = avkbVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                avkbVar.c = i - Integer.MIN_VALUE;
            } else {
                avkbVar = new avkb(this, fcxyVar);
            }
        }
        Object objC = avkbVar.a;
        Object obj = fcyl.a;
        int i2 = avkbVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            avkbVar.c = 1;
            objC = cmfoVar.c(avkbVar);
            if (objC == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        evvp evvpVar = ((avde) objC).f;
        if (evvpVar == null) {
            evvpVar = evvp.a;
        }
        return a.u(evxc.a(evvpVar), "DELETED_CONTACTS_OBSERVER-");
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
        avkc avkcVar;
        egsn egsnVarF;
        pzy pzyVar;
        egsh egshVar2;
        egsh egshVar3;
        if (fcxyVar instanceof avkc) {
            avkcVar = (avkc) fcxyVar;
            int i = avkcVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                avkcVar.d = i - Integer.MIN_VALUE;
            } else {
                avkcVar = new avkc(this, fcxyVar);
            }
        }
        Object objB = avkcVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = avkcVar.d;
        if (i2 == 0) {
            fctl.b(objB);
            if (cmfoVar != null) {
                avkf avkfVar = avki.a;
                pzy pzyVar2 = pzy.b;
                avkcVar.e = pzyVar2;
                avkcVar.a = egshVar;
                avkcVar.d = 1;
                objB = avkfVar.b(cmfoVar, avkcVar);
                if (objB != fcylVar) {
                    pzyVar = pzyVar2;
                    egshVar3 = egshVar;
                }
                return fcylVar;
            }
            egsnVarF = f(pzy.d, null);
            egshVar2 = egshVar;
            ListenableFuture listenableFutureC = egshVar2.c(egsnVarF);
            avkcVar.e = null;
            avkcVar.a = null;
            avkcVar.d = 2;
            objB = fdxs.c(listenableFutureC, avkcVar);
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objB);
                objB.getClass();
                return objB;
            }
            Object obj = avkcVar.a;
            pzyVar = avkcVar.e;
            fctl.b(objB);
            egshVar3 = obj;
        }
        egsnVarF = f(pzyVar, (String) objB);
        egshVar2 = egshVar3;
        ListenableFuture listenableFutureC2 = egshVar2.c(egsnVarF);
        avkcVar.e = null;
        avkcVar.a = null;
        avkcVar.d = 2;
        objB = fdxs.c(listenableFutureC2, avkcVar);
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
        avkd avkdVar;
        cmfo cmfoVar2;
        egsh egshVar2;
        if (fcxyVar instanceof avkd) {
            avkdVar = (avkd) fcxyVar;
            int i = avkdVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                avkdVar.e = i - Integer.MIN_VALUE;
            } else {
                avkdVar = new avkd(this, fcxyVar);
            }
        }
        Object objE = avkdVar.c;
        Object obj = fcyl.a;
        int i2 = avkdVar.e;
        if (i2 == 0) {
            fctl.b(objE);
            avkdVar.a = egshVar;
            avkdVar.b = cmfoVar;
            avkdVar.e = 1;
            objE = e(egshVar, avkdVar);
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
        Object obj2 = avkdVar.b;
        Object obj3 = avkdVar.a;
        fctl.b(objE);
        egshVar2 = obj3;
        cmfoVar2 = obj2;
        if (!((List) objE).isEmpty()) {
            return null;
        }
        avkdVar.a = null;
        avkdVar.b = null;
        avkdVar.e = 2;
        objE = c(egshVar2, cmfoVar2, avkdVar);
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
        avke avkeVar;
        egsh egshVar2;
        List list;
        if (fcxyVar instanceof avke) {
            avkeVar = (avke) fcxyVar;
            int i = avkeVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                avkeVar.d = i - Integer.MIN_VALUE;
            } else {
                avkeVar = new avke(this, fcxyVar);
            }
        }
        Object objC = avkeVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = avkeVar.d;
        if (i2 == 0) {
            fctl.b(objC);
            ListenableFuture listenableFutureE = egshVar.e("DELETED_CONTACTS_OBSERVER");
            avkeVar.a = egshVar;
            avkeVar.d = 1;
            objC = fdxs.c(listenableFutureE, avkeVar);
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
        Object obj2 = avkeVar.a;
        fctl.b(objC);
        egshVar2 = obj2;
        list = (List) objC;
        if (list.isEmpty()) {
            ListenableFuture listenableFutureF = egshVar2.f("DELETED_CONTACTS_OBSERVER");
            avkeVar.a = null;
            avkeVar.d = 2;
            objC = fdxs.c(listenableFutureF, avkeVar);
        }
        list.getClass();
        ArrayList arrayList2 = new ArrayList();
        while (r8.hasNext()) {
        }
        return arrayList2;
    }
}
