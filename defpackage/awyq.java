package defpackage;

import j$.util.Optional;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: PG */
/* loaded from: classes6.dex */
public final class awyq implements awxo {
    private static final ekrg a = ekrg.c("com/google/android/apps/messaging/shared/core/myidentity/MyIdentityCoroutineAccessor");
    private final awzf b;
    private final awyu c;
    private final fcsu d;
    private final arpf e;
    private final dghj f;
    private final dggl g;
    private final ahlu h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public awyq(awzf awzfVar, awyu awyuVar, ahlu ahluVar, fcsu fcsuVar, arpf arpfVar, dghj dghjVar, dggl dgglVar) {
        awzfVar.getClass();
        awyuVar.getClass();
        ahluVar.getClass();
        fcsuVar.getClass();
        dghjVar.getClass();
        dgglVar.getClass();
        this.b = awzfVar;
        this.c = awyuVar;
        this.h = ahluVar;
        this.d = fcsuVar;
        this.e = arpfVar;
        this.f = dghjVar;
        this.g = dgglVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static final awxn k(Iterable iterable, String str) {
        Object next;
        Iterator it = fcva.al(iterable, new awyf()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            awxn awxnVar = (awxn) next;
            if (awxnVar.a() == awxl.a) {
                Optional optionalD = awxnVar.d();
                optionalD.getClass();
                if (fdbq.f(fdct.b(optionalD), str)) {
                    break;
                }
            }
        }
        return (awxn) next;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:20:0x0045 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:50:0x0021 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r7v0, types: [awyq] */
    /* JADX WARN: Type inference failed for: r8v0, types: [aubq, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v4 */
    @Override // defpackage.awxo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(aubq aubqVar, fcxy fcxyVar) throws Throwable {
        awyh awyhVar;
        eieu eieuVarA;
        Object objE;
        aubq aubqVar2;
        awxn awxnVarK;
        if (fcxyVar instanceof awyh) {
            awyhVar = (awyh) fcxyVar;
            int i = awyhVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                awyhVar.d = i - Integer.MIN_VALUE;
            } else {
                awyhVar = new awyh(this, fcxyVar);
            }
        }
        Object obj = awyhVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = awyhVar.d;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                aubp aubpVarB = aubp.b(aubqVar.c);
                if (aubpVarB == null) {
                    aubpVarB = aubp.UNKNOWN_TYPE;
                }
                if (aubpVarB != aubp.PHONE) {
                    return null;
                }
                eieuVarA = eiiy.a("MyIdentityCoroutineAccessor#getActiveMyIdentityByChatEndpoint");
                try {
                    awzf awzfVar = this.b;
                    awyhVar.a = aubqVar;
                    awyhVar.e = eieuVarA;
                    awyhVar.d = 1;
                    objE = awzfVar.e(awyhVar);
                    aubqVar2 = aubqVar;
                    if (objE != fcylVar) {
                    }
                    return fcylVar;
                } catch (Throwable th) {
                    th = th;
                    aubqVar = eieuVarA;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        fczl.a(aubqVar, th);
                        throw th2;
                    }
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Closeable closeable = (Closeable) awyhVar.a;
                fctl.b(obj);
                aubqVar = closeable;
                awxn awxnVar = (awxn) obj;
                eieuVarA = aubqVar;
                awxnVarK = awxnVar;
                fczl.a(eieuVarA, null);
                return awxnVarK;
            }
            eieu eieuVar = awyhVar.e;
            aubq aubqVar3 = (aubq) awyhVar.a;
            fctl.b(obj);
            eieuVarA = eieuVar;
            aubqVar2 = aubqVar3;
            objE = obj;
            Iterable iterable = (Iterable) objE;
            if (!this.e.a()) {
                String str = aubqVar2.d;
                str.getClass();
                awxnVarK = k(iterable, str);
                fczl.a(eieuVarA, null);
                return awxnVarK;
            }
            String str2 = aubqVar2.d;
            str2.getClass();
            awyhVar.a = eieuVarA;
            awyhVar.e = null;
            awyhVar.d = 2;
            Object objI = i(iterable, str2, awyhVar);
            if (objI != fcylVar) {
                eieu eieuVar2 = eieuVarA;
                obj = objI;
                aubqVar = eieuVar2;
                awxn awxnVar2 = (awxn) obj;
                eieuVarA = aubqVar;
                awxnVarK = awxnVar2;
                fczl.a(eieuVarA, null);
                return awxnVarK;
            }
            return fcylVar;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.util.ArrayList, java.util.Collection] */
    @Override // defpackage.awxo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, fcxy fcxyVar) throws Throwable {
        awyj awyjVar;
        eieu eieuVar;
        fcyl fcylVar;
        if (fcxyVar instanceof awyj) {
            awyjVar = (awyj) fcxyVar;
            int i2 = awyjVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                awyjVar.d = i2 - Integer.MIN_VALUE;
            } else {
                awyjVar = new awyj(this, fcxyVar);
            }
        }
        Object obj = awyjVar.b;
        fcyl fcylVar2 = fcyl.a;
        int i3 = awyjVar.d;
        if (i3 == 0) {
            fctl.b(obj);
            eieu eieuVarA = eiiy.a("MyIdentityCoroutineAccessor#getAllActiveMyIdentities");
            try {
                awzf awzfVar = this.b;
                awyjVar.e = eieuVarA;
                awyjVar.a = i;
                awyjVar.d = 1;
                Object objE = awzfVar.e(awyjVar);
                fcylVar = fcylVar2;
                if (objE != fcylVar2) {
                    eieuVar = eieuVarA;
                    obj = objE;
                }
                return fcylVar;
            } catch (Throwable th) {
                th = th;
                eieuVar = eieuVarA;
                throw th;
            }
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i = awyjVar.a;
        eieuVar = awyjVar.e;
        try {
            fctl.b(obj);
        } catch (Throwable th2) {
            th = th2;
            try {
                throw th;
            } catch (Throwable th3) {
                fczl.a(eieuVar, th);
                throw th3;
            }
        }
        ?? arrayList = new ArrayList();
        for (Object obj2 : (Iterable) obj) {
            if (((awxn) obj2).j().contains(new Integer(i))) {
                arrayList.add(obj2);
            }
        }
        fczl.a(eieuVar, null);
        fcylVar = arrayList;
        return fcylVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.awxo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(axcm axcmVar, fcxy fcxyVar) throws Throwable {
        awyk awykVar;
        Optional optionalE;
        if (fcxyVar instanceof awyk) {
            awykVar = (awyk) fcxyVar;
            int i = awykVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awykVar.c = i - Integer.MIN_VALUE;
            } else {
                awykVar = new awyk(this, fcxyVar);
            }
        }
        Object objD = awykVar.a;
        Object obj = fcyl.a;
        int i2 = awykVar.c;
        if (i2 == 0) {
            fctl.b(objD);
            awykVar.c = 1;
            objD = d(axcmVar, awykVar);
            if (objD == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objD);
        }
        alqm alqmVar = (alqm) objD;
        if (alqmVar == null || (optionalE = alqmVar.e()) == null) {
            return null;
        }
        return (aubq) fdct.b(optionalE);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.awxo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(axcm axcmVar, fcxy fcxyVar) throws Throwable {
        awyl awylVar;
        if (fcxyVar instanceof awyl) {
            awylVar = (awyl) fcxyVar;
            int i = awylVar.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                awylVar.c = i - Integer.MIN_VALUE;
            } else {
                awylVar = new awyl(this, fcxyVar);
            }
        }
        Object objG = awylVar.a;
        fcyl fcylVar = fcyl.a;
        int i2 = awylVar.c;
        if (i2 == 0) {
            fctl.b(objG);
            awzf awzfVar = this.b;
            awylVar.c = 1;
            objG = awzfVar.g(axcmVar, awylVar);
            if (objG == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fctl.b(objG);
        }
        return this.h.a(this.c.a((awxn) objG)).b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:20:0x0044 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:47:0x0022 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0081 A[Catch: all -> 0x0044, TryCatch #1 {all -> 0x0044, blocks: (B:13:0x002c, B:31:0x0072, B:34:0x0081, B:35:0x0098, B:18:0x003c), top: B:47:0x0022 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r7v0, types: [awyq] */
    /* JADX WARN: Type inference failed for: r8v0, types: [aubq] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object] */
    @Override // defpackage.awxo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(aubq aubqVar, fcxy fcxyVar) throws Throwable {
        awym awymVar;
        eieu eieuVarA;
        Object objA;
        aubq aubqVar2;
        awxn awxnVarK;
        aubq aubqVar3;
        if (fcxyVar instanceof awym) {
            awymVar = (awym) fcxyVar;
            int i = awymVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                awymVar.d = i - Integer.MIN_VALUE;
            } else {
                awymVar = new awym(this, fcxyVar);
            }
        }
        Object obj = awymVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = awymVar.d;
        try {
            if (i2 == 0) {
                fctl.b(obj);
                eieuVarA = eiiy.a("MyIdentityCoroutineAccessor#getMyIdentityByChatEndpoint");
                try {
                    awymVar.e = aubqVar;
                    awymVar.a = eieuVarA;
                    awymVar.d = 1;
                    objA = a(aubqVar, awymVar);
                    aubqVar2 = aubqVar;
                    if (objA == fcylVar) {
                    }
                    return fcylVar;
                } catch (Throwable th) {
                    eieu eieuVar = eieuVarA;
                    th = th;
                    aubqVar = eieuVar;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        fczl.a(aubqVar, th);
                        throw th2;
                    }
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj2 = awymVar.a;
                aubqVar3 = awymVar.e;
                fctl.b(obj);
                aubqVar = obj2;
                String str = aubqVar3.d;
                str.getClass();
                awxnVarK = k((Iterable) obj, str);
                if (awxnVarK == null) {
                    eieuVarA = aubqVar;
                    fczl.a(eieuVarA, null);
                    return awxnVarK;
                }
                throw new IllegalArgumentException("No MyIdentity found for the chatEndpoint: " + cqcv.b(aubqVar3.d));
            }
            ?? r8 = awymVar.a;
            aubq aubqVar4 = awymVar.e;
            fctl.b(obj);
            eieuVarA = r8;
            aubqVar2 = aubqVar4;
            objA = obj;
            awxnVarK = (awxn) objA;
            if (awxnVarK == null) {
                awzf awzfVar = this.b;
                awymVar.e = aubqVar2;
                awymVar.a = eieuVarA;
                awymVar.d = 2;
                Object objF = awzfVar.f(awymVar);
                if (objF != fcylVar) {
                    aubqVar3 = aubqVar2;
                    aubqVar = eieuVarA;
                    obj = objF;
                    String str2 = aubqVar3.d;
                    str2.getClass();
                    awxnVarK = k((Iterable) obj, str2);
                    if (awxnVarK == null) {
                    }
                }
                return fcylVar;
            }
            fczl.a(eieuVarA, null);
            return awxnVarK;
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x002f */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:58:? */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:62:? */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007e A[Catch: all -> 0x002f, TryCatch #3 {all -> 0x002f, blocks: (B:13:0x002b, B:34:0x0072, B:35:0x0078, B:37:0x007e, B:41:0x0096, B:44:0x009d, B:45:0x00a8), top: B:61:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009d A[Catch: all -> 0x002f, TryCatch #3 {all -> 0x002f, blocks: (B:13:0x002b, B:34:0x0072, B:35:0x0078, B:37:0x007e, B:41:0x0096, B:44:0x009d, B:45:0x00a8), top: B:61:0x002b }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v3 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r7v0, types: [awyq] */
    @Override // defpackage.awxo
    @fcsv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object f(int i, fcxy fcxyVar) throws Throwable {
        awyn awynVar;
        ?? r0;
        Object obj;
        awxn awxnVar;
        ?? r2;
        Iterator it;
        awxn awxnVar2;
        if (fcxyVar instanceof awyn) {
            awynVar = (awyn) fcxyVar;
            int i2 = awynVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                awynVar.e = i2 - Integer.MIN_VALUE;
            } else {
                awynVar = new awyn(this, fcxyVar);
            }
        }
        Object objF = awynVar.c;
        fcyl fcylVar = fcyl.a;
        int i3 = awynVar.e;
        if (i3 == 0) {
            fctl.b(objF);
            eieu eieuVarA = eiiy.a("MyIdentityCoroutineAccessor#getMyIdentityBySubId");
            try {
                awynVar.b = eieuVarA;
                awynVar.a = i;
                awynVar.e = 1;
                Object objJ = j(i, awynVar);
                if (objJ != fcylVar) {
                    obj = eieuVarA;
                    objF = objJ;
                }
                return fcylVar;
            } catch (Throwable th) {
                th = th;
                r0 = eieuVarA;
                throw th;
            }
        }
        if (i3 != 1) {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = awynVar.a;
            r0 = awynVar.b;
            try {
                fctl.b(objF);
                r0 = r0;
                it = ((Iterable) objF).iterator();
                while (true) {
                    if (it.hasNext()) {
                        awxnVar2 = null;
                        break;
                    }
                    ?? next = it.next();
                    if (((awxn) next).j().contains(new Integer(i))) {
                        awxnVar2 = next;
                        break;
                    }
                }
                awxnVar = awxnVar2;
                if (awxnVar != null) {
                    throw new IllegalArgumentException(a.g(i, "No MyIdentity found for the subId: "));
                }
                r2 = r0;
                fczl.a(r2, null);
                return awxnVar;
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    fczl.a(r0, th);
                    throw th3;
                }
            }
        }
        i = awynVar.a;
        obj = awynVar.b;
        try {
            fctl.b(objF);
            obj = obj;
        } catch (Throwable th4) {
            th = th4;
            r0 = obj;
            throw th;
        }
        awxnVar = (awxn) objF;
        r2 = obj;
        if (awxnVar == null) {
            awzf awzfVar = this.b;
            awynVar.b = obj;
            awynVar.a = i;
            awynVar.e = 2;
            objF = awzfVar.f(awynVar);
            if (objF != fcylVar) {
                r0 = obj;
                it = ((Iterable) objF).iterator();
                while (true) {
                    if (it.hasNext()) {
                    }
                }
                awxnVar = awxnVar2;
                if (awxnVar != null) {
                }
            }
            return fcylVar;
        }
        fczl.a(r2, null);
        return awxnVar;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:15:0x0030 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v16, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v9 */
    @Override // defpackage.awxo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object g(int i, fcxy fcxyVar) throws Throwable {
        awyo awyoVar;
        Throwable th;
        ?? r11;
        ?? r3;
        Object objG;
        ?? r112;
        if (fcxyVar instanceof awyo) {
            awyoVar = (awyo) fcxyVar;
            int i2 = awyoVar.e;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                awyoVar.e = i2 - Integer.MIN_VALUE;
            } else {
                awyoVar = new awyo(this, fcxyVar);
            }
        }
        Object objA = awyoVar.c;
        fcyl fcylVar = fcyl.a;
        int i3 = awyoVar.e;
        try {
        } catch (Throwable th2) {
            Object obj = objA;
            th = th2;
            r11 = obj;
        }
        if (i3 == 0) {
            fctl.b(objA);
            objA = eiiy.a("MyIdentityCoroutineAccessor#getMyIdentityBySubIdForIncomingXms");
            try {
                awzf awzfVar = this.b;
                awyoVar.b = objA;
                awyoVar.a = i;
                awyoVar.e = 1;
                Object objH = awzfVar.h(i, awyoVar);
                if (objH != fcylVar) {
                    r3 = objA;
                    objA = objH;
                    fczl.a(r3, null);
                    return objA;
                }
            } catch (IllegalArgumentException unused) {
                ekrw ekrwVarJ = a.j();
                ekrwVarJ.X(eksq.a, "BugleCME");
                ekrd ekrdVar = (ekrd) ekrwVarJ;
                ekrdVar.Z(eksk.SMALL);
                ekrdVar.X(cqnc.w, new Integer(i));
                ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/core/myidentity/MyIdentityCoroutineAccessor", "getMyIdentityBySubIdForIncomingXms", 63, "MyIdentityCoroutineAccessor.kt")).q("getMyIdentityBySubIdForIncomingXms: force creation of MyIdentity");
                axcm axcmVarA = ((axfu) this.d.b()).g(i).a().A();
                awzf awzfVar2 = this.b;
                axcmVarA.getClass();
                awyoVar.b = objA;
                awyoVar.e = 2;
                objG = awzfVar2.g(axcmVarA, awyoVar);
                if (objG != fcylVar) {
                    Object obj2 = objA;
                    objA = objG;
                    r112 = obj2;
                    fczl.a(r112, null);
                    return objA;
                }
                return fcylVar;
            }
            return fcylVar;
        }
        if (i3 == 1) {
            i = awyoVar.a;
            Object obj3 = awyoVar.b;
            try {
                fctl.b(objA);
                r3 = obj3;
                fczl.a(r3, null);
                return objA;
            } catch (IllegalArgumentException unused2) {
                objA = obj3;
                ekrw ekrwVarJ2 = a.j();
                ekrwVarJ2.X(eksq.a, "BugleCME");
                ekrd ekrdVar2 = (ekrd) ekrwVarJ2;
                ekrdVar2.Z(eksk.SMALL);
                ekrdVar2.X(cqnc.w, new Integer(i));
                ((ekrd) ekrdVar2.h("com/google/android/apps/messaging/shared/core/myidentity/MyIdentityCoroutineAccessor", "getMyIdentityBySubIdForIncomingXms", 63, "MyIdentityCoroutineAccessor.kt")).q("getMyIdentityBySubIdForIncomingXms: force creation of MyIdentity");
                axcm axcmVarA2 = ((axfu) this.d.b()).g(i).a().A();
                awzf awzfVar22 = this.b;
                axcmVarA2.getClass();
                awyoVar.b = objA;
                awyoVar.e = 2;
                objG = awzfVar22.g(axcmVarA2, awyoVar);
                if (objG != fcylVar) {
                }
                return fcylVar;
            } catch (Throwable th3) {
                th = th3;
                r11 = obj3;
            }
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            r11 = awyoVar.b;
            try {
                fctl.b(objA);
                r112 = r11;
                fczl.a(r112, null);
                return objA;
            } catch (Throwable th4) {
                th = th4;
            }
        }
        try {
            throw th;
        } catch (Throwable th5) {
            fczl.a(r11, th);
            throw th5;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:20:0x0045 */
    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:56:0x0021 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a0 A[Catch: all -> 0x0045, TRY_ENTER, TryCatch #0 {all -> 0x0045, blocks: (B:13:0x002b, B:35:0x008b, B:42:0x00a0, B:43:0x00a7, B:18:0x003d), top: B:56:0x0021 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r10v0, types: [ezol, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v17, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r10v25 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r9v0, types: [awyq] */
    @Override // defpackage.awxo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object h(ezol ezolVar, fcxy fcxyVar) throws Throwable {
        awyp awypVar;
        eieu eieuVarA;
        Object objF;
        ezol ezolVar2;
        awxn awxnVarK;
        Object obj;
        if (fcxyVar instanceof awyp) {
            awypVar = (awyp) fcxyVar;
            int i = awypVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                awypVar.d = i - Integer.MIN_VALUE;
            } else {
                awypVar = new awyp(this, fcxyVar);
            }
        }
        Object obj2 = awypVar.b;
        fcyl fcylVar = fcyl.a;
        int i2 = awypVar.d;
        try {
            if (i2 == 0) {
                fctl.b(obj2);
                eieuVarA = eiiy.a("MyIdentityCoroutineAccessor#getMyIdentityByTachyonId");
                try {
                    int i3 = ezolVar.b;
                    felm felmVarB = felm.b(i3);
                    if (felmVarB == null) {
                        felmVarB = felm.UNRECOGNIZED;
                    }
                    if (felmVarB != felm.PHONE_NUMBER) {
                        felm felmVarB2 = felm.b(i3);
                        if (felmVarB2 == null) {
                            felmVarB2 = felm.UNRECOGNIZED;
                        }
                        throw new IllegalArgumentException(felmVarB2 + " is currently not supported for fetching MyIdentity.");
                    }
                    awzf awzfVar = this.b;
                    awypVar.a = ezolVar;
                    awypVar.e = eieuVarA;
                    awypVar.d = 1;
                    objF = awzfVar.f(awypVar);
                    ezolVar2 = ezolVar;
                    if (objF != fcylVar) {
                    }
                    return fcylVar;
                } catch (Throwable th) {
                    th = th;
                    ezolVar = eieuVarA;
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        fczl.a(ezolVar, th);
                        throw th2;
                    }
                }
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Object obj3 = (Closeable) awypVar.a;
                fctl.b(obj2);
                obj = obj3;
                awxnVarK = (awxn) obj2;
                ezolVar = obj;
                if (awxnVarK == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                fczl.a(ezolVar, null);
                return awxnVarK;
            }
            eieu eieuVar = awypVar.e;
            ezol ezolVar3 = (ezol) awypVar.a;
            fctl.b(obj2);
            eieuVarA = eieuVar;
            ezolVar2 = ezolVar3;
            objF = obj2;
            Iterable iterable = (Iterable) objF;
            if (this.e.a()) {
                String str = ezolVar2.c;
                str.getClass();
                awypVar.a = eieuVarA;
                awypVar.e = null;
                awypVar.d = 2;
                Object objI = i(iterable, str, awypVar);
                if (objI != fcylVar) {
                    Object obj4 = eieuVarA;
                    obj2 = objI;
                    obj = obj4;
                    awxnVarK = (awxn) obj2;
                    ezolVar = obj;
                    if (awxnVarK == null) {
                    }
                }
                return fcylVar;
            }
            String str2 = ezolVar2.c;
            str2.getClass();
            eieu eieuVar2 = eieuVarA;
            awxnVarK = k(iterable, str2);
            ezolVar = eieuVar2;
            if (awxnVarK == null) {
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX DEBUG: Multi-variable search result rejected for r5v9, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object i(Iterable iterable, String str, fcxy fcxyVar) throws Throwable {
        awyg awygVar;
        Iterable iterable2;
        int i;
        Object next;
        if (fcxyVar instanceof awyg) {
            awygVar = (awyg) fcxyVar;
            int i2 = awygVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                awygVar.d = i2 - Integer.MIN_VALUE;
            } else {
                awygVar = new awyg(this, fcxyVar);
            }
        }
        Object objL = awygVar.b;
        fcyl fcylVar = fcyl.a;
        int i3 = awygVar.d;
        if (i3 == 0) {
            fctl.b(objL);
            awxn awxnVarK = k(iterable, str);
            if (awxnVarK != null) {
                return awxnVarK;
            }
            dghj dghjVar = this.f;
            dggk dggkVarA = this.g.a(str);
            awygVar.a = iterable;
            awygVar.d = 1;
            objL = dghjVar.l(dggkVarA, awygVar);
            iterable2 = iterable;
            if (objL == fcylVar) {
                return fcylVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            Object obj = awygVar.a;
            fctl.b(objL);
            iterable2 = obj;
        }
        dggr dggrVar = (dggr) objL;
        if (dggrVar == null) {
            return null;
        }
        Iterator it = iterable2.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            i = dggrVar.a;
            if (!zHasNext) {
                next = null;
                break;
            }
            next = it.next();
            if (((awxn) next).j().contains(Integer.valueOf(i))) {
                break;
            }
        }
        awxn awxnVar = (awxn) next;
        if (awxnVar != null) {
            return awxnVar;
        }
        ekrw ekrwVarJ = a.j();
        ekrwVarJ.X(eksq.a, "BugleCME");
        ekrd ekrdVar = (ekrd) ekrwVarJ;
        ekrdVar.X(cqnc.w, new Integer(i));
        ((ekrd) ekrdVar.h("com/google/android/apps/messaging/shared/core/myidentity/MyIdentityCoroutineAccessor", "findByPhoneNumberWithFallbackToProvisioning", 229, "MyIdentityCoroutineAccessor.kt")).q("MyIdentity not found for subId from RcsProvisioningIdentityMappingAccessor");
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object j(int i, fcxy fcxyVar) throws Throwable {
        awyi awyiVar;
        eieu eieuVar;
        Object next;
        if (fcxyVar instanceof awyi) {
            awyiVar = (awyi) fcxyVar;
            int i2 = awyiVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                awyiVar.d = i2 - Integer.MIN_VALUE;
            } else {
                awyiVar = new awyi(this, fcxyVar);
            }
        }
        Object obj = awyiVar.b;
        Object obj2 = fcyl.a;
        int i3 = awyiVar.d;
        if (i3 == 0) {
            fctl.b(obj);
            eieu eieuVarA = eiiy.a("MyIdentityCoroutineAccessor#getActiveMyIdentityBySubId");
            try {
                awzf awzfVar = this.b;
                awyiVar.e = eieuVarA;
                awyiVar.a = i;
                awyiVar.d = 1;
                Object objE = awzfVar.e(awyiVar);
                if (objE != obj2) {
                    eieuVar = eieuVarA;
                    obj = objE;
                }
                return obj2;
            } catch (Throwable th) {
                th = th;
                eieuVar = eieuVarA;
                throw th;
            }
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        i = awyiVar.a;
        eieuVar = awyiVar.e;
        try {
            fctl.b(obj);
        } catch (Throwable th2) {
            th = th2;
            try {
                throw th;
            } catch (Throwable th3) {
                fczl.a(eieuVar, th);
                throw th3;
            }
        }
        Iterator it = ((Iterable) obj).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((awxn) next).j().contains(new Integer(i))) {
                break;
            }
        }
        obj2 = (awxn) next;
        fczl.a(eieuVar, null);
        return obj2;
    }
}
