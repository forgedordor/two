package defpackage;

import android.content.Context;
import com.google.common.util.concurrent.ListenableFuture;
import j$.util.Optional;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* compiled from: PG */
/* loaded from: classes2.dex */
public final class agyw implements cgus {
    private static final ekrg b = ekrg.c("com/google/android/apps/messaging/penpal/transport/grpc/GeminiServiceImpl");
    public final fcsu a;
    private final cenj c;
    private final fcsu d;
    private final fcsu e;
    private final fcyh f;
    private final Context g;
    private final fcsu h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public agyw(cenj cenjVar, fcsu fcsuVar, fcsu fcsuVar2, fcsu fcsuVar3, fcyh fcyhVar, Context context, fcsu fcsuVar4) {
        cenjVar.getClass();
        fcsuVar.getClass();
        fcsuVar2.getClass();
        fcsuVar3.getClass();
        fcyhVar.getClass();
        context.getClass();
        fcsuVar4.getClass();
        this.c = cenjVar;
        this.d = fcsuVar;
        this.a = fcsuVar2;
        this.e = fcsuVar3;
        this.f = fcyhVar;
        this.g = context;
        this.h = fcsuVar4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0126, code lost:
    
        if (r12 == r1) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgus
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ezol ezolVar, fcxy fcxyVar) throws Throwable {
        agyl agylVar;
        eylw eylwVar;
        ezol ezolVar2;
        eylw eylwVar2;
        eylw eylwVar3;
        eyym eyymVar;
        ezol ezolVar3;
        if (fcxyVar instanceof agyl) {
            agylVar = (agyl) fcxyVar;
            int i = agylVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                agylVar.d = i - Integer.MIN_VALUE;
            } else {
                agylVar = new agyl(this, fcxyVar);
            }
        }
        Object objB = agylVar.b;
        Object obj = fcyl.a;
        int i2 = agylVar.d;
        if (i2 == 0) {
            fctl.b(objB);
            eyyl eyylVar = (eyyl) eyym.a.createBuilder();
            eyylVar.getClass();
            eylwVar = new eylw(eyylVar);
            agylVar.a = ezolVar;
            agylVar.e = eylwVar;
            agylVar.f = eylwVar;
            agylVar.g = eylwVar;
            agylVar.d = 1;
            objB = b(agylVar);
            if (objB != obj) {
                ezolVar2 = ezolVar;
                eylwVar2 = eylwVar;
                eylwVar3 = eylwVar2;
            }
            return obj;
        }
        if (i2 == 1) {
            eylwVar2 = agylVar.g;
            eylwVar = agylVar.f;
            eylwVar3 = agylVar.e;
            ezolVar2 = (ezol) agylVar.a;
            fctl.b(objB);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fctl.b(objB);
                objB.getClass();
                return objB;
            }
            eyymVar = (eyym) agylVar.a;
            fctl.b(objB);
            ezolVar3 = (ezol) objB;
            if (ezolVar3 != null) {
                throw new IllegalArgumentException("SenderIdentity must be provided and non-null");
            }
            eyzs eyzsVar = (eyzs) ((agyk) this.d.b()).b(ezolVar3).k(60L, TimeUnit.SECONDS);
            fbnd fbndVar = eyzsVar.a;
            fbrk fbrkVarA = eyzt.c;
            if (fbrkVarA == null) {
                synchronized (eyzt.class) {
                    fbrkVarA = eyzt.c;
                    if (fbrkVarA == null) {
                        fbrh fbrhVarA = fbrk.a();
                        fbrhVarA.c = fbrj.UNARY;
                        fbrhVarA.d = fbrk.c("google.internal.communications.instantmessaging.v1.SmartMessaging", "CreateConversation");
                        fbrhVarA.b();
                        eyym eyymVar2 = eyym.a;
                        evrr evrrVar = fcrj.a;
                        fbrhVarA.a = new fcrh(eyymVar2);
                        fbrhVarA.b = new fcrh(eyyo.a);
                        fbrkVarA = fbrhVarA.a();
                        eyzt.c = fbrkVarA;
                    }
                }
            }
            ListenableFuture listenableFutureA = fcrw.a(fbndVar.a(fbrkVarA, eyzsVar.b), eyymVar);
            agylVar.a = null;
            agylVar.d = 3;
            objB = fdxs.c(listenableFutureA, agylVar);
        }
        ezpp ezppVar = (ezpp) objB;
        ezppVar.getClass();
        eyyl eyylVar2 = eylwVar2.a;
        eyylVar2.copyOnWrite();
        eyym eyymVar3 = (eyym) eyylVar2.instance;
        eyym eyymVar4 = eyym.a;
        eyymVar3.c = ezppVar;
        eyymVar3.b |= 1;
        ezolVar2.getClass();
        eyyl eyylVar3 = eylwVar.a;
        eyylVar3.copyOnWrite();
        eyym eyymVar5 = (eyym) eyylVar3.instance;
        eyymVar5.d = ezolVar2;
        eyymVar5.b |= 2;
        evsn evsnVarBuild = eylwVar3.a.build();
        evsnVarBuild.getClass();
        eyymVar = (eyym) evsnVarBuild;
        agylVar.a = eyymVar;
        agylVar.e = null;
        agylVar.f = null;
        agylVar.g = null;
        agylVar.d = 2;
        objB = e(agylVar);
        if (objB != obj) {
            ezolVar3 = (ezol) objB;
            if (ezolVar3 != null) {
            }
        }
        return obj;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0077, code lost:
    
        if (r6 == r1) goto L31;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fcxy fcxyVar) throws Throwable {
        agym agymVar;
        ahkr ahkrVar;
        Optional optionalO;
        Optional optionalE;
        if (fcxyVar instanceof agym) {
            agymVar = (agym) fcxyVar;
            int i = agymVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agymVar.c = i - Integer.MIN_VALUE;
            } else {
                agymVar = new agym(this, fcxyVar);
            }
        }
        Object objD = agymVar.a;
        Object obj = fcyl.a;
        int i2 = agymVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            ahkrVar = (ahkr) this.e.b();
            agymVar.d = ahkrVar;
            agymVar.c = 1;
            objD = d(agymVar);
            if (objD != obj) {
            }
            return obj;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
            evqs evqsVar = (evqs) objD;
            ezpo ezpoVarA = this.c.a("RCS");
            ezpoVarA.copyOnWrite();
            ezpp ezppVar = (ezpp) ezpoVarA.instance;
            ezpp ezppVar2 = ezpp.a;
            evqsVar.getClass();
            ezppVar.f = evqsVar;
            evsn evsnVarBuild = ezpoVarA.build();
            evsnVarBuild.getClass();
            return evsnVarBuild;
        }
        ahkrVar = agymVar.d;
        fctl.b(objD);
        aoer aoerVar = (aoer) objD;
        if (aoerVar == null || (optionalO = aoerVar.o()) == null || (optionalE = ((alqm) optionalO.get()).e()) == null) {
            throw new IllegalStateException("No active SelfIdentity found");
        }
        eqcb eqcbVarA = ahkrVar.a((aubq) optionalE.get());
        agymVar.d = null;
        agymVar.c = 2;
        objD = eqcbVarA.b(agymVar);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fcxy fcxyVar) throws Throwable {
        agyn agynVar;
        Optional optionalO;
        Optional optionalE;
        if (fcxyVar instanceof agyn) {
            agynVar = (agyn) fcxyVar;
            int i = agynVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agynVar.c = i - Integer.MIN_VALUE;
            } else {
                agynVar = new agyn(this, fcxyVar);
            }
        }
        Object objD = agynVar.a;
        Object obj = fcyl.a;
        int i2 = agynVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            agynVar.c = 1;
            objD = d(agynVar);
            if (objD == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
        }
        aoer aoerVar = (aoer) objD;
        String str = (aoerVar == null || (optionalO = aoerVar.o()) == null || (optionalE = ((alqm) optionalO.get()).e()) == null) ? null : ((aubq) optionalE.get()).d;
        if (str == null || fdgn.H(str)) {
            return null;
        }
        ezok ezokVar = (ezok) ezol.a.createBuilder();
        ezokVar.copyOnWrite();
        ((ezol) ezokVar.instance).c = str;
        felm felmVar = felm.PHONE_NUMBER;
        ezokVar.copyOnWrite();
        ((ezol) ezokVar.instance).b = felmVar.a();
        return ezokVar.build();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r2v7, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r5v3, resolved type: java.lang.Object */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0058, code lost:
    
        if (r7 != r1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0096, code lost:
    
        if (r7 != r1) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00ae, code lost:
    
        return r1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0096 -> B:23:0x0098). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(fcxy fcxyVar) throws Throwable {
        agyq agyqVar;
        Iterator it;
        if (fcxyVar instanceof agyq) {
            agyqVar = (agyq) fcxyVar;
            int i = agyqVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                agyqVar.f = i - Integer.MIN_VALUE;
            } else {
                agyqVar = new agyq(this, fcxyVar);
            }
        }
        Object objC = agyqVar.d;
        fcyl fcylVar = fcyl.a;
        int i2 = agyqVar.f;
        if (i2 == 0) {
            fctl.b(objC);
            eiju eijuVarB = ((aofc) this.h.b()).a().b();
            eijuVarB.getClass();
            agyqVar.f = 1;
            objC = fdxs.c(eijuVarB, agyqVar);
        } else if (i2 == 1) {
            fctl.b(objC);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = agyqVar.c;
            Object next = agyqVar.b;
            Object obj2 = agyqVar.a;
            fctl.b(objC);
            aoer aoerVar = obj;
            Iterator it2 = obj2;
            boolean zA = ((aoio) objC).a();
            it = it2;
            it = it2;
            if (!aoerVar.o().isEmpty() && zA) {
                return next;
            }
            if (it.hasNext()) {
                return null;
            }
            next = it.next();
            aoer aoerVar2 = (aoer) next;
            eiju eijuVarB2 = aoerVar2.f().b();
            eijuVarB2.getClass();
            agyqVar.a = it;
            agyqVar.b = next;
            agyqVar.c = aoerVar2;
            agyqVar.f = 2;
            objC = fdxs.c(eijuVarB2, agyqVar);
            aoerVar = aoerVar2;
            it2 = it;
        }
        ekgb ekgbVar = (ekgb) objC;
        ekgbVar.getClass();
        it = fcva.al(ekgbVar, new agyp(new agyo())).iterator();
        if (it.hasNext()) {
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(fcxy fcxyVar) throws Throwable {
        agyr agyrVar;
        if (fcxyVar instanceof agyr) {
            agyrVar = (agyr) fcxyVar;
            int i = agyrVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agyrVar.c = i - Integer.MIN_VALUE;
            } else {
                agyrVar = new agyr(this, fcxyVar);
            }
        }
        Object objC = agyrVar.a;
        Object obj = fcyl.a;
        int i2 = agyrVar.c;
        if (i2 == 0) {
            fctl.b(objC);
            agyrVar.c = 1;
            objC = c(agyrVar);
            if (objC == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objC);
        }
        ezol ezolVar = (ezol) objC;
        String str = ezolVar != null ? ezolVar.c : null;
        if (str == null || fdgn.H(str)) {
            return null;
        }
        return ezolVar;
    }

    /* JADX DEBUG: Class process forced to load method for inline: eymg.a(eyyr):eyyt */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0168, code lost:
    
        if (r14 != r1) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgus
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(fcxy fcxyVar) throws Throwable {
        agyt agytVar;
        eyyq eyyqVar;
        String str;
        ezol ezolVar;
        fbrk fbrkVarA;
        if (fcxyVar instanceof agyt) {
            agytVar = (agyt) fcxyVar;
            int i = agytVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                agytVar.c = i - Integer.MIN_VALUE;
            } else {
                agytVar = new agyt(this, fcxyVar);
            }
        }
        Object objA = agytVar.a;
        Object obj = fcyl.a;
        int i2 = agytVar.c;
        try {
            try {
                if (i2 == 0) {
                    fctl.b(objA);
                    fcyh fcyhVarA = eicg.a(this.f);
                    agys agysVar = new agys(null, this);
                    agytVar.c = 1;
                    objA = fdin.a(fcyhVarA, agysVar, agytVar);
                    if (objA == obj) {
                    }
                    return obj;
                }
                if (i2 == 1) {
                    fctl.b(objA);
                } else {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        fctl.b(objA);
                        objA.getClass();
                        return (eyyt) objA;
                    }
                    eyyqVar = agytVar.e;
                    str = agytVar.d;
                    fctl.b(objA);
                    ezolVar = (ezol) objA;
                    if (ezolVar != null) {
                        eyyr eyyrVar = (eyyr) eyyt.a.createBuilder();
                        eyyrVar.getClass();
                        return eymg.a(eyyrVar);
                    }
                    agyk agykVar = (agyk) this.d.b();
                    str.getClass();
                    ekrw ekrwVarE = agyk.a.e();
                    ekrwVarE.X(eksq.a, "Bugle");
                    ((ekrd) ekrwVarE.h("com/google/android/apps/messaging/penpal/transport/grpc/GeminiLocationGrpcImpl", "getSmartMessagingFutureStubGaiaAuth", 38, "GeminiLocationGrpcImpl.kt")).q("Creating Penpal gRPC stub");
                    fbrg fbrgVarE = agykVar.b.e();
                    fbrgVarE.g(cnij.a(str));
                    eyzs eyzsVar = (eyzs) agykVar.a(ezolVar, fbrgVarE).k(60L, TimeUnit.SECONDS);
                    fbnd fbndVar = eyzsVar.a;
                    fbrk fbrkVar = eyzt.b;
                    if (fbrkVar == null) {
                        synchronized (eyzt.class) {
                            fbrkVarA = eyzt.b;
                            if (fbrkVarA == null) {
                                fbrh fbrhVarA = fbrk.a();
                                fbrhVarA.c = fbrj.UNARY;
                                fbrhVarA.d = fbrk.c("google.internal.communications.instantmessaging.v1.SmartMessaging", "GetLocation");
                                fbrhVarA.b();
                                eyyq eyyqVar2 = eyyq.a;
                                evrr evrrVar = fcrj.a;
                                fbrhVarA.a = new fcrh(eyyqVar2);
                                fbrhVarA.b = new fcrh(eyyt.a);
                                fbrkVarA = fbrhVarA.a();
                                eyzt.b = fbrkVarA;
                            }
                        }
                        fbrkVar = fbrkVarA;
                    }
                    ListenableFuture listenableFutureA = fcrw.a(fbndVar.a(fbrkVar, eyzsVar.b), eyyqVar);
                    agytVar.d = null;
                    agytVar.e = null;
                    agytVar.c = 3;
                    objA = fdxs.c(listenableFutureA, agytVar);
                }
                String str2 = (String) objA;
                eyyp eyypVar = (eyyp) eyyq.a.createBuilder();
                eyypVar.getClass();
                evsn evsnVarBuild = this.c.a("RCS").build();
                evsnVarBuild.getClass();
                eyypVar.copyOnWrite();
                eyyq eyyqVar3 = (eyyq) eyypVar.instance;
                eyyqVar3.c = (ezpp) evsnVarBuild;
                eyyqVar3.b = 1 | eyyqVar3.b;
                String languageTag = craf.c(this.g).toLanguageTag();
                languageTag.getClass();
                eyypVar.copyOnWrite();
                ((eyyq) eyypVar.instance).d = languageTag;
                evsn evsnVarBuild2 = eyypVar.build();
                evsnVarBuild2.getClass();
                eyyqVar = (eyyq) evsnVarBuild2;
                agytVar.d = str2;
                agytVar.e = eyyqVar;
                agytVar.c = 2;
                Object objE = e(agytVar);
                if (objE != obj) {
                    str = str2;
                    objA = objE;
                    ezolVar = (ezol) objA;
                    if (ezolVar != null) {
                    }
                }
                return obj;
            } catch (eqcx unused) {
                eyyr eyyrVar2 = (eyyr) eyyt.a.createBuilder();
                eyyrVar2.getClass();
                return eymg.a(eyyrVar2);
            }
        } catch (Exception unused2) {
            eyyr eyyrVar3 = (eyyr) eyyt.a.createBuilder();
            eyyrVar3.getClass();
            return eymg.a(eyyrVar3);
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: eyzn.a(eyyy):eyyz */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0141, code lost:
    
        if (r13 != r1) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00dd A[PHI: r2 r13
      0x00dd: PHI (r2v12 eyyx) = (r2v11 eyyx), (r2v15 eyyx) binds: [B:34:0x00db, B:20:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x00dd: PHI (r13v32 java.lang.Object) = (r13v31 java.lang.Object), (r13v1 java.lang.Object) binds: [B:34:0x00db, B:20:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e1 A[Catch: fbtf -> 0x0032, TRY_ENTER, TryCatch #1 {fbtf -> 0x0032, blocks: (B:14:0x002d, B:51:0x0143, B:37:0x00e1, B:40:0x00f5, B:48:0x012e, B:49:0x012f, B:41:0x00f6, B:43:0x00fa, B:44:0x0129), top: B:62:0x0023, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgus
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(fcxy fcxyVar) throws Throwable {
        agyu agyuVar;
        ezol ezolVar;
        eyzm eyzmVar;
        eyzm eyzmVar2;
        eyzm eyzmVar3;
        eyyx eyyxVar;
        ezol ezolVar2;
        fbrk fbrkVarA;
        if (fcxyVar instanceof agyu) {
            agyuVar = (agyu) fcxyVar;
            int i = agyuVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                agyuVar.d = i - Integer.MIN_VALUE;
            } else {
                agyuVar = new agyu(this, fcxyVar);
            }
        }
        Object objC = agyuVar.b;
        Object obj = fcyl.a;
        int i2 = agyuVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                agyuVar.d = 1;
                objC = c(agyuVar);
                if (objC != obj) {
                }
                return obj;
            }
            if (i2 == 1) {
                fctl.b(objC);
            } else {
                if (i2 == 2) {
                    eyzmVar = agyuVar.g;
                    eyzmVar2 = agyuVar.f;
                    eyzmVar3 = agyuVar.e;
                    ezolVar = (ezol) agyuVar.a;
                    fctl.b(objC);
                    ezpp ezppVar = (ezpp) objC;
                    ezppVar.getClass();
                    eyyw eyywVar = eyzmVar.a;
                    eyywVar.copyOnWrite();
                    eyyx eyyxVar2 = (eyyx) eyywVar.instance;
                    eyyx eyyxVar3 = eyyx.a;
                    eyyxVar2.c = ezppVar;
                    eyyxVar2.b |= 1;
                    ezolVar.getClass();
                    eyyw eyywVar2 = eyzmVar2.a;
                    eyywVar2.copyOnWrite();
                    eyyx eyyxVar4 = (eyyx) eyywVar2.instance;
                    eyyxVar4.d = ezolVar;
                    eyyxVar4.b |= 2;
                    evsn evsnVarBuild = eyzmVar3.a.build();
                    evsnVarBuild.getClass();
                    eyyxVar = (eyyx) evsnVarBuild;
                    agyuVar.a = eyyxVar;
                    agyuVar.e = null;
                    agyuVar.f = null;
                    agyuVar.g = null;
                    agyuVar.d = 3;
                    objC = e(agyuVar);
                    if (objC != obj) {
                        ezolVar2 = (ezol) objC;
                        if (ezolVar2 != null) {
                        }
                    }
                    return obj;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objC);
                    objC.getClass();
                    return (eyyz) objC;
                }
                eyyxVar = (eyyx) agyuVar.a;
                fctl.b(objC);
                ezolVar2 = (ezol) objC;
                if (ezolVar2 != null) {
                    throw new IllegalArgumentException("SenderIdentity must be provided and non-null");
                }
                eyzs eyzsVarB = ((agyk) this.d.b()).b(ezolVar2);
                fbnd fbndVar = eyzsVarB.a;
                fbrk fbrkVar = eyzt.d;
                if (fbrkVar == null) {
                    synchronized (eyzt.class) {
                        fbrkVarA = eyzt.d;
                        if (fbrkVarA == null) {
                            fbrh fbrhVarA = fbrk.a();
                            fbrhVarA.c = fbrj.UNARY;
                            fbrhVarA.d = fbrk.c("google.internal.communications.instantmessaging.v1.SmartMessaging", "SetConsent");
                            fbrhVarA.b();
                            eyyx eyyxVar5 = eyyx.a;
                            evrr evrrVar = fcrj.a;
                            fbrhVarA.a = new fcrh(eyyxVar5);
                            fbrhVarA.b = new fcrh(eyyz.a);
                            fbrkVarA = fbrhVarA.a();
                            eyzt.d = fbrkVarA;
                        }
                    }
                    fbrkVar = fbrkVarA;
                }
                ListenableFuture listenableFutureA = fcrw.a(fbndVar.a(fbrkVar, eyzsVarB.b), eyyxVar);
                agyuVar.a = null;
                agyuVar.d = 4;
                objC = fdxs.c(listenableFutureA, agyuVar);
            }
            ezolVar = (ezol) objC;
            if (ezolVar != null) {
                String str = ezolVar.c;
                str.getClass();
                if (str.length() != 0) {
                    eyyw eyywVar3 = (eyyw) eyyx.a.createBuilder();
                    eyywVar3.getClass();
                    eyzmVar = new eyzm(eyywVar3);
                    agyuVar.a = ezolVar;
                    agyuVar.e = eyzmVar;
                    agyuVar.f = eyzmVar;
                    agyuVar.g = eyzmVar;
                    agyuVar.d = 2;
                    objC = b(agyuVar);
                    if (objC != obj) {
                        eyzmVar2 = eyzmVar;
                        eyzmVar3 = eyzmVar2;
                        ezpp ezppVar2 = (ezpp) objC;
                        ezppVar2.getClass();
                        eyyw eyywVar4 = eyzmVar.a;
                        eyywVar4.copyOnWrite();
                        eyyx eyyxVar22 = (eyyx) eyywVar4.instance;
                        eyyx eyyxVar32 = eyyx.a;
                        eyyxVar22.c = ezppVar2;
                        eyyxVar22.b |= 1;
                        ezolVar.getClass();
                        eyyw eyywVar22 = eyzmVar2.a;
                        eyywVar22.copyOnWrite();
                        eyyx eyyxVar42 = (eyyx) eyywVar22.instance;
                        eyyxVar42.d = ezolVar;
                        eyyxVar42.b |= 2;
                        evsn evsnVarBuild2 = eyzmVar3.a.build();
                        evsnVarBuild2.getClass();
                        eyyxVar = (eyyx) evsnVarBuild2;
                        agyuVar.a = eyyxVar;
                        agyuVar.e = null;
                        agyuVar.f = null;
                        agyuVar.g = null;
                        agyuVar.d = 3;
                        objC = e(agyuVar);
                        if (objC != obj) {
                        }
                    }
                    return obj;
                }
            }
            eyyy eyyyVar = (eyyy) eyyz.a.createBuilder();
            eyyyVar.getClass();
            return eyzn.a(eyyyVar);
        } catch (fbtf e) {
            ekrw ekrwVarJ = b.j();
            ekrwVarJ.X(eksq.a, "BugleGemini");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/penpal/transport/grpc/GeminiServiceImpl", "setConsent", 147, "GeminiServiceImpl.kt")).q("gRPC setConsent threw exception, ignoring");
            eyyy eyyyVar2 = (eyyy) eyyz.a.createBuilder();
            eyyyVar2.getClass();
            return eyzn.a(eyyyVar2);
        }
    }

    /* JADX DEBUG: Class process forced to load method for inline: eyzp.a(eyzc):eyzd */
    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x014b, code lost:
    
        if (r13 != r1) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00dd A[PHI: r2 r13
      0x00dd: PHI (r2v12 eyzb) = (r2v11 eyzb), (r2v15 eyzb) binds: [B:34:0x00db, B:20:0x003d] A[DONT_GENERATE, DONT_INLINE]
      0x00dd: PHI (r13v32 java.lang.Object) = (r13v31 java.lang.Object), (r13v1 java.lang.Object) binds: [B:34:0x00db, B:20:0x003d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e1 A[Catch: fbtf -> 0x0032, TRY_ENTER, TryCatch #1 {fbtf -> 0x0032, blocks: (B:14:0x002d, B:51:0x014d, B:37:0x00e1, B:40:0x00ff, B:48:0x0138, B:49:0x0139, B:41:0x0100, B:43:0x0104, B:44:0x0133), top: B:62:0x0023, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.cgus
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(fcxy fcxyVar) throws Throwable {
        agyv agyvVar;
        ezol ezolVar;
        eyzo eyzoVar;
        eyzo eyzoVar2;
        eyzo eyzoVar3;
        eyzb eyzbVar;
        ezol ezolVar2;
        fbrk fbrkVarA;
        if (fcxyVar instanceof agyv) {
            agyvVar = (agyv) fcxyVar;
            int i = agyvVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                agyvVar.d = i - Integer.MIN_VALUE;
            } else {
                agyvVar = new agyv(this, fcxyVar);
            }
        }
        Object objC = agyvVar.b;
        Object obj = fcyl.a;
        int i2 = agyvVar.d;
        try {
            if (i2 == 0) {
                fctl.b(objC);
                agyvVar.d = 1;
                objC = c(agyvVar);
                if (objC != obj) {
                }
                return obj;
            }
            if (i2 == 1) {
                fctl.b(objC);
            } else {
                if (i2 == 2) {
                    eyzoVar = agyvVar.g;
                    eyzoVar2 = agyvVar.f;
                    eyzoVar3 = agyvVar.e;
                    ezolVar = (ezol) agyvVar.a;
                    fctl.b(objC);
                    ezpp ezppVar = (ezpp) objC;
                    ezppVar.getClass();
                    eyza eyzaVar = eyzoVar.a;
                    eyzaVar.copyOnWrite();
                    eyzb eyzbVar2 = (eyzb) eyzaVar.instance;
                    eyzb eyzbVar3 = eyzb.a;
                    eyzbVar2.c = ezppVar;
                    eyzbVar2.b |= 1;
                    ezolVar.getClass();
                    eyza eyzaVar2 = eyzoVar2.a;
                    eyzaVar2.copyOnWrite();
                    eyzb eyzbVar4 = (eyzb) eyzaVar2.instance;
                    eyzbVar4.d = ezolVar;
                    eyzbVar4.b |= 2;
                    evsn evsnVarBuild = eyzoVar3.a.build();
                    evsnVarBuild.getClass();
                    eyzbVar = (eyzb) evsnVarBuild;
                    agyvVar.a = eyzbVar;
                    agyvVar.e = null;
                    agyvVar.f = null;
                    agyvVar.g = null;
                    agyvVar.d = 3;
                    objC = e(agyvVar);
                    if (objC != obj) {
                        ezolVar2 = (ezol) objC;
                        if (ezolVar2 != null) {
                        }
                    }
                    return obj;
                }
                if (i2 != 3) {
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    fctl.b(objC);
                    objC.getClass();
                    return (eyzd) objC;
                }
                eyzbVar = (eyzb) agyvVar.a;
                fctl.b(objC);
                ezolVar2 = (ezol) objC;
                if (ezolVar2 != null) {
                    throw new IllegalArgumentException("SenderIdentity must be provided and non-null");
                }
                eyzs eyzsVar = (eyzs) ((agyk) this.d.b()).b(ezolVar2).k(60L, TimeUnit.SECONDS);
                fbnd fbndVar = eyzsVar.a;
                fbrk fbrkVar = eyzt.e;
                if (fbrkVar == null) {
                    synchronized (eyzt.class) {
                        fbrkVarA = eyzt.e;
                        if (fbrkVarA == null) {
                            fbrh fbrhVarA = fbrk.a();
                            fbrhVarA.c = fbrj.UNARY;
                            fbrhVarA.d = fbrk.c("google.internal.communications.instantmessaging.v1.SmartMessaging", "SignOutUser");
                            fbrhVarA.b();
                            eyzb eyzbVar5 = eyzb.a;
                            evrr evrrVar = fcrj.a;
                            fbrhVarA.a = new fcrh(eyzbVar5);
                            fbrhVarA.b = new fcrh(eyzd.a);
                            fbrkVarA = fbrhVarA.a();
                            eyzt.e = fbrkVarA;
                        }
                    }
                    fbrkVar = fbrkVarA;
                }
                ListenableFuture listenableFutureA = fcrw.a(fbndVar.a(fbrkVar, eyzsVar.b), eyzbVar);
                agyvVar.a = null;
                agyvVar.d = 4;
                objC = fdxs.c(listenableFutureA, agyvVar);
            }
            ezolVar = (ezol) objC;
            if (ezolVar != null) {
                String str = ezolVar.c;
                str.getClass();
                if (str.length() != 0) {
                    eyza eyzaVar3 = (eyza) eyzb.a.createBuilder();
                    eyzaVar3.getClass();
                    eyzoVar = new eyzo(eyzaVar3);
                    agyvVar.a = ezolVar;
                    agyvVar.e = eyzoVar;
                    agyvVar.f = eyzoVar;
                    agyvVar.g = eyzoVar;
                    agyvVar.d = 2;
                    objC = b(agyvVar);
                    if (objC != obj) {
                        eyzoVar2 = eyzoVar;
                        eyzoVar3 = eyzoVar2;
                        ezpp ezppVar2 = (ezpp) objC;
                        ezppVar2.getClass();
                        eyza eyzaVar4 = eyzoVar.a;
                        eyzaVar4.copyOnWrite();
                        eyzb eyzbVar22 = (eyzb) eyzaVar4.instance;
                        eyzb eyzbVar32 = eyzb.a;
                        eyzbVar22.c = ezppVar2;
                        eyzbVar22.b |= 1;
                        ezolVar.getClass();
                        eyza eyzaVar22 = eyzoVar2.a;
                        eyzaVar22.copyOnWrite();
                        eyzb eyzbVar42 = (eyzb) eyzaVar22.instance;
                        eyzbVar42.d = ezolVar;
                        eyzbVar42.b |= 2;
                        evsn evsnVarBuild2 = eyzoVar3.a.build();
                        evsnVarBuild2.getClass();
                        eyzbVar = (eyzb) evsnVarBuild2;
                        agyvVar.a = eyzbVar;
                        agyvVar.e = null;
                        agyvVar.f = null;
                        agyvVar.g = null;
                        agyvVar.d = 3;
                        objC = e(agyvVar);
                        if (objC != obj) {
                        }
                    }
                    return obj;
                }
            }
            eyzc eyzcVar = (eyzc) eyzd.a.createBuilder();
            eyzcVar.getClass();
            return eyzp.a(eyzcVar);
        } catch (fbtf e) {
            ekrw ekrwVarJ = b.j();
            ekrwVarJ.X(eksq.a, "BugleGemini");
            ((ekrd) ((ekrd) ekrwVarJ).g(e).h("com/google/android/apps/messaging/penpal/transport/grpc/GeminiServiceImpl", "signOutUser", 171, "GeminiServiceImpl.kt")).q("gRPC signOutUser threw exception, ignoring");
            eyzc eyzcVar2 = (eyzc) eyzd.a.createBuilder();
            eyzcVar2.getClass();
            return eyzp.a(eyzcVar2);
        }
    }
}
