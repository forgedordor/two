package defpackage;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;

/* compiled from: PG */
/* loaded from: classes3.dex */
public final class csrl implements csrc {
    public static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/util/spam/tachyon/TachyonSpamGrpcProxyImpl");
    public final Context b;
    private final fcyh c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public csrl(Context context, fcyh fcyhVar) {
        context.getClass();
        fcyhVar.getClass();
        this.b = context;
        this.c = fcyhVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.csrc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(eyjy eyjyVar, ezso ezsoVar, fcxy fcxyVar) throws Throwable {
        csrd csrdVar;
        if (fcxyVar instanceof csrd) {
            csrdVar = (csrd) fcxyVar;
            int i = csrdVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csrdVar.c = i - Integer.MIN_VALUE;
            } else {
                csrdVar = new csrd(this, fcxyVar);
            }
        }
        Object objC = csrdVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csrdVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            fbnd fbndVar = eyjyVar.a;
            fbrk fbrkVarA = eyjz.a;
            if (fbrkVarA == null) {
                synchronized (eyjz.class) {
                    fbrkVarA = eyjz.a;
                    if (fbrkVarA == null) {
                        fbrh fbrhVarA = fbrk.a();
                        fbrhVarA.c = fbrj.UNARY;
                        fbrhVarA.d = fbrk.c("google.internal.communications.instantmessaging.v1.Abuse", "AddSpamSignalV2");
                        fbrhVarA.b();
                        ezso ezsoVar2 = ezso.a;
                        evrr evrrVar = fcrj.a;
                        fbrhVarA.a = new fcrh(ezsoVar2);
                        fbrhVarA.b = new fcrh(ezsq.a);
                        fbrkVarA = fbrhVarA.a();
                        eyjz.a = fbrkVarA;
                    }
                }
            }
            ListenableFuture listenableFutureA = fcrw.a(fbndVar.a(fbrkVarA, eyjyVar.b), ezsoVar);
            csrdVar.c = 1;
            objC = fdxs.c(listenableFutureA, csrdVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.csrc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(Map map, String str, fcxy fcxyVar) throws Throwable {
        csre csreVar;
        if (fcxyVar instanceof csre) {
            csreVar = (csre) fcxyVar;
            int i = csreVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csreVar.c = i - Integer.MIN_VALUE;
            } else {
                csreVar = new csre(this, fcxyVar);
            }
        }
        Object objA = csreVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csreVar.c;
        if (i2 == 0) {
            fctl.b(objA);
            csreVar.c = 1;
            objA = fdin.a(eicg.a(this.c), new csrf(null, this, str, map), csreVar);
            if (objA == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objA);
        }
        String str2 = (String) objA;
        if (str2 == null || str2.length() == 0) {
            throw new IllegalStateException("DroidGuard result is null or empty");
        }
        return str2;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.csrc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(eyjy eyjyVar, eztc eztcVar, fcxy fcxyVar) throws Throwable {
        csri csriVar;
        if (fcxyVar instanceof csri) {
            csriVar = (csri) fcxyVar;
            int i = csriVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csriVar.c = i - Integer.MIN_VALUE;
            } else {
                csriVar = new csri(this, fcxyVar);
            }
        }
        Object objC = csriVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csriVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            fbnd fbndVar = eyjyVar.a;
            fbrk fbrkVarA = eyjz.d;
            if (fbrkVarA == null) {
                synchronized (eyjz.class) {
                    fbrkVarA = eyjz.d;
                    if (fbrkVarA == null) {
                        fbrh fbrhVarA = fbrk.a();
                        fbrhVarA.c = fbrj.UNARY;
                        fbrhVarA.d = fbrk.c("google.internal.communications.instantmessaging.v1.Abuse", "GetFuzzyMatchingTemplates");
                        fbrhVarA.b();
                        eztc eztcVar2 = eztc.a;
                        evrr evrrVar = fcrj.a;
                        fbrhVarA.a = new fcrh(eztcVar2);
                        fbrhVarA.b = new fcrh(ezte.a);
                        fbrkVarA = fbrhVarA.a();
                        eyjz.d = fbrkVarA;
                    }
                }
            }
            ListenableFuture listenableFutureA = fcrw.a(fbndVar.a(fbrkVarA, eyjyVar.b), eztcVar);
            csriVar.c = 1;
            objC = fdxs.c(listenableFutureA, csriVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.csrc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(eyjy eyjyVar, eztg eztgVar, fcxy fcxyVar) throws Throwable {
        csrj csrjVar;
        if (fcxyVar instanceof csrj) {
            csrjVar = (csrj) fcxyVar;
            int i = csrjVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csrjVar.c = i - Integer.MIN_VALUE;
            } else {
                csrjVar = new csrj(this, fcxyVar);
            }
        }
        Object objC = csrjVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csrjVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            fbnd fbndVar = eyjyVar.a;
            fbrk fbrkVarA = eyjz.b;
            if (fbrkVarA == null) {
                synchronized (eyjz.class) {
                    fbrkVarA = eyjz.b;
                    if (fbrkVarA == null) {
                        fbrh fbrhVarA = fbrk.a();
                        fbrhVarA.c = fbrj.UNARY;
                        fbrhVarA.d = fbrk.c("google.internal.communications.instantmessaging.v1.Abuse", "GetSpamState");
                        fbrhVarA.b();
                        eztg eztgVar2 = eztg.a;
                        evrr evrrVar = fcrj.a;
                        fbrhVarA.a = new fcrh(eztgVar2);
                        fbrhVarA.b = new fcrh(ezti.a);
                        fbrkVarA = fbrhVarA.a();
                        eyjz.b = fbrkVarA;
                    }
                }
            }
            ListenableFuture listenableFutureA = fcrw.a(fbndVar.a(fbrkVarA, eyjyVar.b), eztgVar);
            csrjVar.c = 1;
            objC = fdxs.c(listenableFutureA, csrjVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.csrc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(eyjy eyjyVar, eztk eztkVar, fcxy fcxyVar) throws Throwable {
        csrk csrkVar;
        if (fcxyVar instanceof csrk) {
            csrkVar = (csrk) fcxyVar;
            int i = csrkVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                csrkVar.c = i - Integer.MIN_VALUE;
            } else {
                csrkVar = new csrk(this, fcxyVar);
            }
        }
        Object objC = csrkVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = csrkVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            fbnd fbndVar = eyjyVar.a;
            fbrk fbrkVarA = eyjz.c;
            if (fbrkVarA == null) {
                synchronized (eyjz.class) {
                    fbrkVarA = eyjz.c;
                    if (fbrkVarA == null) {
                        fbrh fbrhVarA = fbrk.a();
                        fbrhVarA.c = fbrj.UNARY;
                        fbrhVarA.d = fbrk.c("google.internal.communications.instantmessaging.v1.Abuse", "GetURLState");
                        fbrhVarA.b();
                        eztk eztkVar2 = eztk.a;
                        evrr evrrVar = fcrj.a;
                        fbrhVarA.a = new fcrh(eztkVar2);
                        fbrhVarA.b = new fcrh(eztm.a);
                        fbrkVarA = fbrhVarA.a();
                        eyjz.c = fbrkVarA;
                    }
                }
            }
            ListenableFuture listenableFutureA = fcrw.a(fbndVar.a(fbrkVarA, eyjyVar.b), eztkVar);
            csrkVar.c = 1;
            objC = fdxs.c(listenableFutureA, csrkVar);
            if (objC == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        objC.getClass();
        return objC;
    }
}
